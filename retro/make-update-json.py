#!/usr/bin/env python3
"""Writes the update manifest the app's built-in updater reads.

Usage: make-update-json.py <versionName> <versionCode> <changelog-file> <out-file>
Format matches SharedModules/appupdatechecker2 (AppVersionChecker).
"""
import json
import sys

BASE = "https://github.com/ahmad016/SmartTube-Retro/releases/download/latest/"

version_name, version_code, changelog_file, out_file = sys.argv[1:5]

with open(changelog_file, encoding="utf-8") as f:
    changelog = [line.strip() for line in f if line.strip()][:15] or ["Updated build"]

manifest = {
    "package": {
        "downloadUrl": BASE + "smarttube_retro_armeabi-v7a.apk",
        "downloadUrlList_arm64-v8a": [BASE + "smarttube_retro_arm64-v8a.apk"],
        "downloadUrlList_armeabi-v7a": [BASE + "smarttube_retro_armeabi-v7a.apk"],
        "downloadUrlList_x86": [BASE + "smarttube_retro_x86.apk"],
        "downloadUrlList": [BASE + "smarttube_retro_universal.apk"],
    },
    version_name: {
        "versionCode": int(version_code),
        "changelog": changelog,
    },
}

with open(out_file, "w", encoding="utf-8") as f:
    json.dump(manifest, f, indent=2, ensure_ascii=False)
print(f"Wrote {out_file} for {version_name} ({version_code})")
