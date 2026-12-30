# OpenHub Store

Android application discovery and APK downloader, built on Android WebView.

## Build

- JDK 17
- Gradle 8.9
- Android Gradle Plugin 8.7.3
- Android SDK platform 35

Run `gradle assembleDebug`. APK: `app/build/outputs/apk/debug/app-debug.apk`.

GitHub Actions builds a debug APK on every push to `main` and uploads it as the `OpenHub-Store-debug` artifact.

## Sources

The initial release discovers Android projects through GitHub Search and checks each repository's latest GitHub Release for APK assets. F-Droid currently opens its official catalog but full index integration is not yet implemented.

Third-party applications are not hosted or security-audited by this app.