# 00 — دليل الذكاء الاصطناعي الرئيسي (AI Workspace Navigation & Grounding)

> **تنبيه إلزامي لأي نموذج ذكاء اصطناعي يتصفح هذا الأرشيف:**
> هذا المشروع مستخرج من تطبيق Android الحقيقي **`com.kiyo.mobile`** (شاشة البداية: `com.kiyo.mobile.ui.launch.activity.SplashActivity`).
> **لا تخترع مشروعاً جديداً أو شاشات وهمية.** التزم بالكود المصدري والموارد الفعلية في المسارات التالية:

## أين يوجد الكود المصدري وأين يجب أن تعمل؟

1. **لإعادة البناء أو التطوير داخل Google AI Studio / GitHub (الرفع المباشر بدون تخطي ملفات):**
   - استخدم المجلد المسطح: **`04-compact-upload-pack/`** (13 ملف مسطح فقط بدون أي مجلدات فرعية).
   - ابدأ بقراءة **`04-compact-upload-pack/00_READ_THIS_FIRST_AI_GUIDE.md`** ثم `01_` حتى `05_`.

2. **للعمل داخل بيئة Android Studio / Gradle أو وكلاء البرمجة المحليين (Cursor / Claude / Copilot):**
   - جذر مشروع Gradle هو: **`02-decompiled/gradle-scaffold/`** (اقرأ `02-decompiled/gradle-scaffold/AGENTS.md`).
   - الكود المصدري النظيف للتطبيق (1767 ملف مدمج): **`02-decompiled/gradle-scaffold/app/src/main/java/`**
   - الشاشات والموارد والمانيفست: **`02-decompiled/gradle-scaffold/app/src/main/{AndroidManifest.xml,res/}`**
   - كلاسات التعتيم القصيرة R8/ProGuard المعزولة (بدون إغراق المجلدات): **`02-decompiled/r8-obfuscated-bundles/`**

3. **الخرائط المعمارية المختصرة (تقرأها لفهم التطبيق خلال ثوانٍ):**
   - `02-decompiled/NAVIGATION_MAP.md` — كل الشاشات والانتقالات والـ Deep Links.
   - `02-decompiled/API_AND_STORAGE_MAP.md` — روابط الـ API / WebSocket / Retrofit / Room / SharedPreferences.
   - `02-decompiled/PACKAGE_SEPARATION_REPORT.md` — فصل كود التطبيق عن مكتبات SDK.
   - `02-decompiled/NATIVE_JNI_BRIDGES.md` — مكتبات `.so` وواجهات JNI.
   - `03-vulnerabilities-report/VULNERABILITIES_FIX_GUIDE.md` — الثغرات الأمنية وكيفية إصلاحها.
