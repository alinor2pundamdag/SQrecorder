# SQRecorder

SQRecorder is an **offline-first audio/voice recorder** focused on reliable capture, preservation of original audio, and explicit user-controlled workflows. It is not a screen recorder: no screen capture or MediaProjection is part of the product.

> **Release status:** The Android application and cross-platform code are under controlled validation. A successful APK assembly proves buildability only; it does not establish production acceptance, cryptographic release approval, or physical-device compatibility. See [project state](docs/PROJECT_STATE.md) and [B5 validation](docs/implementation/b5-validation.md).

## Android app surfaces

The Android app currently contains recording and foreground-service components, a recording library/player, export UI, settings, and supporting audio/data modules. Build and test evidence is available from GitHub Actions.

Feature implementation and acceptance are separate: scheduled capture, backup/restore, transcription/diarization, audio processing, and Vault paths may have platform, provider, or release gates. Consult the validation records before relying on a gated feature for important recordings.

## Download a CI APK

1. Open the repository's [Actions](https://github.com/alinor2pundamdag/SQrecorder/actions).
2. Select **APK-only Build (No Emulator)**.
3. Open the latest successful run on the `b4-b5-controlled-validation-candidate` branch.
4. In **Artifacts**, download `sqrecorder-apk-debug-release`.
5. Extract the ZIP. Debug and Release APKs are separated by their output directories and ABI splits. Install the APK matching your device architecture; Honor 200 Pro is ARM64, so use the `arm64-v8a` APK.

Artifacts expire according to the workflow's retention policy (14 days at the time of writing). Always use a successful run and verify the artifact's commit SHA. Debug builds are for testing, not Play Store distribution. Release APK assembly is unsigned unless a release-signing configuration is explicitly provided; never install a release artifact as signed/production-ready based on assembly alone.

## Build locally

The repository does not currently check in a verified Gradle wrapper. Use a locally installed Gradle version compatible with the project (CI installs Gradle 9.5.0) and JDK 17:

```bash
gradle :android:app:assembleDebug
gradle :android:app:assembleRelease
```

The APK-only workflow runs both assemble tasks and uploads outputs. It intentionally does **not** run emulator or connected-device tests. Full test workflows remain separate.

## Architecture overview

- **Kotlin Multiplatform (KMP):** shared domain and capability contracts in `shared/`; platform boundaries keep Android APIs out of shared code.
- **Android application:** native app/service and UI adapters under `android/app`.
- **Preferences DataStore:** typed user settings persisted with AndroidX DataStore.
- **Room:** local structured recording/library metadata and Android persistence.
- **ExoPlayer (Media3):** playback implementation for the Android player.
- **Rust:** portable audio/crypto components with versioned native interfaces where integrated.
- **Evidence model:** WAV capture, integrity metadata, and journal/checkpoint contracts are designed to protect original recordings; exact end-to-end Vault/recovery acceptance remains governed by the documented release gates.

Architecture details: [system boundaries](docs/architecture/system-boundaries.md), [platform compatibility](docs/architecture/platform-compatibility.md), [SQVE v2 design](docs/security/sqve-v2-envelope-design.md), and [batch roadmap](docs/implementation/batch-roadmap.md).

## Physical-device release readiness

Use the [Honor 200 Pro / Android 16 / MagicOS checklist](docs/DEVICE_TESTING_CHECKLIST.md) before claiming device acceptance. Background capture requires checking MagicOS app-launch and battery restrictions. A GitHub-hosted emulator timeout is an infrastructure limitation; it does not replace physical-device verification.

## Security

Do not commit API credentials, signing keys, local configuration, user recordings, or decrypted Vault material. Use GitHub Actions secrets or a secure local secret store for signing. Never publish a release-signed APK until signing provenance and release gates are approved.
