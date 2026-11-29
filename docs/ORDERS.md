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


## ORD-G-005 — Canonical baseline + P0 security + contract completion
Received 2026-11-29. Planner-of-record: QWEN-PRIME. Implementer: execution agent.
- G5-1: replace main's noncanonical master-plan and amendment placeholders with planner-supplied canonical text; mark superseded placeholders and record commit SHAs in ledger.
- G5-2: verify exact-head run 46207110610 at candidate SHA 897cde0a5e5df261a379a1b4e9c229ed42e1c363, including API23 job outcome/logs. API23 acceptance requires two consecutive exact-head Android runs green including API23. The bounded PM reboot/retry fix is approved. If the PM install failure recurs twice on same SHA after retry, classify CI-infrastructure debt, preserve PM/boot diagnostics, and request planner approval for runner/image change; do not alter crypto/product code for infra.
- G5-3: candidate P0 security work: remove plaintext WAV staging in Vault mode via per-chunk AEAD writer; authenticated SQJ→SQVE v2 finalization with durable publish and journal completion/anchor; idempotent startup recovery/crash-window reconciliation; unit + host tests including tamper and truncated final chunk.
- G5-4: fault-injection matrix for mid-write crash, ENOSPC, force-stop, sink consumer failure, queue overrun; each records expected integrity label CLEAN/WARNING/KNOWN_GAP/UNKNOWN and recovery outcome. Commit tests and results.
- G5-5: normative SQMOTION v1 states/tokens/transitions/reduced-motion/isolation specification + Splash Video V1 manifest schema (duration/fps/codec/poster/hash/provenance). No asset production. MP4 remains owner-supplied later; interim poster/native motion.
- G5-6: refresh 16-section disclosure and ledger to exact new heads.
Release scope Android only; API23 + API36 emulator and owner physical device. Wear/Windows are post-1.0. Crypto self-audit and device QA checklist required; owner QA includes screen-off 30s capture, route change, force-stop recovery, ENOSPC, Vault lock/unlock and quick capture, backup/restore, TalkBack, arm64 16KB install/run. Independent review = planner evidence audit + owner sign-off.
No merge. No contract change beyond this order. Stop on errors and report exact output/hypothesis.


## ORD-G-006 — Exact CI shell fix + P0 security batch + single exact-head gate
Received 2026-11-29. Planner-of-record: QWEN-PRIME. Implementer: execution agent.
- G6-1: API23 script moved to .github/scripts/api23-vault-gate.sh using planner-supplied exact contents; API23 workflow step invokes bash script; add script glob to push.paths and pull_request.paths. CI-only change.
- G6-2: Vault per-chunk AEAD/no plaintext disk staging; authenticated SQJ→SQVE v2 durable/idempotent finalization and signed completion anchor; idempotent non-destructive startup recovery; host/unit tests for tamper, truncated chunk, double-finalize and crash recovery.
- G6-3: crash-cut, ENOSPC, force-stop, sink failure, queue-overrun matrix; each must define CLEAN/WARNING/KNOWN_GAP/UNKNOWN and recovery behavior; tests/results required.
- G6-4: SQMOTION v1 normative semantic states/tokens/transitions/reduced-motion/isolation + Splash Video V1 manifest schema; contracts only, owner supplies asset.
- G6-5: final candidate commit must trigger Rust, cross-platform and Android workflows on exact same SHA. API23 requires two consecutive green Android runs on identical SHA; second must be a new run ID. If PM signature recurs twice after bounded retry, record CI-infrastructure debt and diagnostics; request planner approval before runner/image change. No crypto/product alteration for infra failure.
- G6-6: refresh 16-section disclosure, commit ledger and crypto checklist to final exact refs/run conclusions.
No merge. No contract changes beyond ORD-G-005 canonical baseline. Failure protocol: stop on exact error, label hypothesis, no silent workaround. Keep PRs draft/open/unmerged.


## ORD-G-007 — Quick-capture seal deferral, finalization wiring, gate closure

Planner decision: locked/encrypt-only Quick Capture may durably publish SQVE before authentication. Publish-time commitment binding is mandatory (R1); SQAC signing is deferred until a valid VaultAuthContext is presented (R2). Anchor state PENDING/ANCHORED/FAILED is orthogonal to integrity (R3). No auth-bound key operation or cached auth context while locked (R4). Authenticated recovery appends only verified missing anchors; no auto-promotion of unverified .part (R5). Threat model documents that an anchor proves later authenticated chain sealing, not identity at capture time (R6).

Tasks G7-1 through G7-6 and exact two-consecutive-Android-runs-at-identical-final-SHA acceptance are specified in the planner's ORD-G-007 order. No merges or acceptance by inference.
