# SQRecorder — Project State / Evidence Ledger

Updated: 2026-11-29, from GitHub commit/workflow metadata. This is a remote repository audit; no local checkout or device is attached.

## Exact repository heads (sync order ORD-G-004)
| Ref | Exact SHA | State |
|---|---|---|
| `main` | `b238b5ef0f5a063979f3875c737905d981876350` | Last synchronized HEAD before this final state update; this state commit will advance main. |
| `b4-b5-controlled-validation-candidate` | `b13c09faffc3ff46f23d4a91d531bca03ae7bb83` | PR #7 head; not merged. |

Git metadata date authority: main's pre-state commit `1ca46e8413759e595c94b49f3df9444c02bf0ee7` was authored 2026-11-27T05:55:25Z. ORD-G-004 documentation commits are dated 2026-11-29T00:27:46Z–00:28:03Z. The full exact main linear history (23 commits), subsequent ORD-G-004 main commits through `52e8f7cada13547d57cd4a5f1aa2e1ae1850c969`, and the 32 candidate commits newer than stale anchor `5806f784325e4e7fda7b7ec566ca6ae1ad04190e` are recorded in `docs/ledger/ORD-G-004-commit-ledger.md`.

## ORD-G-004 execution record
- Governance bootstrap on main: AGENTS `81d3bae73427581e6f844cb9355ec28c72fab7df`; ORDERS `358971432416ebaf56f32cc9a4bcb95db4f7424a`; AMENDMENTS `28c1ddebe2012bcded4792277e3e8549e7150bbb`; REVIEWS `24382061ef83272fac947ea0ac058d60243d8eba`; MASTER_PLAN placeholder `81094dfb2762f0a7e65b28ff5aa54fe78e0318df`.
- README honesty rewrite: `75fa18d36120eb16edf7832491a9ad81e5eab4d9`. It now separates Rust-only main from candidate branch KMP/Android work and removes false shipped-feature claims.
- Current 16-section ORD-G-003 disclosure committed on main: `653605ed31a06113111c1f9bc48d79003b3d890e`.
- Commit metadata ledger committed on main: `f8f6dd68dd3055ef89d1015f7b1e3d9209d0ed11`; ledger extensions `33b16221a93d0e6aaf9e0e6ea7b2c5e48419c200`, `018e2dada949a4fd7e0f4f0111b7511c958a729f`, `ea14c6cc13c16cf3645a1a220db3e0f03113ae40`, `a809476565575812ba1570dc2780128383b3b208`.
- Latest disclosure refresh: `eb45b51f0e7e2d5295ffe14a488f2db45bf5b0bd`.
- Original planner ORD-G-001, canonical master plan, A1–A33 source texts: UNKNOWN/not supplied. Files state this explicitly; no fabricated canonical plan or amendment.

## Exact-head CI truth (candidate SHA b13c09f)
| Workflow | Run ID | Conclusion | Evidence |
|---|---:|---|---|
| Rust contract validation | `46158629269` | SUCCESS | Exact candidate SHA |
| Cross-platform contract matrix | `46158629266` | SUCCESS, 6/6 jobs | Exact candidate SHA; Rust/KMP Linux/macOS/Windows |
| Android Vault | `46158629178` | Attempt 1 FAILURE; attempt 2 IN_PROGRESS (job 141170202681; through app assemble/unit and API emulator startup PASS; API36 bridge test still running, API23 step pending) | Exact candidate SHA; attempt-2 job `141170202681` |

Attempt 1 Android failure, job `141022338279`: API23 connected device test could not install the AndroidTest APK; log reports `Failed to create install session with pm install-create ...`, `Could not access the Package Manager. Is the system running?`, cleanup `DELETE_FAILED_INTERNAL_ERROR`, and 0 tests started. App assemble/unit and API36 bridge steps passed. Root cause is **not proven to be source code**. Hypothesis only: API23 emulator Package Manager/install-session state instability. Rerun/clean emulator diagnostics are required. No contract edit or workaround was made for this failure.

## PR evidence
- PR #2: open, draft, unmerged; head `d2a2489fe533a4b751fdcd5786977fd1b7687627`; base `main`.
- PR #7: open, draft, unmerged; head `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`; base `b4-hardening-approved-foundation`.
- No PR merged and no release acceptance granted.

## 16-section current disclosure
`docs/audit/ORD-G-003-disclosure.md` reflects the inspected main and candidate heads, current CI results and release blockers. It contains all ORD-G-003 sections 1–16; unknowns are explicit.

## Release status / remaining
**NOT 100% / NOT RELEASE-READY.** Android API23 gate must close on exact final SHA; authenticated SQJ→SQVE v2 finalization/recovery, crash/fault matrix, independent crypto review, physical-device tests, other platform providers/apps, signing/SBOM/provenance, and canonical planner governance remain open. Batch percentage/ETA: UNKNOWN; no defensible denominator/schedule available.

## Planner questions
1. Restore or confirm the canonical ORD-G-001, master plan, and A1–A33.
2. Confirm first-release platform gate scope beyond Android.
3. Confirm SQMOTION/splash deliverable scope and release batch.
4. Review the API23 emulator failure classification after attempt 2 and approve the acceptance evidence.
5. Provide/record independent crypto review and physical-device acceptance criteria.

## Ledger maintenance rule
Every main-history commit is enumerated in the linked commit ledger with Git author timestamp (UTC), author, SHA and exact subject. The ledger records the scoped candidate delta since the prior verified session anchor; it does not claim to inventory every commit on every branch. When this state file is updated, append the new commit metadata in a subsequent ledger/state update; do not fabricate timestamps or self-reference a commit before Git returns its SHA.


## ORD-G-004 live rerun update
GitHub attempt 2 run `46158629178`, job `141170202681`, exact SHA `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`. Latest job query showed steps 1–8 completed successfully (checkout, JDK, SDK, Gradle, Rust targets/JNI, Android host tests); step 9 Android app assemble/unit was IN_PROGRESS; emulator/API23 steps not yet started. No conclusion yet. Current main synchronized parent SHA before this state update: `33b16221a93d0e6aaf9e0e6ea7b2c5e48419c200`; resulting commit SHA is returned by GitHub and recorded in final report.


## ORD-G-004 final live check (last query)
- Current synchronized main parent: `ea14c6cc13c16cf3645a1a220db3e0f03113ae40`; final state commit advances main; exact resulting SHA is in the GitHub response/final report.
- Candidate PR #7 remains `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`.
- PR #2 exact-head checks at `d2a2489fe533a4b751fdcd5786977fd1b7687627`: Rust `46125029075` PASS; matrix `46125029025` PASS; Android `46125029053` PASS.
- PR #7 Android rerun attempt 2 `46158629178`, job `141170202681`, last queried IN_PROGRESS at API36 device test; API23 stage not yet reached. Do not label it PASS or final.
- Latest ledger extension commit metadata: `ea14c6cc13c16cf3645a1a220db3e0f03113ae40` — 2026-11-29T00:31:39Z, Bannerism1, `docs(ledger): record latest disclosure and prior ledger commits`.


## Final ORD-G-004 sync check
- Latest synchronized main parent: `a809476565575812ba1570dc2780128383b3b208`; final state commit advances main and is the exact final HEAD returned to the user.
- Current disclosure overlay: `eb45b51f0e7e2d5295ffe14a488f2db45bf5b0bd`; 16 sections retained, final overlay identifies the main/candidate snapshot and unresolved gates.
- Latest ledger commit metadata: `a809476565575812ba1570dc2780128383b3b208` — 2026-11-29T00:32:19Z, Bannerism1, `docs(ledger): append final state and disclosure snapshot commits`.
- PR #7 Android run `46158629178`, attempt 2, job `141170202681`: last API query IN_PROGRESS on API36 emulator Vault bridge; API23 gate has not started. The rerun is still live in GitHub; no result invented.


## ORD-G-004 failure-protocol note
Attempt-2 job log retrieval while the GitHub job is still active returned exact API error: `NOT_FOUND / HTTP 404 / BlobNotFound: The specified blob does not exist` (GitHub timestamp `2026-11-29T00:32:43Z`). This is a log-download availability error, not a job conclusion. Hypothesis: GitHub has not published the downloadable log blob until the running job completes. No retry loop, code change, or workflow workaround was applied. Job status remains whatever the latest jobs endpoint reports; API23 is not claimed executed until its step starts.
