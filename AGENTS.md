# AGENTS.md - Android Kotlin Compose Project

## Build/Test Commands
- `./gradlew build` - Full build
- `./gradlew assembleDebug` - Build debug APK
- `./gradlew test` - Run unit tests  
- `./gradlew testDebugUnitTest --tests "*.SpecificTestClass"` - Run single test class
- `./gradlew connectedAndroidTest` - Run instrumented tests
- `./gradlew installDebug` - Install debug APK on device

## Code Style Guidelines
- **Package naming**: Use reverse domain notation (`br.com.renanalencar.greetingstandalonedemo`)
- **Imports**: Group by type (Android, AndroidX, Compose, project), alphabetical within groups
- **Formatting**: Follow Kotlin official code style (set in `gradle.properties`)
- **Types**: Use explicit types for public APIs, inference for local variables
- **Naming**: PascalCase for classes, camelCase for functions/variables, SCREAMING_SNAKE_CASE for constants
- **Architecture**: MVVM with Hilt DI, Jetpack Compose UI
- **Error handling**: Use sealed classes for states, proper exception handling
- **Dependencies**: Use version catalogs in `gradle/libs.versions.toml`
- **Compose**: Use `@Composable` functions, Material 3 design, proper modifiers
- **Testing**: JUnit for unit tests, Espresso for UI tests, organize in `test/` and `androidTest/`