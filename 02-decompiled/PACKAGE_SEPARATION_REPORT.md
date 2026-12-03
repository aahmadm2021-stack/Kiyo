# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.kiyo.mobile

- **إجمالي الكلاسات المحللة في DEX**: 26,564
- **ملفات Java المستخرجة داخل `gradle-scaffold/app/src/main/java/`**: 3,390
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, constraintlayout, core-ktx, coroutines, facebook-sdk, firebase-analytics, firebase-auth, firebase-core, firebase-messaging, glide, gson, hilt, lifecycle, lottie, material, mmkv, netease-nim, okhttp, recyclerview, retrofit, room, rxjava3, work

---

## 1. حزم التطبيق الأساسية (First-Party Packages)
| التصنيف / الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.kiyo.mobile) | 2261 |

---

## 2. مكتبات الطرف الثالث المعزولة (Third-Party SDKs)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Google / Firebase / Play Services | 6416 |
| Other / Partner Packages | 6155 |
| AndroidX / Jetpack | 2485 |
| NetEase IM (NIM) | 2326 |
| R8 / ProGuard Obfuscated Packages (a..zb) | 2265 |
| Media / Image / UI Libraries | 1680 |
| Kotlin / Coroutines | 1279 |
| Agora RTC / Voice / Video | 613 |
| Database / Storage (MMKV / Realm / SQLCipher) | 596 |
| Networking & Serialization (OkHttp / Retrofit / Gson) | 347 |
| AppsFlyer / Attribution / Analytics | 141 |

---

## 3. إصدارات المكتبات المستخرجة من `META-INF/*.version`
- `androidx.activity:activity` -> `1.7.0-beta02`
- `androidx.activity:activity-ktx` -> `1.7.0-beta02`
- `androidx.annotation:annotation-experimental` -> `1.1.0`
- `androidx.appcompat:appcompat` -> `1.4.2`
- `androidx.appcompat:appcompat-resources` -> `1.4.2`
- `androidx.arch.core:core-runtime` -> `task`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.8.0`
- `androidx.core:core-ktx` -> `1.3.2`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.databinding:baseAdapters` -> `8.1.0`
- `androidx.databinding:databindingKtx` -> `8.1.0`
- `androidx.databinding:library` -> `8.1.0`
- `androidx.databinding:viewbinding` -> `8.1.0`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.emoji2:emoji2` -> `1.0.0`
- `androidx.emoji2:emoji2-views-helper` -> `1.0.0`
- `androidx.exifinterface:exifinterface` -> `1.3.3`
- `androidx.fragment:fragment` -> `1.5.5`
- `androidx.fragment:fragment-ktx` -> `1.5.5`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.1.0`
- `androidx.lifecycle:lifecycle-livedata` -> `task`
- `androidx.lifecycle:lifecycle-livedata-core` -> `task`
- `androidx.lifecycle:lifecycle-livedata-core-ktx` -> `task`
- `androidx.lifecycle:lifecycle-process` -> `task`
- `androidx.lifecycle:lifecycle-runtime` -> `task`
- `androidx.lifecycle:lifecycle-runtime-ktx` -> `task`
- `androidx.lifecycle:lifecycle-service` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel-ktx` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel-savedstate` -> `task`
- `androidx.loader:loader` -> `1.0.0`
- `androidx.localbroadcastmanager:localbroadcastmanager` -> `1.0.0`
- `androidx.media:media` -> `1.0.0`
- `androidx.print:print` -> `1.0.0`
- `androidx.profileinstaller:profileinstaller` -> `1.3.0`
- `androidx.recyclerview:recyclerview` -> `1.2.1`
- `androidx.room:room-runtime` -> `2.2.5`
- `androidx.savedstate:savedstate` -> `1.2.1`
- `androidx.savedstate:savedstate-ktx` -> `1.2.1`
- `androidx.slidingpanelayout:slidingpanelayout` -> `1.0.0`
- `androidx.sqlite:sqlite` -> `2.1.0`
- `androidx.sqlite:sqlite-framework` -> `2.1.0`
- `androidx.startup:startup-runtime` -> `1.1.1`
- `androidx.swiperefreshlayout:swiperefreshlayout` -> `1.1.0`
- `androidx.tracing:tracing` -> `1.0.0`
- `androidx.transition:transition` -> `1.2.0`
- `androidx.vectordrawable:vectordrawable` -> `1.1.0`
- `androidx.vectordrawable:vectordrawable-animated` -> `1.1.0`
- `androidx.versionedparcelable:versionedparcelable` -> `1.1.1`
- `androidx.viewpager:viewpager` -> `1.0.0`
- `androidx.viewpager2:viewpager2` -> `1.0.0`
- `androidx.work:work-runtime` -> `2.7.1`
- `com.google.android.material:material` -> `1.6.1`
- `com.google.dagger:dagger` -> `2.47`
- `com.google.dagger:dagger-lint-aar` -> `2.47`
- `com.google.dagger:hilt-android` -> `2.47`
- `com.google.dagger:hilt-core` -> `2.47`
- `kotlinx:coroutines:android` -> `1.6.4`
- `kotlinx:coroutines:core` -> `1.6.4`
- `kotlinx:coroutines:play:services` -> `1.6.4`
