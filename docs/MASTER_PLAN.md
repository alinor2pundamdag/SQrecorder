# SQRecorder GitHub Track — Canonical Master Plan

**Authority:** QWEN-PRIME, planner-of-record. **Track:** GitHub cross-platform core + platform adapters.

## Release scope
The FIRST OFFICIAL RELEASE is **Android only** (sideload + Play). Wear OS and Windows are post-1.0 batches and are not release gates.

## Ratified batch numbering
The GitHub-track canonical batches are:
B0 audit/governance; B1 build foundation; B2 ABI/PCM; B3 KMP/domain; B4 journal/Vault/durable; B5 Android; B6 DSP; B7 model/capability; B8 recovery/UI integration; B9 Wear; B10 Windows; B11 editing/export; B12 fault/compatibility matrix; B13 release pipeline; B14 independent audit.

Each batch gate requires **frozen contracts + conformance tests + exact-head CI green + ledger entry**. No batch is accepted on estimate alone.

## Contract naming
SQVE v2 (encrypted write/finalize), SQJ v1 (journal), and SQAC (atomic publisher) are ratified as GitHub-track implementations of canonical semantics, conditional on invariants L1–L12 below. v1 containers are read/migrate only.

## Locked invariants
- **L1:** No silent audio loss. Queue overrun = controlled stop + integrity incident.
- **L2:** Lifecycle × Integrity states are orthogonal. UI observes; it never mutates domain state.
- **L3:** Capture epoch increments only on route change, dead-object, or reopen. Pause/resume stays in the same epoch and emits PAUSE markers.
- **L4:** Journal + file manifest are recovery authority; any database is a projection only.
- **L5:** Evidence chain is append-only. Migrations never rewrite ciphertext or old signatures.
- **L6:** Vault uses asymmetric wrapping (public encrypt/private decrypt), per-recording AEAD file key, unique per-chunk nonce + tag, and no plaintext audio staging on disk in vault mode.
- **L7:** Versioned C ABI, opaque handles, fixed-width types; no panic/exception crosses FFI.
- **L8:** Canonical PCM is 48 kHz mono S16LE (44.1 kHz fallback), even-byte frame alignment, explicit gaps/epochs, no silent reinterpretation.
- **L9:** Capability manifests are signed + hashed; providers are runtime-discovered, never assumed; invalid/revoked artifacts are rejected.
- **L10:** Motion/splash is isolated from capture hot path; reduced-motion bypasses decoder; startup is non-blocking.
- **L11:** 16 KB ELF alignment is mandatory for arm64-v8a; advisory for armeabi-v7a (A33).
- **L12:** Documentation is state-honest; every claim matches physical state; unimplemented features are labeled PLANNED.

## Acceptance discipline
Exact source SHA, command/run ID, result, test evidence, and ledger entry are mandatory. CI infrastructure failure is not product acceptance. Physical device, independent audit, and release gates remain explicit until evidence and owner/planner sign-off exist.


> Supersedes the prior noncanonical missing-source placeholder. Canonical source: user-conveyed ORD-G-005 planner text; source SHA is this commit.
