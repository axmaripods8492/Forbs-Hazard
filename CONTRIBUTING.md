# Forbs Hazard Android maintenance guide

The Android client provides navigation, volume controls and error recovery. The remote site handles sign-in and audio. To isolate a defect, compare the app with the same page in a mobile browser on the same connection.

## Build and check

Use JDK 17, Android SDK platform 35 and Gradle 8.9. Set ANDROID_HOME to your SDK directory. From the repository root run

```sh
gradle :app:assembleDebug :app:lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Use a test device or emulator with a compatible debug signature. A signature mismatch prevents an update. Uninstalling clears app data.

## Regression checklist

Test on API 23 and a recent Android version when possible. Record the Android and WebView versions and mark untested cases explicitly.

| Action | Expected result |
| --- | --- |
| Start online with a reachable site | The page appears and the progress indicator clears. |
| Start offline with an empty cache | The error panel offers «Повторить». |
| Restore connectivity and tap «Повторить» | The site loads and the error panel disappears. |
| Follow an internal link and press Back | The previous page opens if WebView has history. |

## Reporting and review

Include the app version, device, exact steps, expected result and observed result. Remove account details, cookies and tokens from logs. For pull requests, include the build and lint outcomes and identify any changes to navigation or permissions. Never commit signing keys.
