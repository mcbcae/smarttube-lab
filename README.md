# SmartTube Lab

Independent fork of [SmartTube by yuliskov](https://github.com/yuliskov/SmartTube).
It adds playback of one requested track at a time through TV Receiver and
optional synchronized YouTube Music lyrics under **Subtitles → Lyrics**.
Android identifies this edition as `io.github.mcbcae.smarttubelab`.

Install the universal APK from [Releases](https://github.com/mcbcae/smarttube-lab/releases/latest).
The app checks this repository's release manifest from its update menu.
On Android TV, the package installer may ask for permission to install updates
from SmartTube Lab.

## Build and publish

Clone with `--recurse-submodules`. Set `ANDROID_HOME`, use Java 17, and run
`lab-patches/build-release.sh` with `LAB_TV_KEYSTORE` and
`LAB_TV_KEYSTORE_PASS_FILE` pointing to local files outside the checkout.
The script signs one universal APK with the `SmartTubeLab` alias and prints
its path and SHA-256. The source changes for the pinned MediaServiceCore
submodule are in `lab-patches/mediaservicecore-lyrics.patch`.

For each release, set `LAB_RELEASE_NAME` and a higher `LAB_RELEASE_CODE`.
Reuse the signing key. Publish the signed APK as `SmartTube-Lab.apk` and
include an `update.json` asset like the following, with the release's own
tag, name, code and changelog.

```json
{
  "package": {
    "downloadUrl": "https://github.com/mcbcae/smarttube-lab/releases/download/v32.89-lab.1/SmartTube-Lab.apk"
  },
  "32.89-lab.1": {
    "versionCode": 100001,
    "changelog": ["Initial SmartTube Lab release with remote playback and lyrics"]
  }
}
```

The version is read via `releases/latest/download/update.json`. Keep the
APK URL pinned to the release tag so that it matches the manifest.

[License and original copyright](LICENSE)
