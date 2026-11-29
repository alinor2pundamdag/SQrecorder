# ORD-G-006 execution record — current checkpoint

Planner: QWEN-PRIME. Implementer: execution agent. No merge or release acceptance.

## Candidate commits

| Task | Commit | Evidence |
|---|---|---|
| G6-1 script | e0d7f7551f9437788bd55b9ebcddb63f2efc7a3b | .github/scripts/api23-vault-gate.sh content matches order |
| G6-1 workflow | 746c477384104451262b34910c60b1e0e1b4b674 | API23 action invokes bash script; script path filter in push and pull_request |
| G6-3 durable-store tests | 1da276b3b0740dd2293bc5b0d121e782280937c7 | Injected ENOSPC preserves stage/no journal commit; post-publish journal-failure crash cut is observable |
| G6-4 SQMOTION | 60de362488cfb339ca02e057351d4befa621ba1d | docs/contracts/sqmotion-v1.md |
| G6-4 splash schema | 6468c5c7f4ff357248c6cd8d526a813ba8c23c87 | docs/contracts/splash-video-v1.schema.json |
| G6-4 schema validation fix | 512f35acfd7535a90aa47ff2bc0e9f76d03c8e83 | JSON parsed after escaping the file-extension regexes |
| G6-3 matrix | 2682a3b3628321cc3791240e01e506945f35d58c | docs/validation/ord-g-006-fault-injection-matrix.md |
| G6-6 crypto checklist | d0a89d3095b3572c5d480b5df305f205702a8a51 | docs/security/ord-g-006-crypto-self-audit.md |
| G6-6 evidence typo correction | d339b3287b0825fe96454fec17045f8e1134af9c | corrected SQJ source blob identifier |
| G6-2 sink finalize retry | 33ceeae501024123d6ce21ffe64a4e12934db278 | repeated same-PCM finish verifies existing envelope and returns same byte count |
| G6-2 sink tests | 5e22c3c19b4ea5d11d08edc6e05a9e50720454b5 | repeated-finalize and truncated terminal ciphertext rejection |

Candidate PR head at this checkpoint is 512f35acfd7535a90aa47ff2bc0e9f76d03c8e83 (PR #7 remains draft/open/unmerged).

## G6-2 — security integration status

Existing candidate source already has per-recording opaque key handles, per-chunk AES-GCM records with sequence-derived nonce/AAD, plaintext-only bounded RAM buffers, SQJ append/sync and authenticated staged-envelope verification. New tests add same-instance idempotent sink finalize and truncated terminal chunk rejection.

P0 STILL OPEN, not complete:
- CaptureForegroundService does not integrate core durable-store publisher; it uses its Android hard-link publish sequence directly.
- SQAC authenticated checkpoint coordinator exists, but CaptureForegroundService does not wire it into the finalization transaction. The signed anchor is therefore not yet bound to the exact published SQVE identity and durable FILE_FINALIZED record.
- Startup reconciliation is deliberately read-only; it logs unfinished states and does not perform authenticated recovery. Crash-window recovery remains an implementation blocker.
- Migration preserving legacy ciphertext/signatures lacks end-to-end evidence.
- No exact-head tests have yet executed for these new commits.

## G6-3 — fault tests and outputs

Added Rust tests in core/durable-store/src/lib.rs:
- injected_enospc_after_partial_stage_write_preserves_bytes_and_never_commits
- crash_cut_after_verified_publish_before_journal_commit_is_idempotently_visible

Existing source tests cover writer failure, parent-directory sync ambiguity, journal-commit-pending, stage discovery/preservation and no-clobber. Native queue tests cover queue overflow, contention, event overflow and fail-closed status.

Test output: NOT YET AVAILABLE on the latest candidate SHA. Source/test inventory is verified from GitHub; no local Gradle/Cargo test execution or physical device was available in this connector session.

## G6-1 verification

- Exact prior API23 log confirms /usr/bin/sh -c run_api23_tests() { then EOF expecting }.
- Local bash -n on the supplied gate script: PASS.
- Script content is committed; GitHub Contents API creates regular files with its default mode. PR patch did not expose mode metadata, so tracked executable bit is NOT VERIFIED. Workflow explicitly invokes bash .github/scripts/api23-vault-gate.sh, which does not require the executable bit.
- G6-1 was committed as two CI-only commits, not a single atomic commit. Subsequent G6 changes were also committed as individual source/docs commits.

## G6-5 — exact-head gate

No acceptance claimed. The final candidate SHA must receive:
- Rust contract workflow — completed green
- cross-platform matrix — completed green
- Android workflow — completed green
- API23 provider stage green in two consecutive Android run IDs on that identical final SHA

Previous run 46207110610 is FAILURE at API23 shell dispatch; it is not an Android crypto failure and is not an API23 pass. Current exact-head run IDs/conclusions must be populated after the final candidate commit and workflow completion.

## G6-6 disclosure/ledger

Final ORD-G-003 disclosure and commit ledger update is deferred until the final candidate SHA and exact-head workflow conclusions are available. Updating those records earlier would make them stale again.

## Open planner decisions / blockers

1. Confirm how authenticated SQAC signing is authorized for encrypt-only capture and when the short-lived user-authentication context is acquired. Current capture deliberately disables private unwrap/auth in the capture path.
2. Define authenticated recovery entry point after user unlock; startup must remain non-destructive until that contract is implemented.
3. Independent crypto review and owner physical-device acceptance remain pending.
4. CI runner/image debt classification is not triggered by the shell failure; rerun the corrected script first. If the exact PM signature recurs twice after bounded retry, capture diagnostics and request planner approval for runner/image change.
