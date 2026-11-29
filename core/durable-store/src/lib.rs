//! Crash-conscious atomic file promotion and recovery inspection.
#![forbid(unsafe_code)]
use std::fs::File;
use std::{
    fs::{self, OpenOptions},
    io::{self, Write},
    path::{Path, PathBuf},
    sync::atomic::{AtomicU64, Ordering},
};
static SEQ: AtomicU64 = AtomicU64::new(0);
#[derive(Debug)]
pub enum StoreError {
    Io(io::Error),
    InvalidPath,
    DestinationExists,
    VerificationFailed,
    /// File promotion and directory sync succeeded; journal reconciliation is required.
    JournalCommitPending,
    /// Rename occurred but parent-directory sync failed; inspect recovery before reporting state.
    PromotionDurabilityUnknown,
}
impl From<io::Error> for StoreError {
    fn from(e: io::Error) -> Self {
        Self::Io(e)
    }
}
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum RecoveryState {
    FinalPresent,
    StagedOnly,
    BothPresent,
    NeitherPresent,
}
/// Operations are separated so crash/failure boundaries can be fault-injected in tests.
trait PromotionOps {
    fn write_and_sync_stage(&self, stage: &Path, bytes: &[u8]) -> Result<(), StoreError>;
    fn rename_stage(&self, stage: &Path, dest: &Path) -> Result<(), StoreError>;
    fn sync_parent(&self, parent: &Path) -> Result<(), StoreError>;
}
struct OsPromotionOps;
impl PromotionOps for OsPromotionOps {
    fn write_and_sync_stage(&self, stage: &Path, bytes: &[u8]) -> Result<(), StoreError> {
        let mut file = OpenOptions::new()
            .write(true)
            .create_new(true)
            .open(stage)?;
        file.write_all(bytes)?;
        file.sync_all()?;
        Ok(())
    }
    fn rename_stage(&self, stage: &Path, dest: &Path) -> Result<(), StoreError> {
        sqrec_windows_durable_rename::rename_write_through(stage, dest)?;
        Ok(())
    }
    fn sync_parent(&self, parent: &Path) -> Result<(), StoreError> {
        #[cfg(windows)]
        {
            // Windows directory handles do not support portable std::fs parent fsync.
            // The platform helper performs the rename with MOVEFILE_WRITE_THROUGH,
            // after the stage file itself was sync_all()'d.
            let _ = parent;
            Ok(())
        }
        #[cfg(not(windows))]
        {
            File::open(parent)?.sync_all()?;
            Ok(())
        }
    }
}
/// Sync stage, validate, atomically rename, sync parent, then journal callback.
/// Errors preserve candidates and communicate whether promotion is ambiguous.
pub fn durable_promote<V, J>(
    dest: &Path,
    bytes: &[u8],
    verify: V,
    commit: J,
) -> Result<(), StoreError>
where
    V: Fn(&Path) -> Result<(), StoreError>,
    J: FnOnce() -> Result<(), StoreError>,
{
    durable_promote_with_ops(&OsPromotionOps, dest, bytes, verify, commit)
}

/// Streaming promotion for large encrypted artifacts. The caller writes directly
/// to a private stage file; memory usage is controlled by the caller's buffer.
/// The stage is synced and verified before rename, and journal commit is last.
/// A failed writer/verification leaves the stage candidate for non-destructive
/// recovery inspection instead of silently deleting evidence.
/// Streaming promotion for a newly created destination. Unlike replacement
/// promotion, this uses an atomic no-clobber filesystem primitive and never
/// overwrites an existing recording identifier.
pub fn durable_promote_streaming_new<W, V, J>(
    dest: &Path,
    write_stage: W,
    verify: V,
    commit: J,
) -> Result<(), StoreError>
where
    W: FnOnce(&mut File) -> Result<(), StoreError>,
    V: Fn(&Path) -> Result<(), StoreError>,
    J: FnOnce() -> Result<(), StoreError>,
{
    if dest.try_exists()? {
        return Err(StoreError::DestinationExists);
    }
    let parent = dest.parent().ok_or(StoreError::InvalidPath)?;
    if !parent.is_dir() {
        return Err(StoreError::InvalidPath);
    }
    let name = dest
        .file_name()
        .ok_or(StoreError::InvalidPath)?
        .to_string_lossy();
    let stage = parent.join(format!(
        ".{name}.sqstage-{}-{}",
        std::process::id(),
        SEQ.fetch_add(1, Ordering::Relaxed)
    ));

    let mut stage_file = OpenOptions::new()
        .write(true)
        .create_new(true)
        .open(&stage)?;
    write_stage(&mut stage_file)?;
    stage_file.sync_all()?;
    drop(stage_file);
    verify(&stage)?;

    if let Err(rename_error) = sqrec_windows_durable_rename::rename_write_through_new(&stage, dest)
    {
        // The no-replace primitive guarantees an existing destination was not
        // overwritten. If both paths exist, preserve both for reconciliation.
        if dest.try_exists()? {
            return Err(StoreError::PromotionDurabilityUnknown);
        }
        return Err(StoreError::Io(rename_error));
    }
    OsPromotionOps
        .sync_parent(parent)
        .map_err(|_| StoreError::PromotionDurabilityUnknown)?;
    commit().map_err(|_| StoreError::JournalCommitPending)
}

pub fn durable_promote_streaming<W, V, J>(
    dest: &Path,
    write_stage: W,
    verify: V,
    commit: J,
) -> Result<(), StoreError>
where
    W: FnOnce(&mut File) -> Result<(), StoreError>,
    V: Fn(&Path) -> Result<(), StoreError>,
    J: FnOnce() -> Result<(), StoreError>,
{
    let parent = dest.parent().ok_or(StoreError::InvalidPath)?;
    if !parent.is_dir() {
        return Err(StoreError::InvalidPath);
    }
    let name = dest
        .file_name()
        .ok_or(StoreError::InvalidPath)?
        .to_string_lossy();
    let stage = parent.join(format!(
        ".{name}.sqstage-{}-{}",
        std::process::id(),
        SEQ.fetch_add(1, Ordering::Relaxed)
    ));

    let mut stage_file = OpenOptions::new()
        .write(true)
        .create_new(true)
        .open(&stage)?;
    write_stage(&mut stage_file)?;
    stage_file.sync_all()?;
    drop(stage_file);

    verify(&stage)?;
    OsPromotionOps.rename_stage(&stage, dest)?;
    OsPromotionOps
        .sync_parent(parent)
        .map_err(|_| StoreError::PromotionDurabilityUnknown)?;
    commit().map_err(|_| StoreError::JournalCommitPending)
}
fn durable_promote_with_ops<O, V, J>(
    ops: &O,
    dest: &Path,
    bytes: &[u8],
    verify: V,
    commit: J,
) -> Result<(), StoreError>
where
    O: PromotionOps,
    V: Fn(&Path) -> Result<(), StoreError>,
    J: FnOnce() -> Result<(), StoreError>,
{
    let parent = dest.parent().ok_or(StoreError::InvalidPath)?;
    if !parent.is_dir() {
        return Err(StoreError::InvalidPath);
    }
    let name = dest
        .file_name()
        .ok_or(StoreError::InvalidPath)?
        .to_string_lossy();
    let stage = parent.join(format!(
        ".{name}.sqstage-{}-{}",
        std::process::id(),
        SEQ.fetch_add(1, Ordering::Relaxed)
    ));
    ops.write_and_sync_stage(&stage, bytes)?;
    verify(&stage)?;
    ops.rename_stage(&stage, dest)?;
    ops.sync_parent(parent)
        .map_err(|_| StoreError::PromotionDurabilityUnknown)?;
    commit().map_err(|_| StoreError::JournalCommitPending)
}
/// Enumerate recoverable stage candidates for one destination without modifying them.
/// Only regular files matching the destination's private stage prefix are returned;
/// symlinks and unrelated files are ignored. Results are sorted for deterministic recovery.
pub fn discover_staged_files(dest: &Path) -> Result<Vec<PathBuf>, StoreError> {
    let parent = dest.parent().ok_or(StoreError::InvalidPath)?;
    let name = dest
        .file_name()
        .ok_or(StoreError::InvalidPath)?
        .to_string_lossy();
    let prefix = format!(".{name}.sqstage-");
    let mut candidates = Vec::new();
    for entry in fs::read_dir(parent)? {
        let entry = entry?;
        let file_name = entry.file_name();
        let file_name = file_name.to_string_lossy();
        if !file_name.starts_with(prefix.as_str()) {
            continue;
        }
        if entry.file_type()?.is_file() {
            candidates.push(entry.path());
        }
    }
    candidates.sort();
    Ok(candidates)
}
/// Recovery action combines filesystem evidence with the journal's durable commit marker.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum ReconciliationAction {
    AlreadyCommitted,
    AppendMissingJournalCommit,
    ValidateAndRecoverStage,
    PreserveAndInvestigateBoth,
    ReportMissingArtifact,
}
pub fn reconciliation_action(
    filesystem: RecoveryState,
    journal_commit_present: bool,
) -> ReconciliationAction {
    match (filesystem, journal_commit_present) {
        (RecoveryState::FinalPresent, true) => ReconciliationAction::AlreadyCommitted,
        (RecoveryState::FinalPresent, false) => ReconciliationAction::AppendMissingJournalCommit,
        (RecoveryState::StagedOnly, _) => ReconciliationAction::ValidateAndRecoverStage,
        (RecoveryState::BothPresent, _) => ReconciliationAction::PreserveAndInvestigateBoth,
        (RecoveryState::NeitherPresent, _) => ReconciliationAction::ReportMissingArtifact,
    }
}
/// Inspection is non-destructive; it never deletes or truncates candidates.
pub fn inspect_recovery(d: &Path, s: &Path) -> RecoveryState {
    match (d.exists(), s.exists()) {
        (true, false) => RecoveryState::FinalPresent,
        (false, true) => RecoveryState::StagedOnly,
        (true, true) => RecoveryState::BothPresent,
        (false, false) => RecoveryState::NeitherPresent,
    }
}
pub fn staging_path(d: &Path, t: &str) -> Result<PathBuf, StoreError> {
    if t.is_empty() || t.contains('/') || t.contains(char::from(92)) || t == "." || t == ".." {
        return Err(StoreError::InvalidPath);
    }
    Ok(d.parent().ok_or(StoreError::InvalidPath)?.join(format!(
        ".{}.sqstage-{t}",
        d.file_name()
            .ok_or(StoreError::InvalidPath)?
            .to_string_lossy()
    )))
}
#[cfg(test)]
mod tests {
    use super::*;
    use std::fs;
    use std::sync::atomic::{AtomicU64, Ordering};
    static TEST_DIR_SEQUENCE: AtomicU64 = AtomicU64::new(0);

    fn td() -> PathBuf {
        loop {
            let sequence = TEST_DIR_SEQUENCE.fetch_add(1, Ordering::Relaxed);
            let path = std::env::temp_dir()
                .join(format!("sqstage-test-{}-{sequence}", std::process::id(),));
            // Exclusive creation prevents parallel tests from sharing a directory,
            // and therefore one test's cleanup cannot delete another test's fixture.
            match fs::create_dir(&path) {
                Ok(()) => return path,
                Err(error) if error.kind() == io::ErrorKind::AlreadyExists => continue,
                Err(error) => panic!("create isolated durable-store test directory: {error}"),
            }
        }
    }
    #[test]
    fn promotes_then_journal_commits() {
        let d = td();
        let f = d.join("sealed");
        let mut called = false;
        durable_promote(
            &f,
            b"ciphertext",
            |p| {
                assert_eq!(fs::read(p)?, b"ciphertext");
                Ok(())
            },
            || {
                called = true;
                Ok(())
            },
        )
        .unwrap();
        assert!(called);
        assert_eq!(fs::read(&f).unwrap(), b"ciphertext");
        fs::remove_dir_all(d).unwrap()
    }
    #[test]
    fn failed_validation_preserves_final() {
        let d = td();
        let f = d.join("final");
        fs::write(&f, b"old").unwrap();
        assert!(
            durable_promote(
                &f,
                b"bad",
                |_| Err(StoreError::VerificationFailed),
                || Ok(())
            )
            .is_err()
        );
        assert_eq!(fs::read(&f).unwrap(), b"old");
        fs::remove_dir_all(d).unwrap()
    }
    #[test]
    fn journal_failure_is_explicit_after_durable_promotion() {
        let d = td();
        let f = d.join("final");
        let result = durable_promote(
            &f,
            b"promoted",
            |_| Ok(()),
            || Err(StoreError::VerificationFailed),
        );
        assert!(matches!(result, Err(StoreError::JournalCommitPending)));
        assert_eq!(fs::read(&f).unwrap(), b"promoted");
        fs::remove_dir_all(d).unwrap();
    }

    #[derive(Clone, Copy, Debug)]
    enum FaultPoint {
        PartialStageWrite,
        NoSpace,
        FileSync,
        Rename,
        ParentSync,
    }
    struct FaultOps(FaultPoint);
    impl PromotionOps for FaultOps {
        fn write_and_sync_stage(&self, stage: &Path, bytes: &[u8]) -> Result<(), StoreError> {
            match self.0 {
                FaultPoint::PartialStageWrite => {
                    let mut f = OpenOptions::new()
                        .write(true)
                        .create_new(true)
                        .open(stage)?;
                    f.write_all(&bytes[..bytes.len().min(3)])?;
                    Err(StoreError::Io(io::Error::new(
                        io::ErrorKind::WriteZero,
                        "injected partial write",
                    )))
                }
                FaultPoint::NoSpace => {
                    let mut f = OpenOptions::new()
                        .write(true)
                        .create_new(true)
                        .open(stage)?;
                    f.write_all(&bytes[..bytes.len().min(2)])?;
                    Err(StoreError::Io(io::Error::new(
                        io::ErrorKind::StorageFull,
                        "injected ENOSPC",
                    )))
                }
                FaultPoint::FileSync => {
                    let mut f = OpenOptions::new()
                        .write(true)
                        .create_new(true)
                        .open(stage)?;
                    f.write_all(bytes)?;
                    Err(StoreError::Io(io::Error::other("injected fsync failure")))
                }
                _ => OsPromotionOps.write_and_sync_stage(stage, bytes),
            }
        }
        fn rename_stage(&self, stage: &Path, dest: &Path) -> Result<(), StoreError> {
            if matches!(self.0, FaultPoint::Rename) {
                return Err(StoreError::Io(io::Error::other("injected rename failure")));
            }
            // For the ParentSync fault case, use a direct same-directory rename
            // so this test isolates the injected post-rename sync failure from
            // the platform-specific write-through rename implementation.
            if matches!(self.0, FaultPoint::ParentSync) {
                // Model the completed promotion in this fault-injection test.
                // Windows std::fs::rename can return ACCESS_DENIED in this
                // sandbox; real write-through rename is exercised separately
                // by the successful OsPromotionOps promotion test.
                fs::copy(stage, dest)?;
                fs::remove_file(stage)?;
                return Ok(());
            }
            OsPromotionOps.rename_stage(stage, dest)
        }
        fn sync_parent(&self, parent: &Path) -> Result<(), StoreError> {
            // Deliberately inject after the test's same-directory rename. On Windows
            // OsPromotionOps uses MOVEFILE_WRITE_THROUGH and treats parent fsync as
            // platform-provided; this mock must independently exercise the ambiguous
            // post-rename durability error contract.
            if matches!(self.0, FaultPoint::ParentSync) {
                return Err(StoreError::Io(io::Error::other(
                    "injected directory sync failure",
                )));
            }
            OsPromotionOps.sync_parent(parent)
        }
    }
    #[test]
    fn fault_injection_preserves_old_final_before_rename() {
        for point in [
            FaultPoint::PartialStageWrite,
            FaultPoint::NoSpace,
            FaultPoint::FileSync,
            FaultPoint::Rename,
        ] {
            let d = td();
            let final_path = d.join("final");
            fs::write(&final_path, b"old").unwrap();
            let result = durable_promote_with_ops(
                &FaultOps(point),
                &final_path,
                b"replacement",
                |_| Ok(()),
                || Ok(()),
            );
            assert!(result.is_err());
            assert_eq!(
                fs::read(&final_path).unwrap(),
                b"old",
                "fault point: {point:?}"
            );
            fs::remove_dir_all(d).unwrap();
        }
    }
    #[test]
    fn directory_sync_failure_reports_ambiguous_promotion() {
        let d = td();
        let final_path = d.join("final");
        let result = durable_promote_with_ops(
            &FaultOps(FaultPoint::ParentSync),
            &final_path,
            b"promoted",
            |_| Ok(()),
            || Ok(()),
        );
        assert!(
            matches!(result, Err(StoreError::PromotionDurabilityUnknown)),
            "expected ambiguous promotion after injected parent sync failure, got {result:?}"
        );
        assert_eq!(fs::read(&final_path).unwrap(), b"promoted");
        assert_eq!(
            inspect_recovery(&final_path, &d.join("not-the-stage")),
            RecoveryState::FinalPresent
        );
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn recovery_reconciliation_never_silently_discards_evidence() {
        assert_eq!(
            reconciliation_action(RecoveryState::FinalPresent, true),
            ReconciliationAction::AlreadyCommitted
        );
        assert_eq!(
            reconciliation_action(RecoveryState::FinalPresent, false),
            ReconciliationAction::AppendMissingJournalCommit
        );
        assert_eq!(
            reconciliation_action(RecoveryState::StagedOnly, false),
            ReconciliationAction::ValidateAndRecoverStage
        );
        assert_eq!(
            reconciliation_action(RecoveryState::BothPresent, true),
            ReconciliationAction::PreserveAndInvestigateBoth
        );
        assert_eq!(
            reconciliation_action(RecoveryState::NeitherPresent, false),
            ReconciliationAction::ReportMissingArtifact
        );
    }
    #[test]
    fn stage_discovery_finds_all_candidates_and_ignores_unrelated_files() {
        let d = td();
        let final_path = d.join("session.sqv");
        let s1 = d.join(".session.sqv.sqstage-101-0");
        let s2 = d.join(".session.sqv.sqstage-202-1");
        fs::write(&s1, b"candidate-a").unwrap();
        fs::write(&s2, b"candidate-b").unwrap();
        fs::write(d.join(".other.sqstage-1-2"), b"unrelated").unwrap();
        fs::write(d.join("session.sqv.sqstage-1-2"), b"wrong-prefix").unwrap();
        #[cfg(unix)]
        {
            let target = d.join("symlink-target");
            let link = d.join(".session.sqv.sqstage-symlink");
            fs::write(&target, b"not a stage candidate").unwrap();
            std::os::unix::fs::symlink(&target, &link).unwrap();
        }

        let found = discover_staged_files(&final_path).unwrap();
        assert_eq!(found, vec![s1.clone(), s2.clone()]);
        assert!(
            s1.exists() && s2.exists(),
            "recovery discovery is read-only"
        );
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn staged_recovery_is_not_deleted() {
        let d = td();
        let f = d.join("final");
        let s = d.join("stage");
        fs::write(&s, b"evidence").unwrap();
        assert_eq!(inspect_recovery(&f, &s), RecoveryState::StagedOnly);
        assert!(s.exists());
        fs::remove_dir_all(d).unwrap()
    }
    #[test]
    fn streaming_promotion_uses_file_sink_and_commits_after_verification() {
        let d = td();
        let final_path = d.join("large-sealed");
        let mut journal_committed = false;
        let expected_len = 256 * 8 * 1024;
        durable_promote_streaming(
            &final_path,
            |file| {
                let block = [0xA5u8; 8 * 1024];
                for _ in 0..256 {
                    file.write_all(&block)?;
                }
                Ok(())
            },
            |stage| {
                assert_eq!(fs::metadata(stage)?.len(), expected_len as u64);
                Ok(())
            },
            || {
                journal_committed = true;
                Ok(())
            },
        )
        .unwrap();
        assert!(journal_committed);
        assert_eq!(
            fs::metadata(&final_path).unwrap().len(),
            expected_len as u64
        );
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn streaming_writer_failure_preserves_stage_and_never_commits() {
        let d = td();
        let final_path = d.join("failed-sealed");
        let mut journal_committed = false;
        let result = durable_promote_streaming(
            &final_path,
            |file| {
                file.write_all(b"partial encrypted stream")?;
                Err(StoreError::Io(io::Error::other("injected stream failure")))
            },
            |_| panic!("verification must not run after writer failure"),
            || {
                journal_committed = true;
                Ok(())
            },
        );
        assert!(matches!(result, Err(StoreError::Io(_))));
        assert!(!final_path.exists());
        assert!(!journal_committed);
        let stages = discover_staged_files(&final_path).unwrap();
        assert_eq!(stages.len(), 1);
        assert_eq!(fs::read(&stages[0]).unwrap(), b"partial encrypted stream");
        fs::remove_dir_all(d).unwrap();
    }
    #[test]
    fn new_streaming_promotion_never_overwrites_existing_destination() {
        let d = td();
        let final_path = d.join("existing-recording");
        fs::write(&final_path, b"original").unwrap();
        let mut journal_committed = false;
        let result = durable_promote_streaming_new(
            &final_path,
            |file| {
                file.write_all(b"replacement")?;
                Ok(())
            },
            |_| Ok(()),
            || {
                journal_committed = true;
                Ok(())
            },
        );
        assert!(matches!(result, Err(StoreError::DestinationExists)));
        assert_eq!(fs::read(&final_path).unwrap(), b"original");
        assert!(!journal_committed);
        assert!(discover_staged_files(&final_path).unwrap().is_empty());
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn new_streaming_promotion_creates_final_without_clobber() {
        let d = td();
        let final_path = d.join("new-recording");
        durable_promote_streaming_new(
            &final_path,
            |file| {
                file.write_all(b"new encrypted bytes")?;
                Ok(())
            },
            |stage| {
                assert_eq!(fs::read(stage)?, b"new encrypted bytes");
                Ok(())
            },
            || Ok(()),
        )
        .unwrap();
        assert_eq!(fs::read(&final_path).unwrap(), b"new encrypted bytes");
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn injected_enospc_after_partial_stage_write_preserves_bytes_and_never_commits() {
        let d = td();
        let final_path = d.join("enospc-recording");
        let mut journal_committed = false;
        let result = durable_promote_streaming_new(
            &final_path,
            |file| {
                file.write_all(b"durable-prefix-before-enospc")?;
                Err(StoreError::Io(io::Error::new(
                    io::ErrorKind::StorageFull,
                    "injected ENOSPC",
                )))
            },
            |_| panic!("verification must not run after ENOSPC"),
            || {
                journal_committed = true;
                Ok(())
            },
        );
        assert!(
            matches!(result, Err(StoreError::Io(ref error)) if error.kind() == io::ErrorKind::StorageFull)
        );
        assert!(!final_path.exists());
        assert!(!journal_committed);
        let stages = discover_staged_files(&final_path).unwrap();
        assert_eq!(stages.len(), 1);
        assert_eq!(
            fs::read(&stages[0]).unwrap(),
            b"durable-prefix-before-enospc"
        );
        assert_eq!(
            inspect_recovery(&final_path, &stages[0]),
            RecoveryState::StagedOnly
        );
        assert_eq!(
            reconciliation_action(RecoveryState::StagedOnly, false),
            ReconciliationAction::ValidateAndRecoverStage
        );
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn crash_cut_after_verified_publish_before_journal_commit_is_idempotently_visible() {
        let d = td();
        let final_path = d.join("crash-cut-recording");
        let mut first_commit_called = false;
        let result = durable_promote_streaming_new(
            &final_path,
            |file| {
                file.write_all(b"verified-encrypted-stage")?;
                Ok(())
            },
            |stage| {
                assert_eq!(fs::read(stage)?, b"verified-encrypted-stage");
                Ok(())
            },
            || {
                first_commit_called = true;
                Err(StoreError::JournalCommitPending)
            },
        );
        assert!(matches!(result, Err(StoreError::JournalCommitPending)));
        assert!(first_commit_called);
        assert_eq!(fs::read(&final_path).unwrap(), b"verified-encrypted-stage");
        assert_eq!(
            reconciliation_action(RecoveryState::FinalPresent, false),
            ReconciliationAction::AppendMissingJournalCommit
        );
        // Reconciliation is observational and preserves the final artifact.
        assert_eq!(fs::read(&final_path).unwrap(), b"verified-encrypted-stage");
        fs::remove_dir_all(d).unwrap();
    }

    #[test]
    fn repeated_crash_window_reconciliation_is_stable_and_non_destructive() {
        let d = td();
        let final_path = d.join("reconciled-recording");
        fs::write(&final_path, b"authenticated-ciphertext-candidate").unwrap();
        let observed = fs::read(&final_path).unwrap();
        let first = reconciliation_action(RecoveryState::FinalPresent, false);
        let second = reconciliation_action(RecoveryState::FinalPresent, false);
        assert_eq!(first, ReconciliationAction::AppendMissingJournalCommit);
        assert_eq!(second, first);
        assert_eq!(fs::read(&final_path).unwrap(), observed);
        fs::remove_dir_all(d).unwrap();
    }
}
