#!/usr/bin/env bash
set -euo pipefail

root=$(cd "$(dirname "$0")/.." && pwd)
cd "$root"
core="$root/MediaServiceCore"
patch="$root/lab-patches/mediaservicecore-lyrics.patch"
if ! git -C "$core" apply --reverse --check "$patch" 2>/dev/null; then
    git -C "$core" apply "$patch"
fi

: "${LAB_TV_KEYSTORE:?Set LAB_TV_KEYSTORE to the private release keystore}"
: "${LAB_TV_KEYSTORE_PASS_FILE:?Set LAB_TV_KEYSTORE_PASS_FILE to its password file}"
: "${ANDROID_HOME:?Set ANDROID_HOME to the Android SDK directory}"
apksigner="${LAB_APKSIGNER:-$ANDROID_HOME/build-tools/36.0.0/apksigner}"
work=$(mktemp -d "${TMPDIR:-/tmp}/smarttube-lab-release.XXXXXX")

./gradlew :smarttubetv:assembleStlabRelease \
    -PlabVersionCode="${LAB_RELEASE_CODE:-100001}" -PlabVersionName="${LAB_RELEASE_NAME:-32.89-lab.1}"
apk_dir="$root/smarttubetv/build/outputs/apk/stlab/release"
apk=$(python3 - "$apk_dir/output-metadata.json" <<'PY'
import json
import sys
from pathlib import Path

metadata_file = Path(sys.argv[1])
metadata = json.loads(metadata_file.read_text())
if metadata["applicationId"] != "io.github.mcbcae.smarttubelab":
    raise SystemExit("Unexpected SmartTube Lab application ID")
matches = [row["outputFile"] for row in metadata["elements"] if not row["filters"]]
if len(matches) != 1:
    raise SystemExit("Expected exactly one universal APK")
print(metadata_file.with_name(matches[0]))
PY
)
candidate="$work/SmartTube-Lab.apk"
"$apksigner" sign --ks "$LAB_TV_KEYSTORE" --ks-key-alias SmartTubeLab \
    --ks-pass "file:$LAB_TV_KEYSTORE_PASS_FILE" --out "$candidate" "$apk"
"$apksigner" verify "$candidate"
printf 'APK candidate: %s\n' "$candidate"
shasum -a 256 "$candidate"
