#!/usr/bin/env bash
# Installs the x86_64 release APK, opens the app and fails if it crashes.
set -euo pipefail
pkg=com.i3mitrakosh.papersnap
mkdir -p smoke
adb install -g apks/app-x86_64-release.apk
adb logcat -c
adb shell am start -W -n "$pkg/.MainActivity"
sleep 20
adb exec-out screencap -p > smoke/screen.png
adb logcat -d > smoke/logcat.txt
if grep -A15 "FATAL EXCEPTION" smoke/logcat.txt | grep -q "$pkg"; then
  grep -A30 "FATAL EXCEPTION" smoke/logcat.txt
  exit 1
fi
adb shell pidof "$pkg"
echo "App is running."
