# SQRecorder — ORD-G-004 current project state

Audit date: 2026-11-29. Evidence sourced from GitHub REST commit/PR/Actions records and current repository files. No local checkout or physical device was available.

## Exact refs
| Ref | Exact SHA at final sync |
|---|---|
| Main, last synchronized parent | `42545291b41cb7e5615130760f63c03036810b12` |
| B4/B5 controlled candidate / PR #7 | `897cde0a5e5df261a379a1b4e9c229ed42e1c363` |
| PR #2 head | `d2a2489fe533a4b751fdcd5786977fd1b7687627` |
This state commit advances main; final resulting main SHA is returned in the execution report.

## ORD-G-004 commits and governance
- Missing main governance files created: AGENTS `81d3bae73427581e6f844cb9355ec28c72fab7df`; ORDERS `358971432416ebaf56f32cc9a4bcb95db4f7424a`; AMENDMENTS `28c1ddebe2012bcded4792277e3e8549e7150bbb`; REVIEWS `24382061ef83272fac947ea0ac058d60243d8eba`; MASTER_PLAN noncanonical placeholder `81094dfb2762f0a7e65b28ff5aa54fe78e0318df`.
- README corrected: `75fa18d36120eb16edf7832491a9ad81e5eab4d9`. Main accurately describes Rust-only foundation; Android/KMP code is candidate PR work; planned features are not shipped claims.
- ORD-G-003 disclosure: `docs/audit/ORD-G-003-disclosure.md`, 16 numbered sections; latest head/status overlay commit `1c8494821ca31036ff5be80a59dc70813d84f0e0`.
- Complete Git commit ledger: `docs/ledger/ORD-G-004-commit-ledger.md`. Includes 39-commit main snapshot plus exact later main commit metadata, all 218 PR #2 commits and all 344 PR #7 candidate-exclusive commits with real Git author dates/author/subject. PR #7 count reconstructed from full candidate history 559 minus B4 base history 219 = 344, matching GitHub PR metadata despite REST PR-commit listing cap.
- ORD-G-004 execution outcome in `docs/ORDERS.md`; evidence review in `docs/REVIEWS.md`.
- Canonical planner ORD-G-001, original MASTER_PLAN and A1–A33 are UNKNOWN/not present. Bootstrap explicitly avoids fabricating canonical plan text.

## Exact-head CI — PR #7 candidate SHA 897cde0
| Workflow | Run | Last observed status |
|---|---:|---|
| Rust contract validation | `46207110679` | PASS |
| Cross-platform Rust/KMP matrix | `46207110663` | PASS |
| Android Vault/app/API emulator | `46207110610` | PENDING/QUEUED; no conclusion |

Rust and matrix passed on exact candidate SHA. Android workflow is still pending on that SHA; acceptance is not closed.

## API23 repeated failure and workflow correction
- Previous candidate `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`: Android run `46158629178`, attempts 1 and 2 both failed before any API23 test ran (0 tests).
- Exact attempt-2 log: `Failed to install split APK(s)`; `pm install-create -r -t -S 2703868` returned `Could not access the Package Manager. Is the system running?`; emulator cleanup `DELETE_FAILED_INTERNAL_ERROR`.
- Confirmed proximate cause: API23 emulator Package Manager/install session unavailable. Underlying system_server/AVD cause UNKNOWN; boot/state instability is a hypothesis, not proven product-code defect.
- Workflow-only fix: `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0`. Captures Gradle output, bounded reboot/PM health check and one retry only for this exact install failure; other test failures remain fail-fast. Evidence commits `efd29ed288084c3e001c05360e482cb873accfbe`, `897cde0a5e5df261a379a1b4e9c229ed42e1c363`. Latest Android run 46207110610 is pending, so fix runtime validation is pending.
- Locally verified the recovery shell syntax with `bash -n` PASS; not a substitute for GitHub emulator execution.

## PR states and checks
- PR #2: open/draft/unmerged, head `d2a2489`. Rust `46125029075` PASS; matrix `46125029025` PASS; Android `46125029053` PASS.
- PR #7: open/draft/unmerged, head `897cde0`, 344 commits. Rust `46207110679` PASS; matrix `46207110663` PASS; Android `46207110610` pending.
- No merges, contract changes, gate waivers, or release acceptance.

## Remaining release blockers
Authenticated SQJ→SQVE v2 finalization/recovery; complete crash/fault matrix; independent cryptographic/security review; physical Android device validation; Apple and other platform app/provider gates; signing/SBOM/provenance/reproducible release; canonical planner orders. Batch percentages and ETA: UNKNOWN without a verified denominator or approved schedule.

## Planner questions
1. Restore/confirm canonical ORD-G-001, MASTER_PLAN and A1–A33.
2. Confirm first-release platform gates beyond Android.
3. Confirm SQMOTION/splash scope.
4. Review API23 PM failure classification after the corrected workflow run.
5. Supply independent crypto review and physical-device acceptance criteria.

## Ledger snapshot commit
Last ledger commit before this state update: `42545291b41cb7e5615130760f63c03036810b12`, 2026-11-29T00:38:13Z, Bannerism1, `docs(ledger): record ORD-G-004 state and current disclosure commits`. This state commit is the final main SHA reported by GitHub.


## ORD-G-006 — exact-head implementation status (2026-11-29)

Planner-of-record: QWEN-PRIME. PR #7 remains open/draft/unmerged; no merges.

Candidate head at this checkpoint: 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a.

### Exact-head CI
- Rust run 46209992518: SUCCESS on exact SHA (cargo fmt, native ABI C/C++ layout, workspace tests, Clippy).
- Cross-platform run 46209992496: IN_PROGRESS at last poll.
- Android Vault/API23 run 46209992508: PENDING at last poll.
- API23 prior run 46207110610 failed before API23 tests due exact /usr/bin/sh function-declaration EOF; not a crypto/product failure. Shell script isolation committed, bash -n passed locally. No two-run API23 acceptance yet.

### Implemented / committed during ORD-G-006
- API23 bounded retry script + workflow step and script path filters.
- SQMOTION v1 normative state/transition/reduced-motion/isolation contract; Splash Video V1 manifest schema (JSON parsed after escape correction).
- Fault matrix, ENOSPC and publish-before-journal crash-cut tests, repeated non-destructive reconciliation test.
- SQVE sink repeated-finalize retry behavior and truncated terminal ciphertext rejection test.
- Crypto self-audit and execution record with source blob evidence.

### P0 blockers, not accepted
- CaptureForegroundService still uses its own hard-link publication; no integrated core durable-store finalizer.
- SQAC authenticated checkpoint coordinator is present but not wired to the service finalization; anchor is not yet bound to the published SQVE identity + terminal SQJ record.
- Startup journal/artifact scan is read-only; authenticated recovery and crash-window reconciliation remain incomplete.
- Legacy migration preservation, full fault matrix exact-head outputs, independent crypto review, owner physical-device QA remain pending.
- Tracked executable mode of the new shell script was not verified through the GitHub file patch; workflow invokes it explicitly via bash.

### Next
Wait for exact-head matrix/Android runs; diagnose any failure and commit only root-cause corrections. Then refresh disclosure and ledger to completed run conclusions. Planner must clarify how authenticated SQAC signing/recovery is authorized for the current encrypt-only capture flow without bypassing the locked authentication boundary.


## ORD-G-006 exact-head CI delta

At candidate SHA 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a, Rust run 46209992518 and cross-platform run 46209992496 both completed SUCCESS (six platform jobs green). Android run 46209992508 remained PENDING/QUEUED at last poll. No API23 pass or two-run acceptance is recorded. The only Rust failure on previous candidate SHA 8173830cccd661ff8eba40442bc692548d5147d2 was cargo fmt --check; corrected in 8c176f3e and verified green.


## ORD-G-006 final candidate head (latest)

Final candidate SHA bb6f0bf8e724bf7415365bd67287052453a84043. Git tree verification confirms .github/scripts/api23-vault-gate.sh mode 100755. Final exact-SHA workflow IDs: Rust 46210234248 IN_PROGRESS; cross-platform 46210234183 QUEUED; Android 46210234217 PENDING. Earlier SHA 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a passed Rust and the 6-job matrix, but that is not final-head evidence. API23 two-run acceptance and G6-2 authenticated finalization/recovery remain open.


## ORD-G-007 checkpoint (latest candidate 218ba5925bf4f62d74688c7a8be031863b2f99ed)

- G7-1 failure confirmed at run 46210234217/job 141182891076/step "Assemble Android recorder application and run unit tests": Kotlin compile unresolved pcmBytes + Unit/Long mismatch in SQVE sink; no unit tests ran.
- Source fix commit 5ebd0c3a98eaa3412333299a4585a1ca79af5570. Android rerun 46211125233 was IN_PROGRESS at last poll on the fix SHA.
- Common anchor-state model and orthogonality test commits: 20b47104b0197eba250a1443ff1b05d1d7cc78a5, fd121cbc6207f1fb352e99526fda1fe0460e785b.
- Threat model R6 commit: 218ba5925bf4f62d74688c7a8be031863b2f99ed.
- Remaining G7-2/G7-4 are not complete: publish commitment not in SQVE manifest + terminal SQJ; service still direct-publishes and coordinator isn't wired; auth-open issuance and deferred seal recovery absent; legacy v1 fixture migration absent; crash cut after publish-before-anchor, ENOSPC during anchor, and force-stop tests absent.
- G7-5 exact final SHA and two same-SHA consecutive Android green runs not started/accepted because implementation remains incomplete. PR #7 stays draft/open/unmerged.


## ORD-G-007 latest evidence amendment

ORD-G-007 latest candidate SHA 28d1c27c07465fddab06535f46fa05cf43bbb752. Crypto self-audit updated with R1 commitment NOT IMPLEMENTED, auth-open context integration absent, UI anchor-state wiring absent, and authenticated recovery absent. G7-1 fix commit 5ebd0c3; run 46211125233 was IN_PROGRESS at last query. Documentation-only latest head has no CI run. PR #7 draft/open/unmerged.
