# Birhane Medihaft (Amharic Literature Reader)

An Android application built with **Kotlin** and **Jetpack Compose** for discovering, downloading, and reading Amharic literature with Ge'ez-optimized typography and offline persistence.

> **Note:** Built-in sample books (`SampleBooks`) are bundled in the app as baseline offline content so the library is populated on first launch even without a network connection.

---

## Tech Stack

- **Language:** Kotlin (`2.1.0`)
- **UI:** Jetpack Compose (Compose BOM `2024.12.01`, Material 3)
- **Architecture:** MVVM (`AndroidViewModel` + `StateFlow`)
- **Navigation:** Navigation Compose (`2.8.5`)
- **Local Persistence:** Room (`2.7.0`) with KSP (`2.1.0-1.0.29`)
- **Cloud Backend:** Firebase Firestore (`firebase-bom` `33.7.0`) with `kotlinx-coroutines-play-services` (`1.9.0`)
- **Android SDK:** `minSdk = 26`, `compileSdk = 35`, `targetSdk = 35`

---

## Architecture & Data Flow

The app follows an **MVVM** architecture with a single `MainViewModel` coordinating between bundled sample data, Room local storage, and Firebase Firestore:

- **UI Layer (`ui/screens/`, `ui/components/`, `ui/navigation/`, `ui/theme/`):** Jetpack Compose screens (`HomeScreen`, `LibraryScreen`, `HistoryScreen`, `MoreScreen`, `BookDetailScreen`, `ReadingScreen`) observing `StateFlow` state from `MainViewModel` and routed via `AppNavGraph` and `AppBottomNavBar`.
- **ViewModel (`ui/MainViewModel.kt`):** Merges three data sources in `rebuildLibrary()`:
  1. **Sample baseline (`SampleBooks`):** Loaded immediately on startup.
  2. **Cloud catalog (`FirebaseRepository`):** Streams documents from the Firestore `Books` collection (`addSnapshotListener`). Matching titles enrich sample entries with cloud IDs and metadata; unmatched cloud documents are added as discovery entries.
  3. **Local Room cache (`BooksRepository` / `AppDatabase`):** Downloaded books saved to Room take precedence over baseline and cloud entries so full downloaded text is available offline.
- **Database (`data/db/AppDatabase.kt`):** Room database (`amharic_reader.db`, version `5`) storing `HistoryEntity`, `BookmarkEntity`, `ReadingProgressEntity`, `NoteEntity`, and `Book`.

---

## Features

- **Home & Book Details:** Browse featured and categorized Amharic books, view author biographies, summaries, page counts, and publication years, and download cloud books for offline reading.
- **Reading Experience:** Dedicated reading view (`ReadingScreen`) with adjustable text size, Light / Dark / System theme selection, and Amharic (`am`) / English (`en`) app localization.
- **Amharic Typography:** Uses the bundled **Abyssinica SIL** font (`app/src/main/res/font/abyssinica_sil.ttf`) for clear Ge'ez script rendering.
- **Bookmarks, Notes, History & Progress:**
  - Save and browse bookmarked books.
  - Create and view personal notes/annotations per book.
  - Track reading history (with an option to clear history) and persist reading progress.

---

## Requirements & Setup

### Prerequisites
- **JDK 21** (or JDK 17) — *Note: Gradle `8.14.4` and AGP `8.7.3` do not run on JDK 25+.*
- **Android SDK** with **Platform 35** (`android-35`) and **Build-Tools 34** (`34.0.0`).

### Local Build
1. Clone the repository and open it in Android Studio, or build from the command line.
2. Ensure `local.properties` (gitignored) points to your local Android SDK, for example:
   ```properties
   sdk.dir=/path/to/Android/Sdk
   ```
3. Run the debug build:
   ```bash
   ./gradlew assembleDebug
   ```
   If your system default Java is newer than JDK 24, point `JAVA_HOME` to JDK 21:
   ```bash
   JAVA_HOME=/path/to/jdk-21 ./gradlew assembleDebug --no-daemon
   ```

---

## Firebase Configuration

This project uses the `com.google.gms.google-services` plugin and expects `app/google-services.json` matching package `com.birhane.medihaft`.

- **To use your own Firebase project:**
  1. Create a Firebase project in the Firebase Console and register an Android app with package name `com.birhane.medihaft`.
  2. Download `google-services.json` from Firebase Console and place it in `app/google-services.json`.
  3. Enable **Cloud Firestore** and populate:
     - Collection `Books` with fields `Title` (or `title`), `Author` (or `author`), `Category` (or `category`), `AuthorBio`, `Summary`, and `Content`.
     - Subcollection `Books/{bookId}/Chapters` with chapter documents containing ordered page/section string fields (sorted numerically by document ID and field key).
- **Security recommendations:**
  - Configure **Firestore Security Rules** to allow client reads only on `Books` and `Chapters`, and deny all client writes.
  - Restrict your Android API key in Google Cloud Console to package `com.birhane.medihaft` and your debug/release SHA-1 fingerprints.

---

## Current Limitations

- **Library search:** The search action button in the Library top bar (`LibraryScreen.kt`) is a placeholder (`TODO`) and not yet implemented.
- **Book sharing:** The Share button on the Book Detail screen (`BookDetailScreen.kt`) is a placeholder (`TODO`) and not yet wired to an Android share intent.
- **About screen:** The "About the App" row in Settings (`MoreScreen.kt`) is a placeholder (`TODO`).
- **Room migrations:** `AppDatabase` (version `5`) currently uses `fallbackToDestructiveMigration()` with `exportSchema = false`; explicit `Migration` implementations should be added before incrementing the database version in future releases.

---

## Font Attribution

- **Abyssinica SIL** (`app/src/main/res/font/abyssinica_sil.ttf`, Version 2.201) — Copyright (c) 2000-2023 SIL International (`https://software.sil.org/abyssinica/`), Modern Gurage glyphs Copyright (c) 2021-2022 The Ge'ez Frontier Foundation. Licensed under the **SIL Open Font License, Version 1.1** — see [LICENSES/AbyssinicaSIL-OFL.txt](LICENSES/AbyssinicaSIL-OFL.txt).
