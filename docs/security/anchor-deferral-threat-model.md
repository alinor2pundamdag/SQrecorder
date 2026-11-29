# SQAC Anchor Deferral Threat Model (ORD-G-007 / R6)

Status: normative decision; implementation and release evidence are tracked separately.

## Accepted product capability

Locked Quick Capture may publish a complete, encrypted SQVE v2 artifact before user authentication. Requiring authentication before durable publication would break recording while the device is locked and would reduce crash-safe durability. Publication is therefore not conditioned on a VaultAuthContext.

## Security properties and limits

- SQVE chunk AEAD, authenticated header, recipient wrapping, and the SQJ append-only digest chain protect encrypted content and journal continuity under their respective keys.
- A publish-time commitment binds the canonical SQVE identity, chunk-manifest root, and terminal SQJ sequence/digest. The commitment is persisted in both the SQVE manifest and terminal SQJ record and is verified before any anchor is signed.
- SQAC is an append-only, user-authenticated seal. It proves that an authenticated session later verified and signed the exact committed journal/artifact relationship.
- An SQAC signature does **not** prove the user's identity, presence, or authentication at capture time. For locked Quick Capture, the capture-time identity claim is explicitly absent.
- Anchor state (PENDING/ANCHORED/FAILED) is orthogonal to integrity (CLEAN/WARNING/KNOWN_GAP/UNKNOWN). Signing must never promote integrity or erase a gap.
- Decrypt, export, and delete remain subject to existing authenticated authorization regardless of anchor state.

## R1 — Commitment at publish (no authentication)

The planner-approved, exact non-circular preimage is `sqve_id[32] || chunk_root[32] || u64_be(terminal_sequence) || record_digest_zeroed[32]`. `sqve_id` is the SQVE v2 footer ciphertext-stream digest, computable without authentication. `chunk_root = SHA-256(concatenation of per-chunk PLAINTEXT SHA-256 digests in chunk-index order)`; compute while each plaintext chunk is in memory and scrub the digest-input/plaintext buffers after use. `record_digest_zeroed` is SHA-256 of canonical terminal SQJ record bytes with its 32-byte commitment field replaced by zero bytes. Then `commitment = SHA-256(preimage)`. Persist the same commitment in the hash-chained terminal SQJ record and in SQVE v2 footer TLV type `0x0001`, length `64`, value `commitment || chunk_root` (canonical BE). The TLV precedes footer MAC computation, so the existing footer MAC covers it; update footer/record lengths and profile minor version. Unknown critical TLVs fail closed. SQVE v1 bytes remain unchanged. No signing-key operation occurs while locked.

## R2 — Anchor at authentication

A coordinator must validate the current VaultAuthContext, scan the exact durable SQJ, independently derive/verify the commitment, and compare it against the exact published SQVE identity and chunk root before invoking the platform signer. It appends a new SQAC event; it never rewrites prior records. A retry for the same head must yield byte-identical checkpoint bytes or fail closed.

## R3/R4 — State and context lifetime

PENDING display text: **Encrypted - seal pending unlock**. The badge is presentation only, not an authorization token. Quick Capture does not acquire, retain, or cache a VaultAuthContext. A context that expires during capture finalization cannot fail already durable encrypted publication; the artifact remains PENDING. Immediate anchoring is permitted only when a valid context is explicitly supplied to the same coordinator at finalization.

## R5 — Recovery

Authenticated reconciliation may append a missing anchor only for a PENDING artifact whose SQJ chain, commitment, SQVE identity, manifest root, and AEAD envelope verify. It must be idempotent and append-only. A crash after publication but before anchor is a recoverable PENDING state. Orphan .part files and incomplete/unverified SQJ stages are retained as UNKNOWN evidence; they are never auto-promoted.

## Explicit residual risk

Before the publish-time commitment format is implemented and covered by cross-format conformance tests, a PENDING artifact is encrypted and durably published but cannot claim the stronger commitment-bound deferred-seal guarantee. It must remain release-blocking rather than being silently labeled ANCHORED.


## ORD-G-009 A35R — journal-bound commitment and residual pre-anchor risk

- The withdrawn A35 footer-TLV requirement is not applicable. SQVE v2 footer remains the existing 56-byte plain stream-digest footer; no footer MAC/TLV/minor-version field is introduced.
- Content suite 0x0002 binds each AES-GCM chunk to the durable SQJ head immediately before that chunk's encryption using the new AAD domain label and appended `sqjHeadSeq:u64be || sqjHeadDigest[32]`. Chunk journal record is appended+synced before encryption/write; a crash in that window is KNOWN_GAP/UNKNOWN, fail-closed and never auto-promoted.
- Unauthenticated scan verifies SQJ chain, footer stream digest and terminal commitment/chunk_root field presence/length only. It does not claim plaintext-root authenticity.
- Authenticated verification decrypts and recomputes chunk_root, footer streamDigest, commitment, and replays SQJ to every AAD-bound sequence/head digest. Any disagreement rejects, marks anchor_state FAILED, and preserves bytes.
- Pre-anchor residual surface: journal records after the last chunk-bound head and before terminal commitment are not individually chunk-AAD-bound; this bounded interval remains PENDING. A storage-write attacker can still perform a fully consistent pre-anchor rewrite until the first authenticated anchor. Controls: explicit PENDING badge, authentication-gated decrypt/export/delete, and anchor at first authenticated unlock. No publish-seal key or locked signing operation is approved.
