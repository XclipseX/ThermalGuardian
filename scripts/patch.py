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
