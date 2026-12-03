# هيكل مشروع الكود المصدري الجاهز لـ Android Studio (com.kiyo.mobile)

تم توليد هذه الشجرة بدون تكرار للملفات الثنائية الضخمة لتطابق بنية مشاريع Android Gradle القياسية:

- `settings.gradle.kts` / `build.gradle.kts` / `gradle.properties` / `gradle/libs.versions.toml` / `gradle/wrapper/gradle-wrapper.properties`
- `app/build.gradle.kts` (`minSdk=23`, `targetSdk=33`, `versionCode=1000602`، واكتشاف 25 مكتبة SDK و71 إصدار من `META-INF`)
- `app/proguard-rules.pro`
- `app/src/main/AndroidManifest.xml` (مفكوك نصياً من Binary AXML مع ربط معرفات `@type/name`)
- `app/src/main/java/` (1767 ملف كلاس Java نظيف للتطبيق بعد دمج الكلاسات الداخلية `$` وعزل مجلدات R8 القصيرة)
- `app/src/main/res/` (2618 ملف موارد وXML مفكوك + `values/{strings,colors,dimens,bools,integers,ids,public}.xml`)
- `app/src/main/assets/` (308 ملف أصول مضمّن)
- `app/src/main/jniLibs/` (0 مكتبة أصلية `.so` مضمّنة)
