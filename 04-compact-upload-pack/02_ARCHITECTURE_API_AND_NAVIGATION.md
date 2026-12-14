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

---

## خريطة الأدوار الكاملة ومنظور العرض (Roles & Perspectives Matrix)
- **إجمالي الكلاسات**: 216 | **مزدوج (Self/Other)**: 12 | **Master/Slave/Host**: 75 | **مشرفون/حظر**: 23 | **عائلة/نادي**: 1 | **وكالة/مشاهير**: 3 | **PK**: 12 | **VIP/CP**: 37

### فصل شارات المستخدم السبع (Gender/Age ≠ UserLevel ≠ RoomLevel ≠ VIP ≠ Medals)
| نوع الشارة | القاعدة | الإشارات في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (RoomHourRankListAdapter), sex (RoomInviteAdapter), sex (MultiRoomInviteAdapter), gender (RoomContributeRankListAdapter), gender (RoomLevelInfoFragment), isMale (AudioMicView), gender (activity_user_info_modify.xml), birthday (activity_user_info_modify.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | wealthLevel (GameListInfo), getGrade (LuckyPoundView), getGrade (MedalListFragment), getGrade (UserInfoMedalListFragment), charmLevel (RankingItemInfo), experLevel (RankingItemInfo) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelContributionItemInfo (RoomLevelContributerRankAdapter), RoomLevelContributerRankAdapter (RoomLevelContributerRankAdapter), roomLevelContributionItemInfo (RoomLevelContributerRankAdapter), RoomLevelManagerInfo (RoomLevelManagerAdapter), RoomLevelManagerAdapter (RoomLevelManagerAdapter), roomLevelManagerInfo (RoomLevelManagerAdapter), RoomLevelTaskFloatView (fragment_audio_room_detail.xml), RoomLevelTaskFloatView (fragment_game_room_detail.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AudioRoomBlackAdapter), VipDetailInfo (RoomLevelManagerAdapter), VipDetailInfo (MessageAdapter), vipDetailInfo (MessageAdapter), VipDetailInfo (RoomManagerListAdapter), VipDetailInfo (VideoRoomOnlineUserAdapter) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | isGuildManager (RankListPresenter), isGuildManager (PersonalChatFragment), isGuildManager (UserInfoDialog), isGuildManager (DressUpPreviewUserInfoDialog), isGuildManager (UserInfoActivity), isAgent (UserInfoHeadView) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | user_medals_view (RankListItemAdapter), user_medals_view (RankListItemGameAdapter), MedalWallInfo (MinePresenter), MedalListFragment (MedalListActivity), MedalListActivity (MedalListActivity), medalListActivity (MedalListActivity), user_medals_view (fragment_layout_rank_game_list_item.xml), user_medals_view (fragment_layout_rank_list_item.xml) |

### أزواج الشاشات المتقابلة حسب الدور (لا تخلط بينها!)
| المجال | الدور 1 | الدور 2 |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareAdapter` | Viewer / Ticket Purchase: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | Host Setup (Prepare): `PaidLivePrepareDialog` | Viewer / Ticket Purchase: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterDetailFragment` | Slave / Co-Host: `VideoRoomSlaveDetailFragment` |
| غرفة البث (Host vs Co-Host) | Master / Host: `VideoRoomMasterMultiDetailFragment` | Slave / Co-Host: `VideoRoomSlaveMultiDetailFragment` |
| الملف الشخصي (Self vs Visitor) | للمستخدم نفسه (Owner): `ModifyUserInfoActivity / UserInfoModifyActivity` | لمستخدم آخر (Visitor): `UserInfoActivity / ModifyUserInfoActivity` |
| رقابة الغرفة (Moderation) | المشرفون والتحذير: `RoomManagerListActivity, RoomManagerListAdapter` | المحظورون / القائمة السوداء: `AudioRoomBlackListActivity, RoomExceptionUserDialog` |

### شاشات العرض المزدوج (Self vs Visitor)
| الشاشة | للمستخدم نفسه (Self) | لمستخدم آخر (Other) |
| --- | --- | --- |
| `DressUpPresenter` | getCurrentUserId | targetUid |
| `MessageAdapter` | isOwner | Blacklist |
| `BaseRoomDetailFragment` | getCurrentUserId, wallet, WalletHalfScreenActivity | targetUid |
| `VideoRoomDetailFragment` | getCurrentUserId | Blacklist |
| `AudioMicroView` | isOwner | ivFollow |
| `VideoMultiMicroView` | isOwner | targetUid |
| `PkDetailInfoView` | isOwner | ivFollow |
| `RoomModel` | getCurrentUserId | targetUid, sendGiftV4 |
| `ModifyUserInfoActivity` | - | - |
| `UserInfoActivity` | getCurrentUserId, wallet, WalletActivity | ivFollow |
| `GiftReceiveInfo` | currentUid | targetUid |
| `AvRoomDataManager` | isOwner | Blacklist |

### ملفات XML التي تحوي عناصر أدوار
| `res/layout/activity_music_player_list.xml` | Self/Owner UI controls | btn_edit |
| `res/layout/activity_user_info.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/activity_video_room_master_finished.xml` | Domain Role Layout | master |
| `res/layout/activity_wallet_normal.xml` | Self/Owner UI controls | my_wallet |
| `res/layout/activity_watch_live_list_item.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/dialog_bottom_gift_rv.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/dialog_layout_room_master_background.xml` | Domain Role Layout | master |
| `res/layout/dialog_user_info.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/dialog_video_room_master_exit.xml` | Domain Role Layout | master |
| `res/layout/fragment_audio_room_detail.xml` | Domain Role Layout | master |
| `res/layout/fragment_game_room_detail.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/fragment_me_main.xml` | Self/Owner UI controls | my_wallet |
| `res/layout/fragment_video_master_multi_room_detail.xml` | Domain Role Layout | master, Master |
| `res/layout/fragment_video_master_room_detail.xml` | Domain Role Layout | master, Master |
| `res/layout/fragment_video_slave_multi_room_detail.xml` | Other-User/Visitor UI controls | send_gift, slave, Slave |

---

## أنظمة الغرف (صوت/فيديو)، الـ VIP، القنابل، متجر الإطارات والدخوليات، والهدايا/SVGA
- **الغرف**: صوتية (`27` كلاس) مقابل فيديو مباشر (`46` كلاس)
- **VIP/Noble**: `45` كلاس، `60` مورد | **القنابل/صناديق الحظ**: `40` كلاس | **متجر الإطارات والدخوليات**: `58` كلاس، `63` مورد | **الهدايا وSVGA**: `216` كلاس، `150` ملف/مرجع `.svga`

### فصل الغرف الصوتية عن الفيديو (قاعدة منع الخلط)
- **صوتية (Audio/Mic Grid)**: `AudioRoomBlackListActivity`, `AudioRoomBlackAdapter`, `MultiMicroApplyAdapter`, `MultiMicroApplyMasterDialog`, `MultiMicroApplySettingsDialog`, `MultiMicroApplyListFragment`, `MultiMicroInviteListFragment`, `AudioRoomDetailFragment`
- **فيديو (Camera/Master-Slave/PK)**: `VideoRoomMasterFinishedActivity`, `PaidLiveDetailAdapter`, `PaidLiveListDetailAdapter`, `PaidLivePrepareAdapter`, `VideoRoomClosedAdapter`, `VideoRoomOnlineUserAdapter`, `VideoRoomMasterExitDialog`, `PaidLiveDetailDialog`

### VIP (الأدوار والموارد)
- `VipMicroWaveView` -> VIP Model / Controller
- `UserInfoActivity` -> VIP Tiers & Privileges Showcase
- `UserInfoModifyActivity` -> VIP Tiers & Privileges Showcase
- `UserInfoHeadView` -> VIP Tiers & Privileges Showcase
- `AttentionListAdapter` -> VIP Gating / Badge / Entrance Effect
- `FansListAdapter` -> VIP Gating / Badge / Entrance Effect
- `FriendsListAdapter` -> VIP Gating / Badge / Entrance Effect
- `PrivateChatListAdapter` -> VIP Gating / Badge / Entrance Effect

### القنابل وصناديق الحظ (آلية العمل)
- `RedPacketModel` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `RoomLuckyBagRecordActivity` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `RoomBannerAdapter` -> 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast)
- `RoomLuckyBagRecordAdapter` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `AudioRoomDetailFragment` -> 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast)
- `BaseRoomDetailFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `RoomLuckyBagFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)
- `WorldLuckyBagFragment` -> 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split)

### متجر الإطارات والدخوليات (الأدوار والآلية)
- `DressUpPresenter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RoomHourRankListAdapter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `RoomLevelInfoFragment` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `AudioMicNormalLayout` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `AudioMicroView` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `TurntableCreateDialog` -> متجر الزينة والمظهر (Cosmetic Store / Model)
- `DressUpMallActivity` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `DressUpMallBackpackActivity` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `DressUpMallItemAdapter` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)
- `DressUpPreviewEnterDialog` -> 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry)

### أبرز ملفات ومراجع `.svga` ومكانها
| المرجع / المسار | الدور | المكان |
| --- | --- | --- |
| `assets/giftCount/10.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/1314.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/188.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/520.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/66.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/giftCount/99.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/loading/loading_audio_pk_matching.svga` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/loading/loading_circle.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/loading/loading_kiyo.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/loading/loading_kiyo_text.svga` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/local_resource.json` | Interactive Room / UI Animation | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyGift/lucky_gift_tips_1.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_2.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_3.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyGift/lucky_gift_tips_4.svga` | Gift Luxury / Combo Animation | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/level_1_100.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_15.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_25.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_35.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |
| `assets/luckyPound/level_1_45.json` | PK Battle / Level-Up Animation | Room PK Split Header / Honor Level-Up Overlay |

---

## المخطط الدقيق للغرفة الصوتية: الشاشات، الإعدادات، والأيقونات (`02-decompiled/AUDIO_VOICE_ROOM_BLUEPRINT.md`)
- **الإحصاء**: `57` شاشة/حوار غرفة صوتية | `67` ملف XML | `119` أيقونة/Drawable | `34` عنصر إعدادات وتحكم
- **شبكة المايكات**: Layout `dialog_room_function.xml` -> Grid columns `spanCount = 4`

| شاشة / حوار الغرفة الصوتية | المنطقة | الدور | الـ XML المرتبط |
| --- | --- | --- | --- |
| `AgoraRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomDetailFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/fragment_audio_room_detail.xml` |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `AudioRoomSlideLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `FragmentAudioRoomDetailBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/fragment_audio_room_detail.xml` |
| `IAudioRoomModeCoreClient` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `IBaseRtcEngine` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `LayoutWidgetAudioRoomMovieControllViewBinding` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_widget_audio_room_movie_controll_view.xml` |
| `MultiRoomInviteAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_multi_room_invite_list_item.xml` |
| `PlayerCoreImpl` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `RoomFunctionDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_room_function.xml` |
| `RtcDisplayView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` |
| `LayoutDialogMultiMicroApplyBinding` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_dialog_multi_micro_apply.xml` |
| `MultiMicroApplyAdapter` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_multi_micro_apply_list_item.xml` |
| `MultiMicroApplyMasterDialog` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Host Accepts/Rejects <-> Listener Requests Mic | `res/layout/layout_dialog_multi_micro_apply.xml` |
| `MultiMicroInviteListFragment` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | On-Mic Speaker <-> Listener View | `-` |
| `VideoMultiMicroView` | 2) شبكة المقاعد والمايكات (Boss + Multi-Mic Grid & Item) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` |
| `AudioRoomBlackAdapter` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `res/layout/list_item_room_black.xml` |
| `AudioRoomBlackListActivity` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` |
| `AudioRoomOnlineItemBinding` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | All Room Participants | `res/layout/audio_room_online_item.xml` |
| `IRoomBlackView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` |
| `IRoomManagerView` | 3) الشريط العلوي والحضور والإدارة (Top Bar, Rank, Admins) | Owner / Room Admin (إعدادات وتحكم المالك والمشرف) | `-` |

### إعدادات الغرفة الصوتية المكتشفة
- `tv_small_gift_effect` (XML <TextView>) — `Small gift special effects` in `activity_room_setting.xml`
- `tv_title` (XML <TextView>) — `-` in `dialog_lian_micro_apply.xml`
- `tv_room_lian_micro_online_num` (XML <TextView>) — `-` in `dialog_lian_micro_apply.xml`
- `hint` (XML <TextView>) — `-` in `dialog_lian_micro_apply.xml`
- `tv_reject_pre` (XML <TextView>) — `Reject` in `layout_dialog_invite_up_micro_waiting.xml`
- `tv_reject_time` (XML <TextView>) — `-` in `layout_dialog_invite_up_micro_waiting.xml`
- `btn_rule` (XML <TextView>) — `Rule` in `layout_widget_audio_micro_bitrhday_2.xml`
- `btn_rule` (XML <TextView>) — `Rule` in `layout_widget_audio_micro_bitrhday_3.xml`
- `btn_rule` (XML <TextView>) — `Rule` in `layout_widget_audio_micro_date.xml`
- `btn_rule` (XML <TextView>) — `Rule` in `layout_widget_audio_micro_motion.xml`
- `btn_rule` (XML <TextView>) — `Rule` in `layout_widget_audio_micro_pair.xml`
- `tv_music` (XML <TextView>) — `Music` in `layout_widget_voice_seek_view.xml`
- `tv_voice` (XML <TextView>) — `Voice` in `layout_widget_voice_seek_view.xml`
- `music_voice_number` (XML <TextView>) — `0%` in `layout_widget_voice_seek_view.xml`
- `voice_number` (XML <TextView>) — `0%` in `layout_widget_voice_seek_view.xml`
- `tv_mic_position` (XML <TextView>) — `-` in `list_item_guest_micro.xml`
- `charm_tv` (XML <TextView>) — `-` in `list_item_guest_micro.xml`
- `pair_tv` (XML <TextView>) — `0` in `list_item_guest_micro.xml`
- `voice_trans_text` (XML <TextView>) — `-` in `nim_voice_trans_layout.xml`
- `roomPwd` (Java Room Config) — `-` in `RoomSettingsActivity`

### أيقونات الغرفة الصوتية حسب المكان
- **1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) (71)**: `@drawable/bg_micro_apply_list`, `@drawable/bg_micro_connecting_tips`, `@mipmap/bg_room_audio_default`, `@mipmap/bg_room_mode_new`, `@drawable/bg_video_micro_guest_name`, `@drawable/bitmap_ic_room_video_contribute`, `@drawable/bitmap_room_birthday_rule`, `@drawable/bitmap_room_date_rule`, `@drawable/bitmap_room_pair_rule`, `@mipmap/ic__audio_room_hour`, `@mipmap/ic_audio_room_diamond`, `@mipmap/ic_hang_up`, `@mipmap/ic_lian_micro_dialog_apply`, `@mipmap/ic_lian_micro_dialog_close`, `@mipmap/ic_multi_free_micro_close`
- **2) الشريط العلوي (Top Bar / Minimize / Close / Rank) (20)**: `@drawable/bitmap_become_vip_btn`, `@drawable/bitmap_become_vip_next_icon`, `@drawable/dialog_background`, `@mipmap/ic_audio_manager_flag`, `@mipmap/ic_custom_status`, `@mipmap/ic_online_vip_member_empty`, `@mipmap/ic_title_end`, `@mipmap/ic_title_start`, `@mipmap/ic_upload_first`, `@mipmap/ic_upload_image`, `@mipmap/icon_custom_upload_success`, `@drawable/icon_gold`, `@mipmap/icon_room_model_renewal_close`, `@mipmap/icon_sex_man_pressed`, `@mipmap/icon_sex_wom_pressed`
- **3) الشريط السفلي (Bottom Toolbar / Gift / Music / More) (12)**: `@drawable/bg_music_play`, `@drawable/bitmap_ic_room_custom_info`, `@mipmap/ic_private_chat`, `@mipmap/ic_room_custom_info_time`, `@mipmap/ic_room_msg`, `@mipmap/ic_room_msg_mark`, `@mipmap/ic_room_select_mark`, `@mipmap/ic_room_video_more`, `@mipmap/ic_youtube_volume`, `@mipmap/icon_private_chat`, `@drawable/icon_room_music_voice`, `@drawable/music_voice_seekbar`
- **4) الإعدادات والمؤثرات الصوتية (Settings / BG / Mixer) (3)**: `@mipmap/bg_room_func`, `@drawable/bitmap_icon_arrow_right`, `@mipmap/icon_black_list_empty`
- **5) خلفيات وأشكال الغرفة العامة (Room UI Drawables) (13)**: `@drawable/custom_seek_youtube_horizontal`, `@mipmap/ic_audio_record_bar_start`, `@mipmap/ic_audio_record_cancel`, `@mipmap/ic_audio_record_confirm`, `@mipmap/ic_audio_record_start`, `@mipmap/ic_movie_youtube_current_next`, `@mipmap/ic_movie_youtube_list`, `@mipmap/ic_movie_youtube_thumb`, `@mipmap/ic_room_youxi`, `@drawable/icon_photo_delete`, `@drawable/icon_room_voice_point`, `@drawable/nim_progress_small_white`, `@drawable/nim_red_round_button_selector`

---

## إعادة بناء الخادم الخلفي وصفحات H5 (`02-decompiled/BACKEND_AND_H5_BLUEPRINT.md`)
- **الإجمالي**: `184` مسار API (`UriProvider` + `Retrofit` + `WS`) | `324` نموذج `DTO/Bean/JSONObject` | `50` حدث WebSocket/IM | `126` جدول `switch` | `74` دالة JSBridge
- **خوادم التطبيق الأساسية**: `DEFAULT_FLAG_URL=https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`, `ACCESS_URL=https://res.kiyolive.com`, `IM_RELEASE_MAIN_URL=wss://im.kiyolive.com`, `IM_URL=wss://im.kiyolive.com`, `JAVA_WEB_CDN_RELEASE_MAIN_URL=https://res.kiyolive.com`, `JAVA_WEB_CDN_URL=https://res.kiyolive.com`, `JAVA_WEB_GAME_URL=https://kiyo.game.wooyavip.com`, `JAVA_WEB_RELEASE_MAIN_URL=https://api.kiyolive.com`
- **المصادقة والترويسات**: `sign (MsgViewHolderThankLetter)`, `ticket (WebGameView)`, `ticket (GiftPagerSelector)`, `ticket (RoomModel)`, `token (VerificationLoginAuthActivity)`, `signature (ModifyUserInfoActivity)`, `token (BaseMvpBillingActivity)`, `sign (JSInterface)`, `ticket (JSInterface)`, `sign (LayoutMsgViewHolderThankLetterBinding)`

### توزيع المسارات حسب الأنظمة
- **General / Other (75)**: `HTTP front/share/share.html?uid=`, `HTTP front/slyder/index.html`, `HTTP front/luckFruit/index.html`, `HTTP front/luckWheel/index.html`, `HTTP front/roulette/index.html`, `HTTP front/luckChair/index.html`
- **11) Rankings, Events & H5 Pages (24)**: `GET/HTTP build/index.html#/rankRewardNew`, `GET/HTTP front/luckdrawRank/index.html`, `GET/HTTP front/luckdrawRank/ruleIndex.html`, `HTTP front/taskCenter/index.html`, `GET/HTTP UriProvider.getLotteryActivityPage()`, `H5/GET UriProvider.getConfigUrl()`
- **1) Auth, Account & Security (20)**: `GET/HTTP front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`, `HTTP front/AnchorAuthentication/index.html`, `H5/GET BaseUrl.getAnchorAuthenticationUrl()`, `GET/HTTP UriProvider.getlockMicroPhone()`, `HTTP UriProvider.userSetPwdByFirebaseAuth()`, `HTTP UriProvider.userSetPwdByNetEaseAuth()`
- **8) User Profile, Badges, Levels & Social (20)**: `HTTP front/medalRule/index.html`, `HTTP front/level/index.html`, `H5/GET BaseUrl.getRoomLevelRewardUrl()`, `GET UriProvider.getUserExperInfo()`, `H5/GET BaseUrl.getUserUpgradeRewardUrl()`, `H5/GET BaseUrl.getMyLevelUrl()`
- **6) Gifts, Backpack & SVGA (12)**: `GET UriProvider.getBirthdayUnlockGift()`, `GET UriProvider.getGiftInHallOfFame()`, `POST/HTTP UriProvider.sendWholeGiftV4()`, `POST/HTTP UriProvider.sendGiftV4()`, `GET/HTTP UriProvider.getRedBagDialogType()`, `HTTP UriProvider.postGiftWallHide()`
- **9) Wallet, Recharge & Agency (9)**: `H5/GET BaseUrl.getAgencyCenterUrl()`, `H5/GET BaseUrl.getAgencyListUrl()`, `GET UriProvider.getGoldRainInfo()`, `H5/GET BaseUrl.getFirstChargeUrl()`, `GET/HTTP UriProvider.getInviteAgencyList()`, `GET/HTTP UriProvider.getRechargeShareInfo()`
- **2) Voice/Audio Room, Mic & PK (8)**: `H5/GET BaseUrl.getAudioPkRuleUrl()`, `H5/GET BaseUrl.getGameSeatUrl()`, `HTTP UriProvider.postHangOutConnectMic()`, `GET/HTTP UriProvider.getLianMicroStatus()`, `GET/HTTP UriProvider.getMicApplyList()`, `GET/HTTP UriProvider.getMultiConnectMicroApplyList()`
- **5) Bombs, LuckyBoxes & Games (4)**: `POST/HTTP UriProvider.createRoomLuckyBag()`, `GET/HTTP UriProvider.getRoomLuckyDetailList()`, `H5/GET BaseUrl.getLuckyPoundHalfRuleUrl()`, `POST UriProvider.getShareRedPacket()`
- **4) VIP & Noble System (4)**: `H5/GET BaseUrl.getVipPrivilegeUrl()`, `HTTP UriProvider.fetchRoomMembersWithVip()`, `GET UriProvider.getVipGrade()`, `POST UriProvider.vipPurse()`
- **3) Live Rooms & Moderation (3)**: `H5/GET BaseUrl.getAnchorStarTaskUrl()`, `GET/HTTP UriProvider.getLaborCenterAnchorInfo()`, `H5/GET BaseUrl.getAnchorRecordUrl()`
- **Real-Time Socket / IM (2)**: `WS `, `WS `
- **7) Store (Frames, Entrances & Themes) (2)**: `GET/HTTP UriProvider.getWearMedals()`, `GET/HTTP UriProvider.getHeadwearListAll()`
- **10) Family, Club & Moments (Dynamic) (1)**: `GET/HTTP UriProvider.getVideoChannel()`

### أكواد رسائل Socket المستعادة (`dexlib2 switch`)
- `j.getSize`: cases `[0, 1, 2, 3, 4, 5, 6]`
- `a.l`: cases `[-1886648615, -54942926, 948344062, 1019184907]`
- `a_f_a.get`: cases `[0, 1, 2, 3, 4, 5, 6]`
- `x.j`: cases `[4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048]`
- `CocosResManager.E`: cases `[0, 1, 2, 3, 4, 5, 6, 7]`
- `OkHttpManager.dealErrorMsg`: cases `[502, 503, 504]`
- `SplashComponent.getLanguage`: cases `[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]`
- `SplashComponent.getLanguageValue`: cases `[3121, 3241, 3246, 3259, 3365, 3588, 3700, 3710, 3715, 3763]`

### جسر صفحات H5 والـ WebView
- **JS Bridges**: `androidJsObj.()`, `WebGameView.String canClose()`, `WebGameView.String canPlayMusic()`, `WebGameView.void closeLudoGamePage()`, `WebGameView.String getLanguage()`, `WebGameView.String getTicket()`, `WebGameView.String getUid()`, `WebGameView.q openChargePage()`, `WebGameView.q openPaymentPage()`, `androidJsObj.()`
- **H5 Endpoints/URLs**: `https://res.kiyolive.com/front/share/share.html?uid=`, `about:blank`, `https://res.kiyolive.com/build/index.html#/rankRewardNew`, `https://res.kiyolive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`, `https://res.kiyolive.com/front/AnchorAuthentication/index.html`, `https://res.kiyolive.com/front/medalRule/index.html`, `https://res.kiyolive.com/front/slyder/index.html`, `https://res.kiyolive.com/front/luckFruit/index.html`, `https://res.kiyolive.com/front/luckWheel/index.html`, `https://res.kiyolive.com/front/roulette/index.html`

---

## نواة الخادم الخلفي الحقيقي المولّدة تلقائياً (`05-real-backend-starter/`)
- **المكوّنات**: Node.js + Express + `better-sqlite3` (21 SQL tables) + JWT Auth + WebSocket (`/ws`) + Local H5 (1 pages) مع ربط `184` مسار API.

---

# خريطة الـ APIs، نماذج البيانات، وقواعد التخزين — com.kiyo.mobile

## 1. الروابط المكتشفة (32)
### أ) روابط الخلفية المحتملة للتطبيق (17)
- `https://kiyo-bd32a-default-rtdb.firebaseio.com`
- `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- `https://res.kiyolive.com/`
- `https://api.kiyolive.com/`
- `wss://im.kiyolive.com/`
- `https://game-res.kiyolive.com/kiyo`
- `https://hule.games.kiyolive.com`
- `https://beta.kiyo.wooyavip.com/`
- `https://kiyo.res.wooyavip.com/`
- `wss://kiyo.im.wooyavip.com/`
- `https://beta.games.shijianline.cn/kiyo/`
- `https://kiyo.game.wooyavip.com`
- `https://hule.games.kiyolive.com/kiyo-web/betslots/?ver=1.0.2`
- `https://res.kiyolive.com/config/ai_face_processor3.bundle`
- `https://res.kiyolive.com/config/face_beautification3.bundle`
- `https://res.kiyolive.com/gift/`
- `https://www.turingfraud.net:30013`

### ب) روابط WebSocket (2)
- `wss://im.kiyolive.com/`
- `wss://kiyo.im.wooyavip.com/`

### ج) روابط SDKs الخارجية (15)
- `https://www.googleapis.com/youtube/v3/videos?part=snippet,contentDetails&id=`
- `https://www.baidu.com/`
- `https://profile.csdnimg.cn/F/7/B/1_hmily_lcq`
- `https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier=`
- `https://github.com/ReactiveX/RxJava/wiki/Plugins`
- `http://www.slf4j.org/codes.html#StaticLoggerBinder`
- `http://www.slf4j.org/codes.html#replay`
- `http://www.slf4j.org/codes.html#substituteLogger`
- `http://www.slf4j.org/codes.html#unsuccessfulInit`
- `http://www.slf4j.org/codes.html#loggerNameMismatch`
- `http://www.slf4j.org/codes.html#multiple_bindings`
- `http://www.slf4j.org/codes.html#version_mismatch`
- `https://developers.facebook.com/docs/android/getting-started/#client-access-token`
- `https://developers.facebook.com/docs/sharing/android`
- `https://developers.facebook.com/docs/android/getting-started`

## 2. واجهات Retrofit / HTTP (184)
- `[HTTP] https://res.kiyolive.com/front/share/share.html?uid= -> BaseRoomDetailFragment (General / Other)`
- `[WS] wss://im.kiyolive.com/ -> DomainManager$refreshReleaseDomain$1 (Real-Time Socket / IM)`
- `[WS] wss://kiyo.im.wooyavip.com/ -> UriProvider (Real-Time Socket / IM)`
- `[GET/HTTP] https://res.kiyolive.com/build/index.html#/rankRewardNew -> BaseUrl.getRankListRuleUrl() (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://res.kiyolive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true -> BaseUrl.getJoinAgencyUrl() (1) Auth, Account & Security)`
- `[HTTP] https://res.kiyolive.com/front/AnchorAuthentication/index.html -> BaseUrl (1) Auth, Account & Security)`
- `[HTTP] https://res.kiyolive.com/front/medalRule/index.html -> BaseUrl (8) User Profile, Badges, Levels & Social)`
- `[HTTP] https://res.kiyolive.com/front/slyder/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/luckFruit/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/luckWheel/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/roulette/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/luckChair/index.html -> BaseUrl (General / Other)`
- `[GET/HTTP] https://res.kiyolive.com/front/luckdrawRank/index.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] https://res.kiyolive.com/front/luckdrawRank/ruleIndex.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[HTTP] https://res.kiyolive.com/front/invite/index.html -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/invite/rule.html?lang= -> BaseUrl (General / Other)`
- `[HTTP] https://res.kiyolive.com/front/taskCenter/index.html -> BaseUrl (11) Rankings, Events & H5 Pages)`
- `[HTTP] https://res.kiyolive.com/front/level/index.html -> BaseUrl (8) User Profile, Badges, Levels & Social)`
- `[HTTP] https://res.kiyolive.com/front/real_name/index.html -> BaseUrl (General / Other)`
- `[POST/HTTP] https://res.kiyolive.com/front/agreement/index.html -> BaseUrl (General / Other)`
- `[GET/HTTP] UriProvider.getLotteryActivityPage() -> MsgViewHolderLottery (11) Rankings, Events & H5 Pages)`
- `[GET] UriProvider.getNewUserWelfare() -> MsgViewHolderNewUserWelfare -> MsgViewHolderNewUserWelfare (General / Other)`
- `[GET/HTTP] UriProvider.getCountryList() -> InitModel (General / Other)`
- `[GET/HTTP] UriProvider.getHomeRoomTagList() -> InitModel (General / Other)`
- `[GET/HTTP] UriProvider.getInit() -> InitModel (General / Other)`
- `[H5/GET] UriProvider.getConfigUrl() -> InitModel (11) Rankings, Events & H5 Pages)`
- `[POST/HTTP] UriProvider.createRoomLuckyBag() -> RedPacketModel (5) Bombs, LuckyBoxes & Games)`
- `[GET/HTTP] UriProvider.getRoomLuckyDetailList() -> RedPacketModel (5) Bombs, LuckyBoxes & Games)`
- `[POST] UriProvider.upLoadExceptionUser() -> RoomExceptionUserDialog -> RoomExceptionUserDialog (General / Other)`
- `[H5/GET] BaseUrl.getGameSeasonUrl() -> RoomGameFuncDialog (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getAudioPkRuleUrl() -> AudioRoomDetailFragment (2) Voice/Audio Room, Mic & PK)`
- `[H5/GET] BaseUrl.getHallFameUrl() -> BaseRoomDetailFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getAnchorStarTaskUrl() -> BaseRoomDetailFragment (3) Live Rooms & Moderation)`
- `[H5/GET] BaseUrl.getGameTurntableRankUrl() -> BaseRoomDetailFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameTurntableRuleUrl() -> BaseRoomDetailFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getLuckyPoundHalfRuleUrl() -> BaseRoomDetailFragment (5) Bombs, LuckyBoxes & Games)`
- `[H5/GET] BaseUrl.getAnchorAuthenticationUrl() -> LivePreviewFragment (1) Auth, Account & Security)`
- `[H5/GET] BaseUrl.getUserAgreementUrl() -> LivePreviewFragment (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameLuckFruitUrl() -> WebGameView (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getGameSeatUrl() -> WebGameView (2) Voice/Audio Room, Mic & PK)`
- `[H5/GET] BaseUrl.getAgencyCenterUrl() -> UserInfoDialog (9) Wallet, Recharge & Agency)`
- `[H5/GET] BaseUrl.getVipPrivilegeUrl() -> VideoRoomOnlineDialog (4) VIP & Noble System)`
- `[H5/GET] BaseUrl.getRoomLevelRewardUrl() -> RoomLevelContributionRankDialog (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getAgencyListUrl() -> OpenLiveVerifyDialog (9) Wallet, Recharge & Agency)`
- `[H5/GET] BaseUrl.getRealNameUrl() -> OpenLiveVerifyDialog (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getRoomModelRuleUrl() -> RoomModelRuleDialog (11) Rankings, Events & H5 Pages)`
- `[H5/GET] BaseUrl.getMissionCenterUrl() -> LackOfCandyDialog (11) Rankings, Events & H5 Pages)`
- `[GET] UriProvider.getGoldRainInfo() -> GiftPagerSelector -> GiftPagerSelector (DTO: GoldRainInfo) (9) Wallet, Recharge & Agency)`
- `[GET] UriProvider.getBirthdayUnlockGift() -> GiftPagerSelector -> GiftPagerSelector (6) Gifts, Backpack & SVGA)`
- `[GET] UriProvider.getGiftInHallOfFame() -> GiftPagerSelector -> GiftPagerSelector (6) Gifts, Backpack & SVGA)`
- `[GET] UriProvider.getUserExperInfo() -> GiftPagerSelector -> GiftPagerSelector (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getUserUpgradeRewardUrl() -> GiftPagerSelector (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getMyLevelUrl() -> GiftPagerSelector (8) User Profile, Badges, Levels & Social)`
- `[H5/GET] BaseUrl.getFirstChargeUrl() -> GiftPagerSelector (9) Wallet, Recharge & Agency)`
- `[GET/HTTP] UriProvider.getPairingTime() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getClosedInfo() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getRoomMission() -> RoomModel (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomMissionInfo() -> RoomModel (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomMissionRank() -> RoomModel (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomMissionReward() -> RoomModel (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getRoomModeCpInfo() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getRoomModelInfo() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getUserRoomRole() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getVideoChannel() -> RoomModel (10) Family, Club & Moments (Dynamic))`
- `[GET/HTTP] UriProvider.checkLiveWarnState() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getlockMicroPhone() -> RoomModel (1) Auth, Account & Security)`
- `[HTTP] UriProvider.postHangOutConnectMic() -> RoomModel (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getRoomIllegal() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.checkImages() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getCheckBlacklist() -> RoomModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getBarrageSend() -> RoomModel (General / Other)`
- `[POST/HTTP] UriProvider.sendWholeGiftV4() -> RoomModel (6) Gifts, Backpack & SVGA)`
- `[POST/HTTP] UriProvider.sendGiftV4() -> RoomModel (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.getEnterRoomFailReport() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getRedBagDialogType() -> RoomModel (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.getBirthdayProgress() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.updateRoomInfo() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getFreeBarrages() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getLianMicroStatus() -> RoomModel (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getLiveRoomFinish() -> RoomModel (General / Other)`
- `[GET/HTTP] UriProvider.getMicApplyList() -> RoomModel (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getMultiConnectMicroApplyList() -> RoomModel (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getAudioPKRankData() -> a (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getAudioPkFriendsList() -> a (2) Voice/Audio Room, Mic & PK)`
- `[GET/HTTP] UriProvider.getCustomInfo() -> b (General / Other)`
- `[GET/HTTP] UriProvider.getRoomBackList() -> b (General / Other)`
- `[GET/HTTP] UriProvider.getGameSeasonInfo() -> c (General / Other)`
- `[GET/HTTP] UriProvider.getRoomMovieList() -> d (General / Other)`
- `[GET/HTTP] UriProvider.getRoomMoviePlayerInfo() -> d (General / Other)`
- `[GET/HTTP] UriProvider.getRankList() -> e (11) Rankings, Events & H5 Pages)`
- `[GET/HTTP] UriProvider.getInviteFollowList() -> e (General / Other)`
- `[GET/HTTP] UriProvider.getInviteAgencyList() -> e (9) Wallet, Recharge & Agency)`
- `[GET/HTTP] UriProvider.getPkRecommendList() -> e (General / Other)`
- `[GET/HTTP] UriProvider.getSearchList() -> e (General / Other)`
- `[GET/HTTP] UriProvider.getUserBindAccountStatus() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.getWatchHistoryList() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.getWearMedals() -> UserMvpModel (7) Store (Frames, Entrances & Themes))`
- `[HTTP] UriProvider.postGiftWallHide() -> UserMvpModel (6) Gifts, Backpack & SVGA)`
- `[HTTP] UriProvider.userMsgRestrict() -> UserMvpModel (General / Other)`
- `[POST/HTTP] UriProvider.updateCurrentLanguage() -> UserMvpModel (General / Other)`
- `[HTTP] UriProvider.userSetPwdByFirebaseAuth() -> UserMvpModel (1) Auth, Account & Security)`
- `[HTTP] UriProvider.userSetPwdByNetEaseAuth() -> UserMvpModel (1) Auth, Account & Security)`
- `[POST/HTTP] UriProvider.binderPhoneByFirebaseAuth() -> UserMvpModel (1) Auth, Account & Security)`
- `[POST/HTTP] UriProvider.binderPhoneByNetEaseAuth() -> UserMvpModel (1) Auth, Account & Security)`
- `[GET/HTTP] UriProvider.getGoogleTranslate() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.getLaborCenterAnchorInfo() -> UserMvpModel (3) Live Rooms & Moderation)`
- `[GET/HTTP] UriProvider.getLaborCenterInfo() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.checkPwdV2() -> UserMvpModel (1) Auth, Account & Security)`
- `[GET/HTTP] UriProvider.checkUserInRoom() -> UserMvpModel (General / Other)`
- `[POST/HTTP] UriProvider.deleteCouple() -> UserMvpModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getCoupleGift() -> UserMvpModel (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.fetchMyCoupleList() -> UserMvpModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getHeadwearListAll() -> UserMvpModel (7) Store (Frames, Entrances & Themes))`
- `[GET/HTTP] UriProvider.getGiftCarListAll() -> UserMvpModel (6) Gifts, Backpack & SVGA)`
- `[GET/HTTP] UriProvider.getHaveMedalList() -> UserMvpModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getLaborUnionCount() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.getMedalDetail() -> UserMvpModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getMedalList() -> UserMvpModel (8) User Profile, Badges, Levels & Social)`
- `[GET/HTTP] UriProvider.getSupporterList() -> UserMvpModel (General / Other)`
- `[GET/HTTP] UriProvider.getBonusLists() -> a (General / Other)`

## 3. نماذج DTOs (83)
### `com.tongdaxing.xchat_core.bean.RoomManagers`
- `managerAccounts: List<String> (@SerializedName("managers"))`

### `com.tongdaxing.xchat_core.bean.im.AudioPKInviteAttachment`
- `avatar: String (@SerializedName("avatar"))`
- `guildName: String (@SerializedName("guildName"))`
- `inviteUid: String (@SerializedName("inviteUid"))`
- `roomId: int (@SerializedName("roomId"))`
- `userNo: String (@SerializedName("userNo"))`

### `com.tongdaxing.xchat_core.bean.im.AudioPKPanelInfoAttachment`
- `countdown: long (@SerializedName("countdown"))`
- `end: long (@SerializedName("end"))`
- `giftUrl: String (@SerializedName("giftUrl"))`
- `guildRank: int (@SerializedName("guildRank"))`
- `inviteMode: boolean (@SerializedName("invite"))`
- `join: int (@SerializedName("join"))`
- `pkId: int (@SerializedName("pkId"))`
- `preTime: long (@SerializedName("preTime"))`
- `rank: int (@SerializedName("rank"))`
- `start: long (@SerializedName("start"))`
- `toUserInfo: AudioPkInfoDTO (@SerializedName("infoB"))`
- `userInfo: AudioPkInfoDTO (@SerializedName("infoA"))`
- `winRate: double (@SerializedName("winRate"))`

### `com.tongdaxing.xchat_core.bean.im.AudioPkNormalAttachment`
- `roomId: int (@SerializedName("roomId"))`

### `com.tongdaxing.xchat_core.bean.im.AudioPkPickInfoAttachment`
- `avatar: String (@SerializedName("avatar"))`
- `nick: String (@SerializedName("nick"))`
- `roomId: int (@SerializedName("roomId"))`

### `com.tongdaxing.xchat_core.bean.im.AudioPkRejectedAttachment`
- `inviteUid: long (@SerializedName("inviteUid"))`
- `invitedUserNick: String (@SerializedName("invitedUserNick"))`
- `roomId: int (@SerializedName("roomId"))`

### `com.tongdaxing.xchat_core.bean.room.ApiRoomInit`
- `agoraKey: AgoraKey (@SerializedName("agora"))`
- `micInfo: String (@SerializedName("mic_info"))`
- `pushCdn: int (@SerializedName("push_cdn"))`
- `queueList: List<QueueInfo> (@SerializedName("queue_list"))`
- `roomInfo: RoomInfo (@SerializedName("room_info"))`
- `roomUser: IMChatRoomMember (@SerializedName("room_user"))`

### `com.tongdaxing.xchat_core.bean.room.IMChatMembers`
- `memberCount: int (@SerializedName("member_count"))`
- `vipMemberCount: int (@SerializedName("vip_member_count"))`
- `vipMemberList: List<IMChatRoomMember> (@SerializedName("vip_member_list"))`

### `com.tongdaxing.xchat_core.bean.room.QueueInfo`
- `micInfo: RoomMicInfo (@SerializedName("mic_info"))`
- `onMicType: int (@SerializedName("on_mic_type"))`

### `com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkInfoDTO`
- `avatar: String (@SerializedName("avatar"))`
- `giftUrl: String (@SerializedName("giftUrl"))`
- `goldReward: double (@SerializedName("goldReward"))`
- `guildGroup: String (@SerializedName("guildGroup"))`
- `guildId: String (@SerializedName("guildId"))`
- `guildName: String (@SerializedName("guildName"))`
- `guildUrl: String (@SerializedName("guildUrl"))`
- `integral: int (@SerializedName("integral"))`
- `nick: String (@SerializedName("nick"))`
- `result: int (@SerializedName("result"))`
- `rewardList: List<AudioPkTopInfo> (@SerializedName("rewardList"))`
- `roomId: int (@SerializedName("roomId"))`
- `f٣top: List<AudioPkTopInfo> (@SerializedName("top"))`
- `userNo: String (@SerializedName("userNo"))`
- `value: double (@SerializedName("value"))`

### `com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankInfo`
- `inMatching: Boolean (@SerializedName("flag"))`
- `inPk: Boolean (@SerializedName("flagTwo"))`

### `com.tongdaxing.xchat_core.bean.room.audioPk.AudioPkRankItemBean`
- `totalNum: String (@SerializedName("integral"))`

### `com.tongdaxing.xchat_core.bean.room.pk.PkReadyInfo`
- `agoraDestToken: String (@SerializedName("otherAgoraKey"))`
- `agoraSrcToken: String (@SerializedName("agoraKey"))`

### `com.tongdaxing.xchat_core.bean.user.GiftWallInfo`
- `receiveCount: int (@SerializedName("reciveCount"))`

### `com.tongdaxing.xchat_core.bean.user.GiftWallNewInfo`
- `receiveCount: int (@SerializedName("reciveCount"))`

### `com.tongdaxing.xchat_core.room.face.FaceInfo`
- `ENName: String (@SerializedName("pinyin"))`
- `animationDuration: int (@SerializedName("animDuration"))`
- `animationIndexEnd: int (@SerializedName("animEndPos"))`
- `animationIndexStart: int (@SerializedName("animStartPos"))`
- `displayType: int (@SerializedName("displayType"))`
- `iconImageIndex: int (@SerializedName("iconPos"))`
- `repeat: int (@SerializedName("canResultRepeat"))`
- `repeatCount: int (@SerializedName("animRepeatCount"))`
- `resultCount: int (@SerializedName("resultCount"))`
- `resultDuration: int (@SerializedName("resultDuration"))`
- `resultIndexEnd: int (@SerializedName("resultEndPos"))`
- `resultIndexStart: int (@SerializedName("resultStartPos"))`
- `totalImageCount: int (@SerializedName("imageCount"))`

### `BlackListInfo`
- `endRow: int`
- `firstPage: int`
- `hasNextPage: boolean`
- `hasPreviousPage: boolean`
- `isFirstPage: boolean`
- `isLastPage: boolean`
- `lastPage: int`
- `list: List<ListBean>`
- `navigateFirstPage: int`
- `navigateLastPage: int`
- `navigatePages: int`
- `navigatepageNums: List<Integer>`
- `nextPage: int`
- `pageNum: int`
- `pageSize: int`
- `pages: int`
- `prePage: int`
- `size: int`
- `startRow: int`
- `total: int`
- `avatar: String`
- `blackId: int`
- `blacklistUid: int`
- `createTime: long`

### `DressUpInfo`
- `allowPurse: boolean`
- `backgroundPicUrl: String`
- `bubbleId: int`
- `bubbleName: String`
- `carCustomize: List<SVGADynamicEntityInfo>`
- `carId: int`
- `carName: String`
- `color: String`
- `createTime: long`
- `daysRemaining: String`
- `effectiveTime: String`
- `entryEffectId: int`
- `entryEffectName: String`
- `floatScreenId: int`
- `floatScreenName: String`
- `goldPrice: int`
- `hasVapPic: boolean`
- `hasVggPic: boolean`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearId: int`
- `headwearName: String`
- `homeDecorationId: int`
- `homeDecorationName: String`
- `infoCardId: int`

### `GiftAttachment`
- `uid: JsonKey`
- `giftId: JsonKey`
- `avatar: JsonKey`
- `nick: JsonKey`
- `targetUid: JsonKey`
- `giftNum: JsonKey`
- `targetNick: JsonKey`
- `targetAvatar: JsonKey`
- `giftSendTime: JsonKey`
- `roomId: JsonKey`
- `userNo: JsonKey`
- `comboId: JsonKey`
- `comboCount: JsonKey`
- `comboFrequencyCount: JsonKey`
- `experLevel: JsonKey`
- `roomType: JsonKey`
- `giftInfo: JsonKey`
- `targetUids: JsonKey`
- `headwearVggUrl: JsonKey`
- `headwearName: JsonKey`
- `headwearUrl: JsonKey`
- `isRelatedToMe: JsonKey`
- `useGiftPurseGold: JsonKey`
- `isWholeRoom: JsonKey`

### `GiftBroadcastInfo`
- `gameIcon: String`
- `gameId: int`
- `gameName: String`
- `gear: int`
- `giftId: int`
- `giftName: List<String>`
- `giftNum: int`
- `goldNum: int`
- `id: long`
- `original: int`
- `outputGold: int`
- `picUrl: String`
- `proportion: int`
- `receiveCountry: String`
- `receiveHeadwearCustomize: List<SVGADynamicEntityInfo>`
- `receiveHeadwearUrl: String`
- `receiveHeadwearVggUrl: String`
- `receivedAvatar: String`
- `receivedNick: String`
- `receivedNo: long`
- `receivedUid: long`
- `roomType: int`
- `roomUid: long`
- `sendAvatar: String`

### `GiftInfo`
- `celebrityErbanNo: long`
- `celebrityUid: long`
- `displayable: boolean`
- `gifFile: String`
- `gifUrl: String`
- `giftCustomName: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `giftUrl: String`
- `goldPrice: int`
- `hasEffect: boolean`
- `hasGifPic: boolean`
- `hasLatest: boolean`
- `hasTimeLimit: boolean`
- `hasVapPic: boolean`
- `hasVggPic: boolean`
- `isLuckyGift: boolean`
- `isNobleGift: boolean`
- `isVoice: boolean`
- `luckyGiftTips: String`
- `picUrl: String`
- `seqNo: int`

### `GiftReceiveInfo`
- `avatar: String`
- `bigGift: int`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboId: long`
- `giftId: int`
- `giftInfo: GiftInfo`
- `giftNum: int`
- `giftSendTime: long`
- `headwearName: String`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `isRelatedToMe: boolean`
- `isWholeMic: boolean`
- `isWholeRoom: boolean`
- `nick: String`
- `personCount: int`
- `roomId: String`
- `roomIdList: List<Integer>`
- `roomType: int`
- `targetAvatar: String`
- `targetNick: String`
- `targetUid: long`
- `targetUids: List<Long>`

### `RankItemInfo`
- `age: int`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `countryIcon: String`
- `distance: double`
- `erbanNo: long`
- `experLevel: int`
- `experLevelPic: String`
- `gameDrawable: int`
- `gameType: int`
- `gender: int`
- `hasPrettyErbanNo: boolean`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `hideNo: boolean`
- `itemType: int`
- `livingRoomType: int`
- `medalList: List<String>`
- `nick: String`
- `noLevel: int`
- `recordTime: long`
- `roomOpenFlag: boolean`

### `RoomEvent`
- `account: String`
- `audioMicroVolumeExceptionUid: String`
- `barrageMsg: String`
- `blockInfo: BlockInfo`
- `chatRoomMember: IMChatRoomMember`
- `clientType: String`
- `code: int`
- `feeRoomReceiveSum: int`
- `freeMicroState: boolean`
- `fullScreenText: String`
- `giftId: int`
- `homeRoom: HomeRoom`
- `isBanSendMsg: boolean`
- `isLianMicroAgree: boolean`
- `isMovieRestartPlay: boolean`
- `isSwitchMicroPos: boolean`
- `json: String`
- `luckyBagInfo: LuckyBagInfo`
- `luckyPoundBannerInfo: LuckyPoundBannerInfo`
- `mChatRoomMessage: ChatRoomMessage`
- `messageId: String`
- `micPositionList: List<RtcVolumeInfo>`
- `micType: int`
- `movieSeekProcess: float`

### `RoomRankInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `itemType: int`
- `nick: String`
- `topList: List<RoomRankInfo>`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`
- `vipGrade: int`
- `goldSum: int`
- `sumGold: int`

### `LuckyPoundBannerInfo`
- `avatar: String`
- `giftName: String`
- `grade: String`
- `nick: String`
- `roomId: long`
- `roomType: int`
- `roomUid: long`
- `showEgg: boolean`
- `time: int`
- `timestamp: long`
- `title: String`
- `type: int`
- `uid: long`
- `url: String`
- `rocketWater: String`
- `rocketTime: String`
- `rocketGrade: String`
- `blastGrade: String`

### `RankingItemInfo`
- `avatar: String`
- `charmLevel: int`
- `charmLevelPic: String`
- `ctrbUid: long`
- `diamondSum: String`
- `experLevel: int`
- `experLevelPic: String`
- `gender: int`
- `goldSum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearVggUrl: String`
- `headwear_url: String`
- `nick: String`
- `rankingAvatarId: int`
- `sumGold: long`
- `videoRoomExperLevel: int`
- `videoRoomExperLevelPic: String`
- `vipGrade: int`

### `ComboGiftVoInfo`
- `avatar: String`
- `comboCount: long`
- `comboFrequencyCount: long`
- `comboId: String`
- `content: String`
- `currentNum: int`
- `giftAnim: GiftAnim`
- `giftId: long`
- `giftSendTime: long`
- `giftUrl: String`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `ignoreComboCount: int`
- `isApiRequest: boolean`
- `nick: String`
- `startTime: long`
- `uid: long`

### `GameFullBannerAttachment`
- `avatar: String`
- `bgVggUrl: String`
- `count: int`
- `erbanNo: Long`
- `gameConfigId: int`
- `gameType: int`
- `giftName: String`
- `giftNum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `isFull: boolean`
- `nick: String`
- `picUrl: String`
- `rewardType: int`
- `totalGold: int`
- `uid: long`

### `LuckyBagInfo`
- `avatar: String`
- `bagNum: int`
- `bagStatus: int`
- `bagType: String`
- `gold: int`
- `grabBagNum: int`
- `hadGrab: boolean`
- `itemType: int`
- `luckyBagsId: long`
- `nick: String`
- `recordTime: long`
- `remainSecond: int`
- `roomType: int`
- `roomUid: long`
- `totalGold: long`
- `uid: long`
- `vipGrade: int`

### `LuckyGiftAttachment`
- `avatar: String`
- `gear: Integer`
- `giftAnim: GiftAnim`
- `giftName: String`
- `giftPicUrl: String`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `nick: String`
- `outputGold: double`
- `playSoundEffect: Boolean`
- `proportion: double`
- `roomType: int`
- `roomUid: long`
- `showRebateInfo: Boolean`
- `uid: long`

### `RoomLevelInfo`
- `avatar: String`
- `currentExp: int`
- `erbanNo: long`
- `hasPrettyErbanNo: boolean`
- `managers: List<RoomLevelManagerInfo>`
- `noLevel: int`
- `rankVoList: List<RoomLevelContributionItemInfo>`
- `roomDesc: String`
- `roomLv: int`
- `roomLvIcon: String`
- `roomNotice: String`
- `roomType: int`
- `roomUid: long`
- `title: String`
- `totalExp: int`
- `vipGrade: int`

### `RoomTurntableAttachment`
- `initiatorUid: JsonKey`
- `run: JsonKey`
- `avatar: JsonKey`
- `people: JsonKey`
- `pond: JsonKey`
- `totalPeople: JsonKey`
- `gold: JsonKey`
- `participate: JsonKey`
- `uid: JsonKey`
- `roomUid: JsonKey`
- `headwearUrl: JsonKey`
- `headwearVggUrl: JsonKey`
- `headwearCustomize: JsonKey`
- `bgVggUrl: JsonKey`
- `isActive: JsonKey`
- `nick: JsonKey`

### `VideoRoomTagInfo`
- `children: String`
- `createTime: long`
- `defPic: String`
- `description: String`
- `id: int`
- `isHot: int`
- `istop: boolean`
- `name: String`
- `optPic: String`
- `pict: String`
- `seq: int`
- `status: boolean`
- `subRoomTags: List<VideoRoomTagInfo>`
- `tmpint: int`
- `tmpstr: String`
- `type: int`

### `CommonParamUtil`
- `os: JsonKey`
- `osVersion: JsonKey`
- `app: JsonKey`
- `ispType: JsonKey`
- `netType: JsonKey`
- `model: JsonKey`
- `appVersion: JsonKey`
- `appCode: JsonKey`
- `language: JsonKey`
- `deviceId: JsonKey`
- `isSimulator: JsonKey`
- `simulatorName: JsonKey`
- `systemLanguage: JsonKey`
- `channel: JsonKey`
- `simCountry: JsonKey`

### `MedalInfo`
- `details: String`
- `effectiveTime: String`
- `getTime: long`
- `grade: int`
- `have: boolean`
- `id: int`
- `isVipPit: boolean`
- `medalCustomize: List<SVGADynamicEntityInfo>`
- `name: String`
- `pit: int`
- `state: boolean`
- `type: int`
- `url: String`
- `urlMin: String`
- `vggUrl: String`

### `Missions`
- `beginnerMissions: List<BeginnerMissions>`
- `checkInMissions: List<CheckInMissions>`
- `continuousMissions: List<ContinuousMissions>`
- `dailyMissions: List<DailyMissions>`
- `mcoinNum: int`
- `completeDate: String`
- `freebiesId: int`
- `freebiesType: int`
- `mcoinAmount: int`
- `missionId: int`
- `missionName: String`
- `missionStatus: int`
- `needDays: int`
- `picUrl: String`
- `scheme: String`

### `AttentionInfo`
- `avatar: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `valid: boolean`

### `BurstGiftAttachment`
- `avatar: String`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `nick: String`
- `picUrl: String`
- `sendAvatar: String`
- `sendNick: String`
- `sendUid: long`
- `uid: long`
- `vggUrl: String`

### `FriendInfo`
- `avatar: String`
- `fansNum: long`
- `gender: int`
- `inRoom: boolean`
- `nick: String`
- `operatorStatus: int`
- `title: String`
- `type: int`
- `uid: long`
- `uidList: List<Long>`
- `userInRoom: RoomInfo`
- `valid: boolean`

### `RoomLevelManagerInfo`
- `account: long`
- `age: int`
- `avatar: String`
- `charm_level_pic: String`
- `countryFlag: String`
- `gender: int`
- `headwear_customize: List<SVGADynamicEntityInfo>`
- `headwear_url: String`
- `headwear_vgg_url: String`
- `nick: String`
- `video_room_exper_level_pic: String`
- `vip: VipDetailInfo`

### `CoupleInfo`
- `gender1: int`
- `gender2: int`
- `head1: String`
- `head2: String`
- `isTop: boolean`
- `nick1: String`
- `nick2: String`
- `rank: int`
- `sweet: String`
- `uid1: long`
- `uid2: long`

### `GameNotifyBannerBean`
- `avatar: String`
- `bgVggUrl: String`
- `gameConfigId: int`
- `giftName: String`
- `giftNum: int`
- `headwearCustomize: List<SVGADynamicEntityInfo>`
- `headwearUrl: String`
- `headwearVggUrl: String`
- `nick: String`
- `rewardType: int`
- `totalGold: int`

### `LuckyPoundConfigure`
- `grade1: int`
- `grade10: int`
- `grade2: int`
- `grade3: int`
- `grade4: int`
- `grade5: int`
- `grade6: int`
- `grade7: int`
- `grade8: int`
- `grade9: int`
- `show: int`

### `ActionDialogInfo`
- `actAlertVersion: String`
- `actId: int`
- `actName: String`
- `alertWin: boolean`
- `alertWinLoc: String`
- `alertWinPic: String`
- `skipType: int`
- `skipUrl: String`
- `isContainsWebCDN: boolean`
- `withoutDomainUrl: String`

### `AttentionNormalInfo`
- `avatar: String`
- `erbanNo: long`
- `gender: int`
- `isFollow: boolean`
- `nick: String`
- `roomType: int`
- `roomUid: long`
- `uid: long`
- `vggUrl: String`
- `vipGrade: int`

### `FriendNormalInfo`
- `avatar: String`
- `erbanNo: long`
- `gender: int`
- `isFollow: boolean`
- `nick: String`
- `roomType: int`
- `roomUid: long`
- `uid: long`
- `vggUrl: String`
- `vipGrade: int`

### `MedalWallInfo`
- `details: String`
- `grade: int`
- `have: boolean`
- `id: int`
- `medalCustomize: List<SVGADynamicEntityInfo>`
- `name: String`
- `time: long`
- `type: int`
- `url: String`
- `vggUrl: String`

### `ChargeItemInfo`
- `channel: int`
- `chargeProdId: String`
- `giftGoldNum: int`
- `isSelected: boolean`
- `money: double`
- `prodDesc: String`
- `prodName: String`
- `prodNameNew: String`
- `specialDesc: String`

### `EggGiftInfo`
- `createTime: long`
- `giftId: int`
- `giftName: String`
- `giftNum: int`
- `giftType: int`
- `goldCost: int`
- `goldPrice: int`
- `picUrl: String`
- `vggUrl: String`

### `MicroApplyInfo`
- `avatar: String`
- `experLevel: int`
- `gender: int`
- `hasOperator: boolean`
- `nick: String`
- `score: int`
- `type: int`
- `uid: long`
- `vipGrade: int`

### `UserExperInfo`
- `avatar: String`
- `exp: long`
- `leftGoldNum: long`
- `levelName: String`
- `levelPercent: double`
- `levelPic: String`
- `levelSeq: int`
- `maxLevel: boolean`
- `uid: long`

### `VipDetailInfo`
- `hasAntiKick: boolean`
- `hasAntiMute: boolean`
- `hasEntranceEffect: boolean`
- `hasVipGift: boolean`
- `hasVipSeat: boolean`
- `vggUrl: String`
- `vipGrade: int`
- `vipName: String`
- `vipPic: String`

### `BannerInfo`
- `active: boolean`
- `bannerCustomize: List<SVGADynamicEntityInfo>`
- `bannerId: int`
- `bannerName: String`
- `bannerPic: String`
- `skipType: int`
- `skipUri: String`
- `vggUrl: String`

### `FirstChargeInfo`
- `awards: List<FirstChargeRewardInfo>`
- `chargeProdId: String`
- `completed: boolean`
- `desc: String`
- `gear: int`
- `price: String`
- `received: boolean`
- `showUp: boolean`

### `LuckyBagRecordInfo`
- `avatar: String`
- `bagNum: int`
- `grabBagNum: int`
- `nick: String`
- `records: List<LuckyBagInfo>`
- `totalGold: int`
- `uid: long`
- `vipGrade: int`

### `RoomLuckyTips`
- `avatar: String`
- `golds: long`
- `html: String`
- `msg: String`
- `nick: String`
- `notShowUids: List<Long>`
- `roomId: long`
- `roomUserNick: String`

### `UserExperienceUpdateInfo`
- `charmLevelPic: String`
- `charmLevelSeq: int`
- `experienceLevelPic: String`
- `experienceLevelSeq: int`
- `msg: String`
- `uid: int`
- `videoRoomLevelPic: String`
- `videoRoomLevelSeq: int`

### `WalletInfo`
- `amount: int`
- `depositNum: int`
- `diamondNum: double`
- `goldNum: double`
- `isFirstCharge: boolean`
- `isFirstChargeMonthly: boolean`
- `redbeanNum: double`
- `uid: long`

### `AnchorMissionInfo`
- `hasNextMission: boolean`
- `missionId: int`
- `nextDiamondNum: long`
- `nextLiveTime: long`
- `nextMissionId: int`
- `roomAvatarIcon: String`
- `starIcon: String`

## 4. قواعد البيانات (Room & SQLite)


- `CREATE TABLE lookupDB (host TEXT PRIMARY KEY,result TEXT)`
- `DROP TABLE IF EXISTS lookupDB`

## 5. مفاتيح التخزين المحلي (SharedPreferences / MMKV — 8)
- `HTTPDNSFile`
- `httpdnsIps_timestamp`
- `httpdnsIps`
- `httpType`
- `BuglySdkInfos`
- `LAST_CLEARED_TIME`
- `SUGGESTED_EVENTS_HISTORY`
- `is_referrer_updated`

## 6. Manifest `<meta-data>` و `BuildConfig`
- `com.juxiao.jni.test` = `ca-app-pub-3940256099942544~3347511713`
- `com.google.firebase.messaging.default_notification_color` = `@color/black`
- `com.google.firebase.messaging.default_notification_icon` = `@mipmap/ic_launcher`
- `io.branch.sdk.BranchKey` = `key_live_pf3sFf2wGM4LyGg1Jcsy7ocmBqo3vsRx`
- `io.branch.sdk.BranchKey.test` = `key_test_ebZqtj6tPJ9GvJoZPlJzDpmdEra9ryLP`
- `com.facebook.sdk.ApplicationId` = `@string/facebook_app_id`
- `com.facebook.accountkit.ApplicationName` = `@string/app_name`
- `com.facebook.accountkit.ClientToken` = `@string/facebook_app_secret`
- `androidx.work.WorkManagerInitializer` = `androidx.startup`
- `androidx.emoji2.text.EmojiCompatInitializer` = `androidx.startup`
- `androidx.lifecycle.ProcessLifecycleInitializer` = `androidx.startup`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/file_paths`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/provider_paths`
- `com.huawei.hms.client.appid` = `appid=106785379`
- `com.huawei.hms.client.cpid` = `cpid=30086000596310428`
- `android.support.FILE_PROVIDER_PATHS` = `@xml/ps_file_paths`
- `com.google.android.gms.cloudmessaging.FINISHED_AFTER_HANDLED` = `true`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.messaging.FirebaseMessagingRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.ktx.FirebaseAuthLegacyRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.perf.FirebasePerfRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.auth.FirebaseAuthRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.FirebaseRemoteConfigKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.remoteconfig.RemoteConfigRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.appcheck.FirebaseAppCheckRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.sessions.FirebaseSessionsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.installations.FirebaseInstallationsRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.ktx.FirebaseCommonLegacyRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.datatransport.TransportRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.FirebaseCommonKtxRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.firebase.components:com.google.firebase.abt.component.AbtRegistrar` = `com.google.firebase.components.ComponentRegistrar`
- `com.google.android.play.billingclient.version` = `8.3.0`
- `backend:com.google.android.datatransport.cct.CctBackendFactory` = `cct`
- `com.bumptech.glide.integration.okhttp3.OkHttpGlideModule` = `GlideModule`
- `androidx.credentials.CREDENTIAL_PROVIDER_KEY` = `androidx.credentials.playservices.CredentialProviderPlayServicesImpl`
- `com.juxiao.library_utils.BuildConfig.BUILD_TYPE`
- `com.juxiao.library_utils.BuildConfig.DEBUG`
- `com.juxiao.library_utils.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.tongdaxing.xchat_core.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_core.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_core.BuildConfig.LIBRARY_PACKAGE_NAME`
- `com.tongdaxing.xchat_framework.BuildConfig.BUILD_TYPE`
- `com.tongdaxing.xchat_framework.BuildConfig.DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_DEBUG`
- `com.tongdaxing.xchat_framework.BuildConfig.IS_RELEASE`
- `com.tongdaxing.xchat_framework.BuildConfig.LIBRARY_PACKAGE_NAME`

## 7. تفكيك التطبيقات الهجينة (React Native / Flutter / Capacitor / Unity)
- **الأطر الهجينة المكتشفة**: _Native Java/Kotlin only_
- **ملفات الأصول الهجينة المفحوصة**: 0
- **مسارات API الهجينة المستخرجة (0)**:
- None

---

# تقرير فصل كود التطبيق عن مكتبات الطرف الثالث — com.kiyo.mobile

- **إجمالي الكلاسات المحللة عبر JADX/DEX**: 41288
- **ملفات Java النظيفة داخل `gradle-scaffold/app/src/main/java/`**: 2421
- **كلاسات R8 المعزولة في `r8-obfuscated-bundles/`**: 1786
- **المكتبات المكتشفة في `build.gradle.kts`**: agora-rtc, appcompat, appsflyer, compose, constraintlayout, core-ktx, coroutines, databinding, firebase-auth, firebase-core, gson, hilt, lifecycle, lottie, material, mmkv, okhttp, recyclerview, retrofit, room, viewpager2, work

## 1. حزم التطبيق الأساسية (First-Party)
| الحزمة | عدد الكلاسات |
| --- | ---: |
| First-Party (com.kiyo.mobile) | 2208 |

## 2. مكتبات الطرف الثالث والتعتيم (Third-Party & R8)
| المكتبة / المزود | عدد الكلاسات |
| --- | ---: |
| Google / Firebase / Play Services | 10394 |
| AndroidX / Jetpack | 8566 |
| Other / Partner Packages | 6970 |
| NetEase IM (NIM) | 4358 |
| R8 / ProGuard Obfuscated Packages | 3799 |
| Media / UI Libraries | 1376 |
| Kotlin / Coroutines | 1278 |
| Agora RTC / Voice / Video | 981 |
| Networking (OkHttp / Retrofit / Gson) | 631 |
| Storage (MMKV / Realm / SQLCipher) | 586 |
| AppsFlyer / Analytics | 141 |

## 3. إصدارات المكتبات من `META-INF/*.version`
- `androidx.activity:activity` -> `1.8.0`
- `androidx.activity:activity-ktx` -> `1.8.0`
- `androidx.annotation:annotation-experimental` -> `1.4.1`
- `androidx.appcompat:appcompat` -> `1.7.1`
- `androidx.appcompat:appcompat-resources` -> `1.7.1`
- `androidx.asynclayoutinflater:asynclayoutinflater` -> `1.0.0`
- `androidx.autofill:autofill` -> `1.0.0`
- `androidx.browser:browser` -> `1.4.0`
- `androidx.cardview:cardview` -> `1.0.0`
- `androidx.compose.animation:animation` -> `1.6.0-alpha07`
- `androidx.compose.animation:animation-core` -> `1.6.0-alpha07`
- `androidx.compose.foundation:foundation` -> `1.6.0-alpha07`
- `androidx.compose.foundation:foundation-layout` -> `1.6.0-alpha07`
- `androidx.compose.runtime:runtime` -> `1.6.0-alpha07`
- `androidx.compose.runtime:runtime-saveable` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-geometry` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-graphics` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-text` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-unit` -> `1.6.0-alpha07`
- `androidx.compose.ui:ui-util` -> `1.6.0-alpha07`
- `androidx.constraintlayout:constraintlayout` -> `2.2.0-alpha13`
- `androidx.constraintlayout:constraintlayout-compose` -> `1.1.0-alpha13`
- `androidx.coordinatorlayout:coordinatorlayout` -> `1.1.0`
- `androidx.core:core` -> `1.13.1`
- `androidx.core:core-ktx` -> `1.13.1`
- `androidx.core:core-viewtree` -> `1.0.0`
- `androidx.credentials:credentials` -> `1.2.0-rc01`
- `androidx.credentials:credentials-play-services-auth` -> `1.2.0-rc01`
- `androidx.cursoradapter:cursoradapter` -> `1.0.0`
- `androidx.customview:customview` -> `1.1.0`
- `androidx.customview:customview-poolingcontainer` -> `1.0.0`
- `androidx.databinding:baseAdapters` -> `8.9.1`
- `androidx.databinding:databindingKtx` -> `8.9.1`
- `androidx.databinding:library` -> `8.9.1`
- `androidx.databinding:viewbinding` -> `8.9.1`
- `androidx.datastore:datastore` -> `1.0.0`
- `androidx.datastore:datastore-preferences` -> `1.0.0`
- `androidx.documentfile:documentfile` -> `1.0.0`
- `androidx.drawerlayout:drawerlayout` -> `1.1.1`
- `androidx.dynamicanimation:dynamicanimation` -> `1.0.0`
- `androidx.emoji2:emoji2` -> `1.3.0`
- `androidx.emoji2:emoji2-views-helper` -> `1.3.0`
- `androidx.exifinterface:exifinterface` -> `1.3.6`
- `androidx.fragment:fragment` -> `1.5.5`
- `androidx.fragment:fragment-ktx` -> `1.5.5`
- `androidx.interpolator:interpolator` -> `1.0.0`
- `androidx.legacy:legacy-support-core-ui` -> `1.0.0`
- `androidx.legacy:legacy-support-core-utils` -> `1.0.0`
- `androidx.legacy:legacy-support-v4` -> `1.0.0`
- `androidx.lifecycle:lifecycle-extensions` -> `2.1.0`
- `androidx.lifecycle:lifecycle-livedata` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core` -> `2.9.4`
- `androidx.lifecycle:lifecycle-livedata-core-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-process` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime` -> `2.9.4`
- `androidx.lifecycle:lifecycle-runtime-ktx` -> `2.9.4`
- `androidx.lifecycle:lifecycle-service` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel` -> `2.9.4`
- `androidx.lifecycle:lifecycle-viewmodel-ktx` -> `2.9.4`

---

# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.kiyo.mobile

- **عدد ملفات `.so`**: 29
- **استدعاءات `System.loadLibrary`**: 5
- **دوال `native` المصرح بها في JADX**: 23

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28749 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libartemis.so` | ELF64 | Yes | FULL | Yes | Yes | 130 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libconscrypt_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 2078 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libfusionstorage.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9211 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libkiyoandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 62 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libmp3lame.so` | ELF64 | Yes | FULL | Yes | Yes | 237 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 9 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libquicclient-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 5155 KB |
| `lib/arm64-v8a/librealm-jni.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 8327 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 305 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libartemis.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (10)**: `JNI_OnLoad`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_dig`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisDig_initialize_1native`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmpIpv6_pingIcmpIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisIcmp_pingIcmp`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTcp_tcpPing`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTelnet_telnet`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouterIpv6_tracerouteIpv6`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisTraceRouter_traceroute`, `Java_com_netease_yunxin_artemis_ArtemisTask_YXArtemisUdp_udpPing`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libconscrypt_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libfusionstorage.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (13)**: `JNI_OnLoad`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_disposeNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_getDownloadURLNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_initNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyCheckState`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_notifyFailureNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_pickUpCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setListenerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimerProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_setTimestampProviderNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_triggerTimerNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updateCredentialNative`, `Java_com_netease_nimlib_fusionstorage_crossplatform_StorageManager_updatePolicyNative`

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (44)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetMessageDelayStaticsInfo`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libkiyoandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libmp3lame.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_com_czt_mp3recorder_util_LameUtil_init`, `Java_com_czt_mp3recorder_util_LameUtil_encode`, `Java_com_czt_mp3recorder_util_LameUtil_flush`, `Java_com_czt_mp3recorder_util_LameUtil_close`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libquicclient-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_netease_nimlib_quic_QuicClient_nativeClose`, `Java_com_netease_nimlib_quic_QuicClient_nativeConnect`, `Java_com_netease_nimlib_quic_QuicClient_nativeCreate`, `Java_com_netease_nimlib_quic_QuicClient_nativeDestroy`, `Java_com_netease_nimlib_quic_QuicClient_nativeGetQuicStats`, `Java_com_netease_nimlib_quic_QuicClient_nativeSend`

### `lib/arm64-v8a/librealm-jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_realm_RealmQuery_nativeSerializeQuery`, `Java_io_realm_internal_CheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnCount`, `Java_io_realm_internal_CheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnKey`, `Java_io_realm_internal_CheckedRow_nativeGetColumnType`, `Java_io_realm_internal_UncheckedRow_nativeGetColumnType`, `Java_io_realm_internal_CheckedRow_nativeGetLong`, `Java_io_realm_internal_UncheckedRow_nativeGetLong`, `Java_io_realm_internal_CheckedRow_nativeGetBoolean`, `Java_io_realm_internal_UncheckedRow_nativeGetBoolean`, `Java_io_realm_internal_CheckedRow_nativeGetFloat`, `Java_io_realm_internal_UncheckedRow_nativeGetFloat`, `Java_io_realm_internal_CheckedRow_nativeGetDouble`, `Java_io_realm_internal_UncheckedRow_nativeGetDouble`, `Java_io_realm_internal_CheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_UncheckedRow_nativeGetTimestamp`, `Java_io_realm_internal_CheckedRow_nativeGetString`, `Java_io_realm_internal_UncheckedRow_nativeGetString`, `Java_io_realm_internal_CheckedRow_nativeGetByteArray`, `Java_io_realm_internal_UncheckedRow_nativeGetByteArray`, `Java_io_realm_internal_CheckedRow_nativeGetLink`, `Java_io_realm_internal_UncheckedRow_nativeGetLink`, `Java_io_realm_internal_CheckedRow_nativeIsNullLink`, `Java_io_realm_internal_UncheckedRow_nativeIsNullLink`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.czt.mp3recorder.util.LameUtil calls System.loadLibrary("mp3lame")`
- `com.juxiao.jni.JniUtils calls System.loadLibrary("kiyoandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`
- `com.turingfd.sdk.pri_mini.c3 calls System.loadLibrary("turingpri_mini")`

## 4. الدوال الأصلية (`native`)
- `com.czt.mp3recorder.util.LameUtil -> native void close()`
- `com.czt.mp3recorder.util.LameUtil -> native int encode(short[] sArr, short[] sArr2, int i, byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native int flush(byte[] bArr)`
- `com.czt.mp3recorder.util.LameUtil -> native void init(int i, int i6, int i7, int i8, int i9)`
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f90_D97A2DB9093760EF(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j90_D97A2DB9093760EF()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k90_D97A2DB9093760EF(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l90_D97A2DB9093760EF(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m90_D97A2DB9093760EF(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`

---

# Smart R8 / ProGuard Behavior Map — com.kiyo.mobile

- **Total Quarantined R8 Classes**: 1786
- **High-Signal Functional Classes Identified**: 94

## 1. Behavioral Category Breakdown
| Functional Role | R8 Classes |
| --- | ---: |
| Helper / Model | 1692 |
| Networking / API | 50 |
| UI / Navigation | 16 |
| Crypto / TLS | 15 |
| Storage / Prefs / MMKV | 8 |
| WebView / JS Bridge | 3 |
| SQL / Room DB | 3 |

## 2. Obfuscated Class Role Index
| R8 Class Path | Detected Role(s) | Key Signals / URLs |
| --- | --- | --- |
| `l/d.java` | UI / Navigation | - |
| `ae/d.java` | WebView / JS Bridge | WebView API usage |
| `ae/g.java` | WebView / JS Bridge | WebView API usage |
| `ae/j.java` | WebView / JS Bridge | WebView API usage |
| `b5/b.java` | Networking / API | - |
| `c6/a.java` | Networking / API | - |
| `d2/d.java` | SQL / Room DB | SQLite / Room access |
| `d4/c.java` | Storage / Prefs / MMKV | - |
| `d4/t.java` | Storage / Prefs / MMKV | - |
| `dc/b.java` | UI / Navigation | - |
| `df/a.java` | Networking / API | URL: https://h.trace.qq.com/kv?attaid=0f500064192&token=4725229671&carrier= |
| `dh/a.java` | UI / Navigation | - |
| `eh/a.java` | Networking / API | URL: https://github.com/ReactiveX/RxJava/wiki/Plugins |
| `eh/e.java` | Networking / API | URL: https://github.com/ReactiveX/RxJava/wiki/Plugins |
| `eh/i.java` | Networking / API | URL: https://github.com/ReactiveX/RxJava/wiki/Plugins |
| `eh/m.java` | Networking / API | URL: https://github.com/ReactiveX/RxJava/wiki/Plugins |
| `eh/s.java` | Networking / API | URL: https://github.com/ReactiveX/RxJava/wiki/Plugins |
| `g3/a.java` | Networking / API | - |
| `ge/a.java` | Storage / Prefs / MMKV | Key/Pref: HTTPDNSFile |
| `he/a.java` | Storage / Prefs / MMKV | Key/Pref: BuglySdkInfos |
| `i3/b.java` | Crypto / TLS | - |
| `i3/c.java` | Crypto / TLS | - |
| `i3/d.java` | Crypto / TLS | - |
| `i3/e.java` | Crypto / TLS | - |
| `ja/d.java` | UI / Navigation | - |
| `k3/k.java` | Crypto / TLS | - |
| `k4/l.java` | Storage / Prefs / MMKV | - |
| `kb/b.java` | UI / Navigation | - |
| `m3/h.java` | Crypto / TLS | - |
| `m6/a.java` | Storage / Prefs / MMKV | - |
| `md/g.java` | Networking / API | - |
| `ni/a.java` | Networking / API | - |
| `ni/b.java` | Networking / API, Crypto / TLS | - |
| `o3/k.java` | Crypto / TLS | - |
| `o4/b.java` | Storage / Prefs / MMKV | Key/Pref: SUGGESTED_EVENTS_HISTORY |
| `of/k.java` | Networking / API | URL: https://res.kiyolive.com/ |
| `oi/a.java` | Networking / API | - |
| `pb/d.java` | UI / Navigation | - |
| `pb/g.java` | UI / Navigation | - |
| `pf/b.java` | Crypto / TLS | - |
| `pi/a.java` | Networking / API | - |
| `pi/b.java` | Networking / API | - |
| `pi/c.java` | Networking / API | - |
| `pi/d.java` | Networking / API | - |
| `pi/e.java` | Networking / API | - |
| `pi/f.java` | Networking / API | - |
| `pi/g.java` | Networking / API | - |
| `pi/h.java` | Networking / API | - |
| `pi/i.java` | Networking / API | - |
| `pi/j.java` | Networking / API | - |
| `qb/f.java` | UI / Navigation | - |
| `qg/a.java` | UI / Navigation | - |
| `re/a.java` | Networking / API | - |
| `s3/f.java` | Crypto / TLS | - |
| `s4/t.java` | Storage / Prefs / MMKV | - |
| `sa/g.java` | UI / Navigation | - |
| `sa/k.java` | UI / Navigation | - |
| `si/c.java` | Networking / API | - |
| `tb/b.java` | UI / Navigation | - |
| `te/a.java` | SQL / Room DB | SQLite / Room access |
| `ui/b.java` | Networking / API | URL: http://www.slf4j.org/codes.html#StaticLoggerBinder |
| `vc/c.java` | UI / Navigation | - |
| `vf/c.java` | UI / Navigation | - |
| `vf/g.java` | UI / Navigation | - |
| `w2/b.java` | Networking / API | - |
| `w7/b.java` | UI / Navigation | - |
| `we/a.java` | Crypto / TLS | Crypto: Cipher.getInstance("AES/CBC/PKCS7Padding" |
| `we/b.java` | Networking / API | - |
| `we/c.java` | Networking / API | - |
| `wf/c.java` | Networking / API | URL: https://www.turingfraud.net:30013 |
| `wi/a.java` | Networking / API | - |
| `wi/b.java` | Networking / API | - |
| `wi/c.java` | Networking / API | - |
| `wi/d.java` | Networking / API | - |
| `wi/e.java` | Networking / API | - |
| `wi/f.java` | Networking / API | - |
| `wi/g.java` | Networking / API | - |
| `xe/a.java` | Crypto / TLS | Crypto: Cipher.getInstance("DES/ECB/PKCS5Padding" |
| `xe/b.java` | Networking / API | - |
| `xe/c.java` | Networking / API | - |
| `xi/a.java` | Networking / API | - |
| `xi/b.java` | Networking / API | - |
| `xi/c.java` | Networking / API | - |
| `yd/a.java` | Network