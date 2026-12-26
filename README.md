# PaperSnap

<img src="docs/images/icon.png" width="128" alt="PaperSnap icon">

[Download the latest APK](https://github.com/singhmahadev2024-spec/papersnap/releases/latest) · Android 7.0 to 17

Offline document scanner with OCR for Android. Scans paper into searchable PDFs, entirely on the device.

PaperSnap is a modified version of [MakeACopy](https://github.com/egdels/makeacopy) by Christian Kierdorf.

## Screens

Crop, text recognition and export:

<p><img src="docs/images/crop.png" width="240" alt="Crop screen"> <img src="docs/images/text.png" width="240" alt="Text recognition screen"> <img src="docs/images/export.png" width="240" alt="Export screen"> </p>

Export options, settings and library:

<p><img src="docs/images/export-options.png" width="240" alt="Export options screen"> <img src="docs/images/options.png" width="240" alt="Options screen"> <img src="docs/images/library.png" width="240" alt="Library screen"> </p>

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
