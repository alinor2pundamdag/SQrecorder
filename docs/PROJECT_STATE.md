# SQRecorder — ORD-G-004 project state

Updated 2026-11-29 from GitHub repository, PR, commit and Actions APIs. Remote-only audit: no local checkout, Android device, or local build environment was available.

## Exact refs at final sync
| Ref | SHA | Notes |
|---|---|---|
| main (last synchronized parent) | `69cda6b64d70f101d9d45df7845f5e5d9998eeab` | This state update advances main; final resulting SHA is returned in the execution report. |
| `b4-b5-controlled-validation-candidate` | `897cde0a5e5df261a379a1b4e9c229ed42e1c363` | PR #7 current head, not merged. |
| PR #2 head | `d2a2489fe533a4b751fdcd5786977fd1b7687627` | B4 foundation PR, not merged. |

## ORD-G-004 work completed
- Main governance bootstrap: AGENTS `81d3bae73427581e6f844cb9355ec28c72fab7df`; ORDERS `358971432416ebaf56f32cc9a4bcb95db4f7424a`; AMENDMENTS `28c1ddebe2012bcded4792277e3e8549e7150bbb`; REVIEWS `24382061ef83272fac947ea0ac058d60243d8eba`; MASTER_PLAN placeholder `81094dfb2762f0a7e65b28ff5aa54fe78e0318df`.
- Main README factual rewrite: `75fa18d36120eb16edf7832491a9ad81e5eab4d9`. Clearly separates Rust-only main from Android/KMP candidate code; no false shipped features.
- Current 16-section ORD-G-003 report: `docs/audit/ORD-G-003-disclosure.md`, refreshed through candidate SHA 897cde0.
- Complete Git metadata ledger: `docs/ledger/ORD-G-004-commit-ledger.md`: current main history snapshot, all 218 PR #2 commits, all 344 PR #7 candidate-exclusive commits, exact author date/author/subject. PR7 set was reconstructed by branch-history difference (559 candidate commits minus 219 B4-base history = 344), matching GitHub PR metadata; not truncated to REST's 250-commit PR endpoint.
- ORD-G-004 execution/review appended to `docs/ORDERS.md` and `docs/REVIEWS.md`. Commit chronology comes from Git metadata, not chat memory.

## Governance unknowns
Original canonical ORD-G-001, planner-authored MASTER_PLAN and A1–A33 are not present in inspected repository records. They are explicitly marked UNKNOWN/noncanonical; none were fabricated. Planner input remains required.

## Exact-head CI — candidate SHA 897cde0
| Workflow | Run | Last observed conclusion/status |
|---|---:|---|
| Rust contract validation | `46207110679` | PASS |
| Cross-platform Rust/KMP matrix | `46207110663` | IN_PROGRESS |
| Android Vault/app/API emulator | `46207110610` | PENDING |

No acceptance claim until all three finish on this exact SHA.

## API23 failure, root cause, correction
Previous candidate SHA `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`:
- Android run `46158629178`, attempts 1 and 2 both failed at API23 connected AndroidTest APK installation, before test execution (0 tests).
- Exact attempt-2 log: `Failed to install split APK(s)`; `pm install-create -r -t -S 2703868` returned `Could not access the Package Manager. Is the system running?`; cleanup `DELETE_FAILED_INTERNAL_ERROR`.
- Proximate cause confirmed: API23 emulator Package Manager/install-session unavailable. Deeper system_server/AVD cause UNKNOWN; boot/state instability is a hypothesis, not a source-code diagnosis.
- CI-only correction commit `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0`: logs failure, performs one bounded emulator reboot + PM health check, retries only this exact install infrastructure signature; all other test failures remain fail-fast. Evidence commits `efd29ed288084c3e001c05360e482cb873accfbe`, `897cde0a5e5df261a379a1b4e9c229ed42e1c363`. New exact-head Android run is pending; fix is not yet CI-verified.

## PR state and checks
- PR #2: open/draft/unmerged. Exact head `d2a2489`; Rust `46125029075` PASS, matrix `46125029025` PASS, Android `46125029053` PASS on that head.
- PR #7: open/draft/unmerged. Exact head `897cde0`; Rust `46207110679` PASS, matrix `46207110663` in progress, Android `46207110610` pending.
- No merge, release approval, or acceptance gate waiver.

## Release status and remaining work
**NOT 100% / NOT release-ready.** Need exact-head matrix + Android API23 retry gate; authenticated SQJ→SQVE v2 finalization/recovery; crash/fault matrix; independent crypto review; physical Android device validation; Apple and other platform app/provider acceptance; signing/SBOM/provenance/reproducible release; canonical planner governance. Batch percentages/ETA UNKNOWN because no approved denominator/schedule was verified.

## Planner questions
1. Restore/confirm canonical ORD-G-001, MASTER_PLAN and A1–A33.
2. Confirm first-release platform gates beyond Android.
3. Confirm SQMOTION/splash release scope.
4. Review API23 failure classification after workflow correction.
5. Provide independent crypto review and physical-device acceptance criteria.

## Log-access failure record
Earlier active-run log fetch returned GitHub 404 `BlobNotFound: The specified blob does not exist`; hypothesis was logs are published only after completion. The run later completed and logs were retrieved successfully. No silent workaround was applied.

## Main commit-ledger checkpoint
Latest ledger commit before this state update: `69cda6b64d70f101d9d45df7845f5e5d9998eeab` (2026-11-29T00:36:51Z, Bannerism1, `docs(ledger): record ORD-G-004 order and review commit metadata`). This state commit becomes the final main SHA and is listed in the execution report.
