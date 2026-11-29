# Project State — append-only ledger

Repository: https://github.com/alinor2pundamdag/SQRecorder
Branch: `b4-b5-controlled-validation-candidate`

## Ledger entry — ORD-G-003 disclosure

- Timestamp: 2026-11-28T23:07:21+08:00
- Source audited: `450fabc9263368a9e366df834e1aad9c3815f425`, branch `b4-b5-controlled-validation-candidate`
- Report: `docs/audit/ORD-G-003-disclosure.md` (16 sections; 113 tracked artifacts inventoried)
- Governance bootstrap files: AGENTS.md; docs/PROJECT_STATE.md; docs/ORDERS.md; docs/AMENDMENTS.md; docs/REVIEWS.md; docs/MASTER_PLAN.md.
- Exact-head evidence: Rust 46156388703 PASS; cross-platform 46156388734 PASS (6/6); Android 46156388675 FAIL at API23 emulator Package Manager/install stage. App assemble/unit and API36 bridge passed.
- Local build/test and physical-device evidence: NONE. ORD-G-001 original, master plan and A1–A33 canonical texts: UNKNOWN/absent at source.
- Next: clean API23 emulator rerun; verify CI on post-bootstrap exact SHA; continue finalization/recovery and release gates.

## Ledger entry — governance bootstrap byte/hash verification

- Timestamp: 2026-11-28T23:07:21+08:00 (audit timestamp; bootstrap commit was authored at repository current time, UTC timestamp is in Git commit metadata).
- Governance commit: `80abe5ba44d1a991a5654c211c78133777b3aff9`, parent `450fabc9263368a9e366df834e1aad9c3815f425`.
- Files added and UTF-8 bytes at bootstrap commit: `AGENTS.md` 1,123; `docs/PROJECT_STATE.md` 1,042; `docs/ORDERS.md` 589; `docs/AMENDMENTS.md` 317; `docs/REVIEWS.md` 341; `docs/MASTER_PLAN.md` 557; `docs/audit/ORD-G-003-disclosure.md` 28,592. Blob IDs recorded in GitHub tree/commit.
- Disclosure content at bootstrap commit blob: `cbc9815e651203c1aad5c50be55f105509c6ab64`. The following report revision embeds this ledger snippet; Git object identity of that subsequent revision is independently recorded in repository history (self-hash is not embedded).
- No protocol/security contract changed. New governance/docs paths trigger fresh workflows; the prior evidence remains tied to source SHA `450fabc9263368a9e366df834e1aad9c3815f425`.

## Ledger entry — final ORD-G-003 report revision

- Timestamp: 2026-11-28T23:07:21+08:00.
- Governance bootstrap commit: `80abe5ba44d1a991a5654c211c78133777b3aff9`; final ledger-update commit is in subsequent Git history (not self-referenced).
- Latest disclosure blob before this final ledger/report revision: `3d62476f252c8b5a4531c8439013b0dda188fb7a`, 30,686 bytes; complete current report path `docs/audit/ORD-G-003-disclosure.md`.
- Required governance files now exist on candidate branch. The source audit remains anchored to `450fabc9263368a9e366df834e1aad9c3815f425` (113 original tracked files); post-bootstrap tree has 120 tracked files.
- Exact CI remains tied to audited source SHA: Rust 46156388703 PASS; matrix 46156388734 PASS 6/6; Android 46156388675 FAIL API23 emulator install/package manager. No new source CI is inferred from docs-only commits.
- ORD-G-001 exact text, canonical MASTER_PLAN and A1–A33 remain UNKNOWN/not supplied. No contracts changed; PRs remain draft/open/unmerged.

## ORD-G-008 A34 run closure — 2026-11-29

- Poll timestamp (UTC): 2026-11-29T01:34Z; run completion observed from terminal job logs ending 2026-11-29T01:31:35Z.
- Run `46211125233`, tested SHA `5ebd0c3a98eaa3412333299a4585a1ca79af5570`, job `141184837819` (`android-vault`): FINAL FAILURE.
- Step 9 app assemble + JVM unit tests: SUCCESS. Report artifact `android-unit-test-reports-46211125233`, artifact ID `15289388376`, 16,541 bytes; five JUnit XML suites, 16 test cases total, zero failures/errors (15 tests? verified XML suite totals: 2+5+2+6+1 = 16).
- Step 11 API 36 native bridge: SUCCESS. Step 12 API 23 RSA V2 provider: FAILURE, 3 device tests failed; primary exact error `UnsatisfiedLinkError: dlopen failed: cannot locate symbol "_Unwind_GetIP"`; dependent tests fail to load `JniVaultNativeKeyBridge`.
- Classification: likely native ABI/linkage incompatibility at API 23; not a PM signature error. Root cause/fix NOT YET CONFIRMED. No retry or crypto workaround applied.
- OPEN RUNS: **EMPTY** as of this closure. This run is terminal and must not be carried into the next session as open.
- Artifact ZIP digest: `sha256:7e3cfde5ead6a9d19bca61af591ba32c0aaca1e5b849e9fac5ff5fff9f95b6a0`.

## ORD-G-008 G8-1 root-cause correction checkpoint

- Source fix commit: `7810691ea8ece6dd4652b64d069767a2c0e71f36` (API 23 NDK clang linkers for both Rust JNI ABIs; retains 16 KiB LOAD alignment requirement).
- PR #7 head confirmed at this SHA on 2026-11-29. Commit workflow/status lookup returned no run/status IDs at the last poll; classify exact-head CI as NOT YET OBSERVED / UNVERIFIED, not green. When a run ID appears, close it under A34 before delivery.
- G8-2 implementation is paused at a normative source/spec mismatch: canonical SQVE v2 footer in `docs/security/sqve-v2-envelope-design.md` and `core/vault-crypto/src/v2.rs` is 56 bytes with a SHA-256 stream digest; source explicitly says this digest is not a MAC and authenticity is header MAC + chunk AEAD. No footer MAC exists to cover A35 TLV as written. The source header also contains a single u16 version=2, not a distinct profile minor field. Do not invent/repurpose a MAC or version field. Planner clarification required before changing cryptographic wire bytes.
- No G8-2 commitment persistence, G8-3 service auth-context/finalization wiring, G8-4 migration E2E, G8-5 fault matrix, or G8-6 final gate is claimed complete. PR #7 stays draft/open/unmerged.
- OPEN RUNS: EMPTY as of the observed lookup; exact-head run for fix SHA is not yet returned by workflow/status connector.
