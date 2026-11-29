# SQRecorder

**SQRecorder** is a planned offline-first audio/voice recorder. The repository is under active implementation and validation; it is **not a shipped or release-ready application**.

## Repository reality (verified on 2026-11-29)

### Exists on `main`
- A Rust workspace with the `core/session-journal` crate and journal-related validation documentation.
- A Rust B4 CI workflow, acceptance-gate documentation, and Android release-signing continuity notes.
- Architecture, evidence-preservation, and security direction documented in the repository.

The current `main` branch is a small Rust-only foundation. It does **not** contain an installable Android app, KMP modules, iOS/watchOS/Wear OS/Windows/macOS/Linux application shells, or a release artifact.

### Exists on the controlled candidate branch / open PR work
- Rust vault, journal and durable-storage implementation work.
- Kotlin Multiplatform shared domain and Android Vault/capture code, including an Android app shell.
- SQVE v2 streaming and Android provider/test implementation slices.

These candidate changes are not merged to `main`; they remain under PR review and validation. Latest inspected controlled-candidate head: `b13c09faffc3ff46f23d4a91d531bca03ae7bb83`, PR #7 open/draft/unmerged.

## Product direction

- Audio/voice recording only; no screen recording.
- Preserve original capture and journal evidence; fail closed on integrity/authentication ambiguity.
- SQVE v2 is the current encrypted write/finalization target; SQVE v1 is legacy read/verification only. Production acceptance is still gated.
- Android is the first implementation target. Other platforms (Wear OS, iOS/iPadOS, watchOS, Windows, macOS, Linux, JVM/Java integrations) are **planned compatibility targets**, not delivered applications.

## Not yet delivered / not claimed

No official release, signed installer, production app package, physical-device acceptance, independent cryptographic review, or complete cross-platform app has been verified.

Features such as speaker diarization, live transcription, translation, nine-style widget matrix, continuous microphone operation, and polished multi-platform UI are **planned or unspecified—not implemented/released claims**. Their final scope and batch acceptance must follow the canonical planner-approved roadmap.

## Current blocking gates

- Android API 23 provider/device test rerun and exact-head CI closure.
- Authenticated SQJ → SQVE v2 finalization and crash-safe recovery integration.
- Crash/fault matrix and independent cryptographic/security review.
- Physical Android device testing; platform-specific provider/app work for each release target.
- Release signing, provenance/SBOM, reproducible build and final review.

PRs #2 and #7 must remain draft/open/unmerged until every required exact-head CI, security, review, and physical-device acceptance gate passes.

## Evidence

- Main HEAD at this README correction: `1ca46e8413759e595c94b49f3df9444c02bf0ee7`.
- Candidate CI and PR state are recorded in `docs/PROJECT_STATE.md` and `docs/ORDERS.md`; refresh those records when HEAD changes.
- Unknown or unverified claims are intentionally not presented as facts.
