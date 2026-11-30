# ORD-G-022 — Test Execution & APK Verification

Evidence branch: `b4-b5-controlled-validation-candidate`
Baseline tested commit: `c06ba3f39479f3d7bc1e61d25668ad85d722bb70`
Evidence source: GitHub Actions exact-head CI; no local SQRecorder checkout/Android SDK was available to execute shell commands in this assistant runtime. Do not describe CI as local execution.

## T1 — Unit tests
Workflow Run ID: 46281115112
URL: https://github.com/alinor2pundamdag/SQrecorder/actions/runs/46281115112

The workflow executed `gradle :android:app:assembleDebug :android:app:testDebugUnitTest --no-daemon --max-workers=2`; task completed BUILD SUCCESSFUL. Downloaded and parsed the uploaded JUnit XML artifact:
Artifact ID: 15318647007
URL: https://api.github.com/repos/alinor2pundamdag/SQrecorder/actions/artifacts/15318647007

Counts from six XML suite files: **21 total, 21 passed, 0 failed/errors, 0 skipped**. The report artifact is attached to this workflow and expires 2026-12-06.

## T2 — App instrumented tests
Requested task was `:app:connectedDebugAndroidTest`; actual app module is `:android:app`.
Verified repository has no `android/app/src/androidTest` directory or app instrumentation test suite. The latest Vault workflow ran `:shared:vault-keystore-android:connectedAndroidDeviceTest` on API 36 emulator and its workflow job succeeded, but this is a Vault-module bridge test, **not** the requested app-level instrumentation suite. App instrumented total/pass/fail: **NOT EXECUTED / NOT CONFIGURED**; no fabricated test count.

## T3 — Debug APK size
Pack 3 workflow Run ID: 46281115057
URL: https://github.com/alinor2pundamdag/SQrecorder/actions/runs/46281115057

CI executed `:android:app:assembleDebug` and measured generated APKs using `stat -c %s`; the APK-size enforcement step succeeded. Android ABI splits mean there is no single `app-debug.apk` at this output. Exact files:
- `app-x86_64-debug.apk`: 11,856,297 bytes = 11.856297 MB (decimal)
- `app-arm64-v8a-debug.apk`: 11,857,195 bytes = 11.857195 MB (decimal)
- Combined: 23,713,492 bytes = 23.713492 MB (decimal)
Largest individual APK and combined size are both below 25,000,000 bytes. CI's enforced per-APK ceiling is 26,214,400 bytes (25 MiB), which both satisfy.

## T4 — Coverage
**NOT CONFIGURED.** Inspected root and app Gradle configuration and workflows: no JaCoCo plugin/configuration or coverage task/report invocation is present. Line coverage and branch coverage: unavailable; not 0%.

## T5 — Summary

| Test Type | Total | Passed | Failed | Coverage |
|---|---:|---:|---:|---|
| Unit Tests | 21 | 21 | 0 | NOT CONFIGURED |
| App Instrumented | NOT EXECUTED | — | — | NOT CONFIGURED |

APK largest split: **11.857195 MB**; combined split outputs: **23.713492 MB**.

**Overall verdict: FAIL / INCOMPLETE for ORD-G-022 acceptance.** Unit tests passed and APK is below the requested threshold, but app-level instrumented tests were not configured/executed. Coverage is not configured. No test failures were observed in the executed unit or Vault-emulator workflow.

## Limits
- CI evidence is verified; commands were not run locally in this assistant runtime.
- Vault emulator bridge success does not substitute for app instrumentation.
- No coverage percentage or nonexistent test count is claimed.


Checkpoint T2: App-level connected instrumentation test availability inspected. No app androidTest source suite exists; the app-level task was not falsely recorded as executed. Existing Vault-module API 36 connected test is documented as a separate validation.

Checkpoint T3: Exact ABI-split APK byte sizes and threshold comparison recorded from Pack 3 CI output.

Checkpoint T4: Coverage configuration checked in project Gradle files/workflows; JaCoCo/coverage task absent. Coverage explicitly marked NOT CONFIGURED, not zero.

Checkpoint T5: Final evidence table, exact run/artifact references, size metrics, caveats, and FAIL / INCOMPLETE verdict committed. This report does not claim local execution or unconfigured instrumentation/coverage.