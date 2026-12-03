# حزمة التحليل وإعادة البناء ومعالجة الثغرات — com.kiyo.mobile

- **وضع التصدير**: `balanced` (ضغط DEFLATE level 6)
- **ملفات Java المستخرجة للتطبيق**: 1767
- **موارد XML المفككة**: 1390
- **ملفات DEX المحللة**: 3
- **الثغرات المرصودة**: 107

تحتوي هذه الحزمة على 5 أقسام منظمة بدون تكرار أو تضخم مجلدات (ابدأ بقراءة `00_AI_INSTRUCTIONS.md`):

1. **`00_AI_INSTRUCTIONS.md` (ملف التوجيه الإلزامي للذكاء الاصطناعي)**
   - يوضح لأي أداة ذكاء اصطناعي أين يوجد الكود المصدري الفعلي، وشاشة البداية، ونوع البنية، ويمنعها من اختراع تطبيقات مختلفة أو تجاهل ملفات الكود.

2. **`01-original/`**
   - `ARCHIVE_INVENTORY.json`: فهرس كامل لكل محتويات الحزمة الأصلية والمكتبات الأصلية (`.so`) وحالة كل عنصر.
   - تم تخطي تخزين الثنائيات الثقيلة المكررة للحفاظ على حجم أرشيف منطقي.

3. **`02-decompiled/`**
   - `gradle-scaffold/AGENTS.md`: دليل العمل المباشر لمشروع Android Studio / Gradle.
   - `gradle-scaffold/app/src/main/`: مشروع Android Studio / Gradle نظيف يحتوي على `AndroidManifest.xml` النصي المفكوك، و`res/` (ملفات XML و`values/{strings,colors,dimens,bools,integers,ids,public}.xml`)، و`gradle/libs.versions.toml`، و`java/` (كود التطبيق النظيف بعد دمج الكلاسات الداخلية `$` وعزل مجلدات R8 القصيرة).
   - `r8-obfuscated-bundles/`: حزم مسطحة (`<= 16` ملف) تجمع مئات مجلدات R8/ProGuard القصيرة (`zb/`, `za/`, `a/`...) بدلاً من 365+ مجلداً متداخلاً.
   - `PACKAGE_SEPARATION_REPORT.md`: فصل حزم التطبيق الأساسية عن مكتبات الـ SDK الخارجية مع إصدارات `META-INF`.
   - `NAVIGATION_MAP.md`: خريطة الشاشات (Activities / Services / Receivers / Deep Links / Fragments / `Intent`).
   - `NATIVE_JNI_BRIDGES.md`: جرد مكتبات `lib/<abi>/*.so` وواجهات `native` و`System.loadLibrary`.
   - `API_AND_STORAGE_MAP.md` & `.json`: روابط API/WebSocket، واجهات Retrofit، نماذج DTO، جداول Room، ومفاتيح SharedPreferences/MMKV.
   - `bytecode-summaries/`: ملخصات DEX المركّزة لأغراض البحث والفحص الأمني.
   - `REBUILD_AND_COMPARE.md`: أوامر إعادة البناء والمراجعة.
   - ملاحظات استخراج إن وجدت: لا توجد أخطاء.

4. **`03-ai-studio-pack/` (ملخص الشاشات السريع لـ Google AI Studio)**
   - `AI_STUDIO_PROMPT.md`: ملف واحد مضغوط يلخّص الشاشات، الألوان، الملاحة، والنصوص + تعليمات البناء الصارمة من الكود الفعلي.
   - `UI_LAYOUTS_DIGEST.md`: ملخص هيكلي لملفات `res/layout/*.xml`.

5. **`04-compact-upload-pack/` (الحل الجذري لحدود الرفع على GitHub و Google AI Studio)**
   - يبدأ بملف **`00_READ_THIS_FIRST_AI_GUIDE.md`** (خريطة الملفات، اسم الحزمة، شاشة البداية، قائمة الكلاسات الفعلية، وقواعد منع الهلوسة + Prompt جاهز للنسخ).
   - مجلد **مسطح بالكامل (بدون أي مجلدات فرعية، وعدد ملفات قليل جداً ~5–14 ملفاً)** يضم ملفات Gradle + Manifest + الخرائط المعمارية + الموارد والشاشات + كود التطبيق المدمج + أهم منطق R8.

6. **`03-vulnerabilities-report/`**
   - `VULNERABILITIES_FIX_GUIDE.md`: الدليل الشامل للثغرات مرتباً بالملف ورقم السطر وأمثلة الإصلاح Before / After.
   - `index.html`: تقرير الأمان التفاعلي القابل للطباعة والتصفح على الجوال وسطح المكتب.
   - `security-report.md`: ملخص الفحص التنفيذي.
   - `vulnerabilities.json`: بيانات الثغرات المهيكلة.
