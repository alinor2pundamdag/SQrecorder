#!/usr/bin/env bash
set -uo pipefail
LOG="${RUNNER_TEMP:-/tmp}/api23-connected-test.log"
adb shell locksettings set-pin 1234 || true
run_tests() {
  gradle :shared:vault-keystore-android:connectedAndroidDeviceTest --no-daemon --max-workers=2 2>&1 | tee "$LOG"
}
pm_signature() {
  grep -Eq "Could not access the Package Manager|Failed to install split APK|Failed to create install session|DELETE_FAILED_INTERNAL_ERROR" "$LOG"
}
wait_boot() {
  adb wait-for-device
  local i
  for i in $(seq 1 90); do
    if [ "$(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = "1" ]; then return 0; fi
    sleep 2
  done
  return 1
}
diagnostics() {
  adb shell getprop sys.boot_completed || true
  adb shell service check package || true
  timeout 20s adb shell dumpsys package || true
  adb logcat -d -t 2500 | grep -Ei "PackageManager|system_server|Watchdog" | tail -n 160 || true
}
if run_tests; then exit 0; fi
if ! pm_signature; then
  echo "API23 failure is NOT the Package Manager install signature; fail fast, no retry."
  exit 1
fi
echo "PM install signature detected; bounded reboot + single retry."
adb reboot || true
if ! wait_boot; then echo "BOOT TIMEOUT AFTER REBOOT"; diagnostics; exit 1; fi
if ! timeout 20s adb shell pm list packages >/dev/null 2>&1; then
  echo "PM UNHEALTHY AFTER REBOOT"; diagnostics; exit 1
fi
if run_tests; then exit 0; fi
diagnostics
exit 1
