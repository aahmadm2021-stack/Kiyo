# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.kiyo.mobile

- **إجمالي الكلاسات المحللة في DEX**: 26,564
- **ملفات Java المستخرجة داخل `gradle-scaffold/app/src/main/java/`**: 3,390
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, constraintlayout, core-ktx, coroutines, facebook-sdk, firebase-analytics, firebase-auth, firebase-core, firebase-messaging, glide, gson, hilt, lifecycle, lottie, material, mmkv, netease-nim, okhttp, recyclerview, retrofit, room, rxjava3, work

---

## 1. حزم التطبيق الأساسية (First-Party Packages)
| التصنيف / الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.kiyo.mobile) | 2261 |

---

## 2. مكتبات الطرف الثالث المعزولة (Third-Party SDKs)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Google / Firebase / Play Services | 6416 |
| Other / Partner Packages | 6155 |
| AndroidX / Jetpack | 2485 |
| NetEase IM (NIM) | 2326 |
| R8 / ProGuard Obfuscated Packages (a..zb) | 2265 |
| Media / Image / UI Libraries | 1680 |
| Kotlin / Coroutines | 1279 |
| Agora RTC / Voice / Video | 613 |
| Database / Storage (MMKV / Realm / SQLCipher) | 596 |
| Networking & Serialization (OkHttp / Retrofit / Gson) | 347 |
| AppsFlyer / Attribution / Analytics | 141 |

---

## 3. إصدارات المكتبات المستخرجة من `META-INF/*.version`
- `androidx.activity:activity` -> `1.7.0-beta02`
- `androidx.activity:activity-ktx` -> `1.7.0-beta02`
- `androidx.annotation:annotation-experimental` -> `1.1.0`
- `androidx.appcompat:appcompat` -> `1.4.2`
- `androidx.appcompat:appcompat-resources` -> `1.4.2`
- `androidx.arch.core:core-runtime` -> `task`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.8.0`
- `androidx.core:core-ktx` -> `1.3.2`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.databinding:baseAdapters` -> `8.1.0`
- `androidx.databinding:databindingKtx` -> `8.1.0`
- `androidx.databinding:library` -> `8.1.0`
- `androidx.databinding:viewbinding` -> `8.1.0`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.emoji2:emoji2` -> `1.0.0`
- `androidx.emoji2:emoji2-views-helper` -> `1.0.0`
- `androidx.exifinterface:exifinterface` -> `1.3.3`
- `androidx.fragment:fragment` -> `1.5.5`
- `androidx.fragment:fragment-ktx` -> `1.5.5`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.1.0`
- `androidx.lifecycle:lifecycle-livedata` -> `task`
- `androidx.lifecycle:lifecycle-livedata-core` -> `task`
- `androidx.lifecycle:lifecycle-livedata-core-ktx` -> `task`
- `androidx.lifecycle:lifecycle-process` -> `task`
- `androidx.lifecycle:lifecycle-runtime` -> `task`
- `androidx.lifecycle:lifecycle-runtime-ktx` -> `task`
- `androidx.lifecycle:lifecycle-service` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel-ktx` -> `task`
- `androidx.lifecycle:lifecycle-viewmodel-savedstate` -> `task`
- `androidx.loader:loader` -> `1.0.0`
- `androidx.localbroadcastmanager:localbroadcastmanager` -> `1.0.0`
- `androidx.media:media` -> `1.0.0`
- `androidx.print:print` -> `1.0.0`
- `androidx.profileinstaller:profileinstaller` -> `1.3.0`
- `androidx.recyclerview:recyclerview` -> `1.2.1`
- `androidx.room:room-runtime` -> `2.2.5`
- `androidx.savedstate:savedstate` -> `1.2.1`
- `androidx.savedstate:savedstate-ktx` -> `1.2.1`
- `androidx.slidingpanelayout:slidingpanelayout` -> `1.0.0`
- `androidx.sqlite:sqlite` -> `2.1.0`
- `androidx.sqlite:sqlite-framework` -> `2.1.0`
- `androidx.startup:startup-runtime` -> `1.1.1`
- `androidx.swiperefreshlayout:swiperefreshlayout` -> `1.1.0`
- `androidx.tracing:tracing` -> `1.0.0`
- `androidx.transition:transition` -> `1.2.0`
- `androidx.vectordrawable:vectordrawable` -> `1.1.0`
- `androidx.vectordrawable:vectordrawable-animated` -> `1.1.0`
- `androidx.versionedparcelable:versionedparcelable` -> `1.1.1`
- `androidx.viewpager:viewpager` -> `1.0.0`
- `androidx.viewpager2:viewpager2` -> `1.0.0`
- `androidx.work:work-runtime` -> `2.7.1`
- `com.google.android.material:material` -> `1.6.1`
- `com.google.dagger:dagger` -> `2.47`
- `com.google.dagger:dagger-lint-aar` -> `2.47`
- `com.google.dagger:hilt-android` -> `2.47`
- `com.google.dagger:hilt-core` -> `2.47`
- `kotlinx:coroutines:android` -> `1.6.4`
- `kotlinx:coroutines:core` -> `1.6.4`
- `kotlinx:coroutines:play:services` -> `1.6.4`


---

# خريطة المانيفست والشاشات والتنقل — com.kiyo.mobile

## 1. الصلاحيات (52)
- `android.permission.INTERNET`
- `android.permission.CHANGE_NETWORK_STATE`
- `android.permission.ACCESS_NETWORK_STATE`
- `android.permission.ACCESS_WIFI_STATE`
- `android.permission.NFC`
- `android.permission.MANAGE_ACCOUNTS`
- `android.permission.GET_ACCOUNTS`
- `android.permission.SYSTEM_ALERT_WINDOW`
- `android.permission.GET_TASKS`
- `android.permission.CHANGE_WIFI_STATE`
- `android.permission.WAKE_LOCK`
- `android.permission.RECEIVE_BOOT_COMPLETED`
- `android.permission.FLASHLIGHT`
- `android.permission.VIBRATE`
- `android.permission.READ_EXTERNAL_STORAGE`
- `android.permission.READ_MEDIA_AUDIO`
- `android.permission.READ_MEDIA_IMAGES`
- `android.permission.READ_MEDIA_VIDEO`
- `android.permission.WRITE_EXTERNAL_STORAGE`
- `android.permission.CAMERA`
- `android.permission.RECORD_AUDIO`
- `android.permission.READ_PHONE_STATE`
- `android.permission.BLUETOOTH`
- `android.permission.BLUETOOTH_ADMIN`
- `android.permission.BLUETOOTH_SCAN`
- `android.permission.BLUETOOTH_ADVERTISE`
- `android.permission.BLUETOOTH_CONNECT`
- `android.permission.MODIFY_AUDIO_SETTINGS`
- `android.permission.BROADCAST_STICKY`
- `android.permission.FOREGROUND_SERVICE`
- `android.permission.POST_NOTIFICATIONS`
- `com.kiyo.mobile.permission.C2D_MESSAGE`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.sec.android.provider.badge.permission.READ`
- `com.sec.android.provider.badge.permission.WRITE`
- `com.htc.launcher.permission.READ_SETTINGS`
- `com.htc.launcher.permission.UPDATE_SHORTCUT`
- `com.sonyericsson.home.permission.BROADCAST_BADGE`
- `com.sonymobile.home.permission.PROVIDER_INSERT_BADGE`
- `com.anddoes.launcher.permission.UPDATE_COUNT`
- `com.majeur.launcher.permission.UPDATE_BADGE`
- `com.huawei.android.launcher.permission.CHANGE_BADGE`
- `com.huawei.android.launcher.permission.READ_SETTINGS`
- `com.huawei.android.launcher.permission.WRITE_SETTINGS`
- `android.permission.READ_APP_BADGE`
- `com.oppo.launcher.permission.READ_SETTINGS`
- `com.oppo.launcher.permission.WRITE_SETTINGS`
- `me.everything.badger.permission.BADGE_COUNT_READ`
- `me.everything.badger.permission.BADGE_COUNT_WRITE`
- `com.android.vending.BILLING`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `com.google.android.gms.permission.AD_ID`

---

## 2. الشاشات (Activities — 104)
- `com.facebook.accountkit.ui.AccountKitActivity` (exported: `default` · launchMode=1)
- `com.facebook.FacebookActivity` (exported: `default`)
- `com.facebook.CustomTabActivity` (exported: `true` · actions=[android.intent.action.VIEW, android.intent.action.VIEW])
  - Deep Links: `@string/fb_login_protocol_scheme://`, `fbconnect://cct.com.kiyo.mobile`
- `com.kiyo.mobile.ui.RoomNotificationActivity` (exported: `true` · launchMode=0 · actions=[com.kiyo.mobile.ui.EmptyActivity, android.intent.action.VIEW])
- `com.kiyo.mobile.ui.launch.activity.SplashActivity` (exported: `true` · actions=[android.intent.action.MAIN, android.intent.action.VIEW, android.intent.action.VIEW])
  - Deep Links: `juxiao://kiyolive.app`, `juxiao://17zkc.app.link`, `juxiao://17zkc-alternate.app.link`, `https://kiyolive.app`, `https://17zkc.app.link`, `https://17zkc-alternate.app.link`, `https://res.kiyolive.com/front/share/share.html`, `https://kiyo.vchat-onlie.com/front/share/share.html`
- `com.soundcloud.android.crop.CropImageActivity` (exported: `default`)
- `com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity` (exported: `default`)
- `com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.ui.login.activity.PasswordLoginActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.ui.search.SearchActivity` (exported: `default`)
- `com.kiyo.mobile.ui.MainActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity` (exported: `default`)
- `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity` (exported: `default`)
- `com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity` (exported: `default`)
- `com.kiyo.mobile.ui.wallet.activity.WalletActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.SettingActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity` (exported: `default`)
- `com.kiyo.mobile.ui.message.activity.AttentionListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.message.activity.FriendsListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.AboutActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity` (exported: `default`)
- `com.kiyo.mobile.ui.web.activity.CommonWebViewActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomInviteActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomTopicActivity` (exported: `default` · launchMode=1)
- `com.kiyo.mobile.ui.me.bills.activity.BillsActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity` (exported: `default`)
- `com.kiyo.mobile.ui.message.activity.BlackListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.rank.activity.RankingChatListActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.ui.login.activity.LoginActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.room.RoomFrameActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity` (exported: `default`)
- `com.kiyo.mobile.ui.login.activity.CompleteInfoActivity` (exported: `default` · launchMode=2)
- `com.kiyo.mobile.ui.login.activity.SelectCountryActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.MedalListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.UserInfoActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity` (exported: `default`)
- `com.kiyo.mobile.ui.rank.activity.VideoRankListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.home.activity.RankListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.setting.activity.LanguageActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity` (exported: `default`)
- `com.kiyo.mobile.ui.message.activity.FansListActivity` (exported: `default`)
- `com.kiyo.mobile.ui.example.DebugToolActivity` (exported: `default`)
- `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity` (exported: `default`)
- `com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity` (exported: `default`)
- `com.kiyo.mobile.ui.message.activity.MessageSettingActivity` (exported: `default`)
- `com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity` (exported: `default`)
- `com.netease.nim.uikit.session.activity.PersonalChatActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.NormalTeamInfoActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity` (exported: `default`)
- `com.netease.nim.uikit.team.activity.TeamPropertySettingActivity` (exported: `default`)
- `com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity` (exported: `default`)
- `com.netease.nim.uikit.ait.selector.AitContactSelectorActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.PickImageActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.CropImageActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity` (exported: `default`)
- `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity` (exported: `default`)
- `com.netease.nim.uikit.session.activity.CaptureVideoActivity` (exported: `default`)
- `com.netease.nim.uikit.session.activity.WatchVideoActivity` (exported: `default`)
- `com.netease.nim.uikit.session.activity.WatchMessagePictureActivity` (exported: `default`)
- `com.onesignal.NotificationOpenedActivityHMS` (exported: `true` · actions=[android.intent.action.VIEW])
- `com.onesignal.PermissionsActivity` (exported: `false`)
- `com.onesignal.NotificationOpenedReceiver` (exported: `true`)
- `com.onesignal.NotificationOpenedReceiverAndroid22AndOlder` (exported: `true`)
- `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity` (exported: `true`)
- `com.blankj.utilcode.util.UtilsTransActivity4MainProcess` (exported: `false`)
- `com.blankj.utilcode.util.UtilsTransActivity` (exported: `false`)
- `com.facebook.CustomTabMainActivity` (exported: `default`)
- `com.google.firebase.auth.internal.GenericIdpActivity` (exported: `true` · launchMode=2 · actions=[android.intent.action.VIEW])
  - Deep Links: `genericidp://firebase.auth/`
- `com.google.firebase.auth.internal.RecaptchaActivity` (exported: `true` · launchMode=2 · actions=[android.intent.action.VIEW])
  - Deep Links: `recaptcha://firebase.auth/`
- `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` (exported: `false`)
- `com.google.android.gms.common.api.GoogleApiActivity` (exported: `false`)
- `com.android.billingclient.api.ProxyBillingActivity` (exported: `false`)
- `com.luck.picture.lib.basic.PictureSelectorSupporterActivity` (exported: `default`)
- `com.luck.picture.lib.basic.PictureSelectorTransparentActivity` (exported: `default`)
- `com.yalantis.ucrop.UCropActivity` (exported: `default`)
- `com.yalantis.ucrop.UCropMultipleActivity` (exported: `default`)

---

## 3. الخدمات والمستقبلات والمزودات (Services / Receivers / Providers)
- **Services (25)**:
  - `com.netease.nimlib.mixpush.fcm.FCMTokenService` (exported: `true` · actions=[com.google.firebase.INSTANCE_ID_EVENT])
  - `com.kiyo.mobile.service.FirebaseMessageService` (exported: `false` · actions=[com.google.firebase.MESSAGING_EVENT])
  - `com.netease.nimlib.service.NimService` (exported: `default`)
  - `com.netease.nimlib.service.NimService$Aux` (exported: `default`)
  - `com.netease.nimlib.job.NIMJobService` (exported: `true`)
  - `com.netease.nimlib.service.ResponseService` (exported: `default`)
  - `com.kiyo.mobile.service.DaemonService` (exported: `true`)
  - `com.onesignal.HmsMessageServiceOneSignal` (exported: `false` · actions=[com.huawei.push.action.MESSAGING_EVENT])
  - `com.onesignal.FCMIntentService` (exported: `false`)
  - `com.onesignal.FCMIntentJobService` (exported: `false`)
  - `com.onesignal.SyncService` (exported: `false`)
  - `com.onesignal.SyncJobService` (exported: `false`)
  - `com.blankj.utilcode.util.MessengerUtils$ServerService` (exported: `false` · actions=[com.kiyo.mobile.messenger])
  - `com.google.firebase.messaging.FirebaseMessagingService` (exported: `false` · actions=[com.google.firebase.MESSAGING_EVENT])
  - `com.google.firebase.components.ComponentDiscoveryService` (exported: `false`)
  - `com.google.android.gms.auth.api.signin.RevocationBoundService` (exported: `true`)
  - `com.google.android.gms.measurement.AppMeasurementService` (exported: `false`)
  - `com.google.android.gms.measurement.AppMeasurementJobService` (exported: `false`)
  - `androidx.work.impl.background.systemalarm.SystemAlarmService` (exported: `false`)
  - `androidx.work.impl.background.systemjob.SystemJobService` (exported: `true`)
  - `androidx.work.impl.foreground.SystemForegroundService` (exported: `false`)
  - `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` (exported: `false`)
  - `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` (exported: `false`)
  - `androidx.room.MultiInstanceInvalidationService` (exported: `false`)
  - `com.luck.picture.lib.service.ForegroundService` (exported: `default`)
- **Receivers (23)**:
  - `com.appsflyer.MultipleInstallBroadcastReceiver` (exported: `true` · actions=[com.android.vending.INSTALL_REFERRER])
  - `com.netease.nimlib.service.NimReceiver` (exported: `false` · actions=[android.intent.action.BOOT_COMPLETED, android.net.conn.CONNECTIVITY_CHANGE, android.net.conn.CONNECTIVITY_CHANGE])
  - `com.netease.nimlib.service.ResponseReceiver` (exported: `default`)
  - `com.kiyo.mobile.reciever.IncomingCallReceiver` (exported: `false` · actions=[android.intent.action.PHONE_STATE])
  - `com.kiyo.mobile.reciever.NotificationClickReceiver` (exported: `default`)
  - `com.onesignal.FCMBroadcastReceiver` (exported: `true` · actions=[com.google.android.c2dm.intent.RECEIVE])
  - `com.onesignal.NotificationDismissReceiver` (exported: `true`)
  - `com.onesignal.BootUpReceiver` (exported: `true` · actions=[android.intent.action.BOOT_COMPLETED, android.intent.action.QUICKBOOT_POWERON])
  - `com.onesignal.UpgradeReceiver` (exported: `true` · actions=[android.intent.action.MY_PACKAGE_REPLACED])
  - `com.google.firebase.iid.FirebaseInstanceIdReceiver` (exported: `true` · actions=[com.google.android.c2dm.intent.RECEIVE])
  - `com.google.android.gms.measurement.AppMeasurementReceiver` (exported: `false`)
  - `com.facebook.CurrentAccessTokenExpirationBroadcastReceiver` (exported: `false` · actions=[com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED])
  - `com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver` (exported: `false` · actions=[com.facebook.sdk.ACTION_CURRENT_AUTHENTICATION_TOKEN_CHANGED])
  - `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` (exported: `false`)
  - `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` (exported: `false` · actions=[android.intent.action.ACTION_POWER_CONNECTED, android.intent.action.ACTION_POWER_DISCONNECTED])
  - `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` (exported: `false` · actions=[android.intent.action.BATTERY_OKAY, android.intent.action.BATTERY_LOW])
  - `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` (exported: `false` · actions=[android.intent.action.DEVICE_STORAGE_LOW, android.intent.action.DEVICE_STORAGE_OK])
  - `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` (exported: `false` · actions=[android.net.conn.CONNECTIVITY_CHANGE])
  - `androidx.work.impl.background.systemalarm.RescheduleReceiver` (exported: `false` · actions=[android.intent.action.BOOT_COMPLETED, android.intent.action.TIME_SET, android.intent.action.TIMEZONE_CHANGED])
  - `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` (exported: `false` · actions=[androidx.work.impl.background.systemalarm.UpdateProxies])
  - `androidx.work.impl.diagnostics.DiagnosticsReceiver` (exported: `true` · actions=[androidx.work.diagnostics.REQUEST_DIAGNOSTICS])
  - `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` (exported: `false`)
  - `androidx.profileinstaller.ProfileInstallReceiver` (exported: `true` · actions=[androidx.profileinstaller.action.INSTALL_PROFILE, androidx.profileinstaller.action.SKIP_FILE, androidx.profileinstaller.action.SAVE_PROFILE])
- **Providers (10)**:
  - `androidx.core.content.FileProvider` (exported: `false` · authorities=com.kiyo.mobile.fileprovider)
  - `com.netease.nimlib.ipc.NIMContentProvider` (exported: `false` · authorities=com.kiyo.mobile.ipc.provider)
  - `com.netease.nim.uikit.common.media.picker.model.GenericFileProvider` (exported: `false` · authorities=com.kiyo.mobile.generic.file.provider)
  - `com.facebook.accountkit.internal.AccountKitInitProvider` (exported: `false` · authorities=com.kiyo.mobile.AccountKitInitialization)
  - `com.blankj.utilcode.util.UtilsFileProvider` (exported: `false` · authorities=com.kiyo.mobile.utilcode.fileprovider)
  - `com.google.firebase.provider.FirebaseInitProvider` (exported: `false` · authorities=com.kiyo.mobile.firebaseinitprovider)
  - `com.facebook.internal.FacebookInitProvider` (exported: `false` · authorities=com.kiyo.mobile.FacebookInitProvider)
  - `androidx.startup.InitializationProvider` (exported: `false` · authorities=com.kiyo.mobile.androidx-startup)
  - `com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider` (exported: `false` · authorities=com.kiyo.mobile.ipc.provider.preference)
  - `com.luck.picture.lib.basic.PictureFileProvider` (exported: `false` · authorities=com.kiyo.mobile.luckProvider)

---

## 4. شاشات الـ Fragments والنوافذ الفرعية
- **Fragments (80)**: `cc.taylorzhang.fragmentvisibility.VisibilityFragment`, `com.jph.takephoto.app.TakePhotoMvpFragment`, `com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment`, `com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment`, `com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment`, `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment`, `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment`, `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment`, `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment`, `com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment`, `com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment`, `com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment`, `com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment`, `com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment`, `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment`, `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment`, `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment`, `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment`, `com.kiyo.mobile.room.dialog.InputPwdDialogFragment`, `com.kiyo.mobile.room.dialog.PersonalChatFragment`, `com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment`, `com.kiyo.mobile.room.egg.fragment.PlantRankListFragment`, `com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment`, `com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment`, `com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment`, `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity`, `com.kiyo.mobile.ui.example.lazyFragment.RankFirstVisibilityFragment`, `com.kiyo.mobile.ui.example.lazyFragment.RankSecondVisibilityFragment`, `com.kiyo.mobile.ui.example.lazyFragment.a`, `com.kiyo.mobile.ui.example.lazyFragment.b`, `com.kiyo.mobile.ui.example.lazyFragment.c`, `com.kiyo.mobile.ui.example.lazyFragment.d`, `com.kiyo.mobile.ui.home.fragment.country.ContinentsDetailInfoFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerAttentionStreamFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerMainStreamFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerNationStreamFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment`, `com.kiyo.mobile.ui.home.fragment.live.LivePagerTagStreamFragment`, `com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment`
- **Dialogs / BottomSheets (60)**: `com.jzxiang.pickerview.TimePickerDialog`, `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog`, `com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog`, `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog`, `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog`, `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog`, `com.kiyo.mobile.room.avroom.dialog.apply.a`, `com.kiyo.mobile.room.avroom.dialog.apply.b`, `com.kiyo.mobile.room.avroom.dialog.apply.c`, `com.kiyo.mobile.room.avroom.dialog.apply.d`, `com.kiyo.mobile.room.avroom.dialog.apply.e`, `com.kiyo.mobile.room.avroom.dialog.apply.f`, `com.kiyo.mobile.room.avroom.dialog.apply.g`, `com.kiyo.mobile.room.avroom.dialog.apply.h`, `com.kiyo.mobile.room.avroom.dialog.apply.i`, `com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog`, `com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog`, `com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog`, `com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog`, `com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog`, `com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog`, `com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog`, `com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog`, `com.kiyo.mobile.room.avroom.dialog.game.a`, `com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog`, `com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog`, `com.kiyo.mobile.room.avroom.dialog.micromode.a`, `com.kiyo.mobile.room.avroom.dialog.micromode.b`, `com.kiyo.mobile.room.avroom.dialog.micromode.c`, `com.kiyo.mobile.room.avroom.dialog.micromode.d`

---

## 5. مسارات الانتقال المكتشفة في الكود (Intent / Screen Transitions — 70)
- `n3.h -> FacebookActivity`
- `v2.f -> CurrentAccessTokenExpirationBroadcastReceiver`
- `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity -> ScanLocalMusicListActivity`
- `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity -> MusicPlayerListActivity`
- `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity -> AudioRoomBlackListActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity -> RoomFinishedActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity -> RoomManagerListActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog -> RoomPersonalChatDialog`
- `com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity -> RoomPlayTipActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity -> CustomRoomBackgroundActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity -> RoomSelectBackgroundActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity -> RoomSettingsActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity -> RoomSettingsByAudienceActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomTopicActivity -> RoomTopicActivity`
- `com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity -> VideoRoomMasterFinishedActivity`
- `com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity -> RoomLuckyBagRecordActivity`
- `com.kiyo.mobile.room.avroom.other.p -> RoomFrameActivity`
- `com.kiyo.mobile.service.DaemonService -> NotificationClickReceiver`
- `com.kiyo.mobile.service.DaemonService -> DaemonService`
- `com.kiyo.mobile.ui.MainActivity -> CommonWebViewActivity`
- `com.kiyo.mobile.ui.MainActivity -> MainActivity`
- `com.kiyo.mobile.ui.RoomNotificationActivity -> RoomNotificationActivity`
- `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity -> DebugLazyFragmentActivity`
- `com.kiyo.mobile.ui.home.activity.RankListActivity -> RankListActivity`
- `com.kiyo.mobile.ui.launch.activity.SplashActivity -> CompleteInfoActivity`
- `com.kiyo.mobile.ui.launch.activity.SplashActivity -> MainActivity`
- `com.kiyo.mobile.ui.launch.activity.SplashActivity -> LoginActivity`
- `com.kiyo.mobile.ui.launch.activity.SplashActivity -> SplashActivity`
- `com.kiyo.mobile.ui.login.activity.LoginActivity -> LoginActivity`
- `com.kiyo.mobile.ui.login.activity.PasswordLoginActivity -> PasswordLoginActivity`
- `com.kiyo.mobile.ui.login.activity.SelectCountryActivity -> SelectCountryActivity`
- `com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity -> VerificationLoginAuthActivity`
- `com.kiyo.mobile.ui.me.bills.activity.BillsActivity -> BillsActivity`
- `com.kiyo.mobile.ui.me.setting.activity.AboutActivity -> AboutActivity`
- `com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity -> FeedbackActivity`
- `com.kiyo.mobile.ui.me.setting.activity.LanguageActivity -> LanguageActivity`
- `com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity -> ResetBindPhoneActivity`
- `com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity -> ResetPwdActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity -> DressUpMallActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity -> DressUpMallBackpackActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity -> GiveAwayGoodsActivity`
- `com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity -> GiftWallStateEditActivity`
- `com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity -> InvitationDivisionActivity`
- `com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity -> InvitationPeopleActivity`
- `com.kiyo.mobile.ui.me.user.activity.MedalListActivity -> MedalListActivity`
- `com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity -> ModifyUserInfoActivity`
- `com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity -> ShareToFansActivity`
- `com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity -> ShareToFriendsActivity`
- `com.kiyo.mobile.ui.me.user.activity.UserInfoActivity -> UserInfoActivity`
- `com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity -> UserInfoModifyActivity`
- `com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity -> WatchLiveListActivity`
- `com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity -> BinderPhoneActivity`
- `com.kiyo.mobile.ui.me.wallet.fragment.MineFragment -> UserInvitationActivity`
- `com.kiyo.mobile.ui.me.wallet.fragment.MineFragment -> FansListActivity`
- `com.kiyo.mobile.ui.me.wallet.fragment.MineFragment -> WalletActivity`
- `com.kiyo.mobile.ui.message.fragment.MessageListFragment -> MessageSettingActivity`
- `com.kiyo.mobile.ui.rank.activity.RankingChatListActivity -> RankingChatListActivity`
- `com.kiyo.mobile.ui.rank.activity.VideoRankListActivity -> VideoRankListActivity`
- `com.kiyo.mobile.ui.search.SearchActivity -> SearchActivity`
- `com.kiyo.mobile.ui.wallet.activity.WalletActivity -> WalletActivity`
- `com.kiyo.mobile.ui.web.activity.CommonWebViewActivity -> CommonWebViewActivity`
- `com.kiyo.mobile.utils.j -> ForgetPasswordActivity`
- `com.kiyo.mobile.utils.j -> SettingActivity`
- `com.onesignal.PermissionsActivity -> PermissionsActivity`
- `com.onesignal.FCMBroadcastReceiver -> FCMIntentJobService`
- `com.kiyo.mobile.service.FirebaseMessageService -> SplashActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomInviteActivity -> RoomInviteActivity`
- `com.kiyo.mobile.ui.message.activity.AttentionListActivity -> AttentionListActivity`
- `com.kiyo.mobile.ui.message.activity.BlackListActivity -> BlackListActivity`
- `com.kiyo.mobile.ui.message.activity.FriendsListActivity -> FriendsListActivity`


---

# خريطة الـ APIs، نماذج البيانات، وقواعد التخزين — com.kiyo.mobile

## 1. روابط الـ API و WebSocket المكتشفة (11)
### أ) روابط الخلفية المحتملة للتطبيق (8)
- `http://`
- `https://`
- `https://api.onesignal.com/`
- `https://graph-video.%s`
- `https://graph.%s`
- `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- `https://res.kiyolive.com/`
- `https://www.baidu.com/`

### ب) روابط WebSocket (0)
- لا توجد اتصالات ws/wss

### ج) روابط SDKs والخدمات الخارجية (3)
- `https://.facebook.com`
- `https://facebook.com`
- `https://kiyo-bd32a-default-rtdb.firebaseio.com`

---

## 2. واجهات Retrofit / HTTP API (0)
_لم تُرصد واجهات Retrofit بـ `@GET/@POST` (قد يعتمد التطبيق على OkHttp المباشر أو بروتوكول ثنائي/IM مثل NIM/Protobuf)._

---

## 3. نماذج البيانات والـ DTOs (0)
_لم تُرصد حقول `@SerializedName` / `@Json` في كلاسات التطبيق._

---

## 4. قواعد البيانات المحلية (Room & SQLite — 39)


### استعلامات SQL المباشرة:
- `SELECT name FROM sqlite_master WHERE type = 'trigger'`
- `INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)`
- `SELECT work_spec_id FROM dependency WHERE prerequisite_id=?`
- `SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)`
- `SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?`
- `INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)`
- `SELECT long_value FROM Preference where `key`=?`
- `INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)`
- `SELECT DISTINCT work_spec_id FROM SystemIdInfo`
- `SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?`
- `INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)`
- `DELETE FROM SystemIdInfo where work_spec_id=?`
- `SELECT name FROM workname WHERE work_spec_id=?`
- `INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)`
- `INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)`
- `DELETE from WorkProgress where work_spec_id=?`
- `DELETE FROM WorkProgress`
- `SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?`
- `INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)`
- `Select Data Error, Please try again later !`
- `BEGIN TRANSACTION;`
- `CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);`
- `INSERT INTO cached_unique_outcome(`
- ` SELECT `
- `UPDATE cached_unique_outcome SET channel_type = '`
- `COMMIT;`
- `INSERT INTO outcome_backup SELECT `
- `DROP TABLE outcome;`
- `CREATE TABLE outcome (_id INTEGER PRIMARY KEY,session TEXT,notification_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);`
- `INSERT INTO outcome (`
- `DROP TABLE outcome_backup;`
- `CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT);`
- `INSERT INTO outcome(`
- `UPDATE notification SET expire_time = created_time + 259200;`
- `CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);`
- `CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);`
- `CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);`
- `CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);`
- `SELECT name FROM sqlite_master WHERE type='table'`

---

## 5. مفاتيح التخزين المحلي (SharedPreferences / MMKV — 120)
- `format`
- `type`
- `language`
- `codec_name`
- `codec_profile`
- `codec_profile_id`
- `codec_level`
- `codec_long_name`
- `channel_layout`
- `productId`
- `com.facebook.internal.SKU_DETAILS`
- `com.facebook.internal.PURCHASE`
- `purchaseToken`
- `INAPP_CONTINUATION_TOKEN`
- `com.facebook.internal.iap.PRODUCT_DETAILS`
- `com.google.android.play.billingclient.version`
- `ip_list`
- `srt_template`
- `scdn`
- `template`
- `report_url`
- `third_party_host`
- `8.8.8.8`
- `ip`
- `purchaseTime`
- `price_currency_code`
- `com.facebook.appevents.SessionInfo.sessionId`
- `com.facebook.sdk.appEventPreferences`
- `fb_mobile_launch_source`
- `fb_mobile_pckg_fp`
- `fb_mobile_app_cert_hash`
- `fb_mobile_time_between_sessions`
- `com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage`
- `event`
- `app_id`
- `custom_events`
- `SUGGESTED_EVENTS_HISTORY`
- `com.facebook.internal.SUGGESTED_EVENTS_HISTORY`
- `event_name`
- `metadata`
- `UTF-8`
- `action_id`
- `error_description`
- `error_type`
- `UserCanceled`
- `com.facebook.platform.status.ERROR_TYPE`
- `com.facebook.platform.status.ERROR_DESCRIPTION`
- `com.facebook.platform.extra.APPLICATION_ID`
- `com.facebook.platform.extra.NONCE`
- `action`
- `bridge_args`
- `method_results`
- `com.facebook.sdk.DataProcessingOptions`
- `data_processing_options`
- `fields`
- `access_token`
- `redirect_uri`
- `fbconnect://chrome_os_success`
- `display`
- `touch`
- `client_id`
- `sdk`
- `error`
- `error_msg`
- `error_message`
- `error_code`
- `EXTRA_WORK_SPEC_ID`
- `com.facebook.AccessTokenManager.SharedPreferences`
- `com.facebook.AccessTokenManager.CachedAccessToken`
- `com.facebook.ProfileManager.CachedProfile`
- `grant_type`
- `access_token,expires_at,expires_in,data_access_expiration_time,graph_domain`
- `permission,status`
- `com.facebook.AuthenticationTokenManager.SharedPreferences`
- `com.facebook.AuthenticationManager.CachedAuthenticationToken`
- `advertiser_id`
- `auto_event_setup_enabled`
- `com.facebook.sdk.USER_SETTINGS`
- `SchemeWarning`
- `You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest`
- `com.facebook.SharedPreferencesTokenCachingStrategy.DEFAULT_KEY`
- `{}`
- `valueType`
- `enumType`
- `com.facebook.TokenCachingStrategy.ApplicationId`
- `com.facebook.TokenCachingStrategy.Token`
- `com.facebook.appevents.AnalyticsUserIDStore.userID`
- `device_token`
- `install_referrer`
- `_is_suggested_event`
- `1`
- `_button_text`
- `fb_currency`
- `anonymousAppDeviceGUID`
- `com.facebook.appevents.UserDataStore.userData`
- `com.facebook.appevents.UserDataStore.internalUserData`
- `_valueToSum`
- `_is_fb_codeless`
- `device_session_id`
- `extinfo`
- `tree`
- `app_version`
- `platform`
- `android`
- `request_type`
- `androidx.work.util.id`
- `androidx.work.util.preferences`
- `name`
- `@#&=*+-_.,:!?()/~'%;$`
- `device_id.xml`
- `device_id`
- `android_id`
- `account`
- `QUERY_UID`
- `ROOM_ID`
- `GIFT_URL`
- `getAccount(...)`
- `ROOM_COVER`
- `title`
- `okLabel`

---

## 6. معرفات الخدمات و BuildConfig (45)
### Manifest `<meta-data>`:
- `com.google.firebase.messaging.default_notification_color` = `@color/black`
- `com.google.firebase.messaging.default_notification_icon` = `@mipmap/ic_launcher`
- `io.branch.sdk.BranchKey` = `key_li***vsRx`
- `io.branch.sdk.BranchKey.test` = `key_te***ryLP`
- `com.facebook.sdk.ApplicationId` = `@string/facebook_app_id`
- `com.facebook.accountkit.ApplicationName` = `@string/app_name`
- `com.facebook.accountkit.ClientToken` = `@strin***cret`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/file_paths`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/provider_paths`
- `com.huawei.hms.client.appid` = `appid=106785379`
- `com.huawei.hms.client.cpid` = `cpid=30086000596310428`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/util_code_provider_paths`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.android.gms.version` = `@integer/google_play_services_version`
- `com.bumptech.glide.integration.okhttp3.OkHttpGlideModule` = `GlideModule`
- `androidx.work.WorkManagerInitializer` = `androidx.startup`
- `androidx.emoji2.text.EmojiCompatInitializer` = `androidx.startup`
- `androidx.lifecycle.ProcessLifecycleInitializer` = `androidx.startup`
- `androidx.profileinstaller.ProfileInstallerInitializer` = `androidx.startup`
- `com.google.android.play.billingclient.version` = `6.0.0`
- `backend:com.google.android.datatransport.cct.CctBackendFactory` = `cct`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/ps_file_paths`
- `com.android.dynamic.apk.fused.modules` = `base`
- `com.android.stamp.source` = `https://play.google.com/store`
- `com.android.stamp.type` = `STAMP_TYPE_STANDALONE_APK`
- `com.android.vending.splits` = `@xml/splits0`
- `com.android.vending.derived.apk.id` = `2`

### حقول BuildConfig:
- `com.juxiao.library_utils.BuildConfig.APPLICATION_ID`
- `com.juxiao.library_utils.BuildConfig.BUILD_TYPE`
- `com.juxiao.library_utils.BuildConfig.DEBUG`
- `com.juxiao.library_utils.BuildConfig.FLAVOR`
- `com.juxiao.library_utils.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.juxiao.library_utils.BuildConfig.VERSION_CODE`
- `com.juxiao.library_utils.BuildConfig.VERSION_NAME`
- `com.onesignal.BuildConfig.BUILD_TYPE`
- `com.onesignal.BuildConfig.DEBUG`
- `com.onesignal.BuildConfig.LIBRARY_PACKAGE_NAME`


---

# تقرير المكتبات الأصلية وواجهات JNI — com.kiyo.mobile

- **عدد ملفات `.so` في الحزمة**: 44
- **عدد دوال `native` المصرح بها في DEX**: 58
- **استدعاءات `System.loadLibrary` المرصودة**: 6

---

## 1. قائمة المكتبات الأصلية (`lib/<abi>/*.so`)
### `lib/arm64-v8a/libagora_ci_extension.so` (arm64-v8a · 1895.8 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora_fdkaac.so` (arm64-v8a · 494.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora_mpg123.so` (arm64-v8a · 170.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora-core.so` (arm64-v8a · 490.9 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · 1452.3 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · 16721.9 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · 222.1 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · 194.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libBugly.so` (arm64-v8a · 186.2 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · 1034.1 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · 10844.9 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libconscrypt_jni.so` (arm64-v8a · 2078.3 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · 8470.1 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · 1558.4 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/liblinkvPlayer.so` (arm64-v8a · 6492.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · 329.8 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · 471.8 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libndk-safetychecker.so` (arm64-v8a · 5.7 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libndklib-kiyo.so` (arm64-v8a · 9.7 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · 1243.9 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/librealm-jni.so` (arm64-v8a · 8481.7 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · 90.8 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora_ci_extension.so` (armeabi-v7a · 1376.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora_fdkaac.so` (armeabi-v7a · 338.0 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora_mpg123.so` (armeabi-v7a · 142.0 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora-core.so` (armeabi-v7a · 290.2 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora-ffmpeg.so` (armeabi-v7a · 1638.9 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora-rtc-sdk.so` (armeabi-v7a · 13006.1 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libagora-soundtouch.so` (armeabi-v7a · 105.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libBugly_Native.so` (armeabi-v7a · 178.0 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libBugly.so` (armeabi-v7a · 161.7 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libc++_shared.so` (armeabi-v7a · 641.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libCNamaSDK.so` (armeabi-v7a · 7022.2 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libconscrypt_jni.so` (armeabi-v7a · 1246.0 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libfuai.so` (armeabi-v7a · 5536.7 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libhigh_available_android.so` (armeabi-v7a · 773.8 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/liblinkvPlayer.so` (armeabi-v7a · 4689.3 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libmarsxlog.so` (armeabi-v7a · 89.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libmmkv.so` (armeabi-v7a · 274.6 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libndk-safetychecker.so` (armeabi-v7a · 9.4 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libndklib-kiyo.so` (armeabi-v7a · 13.5 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libne_audio.so` (armeabi-v7a · 735.4 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/librealm-jni.so` (armeabi-v7a · 5755.2 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

### `lib/armeabi-v7a/libtraceroute.so` (armeabi-v7a · 68.2 KB)
- لا توجد رموز `Java_*` ظاهرة في المعاينة السريعة

---

## 2. نقاط التحميل في Java/Kotlin (`System.loadLibrary`)
- `i4.d` calls `System.loadLibrary("p0")`
- `com.juxiao.kiyo.JniUtils` calls `System.loadLibrary("ndklib-kiyo")`
- `com.juxiao.library_utils.log.XLogProxy` calls `System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy` calls `System.loadLibrary("marsxlog")`
- `com.juxiao.safetychecker.safe.SafetyChecker` calls `System.loadLibrary("ndk-safetychecker")`
- `com.linkv.player.lvplayer.LinkvPlayer` calls `System.loadLibrary("linkvPlayer")`

---

## 3. الدوال الأصلية (`native` JNI Declarations)
- `com.juxiao.kiyo.JniUtils` -> `native getAk(Object): String`
- `com.juxiao.kiyo.JniUtils` -> `native getAkIv(Object): String`
- `com.juxiao.kiyo.JniUtils` -> `native getDk(Object): String`
- `com.juxiao.safetychecker.safe.SafetyChecker` -> `native checkHook(): boolean`
- `com.linkv.player.IjkMediaPlayer` -> `native _getAudioCodecInfo(): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _getBestIP(): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _getColorFormatName(int): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _getDetectVer(): int`
- `com.linkv.player.IjkMediaPlayer` -> `native _getIpByIndex(int): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _getIpNum(): int`
- `com.linkv.player.IjkMediaPlayer` -> `native _getLoopCount(): int`
- `com.linkv.player.IjkMediaPlayer` -> `native _getMediaMeta(): android.os.Bundle`
- `com.linkv.player.IjkMediaPlayer` -> `native _getPropertyFloat(int, float): float`
- `com.linkv.player.IjkMediaPlayer` -> `native _getPropertyLong(int, long): long`
- `com.linkv.player.IjkMediaPlayer` -> `native _getVideoCodecInfo(): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _ipDetect(String, int, int, int, int, int, int, int): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _needIpDetect(boolean): boolean`
- `com.linkv.player.IjkMediaPlayer` -> `native _pause(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _release(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _reset(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setAndroidIOCallback(com.linkv.player.misc.IAndroidIO): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setBestIp(String): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setDataSource(com.linkv.player.misc.IMediaDataSource): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setDataSource(String, String[], String[]): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setDataSourceFd(int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setFrameAtTime(String, long, long, int, int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setLoopCount(int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setOption(int, String, long): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setOption(int, String, String): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setPropertyFloat(int, float): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setPropertyLong(int, long): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setStreamSelected(int, boolean): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setVideoSurface(android.view.Surface): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _start(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _stop(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_finalize(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_init(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_message_loop(Object): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_profileBegin(String): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_profileEnd(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_setLogLevel(int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native native_setup(Object): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _getStreamUrl(String): String`
- `com.linkv.player.IjkMediaPlayer` -> `native _prepareAsync(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setForceDisplay(): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setMaxCache(int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setMute(int): void`
- `com.linkv.player.IjkMediaPlayer` -> `native _setPlayCache(int): int`
- `com.linkv.player.IjkMediaPlayer` -> `native _setStreanLatency(int, long): void`
- `com.linkv.player.IjkMediaPlayer` -> `native getAudioSessionId(): int`
- `com.linkv.player.IjkMediaPlayer` -> `native getCurrentPosition(): long`
- `com.linkv.player.IjkMediaPlayer` -> `native getCurrentTime(): double`
- `com.linkv.player.IjkMediaPlayer` -> `native getDuration(): long`
- `com.linkv.player.IjkMediaPlayer` -> `native getLastFrame(byte[]): int`
- `com.linkv.player.IjkMediaPlayer` -> `native isPlaying(): boolean`
- `com.linkv.player.IjkMediaPlayer` -> `native seekTo(long): void`
- `com.linkv.player.IjkMediaPlayer` -> `native setVolume(float, float): void`
- `com.linkv.player.ffmpeg.FFmpegApi` -> `native av_base64_encode(byte[]): String`
