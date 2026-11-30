# ORD-G-024 — CI-based verification record

Status: **CI result capture blocked / acceptance not verified**

## Scope and implementation

- Workflow: `.github/workflows/test-execution.yml`
- Branch trigger: push to `b4-b5-controlled-validation-candidate`
- Runner setup: GitHub-hosted Ubuntu, Temurin JDK 17, Gradle setup action
- Unit test command: `./gradlew :android:app:testDebugUnitTest --no-daemon`
- JUnit XML capture and artifact upload: `sqrecorder-junit-results`
- APK build: `./gradlew :android:app:assembleDebug --no-daemon`
- APK size check: each generated debug APK and aggregate output must be strictly below 25,000,000 bytes (25 MB decimal); reports file size and uploads APKs as `sqrecorder-debug-apks`
- JaCoCo: version 0.8.11; Gradle report task `:android:app:testDebugUnitTestCoverage`; XML/HTML output artifact `sqrecorder-jacoco-coverage`

## Verification evidence

This assistant can write repository files and commits through the GitHub integration. The available workflow-run lookup only returns pull-request-triggered runs and returned an empty list for the push commits. The integration does not expose a list/search endpoint for push-triggered workflow runs or a direct workflow dispatch action. The public Actions page was not retrievable in this session.

Therefore the following are **not verified** and are intentionally not represented as successful:

| Metric | Result |
|---|---|
| Workflow run ID / final conclusion | Not retrievable from available GitHub actions |
| Unit test total / passed / failed | Pending CI JUnit artifact |
| APK size from this ORD-G-024 run | Pending CI logs/artifact |
| Line / branch coverage | Pending CI JaCoCo XML |
| Workflow log evidence | Not accessible without run/job ID |

Prior ORD-G-022 evidence (21 unit tests passed and debug APK measurements) is historical baseline evidence only; it is not substituted for this new workflow's execution.

## Commit and branch state

All workflow and Gradle changes were committed to `b4-b5-controlled-validation-candidate`. The requested T1, T2, and T3 changes are present. T3 touched both Gradle configuration and workflow artifact steps, so it required separate GitHub Contents API commits. Follow-up corrective commits were made after detecting malformed file content in the first JaCoCo edit; the final Gradle file was fetched back and its import/plugin/task prefix verified.

## Gate decision

**ORD-G-024: NOT COMPLETE.** Do not mark CI workflows passed, do not claim coverage percentages, and do not close/merge PR #7. Completion requires retrieving the push-triggered run, inspecting its terminal conclusion and logs, then parsing the JUnit XML, APK measurement output, and JaCoCo XML from that exact run.
