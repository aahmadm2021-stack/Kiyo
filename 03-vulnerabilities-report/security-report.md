<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 40 40" width="38" height="38" fill="none" role="img" aria-label="APKShield Pro Logo"><style>.as-bg{fill:#1d4ed8;stroke:#1e3a8a}.as-ring{stroke:rgba(255,255,255,.28)}.as-ink{stroke:#ffffff}.as-core{fill:#bae6fd;stroke:#bae6fd}@media(prefers-color-scheme:dark){.as-bg{fill:#0f1b33;stroke:#60a5fa}.as-ring{stroke:rgba(96,165,250,.32)}.as-ink{stroke:#f8fafc}.as-core{fill:#60a5fa;stroke:#60a5fa}}</style><path class="as-bg" d="M20 2.75L34.25 9.1V20.1C34.25 28.95 28.15 35.55 20 37.75C11.85 35.55 5.75 28.95 5.75 20.1V9.1L20 2.75Z" stroke-width="1.9" stroke-linejoin="round"/><path class="as-ring" d="M20 6.5L30.6 11.3V19.9C30.6 26.6 26.1 31.7 20 33.6C13.9 31.7 9.4 26.6 9.4 19.9V11.3L20 6.5Z" stroke-width="1.15" stroke-linejoin="round"/><path class="as-ink" d="M16 16.1L12.1 20L16 23.9M24 16.1L27.9 20L24 23.9" stroke-width="2.25" stroke-linecap="round" stroke-linejoin="round"/><path class="as-core" d="M20 13.1V15.5M20 24.5V26.9" stroke-width="1.9" stroke-linecap="round" fill="none"/><circle class="as-core" cx="20" cy="20" r="2.45" stroke="none"/></svg>

# Android Application Security Audit Report

| Field | Value |
|---|---|
| **Target Package** | `com.kiyo.mobile` |
| **Scan Engine** | Local On-Device Static Engine |
| **Generated (UTC)** | 2026-12-03T07:16:24.553Z |
| **Security Score** | **8/100 (Grade F — CRITICAL RISK)** |
| **Files Audited** | 22 (10 vulnerable, 12 clean) |
| **Findings Breakdown** | **107 Total** — Critical: 16 · High: 15 · Medium: 62 · Low: 14 |

---
# Security Scan Report: bytecode/classes3.dex.summary.java

**File Type**: dex-summary  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 26 potential security issue(s) via local on-device static analysis.

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 37)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See also http://www.slf4j.org/codes.html#replay
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 38)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See also http://www.slf4j.org/codes.html#substituteLogger
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 39)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 40)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 41)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 42)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
See http://www.slf4j.org/codes.html#version_mismatch for further details.
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 56)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://47.119.21.191
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 57)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://beta.games.shijianline.cn:10000
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 61)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 4780)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
%s can not be converted into a Byte.
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 4781)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
%s can not be converted into a Float.
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 4782)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
%s can not be converted into a Short.
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
**Severity**: Low
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 3.5
**Location**: DEX SQLite API Symbol (Line 345)
**Description**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
**Code Example**:
```java
execSQL
```
**Recommendation**: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Weak Block / Stream Cipher Literal in DEX Bytecode
**Severity**: High
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 7.4
**Location**: DEX Cipher Literal (Line 8)
**Description**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
**Code Example**:
```java
AES/ECB/NoPadding
```
**Recommendation**: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Weak Block / Stream Cipher Literal in DEX Bytecode
**Severity**: High
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 7.4
**Location**: DEX Cipher Literal (Line 9)
**Description**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
**Code Example**:
```java
AES/ECB/PKCS5Padding
```
**Recommendation**: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
**Severity**: Medium
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 5.3
**Location**: DEX Cipher String Pool (Line 11)
**Description**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
**Code Example**:
```java
DES
```
**Recommendation**: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
**Severity**: Medium
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 5.3
**Location**: DEX Cipher String Pool (Line 12)
**Description**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
**Code Example**:
```java
DESede
```
**Recommendation**: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 27)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
MD5
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 33)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
SHA-1
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 43)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
SetJavaScriptEnabled
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 45)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
addJavascriptInterface
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 67)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
setJavaScriptEnabled
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView File Access API Referenced in DEX (Verify false Is Enforced)
**Severity**: Medium
**CWE ID**: CWE-200
**CVSS 3.1 Score**: 5.3
**Location**: DEX WebSettings Symbol (Line 65)
**Description**: DEX bytecode references WebSettings file-access methods (which appear for both true and false calls). Verify all WebView instances explicitly pass false.
**Code Example**:
```java
setAllowFileAccess
```
**Recommendation**: Confirm setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false) are set.
**References**: https://cwe.mitre.org/data/definitions/200.html

---

## Vulnerability: Bypassed TLS Certificate or Hostname Verification
**Severity**: Critical
**CWE ID**: CWE-295
**CVSS 3.1 Score**: 9.0
**Location**: DEX TLS / HostnameVerifier (Line 10)
**Description**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
**Code Example**:
```java
ALLOW_ALL_HOSTNAME_VERIFIER
```
**Recommendation**: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
**References**: https://cwe.mitre.org/data/definitions/295.html

---

## Vulnerability: Bypassed TLS Certificate or Hostname Verification
**Severity**: Critical
**CWE ID**: CWE-295
**CVSS 3.1 Score**: 9.0
**Location**: DEX TLS / HostnameVerifier (Line 17)
**Description**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
**Code Example**:
```java
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
```
**Recommendation**: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
**References**: https://cwe.mitre.org/data/definitions/295.html

---

## Vulnerability: ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
**Severity**: Low
**CWE ID**: CWE-78
**CVSS 3.1 Score**: 3.8
**Location**: DEX Bytecode Type Reference (Line 18)
**Description**: DEX type pool references java.lang.ProcessBuilder (often used by native/SDK diagnostics such as reading system properties or logcat). Confirm no user input is passed to commands.
**Code Example**:
```java
Ljava/lang/ProcessBuilder;
```
**Recommendation**: Audit ProcessBuilder call sites in decompiled classes and ensure fixed argument arrays without shell wrappers.
**References**: https://cwe.mitre.org/data/definitions/78.html

---


# Security Scan Report: resources/res/values/strings.xml

**File Type**: strings  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 14 potential security issue(s) via local on-device static analysis.

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 467)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="confirm_password">Enter your password again</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 653)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="facebook_app_secret">ecd4252c8155cad3a674a31783c93d7c</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 687)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="forget_password">Forget password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 895)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="input_password">Please enter password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1454)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="password">Password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1574)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="please_input_room_password">Please input room password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1580)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="please_set_room_password">Please set the room password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1752)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="register_check_password">Please check the password!</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1792)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="reset_login_password">Reset Password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1793)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="reset_password">Reset Password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1946)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="room_password">Room password</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Hardcoded Credential, Private Key, or Secret
**Severity**: Critical
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 9.1
**Location**: Config / String / Constant Literal (Line 1961)
**Description**: Hardcoded secrets, signing passwords, or private API keys embedded in manifests, configs, resources, or bytecode can be extracted trivially via decompilation.
**Code Example**:
```java
<string name="room_set_password">Acative aristocrats and gain encryption privileges</string>
```
**Recommendation**: Remove hardcoded secrets from source/configs/resources; load signing secrets via CI env vars and store runtime secrets via Android Keystore / backend.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Public Google / Firebase Client API Key Bundled (Verify Restrictions)
**Severity**: Low
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 2.6
**Location**: strings.xml / Google Services Client Key (Line 774)
**Description**: Google/Firebase client API keys (AIza...) are normally bundled into Android apps via google-services.json and are not private secrets on their own, but unrestricted keys can incur unintended API quota/billing usage.
**Code Example**:
```java
<string name="google_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
**Recommendation**: Restrict this key in Google Cloud Console to your exact Android package name and release SHA-1 signing certificate, and scope enabled APIs.
**References**: https://cwe.mitre.org/data/definitions/798.html

---

## Vulnerability: Public Google / Firebase Client API Key Bundled (Verify Restrictions)
**Severity**: Low
**CWE ID**: CWE-798
**CVSS 3.1 Score**: 2.6
**Location**: strings.xml / Google Services Client Key (Line 776)
**Description**: Google/Firebase client API keys (AIza...) are normally bundled into Android apps via google-services.json and are not private secrets on their own, but unrestricted keys can incur unintended API quota/billing usage.
**Code Example**:
```java
<string name="google_crash_reporting_api_key">AIzaSyCblgzQXJ_lev5wjnahjZ0J7IztKfAinXU</string>
```
**Recommendation**: Restrict this key in Google Cloud Console to your exact Android package name and release SHA-1 signing certificate, and scope enabled APIs.
**References**: https://cwe.mitre.org/data/definitions/798.html

---


# Security Scan Report: bytecode/classes.dex.summary.java

**File Type**: dex-summary  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 24 potential security issue(s) via local on-device static analysis.

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 20)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://json-schema.org/draft-04/schema#
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 22)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ActivateAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 23)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ActiveActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 24)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/AddAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 25)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/BookmarkAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 26)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/CommunicateAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 27)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/CompletedActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 28)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/FailedActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 29)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/FilmAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 30)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/LikeAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 31)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ListenAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 32)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/PhotographAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 33)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ReserveAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 34)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/SearchAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 35)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ViewAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 36)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/WantAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 37)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/WatchAction
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
**Severity**: Low
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 3.5
**Location**: DEX SQLite API Symbol (Line 180)
**Description**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
**Code Example**:
```java
execSQL
```
**Recommendation**: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Weak Block / Stream Cipher Literal in DEX Bytecode
**Severity**: High
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 7.4
**Location**: DEX Cipher Literal (Line 9)
**Description**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
**Code Example**:
```java
AES/ECB/NOPADDING
```
**Recommendation**: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Weak Block / Stream Cipher Literal in DEX Bytecode
**Severity**: High
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 7.4
**Location**: DEX Cipher Literal (Line 10)
**Description**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
**Code Example**:
```java
AES/ECB/NoPadding
```
**Recommendation**: Replace ECB mode with AES/GCM/NoPadding using a unique random 12-byte IV.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 17)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
MD5
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 18)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
SHA-1
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 39)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
setJavaScriptEnabled
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: Bypassed TLS Certificate or Hostname Verification
**Severity**: Critical
**CWE ID**: CWE-295
**CVSS 3.1 Score**: 9.0
**Location**: DEX TLS / HostnameVerifier (Line 38)
**Description**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
**Code Example**:
```java
onReceivedSslError
```
**Recommendation**: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
**References**: https://cwe.mitre.org/data/definitions/295.html

---


# Security Scan Report: bytecode/classes2.dex.summary.java

**File Type**: dex-summary  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 22 potential security issue(s) via local on-device static analysis.

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 15)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://check-ipv4.netease.im/
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 16)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://check-ipv6.netease.im/
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 17)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/ActiveActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 18)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/CompletedActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 19)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://schema.org/FailedActionStatus
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 20)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://statistic.live.126.net/statics/report/common/form
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Unencrypted HTTP Endpoint URL
**Severity**: Medium
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 5.9
**Location**: Network URL (Line 21)
**Description**: Communicating over plain HTTP instead of HTTPS leaks payloads and allows active tampering on untrusted networks.
**Code Example**:
```java
http://wannos.127.net/lbs;http://wannos-hz.127.net/lbs;http://wannos-bj.127.net/lbs;http://wannos-oversea.127.net/lbs;http://223.252.196.38/lbs
```
**Recommendation**: Replace http:// URLs with https:// and enable certificate validation.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 39)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
DELETE FROM delete_message_record WHERE session_id='
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 44)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
DELETE FROM lstmsg where uid = '
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 50)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
DELETE FROM quick_comment where uuid='
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 51)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
DELETE FROM roam_msg_has_more where session_id='
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Potentially Unparameterized SQL Query Prefix in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 6.3
**Location**: DEX SQL Literal (Review Parameters) (Line 55)
**Description**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal, which may indicate string concatenation rather than bound parameters (?).
**Code Example**:
```java
DELETE FROM super_tuser WHERE tid='
```
**Recommendation**: Audit this SQL builder call site in decompiled sources and replace concatenation with selectionArgs (?) placeholders or Room @Query.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
**Severity**: Low
**CWE ID**: CWE-89
**CVSS 3.1 Score**: 3.5
**Location**: DEX SQLite API Symbol (Line 253)
**Description**: This DEX module references SQLiteDatabase.rawQuery or execSQL (commonly used by local caches or third-party IM/analytics SDKs). Static SQL literals alone are safe when parameterized.
**Code Example**:
```java
execSQL
```
**Recommendation**: Verify any app-owned callers of rawQuery/execSQL pass bound arguments via selectionArgs (?) rather than concatenated user input.
**References**: https://cwe.mitre.org/data/definitions/89.html

---

## Vulnerability: Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
**Severity**: Medium
**CWE ID**: CWE-327
**CVSS 3.1 Score**: 5.3
**Location**: DEX Cipher String Pool (Line 10)
**Description**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4), which may come from TLS cipher suite lists or legacy SDK compatibility code.
**Code Example**:
```java
RC4
```
**Recommendation**: Verify DES/RC4 is not used for encrypting sensitive payloads; prefer AES/GCM/NoPadding.
**References**: https://cwe.mitre.org/data/definitions/327.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 9)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
MD5
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
**Severity**: Low
**CWE ID**: CWE-328
**CVSS 3.1 Score**: 3.1
**Location**: DEX Digest Literal (Verify Context) (Line 11)
**Description**: DEX bytecode contains MD5 or SHA-1 literals. In many Android SDKs these are used safely for non-secret cache keys or ETags, but they are insecure for passwords or signatures.
**Code Example**:
```java
SHA-1
```
**Recommendation**: Ensure MD5/SHA-1 is not used for password hashing, token integrity, or security signatures; migrate security-critical digests to SHA-256+.
**References**: https://cwe.mitre.org/data/definitions/328.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 8)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
AddJavascriptInterface
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 13)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
SetJavaScriptEnabled
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 14)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
addJavascriptInterface
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView JavaScript / Bridge API Usage in DEX Bytecode
**Severity**: Medium
**CWE ID**: CWE-749
**CVSS 3.1 Score**: 6.5
**Location**: DEX WebView API Symbol (Line 24)
**Description**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
**Code Example**:
```java
setJavaScriptEnabled
```
**Recommendation**: Validate loaded URLs against a strict domain allowlist and avoid exposing sensitive @JavascriptInterface methods.
**References**: https://cwe.mitre.org/data/definitions/749.html

---

## Vulnerability: WebView File Access API Referenced in DEX (Verify false Is Enforced)
**Severity**: Medium
**CWE ID**: CWE-200
**CVSS 3.1 Score**: 5.3
**Location**: DEX WebSettings Symbol (Line 23)
**Description**: DEX bytecode references WebSettings file-access methods (which appear for both true and false calls). Verify all WebView instances explicitly pass false.
**Code Example**:
```java
setAllowFileAccess
```
**Recommendation**: Confirm setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false) are set.
**References**: https://cwe.mitre.org/data/definitions/200.html

---

## Vulnerability: Bypassed TLS Certificate or Hostname Verification
**Severity**: Critical
**CWE ID**: CWE-295
**CVSS 3.1 Score**: 9.0
**Location**: DEX TLS / HostnameVerifier (Line 22)
**Description**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler that may bypass SSL/TLS verification.
**Code Example**:
```java
onReceivedSslError
```
**Recommendation**: Remove custom TrustAll / UnSafeTrustManager implementations and ensure onReceivedSslError calls handler.cancel().
**References**: https://cwe.mitre.org/data/definitions/295.html

---


# Security Scan Report: resources/AndroidManifest.xml

**File Type**: manifest  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 13 potential security issue(s) via local on-device static analysis.

## Vulnerability: Application Data Backup Enabled (allowBackup)
**Severity**: Medium
**CWE ID**: CWE-921
**CVSS 3.1 Score**: 5.5
**Location**: <application> / backup rules (Line 152)
**Description**: android:allowBackup="true" or broad backup <include> rules enable extraction of private app data via adb backup or cloud backups.
**Code Example**:
```java
...icon="@mipmap/ic_launcher" android:name="com.kiyo.mobile.KiyoLiveApplication" android:allowBackup="true" android:largeHeap="true" android:supportsRtl="true" android:extractNativeLibs="false" android:fullBackupContent="@x
```
**Recommendation**: Set android:allowBackup="false" and restrict dataExtractionRules / fullBackupContent to exclude sensitive storage.
**References**: https://cwe.mitre.org/data/definitions/921.html

---

## Vulnerability: Cleartext HTTP Traffic Permitted
**Severity**: High
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 7.5
**Location**: <application> / network_security_config (Line 152)
**Description**: Allowing cleartext traffic exposes sensitive requests, credentials, and tokens to network interception and MitM attacks.
**Code Example**:
```java
...actNativeLibs="false" android:fullBackupContent="@xml/appsflyer_backup_rules" android:usesCleartextTraffic="true" android:networkSecurityConfig="@xml/network_security_config" android:appComponentFactory="androidx.core.ap
```
**Recommendation**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false", enforcing HTTPS across all endpoints.
**References**: https://cwe.mitre.org/data/definitions/319.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 243)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<activity android:theme="@style/AppTheme.NoActionBar.Transparent" android:name="com.kiyo.mobile.ui.RoomNotificationActivity" android:exported="true" android:launchMode="0" android:configChanges="0x4a0">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 253)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<activity android:theme="@style/SplashTheme" android:label="@string/app_name" android:name="com.kiyo.mobile.ui.launch.activity.SplashActivity" android:exported="true" android:screenOrientation="1">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 349)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<service android:name="com.kiyo.mobile.service.DaemonService" android:enabled="true" android:exported="true" android:foregroundServiceType="0xc0">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 535)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedActivityHMS" android:exported="true" android:noHistory="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 551)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<receiver android:name="com.onesignal.NotificationDismissReceiver" android:exported="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 553)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<receiver android:name="com.onesignal.BootUpReceiver" android:exported="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 561)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<receiver android:name="com.onesignal.UpgradeReceiver" android:exported="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 567)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiver" android:exported="true" android:taskAffinity="" android:excludeFromRecents="true" android:noHistory="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Exported Android Component Without Access Restriction
**Severity**: High
**CWE ID**: CWE-926
**CVSS 3.1 Score**: 7.3
**Location**: Exported Component (Line 569)
**Description**: Exported non-launcher components can be invoked by arbitrary third-party apps on the device if not protected with signature permissions.
**Code Example**:
```java
<activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiverAndroid22AndOlder" android:exported="true" android:excludeFromRecents="true" android:noHistory="true">
```
**Recommendation**: Set android:exported="false" for internal/debug components or protect them with a strong android:permission.
**References**: https://cwe.mitre.org/data/definitions/926.html

---

## Vulnerability: Broad External Storage Permission Requested
**Severity**: Low
**CWE ID**: CWE-276
**CVSS 3.1 Score**: 3.3
**Location**: <uses-permission> (Line 66)
**Description**: External storage is shared across apps on older Android versions and can expose stored app data.
**Code Example**:
```java
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE">
```
**Recommendation**: Store sensitive data in internal app storage and use Scoped Storage or MediaStore APIs.
**References**: https://cwe.mitre.org/data/definitions/276.html

---

## Vulnerability: Broad External Storage Permission Requested
**Severity**: Low
**CWE ID**: CWE-276
**CVSS 3.1 Score**: 3.3
**Location**: <uses-permission> (Line 74)
**Description**: External storage is shared across apps on older Android versions and can expose stored app data.
**Code Example**:
```java
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE">
```
**Recommendation**: Store sensitive data in internal app storage and use Scoped Storage or MediaStore APIs.
**References**: https://cwe.mitre.org/data/definitions/276.html

---


# Security Scan Report: res/xml/util_code_provider_paths.xml

**File Type**: xml  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 3 potential security issue(s) via local on-device static analysis.

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 8)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<external-path name="external_path" path=".">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 10)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<external-files-path name="external_files_path" path=".">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 16)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<root-path name="root-path" path="">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---


# Security Scan Report: res/xml/ps_file_paths.xml

**File Type**: xml  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 2 potential security issue(s) via local on-device static analysis.

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 5)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<external-path name="camera_photos" path="">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 7)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<root-path name="camera_photos" path="">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---


# Security Scan Report: res/xml/network_security_config.xml

**File Type**: xml  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 1 potential security issue(s) via local on-device static analysis.

## Vulnerability: Cleartext HTTP Traffic Permitted
**Severity**: High
**CWE ID**: CWE-319
**CVSS 3.1 Score**: 7.5
**Location**: <application> / network_security_config (Line 4)
**Description**: Allowing cleartext traffic exposes sensitive requests, credentials, and tokens to network interception and MitM attacks.
**Code Example**:
```java
<base-config cleartextTrafficPermitted="true">
```
**Recommendation**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false", enforcing HTTPS across all endpoints.
**References**: https://cwe.mitre.org/data/definitions/319.html

---


# Security Scan Report: res/xml/file_paths.xml

**File Type**: xml  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 1 potential security issue(s) via local on-device static analysis.

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 5)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<root-path name="camera_photos" path="">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---


# Security Scan Report: res/xml/provider_paths.xml

**File Type**: xml  
**Scan Mode**: Local On-Device Static Analysis  
**Summary**: Detected 1 potential security issue(s) via local on-device static analysis.

## Vulnerability: Broad Storage Exposed via FileProvider Configuration
**Severity**: Medium
**CWE ID**: CWE-732
**CVSS 3.1 Score**: 6.1
**Location**: file_paths.xml / FileProvider Paths (Line 8)
**Description**: Sharing root or broad external storage paths via FileProvider can expose unintended internal or external files when URIs are shared.
**Code Example**:
```java
<root-path name="camera_photos" path="">
```
**Recommendation**: Scope FileProvider paths to dedicated subdirectories under <files-path> or <cache-path> and avoid <root-path>.
**References**: https://cwe.mitre.org/data/definitions/732.html

---


## Clean Audited Files (12)

- `org/conscrypt/conscrypt.properties` (strings)
- `res/xml/appsflyer_backup_rules.xml` (xml)
- `res/xml/image_share_filepaths.xml` (xml)
- `res/xml/splits0.xml` (xml)
- `res/xml/standalone_badge_gravity_bottom_end.xml` (xml)
- `res/xml/standalone_badge_gravity_bottom_start.xml` (xml)
- `res/xml/standalone_badge_gravity_top_start.xml` (xml)
- `res/xml/standalone_badge_offset.xml` (xml)
- `res/xml/standalone_badge.xml` (xml)
- `transport-api.properties` (strings)
- `transport-backend-cct.properties` (strings)
- `transport-runtime.properties` (strings)