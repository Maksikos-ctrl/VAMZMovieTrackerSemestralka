# MovieTracker

**Autor:** Maksym Chernikov  
**Skupina:** 5ZYI21  
**Odbor:** Informatika, FRI  
**Univerzita:** Žilinská univerzita v Žiline  
**Predmet:** VAMZ (Vývoj aplikácií pre mobilné zariadenia)  
**Akademický rok:** 2025/2026  

---

## 1. Úvod

MovieTracker je mobilná aplikácia pre operačný systém Android, vyvinutá v programovacom jazyku Kotlin s využitím moderného UI frameworku Jetpack Compose. Aplikácia umožňuje používateľom sledovať filmy a televízne seriály, vyhľadávať nový obsah prostredníctvom TMDB API a spravovať osobný zoznam filmov na pozeranie.

Cieľom projektu bolo vytvorenie plnohodnotnej Android aplikácie, ktorá demonštruje znalosti moderného vývoja mobilných aplikácií vrátane architektúry MVVM, lokálnej databázy, sieťovej komunikácie a komponentov knižnice AndroidX.

---

## 2. Skutočný návrh riešenia

### 2.1 Krátka analýza problému

Aplikácia rieši potrebu prehľadného sledovania filmového obsahu. Používateľ môže:

- Prehliadať populárne filmy a seriály
- Vyhľadávať konkrétne tituly
- Pridávať filmy do zoznamu "Chcem pozrieť"
- Označovať filmy ako pozreté
- Dostávať notifikácie s pripomienkami
- Vidieť zoznam filmov priamo na ploche zariadenia cez widget

### 2.2 Diagram prípadov použitia (Use Case)

| Use Case | Popis | Aktér |
|----------|-------|-------|
| UC01 - Prehliadanie filmov | Používateľ vidí populárne filmy a seriály na hlavnej obrazovke | Používateľ |
| UC02 - Vyhľadávanie | Používateľ vyhľadáva filmy podľa názvu | Používateľ |
| UC03 - Detail filmu | Používateľ zobrazí detailné informácie o filme | Používateľ |
| UC04 - Pridanie do zoznamu | Používateľ pridá film do watchlistu alebo označí ako pozretý | Používateľ |
| UC05 - Správa zoznamu | Používateľ zobrazí a spravuje svoj zoznam filmov | Používateľ |
| UC06 - Pripomienka | Používateľ nastaví notifikáciu pre konkrétny film | Používateľ |
| UC07 - Filtrovanie | Používateľ filtruje filmy podľa hodnotenia (7+, 8+, 9+) | Používateľ |
| UC08 - Náhodný film | Potrasením telefónom sa zobrazí náhodný film | Používateľ |

### 2.3 Architektúra aplikácie (MVVM)

Aplikácia je navrhnutá podľa vzoru MVVM (Model-View-ViewModel) s clean architecture prístupom.

| Vrstva | Komponenty | Zodpovednosť |
|--------|-----------|--------------|
| UI vrstva | HomeScreen, SearchScreen, DetailsScreen, MyListScreen | Zobrazenie dát, interakcia s používateľom |
| ViewModel vrstva | HomeViewModel, SearchViewModel, DetailsViewModel, MyListViewModel | Logika UI, správa stavu |
| Repository vrstva | MovieRepository | Jednotný prístup k dátam |
| Data vrstva | TmdbApi, AppDatabase, MoviePagingSource | Sieťové požiadavky, lokálna databáza |
| Domain vrstva | Movie (model) | Čisté doménové modely |

---

## 3. Popis implementácie

### 3.1 Obrazovky aplikácie

| Obrazovka | Popis |
|-----------|-------|
| HomeScreen | Hlavná obrazovka s populárnymi filmami, seriálmi a top rated. Obsahuje filtrovanie podľa hodnotenia a detekciu pretrasenia. |
| SearchScreen | Vyhľadávanie filmov a seriálov s debounce mechanizmom a zobrazením výsledkov v mriežke. |
| DetailsScreen | Detailné informácie o filme - obrázok, popis, hodnotenie, rok vydania. Možnosť pridania do zoznamu a nastavenia notifikácie. |
| MyListScreen | Správa osobného zoznamu s dvoma záložkami: Watchlist a Watched. Možnosť mazania položiek. |

### 3.2 Hodnotené časti implementácie

**Sieťová komunikácia - Retrofit + TMDB API**  
Aplikácia využíva knižnicu Retrofit pre komunikáciu s TMDB API. API poskytuje endpointy pre populárne filmy, seriály, vyhľadávanie a detaily konkrétneho titulu. Autentifikácia prebieha pomocou Bearer tokenu v hlavičke každej požiadavky.

**Room databáza**  
Lokálne ukladanie filmov je realizované pomocou Room databázy. Entita MovieEntity obsahuje všetky potrebné atribúty vrátane príznakov isWatchlist a isWatched. DAO rozhranie poskytuje Flow pre reaktívne sledovanie zmien v databáze.

**Paging 3**  
Pre načítavanie veľkého množstva filmov je implementovaný Paging 3. MoviePagingSource načítava dáta po stránkach (20 filmov na stránku) a automaticky načítava ďalšie pri scrollovaní.

**Notifikácie**  
Aplikácia implementuje dva typy notifikácií: manuálne (používateľ stlačí "Remind Me" na obrazovke detailu) a automatické denné pripomienky pomocou WorkManager. Kliknutím na notifikáciu sa aplikácia otvorí.

**Widget**  
Domovský widget zobrazuje prvé tri filmy z watchlistu priamo na ploche telefónu. Widget sa aktualizuje každých 30 minút a číta dáta priamo z Room databázy.

**Senzor - Akcelerometer**  
ShakeDetector implementuje SensorEventListener a detekuje pretrasenie telefónu. Pri dostatočnom pohybe zobrazí SnackBar s náhodným filmom z aktuálne načítaného zoznamu.

**WorkManager**  
ReminderWorker je implementovaný ako CoroutineWorker a je plánovaný pomocou PeriodicWorkRequest na každodenné spustenie.

### 3.3 Použité AndroidX komponenty

| Komponent | Využitie v aplikácii |
|-----------|---------------------|
| Navigation | Navigácia medzi 4 obrazovkami pomocou NavHost |
| ViewModel | Správa UI stavu pre každú obrazovku |
| Room | Lokálna databáza pre watchlist a watched filmy |
| Paging | Nekonečné scrollovanie zoznamu filmov |
| WorkManager | Denné automatické notifikácie na pozadí |

---

## 4. Technický stack

| Technológia | Verzia | Účel |
|-------------|--------|------|
| Kotlin | 2.0.21 | Programovací jazyk |
| Jetpack Compose | BOM 2024.09.00 | Moderné deklaratívne UI |
| Retrofit | 2.9.0 | HTTP klient pre REST API |
| OkHttp | 4.12.0 | Sieťová vrstva, logovanie |
| Room | 2.7.0 | Lokálna SQLite databáza |
| Paging 3 | 3.2.1 | Stránkovanie dát |
| Coil | 2.6.0 | Načítavanie obrázkov |
| Navigation Compose | 2.7.7 | Navigácia medzi obrazovkami |
| WorkManager | 2.9.0 | Plánované úlohy na pozadí |
| KSP | 2.0.21-1.0.28 | Kompilácia anotácií |
| TMDB API | v3 | Zdroj filmových dát |
| Material 3 | - | Dizajnový systém |

---

## 5. Štruktúra projektu

```
com.chernikov.movietracker
├── data/
│   ├── api/
│   │   ├── TmdbApi.kt
│   │   ├── TmdbApiService.kt
│   │   └── dto/MovieDto.kt
│   ├── db/
│   │   ├── AppDatabase.kt
│   │   ├── MovieDao.kt
│   │   └── entity/MovieEntity.kt
│   ├── paging/MoviePagingSource.kt
│   └── repository/MovieRepository.kt
├── domain/model/Movie.kt
├── ui/
│   ├── navigation/AppNavigation.kt
│   ├── screens/
│   │   ├── home/
│   │   ├── search/
│   │   ├── details/
│   │   └── mylist/
│   └── theme/
├── MainActivity.kt
├── MovieWidget.kt
├── NotificationHelper.kt
├── ShakeDetector.kt
├── WorkManagerHelper.kt
└── ReminderWorker.kt
```

---

## 6. Zoznam použitých zdrojov

- [1] Android Developers Documentation — https://developer.android.com/docs
- [2] Jetpack Compose Documentation — https://developer.android.com/jetpack/compose
- [3] TMDB API Documentation — https://developer.themoviedb.org/docs
- [4] Retrofit Documentation — https://square.github.io/retrofit/
- [5] Room Persistence Library — https://developer.android.com/training/data-storage/room
- [6] Paging 3 Library — https://developer.android.com/topic/libraries/architecture/paging/v3-overview
- [7] WorkManager Guide — https://developer.android.com/topic/libraries/architecture/workmanager
- [8] Coil Image Loading — https://coil-kt.github.io/coil/
- [9] Navigation Compose — https://developer.android.com/jetpack/compose/navigation
- [10] Material Design 3 — https://m3.material.io/
- [11] GitHub Repository — https://github.com/Maksikos-ctrl/VAMZMovieTrackerSemestralka
