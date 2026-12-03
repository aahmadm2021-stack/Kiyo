<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 40 40" width="38" height="38" fill="none" role="img" aria-label="APKShield Pro Logo"><style>.as-bg{fill:#1d4ed8;stroke:#1e3a8a}.as-ring{stroke:rgba(255,255,255,.28)}.as-ink{stroke:#ffffff}.as-core{fill:#bae6fd;stroke:#bae6fd}@media(prefers-color-scheme:dark){.as-bg{fill:#0f1b33;stroke:#60a5fa}.as-ring{stroke:rgba(96,165,250,.32)}.as-ink{stroke:#f8fafc}.as-core{fill:#60a5fa;stroke:#60a5fa}}</style><path class="as-bg" d="M20 2.75L34.25 9.1V20.1C34.25 28.95 28.15 35.55 20 37.75C11.85 35.55 5.75 28.95 5.75 20.1V9.1L20 2.75Z" stroke-width="1.9" stroke-linejoin="round"/><path class="as-ring" d="M20 6.5L30.6 11.3V19.9C30.6 26.6 26.1 31.7 20 33.6C13.9 31.7 9.4 26.6 9.4 19.9V11.3L20 6.5Z" stroke-width="1.15" stroke-linejoin="round"/><path class="as-ink" d="M16 16.1L12.1 20L16 23.9M24 16.1L27.9 20L24 23.9" stroke-width="2.25" stroke-linecap="round" stroke-linejoin="round"/><path class="as-core" d="M20 13.1V15.5M20 24.5V26.9" stroke-width="1.9" stroke-linecap="round" fill="none"/><circle class="as-core" cx="20" cy="20" r="2.45" stroke="none"/></svg>

# دليل الثغرات التفصيلي وطرق إغلاقها (بالملف ورقم السطر)
# Detailed Vulnerability & Remediation Guide (By File & Line Number)

| البند / Field | القيمة / Value |
|---|---|
| **الحزمة (Package)** | `com.kiyo.mobile` |
| **تاريخ التقرير (UTC)** | 2026-12-03T07:21:09.397Z |
| **الملفات المفحوصة** | 22 ملف (10 ملف به ثغرات، 12 ملف سليم) |
| **إجمالي الثغرات** | **107** (حرج: 16 · عالي: 15 · متوسط: 62 · منخفض: 14) |
| **النسخة المرجعية للإصلاح** | عدّل الملفات داخل مجلد `02-decompiled/` وقارنها بمجلد `01-original/` ثم أعد البناء |

---

## 1. فهرس الثغرات السريع حسب اسم الملف ورقم السطر

| # | الخطورة | اسم الملف (`02-decompiled/...`) | السطر (Line) | CWE | CVSS | الثغرة |
|---:|---|---|---:|---|---:|---|
| 1 | **Critical** | `resources/res/values/strings.xml` | **467** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 2 | **Critical** | `resources/res/values/strings.xml` | **653** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 3 | **Critical** | `resources/res/values/strings.xml` | **687** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 4 | **Critical** | `resources/res/values/strings.xml` | **895** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 5 | **Critical** | `resources/res/values/strings.xml` | **1454** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 6 | **Critical** | `resources/res/values/strings.xml` | **1574** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 7 | **Critical** | `resources/res/values/strings.xml` | **1580** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 8 | **Critical** | `resources/res/values/strings.xml` | **1752** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 9 | **Critical** | `resources/res/values/strings.xml` | **1792** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 10 | **Critical** | `resources/res/values/strings.xml` | **1793** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 11 | **Critical** | `resources/res/values/strings.xml` | **1946** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 12 | **Critical** | `resources/res/values/strings.xml` | **1961** | CWE-798 | 9.1 | Hardcoded Credential, Private Key, or Secret |
| 13 | **Critical** | `bytecode/classes.dex.summary.java` | **38** | CWE-295 | 9.0 | Bypassed TLS Certificate or Hostname Verification |
| 14 | **Critical** | `bytecode/classes2.dex.summary.java` | **22** | CWE-295 | 9.0 | Bypassed TLS Certificate or Hostname Verification |
| 15 | **Critical** | `bytecode/classes3.dex.summary.java` | **10** | CWE-295 | 9.0 | Bypassed TLS Certificate or Hostname Verification |
| 16 | **Critical** | `bytecode/classes3.dex.summary.java` | **17** | CWE-295 | 9.0 | Bypassed TLS Certificate or Hostname Verification |
| 17 | **High** | `res/xml/network_security_config.xml` | **4** | CWE-319 | 7.5 | Cleartext HTTP Traffic Permitted |
| 18 | **High** | `resources/AndroidManifest.xml` | **152** | CWE-319 | 7.5 | Cleartext HTTP Traffic Permitted |
| 19 | **High** | `bytecode/classes.dex.summary.java` | **9** | CWE-327 | 7.4 | Weak Block / Stream Cipher Literal in DEX Bytecode |
| 20 | **High** | `bytecode/classes.dex.summary.java` | **10** | CWE-327 | 7.4 | Weak Block / Stream Cipher Literal in DEX Bytecode |
| 21 | **High** | `bytecode/classes3.dex.summary.java` | **8** | CWE-327 | 7.4 | Weak Block / Stream Cipher Literal in DEX Bytecode |
| 22 | **High** | `bytecode/classes3.dex.summary.java` | **9** | CWE-327 | 7.4 | Weak Block / Stream Cipher Literal in DEX Bytecode |
| 23 | **High** | `resources/AndroidManifest.xml` | **243** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 24 | **High** | `resources/AndroidManifest.xml` | **253** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 25 | **High** | `resources/AndroidManifest.xml` | **349** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 26 | **High** | `resources/AndroidManifest.xml` | **535** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 27 | **High** | `resources/AndroidManifest.xml` | **551** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 28 | **High** | `resources/AndroidManifest.xml` | **553** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 29 | **High** | `resources/AndroidManifest.xml` | **561** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 30 | **High** | `resources/AndroidManifest.xml` | **567** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 31 | **High** | `resources/AndroidManifest.xml` | **569** | CWE-926 | 7.3 | Exported Android Component Without Access Restriction |
| 32 | **Medium** | `bytecode/classes.dex.summary.java` | **39** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 33 | **Medium** | `bytecode/classes2.dex.summary.java` | **8** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 34 | **Medium** | `bytecode/classes2.dex.summary.java` | **13** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 35 | **Medium** | `bytecode/classes2.dex.summary.java` | **14** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 36 | **Medium** | `bytecode/classes2.dex.summary.java` | **24** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 37 | **Medium** | `bytecode/classes3.dex.summary.java` | **43** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 38 | **Medium** | `bytecode/classes3.dex.summary.java` | **45** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 39 | **Medium** | `bytecode/classes3.dex.summary.java` | **67** | CWE-749 | 6.5 | WebView JavaScript / Bridge API Usage in DEX Bytecode |
| 40 | **Medium** | `bytecode/classes2.dex.summary.java` | **39** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 41 | **Medium** | `bytecode/classes2.dex.summary.java` | **44** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 42 | **Medium** | `bytecode/classes2.dex.summary.java` | **50** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 43 | **Medium** | `bytecode/classes2.dex.summary.java` | **51** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 44 | **Medium** | `bytecode/classes2.dex.summary.java` | **55** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 45 | **Medium** | `bytecode/classes3.dex.summary.java` | **4780** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 46 | **Medium** | `bytecode/classes3.dex.summary.java` | **4781** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 47 | **Medium** | `bytecode/classes3.dex.summary.java` | **4782** | CWE-89 | 6.3 | Potentially Unparameterized SQL Query Prefix in DEX Bytecode |
| 48 | **Medium** | `res/xml/file_paths.xml` | **5** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 49 | **Medium** | `res/xml/provider_paths.xml` | **8** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 50 | **Medium** | `res/xml/ps_file_paths.xml` | **5** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 51 | **Medium** | `res/xml/ps_file_paths.xml` | **7** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 52 | **Medium** | `res/xml/util_code_provider_paths.xml` | **8** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 53 | **Medium** | `res/xml/util_code_provider_paths.xml` | **10** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 54 | **Medium** | `res/xml/util_code_provider_paths.xml` | **16** | CWE-732 | 6.1 | Broad Storage Exposed via FileProvider Configuration |
| 55 | **Medium** | `bytecode/classes.dex.summary.java` | **20** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 56 | **Medium** | `bytecode/classes.dex.summary.java` | **22** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 57 | **Medium** | `bytecode/classes.dex.summary.java` | **23** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 58 | **Medium** | `bytecode/classes.dex.summary.java` | **24** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 59 | **Medium** | `bytecode/classes.dex.summary.java` | **25** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 60 | **Medium** | `bytecode/classes.dex.summary.java` | **26** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 61 | **Medium** | `bytecode/classes.dex.summary.java` | **27** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 62 | **Medium** | `bytecode/classes.dex.summary.java` | **28** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 63 | **Medium** | `bytecode/classes.dex.summary.java` | **29** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 64 | **Medium** | `bytecode/classes.dex.summary.java` | **30** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 65 | **Medium** | `bytecode/classes.dex.summary.java` | **31** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 66 | **Medium** | `bytecode/classes.dex.summary.java` | **32** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 67 | **Medium** | `bytecode/classes.dex.summary.java` | **33** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 68 | **Medium** | `bytecode/classes.dex.summary.java` | **34** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 69 | **Medium** | `bytecode/classes.dex.summary.java` | **35** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 70 | **Medium** | `bytecode/classes.dex.summary.java` | **36** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 71 | **Medium** | `bytecode/classes.dex.summary.java` | **37** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 72 | **Medium** | `bytecode/classes2.dex.summary.java` | **15** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 73 | **Medium** | `bytecode/classes2.dex.summary.java` | **16** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 74 | **Medium** | `bytecode/classes2.dex.summary.java` | **17** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 75 | **Medium** | `bytecode/classes2.dex.summary.java` | **18** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 76 | **Medium** | `bytecode/classes2.dex.summary.java` | **19** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 77 | **Medium** | `bytecode/classes2.dex.summary.java` | **20** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 78 | **Medium** | `bytecode/classes2.dex.summary.java` | **21** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 79 | **Medium** | `bytecode/classes3.dex.summary.java` | **37** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 80 | **Medium** | `bytecode/classes3.dex.summary.java` | **38** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 81 | **Medium** | `bytecode/classes3.dex.summary.java` | **39** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 82 | **Medium** | `bytecode/classes3.dex.summary.java` | **40** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 83 | **Medium** | `bytecode/classes3.dex.summary.java` | **41** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 84 | **Medium** | `bytecode/classes3.dex.summary.java` | **42** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 85 | **Medium** | `bytecode/classes3.dex.summary.java` | **56** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 86 | **Medium** | `bytecode/classes3.dex.summary.java` | **57** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 87 | **Medium** | `bytecode/classes3.dex.summary.java` | **61** | CWE-319 | 5.9 | Unencrypted HTTP Endpoint URL |
| 88 | **Medium** | `resources/AndroidManifest.xml` | **152** | CWE-921 | 5.5 | Application Data Backup Enabled (allowBackup) |
| 89 | **Medium** | `bytecode/classes2.dex.summary.java` | **10** | CWE-327 | 5.3 | Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) |
| 90 | **Medium** | `bytecode/classes2.dex.summary.java` | **23** | CWE-200 | 5.3 | WebView File Access API Referenced in DEX (Verify false Is Enforced) |
| 91 | **Medium** | `bytecode/classes3.dex.summary.java` | **11** | CWE-327 | 5.3 | Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) |
| 92 | **Medium** | `bytecode/classes3.dex.summary.java` | **12** | CWE-327 | 5.3 | Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) |
| 93 | **Medium** | `bytecode/classes3.dex.summary.java` | **65** | CWE-200 | 5.3 | WebView File Access API Referenced in DEX (Verify false Is Enforced) |
| 94 | **Low** | `bytecode/classes3.dex.summary.java` | **18** | CWE-78 | 3.8 | ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input) |
| 95 | **Low** | `bytecode/classes.dex.summary.java` | **180** | CWE-89 | 3.5 | Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) |
| 96 | **Low** | `bytecode/classes2.dex.summary.java` | **253** | CWE-89 | 3.5 | Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) |
| 97 | **Low** | `bytecode/classes3.dex.summary.java` | **345** | CWE-89 | 3.5 | Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) |
| 98 | **Low** | `resources/AndroidManifest.xml` | **66** | CWE-276 | 3.3 | Broad External Storage Permission Requested |
| 99 | **Low** | `resources/AndroidManifest.xml` | **74** | CWE-276 | 3.3 | Broad External Storage Permission Requested |
| 100 | **Low** | `bytecode/classes.dex.summary.java` | **17** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 101 | **Low** | `bytecode/classes.dex.summary.java` | **18** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 102 | **Low** | `bytecode/classes2.dex.summary.java` | **9** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 103 | **Low** | `bytecode/classes2.dex.summary.java` | **11** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 104 | **Low** | `bytecode/classes3.dex.summary.java` | **27** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 105 | **Low** | `bytecode/classes3.dex.summary.java` | **33** | CWE-328 | 3.1 | Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode |
| 106 | **Low** | `resources/res/values/strings.xml` | **774** | CWE-798 | 2.6 | Public Google / Firebase Client API Key Bundled (Verify Restrictions) |
| 107 | **Low** | `resources/res/values/strings.xml` | **776** | CWE-798 | 2.6 | Public Google / Firebase Client API Key Bundled (Verify Restrictions) |

---

## 2. تفاصيل الثغرات وخطوات إغلاق كل ثغرة ملفاً بملف

### 1. الملف: `bytecode/classes3.dex.summary.java`
- **النوع**: `dex-summary` · **عدد الثغرات**: 26 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/bytecode/classes3.dex.summary.java`

#### [1.1] Weak Block / Stream Cipher Literal in DEX Bytecode — (السطر: `8`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **8** — `DEX Cipher Literal`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **7.4**
- **وصف الثغرة**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر / الكود المصاب (Vulnerable Line 8)**:
```text
AES/ECB/NoPadding
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [1.2] Weak Block / Stream Cipher Literal in DEX Bytecode — (السطر: `9`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **9** — `DEX Cipher Literal`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **7.4**
- **وصف الثغرة**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر / الكود المصاب (Vulnerable Line 9)**:
```text
AES/ECB/PKCS5Padding
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [1.3] Bypassed TLS Certificate or Hostname Verification — (السطر: `10`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **10** — `DEX TLS / HostnameVerifier`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-295` | `MASVS-NETWORK` | CVSS 3.1: **9.0**
- **وصف الثغرة**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
- **السطر / الكود المصاب (Vulnerable Line 10)**:
```text
ALLOW_ALL_HOSTNAME_VERIFIER
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — التحقق من شهادات TLS/SSL ومنع تجاوز الثقة)**:
  - *التوصية المختصرة*: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
  1. احذف أي تطبيق لـ X509TrustManager يقبل جميع الشهادات (TrustAll / UnSafeTrustManager) أو HostnameVerifier الذي يعيد true دائماً.
  2. أزل استدعاء handler.proceed() من داخل WebViewClient.onReceivedSslError واستبدله بـ handler.cancel() مع إظهار تنبيه للمستخدم.
  3. اضبط network_security_config.xml للوثوق بشهادات النظام فقط في إصدارات الإنتاج (Release)، واجعل <certificates src="user" /> حصراً داخل <debug-overrides>.
  4. فعّل Certificate Pinning للنطاقات الحساسة عبر OkHttp CertificatePinner أو <pin-set>.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable: accepts any certificate or hostname
val trustAll = object : X509TrustManager {
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {} // empty!
    override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
}
builder.hostnameVerifier { _, _ -> true }

// ✅ Fixed: use platform default TrustManager + CertificatePinner
val pinner = CertificatePinner.Builder()
    .add("api.yourdomain.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
    .build()

val client = OkHttpClient.Builder()
    .certificatePinner(pinner)
    .build()
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/295.html

#### [1.4] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) — (السطر: `11`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **11** — `DEX Cipher String Pool`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **5.3**
- **وصف الثغرة**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
- **السطر / الكود المصاب (Vulnerable Line 11)**:
```text
DES
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [1.5] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) — (السطر: `12`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **12** — `DEX Cipher String Pool`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **5.3**
- **وصف الثغرة**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
- **السطر / الكود المصاب (Vulnerable Line 12)**:
```text
DESede
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [1.6] Bypassed TLS Certificate or Hostname Verification — (السطر: `17`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **17** — `DEX TLS / HostnameVerifier`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-295` | `MASVS-NETWORK` | CVSS 3.1: **9.0**
- **وصف الثغرة**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
- **السطر / الكود المصاب (Vulnerable Line 17)**:
```text
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — التحقق من شهادات TLS/SSL ومنع تجاوز الثقة)**:
  - *التوصية المختصرة*: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
  1. احذف أي تطبيق لـ X509TrustManager يقبل جميع الشهادات (TrustAll / UnSafeTrustManager) أو HostnameVerifier الذي يعيد true دائماً.
  2. أزل استدعاء handler.proceed() من داخل WebViewClient.onReceivedSslError واستبدله بـ handler.cancel() مع إظهار تنبيه للمستخدم.
  3. اضبط network_security_config.xml للوثوق بشهادات النظام فقط في إصدارات الإنتاج (Release)، واجعل <certificates src="user" /> حصراً داخل <debug-overrides>.
  4. فعّل Certificate Pinning للنطاقات الحساسة عبر OkHttp CertificatePinner أو <pin-set>.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable: accepts any certificate or hostname
val trustAll = object : X509TrustManager {
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {} // empty!
    override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
}
builder.hostnameVerifier { _, _ -> true }

// ✅ Fixed: use platform default TrustManager + CertificatePinner
val pinner = CertificatePinner.Builder()
    .add("api.yourdomain.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
    .build()

val client = OkHttpClient.Builder()
    .certificatePinner(pinner)
    .build()
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/295.html

#### [1.7] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input) — (السطر: `18`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **18** — `DEX Bytecode Type Reference`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-78` | `MASVS-CODE` | CVSS 3.1: **3.8**
- **وصف الثغرة**: DEX type pool references java.lang.ProcessBuilder (often used by native/SDK diagnostics such as reading system properties or logcat). Confirm no user input is passed to commands.
- **السطر / الكود المصاب (Vulnerable Line 18)**:
```text
Ljava/lang/ProcessBuilder;
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — منع حقن أوامر نظام التشغيل (Command Injection))**:
  - *التوصية المختصرة*: Audit ProcessBuilder call sites in decompiled classes and ensure fixed argument arrays without shell wrappers.
  1. تجنّب استدعاء Runtime.getRuntime().exec() أو ProcessBuilder تماماً واستبدله بـ Android/Java APIs الأصلية.
  2. إذا كان لا بد من تشغيل أمر ثابت، استخدم مصفوفة معاملات ثابتة دون تمرير مدخلات المستخدم أو استدعاء sh -c.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
Runtime.getRuntime().exec("sh -c ping " + userHost)

// ✅ Fixed: use standard Java InetAddress instead of shell execution
val reachable = InetAddress.getByName(validatedHost).isReachable(3000)
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/78.html

#### [1.8] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `27`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **27** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 27)**:
```text
MD5
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [1.9] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `33`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **33** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 33)**:
```text
SHA-1
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [1.10] Unencrypted HTTP Endpoint URL — (السطر: `37`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **37** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 37)**:
```text
See also http://www.slf4j.org/codes.html#replay
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.11] Unencrypted HTTP Endpoint URL — (السطر: `38`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **38** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 38)**:
```text
See also http://www.slf4j.org/codes.html#substituteLogger
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.12] Unencrypted HTTP Endpoint URL — (السطر: `39`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **39** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 39)**:
```text
See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.13] Unencrypted HTTP Endpoint URL — (السطر: `40`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **40** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 40)**:
```text
See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.14] Unencrypted HTTP Endpoint URL — (السطر: `41`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **41** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 41)**:
```text
See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.15] Unencrypted HTTP Endpoint URL — (السطر: `42`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **42** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 42)**:
```text
See http://www.slf4j.org/codes.html#version_mismatch for further details.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.16] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `43`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **43** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 43)**:
```text
SetJavaScriptEnabled
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [1.17] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `45`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **45** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 45)**:
```text
addJavascriptInterface
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [1.18] Unencrypted HTTP Endpoint URL — (السطر: `56`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **56** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 56)**:
```text
http://47.119.21.191
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.19] Unencrypted HTTP Endpoint URL — (السطر: `57`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **57** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 57)**:
```text
http://beta.games.shijianline.cn:10000
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.20] Unencrypted HTTP Endpoint URL — (السطر: `61`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **61** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 61)**:
```text
org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [1.21] WebView File Access API Referenced in DEX (Verify false Is Enforced) — (السطر: `65`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **65** — `DEX WebSettings Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-200` | `MASVS-PLATFORM` | CVSS 3.1: **5.3**
- **وصف الثغرة**: DEX bytecode references WebSettings file-access methods (which appear for both true and false calls). Verify all WebView instances explicitly pass false.
- **السطر / الكود المصاب (Vulnerable Line 65)**:
```text
setAllowFileAccess
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — منع وصول WebView إلى ملفات الجهاز المحلية (file://))**:
  - *التوصية المختصرة*: Confirm setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false) are set.
  1. اضبط webSettings.setAllowFileAccess(false) وsetAllowContentAccess(false).
  2. اضبط setAllowFileAccessFromFileURLs(false) وsetAllowUniversalAccessFromFileURLs(false).
  3. لتحميل الأصول المحلية الثابتة استخدم androidx.webkit.WebViewAssetLoader.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.allowFileAccess = true
webView.settings.allowUniversalAccessFromFileURLs = true

// ✅ Fixed
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    allowFileAccessFromFileURLs = false
    allowUniversalAccessFromFileURLs = false
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/200.html

#### [1.22] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `67`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **67** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 67)**:
```text
setJavaScriptEnabled
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [1.23] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) — (السطر: `345`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **345** — `DEX SQLite API Symbol`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **3.5**
- **وصف الثغرة**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
- **السطر / الكود المصاب (Vulnerable Line 345)**:
```text
execSQL
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [1.24] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `4780`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **4780** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 4780)**:
```text
%s can not be converted into a Byte.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [1.25] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `4781`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **4781** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 4781)**:
```text
%s can not be converted into a Float.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [1.26] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `4782`)

- **اسم الملف (File)**: `bytecode/classes3.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **4782** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 4782)**:
```text
%s can not be converted into a Short.
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

---

### 2. الملف: `resources/res/values/strings.xml`
- **النوع**: `strings` · **عدد الثغرات**: 14 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/resources/res/values/strings.xml`

#### [2.1] Hardcoded Credential, Private Key, or Secret — (السطر: `467`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **467** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 467)**:
```text
<string name="confirm_password">Enter your password again</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.2] Hardcoded Credential, Private Key, or Secret — (السطر: `653`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **653** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 653)**:
```text
<string name="facebook_app_secret">ecd4252c8155cad3a674a31783c93d7c</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.3] Hardcoded Credential, Private Key, or Secret — (السطر: `687`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **687** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 687)**:
```text
<string name="forget_password">Forget password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.4] Public Google / Firebase Client API Key Bundled (Verify Restrictions) — (السطر: `774`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **774** — `strings.xml / Google Services Client Key`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **2.6**
- **وصف الثغرة**: Google/Firebase client API keys (AIza...) are normally bundled into Android apps via google-services.json and are not private secrets on their own, but unrestricted keys can incur unintended API quota/billing usage.
- **السطر / الكود المصاب (Vulnerable Line 774)**:
```text
<string name="google_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Restrict this key in Google Cloud Console to your exact Android package name and release SHA-1 signing certificate, and scope enabled APIs.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.5] Public Google / Firebase Client API Key Bundled (Verify Restrictions) — (السطر: `776`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **776** — `strings.xml / Google Services Client Key`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **2.6**
- **وصف الثغرة**: Google/Firebase client API keys (AIza...) are normally bundled into Android apps via google-services.json and are not private secrets on their own, but unrestricted keys can incur unintended API quota/billing usage.
- **السطر / الكود المصاب (Vulnerable Line 776)**:
```text
<string name="google_crash_reporting_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Restrict this key in Google Cloud Console to your exact Android package name and release SHA-1 signing certificate, and scope enabled APIs.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.6] Hardcoded Credential, Private Key, or Secret — (السطر: `895`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **895** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 895)**:
```text
<string name="input_password">Please enter password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.7] Hardcoded Credential, Private Key, or Secret — (السطر: `1454`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1454** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1454)**:
```text
<string name="password">Password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.8] Hardcoded Credential, Private Key, or Secret — (السطر: `1574`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1574** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1574)**:
```text
<string name="please_input_room_password">Please input room password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.9] Hardcoded Credential, Private Key, or Secret — (السطر: `1580`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1580** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1580)**:
```text
<string name="please_set_room_password">Please set the room password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.10] Hardcoded Credential, Private Key, or Secret — (السطر: `1752`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1752** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1752)**:
```text
<string name="register_check_password">Please check the password!</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.11] Hardcoded Credential, Private Key, or Secret — (السطر: `1792`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1792** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1792)**:
```text
<string name="reset_login_password">Reset Password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.12] Hardcoded Credential, Private Key, or Secret — (السطر: `1793`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1793** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1793)**:
```text
<string name="reset_password">Reset Password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.13] Hardcoded Credential, Private Key, or Secret — (السطر: `1946`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1946** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1946)**:
```text
<string name="room_password">Room password</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

#### [2.14] Hardcoded Credential, Private Key, or Secret — (السطر: `1961`)

- **اسم الملف (File)**: `resources/res/values/strings.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **1961** — `Config / String / Constant Literal`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-798` | `MASVS-STORAGE` | CVSS 3.1: **9.1**
- **وصف الثغرة**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
- **السطر / الكود المصاب (Vulnerable Line 1961)**:
```text
<string name="room_set_password">Acative aristocrats and gain encryption privileges</string>
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إزالة المفاتيح والأسرار البرمجية المضمّنة (Hardcoded Secrets))**:
  - *التوصية المختصرة*: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
  1. انقل مفاتيح الـ API الخاصة (مثل Secret Keys / DB Passwords / Private Keys) إلى الخادم الخلفي (Backend Proxy) واطلبها عبر جلسة موثقة (OAuth2 / JWT).
  2. قم بتدوير (Revoke & Rotate) أي مفتاح تم كشفه داخل الـ APK فوراً لأنه لم يعد سرياً.
  3. بالنسبة لمفاتيح توقيع التطبيق (storePassword / keyPassword)، اقرأها من متغيرات البيئة في CI/CD ولا تضعها في build.gradle.
  4. للمفاتيح العامة المقيدة مثل Google Maps / Firebase Web API Key، فعّل قيود Package Name + SHA-1 Fingerprint في Google Cloud Console.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
private const val API_SECRET = "sk_live_51N9xSecretValueInApk"

// ✅ Fixed: authenticate user and proxy sensitive calls via your backend
val token = sessionManager.fetchShortLivedToken()
val response = backendApi.callProtectedEndpoint("Bearer $token")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/798.html

---

### 3. الملف: `bytecode/classes.dex.summary.java`
- **النوع**: `dex-summary` · **عدد الثغرات**: 24 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/bytecode/classes.dex.summary.java`

#### [3.1] Weak Block / Stream Cipher Literal in DEX Bytecode — (السطر: `9`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **9** — `DEX Cipher Literal`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **7.4**
- **وصف الثغرة**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر / الكود المصاب (Vulnerable Line 9)**:
```text
AES/ECB/NOPADDING
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [3.2] Weak Block / Stream Cipher Literal in DEX Bytecode — (السطر: `10`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **10** — `DEX Cipher Literal`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **7.4**
- **وصف الثغرة**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر / الكود المصاب (Vulnerable Line 10)**:
```text
AES/ECB/NoPadding
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [3.3] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `17`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **17** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 17)**:
```text
MD5
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [3.4] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `18`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **18** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 18)**:
```text
SHA-1
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [3.5] Unencrypted HTTP Endpoint URL — (السطر: `20`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **20** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 20)**:
```text
http://json-schema.org/draft-04/schema#
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.6] Unencrypted HTTP Endpoint URL — (السطر: `22`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **22** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 22)**:
```text
http://schema.org/ActivateAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.7] Unencrypted HTTP Endpoint URL — (السطر: `23`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **23** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 23)**:
```text
http://schema.org/ActiveActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.8] Unencrypted HTTP Endpoint URL — (السطر: `24`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **24** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 24)**:
```text
http://schema.org/AddAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.9] Unencrypted HTTP Endpoint URL — (السطر: `25`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **25** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 25)**:
```text
http://schema.org/BookmarkAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.10] Unencrypted HTTP Endpoint URL — (السطر: `26`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **26** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 26)**:
```text
http://schema.org/CommunicateAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.11] Unencrypted HTTP Endpoint URL — (السطر: `27`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **27** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 27)**:
```text
http://schema.org/CompletedActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.12] Unencrypted HTTP Endpoint URL — (السطر: `28`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **28** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 28)**:
```text
http://schema.org/FailedActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.13] Unencrypted HTTP Endpoint URL — (السطر: `29`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **29** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 29)**:
```text
http://schema.org/FilmAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.14] Unencrypted HTTP Endpoint URL — (السطر: `30`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **30** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 30)**:
```text
http://schema.org/LikeAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.15] Unencrypted HTTP Endpoint URL — (السطر: `31`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **31** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 31)**:
```text
http://schema.org/ListenAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.16] Unencrypted HTTP Endpoint URL — (السطر: `32`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **32** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 32)**:
```text
http://schema.org/PhotographAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.17] Unencrypted HTTP Endpoint URL — (السطر: `33`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **33** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 33)**:
```text
http://schema.org/ReserveAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.18] Unencrypted HTTP Endpoint URL — (السطر: `34`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **34** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 34)**:
```text
http://schema.org/SearchAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.19] Unencrypted HTTP Endpoint URL — (السطر: `35`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **35** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 35)**:
```text
http://schema.org/ViewAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.20] Unencrypted HTTP Endpoint URL — (السطر: `36`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **36** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 36)**:
```text
http://schema.org/WantAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.21] Unencrypted HTTP Endpoint URL — (السطر: `37`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **37** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 37)**:
```text
http://schema.org/WatchAction
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [3.22] Bypassed TLS Certificate or Hostname Verification — (السطر: `38`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **38** — `DEX TLS / HostnameVerifier`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-295` | `MASVS-NETWORK` | CVSS 3.1: **9.0**
- **وصف الثغرة**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
- **السطر / الكود المصاب (Vulnerable Line 38)**:
```text
onReceivedSslError
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — التحقق من شهادات TLS/SSL ومنع تجاوز الثقة)**:
  - *التوصية المختصرة*: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
  1. احذف أي تطبيق لـ X509TrustManager يقبل جميع الشهادات (TrustAll / UnSafeTrustManager) أو HostnameVerifier الذي يعيد true دائماً.
  2. أزل استدعاء handler.proceed() من داخل WebViewClient.onReceivedSslError واستبدله بـ handler.cancel() مع إظهار تنبيه للمستخدم.
  3. اضبط network_security_config.xml للوثوق بشهادات النظام فقط في إصدارات الإنتاج (Release)، واجعل <certificates src="user" /> حصراً داخل <debug-overrides>.
  4. فعّل Certificate Pinning للنطاقات الحساسة عبر OkHttp CertificatePinner أو <pin-set>.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable: accepts any certificate or hostname
val trustAll = object : X509TrustManager {
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {} // empty!
    override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
}
builder.hostnameVerifier { _, _ -> true }

// ✅ Fixed: use platform default TrustManager + CertificatePinner
val pinner = CertificatePinner.Builder()
    .add("api.yourdomain.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
    .build()

val client = OkHttpClient.Builder()
    .certificatePinner(pinner)
    .build()
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/295.html

#### [3.23] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `39`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **39** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 39)**:
```text
setJavaScriptEnabled
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [3.24] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) — (السطر: `180`)

- **اسم الملف (File)**: `bytecode/classes.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **180** — `DEX SQLite API Symbol`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **3.5**
- **وصف الثغرة**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
- **السطر / الكود المصاب (Vulnerable Line 180)**:
```text
execSQL
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

---

### 4. الملف: `bytecode/classes2.dex.summary.java`
- **النوع**: `dex-summary` · **عدد الثغرات**: 22 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/bytecode/classes2.dex.summary.java`

#### [4.1] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `8`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **8** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 8)**:
```text
AddJavascriptInterface
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [4.2] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `9`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **9** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 9)**:
```text
MD5
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [4.3] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context) — (السطر: `10`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **10** — `DEX Cipher String Pool`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-327` | `MASVS-CRYPTO` | CVSS 3.1: **5.3**
- **وصف الثغرة**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
- **السطر / الكود المصاب (Vulnerable Line 10)**:
```text
RC4
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/327.html

#### [4.4] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode — (السطر: `11`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **11** — `DEX Digest Literal (Verify Context)`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-328` | `MASVS-CRYPTO` | CVSS 3.1: **3.1**
- **وصف الثغرة**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
- **السطر / الكود المصاب (Vulnerable Line 11)**:
```text
SHA-1
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — استبدال خوارزميات التشفير والتجزئة الضعيفة (ECB / DES / RC4 / MD5 / SHA-1))**:
  - *التوصية المختصرة*: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
  1. استبدل AES/ECB أو DES أو RC4 بخوارزمية مصادقة قوية مثل AES/GCM/NoPadding مع متجه عشوائي (IV) بحجم 12 بايت في كل عملية تشفير.
  2. استبدل MD5 وSHA-1 بـ SHA-256 أو SHA-512 لفحص التكامل، وبـ Argon2 أو PBKDF2WithHmacSHA256 لكلمات المرور.
  3. خزّن مفاتيح التشفير داخل AndroidKeyStore ولا تضعها كنص ثابت في الكود.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
val digest = MessageDigest.getInstance("MD5")

// ✅ Fixed
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
cipher.init(Cipher.ENCRYPT_MODE, secretKeyFromAndroidKeyStore, GCMParameterSpec(128, iv))
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/328.html

#### [4.5] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `13`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **13** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 13)**:
```text
SetJavaScriptEnabled
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [4.6] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `14`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **14** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 14)**:
```text
addJavascriptInterface
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [4.7] Unencrypted HTTP Endpoint URL — (السطر: `15`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **15** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 15)**:
```text
http://check-ipv4.netease.im/
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.8] Unencrypted HTTP Endpoint URL — (السطر: `16`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **16** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 16)**:
```text
http://check-ipv6.netease.im/
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.9] Unencrypted HTTP Endpoint URL — (السطر: `17`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **17** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 17)**:
```text
http://schema.org/ActiveActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.10] Unencrypted HTTP Endpoint URL — (السطر: `18`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **18** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 18)**:
```text
http://schema.org/CompletedActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.11] Unencrypted HTTP Endpoint URL — (السطر: `19`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **19** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 19)**:
```text
http://schema.org/FailedActionStatus
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.12] Unencrypted HTTP Endpoint URL — (السطر: `20`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **20** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 20)**:
```text
http://statistic.live.126.net/statics/report/common/form
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.13] Unencrypted HTTP Endpoint URL — (السطر: `21`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **21** — `Network URL`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **5.9**
- **وصف الثغرة**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
- **السطر / الكود المصاب (Vulnerable Line 21)**:
```text
http://wannos.127.net/lbs;http://wannos-hz.127.net/lbs;http://wannos-bj.127.net/lbs;http://wannos-oversea.127.net/lbs;http://223.252.196.38/lbs
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Replace http:// URLs with https:// and enable certificate validation.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [4.14] Bypassed TLS Certificate or Hostname Verification — (السطر: `22`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **22** — `DEX TLS / HostnameVerifier`
- **مستوى الخطورة والتصنيف**: **Critical** | `CWE-295` | `MASVS-NETWORK` | CVSS 3.1: **9.0**
- **وصف الثغرة**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
- **السطر / الكود المصاب (Vulnerable Line 22)**:
```text
onReceivedSslError
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — التحقق من شهادات TLS/SSL ومنع تجاوز الثقة)**:
  - *التوصية المختصرة*: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
  1. احذف أي تطبيق لـ X509TrustManager يقبل جميع الشهادات (TrustAll / UnSafeTrustManager) أو HostnameVerifier الذي يعيد true دائماً.
  2. أزل استدعاء handler.proceed() من داخل WebViewClient.onReceivedSslError واستبدله بـ handler.cancel() مع إظهار تنبيه للمستخدم.
  3. اضبط network_security_config.xml للوثوق بشهادات النظام فقط في إصدارات الإنتاج (Release)، واجعل <certificates src="user" /> حصراً داخل <debug-overrides>.
  4. فعّل Certificate Pinning للنطاقات الحساسة عبر OkHttp CertificatePinner أو <pin-set>.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable: accepts any certificate or hostname
val trustAll = object : X509TrustManager {
    override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {} // empty!
    override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
}
builder.hostnameVerifier { _, _ -> true }

// ✅ Fixed: use platform default TrustManager + CertificatePinner
val pinner = CertificatePinner.Builder()
    .add("api.yourdomain.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=")
    .build()

val client = OkHttpClient.Builder()
    .certificatePinner(pinner)
    .build()
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/295.html

#### [4.15] WebView File Access API Referenced in DEX (Verify false Is Enforced) — (السطر: `23`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **23** — `DEX WebSettings Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-200` | `MASVS-PLATFORM` | CVSS 3.1: **5.3**
- **وصف الثغرة**: DEX bytecode references WebSettings file-access methods (which appear for both true and false calls). Verify all WebView instances explicitly pass false.
- **السطر / الكود المصاب (Vulnerable Line 23)**:
```text
setAllowFileAccess
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — منع وصول WebView إلى ملفات الجهاز المحلية (file://))**:
  - *التوصية المختصرة*: Confirm setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false) are set.
  1. اضبط webSettings.setAllowFileAccess(false) وsetAllowContentAccess(false).
  2. اضبط setAllowFileAccessFromFileURLs(false) وsetAllowUniversalAccessFromFileURLs(false).
  3. لتحميل الأصول المحلية الثابتة استخدم androidx.webkit.WebViewAssetLoader.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.allowFileAccess = true
webView.settings.allowUniversalAccessFromFileURLs = true

// ✅ Fixed
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    allowFileAccessFromFileURLs = false
    allowUniversalAccessFromFileURLs = false
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/200.html

#### [4.16] WebView JavaScript / Bridge API Usage in DEX Bytecode — (السطر: `24`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **24** — `DEX WebView API Symbol`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-749` | `MASVS-PLATFORM` | CVSS 3.1: **6.5**
- **وصف الثغرة**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر / الكود المصاب (Vulnerable Line 24)**:
```text
setJavaScriptEnabled
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تأمين إعدادات WebView وواجهات JavaScriptInterface)**:
  - *التوصية المختصرة*: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
  1. عطّل setJavaScriptEnabled(false) إذا كانت الصفحة لا تحتاج JavaScript.
  2. عند الحاجة لـ JavaScript أو addJavascriptInterface: تحقّق من أن الرابط يبدأ بـ https:// ومن نطاق موثوق داخل shouldOverrideUrlLoading.
  3. استخدم @JavascriptInterface للحد الأدنى من الدوال غير الحساسة فقط وتأكد من minSdk >= 17.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
webView.settings.javaScriptEnabled = true
webView.addJavascriptInterface(NativeBridge(), "AndroidBridge")
webView.loadUrl(untrustedUrl)

// ✅ Fixed: allowlist HTTPS origins and disable risky file access
webView.settings.apply {
    allowFileAccess = false
    allowContentAccess = false
    javaScriptEnabled = true
}
if (Uri.parse(url).let { it.scheme == "https" && it.host == "app.yourdomain.com" }) {
    webView.loadUrl(url)
}
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/749.html

#### [4.17] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `39`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **39** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 39)**:
```text
DELETE FROM delete_message_record WHERE session_id='
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [4.18] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `44`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **44** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 44)**:
```text
DELETE FROM lstmsg where uid = '
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [4.19] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `50`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **50** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 50)**:
```text
DELETE FROM quick_comment where uuid='
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [4.20] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `51`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **51** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 51)**:
```text
DELETE FROM roam_msg_has_more where session_id='
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [4.21] Potentially Unparameterized SQL Query Prefix in DEX Bytecode — (السطر: `55`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **55** — `DEX SQL Literal (Review Parameters)`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **6.3**
- **وصف الثغرة**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
- **السطر / الكود المصاب (Vulnerable Line 55)**:
```text
DELETE FROM super_tuser WHERE tid='
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

#### [4.22] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage) — (السطر: `253`)

- **اسم الملف (File)**: `bytecode/classes2.dex.summary.java`
- **رقم السطر والموقع (Line & Location)**: السطر **253** — `DEX SQLite API Symbol`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-89` | `MASVS-CODE` | CVSS 3.1: **3.5**
- **وصف الثغرة**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
- **السطر / الكود المصاب (Vulnerable Line 253)**:
```text
execSQL
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إغلاق ثغرة حقن SQL عبر الاستعلامات المُعامَلة (Parameterized Queries))**:
  - *التوصية المختصرة*: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
  1. امنع دمج متغيرات المستخدم مباشرة عبر (+) داخل rawQuery أو execSQL.
  2. مرّر القيم عبر معاملات الاستفهام (?) ومصفوفة selectionArgs، أو استخدم Room DAO مع @Query.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```kotlin
// ❌ Vulnerable
val cursor = db.rawQuery("SELECT * FROM users WHERE username = '" + userInput + "'", null)

// ✅ Fixed
val cursor = db.rawQuery("SELECT * FROM users WHERE username = ?", arrayOf(userInput))
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/89.html

---

### 5. الملف: `resources/AndroidManifest.xml`
- **النوع**: `manifest` · **عدد الثغرات**: 13 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/resources/AndroidManifest.xml`

#### [5.1] Broad External Storage Permission Requested — (السطر: `66`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **66** — `<uses-permission>`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-276` | `MASVS-STORAGE` | CVSS 3.1: **3.3**
- **وصف الثغرة**: External storage is shared across apps on older Android versions and can expose stored app data.
- **السطر / الكود المصاب (Vulnerable Line 66)**:
```text
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — الانتقال إلى التخزين المحصور Scoped Storage بدل أذونات التخزين الواسعة)**:
  - *التوصية المختصرة*: Store sensitive data in internal app storage and use Scoped Storage or MediaStore APIs.
  1. احذف أذونات WRITE_EXTERNAL_STORAGE / READ_EXTERNAL_STORAGE (أو قيّدها بـ android:maxSdkVersion="28").
  2. احذف MANAGE_EXTERNAL_STORAGE إذا لم يكن التطبيق مدير ملفات فعلياً، واستخدم Storage Access Framework (OpenDocument / MediaStore).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />

<!-- ✅ Fixed -->
<uses-permission
    android:name="android.permission.WRITE_EXTERNAL_STORAGE"
    android:maxSdkVersion="28" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/276.html

#### [5.2] Broad External Storage Permission Requested — (السطر: `74`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **74** — `<uses-permission>`
- **مستوى الخطورة والتصنيف**: **Low** | `CWE-276` | `MASVS-STORAGE` | CVSS 3.1: **3.3**
- **وصف الثغرة**: External storage is shared across apps on older Android versions and can expose stored app data.
- **السطر / الكود المصاب (Vulnerable Line 74)**:
```text
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — الانتقال إلى التخزين المحصور Scoped Storage بدل أذونات التخزين الواسعة)**:
  - *التوصية المختصرة*: Store sensitive data in internal app storage and use Scoped Storage or MediaStore APIs.
  1. احذف أذونات WRITE_EXTERNAL_STORAGE / READ_EXTERNAL_STORAGE (أو قيّدها بـ android:maxSdkVersion="28").
  2. احذف MANAGE_EXTERNAL_STORAGE إذا لم يكن التطبيق مدير ملفات فعلياً، واستخدم Storage Access Framework (OpenDocument / MediaStore).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />

<!-- ✅ Fixed -->
<uses-permission
    android:name="android.permission.WRITE_EXTERNAL_STORAGE"
    android:maxSdkVersion="28" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/276.html

#### [5.3] Cleartext HTTP Traffic Permitted — (السطر: `152`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **152** — `<application> / network_security_config`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **7.5**
- **وصف الثغرة**: Allowing cleartext traffic exposes sensitive requests, credentials, and tokens to network interception and MitM attacks.
- **السطر / الكود المصاب (Vulnerable Line 152)**:
```text
...actNativeLibs="false" android:fullBackupContent="@xml/appsflyer_backup_rules" android:usesCleartextTraffic="true" android:networkSecurityConfig="@xml/network_security_config" android:appComponentFactory="androidx.core.ap
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false", enforcing HTTPS across all endpoints.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

#### [5.4] Application Data Backup Enabled (allowBackup) — (السطر: `152`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **152** — `<application> / backup rules`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-921` | `MASVS-STORAGE` | CVSS 3.1: **5.5**
- **وصف الثغرة**: android:allowBackup="true" or broad backup <include> rules enable extraction of private app data via adb backup or cloud backups.
- **السطر / الكود المصاب (Vulnerable Line 152)**:
```text
...icon="@mipmap/ic_launcher" android:name="com.kiyo.mobile.KiyoLiveApplication" android:allowBackup="true" android:largeHeap="true" android:supportsRtl="true" android:extractNativeLibs="false" android:fullBackupContent="@x
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — منع النسخ الاحتياطي غير المشفر للبيانات الحساسة (allowBackup))**:
  - *التوصية المختصرة*: Set android:allowBackup="false" and restrict dataExtractionRules / fullBackupContent to exclude sensitive storage.
  1. في AndroidManifest.xml عيّن android:allowBackup="false".
  2. لأندرويد 12+ أضف android:dataExtractionRules="@xml/data_extraction_rules" وandroid:fullBackupContent="@xml/backup_rules" واستبعد sharedpref وdatabase الخاصة بالمفاتيح والجلسات.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:allowBackup="true" ... />

<!-- ✅ Fixed -->
<application
    android:allowBackup="false"
    android:fullBackupContent="false"
    android:dataExtractionRules="@xml/data_extraction_rules" ... />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/921.html

#### [5.5] Exported Android Component Without Access Restriction — (السطر: `243`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **243** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 243)**:
```text
<activity android:theme="@style/AppTheme.NoActionBar.Transparent" android:name="com.kiyo.mobile.ui.RoomNotificationActivity" android:exported="true" android:launchMode="0" android:configChanges="0x4a0">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.6] Exported Android Component Without Access Restriction — (السطر: `253`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **253** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 253)**:
```text
<activity android:theme="@style/SplashTheme" android:label="@string/app_name" android:name="com.kiyo.mobile.ui.launch.activity.SplashActivity" android:exported="true" android:screenOrientation="1">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.7] Exported Android Component Without Access Restriction — (السطر: `349`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **349** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 349)**:
```text
<service android:name="com.kiyo.mobile.service.DaemonService" android:enabled="true" android:exported="true" android:foregroundServiceType="0xc0">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.8] Exported Android Component Without Access Restriction — (السطر: `535`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **535** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 535)**:
```text
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedActivityHMS" android:exported="true" android:noHistory="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.9] Exported Android Component Without Access Restriction — (السطر: `551`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **551** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 551)**:
```text
<receiver android:name="com.onesignal.NotificationDismissReceiver" android:exported="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.10] Exported Android Component Without Access Restriction — (السطر: `553`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **553** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 553)**:
```text
<receiver android:name="com.onesignal.BootUpReceiver" android:exported="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.11] Exported Android Component Without Access Restriction — (السطر: `561`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **561** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 561)**:
```text
<receiver android:name="com.onesignal.UpgradeReceiver" android:exported="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.12] Exported Android Component Without Access Restriction — (السطر: `567`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **567** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 567)**:
```text
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiver" android:exported="true" android:taskAffinity="" android:excludeFromRecents="true" android:noHistory="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

#### [5.13] Exported Android Component Without Access Restriction — (السطر: `569`)

- **اسم الملف (File)**: `resources/AndroidManifest.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **569** — `Exported Component`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-926` | `MASVS-PLATFORM` | CVSS 3.1: **7.3**
- **وصف الثغرة**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
- **السطر / الكود المصاب (Vulnerable Line 569)**:
```text
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiverAndroid22AndOlder" android:exported="true" android:excludeFromRecents="true" android:noHistory="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — حماية المكوّنات المصدّرة (Activity / Service / Receiver / Provider))**:
  - *التوصية المختصرة*: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
  1. افحص المكوّن المذكور في AndroidManifest.xml؛ إذا لم يكن مطلوباً استدعاؤه من تطبيقات أخرى، عيّن android:exported="false".
  2. إذا كان لا بد من تصديره (مثل Activity رئيسية أو Deep Link)، قيّد الوصول إليه بصلاحية signature عبر android:permission.
  3. لـ ContentProvider: أضف android:exported="false" أو استخدم android:grantUriPermissions مع مسارات محددة وفحص التحقق من المُتصل (getCallingPackage).
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable: any installed app can launch or bind -->
<service android:name=".InternalSyncService" android:exported="true" />

<!-- ✅ Fixed: internal only OR signature-protected -->
<service android:name=".InternalSyncService" android:exported="false" />
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/926.html

---

### 6. الملف: `res/xml/util_code_provider_paths.xml`
- **النوع**: `xml` · **عدد الثغرات**: 3 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/res/xml/util_code_provider_paths.xml`

#### [6.1] Broad Storage Exposed via FileProvider Configuration — (السطر: `8`)

- **اسم الملف (File)**: `res/xml/util_code_provider_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **8** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 8)**:
```text
<external-path name="external_path" path=".">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

#### [6.2] Broad Storage Exposed via FileProvider Configuration — (السطر: `10`)

- **اسم الملف (File)**: `res/xml/util_code_provider_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **10** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 10)**:
```text
<external-files-path name="external_files_path" path=".">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

#### [6.3] Broad Storage Exposed via FileProvider Configuration — (السطر: `16`)

- **اسم الملف (File)**: `res/xml/util_code_provider_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **16** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 16)**:
```text
<root-path name="root-path" path="">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

---

### 7. الملف: `res/xml/ps_file_paths.xml`
- **النوع**: `xml` · **عدد الثغرات**: 2 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/res/xml/ps_file_paths.xml`

#### [7.1] Broad Storage Exposed via FileProvider Configuration — (السطر: `5`)

- **اسم الملف (File)**: `res/xml/ps_file_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **5** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 5)**:
```text
<external-path name="camera_photos" path="">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

#### [7.2] Broad Storage Exposed via FileProvider Configuration — (السطر: `7`)

- **اسم الملف (File)**: `res/xml/ps_file_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **7** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 7)**:
```text
<root-path name="camera_photos" path="">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

---

### 8. الملف: `res/xml/network_security_config.xml`
- **النوع**: `xml` · **عدد الثغرات**: 1 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/res/xml/network_security_config.xml`

#### [8.1] Cleartext HTTP Traffic Permitted — (السطر: `4`)

- **اسم الملف (File)**: `res/xml/network_security_config.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **4** — `<application> / network_security_config`
- **مستوى الخطورة والتصنيف**: **High** | `CWE-319` | `MASVS-NETWORK` | CVSS 3.1: **7.5**
- **وصف الثغرة**: Allowing cleartext traffic exposes sensitive requests, credentials, and tokens to network interception and MitM attacks.
- **السطر / الكود المصاب (Vulnerable Line 4)**:
```text
<base-config cleartextTrafficPermitted="true">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — إلغاء الاتصال غير المشفر HTTP وتفعيل HTTPS الإجباري)**:
  - *التوصية المختصرة*: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false", enforcing HTTPS across all endpoints.
  1. عدّل جميع الروابط في الكود وملفات الإعدادات من http:// إلى https://.
  2. في AndroidManifest.xml اجعل android:usesCleartextTraffic="false".
  3. في res/xml/network_security_config.xml اضبط <base-config cleartextTrafficPermitted="false" /> دون استثناءات لنطاقات الإنتاج.
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable -->
<application android:usesCleartextTraffic="true" ...>
<!-- Endpoint: http://api.example.com/v1/login -->

<!-- ✅ Fixed: AndroidManifest.xml -->
<application
    android:usesCleartextTraffic="false"
    android:networkSecurityConfig="@xml/network_security_config" ...>

<!-- res/xml/network_security_config.xml -->
<network-security-config>
    <base-config cleartextTrafficPermitted="false" />
</network-security-config>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/319.html

---

### 9. الملف: `res/xml/file_paths.xml`
- **النوع**: `xml` · **عدد الثغرات**: 1 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/res/xml/file_paths.xml`

#### [9.1] Broad Storage Exposed via FileProvider Configuration — (السطر: `5`)

- **اسم الملف (File)**: `res/xml/file_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **5** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 5)**:
```text
<root-path name="camera_photos" path="">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

---

### 10. الملف: `res/xml/provider_paths.xml`
- **النوع**: `xml` · **عدد الثغرات**: 1 · **المسار المقابل للمقارنة**: `01-original/contents/...` و `02-decompiled/res/xml/provider_paths.xml`

#### [10.1] Broad Storage Exposed via FileProvider Configuration — (السطر: `8`)

- **اسم الملف (File)**: `res/xml/provider_paths.xml`
- **رقم السطر والموقع (Line & Location)**: السطر **8** — `file_paths.xml / FileProvider Paths`
- **مستوى الخطورة والتصنيف**: **Medium** | `CWE-732` | `MASVS-STORAGE` | CVSS 3.1: **6.1**
- **وصف الثغرة**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
- **السطر / الكود المصاب (Vulnerable Line 8)**:
```text
<root-path name="camera_photos" path="">
```
- **كيف تغلق هذه الثغرة (How to Close / Fix — تقييد صلاحيات الملفات ومسارات FileProvider)**:
  - *التوصية المختصرة*: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
  1. استبدل MODE_WORLD_READABLE وMODE_WORLD_WRITEABLE بـ Context.MODE_PRIVATE في جميع عمليات فتح الملفات وSharedPreferences.
  2. في file_paths.xml احذف <root-path> و<external-path path="."> واستخدم فقط <files-path name="shared" path="exports/" /> أو <cache-path>.
  3. اربط الـ FileProvider بـ android:exported="false" وandroid:grantUriPermissions="true".
- **مثال عملي للإغلاق (Before ❌ / After ✅)**:
```xml
<!-- ❌ Vulnerable file_paths.xml -->
<paths>
    <root-path name="all_files" path="." />
</paths>

<!-- ✅ Fixed file_paths.xml -->
<paths>
    <files-path name="shared_docs" path="shared_docs/" />
</paths>
```
- **المرجع الرسمي**: https://cwe.mitre.org/data/definitions/732.html

---
