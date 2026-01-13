# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Kotlin course project - an Android application using traditional View-based UI with some Compose dependencies included but not currently used. The app is a simple learning application with a basic name input interface.

## Development Commands

### Build & Run
- `./gradlew build` - Build the project
- `./gradlew assembleDebug` - Build debug APK
- `./gradlew installDebug` - Install debug APK to connected device/emulator
- `./gradlew clean` - Clean build artifacts

### Testing
- `./gradlew test` - Run unit tests (JUnit tests in `app/src/test/`)
- `./gradlew connectedAndroidTest` - Run instrumented tests (requires device/emulator)

### Code Quality
- `./gradlew lint` - Run Android lint checks
- `./gradlew lintDebug` - Run lint for debug variant only

## Project Structure

- **Package**: `com.cursokotlin`
- **Main Activity**: `MainActivity.kt` - Uses traditional Android Views with `activity_main.xml` layout
- **Target SDK**: 36, Min SDK: 24
- **Java Version**: 11

## Architecture

- Single Activity app using AppCompatActivity
- Traditional XML layouts (RelativeLayout-based)
- Current UI includes a simple name input form with TextView and EditText
- Edge-to-edge display enabled with proper window insets handling

## Dependencies

The project uses catalog-based dependency management (`gradle/libs.versions.toml`) with:
- AndroidX Core, Lifecycle, and AppCompat libraries
- Jetpack Compose BOM and libraries (available but not currently used in UI)
- Material Design components (both traditional and Material3)
- JUnit and Espresso for testing

## Notes

- The project appears to be a learning/course project ("Curso Kotlin")
- Compose dependencies are included but the current UI uses traditional Views
- Spanish language elements present in UI ("Como te llamas?")