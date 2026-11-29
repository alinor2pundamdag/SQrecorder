# ORD-G-015 — SQVE v2 / SQJ / fault recovery execution audit

Date: 2026-11-29 UTC
Planner: QWEN-PRIME
Branch: `b4-b5-controlled-validation-candidate`
PR #7: draft/open/unmerged. No merge authorized.

## Outcome

**STOPPED at implementation boundaries that require locked-contract integration and executable verification.** This is not a completion claim. Repository APIs were inspected at base SHA `afa037ca84afd43f885d2870da6ace7259139dac`; no local checkout/build/test runner is exposed by the connected GitHub integration. The source and CI evidence below are verified; unexecuted tests are explicitly pending.

## T1 — SQVE v2 encrypted sink integration

| Requirement | Source finding | Result |
|---|---|---|
| Foreground service wires SQVE sink | `CaptureForegroundService.kt` constructs `SqveV2EncryptedWavSink` and feeds it via `CaptureQueuePump` | Existing wiring verified; no new integration commit |
| Journal append → encrypt → chunk write | Service appends lifecycle records; sink `emitChunk` encrypts then writes record/ciphertext. No durable per-chunk `CHUNK_COMMITTED` record/head-binding before encryption was found | **BLOCKED**; current source ordering is not the locked SQJ chunk-commit protocol |
| Terminal commitment in SQJ final record | Service appends `VAULT_ENCRYPTION_COMPLETED` and `FILE_FINALIZED` with byte counts; no SQVE stream digest/chunk root/terminal commitment fields persisted | **NOT IMPLEMENTED** |
| Locked capture => PENDING; authenticated unlock => ANCHORED | Current service constructs `VaultAuthContextVerifier { false }`; authenticated decrypt/recovery is intentionally rejected. No app-level anchor-state state transition was found in this path | **NOT IMPLEMENTED / integration gate** |
| Commitment mismatch rejects | Sink verifies SQVE header/chunk/footer stream digest; no SQJ-terminal commitment comparison present | **NOT IMPLEMENTED** |
| Expired auth context mid-finalize leaves PENDING | Auth verifier intentionally false for this service path; no deferred anchor operation or PENDING state transition to test | **NOT IMPLEMENTED** |

**Crypto boundary:** Current Android sink encodes suite `0x0001` and AAD label `SQREC-SQVE2-CHUNK-AAD-v1`. Project lock requires suite `0x0002`, AAD label v2, and SQJ head sequence+digest binding. ORD-G-015 explicitly forbids contract changes. Therefore no chunk-AAD or suite patch was made; implementation requires approved exact A35R record schema/vector and platform bridge agreement before edits.

## T2 — SQJ durable journal

| Requirement | Source finding | Result |
|---|---|---|
| Append-only writer + fsync | `CaptureSessionJournal.append` appends at channel end, loops writes, calls `channel.force(true)`; ambiguous write/sync latches terminal | Existing implementation verified |
| Reader/recovery scan | `CaptureSessionJournal.scan` validates record framing, sequence, timestamp, session UUID, digest chain, payload and lifecycle; opens READ-only | Existing implementation verified |
| Orphan detection | `inspectUnfinishedCaptureJournals` enumerates session journals and reports unfinished, missing final, partial/final mismatch; preserves evidence | Existing read-only detection verified |
| Terminal commitment ↔ SQVE footer reconciliation | Scanner tracks lifecycle/finalized state only; it does not bind SQJ terminal commitment to authenticated SQVE footer | **NOT IMPLEMENTED** |
| Crash after journal append, before chunk write => KNOWN_GAP | No per-chunk commit-head protocol / sequence reconciliation in current sink-service path | **NOT IMPLEMENTED** |
| ENOSPC during journal write fails closed | Writer catches append/sync exception, latches terminal and throws ambiguous durability error; service preserves journal/artifact and logs incident best-effort | Source-level behavior verified; Android ENOSPC runtime test not run |
| Force-stop after publish before anchor | Current service publishes after envelope verify and appends FILE_FINALIZED after publication; no anchor state in this path | Partial durability window exists; authenticated recovery/anchor reconcile **NOT IMPLEMENTED** |

## T3 — Fault/recovery matrix

The existing `docs/validation/ord-g-006-fault-injection-matrix.md` remains a design/source inventory, not execution proof. Its previously described rows do not establish the full requested test matrix.

| Scenario | Required expected label / anchor state | Current evidence | ORD-G-015 test result |
|---|---|---|---|
| Crash mid chunk write | UNKNOWN or KNOWN_GAP only if missing committed chunk is identified; PENDING | Sink verify rejects malformed/truncated chunk; no per-chunk SQJ binding | Not executed / required test missing |
| Crash mid finalize | UNKNOWN; PENDING | Staged envelope verification and non-clobber publish code exists | Not executed |
| Crash mid anchor | UNKNOWN/PENDING unless verified durable anchor receipt; never falsely FAILED for expired context | Anchor path not wired in capture service | Not implemented/tested |
| ENOSPC chunk write | UNKNOWN or KNOWN_GAP; PENDING; preserve partial | Sink writes may throw; app catches/preserves stage | No injected Android test |
| ENOSPC SQJ write | UNKNOWN; PENDING; writer terminal | Append+force failure latches writer | No injected Android test |
| ENOSPC anchor publish | UNKNOWN/PENDING; preserve anchor journal/staging | Anchor publish not wired here | Not implemented/tested |
| Force-stop between publish and anchor | WARNING/UNKNOWN; PENDING; recoverable | Publish then SQJ FILE_FINALIZED; anchor deferred/integration absent | No device test |
| Force-stop during anchor | UNKNOWN/PENDING until anchor signature + durable registry verify | No service anchor sequence | Not implemented/tested |
| Orphan stage + valid commitment | WARNING/PENDING; recoverable only after authenticated verification | Current scanner identifies stage/final mismatch, no commitment comparison | Not implemented/tested |
| Orphan stage + invalid commitment | FAILED only after cryptographic mismatch proven; preserve bytes | No SQJ terminal commitment comparison | Not implemented/tested |
| Unfinished SQJ reconciliation | UNKNOWN or KNOWN_GAP; PENDING | Read-only scan detects unfinished and artifact mismatch | Source-only; not executable integration proof |

Integrity labels and anchor states are not inferred from a test that has not run. No test counts or exit codes are claimed.

## T4 — Device/emulator gate coordination

- API23 gate: **BLOCKED infrastructure debt**. Dedicated secure-lockscreen self-hosted runner not provisioned. Existing bounded retry script recognizes Package Manager install signatures, retries 4 attempts with 30/60/90-second delays, then emits diagnostics; this is source inspection, not a new API23 run. API23 test not dispatched.
- API36: exact-head run `46217913491` at SHA `afa037ca84afd43f885d2870da6ace7259139dac` remained pending with no job payload at last poll. Prior SHA API36 pass is not current-head proof.
- Physical device matrix required:
  1. Record 30 seconds with screen off; capture timestamp/frame continuity, foreground notification, thermal/battery behavior.
  2. Route change during recording; ensure stop/incident and no false CLEAN.
  3. Force-stop at pre-publish, post-publish/pre-SQJ-terminal, and anchor-publish cut points; preserve and reconcile files/journal.
  4. Locked capture, authenticated unlock, vault encrypt/decrypt; verify PENDING→ANCHORED only after durable anchor confirmation.
  5. Backup/restore across same and different authorized recipient; reject unrecognized recipient and preserve locked state.
  6. Capture app/device build fingerprint, Android API, ABI, storage type, SQJ/SQVE SHA-256s, logcat, integrity label and anchor state.
- No physical device session was performed in this tool session.

## T5 — Independent crypto review preparation

### Checklist (review required; not approval)

- [ ] HKDF extract/expand inputs, salt, info strings, output length and independent domain separation for DEK/header key/recipient KEK.
- [ ] Header HMAC exact canonical byte coverage, version/suite/recipient binding, constant-time comparison and pre-decrypt verification.
- [ ] GCM nonce uniqueness: per-file random prefix + monotonic chunk index; no index reuse after crash/retry; counter exhaustion rejection.
- [ ] SQJ digest chain canonicalization, sync durability, terminal-state semantics, partial-write recovery and append-terminal behavior.
- [ ] SQJ chunk commitment: exact sequence+digest head preceding each encrypted chunk; durable commit-before-encrypt/write order; crash gap class semantics.
- [ ] Terminal commitment derivation: streamDigest/sqve_id, ordered plaintext chunk digests/chunk_root, terminal sequence, canonical terminal record with commitment zeroed; compare independently.
- [ ] Recipient wrap: ECDH ephemeral key lifecycle, HKDF domain context, recipient key ID, file ID/salt binding, AES-GCM wrap nonce, add/remove/rewrap journal protocol and key rotation.
- [ ] Locked quick-capture threat model: no user-auth prompt/token/key signing during capture; ciphertext-only stage; PENDING status, residual pre-anchor storage-attacker risk disclosed.
- [ ] Deferred anchor: authenticated unlock creates a short-lived verifier context; expiry/revocation mid-operation leaves PENDING; anchor only becomes ANCHORED after signature and durable registry/checkpoint read-back verification.
- [ ] Downgrade: SQVE v1 immutable read/verify only; v2 parse/write by explicit version/suite; reject unsupported suites, malformed fields and fallback.
- [ ] Independent reviewer receives source SHA, exact wire schema, Rust/Android vectors, negative vectors, test environment and known limitations.

### Golden-vector summary status

Rust/Android cross-verification is **NOT PRESENT AS FINAL A35R EVIDENCE** in the inspected files. Existing SQVE V2 sink tests cover framing, encrypted WAV, tampered footer and truncated chunk under current suite/AAD v1. These do not validate the locked suite-0x0002 SQJ-head-bound AAD or terminal SQJ commitment. No golden vector was generated or claimed by ORD-G-015.

## T6 — Exact-head CI and gate closure

Current base SHA: `afa037ca84afd43f885d2870da6ace7259139dac`

- Rust workflow `46217913459`: **SUCCESS** at exact base SHA.
- Cross-platform workflow `46217913479`: **SUCCESS** at exact base SHA.
- Android workflow `46217913491`: **PENDING** at exact base SHA; jobs endpoint returned no jobs at last poll.
- API23 gate: not run; infrastructure debt remains.
- OPEN RUNS: at least Android `46217913491` is pending, so **not empty**.
- Two consecutive Android greens at a final SHA: **NOT ACHIEVED**.
- One-final-push closure commit: **NOT CREATED** because implementation/test blockers above remain and this SHA cannot truthfully be labeled gate closure.

No run was rerun/dispatch invoked without a terminal diagnosis and safe workflow target. PR remains draft/open/unmerged.

## ORD-G-015 commit ledger

| T | Required commit message | Commit SHA | Status |
|---|---|---|---|
| T1 | feat(android): complete SQVE v2 encrypted sink integration | — | BLOCKED: missing SQJ chunk commit binding, terminal commitment, anchor-state integration; crypto contract mismatch |
| T2 | feat(android): implement SQJ durable journal + recovery | — | Existing append/fsync/scanner/orphan detection verified; terminal commitment/footer reconciliation and gap protocol missing |
| T3 | test(android): complete fault/recovery matrix | — | BLOCKED: required app-level fault injection tests not present or executed |
| T4 | docs: device gate coordination + physical test matrix | — | Recorded in this audit; not a standalone source commit |
| T5 | docs: crypto review prep + threat model | — | Checklist recorded here; independent review and A35R vectors pending |
| T6 | docs: final gate closure evidence | — | NOT DONE; gates/open run remain |

This file is the evidence ledger commit only. It does not satisfy T1–T6 completion or Definition of Done.

## Self-audit / open blockers

1. Authoritative SQJ chunk-commit and terminal commitment wire schema/vector must be present and cross-checked against locked A35R before code edits.
2. Integrate a durable per-chunk journal receipt before encryption and bind the resulting sequence/digest in AAD; this requires coordinated Rust/Android implementation and tests, not an isolated sink patch.
3. Implement terminal commitment persistence and authenticated SQVE footer reconciliation; add mismatch rejection tests.
4. Add explicit PENDING/ANCHORED/FAILED state transition and expiry-mid-finalize behavior with real auth-context boundaries; do not manufacture auth.
5. Build the complete crash/ENOSPC/force-stop/orphan test harness and run it on host/emulator, then physical device.
6. API23 secure runner provisioning and controlled gate run.
7. Obtain two consecutive Android greens at one final source SHA, with distinct run IDs, and confirm all runs terminal/OPEN RUNS empty.
8. Keep PR #7 draft/open/unmerged until planner's complete acceptance gate passes.
