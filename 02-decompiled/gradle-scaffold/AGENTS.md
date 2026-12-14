# AGENTS.md — Android Gradle Workspace Guide (`com.kiyo.mobile`)

- **Gradle Root**: `./` (`settings.gradle.kts`, `build.gradle.kts`, `gradle/libs.versions.toml`)
- **App Module**: `app/build.gradle.kts` (`applicationId = "com.kiyo.mobile"`, `minSdk = 24`, `targetSdk = 35`)
- **Launcher Activity**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Clean JADX Java/Kotlin Sources**: `app/src/main/java/` (345 loose files (+ بقية كلاسات التطبيق مدمجة في `02-decompiled/merged-app-helpers/`))
- **Resources & XML Layouts**: `app/src/main/res/` (809 layouts)
- **Quarantined R8 Bundles**: `../r8-obfuscated-bundles/` (14 flat files)
- **Architecture Maps**: `../NAVIGATION_MAP.md`, `../ROLES_AND_PERSPECTIVES_MAP.md`, `../LIVE_VIP_GIFTS_BOMBS_ROOMS_MAP.md`, `../AUDIO_VOICE_ROOM_BLUEPRINT.md`, `../BACKEND_AND_H5_BLUEPRINT.md`, `../API_AND_STORAGE_MAP.md`, `../PACKAGE_SEPARATION_REPORT.md`, `../NATIVE_JNI_BRIDGES.md`
- **Archived Secondary Resources**: `app/src/main/full-resources-archive.zip` (والموارد الثانوية محفوظة في `app/src/main/full-resources-archive.zip` مع فهرس `02-decompiled/RESOURCES_ARCHIVE_INDEX.txt`)
