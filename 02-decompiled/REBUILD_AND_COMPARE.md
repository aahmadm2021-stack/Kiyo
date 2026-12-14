# دليل الكود المصدري والموارد وإعادة البناء — البرفيسور (Professor)

- **الحزمة (Package)**: `com.kiyo.mobile`
- **كلاسات التطبيق النظيفة**: 2421 ملف في `gradle-scaffold/app/src/main/java/`
- **كلاسات R8 المعزولة**: 1786 كلاس في 14 حزمة مسطحة داخل `r8-obfuscated-bundles/`
- **مكتبات SDK المتخطاة**: 33202 ملف
- **ملفات Smali**: 0

## المحتويات الرئيسية
- `bytecode-summaries/*.dex.summary.java`: ملخصات البايت-كود الأمنية الكاملة لجميع ملفات DEX.
- `PACKAGE_SEPARATION_REPORT.md`: فصل حزم التطبيق الأساسية عن مكتبات SDK.
- `NAVIGATION_MAP.md`: خريطة الشاشات وإعداداتها الكاملة والتنقل.
- `ROLES_AND_PERSPECTIVES_MAP.md`: خريطة الأدوار وفصل الشارات السبع ومنظور العرض حسب المستخدم.
- `LIVE_VIP_GIFTS_BOMBS_ROOMS_MAP.md`: خريطة الغرف الصوتية والمرئية، الـ VIP، القنابل، متجر الإطارات والدخوليات، والهدايا/SVGA.
- `AUDIO_VOICE_ROOM_BLUEPRINT.md`: المخطط التفصيلي للغرفة الصوتية (الشاشات، مقاعد المايك، الإعدادات، الأيقونات حسب المكان، وملفات XML).
- `UNIFIED_VISUAL_TREES.md`: شجرة الشاشات المرئية المدمجة (`<include>` + عناصر `RecyclerView` + الألوان والـ `shape`).
- `BACKEND_AND_H5_BLUEPRINT.md`: المخطط الشامل للخادم الخلفي (`UriProvider` + `Retrofit` + `DTOs` + `dexlib2 switch` + `WebSocket`) وخريطة صفحات H5 وجسر JavaScript.
- `../05-real-backend-starter/`: نواة خادم خلفي حقيقي (`SQLite + Express + WebSocket + JWT + H5`) مبنية تلقائياً من مسارات ونماذج الـ APK (21 جدول، 184 مسار).
- `NATIVE_JNI_BRIDGES.md`: جرد مكتبات `.so` وروابط JNI.
- `API_AND_STORAGE_MAP.md` & `.json`: نقاط النهاية API / Retrofit ومفاتيح التخزين.
- `../04-compact-upload-pack/`: 14 ملف مسطح جاهز للرفع إلى GitHub أو AI Studio.
