# خريطة المانيفست والشاشات وإعداداتها الكاملة والتنقل — com.kiyo.mobile

- **شاشة البداية (Launcher Activity)**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Application Class**: `com.kiyo.mobile.KiyoLiveApplication`
- **App Theme الافتراضي**: `@style/MyMaterialTheme`

## 1. الصلاحيات (58)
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
- `android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.google.android.gms.permission.AD_ID`
- `com.android.vending.BILLING`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `android.permission.ACCESS_ADSERVICES_ATTRIBUTION`
- `android.permission.ACCESS_ADSERVICES_AD_ID`
- `android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE`
- `android.permission.ACCESS_ADSERVICES_TOPICS`
- `com.google.android.providers.gsf.permission.READ_GSERVICES`
- `com.kiyo.mobile.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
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

## 2. الشاشات وإعدادات المانيفست الكاملة (Activities — 114)
| الشاشة (Activity) | Theme | LaunchMode | Orientation | SoftInput | ConfigChanges | Exported | DeepLinks |
| --- | --- | --- | --- | --- | --- | --- | --- |
| `com.kiyo.mobile.ui.launch.activity.SplashActivity` **(LAUNCHER)** | `@style/SplashTheme` | standard | portrait | - | - | true | juxiao://, https://kiyolive.app, https://, https://res.kiyolive.com/front/share/share.html, https://kiyo.vchat-onlie.com/front/share/share.html |
| `com.kiyo.mobile.room.RoomFrameActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | stateHidden|adjustResize | - | default | - |
| `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity` | `@style/MyTranslucentTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomInviteActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog` | `@style/RoomChatDialog` | singleTask | portrait | adjustPan | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity` | `@style/MyDefaultMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.RoomTopicActivity` | `@style/MyWhiteMaterialTheme` | singleTop | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.room.gift.activity.SendGiftActivity` | `@style/AppTheme.NoActionBar.Transparent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.kiyo.mobile.ui.MainActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | adjustPan | keyboardHidden|orientation|screenSize | default | - |
| `com.kiyo.mobile.ui.RoomNotificationActivity` | `@style/AppTheme.NoActionBar.Transparent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.kiyo.mobile.ui.ThemePreViewActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.example.DebugToolActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.find.activity.FindExerciseActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.find.activity.GiftBroadcastListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.find.activity.GiftBroadcastRecordListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.home.activity.RankListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity` | `@style/MyMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.BinderAccountActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.BinderPhoneActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.CompleteInfoActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.LoginActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.PasswordLoginActivity` | `@style/MyWhiteMaterialTheme` | singleTask | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.ResetBindPhoneActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.ResetPwdActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.SelectCountryActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.bills.activity.BillsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.setting.activity.AboutActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.setting.activity.LanguageActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.setting.activity.SettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.setting.activity.TestDomainActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.MedalListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.UserInfoActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.UserJoinAgencyActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.AttentionListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.BlackListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.FansListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.FriendsListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.MessageSettingActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.message.activity.VisitorsListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.rank.activity.RankingChatListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.rank.activity.VideoRankListActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.search.SearchActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.wallet.activity.WalletActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity` | `@style/AppTheme.NoActionBar.Transparent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | true | - |
| `com.kiyo.mobile.ui.web.activity.CommonWebViewActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | adjustPan | keyboardHidden|screenSize | default | - |
| `com.android.billingclient.api.ProxyBillingActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity` | `@style/ActivityTranslucent` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.blankj.utilcode.util.UtilsTransActivity4MainProcess` | `@style/ActivityTranslucent` | standard | unspecified | stateAlwaysHidden | keyboardHidden|orientation|screenSize | false | - |
| `com.jakewharton.processphoenix.ProcessPhoenix` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.luck.picture.lib.basic.PictureSelectorSupporterActivity` | `@style/Base.Theme.NoActionBar` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.luck.picture.lib.basic.PictureSelectorTransparentActivity` | `@style/Picture.Theme.Translucent` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.netease.nim.uikit.ait.selector.AitContactSelectorActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.CropImageActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickImageActivity` | `@style/MyTranslucentTheme` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumActivity` | `@style/MyWhiteMaterialTheme` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PickerAlbumPreviewActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromCameraActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.common.media.picker.activity.PreviewImageFromLocalActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.contact_selector.activity.ContactSelectActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustPan | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.CaptureVideoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.PersonalChatActivity` | `@style/AppTheme.NewNoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.session.activity.WatchMessagePictureActivity` | `@style/MyBlackMaterialTheme` | standard | unspecified | - | keyboardHidden | default | - |
| `com.netease.nim.uikit.session.activity.WatchVideoActivity` | `@style/DarkTheme` | standard | unspecified | - | keyboardHidden|orientation|screenSize | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamAnnounceActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamCreateAnnounceActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamMemberInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.AdvancedTeamNicknameActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.NormalTeamInfoActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.netease.nim.uikit.team.activity.TeamPropertySettingActivity` | `@style/AppTheme.NoActionBar` | standard | portrait | stateHidden|adjustResize | keyboardHidden|orientation | default | - |
| `com.soundcloud.android.crop.CropImageActivity` | `@style/MyBlackMaterialTheme` | standard | portrait | - | - | default | - |
| `com.yalantis.ucrop.UCropActivity` | `@style/Theme.AppCompat.Light.NoActionBar` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `com.yalantis.ucrop.UCropMultipleActivity` | `@style/Theme.AppCompat.Light.NoActionBar` | standard | portrait | - | keyboardHidden|orientation|screenSize | default | - |
| `androidx.credentials.playservices.HiddenActivity` | `@style/Theme.Hidden` | standard | unspecified | - | keyboardHidden|orientation|screenLayout|screenSize | false | - |
| `com.facebook.CustomTabActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | true | @string/fb_login_protocol_scheme://, fbconnect://cct.com.kiyo.mobile |
| `com.facebook.CustomTabMainActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | default | - |
| `com.facebook.FacebookActivity` | `@style/com_facebook_activity_theme` | standard | unspecified | - | keyboard|keyboardHidden|orientation|screenLayout|screenSize | default | - |
| `com.facebook.accountkit.ui.AccountKitActivity` | `@style/Theme.AccountKit` | singleTop | unspecified | adjustResize | - | default | - |
| `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity` | `@style/MyMaterialTheme` | standard | unspecified | - | - | true | - |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.gms.common.api.GoogleApiActivity` | `@android:style/Theme.Translucent.NoTitleBar` | standard | unspecified | - | - | false | - |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `@style/Theme.PlayCore.Transparent` | standard | unspecified | - | - | false | - |
| `com.google.firebase.auth.internal.GenericIdpActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | genericidp://firebase.auth/ |
| `com.google.firebase.auth.internal.RecaptchaActivity` | `@android:style/Theme.Translucent.NoTitleBar` | singleTask | unspecified | - | - | true | recaptcha://firebase.auth/ |

## 3. هيكل احتواء الشاشات (Parent Activity -> Tabs / Child Fragments -> Dialogs)
- **`BaseMvpActivity`**
  - Hosted Tabs / Child Fragments: `NetworkErrorFragment`
- **`CommonWebViewActivity`**
  - Owned Dialogs / BottomSheets: `ShareDialog`
- **`InvitationPeopleActivity`**
  - Owned Dialogs / BottomSheets: `ShareDialog`
- **`UserInvitationActivity`**
  - Owned Dialogs / BottomSheets: `ShareDialog`
- **`PersonalChatFragment`**
  - Hosted Tabs / Child Fragments: `MessageFragment`
- **`RecentListFragment`**
  - Hosted Tabs / Child Fragments: `RecentContactsFragment`
- **`AudioPkCreatePkDialogFragment`**
  - Owned Dialogs / BottomSheets: `AudioPkRankListInDialogAdapter`
- **`AudioRoomDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`
- **`BillBaseMvpFragment`**
  - Owned Dialogs / BottomSheets: `BillFilterPopupItemAdapter`
- **`MessageListFragment`**
  - Owned Dialogs / BottomSheets: `CustomAlertDialog`
- **`RoomGameDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`
- **`VideoRoomMasterDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`
- **`VideoRoomMasterMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`
- **`VideoRoomSlaveDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`
- **`VideoRoomSlaveMultiDetailFragment`**
  - Owned Dialogs / BottomSheets: `RoomFunctionDialog`

## 4. خرائط التنقل (`res/navigation/*.xml` و Jetpack Compose)
_لا توجد ملفات Navigation Graph (`res/navigation/*.xml`)_


## 5. قوائم التنقل (`res/menu/*.xml` — 2)
- `res/menu/contacts_search_menu.xml`: @string/search
- `res/menu/ucrop_menu_activity.xml`: @string/ucrop_menu_crop

## 6. الخدمات والمستقبلات والمزودات
- **Services (23)**: `com.netease.nimlib.mixpush.fcm.FCMTokenService`, `com.kiyo.mobile.service.FirebaseMessageService`, `com.netease.nimlib.service.NimService`, `com.netease.nimlib.service.NimService$Aux`, `com.netease.nimlib.job.NIMJobService`, `com.netease.nimlib.service.ResponseService`, `com.kiyo.mobile.service.DaemonService`, `com.luck.picture.lib.service.ForegroundService`, `com.google.firebase.messaging.FirebaseMessagingService`, `com.google.firebase.components.ComponentDiscoveryService`, `com.google.firebase.sessions.SessionLifecycleService`, `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery`, `com.netease.nimlib.push.net.HeartbeatService`, `androidx.credentials.playservices.CredentialProviderMetadataHolder`, `com.blankj.utilcode.util.MessengerUtils$ServerService`, `com.google.android.gms.measurement.AppMeasurementService`, `com.google.android.gms.measurement.AppMeasurementJobService`, `com.google.android.gms.auth.api.signin.RevocationBoundService`, `androidx.work.impl.background.systemjob.SystemJobService`, `androidx.work.impl.foreground.SystemForegroundService`, `androidx.work.multiprocess.RemoteWorkManagerService`, `androidx.room.MultiInstanceInvalidationService`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService`
- **Receivers (14)**: `com.appsflyer.MultipleInstallBroadcastReceiver`, `com.netease.nimlib.service.NimReceiver`, `com.netease.nimlib.service.ResponseReceiver`, `com.kiyo.mobile.reciever.IncomingCallReceiver`, `com.kiyo.mobile.reciever.NotificationClickReceiver`, `com.google.firebase.iid.FirebaseInstanceIdReceiver`, `com.google.android.gms.measurement.AppMeasurementReceiver`, `com.facebook.CurrentAccessTokenExpirationBroadcastReceiver`, `com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver`, `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`, `androidx.work.impl.background.systemalarm.RescheduleReceiver`, `androidx.work.impl.diagnostics.DiagnosticsReceiver`, `androidx.profileinstaller.ProfileInstallReceiver`, `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver`
- **Providers (11)**: `androidx.startup.InitializationProvider`, `androidx.core.content.FileProvider`, `com.netease.nimlib.ipc.NIMContentProvider`, `com.facebook.FacebookContentProvider`, `com.netease.nim.uikit.common.media.picker.model.GenericFileProvider`, `com.luck.picture.lib.basic.PictureFileProvider`, `com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider`, `com.blankj.utilcode.util.UtilsFileProvider`, `com.google.firebase.provider.FirebaseInitProvider`, `com.facebook.accountkit.internal.AccountKitInitProvider`, `com.facebook.internal.FacebookInitProvider`

## 7. Fragments & Dialogs
- **Fragments (60)**: `com/kiyo/mobile/base/fragment/BaseCustomDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpListFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseStatusMvpDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseTransparentDialogFragment.java`, `com/kiyo/mobile/room/avroom/fragment/apply/MultiMicroApplyListFragment.java`, `com/kiyo/mobile/room/avroom/fragment/apply/MultiMicroInviteListFragment.java`, `com/kiyo/mobile/room/avroom/fragment/audio/AudioRoomDetailFragment.java`, `com/kiyo/mobile/room/avroom/fragment/base/BaseRoomDetailFragment.java`, `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelContributerRankFragment.java`, `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelInfoFragment.java`, `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelManagerFragment.java`, `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelRewardFragment.java`, `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelTaskFragment.java`, `com/kiyo/mobile/room/avroom/fragment/pk/PkPreparedStartFriendItemFragment.java`, `com/kiyo/mobile/room/avroom/fragment/prepare/LivePreviewFragment.java`, `com/kiyo/mobile/room/avroom/fragment/redpackage/RoomLuckyBagFragment.java`, `com/kiyo/mobile/room/avroom/fragment/redpackage/WorldLuckyBagFragment.java`, `com/kiyo/mobile/room/avroom/fragment/video/RoomGameDetailFragment.java`
- **Dialogs (40)**: `com/hl/cocos/container/CocosWebViewGameDialog$Companion$startGame$1.java`, `com/hl/cocos/container/CocosWebViewGameDialog$Companion$startGame$2.java`, `com/hl/cocos/container/CocosWebViewGameDialog$initWebView$1.java`, `com/hl/cocos/container/CocosWebViewGameDialog.java`, `com/kiyo/mobile/base/fragment/BaseCustomDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpListStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseStatusDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseStatusMvpDialogFragment.java`, `com/kiyo/mobile/base/fragment/BaseTransparentDialogFragment.java`, `com/kiyo/mobile/room/avroom/activity/RoomPersonalChatDialog.java`, `com/kiyo/mobile/room/avroom/adapter/audioPk/AudioPkRankListInDialogAdapter.java`, `com/kiyo/mobile/room/avroom/dialog/apply/InviteUpMicroWaitingDialog.java`, `com/kiyo/mobile/room/avroom/dialog/apply/LianMicroApplyDialog.java`, `com/kiyo/mobile/room/avroom/dialog/apply/LianMicroCloseDialog.java`, `com/kiyo/mobile/room/avroom/dialog/apply/LianMicroWaitDialog.java`, `com/kiyo/mobile/room/avroom/dialog/apply/MicroApplyListDialog.java`, `com/kiyo/mobile/room/avroom/dialog/apply/MicroAudioApplyListDialog.java`

## 8. مسارات الانتقال (Intent / NavController Transitions — 74)
- `MusicPlayerListActivity -> MusicPlayerListActivity`
- `MusicPlayerListActivity -> ScanLocalMusicListActivity`
- `AudioRoomBlackListActivity -> AudioRoomBlackListActivity`
- `CustomRoomBackgroundActivity -> CustomRoomBackgroundActivity`
- `RoomFinishedActivity -> RoomFinishedActivity`
- `RoomInviteActivity -> RoomInviteActivity`
- `RoomManagerListActivity -> RoomManagerListActivity`
- `RoomPersonalChatDialog -> RoomPersonalChatDialog`
- `RoomPlayTipActivity -> RoomPlayTipActivity`
- `RoomSelectBackgroundActivity -> RoomSelectBackgroundActivity`
- `RoomSettingsActivity -> RoomSettingsActivity`
- `RoomSettingsByAudienceActivity -> RoomSettingsByAudienceActivity`
- `RoomTopicActivity -> RoomTopicActivity`
- `VideoRoomMasterFinishedActivity -> VideoRoomMasterFinishedActivity`
- `RoomLuckyBagRecordActivity -> RoomLuckyBagRecordActivity`
- `o -> RoomFrameActivity`
- `DaemonService -> DaemonService`
- `DaemonService -> RoomNotificationActivity`
- `FirebaseMessageService -> SplashActivity`
- `MainActivity -> MainActivity`
- `MainActivity -> CommonWebViewActivity`
- `RoomNotificationActivity -> RoomNotificationActivity`
- `ThemePreViewActivity -> ThemePreViewActivity`
- `DebugLazyFragmentActivity -> DebugLazyFragmentActivity`
- `FindExerciseActivity -> FindExerciseActivity`
- `GiftBroadcastListActivity -> GiftBroadcastListActivity`
- `GiftBroadcastRecordListActivity -> GiftBroadcastRecordListActivity`
- `RankListActivity -> RankListActivity`
- `SplashActivity -> SplashActivity`
- `SplashActivity -> CompleteInfoActivity`
- `SplashActivity -> MainActivity`
- `SplashActivity -> LoginActivity`
- `BinderAccountActivity -> BinderAccountActivity`
- `BinderPhoneActivity -> BinderPhoneActivity`
- `LoginActivity -> LoginActivity`
- `PasswordLoginActivity -> PasswordLoginActivity`
- `ResetBindPhoneActivity -> ResetBindPhoneActivity`
- `ResetPwdActivity -> ResetPwdActivity`
- `SelectCountryActivity -> SelectCountryActivity`
- `VerificationLoginAuthActivity -> VerificationLoginAuthActivity`
- `BillsActivity -> BillsActivity`
- `AboutActivity -> AboutActivity`
- `FeedbackActivity -> FeedbackActivity`
- `LanguageActivity -> LanguageActivity`
- `TestDomainActivity -> TestDomainActivity`
- `DressUpMallActivity -> DressUpMallActivity`
- `DressUpMallBackpackActivity -> DressUpMallBackpackActivity`
- `GiveAwayGoodsActivity -> GiveAwayGoodsActivity`
- `InvitationDivisionActivity -> InvitationDivisionActivity`
- `InvitationPeopleActivity -> InvitationPeopleActivity`
- `MedalListActivity -> MedalListActivity`
- `ModifyUserInfoActivity -> ModifyUserInfoActivity`
- `ShareToFansActivity -> ShareToFansActivity`
- `ShareToFriendsActivity -> ShareToFriendsActivity`
- `UserInfoActivity -> UserInfoActivity`
- `UserInfoModifyActivity -> UserInfoModifyActivity`
- `WatchLiveListActivity -> WatchLiveListActivity`
- `MineFragment -> UserInvitationActivity`
- `MineFragment -> WalletActivity`
- `AttentionListActivity -> AttentionListActivity`
- `BlackListActivity -> BlackListActivity`
- `FansListActivity -> FansListActivity`
- `FriendsListActivity -> FriendsListActivity`
- `VisitorsListActivity -> VisitorsListActivity`
- `MessageListFragment -> MessageSettingActivity`
- `RankingChatListActivity -> RankingChatListActivity`
- `VideoRankListActivity -> VideoRankListActivity`
- `SearchActivity -> SearchActivity`
- `WalletActivity -> WalletActivity`
- `WalletHalfScreenActivity -> WalletHalfScreenActivity`
- `CommonWebViewActivity -> CommonWebViewActivity`
- `h -> ForgetPasswordActivity`
- `h -> SettingActivity`
- `ActivityExtKt -> AppCompatActivity`
