# MovieTracker 🎬

Android application for tracking movies and TV shows, built with Kotlin and Jetpack Compose.

## Features

- 🏠 **Home Screen** — Popular movies, TV shows and top rated content
- 🔍 **Search** — Search for any movie or TV show
- 📋 **My List** — Save movies to Watchlist or mark as Watched
- 🎬 **Details** — Full movie info with overview, rating and year
- 🔔 **Notifications** — Remind yourself to watch a movie
- 📱 **Widget** — See your watchlist directly on home screen

## Tech Stack

- **Kotlin** + **Jetpack Compose**
- **MVVM** architecture with **ViewModel** + **StateFlow**
- **Room** — local database
- **Retrofit** + **OkHttp** — network requests
- **TMDB API** — movie data
- **Paging 3** — infinite scroll
- **Coil** — image loading
- **Navigation Component** — screen navigation
- **KSP** — annotation processing

## Setup

1. Clone the repository
2. Get a free API key from [themoviedb.org](https://themoviedb.org)
3. Add to `local.properties`:
   ```
   TMDB_API_KEY=your_read_access_token_here
   ```
4. Build and run on Android 7.0+ (API 24+)

## Screenshots

| Home | Search | My List | Details |
|------|--------|---------|---------|
| Popular movies and TV shows | Search any title | Watchlist and watched tabs | Movie details with actions |

## Author

Chernikov — VAMZ Semestral Project
