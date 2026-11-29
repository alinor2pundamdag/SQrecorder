# Canonical amendments register

A1–A33 canonical texts were absent at source `450fabc9263368a9e366df834e1aad9c3815f425` (2026-11-28). Individual status/approval UNKNOWN; do not invent or assign A-numbers. Existing ADRs remain separate. Planner must restore/approve the canonical register before deviation closure.

## A34 — Run-closure rule (planner-mandated)

Before any report, re-poll every cited workflow run to its final conclusion. If any remains in progress at delivery, label it IN PROGRESS with poll timestamp and record it under OPEN RUNS in `docs/PROJECT_STATE.md`; the next session closes all OPEN RUNS before new work. No cited run may remain unclosed across sessions. Approved/active ORD-G-008.

## A35 — WITHDRAWN

The original footer-TLV amendment was withdrawn by planner acknowledgement: it assumed a footer MAC and profile-minor field absent from the canonical SQVE v2 wire design. Do not implement it. No footer MAC, footer TLV, or minor-version field may be added.

## A35R — Journal-bound chunk AAD commitment persistence (planner-approved; supersedes A35)

1. Preserve the frozen wire: SQVE footer remains 56 bytes; header version remains `u16=2`; header-MAC coverage and wrap suites `0x0001/0x0002/0x0003` remain unchanged.
2. New **content-suite namespace** ID `0x0002` (distinct from wrap-suite IDs): AES-256-GCM primitive/nonce/tag rules unchanged; AAD label ASCII `SQREC-SQVE2-CHUNK-AAD-v2`; AAD = existing v1 fields || `sqjHeadSeq:u64be` || `sqjHeadDigest[32]`, digest/sequence of the durable SQJ chain head immediately before encrypting chunk i.
3. Append+sync CHUNK_COMMITTED journal record for chunk i before encrypt/write. Record excludes ciphertext digest. Crash in this ordering window is a missing-chunk condition, label KNOWN_GAP/UNKNOWN, fail closed; never auto-promote.
4. Content suite `0x0001` is pre-release legacy verify-only, no production output. New captures/finalization/migration output uses content suite `0x0002`.
5. Commitment resides in terminal SQJ fields `commitment[32]` and `chunk_root[32]`; G8-2 formula unchanged. `sqve_id` is SQVE footer streamDigest.
6. Unauthenticated scan verifies SQJ chain, footer digest, terminal fields/presence/lengths only. Authenticated verification decrypts; recomputes chunk_root, streamDigest and commitment; replays journal to each chunk's bound head sequence and compares digest to AAD. Any mismatch rejects, sets anchor_state FAILED, preserves bytes.
7. Regenerate vectors for suite 0x0002 in Rust, Android provider, and KMP contract tests; update design and independent-review checklist. SQVE v1 unchanged.
8. Residual pre-anchor surface: records after last chunk-bound head through terminal commitment remain bounded PENDING; a full consistent pre-anchor rewrite by storage attacker remains possible until first authenticated anchor. Mitigate with PENDING badge, auth-gated decrypt/export/delete, and anchor on first unlock. No publish-seal key is approved.
