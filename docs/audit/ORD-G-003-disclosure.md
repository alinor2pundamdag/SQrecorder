# ORD-G-003 — Complete Information Disclosure (current sync)

Audit refresh: 2026-11-29 (GitHub API metadata, UTC timestamps). This is a remote GitHub inspection; no local checkout/build was available. It supersedes the prior stale snapshot for current-head status while preserving its original historical audit.

## 1. Physical artifact inventory
- Main HEAD before this report: `75fa18d36120eb16edf7832491a9ad81e5eab4d9`; tree: 19 entries / 13 blobs after governance and README correction.
- Controlled candidate HEAD: `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`; tree: 228 entries / 120 blobs.
- Main contains Rust journal source, Cargo/workflow/license/README and documentation; no Android/KMP app source in main.
- Candidate contains Rust core, Android app/capture/Vault code, KMP modules, protocols, CI, and governance.
- Exact binary/media inventory: tree was inspected; APK/release artifact/splash MP4/model binaries: NONE observed. Full file-level inventory/hash: the prior source report has it; this current refresh does not claim a fresh local filesystem inventory. Git mtime: UNKNOWN.

## 2. Governance status
Main was missing all six required files. ORD-G-004 bootstrap committed them to main:
- AGENTS.md `81d3bae73427581e6f844cb9355ec28c72fab7df`
- docs/ORDERS.md `358971432416ebaf56f32cc9a4bcb95db4f7424a`
- docs/AMENDMENTS.md `28c1ddebe2012bcded4792277e3e8549e7150bbb`
- docs/REVIEWS.md `24382061ef83272fac947ea0ac058d60243d8eba`
- docs/MASTER_PLAN.md `81094dfb2762f0a7e65b28ff5aa54fe78e0318df`
- docs/PROJECT_STATE.md and this refreshed disclosure are being added in this execution.
Original ORD-G-001, planner-authored master plan, and A1–A33 canonical texts: UNKNOWN/not present in inspected candidate record. Bootstrap placeholders explicitly do not invent them.

## 3. Batch matrix (B0–B14)
Use candidate `docs/implementation/batch-roadmap.md` and existing validation evidence; this status is engineering estimate, not planner acceptance:
- B0 audit/governance sync: DONE for this order; governance and README now committed on main.
- B1 build foundation: PARTIAL; reproducible official wrapper/build provenance not evidenced.
- B2 native ABI/PCM: PARTIAL; Rust contracts pass, complete platform runtime acceptance unknown.
- B3 KMP/domain: PARTIAL; candidate code and cross-platform CI exist, integration acceptance incomplete.
- B4 journal/Vault/durable storage: IMPLEMENTED slices, RELEASE BLOCKED; authenticated finalization/recovery and security review remain.
- B5 Android: IMPLEMENTED slices, RELEASE BLOCKED; API23 emulator gate failed then rerun attempt 2 pending at audit time; physical device untested.
- B6 DSP: PARTIAL; primitives exist, integrated quality/resource evidence unknown.
- B7 model/capability management: PARTIAL; code/docs exist, signed install/trust flow not release-verified.
- B8 recovery/UI integration: PARTIAL; no release acceptance.
- B9 Wear OS: NOT STARTED as installable app/device acceptance.
- B10 Windows: core/platform primitives exist; app/package/device acceptance NONE.
- B11 editing/export: NOT STARTED as complete user feature.
- B12 fault/compatibility matrix: PARTIAL; CI matrix green, complete crash/fault/device matrix not evidenced.
- B13 release pipeline: PARTIAL; CI exists, signed release/SBOM/provenance missing.
- B14 independent release audit: NOT COMPLETE.
Percentages/dates per batch: UNKNOWN; no reliable denominator or schedule evidence.

## 4. Contract inventory
- Native ABI/PCM v1, SQJ v1, SQVE v2, KMP domain/capability contracts are tracked in candidate source/docs.
- SQVE v2 is the locked current write/finalization target; v1 is legacy read/verification only.
- SQMOTION v1 normative contract: NONE found in current main/candidate record.
- Splash video manifest/asset contract: NONE found as tracked implementation asset.
- Completion estimate is not a verified metric; source and tests exist, but production provider/device and independent crypto acceptance remain open.

## 5. Code inventory
- Main: Rust session-journal crate and workflow/docs foundation only; no installable app.
- Candidate: Rust crates for ABI/audio/vault/journal/durable-store/Windows primitives; KMP domain/capability/model modules; Android app and Android Vault adapter/capture/journal/checkpoint/SQVE sink.
- Measured LOC: UNKNOWN (no local checkout/LOC tool run).
- Compile: candidate Rust and cross-platform workflows pass exact b13c09f; Android app assemble/unit + API36 bridge pass in the same run, API23 fails.
- Stubs/TODO scan: NONE run; stub count UNKNOWN.

## 6. Test inventory
- Rust contract workflow: PASS on candidate exact SHA b13c09f.
- Cross-platform matrix: PASS, six jobs (Rust and KMP on Linux/macOS/Windows) on exact b13c09f.
- Android app unit/assemble and Vault host tests: PASS in run 46158629178 attempt 1; API36 bridge PASS.
- API23 connected test: FAILED at test APK installation before test execution (0 tests started); attempt 2 is being rerun.
- Test totals/coverage: UNKNOWN. Physical-device test results: NONE.

## 7. CI/build/release
Candidate exact-head run IDs:
- Rust `46158629269`: SUCCESS, SHA `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`.
- Cross-platform `46158629266`: SUCCESS, 6/6 jobs, same SHA.
- Android `46158629178`: attempt 1 FAILURE; attempt 2 initiated by implementer and IN_PROGRESS at last query, same SHA. Job `141170202681`.
Failure evidence (attempt 1/job `141022338279`): `Failed to install split APK(s)`; `Failed to create install session with 'pm install-create -r -t -S 2703865'`; `Could not access the Package Manager. Is the system running?`; cleanup `DELETE_FAILED_INTERNAL_ERROR`; API23 reports 0 tests. This is an emulator/package-manager/install-stage failure; product-code root cause is NOT proven. Hypothesis: emulator PM/service or package install state instability; retry/clean boot diagnostics are required before attributing.
Release signing, signed artifact, SBOM, reproducible provenance: NONE verified.

## 8. Deviation register
- SQVE v2 current-write / v1 read-only compatibility is recorded in candidate ADR and directives.
- Android-first implementation sequencing follows user project direction.
- Canonical planner master plan and A1–A33 absent; complete deviation reconciliation UNKNOWN.
- ORD-G-004 changed governance and README evidence only; no crypto/protocol/PCM/ABI/journal/batch contract was changed.

## 9. Undelivered promises
- No shipped/release-ready SQRecorder app or official installer verified.
- No full multi-platform app suite, Wear OS/iOS/Windows/macOS/Linux app acceptance.
- No physical Android device sign-off.
- No complete authenticated journal-to-encrypted-finalization recovery release gate.
- Diarization, live transcription, translation, nine-style widget matrix, continuous mic continuity: not claimed implemented/released; main README now marks them planned/unspecified.
- Splash MP4/manifest and SQMOTION normative package: NONE tracked.

## 10. Assets and licenses
- Root LICENSE: Apache-2.0 text; Cargo license metadata present.
- Splash/video/logo/model/release binaries: NONE observed in inspected trees.
- Dependency-wide license/NC audit, asset provenance, signed model artifact inventory: NONE/UNKNOWN.

## 11. Timeline
Git commit author timestamps are the chronology authority. Main has 22 commits after ORD-G-004's six governance/README commits (original main history had 16); candidate PR #7 head b13c09f dated 2026-11-28T15:12:22Z. Main latest ORD-G-004 commits dated 2026-11-29T00:27:46Z–00:28:03Z UTC. Full available commit ledger: `docs/PROJECT_STATE.md` and linked ledger entries. Chat memory is not used as commit chronology.

## 12. Debt/risk
P0: API23 RSA V2 provider gate remains unresolved until attempt 2 closes; do not modify crypto contract based on emulator infrastructure failure alone.
P0: end-to-end SQJ/SQAC/SQVE authenticated finalization/recovery acceptance and independent cryptographic review.
P0: physical Android microphone, permission, interruption, storage, process-death and recovery acceptance.
P1: crash-cut/ENOSPC/force-stop/sink/queue fault matrix.
P1: other platform providers/apps and device matrix.
P1: signing, SBOM, provenance/reproducible release.
P1: canonical planner order/master plan/A1–A33 missing.

## 13. In-flight
- API23 workflow rerun attempt 2: run 46158629178, job 141170202681, exact SHA b13c09f, last observed IN_PROGRESS.
- Governance/README changes are committed to main; candidate PR remains separate.
- Local workspace/build: NONE; all verification here was GitHub API inspection.
- No merge performed.

## 14. Remaining-to-release (dependency order)
1. Finish attempt-2 API23 gate; capture full PM/emulator diagnostics if failure persists.
2. Re-run any workflow invalidated by new source commit on one exact final SHA.
3. Close authenticated SQJ → SQVE v2 finalize, durable publish, journal completion and idempotent recovery.
4. Complete crash/fault matrix and independent crypto/security review.
5. Run Android API matrix and physical-device tests.
6. Implement/verify each planner-approved platform target/provider.
7. Close release signing/SBOM/provenance/reproducible build.
8. Restore canonical ORD-G-001/master plan/A1–A33; planner review.
9. Final diff/evidence audit, user device sign-off, then explicit merge/release authorization.

## 15. Blockers and planner questions
- Supply canonical ORD-G-001, MASTER_PLAN and A1–A33 source/approval.
- Confirm which non-Android platforms are gates for the first official release versus later batches.
- Confirm scope/priority of SQMOTION and splash package.
- Planner security review and acceptance criteria for API23 and physical device.
- API23 failure is not yet classified as source defect or CI infrastructure; current evidence supports install/Package Manager failure only.

## 16. Evidence appendix
- Main HEAD after README/governance writes: `75fa18d36120eb16edf7832491a9ad81e5eab4d9` (verify again after disclosure/state commits).
- Candidate HEAD: `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`.
- PR #2: open/draft/unmerged, head `d2a2489fe533a4b751fdcd5786977fd1b7687627`.
- PR #7: open/draft/unmerged, head b13c09f.
- CI links: [Rust 46158629269](https://github.com/alinor2pundamdag/SQrecorder/actions/runs/46158629269), [matrix 46158629266](https://github.com/alinor2pundamdag/SQrecorder/actions/runs/46158629266), [Android 46158629178](https://github.com/alinor2pundamdag/SQrecorder/actions/runs/46158629178).
- No local build/test, physical device, independent review, signing or release evidence claimed.


## ORD-G-004 refresh — current exact-head overlay (2026-11-29)

This overlay supersedes the earlier section 16 main-SHA snapshot above:
- Main HEAD immediately before this overlay commit: `00d457556a692f061e9295cf8a21b2b19bfa30ff` (the state ledger commit). The overlay's own Git commit is the next main HEAD; see the completion report and Git metadata.
- Candidate HEAD remains `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`.
- PR #2 is open/draft/unmerged at `d2a2489fe533a4b751fdcd5786977fd1b7687627`; PR #7 open/draft/unmerged at b13c09f.
- Exact candidate Rust run `46158629269` PASS and matrix `46158629266` PASS (6/6). Android run `46158629178` attempt 1 failed API23 emulator package installation; attempt 2/job `141170202681` was still IN_PROGRESS at last API query. Do not report green until final conclusion.
- Governance bootstrap and README commits are on main; original ORD-G-001/master-plan/A1–A33 remain unavailable and explicitly noncanonical.
- No merge, protocol change, physical-device acceptance, security-review signoff, or release approval occurred.


## Final ORD-G-004 head refresh — 2026-11-29

This latest overlay supersedes earlier main-head values in section 16:
- Main HEAD immediately before this disclosure update: `018e2dada949a4fd7e0f4f0111b7511c958a729f`; the update's returned commit becomes the next main HEAD.
- Candidate PR #7 exact head: `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`; PR open/draft/unmerged.
- PR #2 exact head: `d2a2489fe533a4b751fdcd5786977fd1b7687627`; exact-head runs Rust `46125029075` PASS, matrix `46125029025` PASS, Android `46125029053` PASS. PR remains open/draft/unmerged.
- PR #7 exact-head Rust `46158629269` PASS and matrix `46158629266` PASS 6/6. Android `46158629178` attempt 2/job `141170202681` last observed IN_PROGRESS at API36 emulator bridge step; API23 step not yet reached. Attempt 1 failed before test start at API23 APK install/Package Manager. This overlay does not claim attempt 2 passed.
- Main governance and README honesty commits are in place; canonical ORD-G-001, master plan and A1–A33 remain UNKNOWN.
- Acceptance remains blocked: authenticated lifecycle/recovery, complete fault matrix, independent security review, physical device, and platform/release gates. No PR merged or contract changed.


## Snapshot commit note — ORD-G-004 completion

- The repository main ref at the start of this final disclosure snapshot was `60affce57ae7fc33ab73a642cf3522447d08c230`. This disclosure update is a docs-only commit and becomes main's next SHA; subsequent ledger/state commits record its metadata. The final main SHA is the exact `docs/PROJECT_STATE.md` commit reported by GitHub at order completion.
- Candidate branch remains exact `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`.
- PR #7 Android retry attempt 2 remains in progress at API36 emulator bridge; API23 stage pending. Do not close the gate from the earlier attempt or report attempt 2 success prematurely.


## Candidate workflow-correction snapshot — 2026-11-29

- Current candidate head after the API23 workflow fix and evidence commits: `897cde0a5e5df261a379a1b4e9c229ed42e1c363` (PR #7, 344 commits, open/draft/unmerged).
- Workflow fix `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0` is CI-only: on the exact Package Manager APK-install error, bounded reboot/PM check and one retry; other test failures remain fail-fast. No product/crypto contract changed.
- Exact-head workflows on 897cde are newly triggered: Android `46207110610` pending; cross-platform `46207110663` queued; Rust `46207110679` in progress. No new-head PASS claimed yet.
- API23 attempt 2 on previous SHA b13c09f also failed at install with the same PM error; 0 tests started. The failure's proximate layer is confirmed, underlying system-server/AVD cause UNKNOWN. Latest exact-head rerun must verify the bounded diagnostic/recovery path.
- Current main HEAD immediately before this disclosure overlay: `52c03ea619c6dfd9017dde79722d035fee3155ba`; this disclosure commit advances main. The final state commit SHA is recorded in the final completion report.
- Release gates, physical-device and independent review remain open. PRs remain draft/open/unmerged.


## Exact-head CI refresh — ORD-G-004 (2026-11-29)

- Main ref before this disclosure update: `1ad3d49a0d1259d69093d3bbaa3748a861b59ed9`; this docs commit advances main and its metadata is added to the current ledger continuation.
- Candidate head: `897cde0a5e5df261a379a1b4e9c229ed42e1c363` (PR #7, open/draft/unmerged).
- Exact candidate Rust run `46207110679`: PASS; cross-platform matrix `46207110663`: PASS; Android Vault `46207110610`: PENDING/QUEUED at last query.
- API23 previous-head failures (attempts 1 and 2) are confirmed Package Manager APK-install failures before tests (0 tests). CI-only bounded reboot/PM health/diagnostic correction is commit `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0`; current Android run will verify it. Workflow recovery shell passed local `bash -n`; no emulator pass yet.
- Current PR #2 exact head has all three runs PASS; PR #2 and #7 remain draft/open/unmerged. No merge/release acceptance or contract change.


## ORD-G-006 execution overlay — candidate exact SHA 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a

This overlay updates status only; it does not supersede or waive any of the 16 underlying disclosure sections.

- PR #7 candidate SHA: 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a; PR remains OPEN / DRAFT / UNMERGED.
- G6-1 CI shell split fix committed (script + workflow). API23 prior run 46207110610/job 141173880326 failed before test execution with exact /usr/bin/sh function-declaration EOF; local bash -n passed. No product crypto failure was observed.
- G6-2 source audit: encrypted chunk writer and append-only SQJ exist; sink repeated-finalize and truncated-final-chunk tests added. P0 remains OPEN: CaptureForegroundService is not integrated with the Rust durable publisher or SQAC signed-anchor coordinator; startup recovery remains read-only; migration preservation and authenticated crash recovery lack proof.
- G6-3 added ENOSPC and publish-before-journal crash-cut Rust tests plus a fault matrix. Native queue overflow/contended-producer tests exist. Exact-head outputs pending at this overlay.
- G6-4 SQMOTION v1 spec and Splash Video V1 JSON schema committed; JSON schema was parsed after regex escape correction. No video asset created.
- Exact final SHA checks: Rust run 46209992518 SUCCESS (rustfmt, native ABI C/C++ contracts, workspace tests, Clippy). Cross-platform run 46209992496 IN_PROGRESS. Android run 46209992508 PENDING/QUEUED. These are push-triggered runs on the exact SHA above.
- Two consecutive API23 green runs at the same final SHA are NOT established. The corrected Android workflow must complete; a distinct second run ID is still required.
- PR #2/#7 remain draft/open/unmerged. No device QA, independent crypto review, release acceptance or gate waiver is claimed.


## ORD-G-006 matrix completion — exact final candidate SHA

Candidate 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a:
- Rust run 46209992518 — SUCCESS.
- Cross-platform run 46209992496 — SUCCESS; all six jobs green (KMP Ubuntu/macOS/Windows + Rust Ubuntu/macOS/Windows).
- Android run 46209992508 — PENDING/QUEUED at last poll. API23 stage has not yet provided a conclusion.
No final acceptance: Android exact-head gate, two consecutive API23 green run IDs, security integration, physical device and independent review remain open.


## ORD-G-006 final candidate SHA and workflow fan-out

Latest candidate exact SHA: bb6f0bf8e724bf7415365bd67287052453a84043. The API23 gate script is tracked mode 100755 at commit 1de67f700f75a52fe9041c9ed1d0aafb9728ad91; the following source commit is the final SHA and triggered all required workflow families.
- Rust run 46210234248 — IN_PROGRESS.
- Cross-platform run 46210234183 — QUEUED.
- Android Vault/API23 run 46210234217 — PENDING.
Prior SHA 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a had Rust + all six matrix jobs green, but those results do not substitute for exact final SHA checks. No final API23 pass or second run ID yet.


## ORD-G-007 implementation checkpoint (candidate as of this disclosure)

- Failure run 46210234217 / job 141182891076: confirmed Kotlin source compile failure at SqveV2EncryptedWavSink.kt lines 54-56; exact failing step was Android app assembly + unit-test task, before tests/report generation.
- Corrective source commit: 5ebd0c3a98eaa3412333299a4585a1ca79af5570. It moves repeat-finalization logic into finish(pcmBytes) and makes writePcm fail closed after finalize. Android rerun 46211125233 on that SHA was IN_PROGRESS at last poll.
- Anchor-state common contract commit 20b47104b0197eba250a1443ff1b05d1d7cc78a5; orthogonality tests fd121cbc6207f1fb352e99526fda1fe0460e785b.
- R6 threat model commit 218ba5925bf4f62d74688c7a8be031863b2f99ed.
- R1/R2 commitment persistence, finalization coordinator wiring, auth-open context integration, legacy fixture migration, authenticated crash-window recovery, full final-SHA gate and two Android greens remain NOT ACCEPTED / incomplete. No release gate inferred from documentation commits.


## ORD-G-007 latest evidence amendment

ORD-G-007 latest candidate SHA 28d1c27c07465fddab06535f46fa05cf43bbb752. Candidate contains compile fix 5ebd0c3a98eaa3412333299a4585a1ca79af5570, common anchor-state model/tests, R6 threat model, and G7 delta self-audit. The Android rerun 46211125233 on 5ebd0c3 was IN_PROGRESS at last poll. No workflows are triggered for documentation-only head 28d1c27. G7-2/G7-4 commitment and recovery implementation remains open; no exact final gate or two same-SHA Android green runs.
