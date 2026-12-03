# دليل الكود المصدري والموارد وإعادة البناء (Source, Resources & Rebuild Guide)

- **الحزمة (Package)**: `com.kiyo.mobile`
- **وضع التصدير**: `Balanced (Clean Merged App + Flat R8 Bundles + Compact Upload Pack)`
- **إجمالي عناصر الحزمة المفهرسة**: 3656 (راجع `01-original/ARCHIVE_INVENTORY.json`)
- **ملفات XML المفكوكة من الصيغة الثنائية**: 1390
- **ملفات DEX المحللة**: 3 (1767 ملف كلاس نظيف للتطبيق في `gradle-scaffold/app/src/main/java/`، وتم دمج 1807 كلاس داخلي `$`، وعزل 1623 كلاس R8 مشفر في 14 حزم مسطحة داخل `02-decompiled/r8-obfuscated-bundles/`)

---

## حل حدود الرفع إلى GitHub و Google AI Studio (`04-compact-upload-pack/`)
تم تجميع كامل المشروع (Gradle + Manifest + الموارد + الشاشات + كود التطبيق + أهم كلاسات R8) في **13 ملفاً مسطحاً فقط بدون أي مجلدات فرعية** داخل:
- `04-compact-upload-pack/`

اسحب ملفات هذا المجلد مباشرةً إلى **Google AI Studio** أو ارفعها إلى **GitHub** دون أن يتم تخطي أي ملف بسبب كثرة المجلدات أو عدد الملفات.

---

## التقارير المعمارية المولدة تلقائياً في `02-decompiled/`
- `r8-obfuscated-bundles/`: 14 ملف مسطح يحتوي على كلاسات التعتيم القصيرة (`a/`, `zb/`, ...) مع الحفاظ على نظافة `gradle-scaffold/app/src/main/java/`.
- `PACKAGE_SEPARATION_REPORT.md`: فصل حزم التطبيق الأساسية عن مكتبات الـ SDK الخارجية وإصدارات `META-INF`.
- `NAVIGATION_MAP.md`: خريطة الشاشات (Activities / Services / Receivers / Providers / Deep Links / Fragments / `Intent`).
- `NATIVE_JNI_BRIDGES.md`: جرد مكتبات `lib/<abi>/*.so` ودوال `native` و`System.loadLibrary`.
- `API_AND_STORAGE_MAP.md` & `API_AND_STORAGE_MAP.json`: روابط الـ API / WebSocket وواجهات Retrofit والـ DTOs وجداول Room ومفاتيح SharedPreferences/MMKV.

---

## البناء والتشغيل عبر Gradle
```bash
cd 02-decompiled/gradle-scaffold
./gradlew assembleRelease
```
