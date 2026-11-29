# SQRecorder — Project State / Evidence Ledger

Updated: 2026-11-29, from GitHub commit/workflow metadata. This is a remote repository audit; no local checkout or device is attached.

## Exact repository heads (sync order ORD-G-004)
| Ref | Exact SHA | State |
|---|---|---|
| `main` | `f8f6dd68dd3055ef89d1015f7b1e3d9209d0ed11` | Governance bootstrap, README correction, refreshed disclosure, commit ledger committed. |
| `b4-b5-controlled-validation-candidate` | `b13c09faffc3ff46f23d4a91d531bca03ae7bb83` | PR #7 head; not merged. |

Git metadata date authority: main's pre-state commit `1ca46e8413759e595c94b49f3df9444c02bf0ee7` was authored 2026-11-27T05:55:25Z. ORD-G-004 documentation commits are dated 2026-11-29T00:27:46Z–00:28:03Z. The full exact main linear history (23 commits) and the 32 candidate commits newer than stale anchor `5806f784325e4e7fda7b7ec566ca6ae1ad04190e` are recorded in `docs/ledger/ORD-G-004-commit-ledger.md`.

## ORD-G-004 execution record
- Governance bootstrap on main: AGENTS `81d3bae73427581e6f844cb9355ec28c72fab7df`; ORDERS `358971432416ebaf56f32cc9a4bcb95db4f7424a`; AMENDMENTS `28c1ddebe2012bcded4792277e3e8549e7150bbb`; REVIEWS `24382061ef83272fac947ea0ac058d60243d8eba`; MASTER_PLAN placeholder `81094dfb2762f0a7e65b28ff5aa54fe78e0318df`.
- README honesty rewrite: `75fa18d36120eb16edf7832491a9ad81e5eab4d9`. It now separates Rust-only main from candidate branch KMP/Android work and removes false shipped-feature claims.
- Current 16-section ORD-G-003 disclosure committed on main: `653605ed31a06113111c1f9bc48d79003b3d890e`.
- Commit metadata ledger committed on main: `f8f6dd68dd3055ef89d1015f7b1e3d9209d0ed11`.
- Original planner ORD-G-001, canonical master plan, A1–A33 source texts: UNKNOWN/not supplied. Files state this explicitly; no fabricated canonical plan or amendment.

## Exact-head CI truth (candidate SHA b13c09f)
| Workflow | Run ID | Conclusion | Evidence |
|---|---:|---|---|
| Rust contract validation | `46158629269` | SUCCESS | Exact candidate SHA |
| Cross-platform contract matrix | `46158629266` | SUCCESS, 6/6 jobs | Exact candidate SHA; Rust/KMP Linux/macOS/Windows |
| Android Vault | `46158629178` | Attempt 1 FAILURE; attempt 2 was requested and last observed IN_PROGRESS | Exact candidate SHA; attempt-2 job `141170202681` |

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
