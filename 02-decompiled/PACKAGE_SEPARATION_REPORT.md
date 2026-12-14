# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.kiyo.mobile

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 41288
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 2421
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 1786
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, compose, constraintlayout, core-ktx, coroutines, databinding, firebase-auth, firebase-core, gson, hilt, lifecycle, lottie, material, mmkv, okhttp, recyclerview, retrofit, room, viewpager2, work

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.kiyo.mobile) | 2208 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Google / Firebase / Play Services | 10394 |
| AndroidX / Jetpack | 8566 |
| Other / Partner Packages | 6970 |
| NetEase IM (NIM) | 4358 |
| R8 / ProGuard Obfuscated Packages | 3799 |
| Media / UI Libraries | 1376 |
| Kotlin / Coroutines | 1278 |
| Agora RTC / Voice / Video | 981 |
| Networking (OkHttp / Retrofit / Gson) | 631 |
| Storage (MMKV / Realm / SQLCipher) | 586 |
| AppsFlyer / Analytics | 141 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.8.0`
- `androidx.activity:activity-ktx` -> `1.8.0`
- `androidx.annotation:annotation-experimental` -> `1.4.1`
- `androidx.appcompat:appcompat` -> `1.7.1`
- `androidx.appcompat:appcompat-resources` -> `1.7.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.autofill:autofill` -> `1.0.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.compose.animation:animation` -> `1.6.0-alpha07`
- `androidx.compose.animation:animation-core` -> `1.6.0-alpha07`
- `androidx.compose.foundation:foundation` -> `1.6.0-alpha07`
- `androidx.compose.foundation:foundation-layout` -> `1.6.0-alpha07`
- `androidx.compose.runtime:runtime` -> `1.6.0-alpha07`
- `androidx.compose.runtime:runtime-saveable` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-geometry` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-graphics` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-text` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-unit` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-util` -> `1.6.0-alpha07`
- `androidx.constraintlayout:constraintlayout` -> `2.2.0-alpha13`
- `androidx.constraintlayout:constraintlayout-compose` -> `1.1.0-alpha13`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.13.1`
- `androidx.core:core-ktx` -> `1.13.1`
- `androidx.core:core-viewtree` -> `1.0.0`
- `androidx.credentials:credentials` -> `1.2.0-rc01`
- `androidx.credentials:credentials-play-services-auth` -> `1.2.0-rc01`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.customview:customview-poolingcontainer` -> `1.0.0`
- `androidx.databinding:baseAdapters` -> `8.9.1`
- `androidx.databinding:databindingKtx` -> `8.9.1`
- `androidx.databinding:library` -> `8.9.1`
- `androidx.databinding:viewbinding` -> `8.9.1`
- `androidx.datastore:datastore` -> `1.0.0`
- `androidx.datastore:datastore-preferences` -> `1.0.0`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.emoji2:emoji2` -> `1.3.0`
- `androidx.emoji2:emoji2-views-helper` -> `1.3.0`
- `androidx.exifinterface:exifinterface` -> `1.3.6`
- `androidx.fragment:fragment` -> `1.5.5`
- `androidx.fragment:fragment-ktx` -> `1.5.5`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.1.0`
- `androidx.lifecycle:lifecycle-livedata` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-process` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-service` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel-ktx` -> `2.9.4`
