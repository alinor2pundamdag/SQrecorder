# ORD-G-014 execution ledger

Date: 2026-11-29 (UTC)
Planner of record: QWEN-PRIME
Execution branch: `b4-b5-controlled-validation-candidate`
PR #7: draft/open/unmerged; API23 authentication gate remains BLOCKED infrastructure debt.

## Scope determination

| Pack | Sub-task | API23 dependency | Can proceed now? | Evidence / disposition |
|---|---|---:|---:|---|
| G1 | Rust suite-0x0002 journal-head-bound chunk AAD, commit ordering, terminal commitment and tests | NO (host Rust) | YES, after canonical contract reconciliation | Existing V2 source inspected; it currently declares content suite `0x0001` and AAD domain `SQREC-SQVE2-CHUNK-AAD-v1`, conflicting with locked A35R contract (`0x0002`, `...-v2`, SQJ head binding). Implementation deliberately stopped before crypto mutation. |
| G2 | KMP/Android host-unit conformance to G1 byte contract; no device-auth test | NO for host tests; device test separately gated | YES, but dependent on G1 contract fix | Existing Android/KMP host sources are present. No new tests/implementation in this order yet; exact dependent behavior must follow canonical Rust contract. |
| G3 | T1/T2 authentication-context criteria and failure-state documentation | NO | YES | Documentation-only work can proceed; must not claim an authentication/device gate passed. |
| G4 | Migration, missing-chunk/crash-gap and fault-recovery unit tests without device auth | NO for Rust/KMP host tests | YES, after authoritative cases are defined | No tests were added in this order. Device/provider authentication tests excluded. |
| G5 | Planner-defined work package | UNKNOWN | NO — scope not present in checked project roadmap/order history | B1–B14 roadmap exists; it does not define G5. |
| G6 | Planner-defined work package | UNKNOWN | NO — scope not present | No safe implementation target inferred. |
| G7 | Planner-defined work package | UNKNOWN | NO — scope not present | No safe implementation target inferred. |
| G8 | Planner-defined work package | UNKNOWN | NO — scope not present | No safe implementation target inferred. |
| CI infrastructure | Remove API23 auth test from automatic Android host/device workflow; isolate behind manual workflow on dedicated secure runner | NO for host workflow | YES — implemented | Commit `5cdde160fdf3b92c074fa75428285c827a2b1b14` removes API23 step from auto-run workflow. Commit `f7061fbfbec9c896073bb0ca1ca874a6f354ad95` adds manual-only gate pinned to `self-hosted, android-api23-secure-lockscreen`. Runner is not provisioned; gate remains blocked. |

## Work performed

- Inspected PR #7, candidate branch, roadmap, B4 evidence, Android workflow, cross-platform workflow, Rust workflow, Rust V2 source, SQJ writer source, and V2 design document.
- Split API23 authentication gate from automatic candidate-branch Android workflow; dedicated API23 workflow is manual-only and requires the intended self-hosted runner labels.
- The split caused host-only Android workflow Run #46217868348 and cross-platform Run #46217868356 on SHA `5cdde160fdf3b92c074fa75428285c827a2b1b14`. Both were IN_PROGRESS at ledger creation. The Android workflow definition no longer contains the API23 emulator step; API36 remains in the host/device validation workflow.
- API23 auth test was NOT executed as part of ORD-G-014.

## Exact implementation stop

The checked Rust file `core/vault-crypto/src/v2.rs` currently contains:
- `CONTENT_SUITE_AES_256_GCM = 0x0001`
- AAD domain `SQREC-SQVE2-CHUNK-AAD-v1`

The authoritative project lock in the active project context requires suite `0x0002`, domain `SQREC-SQVE2-CHUNK-AAD-v2`, and the durable SQJ head sequence + digest bound into AAD. This is a cryptographic contract mismatch, not a runner compatibility issue. No patch was attempted without establishing the canonical A35R data layout and test vectors from the planner-approved contract. Do not infer that the extant V2 implementation satisfies G1.

## Test evidence

| Check | Count / exit |
|---|---|
| Local checkout / local test execution | Not available through the connected GitHub repository tool; no local test command executed; exit code N/A |
| API23 device authentication | Not run (explicitly excluded) |
| Android Vault workflow #46217868348 | In progress at SHA `5cdde160fdf3b92c074fa75428285c827a2b1b14`; test count and final exit pending |
| Cross-platform workflow #46217868356 | In progress at same SHA; test count and final exit pending |
| New unit tests / test counts | 0 added by ORD-G-014 to date |

## Remaining actions / gates

1. Planner supplies the exact G5–G8 scope and confirms the canonical A35R chunk-AAD/journal-bound record schema/vector.
2. Implement G1 with Rust unit tests; then G2 host conformance tests and G4 recovery/fault tests against the approved vectors.
3. Complete G3 criteria doc and ledger with verified references.
4. Poll current exact-SHA host workflows to terminal; preserve their job logs/test totals/exit evidence.
5. Provision and health-check the secure API23 runner, then manually dispatch the separated API23 gate. Until that occurs, API23 remains BLOCKED.
6. Update PR description only with terminal, exact-head evidence. PR #7 remains draft/open/unmerged.

No auth weakening, V1 fallback, runner-specific crypto change, fabricated pass, or gate waiver was made.
