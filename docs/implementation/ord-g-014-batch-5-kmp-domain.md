# ORD-G-014 — Batch 5 KMP Domain Layer

## Execution record

Implementation branch: `b4-b5-controlled-validation-candidate`

Batch scope: shared recording domain contracts only. Platform behavior remains in platform adapters; no audio I/O, storage, cryptographic implementation, UI, or secrets are introduced.

### Commits

- T1 module configuration: `f1f60c41dbb5d642d45e52d59a5340e7fcf068b9`
- T2 orthogonal recording state: `494c491c77c9c843fc9f435af36dca0e73240d78`
- T3 controller contract: `519c6cc422ced2080d87becbb9cf5034e84a379f`
- T4 serializable metadata: `a0fee3b272c24287aff5cc25a3137969a133c663`
- T5 capability contracts: `a33bb20183e35686fc4e2275bf69ea440b872c2b`
- T6 CI task-definition commit: `92106771ad40c3526c85bf0f62a8acf25f7211b6`.
- T6 corrective verification commit: `05dc1e1159a4e92ebea7bdffd19ba6b0ee227e42` (desktop target naming, target-task corrections, Android host-test wiring, and per-recording integrity reset).

### Files added/modified

- Modified `build.gradle.kts`
- Modified `shared/domain/build.gradle.kts`
- Added `shared/domain/src/commonMain/kotlin/RecordingState.kt`
- Added `shared/domain/src/commonTest/kotlin/RecordingStateTest.kt`
- Added `shared/domain/src/commonMain/kotlin/RecordingController.kt`
- Added `shared/domain/src/commonTest/kotlin/RecordingControllerContractTest.kt`
- Added `shared/domain/src/commonMain/kotlin/RecordingMetadata.kt`
- Added `shared/domain/src/commonTest/kotlin/RecordingMetadataTest.kt`
- Added `shared/domain/src/commonMain/kotlin/Capability.kt`
- Added `shared/domain/src/commonTest/kotlin/CapabilityContractTest.kt`
- Modified `.github/workflows/platform-compatibility.yml`

### Verification boundary

The repository snapshot did not contain `gradlew` or `gradle/wrapper/`; the checked-in CI installs Gradle 9.7.0 and invokes `gradle`. Therefore the literal local command `./gradlew :shared:domain:build` cannot be executed from this checkout without adding a wrapper (not added as unrequested bootstrap scope).

Exact target compilation and tests are delegated to the existing OS-specific CI matrix, which explicitly includes named desktop JVM test/compile and existing Android-KMP dependency builds. Exact-head verification on `05dc1e1159a4e92ebea7bdffd19ba6b0ee227e42`: Rust contract Run `46225470450` SUCCESS; cross-platform matrix Run `46225470412` SUCCESS; Android Vault Run `46225470392` has passed its Android adapter/domain host-test step and is still completing app/emulator checks. The cross-platform Gradle logs contain `BUILD SUCCESSFUL` on Linux (1m35s, 14 actionable tasks), Windows (1m45s), and macOS (2m27s). Desktop `desktopTest` passed; 32 `@Test` methods were found across `commonTest` at this SHA. No failure result is reported by these successful test tasks.

The literal `./gradlew` commands were not executable because this repository SHA has no `gradlew` or `gradle/wrapper/`; CI uses installed Gradle 9.7.0 and target-specific tasks. The aggregate `:shared:domain:build` and `:shared:domain:test` task names were not invoked verbatim; target build/test tasks listed in the matrix and Android host test were executed. No local Gradle execution is claimed.
