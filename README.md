# MovieTracker 🎬

> Semestrálna práca — VAMZ | Žilinská univerzita v Žiline | 2025/2026

Android application for browsing, searching and tracking movies and TV shows, built with Kotlin and Jetpack Compose.

![Android](https://img.shields.io/badge/Android-7.0%2B-green?logo=android)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-purple?logo=kotlin)
![Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202024.09-blue)
![API](https://img.shields.io/badge/TMDB%20API-v3-teal)

---

## Features

- 🏠 **Home Screen** — Popular movies, TV shows and top rated content with rating filter (7+, 8+, 9+)
- 🔍 **Search** — Search any movie or TV show with real-time results
- 📋 **My List** — Save movies to Watchlist or mark as Watched
- 🎬 **Details** — Full info with poster, overview, rating and release year
- 🔔 **Notifications** — Manual reminders per movie + automatic daily reminders
- 📱 **Widget** — See your top 3 watchlist movies directly on home screen
- 📳 **Shake to Discover** — Shake your phone to get a random movie suggestion
- ⏰ **WorkManager** — Daily background reminders even when app is closed

---

## Tech Stack

| Category | Technology |
|----------|-----------|  
| Language | Kotlin 2.0.21 |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + StateFlow |
| Navigation | Navigation Compose 2.7.7 |
| Local DB | Room 2.7.0 |
| Network | Retrofit 2.9.0 + OkHttp 4.12.0 |
| Paging | Paging 3.2.1 |
| Images | Coil 2.6.0 |
| Background | WorkManager 2.9.0 |
| Sensor | Accelerometer (SensorEventListener) |
| API | TMDB API v3 |
| Annotation | KSP 2.0.21-1.0.28 |

---

## Setup

1. Clone the repository
   ```bash
   git clone https://github.com/Maksikos-ctrl/VAMZMovieTrackerSemestralka.git
   ```
2. Get a free API Read Access Token from [themoviedb.org](https://www.themoviedb.org/settings/api)
3. Add to `local.properties` in the root of the project:
   ```
   TMDB_API_KEY=your_read_access_token_here
   ```
4. Build and run on Android 7.0+ (API 24+)

> ⚠️ Never commit `local.properties` — it is already in `.gitignore`

---

## Project Structure

```
com.chernikov.movietracker
├── data/
│   ├── api/          # Retrofit + TMDB API
│   ├── db/           # Room database + DAO
│   ├── paging/       # Paging 3 source
│   └── repository/   # Data repository
├── domain/model/     # Domain models
├── ui/
│   ├── navigation/   # NavHost + Screen routes
│   ├── screens/      # Home, Search, Details, MyList
│   └── theme/        # Material 3 theme
├── MainActivity.kt
├── MovieWidget.kt        # Home screen widget
├── NotificationHelper.kt # Push notifications
├── ShakeDetector.kt      # Accelerometer sensor
├── WorkManagerHelper.kt  # Background scheduling
└── ReminderWorker.kt     # Daily reminder worker
```

---

## Author

**Maksym Chernikov** — Informatika, FRI, skupina 5ZYI21  
Žilinská univerzita v Žiline — VAMZ 2025/2026