# Slate AI

Slate AI is a small Bengali-first Android chat demo. It works offline and uses
sample, rule-based replies; it is **not connected to an AI model**.

## Build

Open this repository in Android Studio, or run `gradle assembleDebug` with JDK 17
and Android SDK 36 installed. The debug APK is written to
`app/build/outputs/apk/debug/app-debug.apk`.

To build it on GitHub, open **Actions → Build Android APK → Run workflow**. The
APK will be available as the `Slate-APK` workflow artifact.
