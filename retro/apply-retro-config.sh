#!/usr/bin/env bash
# Applies SmartTube Retro identity at build time (CI only, never committed),
# so upstream files stay untouched and upstream merges don't conflict here.
#
# Usage: retro/apply-retro-config.sh <versionCode> <versionName>
set -euo pipefail

VERSION_CODE="$1"
VERSION_NAME="$2"
APP_ID="com.ahmad016.smarttube.retro"
APP_NAME="SmartTube Retro"
UPDATE_URL="https://github.com/ahmad016/SmartTube-Retro/releases/download/latest/smarttube_retro.json"

cd "$(dirname "$0")/.."

# Own application id for the stable flavor, so it installs next to official SmartTube.
sed -i "s/applicationId \"org.smarttube.stable\"/applicationId \"${APP_ID}\"/" smarttubetv/build.gradle

# Version (must keep increasing for Android to accept updates).
sed -i "0,/versionCode [0-9]\+/s//versionCode ${VERSION_CODE}/" smarttubetv/build.gradle
sed -i "0,/versionName \"[^\"]*\"/s//versionName \"${VERSION_NAME}\"/" smarttubetv/build.gradle

# App name shown on the TV.
sed -i "s|<!\[CDATA\[SmartTube\]\]>|<![CDATA[${APP_NAME}]]>|" smarttubetv/src/ststable/res/values/strings.xml

# In-app updater checks our releases instead of the original developer's.
sed -i "s|<item>https://github.com/yuliskov/SmartTubeNext/releases/download/latest/smarttube_stable2.json</item>|<item>${UPDATE_URL}</item>|" \
    common/src/ststable/res/values/update_urls.xml

# Upstream's Firebase config only lists upstream package names; with our id the
# google-services plugin would fail the build. Without the file the plugin is
# skipped (see smarttubetv/build.gradle) and Crashlytics simply stays inactive.
rm -f smarttubetv/google-services.json

# Global search provider authority must match the new application id.
sed -i "s|org.smarttube.stable|${APP_ID}|g" leanbackassistant/src/ststable/res/xml/searchable.xml

# Sanity checks: fail loudly if upstream changed these files so a sed silently missed.
grep -q "applicationId \"${APP_ID}\"" smarttubetv/build.gradle
grep -q "versionCode ${VERSION_CODE}" smarttubetv/build.gradle
grep -q "${APP_NAME}" smarttubetv/src/ststable/res/values/strings.xml
grep -q "${UPDATE_URL}" common/src/ststable/res/values/update_urls.xml
grep -q "${APP_ID}" leanbackassistant/src/ststable/res/xml/searchable.xml

echo "Applied SmartTube Retro config: ${APP_ID} ${VERSION_NAME} (${VERSION_CODE})"
