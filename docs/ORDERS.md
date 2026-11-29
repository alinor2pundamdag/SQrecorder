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
