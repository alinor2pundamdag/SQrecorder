# ORD-G-016 Security Review Preparation

Status: REVIEW MATERIAL — not independent approval. Source baseline: d8f8e57782b8a24f9299ea0d449b9dabb270a762.

## Threat model

Assets: recorded PCM, SQVE envelope and recipient-wrapped DEK, SQJ event chain/terminal commitment, authenticated anchor, identity/metadata, recovery artifacts.

Adversaries: filesystem attacker able to alter/reorder/delete/restore files; crash/force-stop/power loss; storage exhaustion; malicious or stale backup; unauthorized recipient; locked-device capture context without user authentication; compromised/unavailable OS keystore; accidental app/process concurrency.

Security objectives:
- Locked quick-capture must not fabricate user-authentication evidence or anchor signatures.
- Publish-before-auth remains PENDING; transition to ANCHORED only after verified durable anchor receipt.
- Detect tamper, truncation, reorder, missing committed chunks and SQJ/SQVE mismatch; preserve forensic bytes.
- No silent downgrade: V2 is current write/finalization; V1 is immutable legacy verify/read only.
- Expired auth context or interrupted anchor operation must not be misreported as cryptographic corruption; keep PENDING/UNKNOWN until proof resolves.

## Locked crypto profile to independently review

- Content encryption: AES-256-GCM; unique nonce per key/chunk. Review nonce prefix entropy, counter monotonicity, wrap/overflow rejection, key reuse and crash-resume behavior.
- HKDF-SHA256: independently separated info/domain labels for content DEK, header MAC and recipient wrapping; verify salt/input/output-length and key lifecycle.
- Header authentication: verify exact canonical bytes covered by HMAC; parser must reject noncanonical ordering, duplicate recipient IDs, malformed lengths and trailing bytes.
- Recipient wrapping: API23–34 RSA-OAEP profile; API35+ ECDH-P-256 profile per locked compatibility policy. Review OAEP digest/MGF/label, ECDH point validation, ephemeral key lifecycle, KDF context, wrapped-DEK encoding and rewrap protocol. API23 test gate remains infra blocked; primitive policy is not changed to accommodate runner.
- SQJ binding: durable record append+sync before chunk encryption; chunk AAD includes immediate prior durable journal head sequence/digest. Crash after commit record but before chunk write must classify KNOWN_GAP/UNKNOWN, never auto-promote.
- Terminal commitment: non-circular canonical record digest with commitment field zeroed; commitment binds SQVE footer stream digest, chunk-root digest and terminal sequence. Independently check canonical encoding and exact SHA-256 inputs.
- Two-layer verification: unauthenticated structural/hash-chain scan vs authenticated decrypt/recompute/replay. Structural scan must not claim cryptographic authenticity.
- V1 compatibility: reader/verifier only; no new V1 output or fallback after V2 error.

## Golden vector / cross-provider summary

- Rust V2 envelope vector and Android header codec/provider test assets exist in repository history; previous exact-head CI does not equal current independent review.
- Review must reproduce complete envelope bytes, header HMAC, chunk nonce/AAD/tag, footer digest, terminal SQJ commitment, recipient wrap and unwrap in independent implementations.
- Record vector source SHA, tool/library versions, input seed (test-only), expected byte lengths/hashes and Android provider API/device image.
- Status: vector review package not independently regenerated or signed off in this ORD. No independent reviewer result is asserted.

## Reviewer checklist

- [ ] HKDF domain separation, extract/expand and key zeroization
- [ ] HMAC header coverage/canonical parser
- [ ] GCM nonce uniqueness under retry, resume and crash
- [ ] Recipient rewrap/rotation, backup/restore and unauthorized recipient rejection
- [ ] SQJ chunk-head ordering and durable sync semantics
- [ ] Terminal commitment non-circularity and cross-platform canonicalization
- [ ] Error taxonomy preserves PENDING vs FAILED distinction
- [ ] V1 read-only and downgrade resistance
- [ ] API23/API36/provider matrix and physical-device observations
- [ ] Fault injection evidence, logs and artifact preservation
- [ ] Findings tracked, remediated and independently re-tested

Security review owner/signature/date: PENDING.
