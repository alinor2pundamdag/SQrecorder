# SQRecorder User Guide (Android)

This guide describes the basic Android app workflow. Screens and options may vary by build; this is a validation build, not a production release.

## 1. Record audio

1. Open SQRecorder and go to the recording screen.
2. Tap **Record** / the record control to begin a user-started session.
3. When Android asks for microphone permission, allow it for recording. If denied, open App info → Permissions → Microphone and grant access before retrying.
4. Keep the foreground recording notification visible while capture is active. It is a system indicator and may also provide an entry back to the recorder.
5. To finish, tap **Stop** and wait for the app to finalize/save the recording. Confirm the session appears in the Library before leaving.
6. For longer sessions, test screen lock and background behavior on your own device first. Honor/MagicOS may apply battery and app-launch restrictions; follow the physical-device checklist rather than assuming background recording is exempt.

**Important:** Do not force-stop or uninstall the app during a recording. Use disposable audio until integrity and recovery behavior have been validated on your device.

## 2. Browse and play recordings

1. Open **Library** to view saved recordings.
2. Select a recording to open its player/details.
3. Use playback controls to play/pause and seek where available.
4. Use the library's available search, filtering, or sorting controls to locate a recording.
5. Keep the original recording unchanged; any edit or derived output should be treated as a separate file when the app provides that workflow.

## 3. Export a recording

1. Select the recording and open **Export** / the export action.
2. Choose the requested output option, then use Android's system file picker (Storage Access Framework) to select a destination and filename.
3. Confirm the picker selection and wait for the export result.
4. Open the exported file with a compatible audio player and check that it plays and has the expected duration.
5. Canceling the picker should cancel the operation. If export reports an error, keep the original and retry with a writable destination.

The user controls the destination. SQRecorder should not require broad storage access merely to export through SAF.

## 4. Settings

1. Open **Settings** from the app navigation.
2. Review available audio, storage, interface, and advanced preferences.
3. Change one setting at a time and return to the app to observe its effect.
4. Restart the app and verify persistent preferences remain selected.
5. Avoid changing advanced recording or Vault settings during a critical recording.

## 5. Vault / encrypted data

Vault functionality is subject to the repository's crypto, key-provider, and release acceptance gates. Use only disposable test recordings until the device checklist has passed. Never share key material, plaintext test data, or security-sensitive logs.

## 6. Troubleshooting

- **No microphone prompt / recording won't start:** check Android App info → Permissions → Microphone; close competing audio apps and retry.
- **Recording stops in background:** check MagicOS Battery → App launch / Launch management and allow background activity for SQRecorder during testing.
- **Notification missing:** check notification permission and Android's active-app/foreground-service status. Stop and restart only after confirming the recording is safe.
- **Export fails:** choose a local writable folder in the system picker; ensure the destination is available.
- **App crashes or output seems damaged:** preserve the original file and sanitized logs; report build SHA, device/OS version, exact reproduction steps, and test file type.

## Feedback and bug reports

Include app version/commit, Honor/MagicOS build, steps to reproduce, expected versus actual behavior, and sanitized evidence. Do not attach private recordings or secrets.
