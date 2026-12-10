# Gepetto Utils

[![Maven Central](https://img.shields.io/maven-central/v/club.gepetto/gepetto-utils)](https://central.sonatype.com/artifact/club.gepetto/gepetto-utils)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](LICENSE)

Gepetto Utils is a Kotlin Multiplatform library of Compose Multiplatform components and utility functions.
It contains the code that the Gepetto apps share.

## Platforms

| Platform | Target |
| :--- | :--- |
| Android | `androidTarget` (minimum SDK 24) |
| Desktop (JVM; tested on Windows and macOS) | `jvm("desktop")` |
| iOS | `iosArm64`, `iosSimulatorArm64` |
| Web | `wasmJs` |

## Contents

- **Theme:** `GcTheme`, and the system colors `sysBackgroundColor()` and `sysForegroundColor()` for light and dark mode.
- **Components:** `GcBanner`, `GcCard`, `GcSlider`, `GcSwitchButton`, `GcFilterButton`, `GcGenericDialog`, `GcBubbleComment`, `GcDottedLineDivider`, `GcMarkdown`, and more.
- **Scaffolds and navigation bars:** `GcScaffold`, `GcAdaptiveScaffold`, `GcNavBar`, `GcVerticalNavBar`, `GcTitleWithActionIcon`, `GcDrawerItem`.
- **Navigation 3:** `GcNavDisplay` and scene strategies for single-pane, two-pane, three-pane, dialog, bottom-sheet and flip layouts.
- **Images:** `GcImage`, `GcAsyncImage` (Coil 3), `GcIcon`, and full-size image views.
- **Editors:** `GcFileEditor` and `GcNotesEditor`.
- **Platform utilities:** files, HTTP client (Ktor), QR code scanner, media player, web pages, and app information.

## Installation

The library is on Maven Central. Use the latest version from the badge above.

Gradle (Kotlin DSL), in a Kotlin Multiplatform module:

```kotlin
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation("club.gepetto:gepetto-utils:<version>")
        }
    }
}
```

Gradle version catalog (`gradle/libs.versions.toml`):

```toml
[versions]
gepettoUtils = "<version>"

[libraries]
gepetto-utils = { module = "club.gepetto:gepetto-utils", version.ref = "gepettoUtils" }
```

## Requirements

- Kotlin 2.5.0 or later. Earlier Kotlin versions cannot read the Kotlin 2.5.0 library files.
- Compose Multiplatform 1.13.0.
- Android: `compileSdk` 37.2 or later.

## Build from source

You need JDK 21.

```bash
./gradlew :gepetto-utils:desktopTest :gepetto-utils:testDebugUnitTest
./gradlew publishToMavenLocal
```

`publishToMavenLocal` puts the library in `~/.m2/repository`. To use it, add `mavenLocal()` to the repositories of your app.

## Issues

Report problems and requests on [GitHub Issues](https://github.com/lcvaldetaro/gepetto-utils/issues).

## License

Copyright 2024-2026 Luiz Claudio Valdetaro.

This library is licensed under the [Apache License, Version 2.0](LICENSE).
