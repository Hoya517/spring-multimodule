# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
./gradlew build          # Build the project
./gradlew bootRun        # Run the application
./gradlew test           # Run all tests
./gradlew clean build    # Clean and rebuild
```

Run a single test class:
```bash
./gradlew test --tests "com.hoya.multimodule.ApplicationTests"
```

## Tech Stack

- **Spring Boot 4.0.3** with Gradle 9
- **Java 21** (enforced via toolchain)
- **JUnit 5** (Jupiter) for testing

## Project Structure

This is a Spring Boot multi-module project scaffold currently structured as a single root module (`com.hoya.multimodule`). Sub-modules are added via `settings.gradle` using `include('module-name')`.

When adding sub-modules:
- Declare them in `settings.gradle` with `include('module-name')`
- Each sub-module gets its own `build.gradle`
- The root `build.gradle` can define shared configuration via `subprojects { }` or `allprojects { }`
- Cross-module dependencies use: `implementation project(':module-name')`
