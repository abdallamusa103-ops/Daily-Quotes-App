# DailyQuotes

DailyQuotes is a modern Android application built entirely with Kotlin and Jetpack Compose. It follows the principles of Clean Architecture and strictly separates concerns across the Presentation, Domain, and Data layers.

## Tech Stack & Architecture
- **UI Toolkit**: Jetpack Compose with Material Design 3.
- **Architecture Pattern**: MVVM state management utilizing Kotlin `StateFlow` and Coroutines for reactive, unidirectional data flows.
- **Dependency Injection**: Dagger Hilt (configured using modern KSP processing).
- **Networking**: Retrofit2 & OkHttp3 (featuring interceptor-based Auth injection and robust `SafeApiCall` error handling mapping).
- **Persistence & Security**: Jetpack DataStore for standard local preferences and `EncryptedSharedPreferences` via Google's Security Crypto library for sensitive token storage.

## Features
- **Authentication**: Secure Login flows using encrypted local storage for access tokens.
- **Dynamic Quotes Feed**: Real-time extraction of quotes via Retrofit with reactive UI updates.
- **Centralized Previews**: Completely stateless UI component extraction featuring a centralized `MockData` system for robust Compose `@Preview` support without emulator dependency.

## Project Structure (Clean Architecture)

```text
app/src/main/java/com/abdallamusa/dailyquotes/
|-- DailyQuotesApp.kt                  # Application class (Hilt Entry Point)
|-- MainActivity.kt                    # Single Activity container
|
|-- data/                              # Data Layer (Network, Local Storage, Repositories)
|   |-- local/
|   |   |-- SettingsManager.kt         # Jetpack DataStore implementation
|   |   `-- TokenManager.kt            # EncryptedSharedPreferences (Security Crypto)
|   |-- remote/
|   |   |-- ApiService.kt              # Retrofit API definitions
|   |   |-- SafeApiCall.kt             # Status code mapping and network wrapper
|   |   `-- dto/                       # Data Transfer Objects
|   `-- repository/                    # Repository Implementations
|
|-- domain/                            # Domain Layer (Business Logic & Interfaces)
|   |-- model/
|   |   |-- Quote.kt                   # Core Domain Models
|   |   `-- Resource.kt                # State Wrapper (Success, Error, Loading)
|   `-- repository/                    # Repository Interfaces
|
|-- di/                                # Dependency Injection Layer
|   |-- AppModule.kt
|   |-- NetworkModule.kt
|   `-- RepositoryModule.kt
|
`-- ui/                                # Presentation Layer (Compose UI & ViewModels)
    |-- components/                    # Reusable, stateless UI building blocks
    |-- login/                         # Login Screen & ViewModel
    |-- navigation/                    # Compose Navigation Graph & Routing 
    |-- preview/                       # Centralized MockData for IDE rendering
    |-- quotes/                        # Main Quotes Feed Screen & ViewModel
    |-- settings/                      # Settings Screen & ViewModel
    `-- theme/                         # Material 3 Design Tokens (Colors, Typography)
```

## Setup & Build
1. Clone the repository.
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Allow Gradle to sync. Ensure you are using JDK 17 (or newer) to compile.
4. Run the `app` configuration on an emulator or physical device.

## Notes
- Ensure the API backend is reachable for authentication and quote retrieval.
- The project adheres to a strict "No fully-qualified inline imports" rule to maintain high readability.
