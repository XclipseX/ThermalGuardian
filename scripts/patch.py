#!/usr/bin/env python3
"""Patch decoded Thermal Guardian smali: remove the system-imposed threshold range.

The app asks the system for the supported control level (getSupportedControlLevel) and
uses it as the SeekBar range [-N, +N] (threshold = 38 + delta C).
We force N = LIMIT so the slider spans 38-LIMIT .. 38+LIMIT C.
Usage: patch.py <apktool-decoded-dir> [limit]
"""
import re, sys, pathlib

root = pathlib.Path(sys.argv[1])
limit = int(sys.argv[2]) if len(sys.argv) > 2 else 20
pat = re.compile(
    r'(invoke-virtual \{p1\}, Ljava/lang/Integer;->intValue\(\)I\s+(?:\.line \d+\s+)*move-result p1)'
    r'(\s+(?:\.line \d+\s+)*new-instance v0, Ljava/lang/StringBuilder;\s+(?:\.line \d+\s+)*'
    r'const-string v1, "getSupportedControlLevel -- ")')
n = 0
for f in root.glob('smali*/**/*.smali'):
    s = f.read_text()
    if 'getSupportedControlLevel -- ' not in s:
        continue
    s2, c = pat.subn(lambda m: m.group(1) + f'\n\n    const/16 p1, {hex(limit)}' + m.group(2), s)
    if c:
        f.write_text(s2); n += c; print('patched', f)
if n == 0:
    sys.exit('patch anchor not found')

# ---- Rename package / label so it installs side by side with the original app ----
NEW_PKG = "com.xclipsex.thermalguardian"
OLD_PKG = "com.samsung.android.thermalguardian"
NEW_LABEL = "Thermal Guardian Mod"

# 1) manifest package (apktool rewrites it on build)
y = root / "apktool.yml"
y.write_text(re.sub(r"renameManifestPackage:.*", f"renameManifestPackage: {NEW_PKG}", y.read_text()))

# 2) manifest: provider authority + custom permission must be unique per package, and new label
m = root / "AndroidManifest.xml"
t = m.read_text()
t = t.replace(f'package="{OLD_PKG}"', f'package="{NEW_PKG}"', 1)
t = t.replace(f"{OLD_PKG}.androidx-startup", f"{NEW_PKG}.androidx-startup")
t = t.replace(f"{OLD_PKG}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION", f"{NEW_PKG}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION")
t = t.replace('android:label="@string/app_name"', f'android:label="{NEW_LABEL}"', 1)
m.write_text(t)

# 3) same permission string used in code (registerReceiver)
for f in root.glob("smali*/**/*.smali"):
    s = f.read_text()
    if f"{OLD_PKG}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" in s:
        f.write_text(s.replace(f"{OLD_PKG}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION", f"{NEW_PKG}.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"))
        print("renamed permission in", f)

# ---- Make the app show up in the launcher (original only has category INFO) ----
t = m.read_text()
t = t.replace('<category android:name="android.intent.category.INFO"/>',
              '<category android:name="android.intent.category.INFO"/>\n                <category android:name="android.intent.category.LAUNCHER"/>', 1)
m.write_text(t)

# ---- Increase versionCode every build so new builds update the previous one ----
import os
build = int(os.environ.get("BUILD_NUM", "0"))
y.write_text(re.sub(r"versionCode: (\d+)", lambda x: f"versionCode: {int(x.group(1)) + build}", y.read_text()))
