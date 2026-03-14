# ActivityTracker

A privacy-first, feature-rich Android application for automated and manual activity tracking. Built with modern Android technologies and Generative AI.

## Key Features

*   **🛡️ Privacy First**: Transparent, at-rest database encryption using **SQLCipher** and **Android Keystore**.
*   **📊 Advanced Dashboards**: Dynamic activity visualizations using custom Compose Canvas charts.
*   **🤖 Gemini AI Integration**: Natural language summaries of activity history and intelligent autotagging suggestions.
*   **☁️ Cloud Sync**: Seamless synchronization across devices using **Firebase Auth** and **Firestore**.
*   **🛰️ Metadata Collection**: Automated capture of Wi-Fi, app usage, and connectivity snapshots during sessions.
*   **🏗️ Modular Architecture**: Built with clean architecture principles across multiple specialized modules.

## Technology Stack

*   **Language**: Kotlin
*   **UI Framework**: Jetpack Compose
*   **Persistence**: Room Database with SQLCipher
*   **DI**: Hilt (Dagger)
*   **Background Processing**: WorkManager
*   **AI**: Google AI SDK (Gemini)
*   **Widget**: Jetpack Glance
*   **Backend**: Firebase (Auth, Firestore)

## Project Structure

*   `:app`: Application bootstrap and navigation.
*   `:core`: Shared domain models and utilities.
*   `:data`: Persistence, encryption, and repositories.
*   `:domain`: Business logic use cases.
*   `:features:tracker`: Live session tracking and foreground service.
*   `:features:dashboard`: Insights, charts, and history.
*   `:shared_ui`: Common UI components and charts.

## Setup

1.  Clone the repository.
2.  Add your `google-services.json` to the `app/` directory.
3.  Add your Gemini API Key in `GeminiAiRepository.kt`.
4.  Build and Run!

## License

MIT License
