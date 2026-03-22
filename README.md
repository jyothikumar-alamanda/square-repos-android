# GitHub Repos App

A simple Android app that displays a list of repositories for the "square" organization on GitHub.

## Architecture
- **MVVM (Model-View-ViewModel)**: Used to separate UI logic from business logic.
- **Repository Pattern**: Used to abstract the data source (GitHub API).
- **Jetpack Compose**: Used for the UI layer.
- **Hilt**: Used for Dependency Injection.
- **Retrofit**: Used for network requests.
- **Coroutines & Flow**: Used for asynchronous programming and reactive UI updates.

## Features
- **Dynamic Layout**: Toggle between List View and Grid View from the top bar.
- **Infinite Scrolling (Pagination)**: Efficiently fetches repositories in chunks using GitHub's Link header pagination.
- **Modern UI**: Material Design 3 components with smooth transitions (Crossfade).
- **Comprehensive Logging**: Detailed request/response logging with the "REPOS" tag in Logcat.
- **Error Handling**: Handles network errors and rate limits with a user-friendly retry mechanism.
- **Authenticated Requests**: Supports Personal Access Tokens to avoid API rate limiting.

## Testing
- **Unit Tests**: Includes `ReposViewModelTest` to verify UI state transitions, pagination logic, and layout toggling using MockK and Coroutines Test library.

## Dependencies
- Retrofit & Gson
- OkHttp & Logging Interceptor
- Hilt (Dependency Injection)
- Jetpack Compose (Material 3)
- Compose Material Icons Extended
- MockK (for testing)

## Setup
To use your own GitHub token:
1. Open `NetworkModule.kt`.
2. Update the `GITHUB_TOKEN` constant with your Personal Access Token.

## Build Requirements
- Android Studio Ladybug or newer.
- JDK 17+.
- Gradle 8.10.2+.
