# Flat Upload Pack — Project Config & Manifest (com.kiyo.mobile)

## 1. Entry Points Summary
- **Package ID**: `com.kiyo.mobile`
- **Launcher Activity**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **App Theme**: `@style/MyMaterialTheme`
- **Activities (114)**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`, `com.kiyo.mobile.room.RoomFrameActivity`, `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity`, `com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity`, `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity`, `com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity`, `com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity`, `com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity`, `com.kiyo.mobile.room.avroom.activity.RoomInviteActivity`, `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity`, `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog`, `com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity`, `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity`, `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity`, `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity`, `com.kiyo.mobile.room.avroom.activity.RoomTopicActivity`, `com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity`, `com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity`, `com.kiyo.mobile.room.gift.activity.SendGiftActivity`, `com.kiyo.mobile.ui.MainActivity`, `com.kiyo.mobile.ui.RoomNotificationActivity`, `com.kiyo.mobile.ui.ThemePreViewActivity`, `com.kiyo.mobile.ui.example.DebugToolActivity`, `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity`, `com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity`

## 2. `AndroidManifest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:versionCode="1020801"
    android:versionName="1.2.8.1"
    android:installLocation="0"
    android:compileSdkVersion="35"
    android:compileSdkVersionCodename="15"
    android:requiredSplitTypes="base__abi,base__density"
    android:splitTypes=""
    package="com.kiyo.mobile"
    platformBuildVersionCode="35"
    platformBuildVersionName="15">
  <uses-sdk android:minSdkVersion="24" android:targetSdkVersion="35" />
  <queries>
    <intent>
      <action android:name="android.media.action.IMAGE_CAPTURE" />
    </intent>
    <intent>
      <action android:name="android.intent.action.GET_CONTENT" />
      <data android:mimeType="image/*" />
    </intent>
    <intent>
      <action android:name="android.intent.action.PICK" />
      <data android:mimeType="image/*" />
    </intent>
    <provider android:authorities="com.facebook.katana.provider.PlatformProvider" />
    <intent>
      <action android:name="com.android.vending.billing.InAppBillingService.BIND" />
    </intent>
    <intent>
      <action android:name="com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND" />
    </intent>
    <intent>
      <action android:name="android.intent.action.MAIN" />
    </intent>
    <intent>
      <action android:name="android.intent.action.VIEW" />
    </intent>
    <package android:name="com.facebook.katana" />
  </queries>
  <uses-permission android:name="android.permission.INTERNET" />
  <uses-permission android:name="android.permission.CHANGE_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
  <uses-permission android:name="android.permission.NFC" />
  <uses-permission android:name="android.permission.MANAGE_ACCOUNTS" />
  <uses-permission android:name="android.permission.GET_ACCOUNTS" />
  <uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
  <uses-permission android:name="android.permission.GET_TASKS" />
  <uses-permission android:name="android.permission.CHANGE_WIFI_STATE" />
  <uses-permission android:name="android.permission.WAKE_LOCK" />
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />
  <uses-permission android:name="android.permission.FLASHLIGHT" />
  <uses-permission android:name="android.permission.VIBRATE" />
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
  <uses-permission android:name="android.permission.READ_MEDIA_AUDIO" />
  <uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
  <uses-permission android:name="android.permission.READ_MEDIA_VIDEO" />
  <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
  <uses-permission android:name="android.permission.CAMERA" />
  <uses-permission android:name="android.permission.RECORD_AUDIO" />
  <uses-permission android:name="android.permission.READ_PHONE_STATE" />
  <uses-permission android:name="android.permission.BLUETOOTH" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADMIN" android:maxSdkVersion="30" />
  <uses-permission android:name="android.permission.BLUETOOTH_SCAN" />
  <uses-permission android:name="android.permission.BLUETOOTH_ADVERTISE" />
  <uses-permission android:name="android.permission.BLUETOOTH_CONNECT" />
  <uses-permission android:name="android.permission.MODIFY_AUDIO_SETTINGS" />
  <uses-permission android:name="android.permission.BROADCAST_STICKY" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
  <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK" />
  <uses-feature android:name="android.hardware.camera" />
  <uses-feature android:name="android.hardware.camera.front" />
  <uses-feature android:name="android.hardware.camera.autofocus" />
  <uses-feature android:glEsVersion="0x20000" android:required="true" />
  <uses-permission android:name="com.google.android.c2dm.permission.RECEIVE" />
  <uses-permission android:name="com.google.android.gms.permission.AD_ID" />
  <uses-permission android:name="com.android.vending.BILLING" />
  <uses-permission android:name="com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_ATTRIBUTION" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_AD_ID" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE" />
  <uses-permission android:name="android.permission.ACCESS_ADSERVICES_TOPICS" />
  <uses-permission android:name="com.google.android.providers.gsf.permission.READ_GSERVICES" />
  <permission android:name="com.kiyo.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" android:protectionLevel="0x2" />
  <uses-permission android:name="com.kiyo.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.READ" />
  <uses-permission android:name="com.sec.android.provider.badge.permission.WRITE" />
  <uses-permission android:name="com.htc.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.htc.launcher.permission.UPDATE_SHORTCUT" />
  <uses-permission android:name="com.sonyericsson.home.permission.BROADCAST_BADGE" />
  <uses-permission android:name="com.sonymobile.home.permission.PROVIDER_INSERT_BADGE" />
  <uses-permission android:name="com.anddoes.launcher.permission.UPDATE_COUNT" />
  <uses-permission android:name="com.majeur.launcher.permission.UPDATE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.CHANGE_BADGE" />
  <uses-permission android:name="com.huawei.android.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.huawei.android.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="android.permission.READ_APP_BADGE" />
  <uses-permission android:name="com.oppo.launcher.permission.READ_SETTINGS" />
  <uses-permission android:name="com.oppo.launcher.permission.WRITE_SETTINGS" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_READ" />
  <uses-permission android:name="me.everything.badger.permission.BADGE_COUNT_WRITE" />
  <meta-data android:name="com.juxiao.jni.test" android:value="ca-app-pub-3940256099942544~3347511713" />
  <application
      android:name="com.kiyo.mobile.KiyoLiveApplication"
      android:theme="@style/MyMaterialTheme"
      android:label="@string/app_name"
      android:icon="@mipmap/ic_launcher"
      android:allowBackup="true"
      android:largeHeap="true"
      android:supportsRtl="true"
      android:extractNativeLibs="false"
      android:fullBackupContent="@xml/appsflyer_backup_rules"
      android:usesCleartextTraffic="true"
      android:networkSecurityConfig="@xml/network_security_config"
      android:roundIcon="@mipmap/ic_launcher_round"
      android:appComponentFactory="androidx.core.app.CoreComponentFactory"
      android:requestLegacyExternalStorage="true"
      android:allowCrossUidActivitySwitchFromBelow="false">
    <property android:name="android.window.PROPERTY_COMPAT_ALLOW_RESTRICTED_RESIZABILITY" android:value="true" />
    <uses-library android:name="org.apache.http.legacy" android:required="false" />
    <service android:name="com.netease.nimlib.mixpush.fcm.FCMTokenService" android:exported="true">
      <intent-filter>
        <action android:name="com.google.firebase.INSTANCE_ID_EVENT" />
      </intent-filter>
    </service>
    <meta-data android:name="com.google.firebase.messaging.default_notification_color" android:resource="@color/black" />
    <meta-data android:name="com.google.firebase.messaging.default_notification_icon" android:resource="@mipmap/ic_launcher" />
    <receiver android:name="com.appsflyer.MultipleInstallBroadcastReceiver" android:exported="true">
      <intent-filter>
        <action android:name="com.android.vending.INSTALL_REFERRER" />
      </intent-filter>
    </receiver>
    <meta-data android:name="io.branch.sdk.BranchKey" android:value="key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx" />
    <meta-data android:name="io.branch.sdk.BranchKey.test" android:value="key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP" />
    <meta-data android:name="com.facebook.sdk.ApplicationId" android:value="@string/facebook_app_id" />
    <meta-data android:name="com.facebook.accountkit.ApplicationName" android:value="@string/app_name" />
    <meta-data android:name="com.facebook.accountkit.ClientToken" android:value="@string/facebook_app_secret" />
    <activity
        android:name="com.facebook.accountkit.ui.AccountKitActivity"
        android:theme="@style/Theme.AccountKit"
        android:label="@string/com_accountkit_button_log_in"
        android:launchMode="singleTop"
        android:windowSoftInputMode="adjustResize" />
    <activity
        android:name="com.facebook.FacebookActivity"
        android:theme="@style/com_facebook_activity_theme"
        android:label="@string/app_name"
        android:configChanges="keyboard|keyboardHidden|orientation|screenLayout|screenSize" />
    <activity android:name="com.facebook.CustomTabActivity" android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="@string/fb_login_protocol_scheme" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="fbconnect" android:host="cct.com.kiyo.mobile" />
      </intent-filter>
    </activity>
    <service android:name="com.kiyo.mobile.service.FirebaseMessageService" android:exported="false">
      <intent-filter>
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <service android:name="com.netease.nimlib.service.NimService" android:process=":core" />
    <service android:name="com.netease.nimlib.service.NimService$Aux" android:process=":core" />
    <service
        android:name="com.netease.nimlib.job.NIMJobService"
        android:permission="android.permission.BIND_JOB_SERVICE"
        android:exported="true"
        android:process=":core" />
    <receiver
        android:name="com.netease.nimlib.service.NimReceiver"
        android:exported="false"
        android:process=":core">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED" />
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.net.conn.CONNECTIVITY_CHANGE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.netease.nimlib.service.ResponseReceiver" />
    <service android:name="com.netease.nimlib.service.ResponseService" />
    <receiver android:name="com.kiyo.mobile.reciever.IncomingCallReceiver" android:exported="false">
      <intent-filter>
        <action android:name="android.intent.action.PHONE_STATE" />
      </intent-filter>
    </receiver>
    <receiver android:name="com.kiyo.mobile.reciever.NotificationClickReceiver" />
    <activity
        android:name="com.kiyo.mobile.room.gift.activity.SendGiftActivity"
        android:theme="@style/AppTheme.NoActionBar.Transparent"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.kiyo.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.kiyo.mobile.ui.RoomNotificationActivity"
        android:theme="@style/AppTheme.NoActionBar.Transparent"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.kiyo.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.kiyo.mobile.ui.launch.activity.SplashActivity"
        android:theme="@style/SplashTheme"
        android:label="@string/app_name"
        android:exported="true"
        android:screenOrientation="portrait">
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="kiyolive.app" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter>
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="juxiao" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" android:host="kiyolive.app" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data android:scheme="https" />
        <data android:host="17zkc-alternate.app.link" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="res.kiyolive.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
      <intent-filter android:autoVerify="true">
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
        <category android:name="android.intent.category.BROWSABLE" />
        <data
            android:scheme="https"
            android:host="kiyo.vchat-onlie.com"
            android:pathPrefix="/front/share/share.html" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.soundcloud.android.crop.CropImageActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:screenOrientation="portrait" />
    <provider
        android:name="androidx.startup.InitializationProvider"
        android:exported="false"
        android:authorities="com.kiyo.mobile.androidx-startup">
      <meta-data android:name="androidx.work.WorkManagerInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.emoji2.text.EmojiCompatInitializer" android:value="androidx.startup" />
      <meta-data android:name="androidx.lifecycle.ProcessLifecycleInitializer" android:value="androidx.startup" />
    </provider>
    <provider
        android:name="androidx.core.content.FileProvider"
        android:exported="false"
        android:authorities="com.kiyo.mobile.fileprovider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/file_paths" />
    </provider>
    <provider
        android:name="com.netease.nimlib.ipc.NIMContentProvider"
        android:exported="false"
        android:process=":core"
        android:authorities="com.kiyo.mobile.ipc.provider" />
    <provider
        android:name="com.facebook.FacebookContentProvider"
        android:exported="true"
        android:authorities="com.facebook.app.FacebookContentProvider588226492866039" />
    <service
        android:name="com.kiyo.mobile.service.DaemonService"
        android:enabled="true"
        android:exported="true"
        android:foregroundServiceType="0x2" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.PasswordLoginActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.search.SearchActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.MainActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity"
        android:screenOrientation="portrait"
        android:noHistory="true" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity"
        android:theme="@style/MyDefaultMaterialTheme"
        android:label="房间设置"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="房间设置"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="管理员"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="黑名单"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:label="我的播放器"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:label="本地音乐"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="找回密码"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="修改界面"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.wallet.activity.WalletActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="兑换金币"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity"
        android:theme="@style/AppTheme.NoActionBar.Transparent"
        android:exported="true"
        android:launchMode="standard"
        android:configChanges="keyboardHidden|orientation|screenSize">
      <intent-filter>
        <action android:name="com.kiyo.mobile.ui.EmptyActivity" />
        <action android:name="android.intent.action.VIEW" />
        <category android:name="android.intent.category.DEFAULT" />
      </intent-filter>
    </activity>
    <activity
        android:name="com.kiyo.mobile.ui.me.setting.activity.SettingActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.ResetBindPhoneActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.ResetPwdActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.AttentionListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.FriendsListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.setting.activity.AboutActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.BinderPhoneActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.web.activity.CommonWebViewActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|screenSize"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomInviteActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="抱人上麦用户列表"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomTopicActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTop"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.bills.activity.BillsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.BlackListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="黑名单界面"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.rank.activity.RankingChatListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:label="用户礼物排行"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog"
        android:theme="@style/RoomChatDialog"
        android:label=""
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="adjustPan" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.LoginActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.RoomFrameActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.CompleteInfoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:launchMode="singleTask"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.SelectCountryActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.MedalListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.UserInfoActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.rank.activity.VideoRankListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.home.activity.RankListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.setting.activity.LanguageActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.FansListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.example.DebugToolActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.MessageSettingActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity"
        android:theme="@style/MyTranslucentTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.message.activity.VisitorsListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.user.activity.UserJoinAgencyActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.find.activity.FindExerciseActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.find.activity.GiftBroadcastListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.find.activity.GiftBroadcastRecordListActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.me.setting.activity.TestDomainActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.ThemePreViewActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.kiyo.mobile.ui.login.activity.BinderAccountActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.PersonalChatActivity"
        android:theme="@style/AppTheme.NewNoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.NormalTeamInfoActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.team.activity.TeamPropertySettingActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:label="@string/contact_selector"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustPan" />
    <activity
        android:name="com.netease.nim.uikit.ait.selector.AitContactSelectorActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PickImageActivity"
        android:theme="@style/MyTranslucentTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.CropImageActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PickerAlbumActivity"
        android:theme="@style/MyWhiteMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:screenOrientation="portrait" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:label="@string/input_panel_take"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.CaptureVideoActivity"
        android:theme="@style/AppTheme.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation"
        android:windowSoftInputMode="stateHidden|adjustResize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.WatchVideoActivity"
        android:theme="@style/DarkTheme"
        android:label="@string/video_play"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.netease.nim.uikit.session.activity.WatchMessagePictureActivity"
        android:theme="@style/MyBlackMaterialTheme"
        android:configChanges="keyboardHidden" />
    <provider
        android:name="com.netease.nim.uikit.common.media.picker.model.GenericFileProvider"
        android:exported="false"
        android:authorities="com.kiyo.mobile.generic.file.provider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/provider_paths" />
    </provider>
    <meta-data android:name="com.huawei.hms.client.appid" android:value="appid=106785379" />
    <meta-data android:name="com.huawei.hms.client.cpid" android:value="cpid=30086000596310428" />
    <provider
        android:name="com.luck.picture.lib.basic.PictureFileProvider"
        android:exported="false"
        android:authorities="com.kiyo.mobile.luckProvider"
        android:grantUriPermissions="true">
      <meta-data android:name="android.support.FILE_PROVIDER_PATHS" android:resource="@xml/ps_file_paths" />
    </provider>
    <service
        android:name="com.luck.picture.lib.service.ForegroundService"
        android:enabled="true"
        android:foregroundServiceType="0x8" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorSupporterActivity"
        android:theme="@style/Base.Theme.NoActionBar"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.luck.picture.lib.basic.PictureSelectorTransparentActivity"
        android:theme="@style/Picture.Theme.Translucent"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.yalantis.ucrop.UCropActivity"
        android:theme="@style/Theme.AppCompat.Light.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <activity
        android:name="com.yalantis.ucrop.UCropMultipleActivity"
        android:theme="@style/Theme.AppCompat.Light.NoActionBar"
        android:screenOrientation="portrait"
        android:configChanges="keyboardHidden|orientation|screenSize" />
    <receiver
        android:name="com.google.firebase.iid.FirebaseInstanceIdReceiver"
        android:permission="com.google.android.c2dm.permission.SEND"
        android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.c2dm.intent.RECEIVE" />
      </intent-filter>
      <meta-data android:name="com.google.android.gms.cloudmessaging.FINISHED_AFTER_HANDLED" android:value="true" />
    </receiver>
    <service
        android:name="com.google.firebase.messaging.FirebaseMessagingService"
        android:exported="false"
        android:directBootAware="true">
      <intent-filter android:priority="-500">
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
      </intent-filter>
    </service>
    <service
        android:name="com.google.firebase.components.ComponentDiscoveryService"
        android:exported="false"
        android:directBootAware="true">
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthLegacyRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.perf.FirebasePerfKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.perf.FirebasePerfRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.remoteconfig.FirebaseRemoteConfigKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.remoteconfig.RemoteConfigRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.sessions.FirebaseSessionsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonLegacyRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar" android:value="com.google.firebase.components.ComponentRegistrar" />
      <meta-data android:name="com.google.firebase.components:com.google.firebase.abt.component.AbtRegistrar" android:value="com.goog
<!-- remaining SDK tags truncated; see gradle-scaffold/app/src/main/AndroidManifest.xml -->
</manifest>
```

## 3. Gradle `app/build.gradle.kts` & `libs.versions.toml`
```kotlin
            plugins {
                id("com.android.application")
                id("org.jetbrains.kotlin.android")
                id("org.jetbrains.kotlin.plugin.compose")
}

            android {
                namespace = "com.kiyo.mobile"
                compileSdk = 35

                defaultConfig {
                    applicationId = "com.kiyo.mobile"
                    minSdk = 24
                    targetSdk = 35
                    versionCode = 1020801
                    versionName = "1.2.8.1"
                    multiDexEnabled = true
                }

                buildFeatures {
                    viewBinding = true
                    dataBinding = true
                    compose = true
                }

                packaging {
                    resources {
                        excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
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
                implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.6.1")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0-alpha13")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.viewpager2:viewpager2:1.1.0-beta02")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
    implementation("androidx.room:room-runtime:2.7.0")
    implementation("androidx.work:work-runtime-ktx:2.11.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("com.airbnb.android:lottie:6.6.0")
    implementation("com.tencent:mmkv:1.3.9")
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("androidx.multidex:multidex:2.0.1")
            }

            tasks.register("unpackFullResourcesIfPresent") {
                val archive = file("src/main/full-resources-archive.zip")
                if (archive.exists()) {
                    doLast {
                        copy {
                            from(zipTree(archive))
                            into(file("src/main"))
                        }
                    }
                }
            }
            tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }

```
```toml
# Auto-generated Gradle Version Catalog (recovered from META-INF/*.version & JADX)
# Kotlin bytecode / @Metadata detected
# Detected META-INF library versions:
# androidx.activity:activity = 1.8.0
# androidx.activity:activity-ktx = 1.8.0
# androidx.annotation:annotation-experimental = 1.4.1
# androidx.appcompat:appcompat = 1.7.1
# androidx.appcompat:appcompat-resources = 1.7.1
# androidx.asynclayoutinflater:asynclayoutinflater = 1.0.0
# androidx.autofill:autofill = 1.0.0
# androidx.browser:browser = 1.4.0
# androidx.cardview:cardview = 1.0.0
# androidx.compose.animation:animation = 1.6.0-alpha07
# androidx.compose.animation:animation-core = 1.6.0-alpha07
# androidx.compose.foundation:foundation = 1.6.0-alpha07
# androidx.compose.foundation:foundation-layout = 1.6.0-alpha07
# androidx.compose.runtime:runtime = 1.6.0-alpha07
# androidx.compose.runtime:runtime-saveable = 1.6.0-alpha07
# androidx.compose.ui:ui = 1.6.0-alpha07
# androidx.compose.ui:ui-geometry = 1.6.0-alpha07
# androidx.compose.ui:ui-graphics = 1.6.0-alpha07
# androidx.compose.ui:ui-text = 1.6.0-alpha07
# androidx.compose.ui:ui-unit = 1.6.0-alpha07
# androidx.compose.ui:ui-util = 1.6.0-alpha07
# androidx.constraintlayout:constraintlayout = 2.2.0-alpha13
# androidx.constraintlayout:constraintlayout-compose = 1.1.0-alpha13
# androidx.coordinatorlayout:coordinatorlayout = 1.1.0
# androidx.core:core = 1.13.1
# androidx.core:core-ktx = 1.13.1
# androidx.core:core-viewtree = 1.0.0
# androidx.credentials:credentials = 1.2.0-rc01
# androidx.credentials:credentials-play-services-auth = 1.2.0-rc01
# androidx.cursoradapter:cursoradapter = 1.0.0
# androidx.customview:customview = 1.1.0
# androidx.customview:customview-poolingcontainer = 1.0.0
# androidx.databinding:baseAdapters = 8.9.1
# androidx.databinding:databindingKtx = 8.9.1
# androidx.databinding:library = 8.9.1
# androidx.databinding:viewbinding = 8.9.1
# androidx.datastore:datastore = 1.0.0
# androidx.datastore:datastore-preferences = 1.0.0
# androidx.documentfile:documentfile = 1.0.0
# androidx.drawerlayout:drawerlayout = 1.1.1
# androidx.dynamicanimation:dynamicanimation = 1.0.0
# androidx.emoji2:emoji2 = 1.3.0
# androidx.emoji2:emoji2-views-helper = 1.3.0
# androidx.exifinterface:exifinterface = 1.3.6
# androidx.fragment:fragment = 1.5.5
# androidx.fragment:fragment-ktx = 1.5.5
# androidx.interpolator:interpolator = 1.0.0
# androidx.legacy:legacy-support-core-ui = 1.0.0
# androidx.legacy:legacy-support-core-utils = 1.0.0
# androidx.legacy:legacy-support-v4 = 1.0.0

[versions]
agp = "8.7.3"
kotlin = "2.0.21"
coreKtx = "1.13.1"
appcompat = "1.7.1"
material = "1.6.1"
constraintlayout = "2.2.0-alpha13"
recyclerview = "1.4.0"
viewpager2 = "1.1.0-beta02"
composeBom = "2024.12.01"
activityCompose = "1.9.3"
lifecycle = "2.9.4"
room = "2.7.0"
work = "2.11.2"
coroutines = "1.9.0"
okhttp = "4.12.0"
retrofit = "2.11.0"
gson = "2.11.0"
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
viewpager2 = { group = "androidx.viewpager2", name = "viewpager2", version.ref = "viewpager2" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
lifecycle = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
room = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
work = { group = "androidx.work", name = "work-runtime-ktx", version.ref = "work" }
coroutines = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
gson = { group = "com.google.code.gson", name = "gson", version.ref = "gson" }
lottie = { group = "com.airbnb.android", name = "lottie", version.ref = "lottie" }
agora-rtc = { group = "io.agora.rtc", name = "full-sdk", version.ref = "agora" }
appsflyer = { group = "com.appsflyer", name = "af-android-sdk", version.ref = "appsflyer" }
mmkv = { group = "com.tencent", name = "mmkv", version.ref = "mmkv" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }

```
