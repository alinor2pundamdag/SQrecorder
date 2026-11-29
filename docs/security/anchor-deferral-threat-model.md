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

The canonical commitment preimage is domain-separated and length-/endianness-defined; it contains canonical SQVE identity bytes, the root digest of the ordered chunk manifest, and the terminal SQJ sequence plus digest. SHA-256 produces the commitment. The terminal SQJ record and SQVE manifest must carry the same commitment. Header MAC/chunk AAD protects the relevant manifest binding; no signing-key operation occurs while locked.

## R2 — Anchor at authentication

A coordinator must validate the current VaultAuthContext, scan the exact durable SQJ, independently derive/verify the commitment, and compare it against the exact published SQVE identity and chunk root before invoking the platform signer. It appends a new SQAC event; it never rewrites prior records. A retry for the same head must yield byte-identical checkpoint bytes or fail closed.

## R3/R4 — State and context lifetime

PENDING display text: **Encrypted - seal pending unlock**. The badge is presentation only, not an authorization token. Quick Capture does not acquire, retain, or cache a VaultAuthContext. A context that expires during capture finalization cannot fail already durable encrypted publication; the artifact remains PENDING. Immediate anchoring is permitted only when a valid context is explicitly supplied to the same coordinator at finalization.

## R5 — Recovery

Authenticated reconciliation may append a missing anchor only for a PENDING artifact whose SQJ chain, commitment, SQVE identity, manifest root, and AEAD envelope verify. It must be idempotent and append-only. A crash after publication but before anchor is a recoverable PENDING state. Orphan .part files and incomplete/unverified SQJ stages are retained as UNKNOWN evidence; they are never auto-promoted.

## Explicit residual risk

Before the publish-time commitment format is implemented and covered by cross-format conformance tests, a PENDING artifact is encrypted and durably published but cannot claim the stronger commitment-bound deferred-seal guarantee. It must remain release-blocking rather than being silently labeled ANCHORED.
