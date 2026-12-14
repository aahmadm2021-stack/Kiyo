# البرفيسور (Professor) — دليل الثغرات وطرق إغلاقها (JADX Deep Audit)

## 1. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **813** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
<string name="facebook_app_secret">ecd4252c8155cad3a674a31783c93d7c</string>
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 2. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **12** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN EC PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 3. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **13** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 4. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **14** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN RSA PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 5. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **3933** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
private static final String GIFT_CAR_SECRET = "MIIBIjANBgkqhkiG9w0B";
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 6. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-05.java.txt`
- **السطر والموقع**: السطر **1250** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public class HttpsUtils$MyTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 7. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-07.java.txt`
- **السطر والموقع**: السطر **4558** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
socketFactory.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 8. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **3630** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
private static class UnSafeTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 9. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **3641** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
private UnSafeTrustManager() {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 10. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **3660** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
MyTrustManager myTrustManager = trustManagerArrPrepareTrustManager != null ? new MyTrustManager(chooseTrustManager(trustManagerArrPrepareTrustManager)) : new UnSafeTrustManager();
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 11. [حرج] Bypassed TLS Certificate or Hostname Verification in DEX
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX TLS / HostnameVerifier)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler.
- **السطر المصاب**:
```java
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
```
- **كيفية إغلاق الثغرة**: Remove custom TrustAll implementations and call handler.cancel() in onReceivedSslError.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 12. [حرج] Bypassed TLS Certificate or Hostname Verification in DEX
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX TLS / HostnameVerifier)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler.
- **السطر المصاب**:
```java
ALLOW_ALL_HOSTNAME_VERIFIER
```
- **كيفية إغلاق الثغرة**: Remove custom TrustAll implementations and call handler.cancel() in onReceivedSslError.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 13. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/activity/BaseWebViewActivity.java`
- **السطر والموقع**: السطر **581** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webViewO2.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 14. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/activity/BaseWebViewActivity.java`
- **السطر والموقع**: السطر **586** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webViewO2.addJavascriptInterface(V2(), "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 15. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`
- **السطر والموقع**: السطر **226** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 16. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`
- **السطر والموقع**: السطر **237** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.addJavascriptInterface(bVar, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 17. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **244** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 18. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **249** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.addJavascriptInterface(bVar, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 19. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/room/dialog/RoomBannerDialog.java`
- **السطر والموقع**: السطر **271** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 20. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/room/dialog/RoomBannerDialog.java`
- **السطر والموقع**: السطر **274** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
this.e.addJavascriptInterface(new com.kiyo.mobile.ui.web.js.b(this.e, this), "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 21. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/container/CocosWebViewGameDialog.java`
- **السطر والموقع**: السطر **185** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 22. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **3963** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 23. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **3966** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
addJavascriptInterface(this.f, "YouTubePlayerBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 24. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **3967** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
addJavascriptInterface(this.b, "YouTubePlayerCallbacks");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 25. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-14.java.txt`
- **السطر والموقع**: السطر **6583** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 26. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-14.java.txt`
- **السطر والموقع**: السطر **6666** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView.addJavascriptInterface(qVar, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 27. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-14.java.txt`
- **السطر والموقع**: السطر **6667** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView.addJavascriptInterface(qVar, "KiyoLiveAndroid");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 28. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-15.java.txt`
- **السطر والموقع**: السطر **6333** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 29. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-15.java.txt`
- **السطر والموقع**: السطر **6342** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
addJavascriptInterface(new a(this), str);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 30. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s.java.txt`
- **السطر والموقع**: السطر **1799** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
Matcher matcher = patternCompile.matcher(((ZipEntry) enumerationEntries.nextElement()).getName());
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 31. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-11.java.txt`
- **السطر والموقع**: السطر **1359** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name = ((ZipEntry) ref$ObjectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 32. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-11.java.txt`
- **السطر والموقع**: السطر **1361** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name2 = ((ZipEntry) ref$ObjectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 33. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-20.java.txt`
- **السطر والموقع**: السطر **6627** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 34. [عالي] High-Entropy Secret / Token Candidate (Shannon H=4.10)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **5369** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (36 chars, Shannon entropy 4.10 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks2 = onVerificationStateChangedCallbacks;
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 35. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **1482** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
this.c = Runtime.getRuntime().exec(str);
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 36. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **106** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<application android:name="com.kiyo.mobile.KiyoLiveApplication" android:theme="@style/MyMaterialTheme" android:label="@string/app_name" android:icon="@mipmap/ic_launcher" android:allowBackup="true" android:largeHeap="tru
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 37. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/network_security_config.xml`
- **السطر والموقع**: السطر **3** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<base-config cleartextTrafficPermitted="true" />
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 38. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/activity/CommonWebViewActivity.java`
- **السطر والموقع**: السطر **195** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webView.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 39. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`
- **السطر والموقع**: السطر **231** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.e.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 40. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`
- **السطر والموقع**: السطر **233** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.e.getSettings().setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 41. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`
- **السطر والموقع**: السطر **234** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.e.getSettings().setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 42. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/hl/cocos/container/CocosWebViewGameDialog.java`
- **السطر والموقع**: السطر **190** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 43. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s.java.txt`
- **السطر والموقع**: السطر **6585** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return si.a.g(MessageDigest.getInstance("SHA1").digest((str.trim() + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes()));
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 44. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-02.java.txt`
- **السطر والموقع**: السطر **52** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
private final MessageDigest _messagedigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 45. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-13.java.txt`
- **السطر والموقع**: السطر **1025** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 46. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **7425** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 47. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-21.java.txt`
- **السطر والموقع**: السطر **1597** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 48. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-21.java.txt`
- **السطر والموقع**: السطر **1642** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 49. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **1746** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 50. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-23.java.txt`
- **السطر والموقع**: السطر **1616** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 51. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-23.java.txt`
- **السطر والموقع**: السطر **2156** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 52. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-23.java.txt`
- **السطر والموقع**: السطر **4814** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 53. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-23.java.txt`
- **السطر والموقع**: السطر **4976** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 54. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NOPADDING
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 55. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NoPadding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 56. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NoPadding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 57. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/PKCS5Padding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 58. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **198** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.kiyo.mobile.room.gift.activity.SendGiftActivity" android:theme="@style/AppTheme.NoActionBar.Transparent" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHi
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 59. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **210** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.kiyo.mobile.ui.RoomNotificationActivity" android:theme="@style/AppTheme.NoActionBar.Transparent" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHidden|ori
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 60. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **222** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.kiyo.mobile.ui.launch.activity.SplashActivity" android:theme="@style/SplashTheme" android:label="@string/app_name" android:exported="true" android:screenOrientation="portrait">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 61. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **316** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<provider android:name="com.facebook.FacebookContentProvider" android:exported="true" android:authorities="com.facebook.app.FacebookContentProvider588226492866039" />
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 62. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **320** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<service android:name="com.kiyo.mobile.service.DaemonService" android:enabled="true" android:exported="true" android:foregroundServiceType="0x2" />
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 63. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **399** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity" android:theme="@style/AppTheme.NoActionBar.Transparent" android:exported="true" android:launchMode="standard" android:configChanges="ke
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 64. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
SetJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 65. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **22** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 66. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **19** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 67. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **37** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 68. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **19** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 69. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **35** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 70. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **63** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
Key %s from sharedPreferences has type other than String: %s
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 71. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **64** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
Key %s from sharedPreferences has type other than double: %s
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 72. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **65** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
Key %s from sharedPreferences has type other than long: %s
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 73. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **243** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension from lstmsg where unreadnum > 0 AND sessiontype=
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 74. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **77** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM %s where account='%s'
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 75. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **81** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM delete_message_record WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 76. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **82** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM lstmsg where uid = '
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 77. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **89** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM quick_comment where uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 78. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **90** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM roam_msg_has_more where session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 79. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/file_paths.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 80. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/provider_paths.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 81. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/ps_file_paths.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 82. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/ps_file_paths.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 83. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="external_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 84. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **6** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-files-path name="external_files_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 85. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **9** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="root-path" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 86. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **18** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora-rtc-sdk.so]: http://agoratest
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 87. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part2.java.txt`
- **السطر والموقع**: السطر **3070** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 88. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part2.java.txt`
- **السطر والموقع**: السطر **3083** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Random random = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 89. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-z.java.txt`
- **السطر والموقع**: السطر **3060** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 90. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-10.java.txt`
- **السطر والموقع**: السطر **1424** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 91. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-10.java.txt`
- **السطر والموقع**: السطر **1695** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 92. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **7771** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 93. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **8134** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Random random = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 94. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **2763** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 95. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **3158** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
if (jAbs <= TimeUnit.SECONDS.toMillis(new Random().nextInt((i4 - i3) + 1) + i3)) {
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 96. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **13** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://tools.hulekeji.com:30561/domain/get
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 97. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **23** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://10.0.2.2:20005
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 98. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **24** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/global/AllUsers
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 99. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **25** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/global/AuthenticatedUsers
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 100. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **26** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/s3/LogDelivery
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 101. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **27** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://s3.amazonaws.com/doc/2006-03-01/
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 102. [متوسط] Application Backup Enabled (allowBackup)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **106** (<application> / backup rules)
- **التصنيف**: CWE-921 · CVSS 5.5
- **الوصف**: Enables extracting private app data via adb backup or unrestricted cloud backups.
- **السطر المصاب**:
```java
<application android:name="com.kiyo.mobile.KiyoLiveApplication" android:theme="@style/MyMaterialTheme" android:label="@string/app_name" android:icon="@mipmap/ic_launcher" android:allowBackup="true" android:largeHeap="tru
```
- **كيفية إغلاق الثغرة**: Set android:allowBackup="false" and exclude sensitive databases/prefs in dataExtractionRules.
- **مثال الإصلاح الآمن**:
```kotlin
// After:
<application android:allowBackup="false" android:dataExtractionRules="@xml/data_extraction_rules" ... />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/921.html

---

## 103. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 104. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 105. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **15** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 106. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 107. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **19** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 108. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **16** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 109. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **32** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 110. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DESede
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 111. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 112. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 113. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 114. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 115. [منخفض] Native ELF Shared Library Missing Stack Canary (__stack_chk_fail)
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **36** (Native Shared Library (.so))
- **التصنيف**: CWE-120 · CVSS 3.7
- **الوصف**: No __stack_chk_fail protector symbol was found in this native .so library.
- **السطر المصاب**:
```java
ELF_NO_CANARY: lib/arm64-v8a/libndklib-common.so (No __stack_chk_fail stack protector symbol detected)
```
- **كيفية إغلاق الثغرة**: Add -fstack-protector-strong and -D_FORTIFY_SOURCE=2 to C/C++ compiler flags.
- **مثال الإصلاح الآمن**:
```kotlin
target_compile_options(native-lib PRIVATE "-fstack-protector-strong")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/120.html

---

## 116. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **189** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 117. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **119** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 118. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **139** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 119. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **321** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 120. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **311** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 121. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **56** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 122. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **60** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 123. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 124. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 125. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 126. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes2.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 127. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **13** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 128. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **16** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 129. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 130. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 131. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **22** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 132. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **28** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 133. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **981** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 134. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **983** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_crash_reporting_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 135. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-01.java.txt`
- **السطر والموقع**: السطر **3373** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
AnonymousClass1 anonymousClass1 = new AnonymousClass1(new OkHttpClient(), "https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=" + this.$videoId + "&key=AIzaSyC4rhAU4q8o5vsXzluxYpjDNo01kG9XQGc", n
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 136. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/bytecode-summaries/com.kiyo.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **7** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
&key=AIzaSyC4rhAU4q8o5vsXzluxYpjDNo01kG9XQGc
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

