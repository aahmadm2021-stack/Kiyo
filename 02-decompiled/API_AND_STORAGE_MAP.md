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
