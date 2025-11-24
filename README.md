# GreetingStandaloneDemo

A modern Android application demonstrating clean architecture principles with Jetpack Compose and Hilt dependency injection. This app showcases the integration of a custom greeting library with a standalone Android application using MVVM architecture.

## Features

- **Jetpack Compose UI**: Modern declarative UI toolkit for native Android
- **MVVM Architecture**: Model-View-ViewModel pattern for separation of concerns
- **Hilt Dependency Injection**: Compile-time dependency injection framework
- **Clean Architecture**: Separation of domain, data, and presentation layers
- **Material 3 Design**: Latest Material Design components and theming
- **Custom Library Integration**: Demonstrates usage of external AAR libraries

## Architecture

The project follows clean architecture principles with the following layers:

- **Presentation Layer**: Jetpack Compose UI components and ViewModels
- **Domain Layer**: Business logic and use cases
- **Data Layer**: Repository pattern for data access

### Key Components

- `MainActivity`: Entry point with Compose content
- `MainViewModel`: Handles UI state and business logic coordination
- `GetGreetingUseCase`: Domain layer use case for greeting functionality
- `GreetingComponent`: Reusable UI component from external library

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Dependency Injection**: Hilt
- **Architecture Pattern**: MVVM
- **Build System**: Gradle with Kotlin DSL
- **Minimum SDK**: 35 (Android 15)
- **Target SDK**: 36
- **Compile SDK**: 36

### Dependencies

- **AndroidX Core KTX**: 1.17.0
- **Lifecycle Runtime KTX**: 2.10.0
- **Activity Compose**: 1.12.0
- **Compose BOM**: 2024.09.00
- **Material 3**: Latest
- **Hilt**: 2.51.1

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/br/com/renanalencar/greetingstandalonedemo/
│   │   │   ├── ui/theme/           # Compose theming
│   │   │   ├── GetGreetingUseCase.kt
│   │   │   ├── MainActivity.kt
│   │   │   ├── MainViewModel.kt
│   │   │   └── MyApplication.kt
│   │   ├── res/                    # Android resources
│   │   └── AndroidManifest.xml
│   ├── test/                       # Unit tests
│   └── androidTest/                # Instrumented tests
├── libs/                           # External AAR libraries
└── build.gradle.kts
```

## Getting Started

### Prerequisites

- Android Studio Arctic Fox or newer
- JDK 11 or higher
- Android SDK with API level 35+
- Gradle 8.13+

### Build and Run

1. Clone the repository:
```bash
git clone <repository-url>
cd GreetingStandaloneDemo
```

2. Open the project in Android Studio

3. Build the project:
```bash
./gradlew build
```

4. Run the app:
```bash
./gradlew assembleDebug
./gradlew installDebug
```

## Available Gradle Tasks

### Build Tasks
- `./gradlew build` - Full project build
- `./gradlew assembleDebug` - Build debug APK
- `./gradlew assembleRelease` - Build release APK

### Test Tasks
- `./gradlew test` - Run unit tests
- `./gradlew testDebugUnitTest` - Run debug unit tests
- `./gradlew connectedAndroidTest` - Run instrumented tests

### Development Tasks
- `./gradlew installDebug` - Install debug APK on connected device
- `./gradlew clean` - Clean build artifacts

## Code Style

This project follows the Kotlin official code style guidelines:

- **Package naming**: Reverse domain notation (`br.com.renanalencar.greetingstandalonedemo`)
- **Class naming**: PascalCase
- **Function/Variable naming**: camelCase
- **Constants**: SCREAMING_SNAKE_CASE
- **Import organization**: Grouped by type, alphabetical within groups

## Dependencies Configuration

The project uses version catalogs defined in `gradle/libs.versions.toml` for centralized dependency management. This ensures consistent versions across modules and simplifies updates.

## Testing

The project includes both unit and instrumented tests:

- **Unit Tests**: Located in `src/test/` - Test business logic and ViewModels
- **Instrumented Tests**: Located in `src/androidTest/` - Test UI components and integration

Run tests using:
```bash
./gradlew testDebugUnitTest
./gradlew connectedAndroidTest
```

## Contributing

1. Follow the established code style guidelines
2. Write tests for new features
3. Ensure all tests pass before submitting
4. Use meaningful commit messages
5. Update documentation as needed

## License

[Add your license information here]

## Author

Renan Alencar

---

For more information about Android development with Compose, visit the [official documentation](https://developer.android.com/jetpack/compose).