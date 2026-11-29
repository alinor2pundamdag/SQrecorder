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
- T6 verification CI definition: pending this commit and exact-head Actions result.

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

Exact target compilation and tests are delegated to the existing OS-specific CI matrix, which explicitly includes named desktop JVM test/compile and existing Android-KMP dependency builds. Report CI outcomes only after querying the final commit SHA. No local Gradle execution is claimed.
