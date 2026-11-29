# ORD-G-006 cryptographic self-audit — evidence checklist

Scope: candidate b4-b5-controlled-validation-candidate; static review of source blobs below. This is implementer self-audit, not independent cryptographic approval.

| Control | Result | Evidence / boundary |
|---|---|---|
| Per-recording file-key separation | IMPLEMENTED / CI pending | CaptureForegroundService creates a fresh V2 file-key handle per capture via AndroidSqveV2KeyAccess.createRandomV2FileKeyHandle; recipient wrap binds random fileId/fileSalt. Native key handle opaque; DEK is not serialized to app storage. |
| Public-encrypt/private-decrypt separation | IMPLEMENTED / policy check | Capture path wraps to current recipient public key. VaultAuthContextVerifier { false } deliberately blocks private unwrap in capture-only path. Authenticated unwrap is separate owner-authorized flow; do not bypass auth. |
| Per-chunk nonce uniqueness | IMPLEMENTED / conformance tests pending | SqveV2EncryptedWavSink: random 4-byte nonce prefix + big-endian 64-bit chunk index; unique ordered indices 0..N-1; AAD binds version/suite, fileId, salt, prefix, chunk-size profile, index and actual length. |
| AEAD tag verification | IMPLEMENTED / exact-head tests pending | verifyFinished decrypts/authenticates every chunk through native decryptChunk; validates lengths, order, EOF and footer SHA-256. Sink test exercises tamper rejection. Truncated terminal chunk and all-tag tamper cases remain required. |
| Append-only SQJ / no destructive repair | IMPLEMENTED for writer/scanner; recovery gate open | CaptureSessionJournal append+sync writer latches terminal on ambiguous write; scanner is read-only and rejects torn bytes without rewriting. core/session-journal/file_sink.rs verifies complete journal before resume and refuses damaged-tail truncation. |
| Migration preserves ciphertext and old signatures | NOT YET PROVEN / BLOCKER | V1 remains legacy compatibility; no approved migration evidence showing byte-preservation, append-only migration record and retained historical key registry. No rewrite/re-sign prior evidence permitted. |
| No plaintext audio staging in Vault mode | IMPLEMENTED in Android capture source | CaptureForegroundService writes .sqve.part; SqveV2EncryptedWavSink holds bounded PCM buffers in RAM and writes encrypted SQVC records. Test checks no plaintext RIFF sequence in serialized envelope. No plaintext .wav.part path in this Vault capture flow. |
| Keystore authentication boundaries | IMPLEMENTED in key/signing adapter; device proof pending | AndroidSqveV2KeyAccess, AndroidJournalAnchorSigner, VaultAuthContextVerifier: private unwrap/signing require validated short-lived auth context; invalidation/unsupported suite fails closed. Capture can encrypt-only via public recipient access. API23/API36 and owner-device auth tests must pass. |
| Finalization authenticity and SQAC anchor | PARTIAL / P0 OPEN | SQJ completion and encrypted publication exist; SqjAuthenticatedCheckpointCoordinator persists/verifies immutable signed anchor. Current CaptureForegroundService does NOT wire coordinator into finalization; it appends FILE_FINALIZED after no-clobber publication. Authenticated finalization/recovery integration remains P0. |
| Independent review | PENDING | Planner audit + owner sign-off required after implementation and test evidence. This checklist is not approval. |

## Exact source references

- android/app/src/main/java/com/alinor/sqrecorder/capture/SqveV2EncryptedWavSink.kt — blob e7152290c774883ef284701cb6e7f81f908f4f6f
- android/app/src/main/java/com/alinor/sqrecorder/CaptureForegroundService.kt — blob 0f50ee33bbbc72e7048b09371ba550b6260cf1f6
- android/app/src/main/java/com/alinor/sqrecorder/capture/CaptureSessionJournal.kt — blob cefd1c1e35421c8406a7a5d4e19000b1db145c5d
- android/app/src/main/java/com/alinor/sqrecorder/capture/SqjAuthenticatedCheckpointCoordinator.kt — blob f701f8134eef9f88f388efb2be97f165fe907a1a
- android/app/src/main/java/com/alinor/sqrecorder/capture/SqjDurableCheckpointStore.kt — blob 0b84bc876e69fd71fac85f80c29821e70484b145
- core/session-journal/src/checkpoint.rs — blob 4ed4d2e02f3ab445e56f03665fbded8230226953
- core/durable-store/src/lib.rs — baseline blob ad88fec3144c9683dcee2702c7cb27b60814d938; new fault tests commit pending CI
- core/native-abi/src/bounded_capture.rs — blob 006efcf7de501b3ad02cebdccc104978f274fa55

Decision: G6-2 is not complete until service-to-durable-store finalization is integrated, SQAC is bound to exact SQJ head and published SQVE identity, recovery is idempotent/non-destructive, and missing tests run green on final candidate SHA.


## ORD-G-007 delta — deferred-anchor controls (not yet release-verified)

| Control | Status | Evidence |
|---|---|---|
| Locked Quick Capture may publish encrypted SQVE before authentication | PLANNER-APPROVED POLICY; implementation gate open | ORD-G-007 R1/R4; service currently public-key wraps per-recording DEK and encrypts without auth. |
| Publish commitment over canonical SQVE identity + chunk root + SQJ terminal reference | NOT IMPLEMENTED / P0 | No commitment bytes persisted in both SQVE manifest and terminal SQJ record; no conformance test. Cannot claim commitment-bound publication. |
| SQAC signing deferred until authenticated session | COORDINATOR EXISTS; AUTH-OPEN WIRING ABSENT | SqjAuthenticatedCheckpointCoordinator + AndroidJournalAnchorSigner require VaultAuthContext; app has no verified context issuance/open path exposed to this service. No context is fabricated or cached. |
| anchor_state PENDING/ANCHORED/FAILED orthogonal to integrity | DOMAIN CONTRACT + UNIT TEST COMMITTED | VaultAnchorState.kt blob from commit 20b47104b0197eba250a1443ff1b05d1d7cc78a5; VaultAnchorStateTest.kt commit fd121cbc6207f1fb352e99526fda1fe0460e785b. UI/library projection is not yet wired. |
| Expired auth context does not fail durable encrypted publish | NOT INTEGRATED / TEST PENDING | Capture currently has no optional one-shot auth-context finalization contract; finalization is not separated into publish vs seal transactions. |
| Authenticated recovery verifies commitment and appends missing anchors only | NOT IMPLEMENTED / P0 | Startup inspectUnfinishedCaptureJournals() remains read-only. No commitment verification or SQAC recovery append path. |
| Anchor deferral threat model | COMMITTED | docs/security/anchor-deferral-threat-model.md, commit 218ba5925bf4f62d74688c7a8be031863b2f99ed. |

ORD-G-007 G7-1 exact failure/fix evidence: run 46210234217, job 141182891076, Kotlin compilation failed before unit tests; corrected sink in 5ebd0c3a98eaa3412333299a4585a1ca79af5570. Android rerun 46211125233 was still IN_PROGRESS at last poll. This checklist remains implementer self-audit; planner review and device sign-off are pending.
