# Attack Surface & ADB Verification Matrix — com.kiyo.mobile

- **Exported Non-Launcher Components**: 18
- **Unprotected (Missing android:permission)**: 12
- **Custom Deep-Link URIs**: 9
- **WebView JS Bridges**: 3

## 1. Exported Component Surface Table
| Risk | Type | Component | Permission | Deep Links / Actions |
| --- | --- | --- | --- | --- |
| HIGH | `service` | `com.netease.nimlib.mixpush.fcm.FCMTokenService` | `(none)` | `com.google.firebase.INSTANCE_ID_EVENT` |
| HIGH | `receiver` | `com.appsflyer.MultipleInstallBroadcastReceiver` | `(none)` | `com.android.vending.INSTALL_REFERRER` |
| HIGH | `activity` | `com.facebook.CustomTabActivity` | `(none)` | `fb588226492866039://*/`, `fbconnect://cct.com.kiyo.mobile/` |
| LOW | `service` | `com.netease.nimlib.job.NIMJobService` | `android.permission.BIND_JOB_SERVICE` | - |
| HIGH | `activity` | `com.kiyo.mobile.room.gift.activity.SendGiftActivity` | `(none)` | `com.kiyo.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| HIGH | `activity` | `com.kiyo.mobile.ui.RoomNotificationActivity` | `(none)` | `com.kiyo.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| HIGH | `activity` | `com.kiyo.mobile.ui.launch.activity.SplashActivity` | `(none)` | `juxiao://*/`, `https://kiyolive.app/`, `https://*/`, `https://res.kiyolive.com/front/share/share.html`, `https://kiyo.vchat-onlie.com/front/share/share.html` |
| HIGH | `provider` | `com.facebook.FacebookContentProvider` | `(none)` | - |
| HIGH | `service` | `com.kiyo.mobile.service.DaemonService` | `(none)` | - |
| HIGH | `activity` | `com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity` | `(none)` | `com.kiyo.mobile.ui.EmptyActivity`, `android.intent.action.VIEW` |
| LOW | `receiver` | `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `com.google.android.c2dm.permission.SEND` | `com.google.android.c2dm.intent.RECEIVE` |
| HIGH | `activity` | `com.google.firebase.auth.internal.GenericIdpActivity` | `(none)` | `genericidp://firebase.auth/` |
| HIGH | `activity` | `com.google.firebase.auth.internal.RecaptchaActivity` | `(none)` | `recaptcha://firebase.auth/` |
| HIGH | `activity` | `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity` | `(none)` | - |
| LOW | `service` | `com.google.android.gms.auth.api.signin.RevocationBoundService` | `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION` | - |
| LOW | `service` | `androidx.work.impl.background.systemjob.SystemJobService` | `android.permission.BIND_JOB_SERVICE` | - |
| LOW | `receiver` | `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `android.permission.DUMP` | `androidx.work.diagnostics.REQUEST_DIAGNOSTICS` |
| LOW | `receiver` | `androidx.profileinstaller.ProfileInstallReceiver` | `android.permission.DUMP` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE` |

## 2. Ready-to-Run ADB Verification Commands
### 1. [HIGH] `service` — `com.netease.nimlib.mixpush.fcm.FCMTokenService`
- **Permission**: `(none)`
```bash
adb shell am startservice -n "com.kiyo.mobile/com.netease.nimlib.mixpush.fcm.FCMTokenService" -a "com.google.firebase.INSTANCE_ID_EVENT"
```

### 2. [HIGH] `receiver` — `com.appsflyer.MultipleInstallBroadcastReceiver`
- **Permission**: `(none)`
```bash
adb shell am broadcast -n "com.kiyo.mobile/com.appsflyer.MultipleInstallBroadcastReceiver" -a "com.android.vending.INSTALL_REFERRER"
```

### 3. [HIGH] `activity` — `com.facebook.CustomTabActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "fb588226492866039://test/" "com.kiyo.mobile"
```

### 4. [LOW] `service` — `com.netease.nimlib.job.NIMJobService`
- **Permission**: `android.permission.BIND_JOB_SERVICE`
```bash
adb shell am startservice -n "com.kiyo.mobile/com.netease.nimlib.job.NIMJobService"
```

### 5. [HIGH] `activity` — `com.kiyo.mobile.room.gift.activity.SendGiftActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.kiyo.mobile/com.kiyo.mobile.room.gift.activity.SendGiftActivity"
```

### 6. [HIGH] `activity` — `com.kiyo.mobile.ui.RoomNotificationActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.kiyo.mobile/com.kiyo.mobile.ui.RoomNotificationActivity"
```

### 7. [HIGH] `activity` — `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "juxiao://test/" "com.kiyo.mobile"
```

### 8. [HIGH] `provider` — `com.facebook.FacebookContentProvider`
- **Permission**: `(none)`
```bash
adb shell content query --uri "content://com.facebook.app.FacebookContentProvider588226492866039/"
```

### 9. [HIGH] `service` — `com.kiyo.mobile.service.DaemonService`
- **Permission**: `(none)`
```bash
adb shell am startservice -n "com.kiyo.mobile/com.kiyo.mobile.service.DaemonService"
```

### 10. [HIGH] `activity` — `com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.kiyo.mobile/com.kiyo.mobile.ui.wallet.activity.WalletHalfScreenActivity"
```

### 11. [LOW] `receiver` — `com.google.firebase.iid.FirebaseInstanceIdReceiver`
- **Permission**: `com.google.android.c2dm.permission.SEND`
```bash
adb shell am broadcast -n "com.kiyo.mobile/com.google.firebase.iid.FirebaseInstanceIdReceiver" -a "com.google.android.c2dm.intent.RECEIVE"
```

### 12. [HIGH] `activity` — `com.google.firebase.auth.internal.GenericIdpActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "genericidp://firebase.auth/" "com.kiyo.mobile"
```

### 13. [HIGH] `activity` — `com.google.firebase.auth.internal.RecaptchaActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "recaptcha://firebase.auth/" "com.kiyo.mobile"
```

### 14. [HIGH] `activity` — `com.facebook.accountkit.ui.AccountKitEmailRedirectActivity`
- **Permission**: `(none)`
```bash
adb shell am start -n "com.kiyo.mobile/com.facebook.accountkit.ui.AccountKitEmailRedirectActivity"
```

### 15. [LOW] `service` — `com.google.android.gms.auth.api.signin.RevocationBoundService`
- **Permission**: `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION`
```bash
adb shell am startservice -n "com.kiyo.mobile/com.google.android.gms.auth.api.signin.RevocationBoundService"
```

### 16. [LOW] `service` — `androidx.work.impl.background.systemjob.SystemJobService`
- **Permission**: `android.permission.BIND_JOB_SERVICE`
```bash
adb shell am startservice -n "com.kiyo.mobile/androidx.work.impl.background.systemjob.SystemJobService"
```

### 17. [LOW] `receiver` — `androidx.work.impl.diagnostics.DiagnosticsReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.kiyo.mobile/androidx.work.impl.diagnostics.DiagnosticsReceiver" -a "androidx.work.diagnostics.REQUEST_DIAGNOSTICS"
```

### 18. [LOW] `receiver` — `androidx.profileinstaller.ProfileInstallReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.kiyo.mobile/androidx.profileinstaller.ProfileInstallReceiver" -a "androidx.profileinstaller.action.INSTALL_PROFILE"
```

## 3. Exposed WebView `@JavascriptInterface` Bridges
- `com/kiyo/mobile/ui/web/activity/BaseWebViewActivity.java`: `window.androidJsObj` -> `V2()`
- `com/kiyo/mobile/ui/web/dialog/WebViewGameDialog.java`: `window.androidJsObj` -> `bVar`
- `com/kiyo/mobile/ui/web/dialog/WebViewStatusDialog.java`: `window.androidJsObj` -> `bVar`
