# Jollibee App

A mobile application for our subject, *ITWB312 MOBILE ENTERPRISE SYSTEMS* which features a Jollibee restaurant chain CRUD app, built with Android native development. This app allows users to browse menu items, manage their orders, register accounts, and checkout seamlessly. ***This Project is developed for educational purposes only and all rights are reserved.***

## Features

- **User Authentication**: Register and login functionality for user accounts
- **Menu Browsing**: View Jollibee menu items and details
- **Order Management**: Add items to cart and manage orders
- **Transaction Tracking**: View transaction history and details
- **Secure Checkout**: Complete purchases with a dedicated checkout flow

## Project Structure

```
JollibeeApp/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/               # Application source code
│   │   │   ├── res/                # Resources (layouts, strings, drawables)
│   │   │   └── AndroidManifest.xml # App configuration
│   │   ├── test/                   # Unit tests
│   │   └── androidTest/            # Android instrumented tests
│   └── build.gradle.kts            # App-level build configuration
├── gradle/                         # Gradle wrapper files
├── build.gradle.kts               # Project-level build configuration
├── settings.gradle.kts            # Project settings
└── README.md                       # This file
```

## Tech Stack

- **Language**: Java
- **Android API Level**: Minimum 24, Target 36
- **Build Tool**: Gradle (Kotlin DSL)
- **Architecture Components**:
  - AppCompat (androidx.appcompat)
  - Material Design (com.google.android.material)
  - ConstraintLayout
  - Android Activity

## Prerequisites

- Android Studio Jellyfish or later
- Java 11 or higher
- Android SDK 36
- Gradle 8.x

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/Keonbe/Jollibee-App.git
   cd JollibeeApp
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the JollibeeApp folder

3. **Sync Gradle**
   - Android Studio will automatically sync dependencies
   - If not, go to File → Sync Now

4. **Build and Run**
   - Connect an Android device or launch an emulator
   - Click the "Run" button (Shift + F10)

## Build & Development

### Build the app
```bash
./gradlew build
```

### Run on device/emulator
```bash
./gradlew installDebug
```

### Run tests
```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Instrumented tests
```

## Main Activities

- **MainActivity**: Entry point of the application
- **Register**: User registration screen
- **TransactionView**: Display user transaction history
- **Checkout**: Order payment and confirmation screen

## Version Info

- **Current Version**: 1.0
- **Min SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 15 (API 36)
- **App ID**: com.example.jollibeeapp

## Dependencies

- androidx.appcompat
- com.google.android.material
- androidx.activity
- androidx.constraintlayout
- JUnit (testing)
- Espresso (UI testing)

## Troubleshooting

### Build Issues
- **Gradle sync fails**: Check your internet connection and ensure all SDK versions are installed
- **Compilation errors**: Make sure you're using Java 11 or higher

### Runtime Issues
- **App crashes on startup**: Verify AndroidManifest.xml permissions are correct
- **Missing dependencies**: Run `./gradlew clean build` to refresh dependencies

## License

This project is for educational purposes only. All rights reserved.