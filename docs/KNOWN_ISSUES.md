# Known Issues and Release Gates

This file tracks unresolved correctness, security, and release-validation items. These are not all source TODOs; they are explicit open gates discovered in the project validation records. Do not remove an item without attaching reproducible evidence and updating the relevant planner/validation record.

## Physical device validation — NOT RUN
- Honor 200 Pro / Android 16 / MagicOS real-device acceptance has not been completed.
- Background microphone capture must be validated against MagicOS battery optimization and app-launch controls.
- Foreground notification persistence, call/audio-focus interruptions, SAF export destinations, and device-backed Vault behavior require hands-on results.
- Use [DEVICE_TESTING_CHECKLIST.md](DEVICE_TESTING_CHECKLIST.md); attach sanitized evidence and mark every case.

## Capture integrity / crash recovery — release gate
- Complete crash-cut, force-stop, power-loss, ENOSPC, torn-footer, and atomic-rename recovery matrix remains outstanding.
- Verify startup reconciliation and authenticated recovery against the actual SQJ/Vault artifacts; do not infer recovery from a successful unit test.
- Physical route-change, permission-revocation, thermal, storage-pressure, and long-session tests remain required.

## Vault / cryptographic release gate
- Exact-head cross-platform provider conformance, golden-vector coverage, independent security review, and the full release gate matrix must be completed before production release.
- Device Keystore behavior, authenticated decrypt, tamper rejection, and plaintext cleanup must be verified on target hardware.
- Do not publish a production-signed APK or treat unsigned CI Release assembly as a release candidate without approved signing provenance.

## CI emulator reliability
- Prior GitHub-hosted Android emulator jobs failed while waiting for `emulator-5554` to appear / boot. This is a runner infrastructure failure, not a passing device test.
- The APK-only workflow avoids emulator/connected tests and is limited to Gradle assemble tasks plus artifact upload. Its success does not close emulator, instrumentation, or physical-device gates.

## Toolchain / build reproducibility
- A verified Gradle wrapper is not checked into this repository. CI installs a pinned Gradle distribution; local builds must use a compatible verified installation.
- Keep generated binaries, wrapper distributions, signing materials, and user audio out of source control unless their provenance and inclusion are explicitly approved.

## Source marker audit (ORD-G-029)
- Inspected the 106 Kotlin files enumerated from the candidate branch's recursive Git tree for case-insensitive `TODO`, `FIXME`, and `HACK` markers.
- No matching markers were found in the inspected Kotlin source/test files; no trivial placeholder logic was silently removed and no marker was reclassified as an unresolved source TODO.
- Repository code-search endpoint also returned no results for these marker terms. This source audit does not imply that the above release gates are closed.
