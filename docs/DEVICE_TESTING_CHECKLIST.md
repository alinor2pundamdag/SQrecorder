# Physical Device Test Checklist — Honor 200 Pro

**Target:** Honor 200 Pro · Android 16 · MagicOS  
**Build under test:** APK artifact SHA-256: ____________________  
**APK version / commit:** ____________________  
**Tester / date:** ____________________  
**Result legend:** PASS / FAIL / BLOCKED / NOT RUN. Record evidence for every failure.

> This checklist is a readiness protocol, not a claim that physical testing has passed. Perform on a clean install and again as an upgrade where noted. Do not test with sensitive recordings.

## 0. Install and baseline
- [ ] Install the debug APK from the APK-only GitHub Actions artifact; record package/version.
- [ ] Confirm launch, navigation, and app exit/relaunch work without crash.
- [ ] Confirm Android reports target SDK and app permissions as expected.
- [ ] Capture device model, Android build number, MagicOS version, battery state, and build SHA.

## 1. Microphone permission and MagicOS background behavior
- [ ] Fresh install: start recording; verify runtime microphone permission prompt.
- [ ] Deny permission: app shows a recoverable explanation; no recording/service starts.
- [ ] Grant permission; start recording and confirm elapsed time / file growth.
- [ ] While recording, press Home and lock the screen for 5, 15, and 30 minutes; verify recording continues and audio remains intelligible.
- [ ] Open Settings → Apps → SQRecorder → Permissions; verify Microphone is allowed while in use as required by the foreground flow.
- [ ] MagicOS battery management: Settings → Battery → App launch / Launch management (labels vary by MagicOS build). Set SQRecorder to **Manage manually** and allow auto-launch, secondary launch, and background activity for the test. Record the original and selected settings.
- [ ] Repeat with default battery optimization; note whether MagicOS kills or pauses recording. Never treat an OEM-killed session as a successful uninterrupted recording.
- [ ] Check battery optimization / background restrictions; verify the app explains recovery when system policy stops it.
- [ ] Reboot device; confirm no hidden or automatic microphone recording starts.

## 2. Foreground service and notification persistence
- [ ] Start recording; confirm a persistent foreground-service notification appears promptly.
- [ ] Verify notification identifies recording and exposes only supported controls/status.
- [ ] Swipe notification shade, lock device, and switch apps; notification remains while recording.
- [ ] Tap notification; it returns to the active recorder without creating a second session.
- [ ] Stop recording from the app; notification disappears and service stops.
- [ ] If notification permission is denied (Android 13+), verify service behavior and app messaging; record whether system surfaces the service in its active-app UI.
- [ ] Force-stop from system Settings only after recording is stopped; verify no orphan service or corrupt file.

## 3. Audio focus and interruptions
- [ ] Record with speaker output muted/quiet environment; verify clean start and stop.
- [ ] While recording, receive an ordinary cellular call. Record whether capture pauses, continues, or is interrupted by OS; verify no crash and a clear session outcome.
- [ ] Repeat with VoIP call (if available), alarm, navigation prompt, and another app playing audio.
- [ ] Verify focus loss/return does not create duplicate recorder instances, truncate final WAV, or leave notification running.
- [ ] Play a saved recording while another media app is active; verify focus behavior and restoration.
- [ ] Check Bluetooth headset connected/disconnected during capture; note selected input route and any discontinuity.

## 4. Storage Access Framework (SAF) export
- [ ] Export a short recording using the system document picker to internal storage (Downloads or user-selected folder).
- [ ] Export to a user-created folder; confirm returned URI persists and file is readable.
- [ ] Export to removable/USB storage if supported; confirm permission and error handling.
- [ ] Cancel the picker; app returns safely without false success.
- [ ] Select a read-only, unavailable, or disconnected destination where possible; app reports failure without deleting source.
- [ ] Reopen exported file in a compatible audio player; verify duration, codec/container, and audible content.
- [ ] Confirm source recording remains intact after export and filenames do not overwrite unexpectedly.

## 5. Vault encryption/decryption (device verification)
- [ ] Use a disposable test recording and the app's supported Vault flow only; do not use personal content.
- [ ] Verify encryption completes and the resulting vault object is not a playable plaintext WAV.
- [ ] Verify authenticated decrypt/read returns byte-identical original payload (compare SHA-256 when a test harness/export permits).
- [ ] Close/reopen app and verify authorized decrypt still succeeds with device-keystore-backed key.
- [ ] Lock/unlock device; repeat authorized read.
- [ ] Attempt wrong key / tampered ciphertext / truncated object using test fixtures only; verify authentication failure and no partial plaintext is presented as valid.
- [ ] Verify failure/cancel leaves source safe and temporary plaintext is cleaned up.
- [ ] Record algorithm/version, test fixture ID, result, and log evidence. Do not capture or share key material.

## 6. Data integrity, lifecycle, and UX
- [ ] Record 10 seconds, 2 minutes, and a longer test; playback matches expected duration.
- [ ] Pause/resume (if exposed); confirm state, file, and elapsed-time behavior.
- [ ] Rotate screen / background / return; UI reflects actual service state.
- [ ] Kill process during a disposable test; relaunch and inspect recovery behavior, never assume recovery succeeded without checking file integrity.
- [ ] Verify library search/sort/filter and playback controls where present.
- [ ] Verify settings persist across process restart.
- [ ] Verify no recording data or credentials appear in logs, notifications, or exported metadata.

## Evidence and disposition
- [ ] Attach screenshots/video with notification and settings (redact personal data).
- [ ] Attach sanitized logcat excerpt and recording integrity measurements.
- [ ] List all FAIL/BLOCKED/NOT RUN items and issue IDs.
- [ ] Physical-device gate owner signs off only after every required case passes.

**Final device gate:** ☐ PASS ☐ FAIL ☐ BLOCKED  
**Notes / issue links:**  
