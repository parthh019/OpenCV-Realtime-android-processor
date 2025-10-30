# OpenCV Real-time Android Processor

This Android app captures live camera frames, sends them through JNI to a C++ layer for OpenCV-based edge detection, and displays the processed frames in real-time. It also includes a simple TypeScript web viewer to display saved processed frames.

> Note: This ZIP includes a **placeholder** `OpenCV-android-sdk/` folder. The actual OpenCV Android SDK binaries are large and not bundled here.
> To build the app in Android Studio, download the OpenCV Android SDK and replace the contents of `OpenCV-android-sdk/` with the real SDK folder (preserve the `sdk/native/jni` and `sdk/native/libs` layout).

## Quick steps to run

1. Unzip and open the project in **Android Studio**.
2. Replace `OpenCV-android-sdk/` with the actual OpenCV Android SDK (download from https://opencv.org/releases/).
   - Ensure the path `OpenCV-android-sdk/sdk/native/jni` exists.
3. In Android Studio: install required NDK and CMake (recommended NDK r21+).
4. Build and run on a **real Android device** (not an emulator).
5. For the web viewer:
   ```bash
   cd web
   npm install
   npm run build
   npx serve
   ```

## Folder layout
- `/app` — Android application (Kotlin + JNI + CMake)
- `/jni` — Native C++ OpenCV processing source
- `/web` — TypeScript web viewer
- `/OpenCV-android-sdk` — **PLACEHOLDER**: replace with real OpenCV Android SDK

## What to change if build fails
- Edit `app/CMakeLists.txt` or `app/build.gradle` to point to your OpenCV installation if necessary.
- If OpenCV is in a different location, update `find_package` and include paths in `app/CMakeLists.txt`.

