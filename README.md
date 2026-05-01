# MusicApp

MusicApp is a Jetpack Compose music UI project with multiple app sections such as home, browse, library, account, subscription, and settings.

## Features

- Home screen
- Browse screen
- Library screen
- Account view and account dialog
- Subscription view
- Settings screen
- Bottom/navigation screen model
- Custom drawable icons

## Tech Stack

- Kotlin
- Jetpack Compose
- Material / Material 3
- Compose Navigation
- Android Gradle Plugin 8.6.1
- Compile SDK 35
- Minimum SDK 25

## Project Structure

```text
app/src/main/java/com/example/musicapp/
├── AccountDialog.kt
├── AccountView.kt
├── BrowseScreen.kt
├── Home.kt
├── LibraryData.kt
├── LibraryScreen.kt
├── MainActivity.kt
├── MainViewModel.kt
├── MoreOptionSheet.kt
├── Navigation.kt
├── Screen.kt
├── Setting.kt
└── SubscriptionVIew.kt
```

## Setup

1. Open this folder in Android Studio.
2. Sync Gradle.
3. Run the `app` configuration.

## Build

```bash
./gradlew assembleDebug
```

## Run Tests

```bash
./gradlew test
```

## Notes

- The app ID is `com.example.musicapp`.
- This is primarily a UI/navigation project and does not currently include real music playback.
