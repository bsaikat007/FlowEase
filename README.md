# FlowEase - Ultimate Period Tracker

FlowEase is a privacy-first, offline-capable Android application designed for tracking menstrual cycles, symptoms, and moods. This "Ultimate Edition" features advanced prediction algorithms, biometric security, and comprehensive data management.

## 🌟 Key Features

*   **Smart Predictions**: Uses standard deviation to analyze cycle history and predict future periods and fertile windows with a "Data Quality" confidence score.
*   **Privacy First**: 100% offline. All data is stored locally using Room Database.
*   **Biometric Lock**: Optional security layer requiring Fingerprint/Face ID to access the app.
*   **Scheduled Notifications**: Daily background checks (via WorkManager) to remind you of upcoming cycles.
*   **Rich Logging**: Track Flow Intensity, Moods, and Symptoms with a clean, tag-based UI.
*   **Data Portability**: Export your entire history to JSON format from the Settings.
*   **Wipe Data**: Single-tap option to securely erase all local records.

## 🛠️ Tech Stack

*   **Language**: Kotlin
*   **UI**: Jetpack Compose (Material 3)
*   **Architecture**: Clean Architecture + MVVM
    *   `core`: Domain logic, Data models, Repository pattern
    *   `feature`: Isolated feature modules (Home, Log, Analytics, Settings, Lock)
*   **Persistence**: Room Database
*   **Concurrency**: Coroutines & Flow
*   **Background Work**: WorkManager
*   **Serialization**: Gson

## 📱 How to Build the APK

This project uses the standard Gradle build system.

### Prerequisites
*   Android Studio Iguana or later
*   JDK 17 or later

### Build Steps
1.  **Clone the repository**:
    ```bash
    git clone <your-repo-url>
    ```
2.  **Open in Android Studio**:
    *   Select `File > Open` and choose the `FlowEase` directory.
3.  **Sync Gradle**:
    *   Allow Android Studio to download the necessary SDK components and Gradle wrapper.
4.  **Build APK**:
    *   Go to `Build > Build Bundle(s) / APK(s) > Build APK(s)`.
    *   The APK will be generated in `app/build/outputs/apk/debug/`.

## 📂 Project Structure

```
com.example.flowease
├── core
│   ├── data      # Repositories & Database
│   ├── domain    # Prediction Logic & UseCases
│   ├── model     # Data Classes & Enums
│   └── ui        # Shared UI Components
├── feature
│   ├── home      # Dashboard & Calendar
│   ├── log       # Daily Logging Screen
│   ├── analytics # Insights & Charts
│   ├── settings  # App Preferences
│   └── lock      # Biometric Lock Screen
└── di            # Dependency Injection (AppContainer)
```
