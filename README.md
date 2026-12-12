# TV-Launcher

A minimal home-screen launcher for Android TV. It replaces the stock home screen with a single grid of every installed app, fully navigable with a D-pad remote.

## Screenshot

![TV-Launcher home screen on Google TV](screenshots/home.png)

## Features

- Registers as a `HOME` launcher, so it can be set as the default home screen
- Lists all launchable apps (label + icon), sorted alphabetically
- D-pad friendly grid: the first item is focused automatically, focused items are highlighted
- Refreshes the list every time the launcher comes back to the foreground
- Optional auto-start after boot (`BootReceiver` + a `SharedPreferences` flag)

## Tech stack

- Kotlin, View Binding
- AndroidX Leanback, RecyclerView, ConstraintLayout
- Material Components
- Gradle Kotlin DSL with a version catalog

## Project structure

| File | Purpose |
| --- | --- |
| `LauncherActivity.kt` | Home screen: shows the grid and starts the selected app |
| `AppsRepository.kt` | Queries `PackageManager` for launchable activities |
| `AppsAdapter.kt` | RecyclerView adapter for app tiles |
| `BootReceiver.kt` | Opens the launcher after the device boots |
| `LauncherPrefs.kt` | Stores the auto-start setting |

## Build and run

Requirements: Android Studio, JDK 11+, Android SDK 36. Min SDK is 21.

```bash
git clone https://github.com/bakhromDeveloper/TV-Launcher.git
cd TV-Launcher
./gradlew installDebug
```

Run it on an Android TV device or emulator, press **Home** and choose *TV-Launcher* as the home app.

## Author

Bakhrom Primqulov — [bakhromdeveloper.github.io](https://bakhromdeveloper.github.io)
