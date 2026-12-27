# 🍔 Food Recipe App

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen?style=flat-square)](https://github.com/<your-username>/food-recipe-app/actions)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue?style=flat-square)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material3-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Ktor](https://img.shields.io/badge/Ktor%20Client-2.3.12-087CFA?style=flat-square&logo=ktor&logoColor=white)](https://ktor.io/)
[![Room](https://img.shields.io/badge/Room-2.6.1%20%2B%20KSP-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/training/data-storage/room)

**A modern Android Food Recipe application built with Kotlin and Jetpack Compose. Implements Clean Architecture with MVVM, Ktor Client for efficient API integration, and Room Database for robust offline data persistence.**

---


## 🎯 The "Why" (Problem Statement & Impact)

Consumer recipe apps frequently stall or crash under intermittent connectivity (kitchens, basements, grocery aisles) and carry heavy technical debt from legacy XML view hierarchies and reflection-based JSON parsers.

This project re-architects the mobile recipe experience around a **modern, Kotlin-first, offline-capable stack**:

- **Zero-downtime offline usability:** Local SQLite persistence via **Room (2.6.1)** guarantees uninterrupted read/write access to saved and user-authored recipes regardless of network state.
- **Zero runtime reflection overhead:** Replacing Retrofit + Gson with **Ktor Client + Kotlinx Serialization** shifts serialization to compile time, reducing GC pressure and eliminating runtime reflection costs.
- **Faster build and iteration cycles:** Migrating annotation processing from KAPT to **KSP** removes Java stub generation and accelerates incremental Gradle builds.
- **Lower bandwidth & smoother scrolling:** **Coil (2.7.0)** two-tier memory and disk caching prevents redundant image fetches across multi-column recipe feeds and detail screens.

---

## 📱 Visual Demo

### App Walkthrough (GIF)

> Replace the placeholder below with your recorded walkthrough GIF (`docs/assets/demo.gif`) showcasing Splash → Discovery Feed & Category Filtering → Saved Recipes → Add Recipe → Recipe Details.

<p align="center">
  <img src="docs/assets/demo.gif" alt="Food Recipe App Walkthrough GIF" width="320" />
</p>

### Key Screens & Architecture Visuals

| Discovery Feed & Filters | Recipe Details | Saved Recipes (Offline) | Add New Recipe |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/recipe-feed.jpeg" width="180" alt="Recipes Feed" /> | <img src="screenshots/recipe-details.jpeg" width="180" alt="Recipe Details" /> | <img src="screenshots/my-recipes.jpeg" width="180" alt="My Recipes" /> | <img src="screenshots/add-new-recipe.jpeg" width="180" alt="Add New Recipe" /> |
| *Category filter chips & 2-column grid* | *Prep/cook metadata & ingredients* | *Room-backed local vault with edit/delete* | *Validated recipe creation form* |

---

## 🏗️ System Architecture & Design Decisions

The application enforces **Clean Architecture + MVVM** with Unidirectional Data Flow (UDF), isolating Jetpack Compose UI rendering from remote network calls and local database operations.

## Project Structure

```text
app/src/main/
├── java/com/example/foodrecipe/
│   ├── data/
│   │   ├── local/                    # Room database, DAO & entities
│   │   ├── remote/                   # Ktor Client setup, API service & DTOs
│   │   ├── mapper/                   # DTO / Entity <-> Domain mappers
│   │   └── repository/               # Repository implementations
│   ├── domain/
│   │   ├── model/                    # Core domain models
│   │   ├── repository/               # Repository interfaces
│   │   └── usecase/                  # Business logic / use cases (agar use kiye hon)
│   ├── presentation/
│   │   ├── navigation/               # Single-Activity Navigation Compose graph
│   │   ├── components/               # Reusable Compose UI components
│   │   ├── theme/                    # Material 3 colors, typography & theme
│   │   ├── screens/
│   │   │   ├── home/                 # Discovery Feed screen & filters
│   │   │   ├── recipe_details/       # Recipe Details screen
│   │   │   ├── myrecipes/            # Saved Recipes (offline) screen
│   │   │   └── add_recipe/           # Add New Recipe form screen
│   │   └── splash/                   # Splash screen (agar alag package me ho)
│   └── MainActivity.kt               # Single-activity entry point
└── res/                              # Drawables, strings, icons & app resources
```


### Engineering Trade-offs

- **Clean Architecture + MVVM vs. Direct Data Access:** Strictly decoupling UI from Ktor and Room increases unit testability and isolates schema changes, trading off extra upfront boilerplate (DTO-to-Domain mappers and interface contracts).
- **Ktor Client (2.3.12) + Kotlinx Serialization vs. Retrofit + Gson:** Eliminates runtime reflection, provides compile-time null/type safety for Kotlin data classes, and keeps the networking layer Kotlin Multiplatform (KMP)-ready—accepting a smaller legacy adapter ecosystem than Retrofit.
- **KSP vs. KAPT (Room 2.6.1):** Processes Kotlin symbols natively without generating intermediate Java stubs, delivering measurably faster build times and future-proofing against KAPT deprecation.
- **Coil (2.7.0) vs. Glide:** Built Kotlin-first on Coroutines with native Jetpack Compose support (`AsyncImage`) and a smaller APK footprint, trading off Glide's legacy XML View-system optimizations.
- **Single-Activity Navigation Compose vs. Multi-Activity / Fragments:** Eliminates XML inflation overhead and Fragment lifecycle mismatches, centralizing back-stack and deep-link routing in a single declarative graph.

---

## 🛠️ Tech Stack

| Layer | Technologies & Libraries |
| :--- | :--- |
| **Frontend** | Kotlin, Jetpack Compose, Navigation Compose, Material 3, Coil `2.7.0`, AndroidX ViewModel |
| **Backend** | Ktor Client `2.3.12` (REST API Integration), Kotlinx Serialization (Compile-Time JSON), Kotlin Coroutines |
| **Database** | Room `2.6.1` (SQLite ORM), KSP (Kotlin Symbol Processing), Coil Disk & Memory Cache |
| **Infrastructure** | Gradle Kotlin DSL (`build.gradle.kts`), JUnit, Espresso, Compose UI Test, Git / GitHub |

---

## 🚀 Key Features & Production Readiness

- **Offline-First Local Persistence:** Room DAOs persist saved and custom user-created recipes (`My Recipes`) locally with reactive queries, enabling full offline browsing, editing, and deletion without blocking the main thread.
- **Two-Tier Image Caching:** Coil manages automatic in-memory LRU caching and disk persistence, preventing redundant network calls and layout jank during rapid scrolling in the 2-column recipe grid.
- **Compile-Time Type-Safe Parsing & Error Isolation:** Kotlinx Serialization validates payload contracts at compile time while Ktor client pipelines isolate HTTP failures, timeouts, and serialization exceptions before they reach the UI layer.
- **Configuration-Change Resilience:** ViewModels paired with lifecycle-aware Coroutines preserve active category filters, scroll state, and form inputs cleanly across screen rotations and process configuration shifts.
- **Single-Activity Declarative Routing:** Navigation Compose coordinates seamless transitions across Splash, Discovery Feed, Recipe Details, Saved Recipes, and Add Recipe screens without fragment transaction leaks.
- **Secret Hygiene & Input Validation:** Designed for externalized API base URLs/keys via environment/local configuration (zero credentials committed to VCS) and structured client-side validation on user-submitted recipe fields (cuisine, difficulty, prep time, image URL, ingredients, instructions).

---

## ⚙️ Local Setup & Installation

### Prerequisites

- **Android Studio** (Ladybug / Meerkat or newer)
- **JDK 17+**
- **Android SDK** (API 24+ minSdk / API 34+ compileSdk)
- *(Optional)* **Docker** for containerized headless Gradle builds/tests

### 1. Clone the Repository

```bash
git clone [https://github.com/](https://github.com/)<your-username>/food-recipe-app.git
cd food-recipe-app
```

### 2. Configure Environment Variables

Copy the environment template and configure your API base URL or keys (if using a gated recipe API):

```bash
cp .env.example .env
# Optional: mirror properties into local.properties for Gradle BuildConfig injection
cp local.properties.example local.properties
```

### 3. Build & Run Locally

```bash
# Build debug APK
./gradlew assembleDebug

# Install directly to a connected device or running emulator
./gradlew installDebug

# Execute local unit tests (JUnit)
./gradlew testDebugUnitTest

# Execute instrumented & Compose UI tests (requires device/emulator)
./gradlew connectedDebugAndroidTest
```

### 4. Headless Build & Test via Docker (Optional CI Parity)

```bash
docker run --rm -v "$(pwd)":/workspace -w /workspace \
  ghcr.io/cirruslabs/android-sdk:34 \
  ./gradlew testDebugUnitTest assembleDebug
```

---

## 📊 Benchmarks & Future Roadmap

### Performance & Quality Metrics

> **Current Status:** Formal benchmark numbers are **not yet recorded** in this repository. Test harnesses for **JUnit**, **Espresso**, and **Compose UI Tests** are configured and ready for baseline instrumentation.

| Metric | Target SLA | Measured Baseline | Measurement Tool |
| :--- | :--- | :--- | :--- |
| **Cold App Startup (TTID)** | `< 500 ms` | *Pending baseline* | Android Macrobenchmark |
| **Grid Scroll Frame P95** | `< 16.6 ms` (60 fps) | *Pending baseline* | Macrobenchmark / Perfetto |
| **Offline Room Query Latency** | `< 15 ms` | *Pending baseline* | AndroidX Benchmark |
| **Release APK Size (R8)** | `< 10 MB` | *Pending baseline* | Android Studio APK Analyzer |
| **Unit / UI Test Coverage** | `>= 80%` domain/data | *Harnesses configured* | JaCoCo + JUnit / Compose Test |

### Future Scalability Roadmap

- **Automated Baseline Profiles & Macrobenchmark CI:** Add Jetpack Macrobenchmark and Baseline Profile generation into GitHub Actions to prevent startup regressions and eliminate JIT compilation jank on cold starts.
- **Offline-First Sync Engine & Pagination:** Integrate **Paging 3 (`RemoteMediator`)** with **WorkManager** to handle large remote recipe catalogs, background cache invalidation, and conflict-free bi-directional sync.
- **Multi-Module Architecture & Dependency Injection:** Extract `:core:network`, `:core:database`, and `:feature:recipes` Gradle modules paired with **Hilt** (or **Koin** for KMP readiness) to unlock parallel builds and strict compilation boundaries at scale.
-
