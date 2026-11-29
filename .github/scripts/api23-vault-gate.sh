#!/usr/bin/env bash
set -uo pipefail
LOG="${RUNNER_TEMP:-/tmp}/api23-connected-test.log"
adb shell locksettings set-pin 1234 || echo "API23 locksettings provisioning unavailable; secure credential is not verified."
run_tests() {
  gradle :shared:vault-keystore-android:connectedAndroidDeviceTest --no-daemon --max-workers=2 2>&1 | tee "$LOG"
}
pm_signature() {
  grep -Eqi "Could not access the Package Manager|Failed to install split APK|Failed to create install session|DELETE_FAILED_INTERNAL_ERROR|INSTALL_FAILED_(INTERNAL_ERROR|INSUFFICIENT_STORAGE)" "$LOG"
}
diagnostics() {
  adb shell getprop sys.boot_completed || true
  adb shell service check package || true
  timeout 20s adb shell dumpsys package || true
  adb logcat -d -t 2500 | grep -Ei "PackageManager|system_server|Watchdog" | tail -n 160 || true
}
for attempt in 1 2 3 4; do
  if run_tests; then exit 0; fi
  if ! pm_signature; then
    echo "API23 TEST FAILURE (not Package Manager infra-debt); fail fast."
    tail -n 50 "$LOG"
    exit 1
  fi
  if [ "$attempt" -lt 4 ]; then
    delay=$((attempt * 30))
    echo "API23 INFRA-DEBT: Package Manager APK install failure; retry $((attempt + 1))/4 after ${delay}s."
    sleep "$delay"
    adb shell service check package || true
    adb shell pm list packages >/dev/null 2>&1 || true
  else
    echo "API23 INFRA-DEBT: PM install failure persists after 4 attempts (30/60/90s backoff); API23 NOT PASSED."
    diagnostics
    tail -n 50 "$LOG"
    exit 1
  fi
done
