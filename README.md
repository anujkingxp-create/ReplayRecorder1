# Replay Recorder (Fabric + Android companion)

This repository contains a **starter implementation** for the Android screen-capture approach:
- `mod/` is the Fabric client mod and in-game screen.
- `companion/` is an Android app using Android `MediaProjection` after the user grants screen-capture permission.
- `.github/workflows/build.yml` builds both projects on GitHub Actions.

## Important compatibility note
A normal Fabric JAR cannot independently request Android `MediaProjection` permission. The companion APK is required. The Android launcher must allow the companion app to run and the user must approve Android's system capture prompt. Android may show a persistent capture notification.

This is a source project, not a tested release. MojoLauncher compatibility, Android foreground-service behavior, and the exact Minecraft 1.21.11 Fabric toolchain must be verified on the target phone before calling it a working recorder.

## Build
Push this repository to GitHub, open **Actions**, and run the workflow. Artifacts are uploaded as:
- `ReplayRecorder-mod`
- `ReplayRecorder-companion`

The companion currently demonstrates the Android permission and capture-service lifecycle. The mod UI is a control shell; connecting the mod's buttons to the companion app's exported control interface is the next integration step. Do not treat the UI buttons as a completed recording bridge.
