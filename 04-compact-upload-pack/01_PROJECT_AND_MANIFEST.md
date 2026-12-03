# Flat Upload Pack — Project Config & Manifest (com.kiyo.mobile)

> مصمم للرفع المباشر إلى **Google AI Studio** أو **GitHub** (مجلد مسطّح بدون مجلدات فرعية متداخلة أو قيود عدد الملفات).

## 1. Gradle `app/build.gradle.kts`
```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.kiyo.mobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kiyo.mobile"
        minSdk = 23
        targetSdk = 33
        versionCode = 1000602
        versionName = "1.0.6.2"
        multiDexEnabled = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    sourceSets {
        getByName("main") {
            jniLibs.srcDirs("src/main/jniLibs")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.3.2")
    implementation("androidx.appcompat:appcompat:1.4.2")
    implementation("com.google.android.material:material:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    implementation("androidx.recyclerview:recyclerview:1.2.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.1.0")
    implementation("androidx.work:work-runtime-ktx:2.7.1")
    implementation("androidx.room:room-runtime:2.2.5")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("com.airbnb.android:lottie:6.6.0")
    implementation("io.reactivex.rxjava3:rxjava:3.1.9")
    implementation("com.google.dagger:hilt-android:2.47")
    implementation("com.facebook.android:facebook-android-sdk:17.0.2")
    implementation("io.agora.rtc:full-sdk:4.4.1")
    implementation("com.appsflyer:af-android-sdk:6.15.2")
    implementation("com.tencent:mmkv:1.3.9")
    implementation("com.netease.nimlib:basesdk:1.0.0")
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-messaging")
    implementation("androidx.multidex:multidex:2.0.1")
}

```

## 2. `gradle/libs.versions.toml`
```toml
# Auto-generated Gradle Version Catalog (recovered from META-INF/*.version & DEX analysis)
# Detected META-INF library versions:
# androidx.activity:activity = 1.7.0-beta02
# androidx.activity:activity-ktx = 1.7.0-beta02
# androidx.annotation:annotation-experimental = 1.1.0
# androidx.appcompat:appcompat = 1.4.2
# androidx.appcompat:appcompat-resources = 1.4.2
# androidx.arch.core:core-runtime = task
# androidx.asynclayoutinflater:asynclayoutinflater = 1.0.0
# androidx.browser:browser = 1.4.0
# androidx.cardview:cardview = 1.0.0
# androidx.coordinatorlayout:coordinatorlayout = 1.1.0
# androidx.core:core = 1.8.0
# androidx.core:core-ktx = 1.3.2
# androidx.cursoradapter:cursoradapter = 1.0.0
# androidx.customview:customview = 1.1.0
# androidx.databinding:baseAdapters = 8.1.0
# androidx.databinding:databindingKtx = 8.1.0
# androidx.databinding:library = 8.1.0
# androidx.databinding:viewbinding = 8.1.0
# androidx.documentfile:documentfile = 1.0.0
# androidx.drawerlayout:drawerlayout = 1.1.1
# androidx.dynamicanimation:dynamicanimation = 1.0.0
# androidx.emoji2:emoji2 = 1.0.0
# androidx.emoji2:emoji2-views-helper = 1.0.0
# androidx.exifinterface:exifinterface = 1.3.3
# androidx.fragment:fragment = 1.5.5
# androidx.fragment:fragment-ktx = 1.5.5
# androidx.interpolator:interpolator = 1.0.0
# androidx.legacy:legacy-support-core-ui = 1.0.0
# androidx.legacy:legacy-support-core-utils = 1.0.0
# androidx.legacy:legacy-support-v4 = 1.0.0
# androidx.lifecycle:lifecycle-extensions = 2.1.0
# androidx.lifecycle:lifecycle-livedata = task
# androidx.lifecycle:lifecycle-livedata-core = task
# androidx.lifecycle:lifecycle-livedata-core-ktx = task
# androidx.lifecycle:lifecycle-process = task
# androidx.lifecycle:lifecycle-runtime = task
# androidx.lifecycle:lifecycle-runtime-ktx = task
# androidx.lifecycle:lifecycle-service = task
# androidx.lifecycle:lifecycle-viewmodel = task
# androidx.lifecycle:lifecycle-viewmodel-ktx = task
# androidx.lifecycle:lifecycle-viewmodel-savedstate = task
# androidx.loader:loader = 1.0.0
# androidx.localbroadcastmanager:localbroadcastmanager = 1.0.0
# androidx.media:media = 1.0.0
# androidx.print:print = 1.0.0
# androidx.profileinstaller:profileinstaller = 1.3.0
# androidx.recyclerview:recyclerview = 1.2.1
# androidx.room:room-runtime = 2.2.5
# androidx.savedstate:savedstate = 1.2.1
# androidx.savedstate:savedstate-ktx = 1.2.1
# androidx.slidingpanelayout:slidingpanelayout = 1.0.0
# androidx.sqlite:sqlite = 2.1.0
# androidx.sqlite:sqlite-framework = 2.1.0
# androidx.startup:startup-runtime = 1.1.1
# androidx.swiperefreshlayout:swiperefreshlayout = 1.1.0
# androidx.tracing:tracing = 1.0.0
# androidx.transition:transition = 1.2.0
# androidx.vectordrawable:vectordrawable = 1.1.0
# androidx.vectordrawable:vectordrawable-animated = 1.1.0
# androidx.versionedparcelable:versionedparcelable = 1.1.1

[versions]
agp = "8.7.3"
kotlin = "1.6.4"
coreKtx = "1.3.2"
appcompat = "1.4.2"
material = "1.6.1"
constraintlayout = "2.2.0"
recyclerview = "1.2.1"
lifecycle = "2.1.0"
room = "2.2.5"
work = "2.7.1"
coroutines = "1.6.4"
okhttp = "4.12.0"
retrofit = "2.11.0"
gson = "2.11.0"
glide = "4.16.0"
lottie = "6.6.0"
agora = "4.4.1"
appsflyer = "6.15.2"
mmkv = "1.3.9"

[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }
recyclerview = { group = "androidx.recyclerview", name = "recyclerview", version.ref = "recyclerview" }
lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
room = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
work = { group = "androidx.work", name = "work-runtime-ktx", version.ref = "work" }
coroutines = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
gson = { group = "com.google.code.gson", name = "gson", version.ref = "gson" }
glide = { group = "com.github.bumptech.glide", name = "glide", version.ref = "glide" }
lottie = { group = "com.airbnb.android", name = "lottie", version.ref = "lottie" }
agora-rtc = { group = "io.agora.rtc", name = "full-sdk", version.ref = "agora" }
appsflyer = { group = "com.appsflyer", name = "af-android-sdk", version.ref = "appsflyer" }
mmkv = { group = "com.tencent", name = "mmkv", version.ref = "mmkv" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }

```

## 3. `AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Decoded locally from Binary AXML -->
<manifest xmlns:android="http://schemas.android.com/apk/res/android" android:versionCode="1000602" android:versionName="1.0.6.2" android:installLocation="0" android:compileSdkVersion="33" android:compileSdkVersionCodename="13" package="com.kiyo.mobile" platformBuildVersionCode="33" platformBuildVersionName="13">
  <uses-sdk android:minSdkVersion="23" android:targetSdkVersion="33">
  </uses-sdk>
  <queries>
    <intent>
      <action android:name="android.media.action.IMAGE_CAPTURE">
      </action>
    </intent>
    <intent>
      <action android:name="android.intent.action.GET_CONTENT">
      </action>
      <data android:mimeType="image/*">
      </data>
    </intent>
    <intent>
      <action android:name="android.intent.action.PICK">
      </action>
      <data android:mimeType="image/*">
      </data>
    </intent>
    <provider android:authorities="com.facebook.katana.provider.PlatformProvider">
    </provider>
    <intent>
      <action android:name="android.intent.action.MAIN">
      </action>
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
    </intent>
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND">
      </action>
    </intent>
  </queries>
  <uses-permission android:name="android.permission.INTERNET">
  </uses-permission>
  <uses-permission android:name="android.permission.CHANGE_NETWORK_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.NFC">
  </uses-permission>
  <uses-permission android:name="android.permission.MANAGE_ACCOUNTS">
  </uses-permission>
  <uses-permission android:name="android.permission.GET_ACCOUNTS">
  </uses-permission>
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW">
  </uses-permission>
  <uses-permission android:name="android.permission.GET_TASKS">
  </uses-permission>
  <uses-permission android:name="android.permission.CHANGE_WIFI_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.WAKE_LOCK">
  </uses-permission>
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED">
  </uses-permission>
  <uses-permission android:name="android.permission.FLASHLIGHT">
  </uses-permission>
  <uses-permission android:name="android.permission.VIBRATE">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_MEDIA_IMAGES">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_MEDIA_VIDEO">
  </uses-permission>
  <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE">
  </uses-permission>
  <uses-permission android:name="android.permission.CAMERA">
  </uses-permission>
  <uses-permission android:name="android.permission.RECORD_AUDIO">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_PHONE_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.BLUETOOTH" android:maxSdkVersion="30">
  </uses-permission>
  <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" android:maxSdkVersion="30">
  </uses-permission>
  <uses-permission android:name="android.permission.BLUETOOTH_SCAN">
  </uses-permission>
  <uses-permission android:name="android.permission.BLUETOOTH_ADVERTISE">
  </uses-permission>
  <uses-permission android:name="android.permission.BLUETOOTH_CONNECT">
  </uses-permission>
  <uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS">
  </uses-permission>
  <uses-permission android:name="android.permission.BROADCAST_STICKY">
  </uses-permission>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE">
  </uses-permission>
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS">
  </uses-permission>
  <uses-feature android:name="android.hardware.camera">
  </uses-feature>
  <uses-feature android:name="android.hardware.camera.front">
  </uses-feature>
  <uses-feature android:name="android.hardware.camera.autofocus">
  </uses-feature>
  <uses-feature android:glEsVersion="0x20000" android:required="true">
  </uses-feature>
  <permission android:name="com.kiyo.mobile.permission.C2D_MESSAGE" android:protectionLevel="0x2">
  </permission>
  <uses-permission android:name="com.kiyo.mobile.permission.C2D_MESSAGE">
  </uses-permission>
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE">
  </uses-permission>
  <uses-permission android:name="com.sec.android.provider.badge.permission.READ">
  </uses-permission>
  <uses-permission android:name="com.sec.android.provider.badge.permission.WRITE">
  </uses-permission>
  <uses-permission android:name="com.htc.launcher.permission.READ_SETTINGS">
  </uses-permission>
  <uses-permission android:name="com.htc.launcher.permission.UPDATE_SHORTCUT">
  </uses-permission>
  <uses-permission android:name="com.sonyericsson.home.permission.BROADCAST_BADGE">
  </uses-permission>
  <uses-permission android:name="com.sonymobile.home.permission.PROVIDER_INSERT_BADGE">
  </uses-permission>
  <uses-permission android:name="com.anddoes.launcher.permission.UPDATE_COUNT">
  </uses-permission>
  <uses-permission android:name="com.majeur.launcher.permission.UPDATE_BADGE">
  </uses-permission>
  <uses-permission android:name="com.huawei.android.launcher.permission.CHANGE_BADGE">
  </uses-permission>
  <uses-permission android:name="com.huawei.android.launcher.permission.READ_SETTINGS">
  </uses-permission>
  <uses-permission android:name="com.huawei.android.launcher.permission.WRITE_SETTINGS">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_APP_BADGE">
  </uses-permission>
  <uses-permission android:name="com.oppo.launcher.permission.READ_SETTINGS">
  </uses-permission>
  <uses-permission android:name="com.oppo.launcher.permission.WRITE_SETTINGS">
  </uses-permission>
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_READ">
  </uses-permission>
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_WRITE">
  </uses-permission>
  <uses-permission android:name="com.android.vending.BILLING">
  </uses-permission>
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE">
  </uses-permission>
  <uses-permission android:name="com.google.android.gms.permission.AD_ID">
  </uses-permission>
  <application android:theme="@style/MyMaterialTheme" android:label="@string/app_name" android:icon="@mipmap/ic_launcher" android:name="com.kiyo.mobile.KiyoLiveApplication" android:allowBackup="true" android:largeHeap="true" android:supportsRtl="true" android:extractNativeLibs="false" android:fullBackupContent="@xml/appsflyer_backup_rules" android:usesCleartextTraffic="true" android:networkSecurityConfig="@xml/network_security_config" android:appComponentFactory="androidx.core.app.CoreComponentFactory" android:requestLegacyExternalStorage="true">
    <uses-library android:name="org.apache.http.legacy" android:required="false">
    </uses-library>
    <service android:name="com.netease.nimlib.mixpush.fcm.FCMTokenService" android:exported="true">
      <intent-filter>
        <action android:name="com.google.firebase.INSTANCE_ID_EVENT">
        </action>
      </intent-filter>
    </service>
    <meta-data android:name="com.google.firebase.messaging.default_notification_color" android:resource="@color/black">
    </meta-data>
    <meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/ic_launcher">
    </meta-data>
    <receiver android:name="com.appsflyer.MultipleInstallBroadcastReceiver" android:exported="true">
      <intent-filter>
        <action android:name="com.android.vending.INSTALL_REFERRER">
        </action>
      </intent-filter>
    </receiver>
    <meta-data android:name="io.branch.sdk.BranchKey" android:value="key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx">
    </meta-data>
    <meta-data android:name="io.branch.sdk.BranchKey.test" android:value="key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP">
    </meta-data>
    <meta-data android:name="com.facebook.sdk.ApplicationId" android:value="@string/facebook_app_id">
    </meta-data>
    <meta-data android:name="com.facebook.accountkit.ApplicationName" android:value="@string/app_name">
    </meta-data>
    <meta-data android:name="com.facebook.accountkit.ClientToken" android:value="@string/facebook_app_secret">
    </meta-data>
    <activity android:theme="@style/Theme.AccountKit" android:label="@string/com_accountkit_button_log_in" android:name="com.facebook.accountkit.ui.AccountKitActivity" android:launchMode="1" android:windowSoftInputMode="0x10">
    </activity>
    <activity android:theme="@style/com_facebook_activity_theme" android:label="@string/app_name" android:name="com.facebook.FacebookActivity" android:configChanges="0x5b0">
    </activity>
    <activity android:name="com.facebook.CustomTabActivity" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="@string/fb_login_protocol_scheme">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="fbconnect" android:host="cct.com.kiyo.mobile">
        </data>
      </intent-filter>
    </activity>
    <service android:name="com.kiyo.mobile.service.FirebaseMessageService" android:exported="false">
      <intent-filter>
        <action android:name="com.google.firebase.MESSAGING_EVENT">
        </action>
      </intent-filter>
    </service>
    <service android:name="com.netease.nimlib.service.NimService" android:process=":core">
    </service>
    <service android:name="com.netease.nimlib.service.NimService$Aux" android:process=":core">
    </service>
    <service android:name="com.netease.nimlib.job.NIMJobService" android:permission="android.permission.BIND_JOB_SERVICE" android:exported="true" android:process=":core">
    </service>
    <receiver android:name="com.netease.nimlib.service.NimReceiver" android:exported="false" android:process=":core">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="com.netease.nimlib.service.ResponseReceiver">
    </receiver>
    <service android:name="com.netease.nimlib.service.ResponseService">
    </service>
    <receiver android:name="com.kiyo.mobile.reciever.IncomingCallReceiver" android:exported="false">
      <intent-filter>
        <action android:name="android.intent.action.PHONE_STATE">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="com.kiyo.mobile.reciever.NotificationClickReceiver">
    </receiver>
    <activity android:theme="@style/AppTheme.NoActionBar.Transparent" android:name="com.kiyo.mobile.ui.RoomNotificationActivity" android:exported="true" android:launchMode="0" android:configChanges="0x4a0">
      <intent-filter>
        <action android:name="com.kiyo.mobile.ui.EmptyActivity">
        </action>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
      </intent-filter>
    </activity>
    <activity android:theme="@style/SplashTheme" android:label="@string/app_name" android:name="com.kiyo.mobile.ui.launch.activity.SplashActivity" android:exported="true" android:screenOrientation="1">
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.LAUNCHER">
        </category>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="juxiao" android:host="kiyolive.app">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="juxiao" android:host="17zkc.app.link">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="juxiao" android:host="17zkc-alternate.app.link">
        </data>
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="https" android:host="kiyolive.app">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="https" android:host="17zkc.app.link">
        </data>
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="https" android:host="17zkc-alternate.app.link">
        </data>
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="https" android:host="res.kiyolive.com" android:pathPrefix="/front/share/share.html">
        </data>
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="https" android:host="kiyo.vchat-onlie.com" android:pathPrefix="/front/share/share.html">
        </data>
      </intent-filter>
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:name="com.soundcloud.android.crop.CropImageActivity" android:screenOrientation="1">
    </activity>
    <provider android:name="androidx.core.content.FileProvider" android:exported="false" android:authorities="com.kiyo.mobile.fileprovider" android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/file_paths">
      </meta-data>
    </provider>
    <provider android:name="com.netease.nimlib.ipc.NIMContentProvider" android:exported="false" android:process=":core" android:authorities="com.kiyo.mobile.ipc.provider">
    </provider>
    <service android:name="com.kiyo.mobile.service.DaemonService" android:enabled="true" android:exported="true" android:foregroundServiceType="0xc0">
    </service>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity" android:launchMode="2" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.login.activity.PasswordLoginActivity" android:launchMode="2" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.search.SearchActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.MainActivity" android:launchMode="2" android:screenOrientation="1" android:configChanges="0x4a0" android:windowSoftInputMode="0x20">
    </activity>
    <activity android:name="com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity" android:screenOrientation="1" android:noHistory="true">
    </activity>
    <activity android:theme="@style/MyDefaultMaterialTheme" android:label="房间设置" android:name="com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="房间设置" android:name="com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="管理员" android:name="com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="黑名单" android:name="com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:label="我的播放器" android:name="com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:label="本地音乐" android:name="com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="找回密码" android:name="com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="修改界面" android:name="com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="兑换金币" android:name="com.kiyo.mobile.ui.wallet.activity.WalletActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.SettingActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.message.activity.AttentionListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.message.activity.FriendsListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.AboutActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.web.activity.CommonWebViewActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="抱人上麦用户列表" android:name="com.kiyo.mobile.room.avroom.activity.RoomInviteActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.RoomTopicActivity" android:launchMode="1" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.bills.activity.BillsActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="黑名单界面" android:name="com.kiyo.mobile.ui.message.activity.BlackListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:label="用户礼物排行" android:name="com.kiyo.mobile.ui.rank.activity.RankingChatListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/RoomChatDialog" android:label="" android:name="com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog" android:launchMode="2" android:screenOrientation="1" android:windowSoftInputMode="0x20">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.login.activity.LoginActivity" android:launchMode="2" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.RoomFrameActivity" android:launchMode="2" android:screenOrientation="1" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.login.activity.CompleteInfoActivity" android:launchMode="2" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.login.activity.SelectCountryActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.MedalListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.UserInfoActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.rank.activity.VideoRankListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.home.activity.RankListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.setting.activity.LanguageActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.message.activity.FansListActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.example.DebugToolActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.kiyo.mobile.ui.message.activity.MessageSettingActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyTranslucentTheme" android:name="com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/AppTheme.NewNoActionBar" android:name="com.netease.nim.uikit.session.activity.PersonalChatActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.NormalTeamInfoActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.team.activity.TeamPropertySettingActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:label="@string/contact_selector" android:name="com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x22">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.ait.selector.AitContactSelectorActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyTranslucentTheme" android:name="com.netease.nim.uikit.common.media.picker.activity.PickImageActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.common.media.picker.activity.CropImageActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyWhiteMaterialTheme" android:name="com.netease.nim.uikit.common.media.picker.activity.PickerAlbumActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:name="com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity" android:screenOrientation="1">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:label="@string/input_panel_take" android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/AppTheme.NoActionBar" android:name="com.netease.nim.uikit.session.activity.CaptureVideoActivity" android:screenOrientation="1" android:configChanges="0xa0" android:windowSoftInputMode="0x12">
    </activity>
    <activity android:theme="@style/DarkTheme" android:label="@string/video_play" android:name="com.netease.nim.uikit.session.activity.WatchVideoActivity" android:configChanges="0x4a0">
    </activity>
    <activity android:theme="@style/MyBlackMaterialTheme" android:name="com.netease.nim.uikit.session.activity.WatchMessagePictureActivity" android:configChanges="0x20">
    </activity>
    <provider android:name="com.netease.nim.uikit.common.media.picker.model.GenericFileProvider" android:exported="false" android:authorities="com.kiyo.mobile.generic.file.provider" android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/provider_paths">
      </meta-data>
    </provider>
    <meta-data android:name="com.huawei.hms.client.appid" android:value="appid=106785379">
    </meta-data>
    <meta-data android:name="com.huawei.hms.client.cpid" android:value="cpid=30086000596310428">
    </meta-data>
    <receiver android:name="com.onesignal.FCMBroadcastReceiver" android:permission="com.google.android.c2dm.permission.SEND" android:exported="true">
      <intent-filter android:priority="999">
        <action android:name="com.google.android.c2dm.intent.RECEIVE">
        </action>
        <category android:name="com.kiyo.mobile">
        </category>
      </intent-filter>
    </receiver>
    <service android:name="com.onesignal.HmsMessageServiceOneSignal" android:exported="false">
      <intent-filter>
        <action android:name="com.huawei.push.action.MESSAGING_EVENT">
        </action>
      </intent-filter>
    </service>
    <activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedActivityHMS" android:exported="true" android:noHistory="true">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
      </intent-filter>
    </activity>
    <service android:name="com.onesignal.FCMIntentService" android:exported="false">
    </service>
    <service android:name="com.onesignal.FCMIntentJobService" android:permission="android.permission.BIND_JOB_SERVICE" android:exported="false">
    </service>
    <service android:name="com.onesignal.SyncService" android:exported="false" android:stopWithTask="true">
    </service>
    <service android:name="com.onesignal.SyncJobService" android:permission="android.permission.BIND_JOB_SERVICE" android:exported="false">
    </service>
    <activity android:theme="@res/0x01030010" android:name="com.onesignal.PermissionsActivity" android:exported="false">
    </activity>
    <receiver android:name="com.onesignal.NotificationDismissReceiver" android:exported="true">
    </receiver>
    <receiver android:name="com.onesignal.BootUpReceiver" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
        <action android:name="android.intent.action.QUICKBOOT_POWERON">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="com.onesignal.UpgradeReceiver" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.MY_PACKAGE_REPLACED">
        </action>
      </intent-filter>
    </receiver>
    <activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiver" android:exported="true" android:taskAffinity="" android:excludeFromRecents="true" android:noHistory="true">
    </activity>
    <activity android:theme="@res/0x01030010" android:name="com.onesignal.NotificationOpenedReceiverAndroid22AndOlder" android:exported="true" android:excludeFromRecents="true" android:noHistory="true">
    </activity>
    <activity android:name="com.facebook.accountkit.ui.AccountKitEmailRedirectActivity" android:exported="true" android:noHistory="true">
    </activity>
    <provider android:name="com.facebook.accountkit.internal.AccountKitInitProvider" android:exported="false" android:authorities="com.kiyo.mobile.AccountKitInitialization">
    </provider>
    <activity android:theme="@style/ActivityTranslucent" android:name="com.blankj.utilcode.util.UtilsTransActivity4MainProcess" android:exported="false" android:configChanges="0x4a0" android:windowSoftInputMode="0x3">
    </activity>
    <activity android:theme="@style/ActivityTranslucent" android:name="com.blankj.utilcode.util.UtilsTransActivity" android:exported="false" android:multiprocess="true" android:configChanges="0x4a0" android:windowSoftInputMode="0x3">
    </activity>
    <provider android:name="com.blankj.utilcode.util.UtilsFileProvider" android:exported="false" android:authorities="com.kiyo.mobile.utilcode.fileprovider" android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/util_code_provider_paths">
      </meta-data>
    </provider>
    <service android:name="com.blankj.utilcode.util.MessengerUtils$ServerService" android:exported="false">
      <intent-filter>
        <action android:name="com.kiyo.mobile.messenger">
        </action>
      </intent-filter>
    </service>
    <activity android:name="com.facebook.CustomTabMainActivity">
    </activity>
    <receiver android:name="com.google.firebase.iid.FirebaseInstanceIdReceiver" android:permission="com.google.android.c2dm.permission.SEND" android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE">
        </action>
      </intent-filter>
    </receiver>
    <service android:name="com.google.firebase.messaging.FirebaseMessagingService" android:exported="false" android:directBootAware="true">
      <intent-filter android:priority="-500">
        <action android:name="com.google.firebase.MESSAGING_EVENT">
        </action>
      </intent-filter>
    </service>
    <service android:name="com.google.firebase.components.ComponentDiscoveryService" android:exported="false" android:directBootAware="true">
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data android:name="com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
    </service>
    <activity android:theme="@res/0x01030010" android:name="com.google.firebase.auth.internal.GenericIdpActivity" android:exported="true" android:excludeFromRecents="true" android:launchMode="2">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="genericidp" android:host="firebase.auth" android:path="/">
        </data>
      </intent-filter>
    </activity>
    <activity android:theme="@res/0x01030010" android:name="com.google.firebase.auth.internal.RecaptchaActivity" android:exported="true" android:excludeFromRecents="true" android:launchMode="2">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data android:scheme="recaptcha" android:host="firebase.auth" android:path="/">
        </data>
      </intent-filter>
    </activity>
    <activity android:theme="@res/0x01030010" android:name="com.google.android.gms.auth.api.signin.internal.SignInHubActivity" android:exported="false" android:excludeFromRecents="true">
    </activity>
    <service android:name="com.google.android.gms.auth.api.signin.RevocationBoundService" android:permission="com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION" android:exported="true">
    </service>
    <activity android:theme="@res/0x01030010" android:name="com.google.android.gms.common.api.GoogleApiActivity" android:exported="false">
    </activity>
    <receiver android:name="com.google.android.gms.measurement.AppMeasurementReceiver" android:enabled="true" android:exported="false">
    </receiver>
    <service android:name="com.google.android.gms.measurement.AppMeasurementService" android:enabled="true" android:exported="false">
    </service>
    <service android:name="com.google.android.gms.measurement.AppMeasurementJobService" android:permission="android.permission.BIND_JOB_SERVICE" android:enabled="true" android:exported="false">
    </service>
    <provider android:name="com.google.firebase.provider.FirebaseInitProvider" android:exported="false" android:authorities="com.kiyo.mobile.firebaseinitprovider" android:initOrder="100" android:directBootAware="true">
    </provider>
    <meta-data android:name="com.google.android.gms.version" android:value="@integer/google_play_services_version">
    </meta-data>
    <meta-data android:name="com.bumptech.glide.integration.okhttp3.OkHttpGlideModule" android:value="GlideModule">
    </meta-data>
    <provider android:name="com.facebook.internal.FacebookInitProvider" android:exported="false" android:authorities="com.kiyo.mobile.FacebookInitProvider">
    </provider>
    <receiver android:name="com.facebook.CurrentAccessTokenExpirationBroadcastReceiver" android:exported="false">
      <intent-filter>
        <action android:name="com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver" android:exported="false">
      <intent-filter>
        <action android:name="com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <provider android:name="androidx.startup.InitializationProvider" android:exported="false" android:authorities="com.kiyo.mobile.androidx-startup">
      <meta-data android:name="androidx.work.WorkManagerInitializer" android:value="androidx.startup">
      </meta-data>
      <meta-data android:name="androidx.emoji2.text.EmojiCompatInitializer" android:value="androidx.startup">
      </meta-data>
      <meta-data android:name="androidx.lifecycle.ProcessLifecycleInitializer" android:value="androidx.startup">
      </meta-data>
      <meta-data android:name="androidx.profileinstaller.ProfileInstallerInitializer" android:value="androidx.startup">
      </meta-data>
    </provider>
    <service android:name="androidx.work.impl.background.systemalarm.SystemAlarmService" android:enabled="@bool/enable_system_alarm_service_default" android:exported="false" android:directBootAware="false">
    </service>
    <service android:name="androidx.work.impl.background.systemjob.SystemJobService" android:permission="android.permission.BIND_JOB_SERVICE" android:enabled="@bool/enable_system_job_service_default" android:exported="true" android:directBootAware="false">
    </service>
    <service android:name="androidx.work.impl.foreground.SystemForegroundService" android:enabled="@bool/enable_system_foreground_service_default" android:exported="false" android:directBootAware="false">
    </service>
    <receiver android:name="androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver" android:enabled="true" android:exported="false" android:directBootAware="false">
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy" android:enabled="false" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.ACTION_POWER_CONNECTED">
        </action>
        <action android:name="android.intent.action.ACTION_POWER_DISCONNECTED">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy" android:enabled="false" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.BATTERY_OKAY">
        </action>
        <action android:name="android.intent.action.BATTERY_LOW">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy" android:enabled="false" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.DEVICE_STORAGE_LOW">
        </action>
        <action android:name="android.intent.action.DEVICE_STORAGE_OK">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy" android:enabled="false" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.RescheduleReceiver" android:enabled="false" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
        <action android:name="android.intent.action.TIME_SET">
        </action>
        <action android:name="android.intent.action.TIMEZONE_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver" android:enabled="@bool/enable_system_alarm_service_default" android:exported="false" android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.work.impl.background.systemalarm.UpdateProxies">
        </action>
      </intent-filter>
    </receiver>
    <receiver android:name="androidx.work.impl.diagnostics.DiagnosticsReceiver" android:permission="android.permission.DUMP" android:enabled="true" android:exported="true" android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.work.diagnostics.REQUEST_DIAGNOSTICS">
        </action>
      </intent-filter>
    </receiver>
    <meta-data android:name="com.google.android.play.billingclient.version" android:value="6.0.0">
    </meta-data>
    <activity android:theme="@res/0x01030010" android:name="com.android.billingclient.api.ProxyBillingActivity" android:exported="false" android:configChanges="0x5b0">
    </activity>
    <service android:name="com.google.android.datatransport.runtime.backends.TransportBackendDiscovery" android:exported="false">
      <meta-data android:name="backend:com.google.android.datatransport.cct.CctBackendFactory" android:value="cct">
      </meta-data>
    </service>
    <service android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService" android:permission="android.permission.BIND_JOB_SERVICE" android:exported="false">
    </service>
    <receiver android:name="com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver" android:exported="false">
    </receiver>
    <service android:name="androidx.room.MultiInstanceInvalidationService" android:exported="false" android:directBootAware="true">
    </service>
    <receiver android:name="androidx.profileinstaller.ProfileInstallReceiver" android:permission="android.permission.DUMP" android:enabled="true" android:exported="true" android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.INSTALL_PROFILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SKIP_FILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.SAVE_PROFILE">
        </action>
      </intent-filter>
      <intent-filter>
        <action android:name="androidx.profileinstaller.action.BENCHMARK_OPERATION">
        </action>
      </intent-filter>
    </receiver>
    <provider android:name="com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider" android:exported="false" android:authorities="com.kiyo.mobile.ipc.provider.preference">
    </provider>
    <provider android:name="com.luck.picture.lib.basic.PictureFileProvider" android:exported="false" android:authorities="com.kiyo.mobile.luckProvider" android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/ps_file_paths">
      </meta-data>
    </provider>
    <service android:name="com.luck.picture.lib.service.ForegroundService" android:enabled="true" android:foregroundServiceType="0x8">
    </service>
    <activity android:theme="@style/Base.Theme.NoActionBar" android:name="com.luck.picture.lib.basic.PictureSelectorSupporterActivity" android:configChanges="0x4a0">
    </activity>
    <activity android:theme="@style/Picture.Theme.Translucent" android:name="com.luck.picture.lib.basic.PictureSelectorTransparentActivity" android:configChanges="0x4a0">
    </activity>
    <activity android:theme="@style/Theme.AppCompat.Light.NoActionBar" android:name="com.yalantis.ucrop.UCropActivity" android:screenOrientation="1" android:configChanges="0x4a0">
    </activity>
    <activity android:theme="@style/Theme.AppCompat.Light.NoActionBar" android:name="com.yalantis.ucrop.UCropMultipleActivity" android:screenOrientation="1" android:configChanges="0x4a0">
    </activity>
    <meta-data android:name="com.android.dynamic.apk.fused.modules" android:value="base">
    </meta-data>
    <meta-data android:name="com.android.stamp.source" android:value="https://play.google.com/store">
    </meta-data>
    <meta-data android:name="com.android.stamp.type" android:value="STAMP_TYPE_STANDALONE_APK">
    </meta-data>
    <meta-data android:name="com.android.vending.splits" android:resource="@xml/splits0">
    </meta-data>
    <meta-data android:name="com.android.vending.derived.apk.id" android:value="2">
    </meta-data>
  </application>
</manifest>
```
