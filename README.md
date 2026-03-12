# TrainingEye

An Android application for logging and tracking personal workout sessions. Built with Kotlin and Jetpack Compose, TrainingEye lets you record your trainings, monitor your progress, and manage your fitness profile — all stored locally on your device.

---

## Features

- **Home Screen** — Overview dashboard showing total trainings, total calories burned, and total time spent training. Displays all sessions sorted by date (newest first) with animated list entries.
- **Add Training** — Form to log a new workout with type, location, date, duration, calories burned, and an optional description.
- **Training Detail** — View full details of any recorded session. Supports inline editing to update any field.
- **Search & Delete** — Search trainings by ID, type, location, or date. Select multiple entries and bulk-delete them.
- **User Profile** — Set your username, full name, weight (kg), and height (m). BMI is automatically calculated and displayed. Supports custom profile picture.
- **Training Reminders** — Schedules exact alarm notifications to remind you about upcoming workouts.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material Design 3 |
| Architecture | MVVM (ViewModel + Repository) |
| Local database | Room 2.5 |
| User preferences | Jetpack DataStore |
| Networking | Retrofit 2 + Gson |
| Image loading | Coil 2 |
| Navigation | Jetpack Navigation Compose |
| Notifications | AlarmManager |

---

## Requirements

- Android **8.0 (API 26)** or higher
- Android Studio **Hedgehog** or newer (supports `compileSdk = 35`)
- JDK 11

---

## Getting Started

### Clone the repository

```bash
git clone https://github.com/matbrtna/TraningEye.git
cd TraningEye
```

### Open in Android Studio

1. Open Android Studio.
2. Select **File > Open** and choose the `TrainingEye/` directory inside the cloned repo.
3. Let Gradle sync finish.

### Build and run

Connect an Android device or start an emulator, then click **Run** (or press `Shift+F10`).

> The app stores all training data locally using Room, so no backend setup is required to get started.

---

## Project Structure

```
TrainingEye/
└── app/src/main/java/cz/cvut/fel/zan/
    ├── api/                  # Retrofit API client, service, request/response models, mapper
    ├── dao/                  # Room DAOs for Training and User
    ├── database/             # Room database singleton
    ├── entity/               # Training and User data classes
    ├── factorties/           # ViewModelFactory implementations
    ├── models/               # ViewModels (Training, TrainingDetail, Search, Profile)
    ├── navigation/           # Bottom navigation bar and NavHost
    ├── repository/           # TrainingRepository, UserRepository
    ├── screens/              # Composable screens (Home, Add, Detail, Search, Profile)
    ├── ui/theme/             # Material theme, colors, typography
    ├── AlarmReceiver.kt      # BroadcastReceiver for training reminders
    ├── AlarmUtils.kt         # Helper to schedule exact alarms
    ├── MainActivity.kt       # Entry point, hosts navigation scaffold
    ├── TrainingState.kt      # UI state for training operations
    ├── TrainingEvent.kt      # One-shot UI events
    ├── UserDataStore.kt      # DataStore read/write helpers
    └── UserPreferencesManager.kt
```

---

## Permissions

The app requests the following Android permissions:

| Permission | Purpose |
|---|---|
| `INTERNET` | Future API sync |
| `WAKE_LOCK` | Keep CPU awake while alarm fires |
| `POST_NOTIFICATIONS` | Show training reminder notifications |
| `SCHEDULE_EXACT_ALARM` | Schedule precise reminder alarms |

---

## REST API (optional)

A Retrofit client is configured in `api/ApiClient.kt`. The `BASE_URL` defaults to a placeholder (`https://api.example.com/`). To connect a real backend, update that constant with your server's base URL and implement the desired endpoints in `ApiService`.

---

## Author

Matouš Brtna — CVUT FEL (Czech Technical University in Prague, Faculty of Electrical Engineering)
