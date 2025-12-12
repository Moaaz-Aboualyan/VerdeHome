# VerdeHome

A Jetpack Compose Android app with AI assistant (Gemini), text-to-speech, speech-to-text, and smart home monitoring/controls.

## Download
- Get the latest APK from GitHub Releases: [Latest Release](https://github.com/Moaaz-Aboualyan/VerdeHome/releases/latest)

## Prerequisites
- Android Studio (Giraffe or newer) with Android SDK 24+ and Build Tools
- JDK 11
- Google Cloud project with the "Gemini API" enabled
- An API key stored locally (not committed)

## Setup
1. Create `api_keys.properties` at the project root with:
   ```properties
   GOOGLE_CLOUD_API_KEY=YOUR_REAL_API_KEY
   ```
2. Ensure internet permission exists (already in `app/src/main/AndroidManifest.xml`).
3. Sync Gradle in Android Studio.

## Build & Run (Android Studio)
- Open the project in Android Studio.
- Click "Sync Project with Gradle Files".
- Select a device/emulator.
- Run the app.

## Notes
- `api_keys.properties` is gitignored.
- The assistant and insights use Retrofit+Gson to call Gemini.
