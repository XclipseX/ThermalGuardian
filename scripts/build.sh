#!/usr/bin/env bash
# Build patched Thermal Guardian APK. Needs: java, apktool.jar ($APKTOOL), apksigner+zipalign (Android build-tools).
set -euo pipefail
LIMIT="${LIMIT:-20}"
APKTOOL="${APKTOOL:-apktool.jar}"
OUT=build
rm -rf "$OUT" && mkdir -p "$OUT"
java -jar "$APKTOOL" d -f -o "$OUT/src" apk/Thermal_Guardian.apk
python3 scripts/patch.py "$OUT/src" "$LIMIT"
java -jar "$APKTOOL" b -o "$OUT/unsigned.apk" "$OUT/src"
if command -v zipalign >/dev/null && command -v apksigner >/dev/null; then
  [ -f "$OUT/debug.jks" ] || keytool -genkeypair -keystore "$OUT/debug.jks" -storepass android -keypass android \
      -alias key -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=ThermalGuardian Patched"
  zipalign -f -p 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
  apksigner sign --ks "$OUT/debug.jks" --ks-pass pass:android --key-pass pass:android \
      --out "$OUT/Thermal_Guardian_patched.apk" "$OUT/aligned.apk"
  echo "Built $OUT/Thermal_Guardian_patched.apk"
else
  echo "zipalign/apksigner not found; unsigned APK at $OUT/unsigned.apk"
fi
