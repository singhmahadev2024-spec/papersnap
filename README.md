# PaperSnap

Offline document scanner with OCR for Android. Scans paper into searchable PDFs, entirely on the device.

PaperSnap is a modified version of [MakeACopy](https://github.com/egdels/makeacopy) by Christian Kierdorf.

## Build

Requirements: JDK 21, Android SDK and NDK (Android 7.0 / API 24 or later on the device).

```
git submodule update --init
./scripts/build_ncnn_android.sh
./gradlew spotlessApply
./gradlew :app:testDebugUnitTest :app:assembleDebug
```

## Before publishing

- Add the signing secrets to the repository (see `.github/workflows/release.yml`).
- Write your own store listing and screenshots.

## License

Apache License 2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
