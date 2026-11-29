# SQRecorder Repository Rules

## Authority and scope
- QWEN-PRIME is planner-of-record as specified by the owner. This repository agent executes the user-approved orders; it must not invent planner approval or alter locked contracts.
- Project target is cross-platform audio/voice recording. Android is the first release implementation target; future platform support must use platform adapters and portable shared/core boundaries.
- SQVE v2 is the current encrypted write/finalization target. SQVE v1 is legacy read/verification compatibility only. No downgrade or new V1 output.
- Do not change product contracts, batch order, architecture locks, or release gates without a canonical recorded planner/owner amendment.

## Safety and evidence
- Preserve source recordings, journal history, and ambiguous recovery evidence. No silent data loss, destructive journal repair, unauthenticated promotion, or success-on-error.
- Never commit secrets, private keys, recordings, decrypted Vault data, or local environment files.
- Every implementation/verification claim must cite a repository path and commit SHA or a workflow/device evidence identifier. UNKNOWN/NONE is mandatory where not established.
- A successful historical run is not exact-head evidence. Report run ID, conclusion, and tested SHA.
- Do not claim local builds, emulator/device tests, or physical-device verification unless actually executed and evidence is available.
- Keep PRs draft/open/unmerged until all required exact-head CI, review, security, and physical-device gates pass. No merge/release approval is inferred.

## Workflow
1. Read the current branch/HEAD, project state, orders, amendments, reviews, and relevant roadmap before work.
2. Inspect current implementation and commit history; diagnose from logs/code, not stale chat memory.
3. Make small, reviewable, contract-preserving commits; add regression coverage for confirmed defects.
4. Verify changed files and exact-head CI. If a gate cannot run, state the blocker and stop short of acceptance.
5. Append dated evidence, blockers, and next action to `docs/PROJECT_STATE.md`; keep disclosure and README aligned to repository reality.
6. Treat `docs/MASTER_PLAN.md` and the original ORD-G-001 as noncanonical until planner-authored originals/approval are restored.

## Platform boundaries
- Shared domain and Rust core remain portable; OS APIs, microphone permissions, lifecycle, secure key providers, and UI belong in platform adapters.
- Android implementation is currently in the candidate PR branch, not main. Do not imply shipped/installable app status.
