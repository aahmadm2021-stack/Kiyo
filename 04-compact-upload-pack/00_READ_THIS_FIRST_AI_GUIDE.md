# 00 — MANDATORY AI BUILD & SOURCE MAP (READ THIS FIRST!)

> **STOP — READ THIS ENTIRE FILE BEFORE WRITING ANY CODE.**
> You are working on an **existing decompiled Android application**: `com.kiyo.mobile`.
> Do **NOT** invent a generic template app, do **NOT** make up random screens or fake APIs, and do **NOT** guess what the app does. Every screen, package name, model, navigation route, string label, and endpoint MUST come from the files listed below.

---

## 1. Exact App Identity & Entry Points (Verified from APK)
- **Android Package / ApplicationId**: `com.kiyo.mobile`
- **App Label**: `@string/app_name`
- **Version**: `1.0.6.2` (`minSdk=23`, `targetSdk=33`)
- **Application Class**: `com.kiyo.mobile.KiyoLiveApplication`
- **Launcher Activity (Start Screen)**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Declared Activities (104)**:
  - `com.facebook.accountkit.ui.AccountKitActivity`
  - `com.facebook.FacebookActivity`
  - `com.facebook.CustomTabActivity`
  - `com.kiyo.mobile.ui.RoomNotificationActivity`
  - `com.kiyo.mobile.ui.launch.activity.SplashActivity`
  - `com.soundcloud.android.crop.CropImageActivity`
  - `com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity`
  - `com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity`
  - `com.kiyo.mobile.ui.login.activity.PasswordLoginActivity`
  - `com.kiyo.mobile.ui.search.SearchActivity`
  - `com.kiyo.mobile.ui.MainActivity`
  - `com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity`
  - `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity`
  - `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity`
  - `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity`
  - `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity`
  - `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity`
  - `com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity`
  - `com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity`
  - `com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity`
  - `com.kiyo.mobile.ui.wallet.activity.WalletActivity`
  - `com.kiyo.mobile.ui.me.setting.activity.SettingActivity`
  - `com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity`
  - `com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity`
  - `com.kiyo.mobile.ui.message.activity.AttentionListActivity`
- **Declared Services (25)**:
  - `com.netease.nimlib.mixpush.fcm.FCMTokenService`
  - `com.kiyo.mobile.service.FirebaseMessageService`
  - `com.netease.nimlib.service.NimService`
  - `com.netease.nimlib.service.NimService$Aux`
  - `com.netease.nimlib.job.NIMJobService`
  - `com.netease.nimlib.service.ResponseService`
  - `com.kiyo.mobile.service.DaemonService`
  - `com.onesignal.HmsMessageServiceOneSignal`
  - `com.onesignal.FCMIntentService`
  - `com.onesignal.FCMIntentJobService`
  - `com.onesignal.SyncService`
  - `com.onesignal.SyncJobService`

---

## 2. Where Every Piece of Source Code & Configuration Lives (This Upload Pack)
Read these files **in numerical order** from this flat folder:

- `00_READ_THIS_FIRST_AI_GUIDE.md`
- `01_PROJECT_AND_MANIFEST.md`
- `02_ARCHITECTURE_API_AND_NAVIGATION.md`
- `03_RESOURCES_VALUES_AND_LAYOUTS.md`
- `04_APP_SOURCE_PART_01.java.txt`
- `04_APP_SOURCE_PART_02.java.txt`
- `04_APP_SOURCE_PART_03.java.txt`
- `04_APP_SOURCE_PART_04.java.txt`
- `04_APP_SOURCE_PART_05.java.txt`
- `04_APP_SOURCE_PART_06.java.txt`
- `04_APP_SOURCE_PART_07.java.txt`
- `05_R8_PRIORITY_LOGIC_PART_01.java.txt`
- `05_R8_PRIORITY_LOGIC_PART_02.java.txt`

### File-by-File Map:
1. **`01_PROJECT_AND_MANIFEST.md`**: Contains `app/build.gradle.kts` (dependencies, SDK levels), `gradle/libs.versions.toml`, and the complete decoded `AndroidManifest.xml` (every Activity, Service, Receiver, Provider, Permission, Deep Link, and `<meta-data>`).
2. **`02_ARCHITECTURE_API_AND_NAVIGATION.md`**: Contains:
   - First-party vs 3rd-party SDK separation (`PACKAGE_SEPARATION_REPORT`),
   - Screen-to-screen Intent navigation graph (`NAVIGATION_MAP`),
   - Base URLs, WebSockets, Retrofit endpoints, DTO fields, Room DB tables, SharedPreferences/MMKV keys (`API_AND_STORAGE_MAP`),
   - Native `.so` JNI libraries & `System.loadLibrary` calls (`NATIVE_JNI_BRIDGES`).
3. **`03_RESOURCES_VALUES_AND_LAYOUTS.md`**: Contains decoded `res/values/strings.xml`, `colors.xml`, `styles.xml`, and XML layouts (`res/layout/*.xml`).
4. **`04_APP_SOURCE_PART_01.java.txt` .. `04_APP_SOURCE_PART_XX.java.txt`**: **THIS IS THE PRIMARY APPLICATION JAVA SOURCE CODE** (1767 merged classes for `com.kiyo.mobile`, with inner `$` classes merged into their parent file and `R.*` symbols resolved).
5. **`05_R8_PRIORITY_LOGIC_PART_*.java.txt`** *(if present)*: High-signal ProGuard/R8-renamed classes containing API URLs, Retrofit/OkHttp calls, crypto, SQL, SharedPreferences, or Activity/Fragment logic.

*(Note: If you also have access to the full Gradle tree outside this flat pack, the canonical Android Studio project is at `02-decompiled/gradle-scaffold/`, its Java sources are in `02-decompiled/gradle-scaffold/app/src/main/java/`, and quarantined R8 classes are in `02-decompiled/r8-obfuscated-bundles/`.)*

---

## 3. Ground-Truth Code & Layout Inventory (Must Match Your Output)
- **Primary App Java/Kotlin Classes (1767 total, sample)**:
  - `com/arasthel/spannedgridlayoutmanager/a.java`
  - `com/arasthel/spannedgridlayoutmanager/b.java`
  - `com/arasthel/spannedgridlayoutmanager/c.java`
  - `com/arasthel/spannedgridlayoutmanager/d.java`
  - `com/arasthel/spannedgridlayoutmanager/InvalidMaxSpansException.java`
  - `com/arasthel/spannedgridlayoutmanager/InvalidSpanSizeException.java`
  - `com/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager.java`
  - `com/coloros/ocs/base/common/a.java`
  - `com/coloros/ocs/base/common/AuthResult.java`
  - `com/coloros/ocs/base/common/CapabilityInfo.java`
  - `com/coloros/ocs/base/common/Feature.java`
  - `com/coloros/ocs/base/common/Status.java`
  - `com/coloros/ocs/base/internal/safeparcel/a.java`
  - `com/coloros/ocs/base/internal/safeparcel/AbstractSafeParcelable.java`
  - `com/coloros/ocs/base/internal/safeparcel/SafeParcelable.java`
  - `com/getkeepsafe/relinker/MissingLibraryException.java`
  - `com/github/chrisbanes/photoview/PhotoView.java`
  - `com/hi/dhl/binding/a.java`
  - `com/hi/dhl/binding/b.java`
  - `com/hi/dhl/binding/base/a.java`
  - `com/hi/dhl/binding/base/ActivityDelegate.java`
  - `com/hi/dhl/binding/base/FragmentDelegate.java`
  - `com/hi/dhl/binding/c.java`
  - `com/hi/dhl/binding/d.java`
  - `com/hi/dhl/binding/databind/a.java`
  - `com/hi/dhl/binding/databind/b.java`
  - `com/hi/dhl/binding/databind/ViewGroupDataBinding.java`
  - `com/hi/dhl/binding/DataBinderMapperImpl.java`
  - `com/hi/dhl/binding/e.java`
  - `com/hi/dhl/binding/LifecycleObserver.java`
  - `com/hi/dhl/binding/viewbind/a.java`
  - `com/hule/core/billing/manager/BillingManager.java`
  - `com/jph/takephoto/app/TakePhoto.java`
  - `com/jph/takephoto/app/TakePhotoImpl.java`
  - `com/jph/takephoto/app/TakePhotoMvpActivity.java`
  - `com/jph/takephoto/app/TakePhotoMvpFragment.java`
  - `com/jph/takephoto/compress/a.java`
  - `com/jph/takephoto/compress/b.java`
  - `com/jph/takephoto/compress/c.java`
  - `com/jph/takephoto/compress/CompressConfig.java`
  - `com/jph/takephoto/compress/CompressImage.java`
  - `com/jph/takephoto/compress/CompressImageImpl.java`
  - `com/jph/takephoto/compress/CompressImageUtil.java`
  - `com/jph/takephoto/compress/CompressWithLuBan.java`
  - `com/jph/takephoto/model/a.java`
- **High-Signal R8 Logic Classes (87 included)**:
  - `h9/h.java`
  - `n3/u0.java`
  - `w2/n.java`
  - `n3/f0.java`
  - `a/f.java`
  - `n3/p0.java`
  - `v2/z.java`
  - `b3/i.java`
  - `d3/m.java`
  - `v2/h0.java`
  - `n3/i0.java`
  - `v2/f.java`
  - `y2/l.java`
  - `y0/c.java`
  - `y0/i.java`
  - `w5/a.java`
  - `va/a.java`
  - `b3/j.java`
  - `y0/o.java`
  - `d3/h.java`
- **Screen & Component XML Layouts (670 total, sample)**:
  - `res/layout-land/material_clock_period_toggle_land.xml`
  - `res/layout-land/material_timepicker.xml`
  - `res/layout-land/mtrl_picker_header_dialog.xml`
  - `res/layout-ldrtl-v17/material_textinput_timepicker.xml`
  - `res/layout-sw600dp-v13/design_layout_snackbar.xml`
  - `res/layout-sw600dp-v13/mtrl_layout_snackbar.xml`
  - `res/layout-v21/notification_action_tombstone.xml`
  - `res/layout-v21/notification_action.xml`
  - `res/layout-v21/notification_template_custom_big.xml`
  - `res/layout-v21/notification_template_icon_group.xml`
  - `res/layout-v26/abc_screen_toolbar.xml`
  - `res/layout-v26/mtrl_calendar_month.xml`
  - `res/layout-watch-v20/abc_alert_dialog_button_bar_material.xml`
  - `res/layout-watch-v20/abc_alert_dialog_title_material.xml`
  - `res/layout/abc_action_bar_title_item.xml`
  - `res/layout/abc_action_bar_up_container.xml`
  - `res/layout/abc_action_menu_item_layout.xml`
  - `res/layout/abc_action_menu_layout.xml`
  - `res/layout/abc_action_mode_bar.xml`
  - `res/layout/abc_action_mode_close_item_material.xml`
  - `res/layout/abc_activity_chooser_view_list_item.xml`
  - `res/layout/abc_activity_chooser_view.xml`
  - `res/layout/abc_alert_dialog_button_bar_material.xml`
  - `res/layout/abc_alert_dialog_material.xml`
  - `res/layout/abc_alert_dialog_title_material.xml`
  - `res/layout/abc_cascading_menu_item_layout.xml`
  - `res/layout/abc_dialog_title_material.xml`
  - `res/layout/abc_expanded_menu_layout.xml`
  - `res/layout/abc_list_menu_item_checkbox.xml`
  - `res/layout/abc_list_menu_item_icon.xml`
  - `res/layout/abc_list_menu_item_layout.xml`
  - `res/layout/abc_list_menu_item_radio.xml`
  - `res/layout/abc_popup_menu_header_item_layout.xml`
  - `res/layout/abc_popup_menu_item_layout.xml`
  - `res/layout/abc_screen_content_include.xml`
  - `res/layout/abc_screen_simple_overlay_action_mode.xml`
  - `res/layout/abc_screen_simple.xml`
  - `res/layout/abc_screen_toolbar.xml`
  - `res/layout/abc_search_dropdown_item_icons_2line.xml`
  - `res/layout/abc_search_view.xml`
- **Detected Backend / API URLs**:
  - `https://res.kiyolive.com/`
  - `https://facebook.com`
  - `https://.facebook.com`
  - `https://graph.%s`
  - `https://graph-video.%s`
  - `https://kiyo-bd32a-default-rtdb.firebaseio.com`

---

## 4. Strict Anti-Hallucination Rules for the AI
1. **MANDATORY PRE-FLIGHT READ**: Before generating or editing any file, inspect `01_PROJECT_AND_MANIFEST.md`, `02_ARCHITECTURE_API_AND_NAVIGATION.md`, `03_RESOURCES_VALUES_AND_LAYOUTS.md`, and `04_APP_SOURCE_PART_*.java.txt`.
2. **NO INVENTED APPS OR SCREENS**: If the user says "build this app", "rebuild it", or "continue from this code", you MUST build **`com.kiyo.mobile`** starting from `com.kiyo.mobile.ui.launch.activity.SplashActivity` and its real Activities/Fragments/Layouts. Never invent unrelated features, placeholder stores, or generic dashboards that do not exist in `04_APP_SOURCE_PART_*.java.txt`.
3. **PRESERVE REAL NAMES, STRINGS, COLORS & APIs**: Use exact UI labels from `strings.xml`, exact colors from `colors.xml`/layouts, exact navigation transitions from `NAVIGATION_MAP`, and exact endpoint paths / DTO fields from `API_AND_STORAGE_MAP`.
4. **EXPLAIN OR RECONSTRUCT — DO NOT FABRICATE**: Because Dalvik bytecode decompilation recovers method structure and expressions (and R8 may obfuscate some helper names), trace real method bodies in `04_APP_SOURCE_PART_*.java.txt` and `05_R8_PRIORITY_LOGIC_PART_*.java.txt` directly.
5. **VERIFICATION IN YOUR FIRST RESPONSE**: Before writing application code, briefly confirm from the files you read: (a) Package ID `com.kiyo.mobile`, (b) Launcher Activity `com.kiyo.mobile.ui.launch.activity.SplashActivity`, (c) exact real Activities/Layouts you found in `01_`/`03_`/`04_`.

---

## 5. Ready-to-Use Prompt (Copy & Paste into Google AI Studio / AI IDE)
```text
اقرأ أولاً ملف 00_READ_THIS_FIRST_AI_GUIDE.md ثم الملفات 01 إلى 05 بالترتيب.
أنت تعمل على الكود المصدري الفعلي لتطبيق Android (com.kiyo.mobile) الموجود في 04_APP_SOURCE_PART_*.java.txt و05_R8_PRIORITY_LOGIC_PART_*.java.txt مع شاشات 03_RESOURCES_VALUES_AND_LAYOUTS.md ومانيفست 01_PROJECT_AND_MANIFEST.md.
ممنوع تماماً اختراع تطبيق تخيلي أو شاشات غير موجودة في الملفات.
التزم ببناء/تحليل نفس التطبيق بدقة انطلاقاً من شاشة البداية (com.kiyo.mobile.ui.launch.activity.SplashActivity) وبنفس الشاشات والروابط والنصوص والألوان الفعلية المستخرجة.
قبل كتابة أي كود، اذكر لي اسم الحزمة، وشاشة البداية، وأهم 5 كلاسات أو شاشات قرأتها فعلياً من الملفات المرفوعة.
```
