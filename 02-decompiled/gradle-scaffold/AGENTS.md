# AGENTS.md — Android Gradle Workspace Guide (`com.kiyo.mobile`)

> **AI Coding Assistants (Cursor, Copilot, Gemini, Claude, Android Studio AI): READ THIS FIRST.**

## Where You Are Working
This directory (`02-decompiled/gradle-scaffold/`) is the **canonical Android Gradle project** reconstructed from `com.kiyo.mobile`.

- **Gradle Root**: `./` (`settings.gradle.kts`, `build.gradle.kts`, `gradle/libs.versions.toml`)
- **App Module Build**: `app/build.gradle.kts` (`applicationId = "com.kiyo.mobile"`, `minSdk = 23`, `targetSdk = 33`)
- **Manifest Entrypoint**: `app/src/main/AndroidManifest.xml`
  - **Application Class**: `com.kiyo.mobile.KiyoLiveApplication`
  - **Launcher Activity**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Clean App Java/Kotlin Source**: `app/src/main/java/` (1767 merged classes; `$` inner classes have already been merged into their parent `.java` file)
- **Resources & XML Layouts**: `app/src/main/res/` (670 decoded layouts + `res/values/{strings,colors,styles,dimens,public}.xml`)
- **Quarantined R8/ProGuard Short Packages**: `../r8-obfuscated-bundles/` (14 flat files containing 1–3 char R8 packages like `zb/`, `za/`, `a/` moved out of `java/` to avoid 350+ noisy directories)
- **Architecture & API Maps**:
  - `../PACKAGE_SEPARATION_REPORT.md`
  - `../NAVIGATION_MAP.md`
  - `../API_AND_STORAGE_MAP.md` & `.json`
  - `../NATIVE_JNI_BRIDGES.md`

## Rules for Modifying or Rebuilding This Project
1. **Work inside `app/src/main/java/`, `app/src/main/res/`, and `app/build.gradle.kts`** — do not create duplicate source roots outside `app/src/main/`.
2. **Inspect `../API_AND_STORAGE_MAP.md` and `../NAVIGATION_MAP.md` first** before refactoring screens, endpoints, or models.
3. **Never hallucinate missing business logic**: inspect `../r8-obfuscated-bundles/` when an obfuscated class symbol (e.g. `zb.b`) is referenced by first-party code.
4. **If uploading to Google AI Studio or GitHub Web**: upload `../../04-compact-upload-pack/` instead of raw folders so zero files are skipped.
