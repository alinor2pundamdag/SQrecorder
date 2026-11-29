# Orders Register

## ORD-G-001 — Original governance order
**Status: UNKNOWN / source not found.** Exact planner-authored order text is not present in main or the inspected candidate governance record. Do not reconstruct it from memory. Request canonical text from planner; meanwhile apply only explicit current user orders and repository safety rules.

## ORD-G-003 — Complete information disclosure
Candidate-branch disclosure exists at `docs/audit/ORD-G-003-disclosure.md`, based on source SHA `450fabc9263368a9e366df834e1aad9c3815f425`. It is a historical snapshot and must be refreshed to current HEAD before being treated as current. Its original 16-section report is preserved on PR #7.

## ORD-G-004 — Sync, governance execution, README honesty, CI truth, disclosure, PR evidence
Received 2026-11-29. Implementer: repository execution agent. Planner-of-record: QWEN-PRIME. Tasks:
1. Sync main and B4/B5 controlled candidate branch; use Git commit metadata as timeline.
2. Bootstrap governance files on main if absent, while clearly marking unavailable ORD-G-001/master-plan/amendments as UNKNOWN/noncanonical. No fabricated canonical text.
3. Correct main README to distinguish main's actual Rust-only tracked state from Android/KMP candidate branch work; remove unimplemented feature claims.
4. Report workflow run IDs, exact tested SHAs, conclusions, logs/root causes and fixes; do not accept until exact-head workflows and device gates pass.
5. Refresh all 16 ORD-G-003 disclosure sections to the latest inspected source; use UNKNOWN/NONE for unverified.
6. Report PR #2/#7 status, head SHA and checks; keep draft/open/unmerged. No contract change or merge authorized.
Failure protocol: stop on an access/API/write failure; state exact error and a clearly labeled hypothesis; no silent workaround.


## ORD-G-004 — execution outcome (2026-11-29)
- Synced refs: main parent `1f064be6b2b224bbed31148a0ca5a72c92b94837`; controlled candidate `897cde0a5e5df261a379a1b4e9c229ed42e1c363`.
- Added all missing governance files to main, explicitly marking ORD-G-001/master plan/A1–A33 as UNKNOWN/noncanonical. Rewrote README to distinguish Rust-only main from candidate Android/KMP work and planned features from delivered features.
- Updated ORD-G-003 to 16 sections at current synced refs; commit ledger now lists main history and all 218 PR #2 + 344 PR #7 commits with Git dates/author/subjects.
- PR #2 exact head checks: Rust 46125029075 PASS, matrix 46125029025 PASS, Android 46125029053 PASS. PR #7 prior head b13c09f: Rust 46158629269 PASS, matrix 46158629266 PASS; Android attempt 2 failed at API23 PM installation before tests (same failure as attempt 1). CI-only bounded PM reboot/retry/diagnostics fix commit `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0` is now on candidate.
- Candidate exact head `897cde0a5e5df261a379a1b4e9c229ed42e1c363`: Rust run 46207110679 PASS; cross-platform 46207110663 IN_PROGRESS; Android 46207110610 PENDING at last poll. Exact-head acceptance is not closed.
- PR #2 and #7 remain open/draft/unmerged. No contract changed, no merge/release approval, no physical-device or independent-security pass claimed.
- ORD-G-001 original text and canonical plan/amendments remain UNKNOWN; planner questions listed in `docs/PROJECT_STATE.md`.
