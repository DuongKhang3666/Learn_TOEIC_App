# CLAUDE.md

Personal Android app for learning TOEIC (4 skills). Single user, not published.

**Source of truth: [TOEIC_APP_SPEC.md](TOEIC_APP_SPEC.md).** Read it at the start of every session —
especially section 11 (phases + checklists) and section 14 (decisions + progress). Work phase by
phase, tick checklists, and log new decisions in section 14.

## Stack
Kotlin · Jetpack Compose (Material 3) · Hilt · Room · DataStore · Navigation Compose (type-safe
routes) · Media3 · Coil · Vico. No network, no AI. Single `app` module, package `com.khang.toeic`.
Versions live in `gradle/libs.versions.toml`.

## Commands (run from repo root, PowerShell or Git Bash)
- Build debug APK: `./gradlew assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- Unit tests: `./gradlew testDebugUnitTest`
- Lint: `./gradlew lintDebug`
- Install on phone: `adb devices` then `./gradlew installDebug` (or `adb install -r <apk>`)
- Instrumented tests (needs device/emulator): `./gradlew connectedDebugAndroidTest`

## Environment notes
- JDK: Temurin 25 on PATH; Gradle 9.8.2 wrapper runs on it. Java/Kotlin bytecode target is 17.
- Android SDK at `%LOCALAPPDATA%\Android\Sdk` (`ANDROID_HOME` set). compileSdk 37.1, targetSdk 37, minSdk 26.
- `ksp.incremental=false` in `gradle.properties` works around a KSP snapshot bug — don't remove it.
- File-backed DataStore can't overwrite files on Windows JVM: unit tests use `InMemoryPreferencesDataStore`.
- Emulator for manual checks: `emulator -avd Medium_Phone_API_36.1`.

## Conventions
- Screen = `XxxScreen` (stateless-ish Composable) + `XxxViewModel` exposing `StateFlow<XxxUiState>`.
- ViewModels talk to repositories, never DAOs.
- UI strings in Vietnamese via `strings.xml`; code, identifiers and commits in English.
- Never commit API keys, keystores, or personal paths. Never copy copyrighted TOEIC material.
- Build + run unit tests after every small step.
