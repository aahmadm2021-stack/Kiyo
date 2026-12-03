# AI Studio Strict App Reconstruction Blueprint — `com.kiyo.mobile`

> **IMPORTANT FOR THE AI MODEL**:
> This document is the structural index for the REAL Android application **`com.kiyo.mobile`**.
> Do **NOT** invent a generic template or guess unrelated features. Every screen, navigation flow, API call, and label MUST match the real extracted files below.

## Where the Full Source Code Lives (Read Before Writing Code)
- **For Google AI Studio / GitHub Web Upload**: Upload the flat folder `04-compact-upload-pack/` and **read `00_READ_THIS_FIRST_AI_GUIDE.md` first**, then `01_PROJECT_AND_MANIFEST.md`, `02_ARCHITECTURE_API_AND_NAVIGATION.md`, `03_RESOURCES_VALUES_AND_LAYOUTS.md`, `04_APP_SOURCE_PART_*.java.txt`, and `05_R8_PRIORITY_LOGIC_PART_*.java.txt`.
- **For Local Android Studio / Gradle Agents**: Work inside `02-decompiled/gradle-scaffold/` (read `AGENTS.md` there). Clean Java source lives in `02-decompiled/gradle-scaffold/app/src/main/java/`, decoded XML/layouts in `app/src/main/res/`, and quarantined R8 classes in `02-decompiled/r8-obfuscated-bundles/`.

---

## 1. App Identity & Stack
- **Package ID**: `com.kiyo.mobile`
- **Version**: `1.0.6.2` (minSdk 23 · targetSdk 33)
- **Launcher Screen**: `com.kiyo.mobile.ui.launch.activity.SplashActivity`
- **Total DEX Classes**: 26,564 total -> **1,155 core app classes** isolated after removing SDK & compiler noise
- **Detected Capabilities / SDKs**: appcompat, constraintlayout, core-ktx, lifecycle, recyclerview, room, work, lottie, appsflyer, glide, facebook-sdk, material, firebase-core, firebase-analytics, firebase-auth, firebase-messaging, gson, coroutines, okhttp, retrofit, netease-nim, mmkv, hilt, rxjava3, agora-rtc

---

## 2. Extracted Visual Palette (Hex Tokens)
- `#F2475C` (layout-color, used 12x)
- `#FFFFFF` (layout-color, used 11x)
- `#333333` (layout-color, used 7x)
- `#4DFFFFFF` (layout-color, used 5x)
- `#FFEFD3` (layout-color, used 5x)
- `#FF495C` (layout-color, used 5x)
- `#999999` (layout-color, used 5x)
- `#A16C2F` (layout-color, used 4x)
- `#FFECEC` (layout-color, used 4x)
- `#F7F2F2` (layout-color, used 4x)
- `#B6450B` (layout-color, used 4x)
- `#F5F5F5` (layout-color, used 3x)
- `#FFF6E7` (layout-color, used 3x)
- `#FC7870` (layout-color, used 3x)
- `#FF98AA` (layout-color, used 3x)
- `#E8459D` (layout-color, used 3x)
- `#00C1FF` (layout-color, used 3x)
- `#2271FF` (layout-color, used 3x)
- `#26FFFFFF` (layout-color, used 3x)
- `#9E9E9E` (layout-color, used 3x)
- `#ACAEAD` (layout-color, used 3x)
- `#F8F9FA` (layout-color, used 3x)
- `#F97270` (layout-color, used 3x)
- `#FA7C62` (layout-color, used 3x)

---

## 3. Core Screens & Navigation Map (From AndroidManifest + App Classes)
### Activities (63 app screens)
- `com.kiyo.mobile.ui.RoomNotificationActivity`
- `com.kiyo.mobile.ui.launch.activity.SplashActivity` **[LAUNCHER]** (DeepLinks: juxiao://kiyolive.app, juxiao://17zkc.app.link, juxiao://17zkc-alternate.app.link, https://kiyolive.app, https://17zkc.app.link, https://17zkc-alternate.app.link, https://res.kiyolive.com, https://kiyo.vchat-onlie.com)
- `com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity`
- `com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity`
- `com.kiyo.mobile.ui.login.activity.PasswordLoginActivity`
- `com.kiyo.mobile.ui.search.SearchActivity`
- `com.kiyo.mobile.ui.MainActivity`
- `com.kiyo.mobile.ui.launch.activity.NimMiddleProcessActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity`
- `com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity`
- `com.kiyo.mobile.room.audio.activity.MusicPlayerListActivity`
- `com.kiyo.mobile.room.audio.activity.ScanLocalMusicListActivity`
- `com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity`
- `com.kiyo.mobile.ui.me.user.activity.ModifyUserInfoActivity`
- `com.kiyo.mobile.ui.wallet.activity.WalletActivity`
- `com.kiyo.mobile.ui.me.setting.activity.SettingActivity`
- `com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity`
- `com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity`
- `com.kiyo.mobile.ui.message.activity.AttentionListActivity`
- `com.kiyo.mobile.ui.message.activity.FriendsListActivity`
- `com.kiyo.mobile.ui.me.setting.activity.AboutActivity`
- `com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity`
- `com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity`
- `com.kiyo.mobile.ui.web.activity.CommonWebViewActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomInviteActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.DressUpMallBackpackActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomTopicActivity`
- `com.kiyo.mobile.ui.me.bills.activity.BillsActivity`
- `com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomPlayTipActivity`
- `com.kiyo.mobile.ui.message.activity.BlackListActivity`
- `com.kiyo.mobile.ui.rank.activity.RankingChatListActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog`
- `com.kiyo.mobile.ui.login.activity.LoginActivity`
- `com.kiyo.mobile.room.RoomFrameActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomFinishedActivity`
- `com.kiyo.mobile.ui.login.activity.CompleteInfoActivity`
- `com.kiyo.mobile.ui.login.activity.SelectCountryActivity`
- `com.kiyo.mobile.ui.me.user.activity.MedalListActivity`
- `com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity`
- `com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity`
- `com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity`
- `com.kiyo.mobile.ui.me.user.activity.UserInfoActivity`
- `com.kiyo.mobile.ui.me.user.activity.UserInfoModifyActivity`
- `com.kiyo.mobile.room.avroom.activity.RoomSelectBackgroundActivity`
- `com.kiyo.mobile.ui.rank.activity.VideoRankListActivity`
- `com.kiyo.mobile.ui.home.activity.RankListActivity`
- `com.kiyo.mobile.ui.me.setting.activity.LanguageActivity`
- `com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity`
- `com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity`
- `com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity`
- `com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity`
- `com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity`
- `com.kiyo.mobile.ui.message.activity.FansListActivity`
- `com.kiyo.mobile.ui.example.DebugToolActivity`
- `com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity`
- `com.kiyo.mobile.room.avroom.activity.VideoRoomMasterFinishedActivity`

### Fragments (45 key tabs/sub-screens)
- `com.kiyo.mobile.base.fragment.a`
- `com.kiyo.mobile.base.fragment.b`
- `com.kiyo.mobile.base.fragment.c`
- `com.kiyo.mobile.base.fragment.d`
- `com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroApplyListFragment`
- `com.kiyo.mobile.room.avroom.fragment.apply.MultiMicroInviteListFragment`
- `com.kiyo.mobile.room.avroom.fragment.audio.AudioRoomDetailFragment`
- `com.kiyo.mobile.room.avroom.fragment.base.b0`
- `com.kiyo.mobile.room.avroom.fragment.base.s`
- `com.kiyo.mobile.room.avroom.fragment.base.w`
- `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelInfoFragment`
- `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelManagerFragment`
- `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment`
- `com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment`
- `com.kiyo.mobile.room.avroom.fragment.level.a`
- `com.kiyo.mobile.room.avroom.fragment.level.b`
- `com.kiyo.mobile.room.avroom.fragment.level.c`
- `com.kiyo.mobile.room.avroom.fragment.level.d`
- `com.kiyo.mobile.room.avroom.fragment.level.e`
- `com.kiyo.mobile.room.avroom.fragment.level.f`
- `com.kiyo.mobile.room.avroom.fragment.level.g`
- `com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment`
- `com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment`
- `com.kiyo.mobile.room.avroom.fragment.prepare.c`
- `com.kiyo.mobile.room.avroom.fragment.prepare.d`
- `com.kiyo.mobile.room.avroom.fragment.prepare.e`
- `com.kiyo.mobile.room.avroom.fragment.prepare.f`
- `com.kiyo.mobile.room.avroom.fragment.prepare.g`
- `com.kiyo.mobile.room.avroom.fragment.prepare.h`
- `com.kiyo.mobile.room.avroom.fragment.prepare.i`
- `com.kiyo.mobile.room.avroom.fragment.prepare.j`
- `com.kiyo.mobile.room.avroom.fragment.prepare.m`
- `com.kiyo.mobile.room.avroom.fragment.redpackage.RoomLuckyBagFragment`
- `com.kiyo.mobile.room.avroom.fragment.redpackage.WorldLuckyBagFragment`
- `com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment`
- `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterDetailFragment`
- `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomMasterMultiDetailFragment`
- `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveDetailFragment`
- `com.kiyo.mobile.room.avroom.fragment.video.VideoRoomSlaveMultiDetailFragment`
- `com.kiyo.mobile.room.dialog.InputPwdDialogFragment`
- `com.kiyo.mobile.room.dialog.PersonalChatFragment`
- `com.kiyo.mobile.room.egg.fragment.MyPlantRewordFragment`
- `com.kiyo.mobile.room.egg.fragment.PlantRankListFragment`
- `com.kiyo.mobile.room.egg.fragment.PlantRewardListFragment`
- `com.kiyo.mobile.room.egg.fragment.PlantRuleListFragment`

### Dialogs & Bottom Sheets (35)
- `com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog`
- `com.kiyo.mobile.room.avroom.dialog.apply.InviteUpMicroWaitingDialog`
- `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyListDialog`
- `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplyMasterDialog`
- `com.kiyo.mobile.room.avroom.dialog.apply.MultiMicroApplySettingsDialog`
- `com.kiyo.mobile.room.avroom.dialog.apply.a`
- `com.kiyo.mobile.room.avroom.dialog.apply.b`
- `com.kiyo.mobile.room.avroom.dialog.apply.c`
- `com.kiyo.mobile.room.avroom.dialog.apply.d`
- `com.kiyo.mobile.room.avroom.dialog.apply.e`
- `com.kiyo.mobile.room.avroom.dialog.apply.f`
- `com.kiyo.mobile.room.avroom.dialog.apply.g`
- `com.kiyo.mobile.room.avroom.dialog.apply.h`
- `com.kiyo.mobile.room.avroom.dialog.apply.i`
- `com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog`
- `com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog`
- `com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog`
- `com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog`
- `com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog`
- `com.kiyo.mobile.room.avroom.dialog.exit.VideoRoomMasterExitDialog`
- `com.kiyo.mobile.room.avroom.dialog.foreground.RoomMasterBackgroundDialog`
- `com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog`
- `com.kiyo.mobile.room.avroom.dialog.game.a`
- `com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog`
- `com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog`
- `com.kiyo.mobile.room.avroom.dialog.micromode.a`
- `com.kiyo.mobile.room.avroom.dialog.micromode.b`
- `com.kiyo.mobile.room.avroom.dialog.micromode.c`
- `com.kiyo.mobile.room.avroom.dialog.micromode.d`
- `com.kiyo.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog`
- `com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog`
- `com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog`
- `com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog`
- `com.kiyo.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog`
- `com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog`

### List Adapters / Feeds (30)
- `com.kiyo.mobile.room.avroom.adapter.func.RoomInviteAdapter`
- `com.kiyo.mobile.room.avroom.adapter.holder.a`
- `com.kiyo.mobile.room.avroom.adapter.message.MessageAdapter`
- `com.kiyo.mobile.room.avroom.adapter.multi.MultiMicroApplyAdapter`
- `com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter`
- `com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter`
- `com.kiyo.mobile.room.gift.adapter.a`
- `com.kiyo.mobile.room.gift.adapter.b`
- `com.kiyo.mobile.room.gift.adapter.d`
- `com.kiyo.mobile.room.gift.adapter.e`
- `com.kiyo.mobile.room.gift.adapter.f`
- `com.kiyo.mobile.ui.me.bills.adapter.BillFilterPopupItemAdapter`
- `com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter`
- `com.kiyo.mobile.ui.me.user.adapter.GiftWallStateAdapter`
- `com.kiyo.mobile.ui.me.user.adapter.b`
- `com.kiyo.mobile.ui.me.user.adapter.c`
- `com.kiyo.mobile.ui.message.adapter.PrivateChatListAdapter`
- `com.kiyo.mobile.ui.rank.adapter.a`
- `com.kiyo.mobile.ui.rank.adapter.b`
- `com.kiyo.mobile.room.gift.adapter.g`
- `com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter`
- `com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter`
- `com.kiyo.mobile.ui.me.user.adapter.a`
- `com.kiyo.mobile.ui.message.adapter.AttentionListAdapter`
- `com.kiyo.mobile.ui.message.adapter.FriendsListAdapter`
- `com.kiyo.mobile.room.audio.adapter.LocalMusicListAdapter`
- `com.kiyo.mobile.room.audio.adapter.MusicPlayerListAdapter`
- `com.kiyo.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter`
- `com.kiyo.mobile.room.avroom.adapter.func.RoomFuncListAdapter`
- `com.kiyo.mobile.room.avroom.adapter.func.RoomHourRankListAdapter`

### ViewModels / State Controllers (30)
- `com.kiyo.mobile.presenter.egg.a`
- `com.kiyo.mobile.presenter.egg.b`
- `com.kiyo.mobile.presenter.home.a`
- `com.kiyo.mobile.presenter.home.b`
- `com.kiyo.mobile.presenter.login.LoginPresenter`
- `com.kiyo.mobile.presenter.login.a`
- `com.kiyo.mobile.presenter.login.b`
- `com.kiyo.mobile.presenter.message.a`
- `com.kiyo.mobile.presenter.message.b`
- `com.kiyo.mobile.presenter.message.c`
- `com.kiyo.mobile.presenter.rankinglist.a`
- `com.kiyo.mobile.presenter.redpackage.a`
- `com.kiyo.mobile.room.presenter.audio.b`
- `com.kiyo.mobile.room.presenter.base.a`
- `com.kiyo.mobile.room.presenter.frame.a`
- `com.kiyo.mobile.room.presenter.video.b`
- `com.kiyo.mobile.room.presenter.video.d`
- `com.kiyo.mobile.ui.me.viewmodels.MedalViewModel`
- `com.kiyo.mobile.ui.message.presenter.MessageSettingPresenter`
- `com.kiyo.mobile.presenter.egg.IPlantBeanRuleListView`
- `com.kiyo.mobile.presenter.egg.IPlantBeanView`
- `com.kiyo.mobile.presenter.egg.IPlantRankListView`
- `com.kiyo.mobile.presenter.egg.IPlantRewardListView`
- `com.kiyo.mobile.presenter.egg.PlantBeanPresenter`
- `com.kiyo.mobile.presenter.egg.PlantBeanRuleListPresenter`
- `com.kiyo.mobile.presenter.egg.PlantRankListPresenter`
- `com.kiyo.mobile.presenter.egg.PlantRewardListPresenter`
- `com.kiyo.mobile.presenter.find.IFindSquareView`
- `com.kiyo.mobile.presenter.home.HomePresenter`
- `com.kiyo.mobile.presenter.home.IHomeView`

---

## 4. Screen Layouts Hierarchy (670 XML layouts found, showing primary screens)
- `res/layout/activity_about.xml` (root: `RelativeLayout`): AppToolBar#@id/toolbar -> AppCompatImageView#@id/img_about_logo -> AppCompatTextView#@id/versions -> AppCompatTextView("KIYO") -> AppCompatTextView
- `res/layout/activity_add_music_list_item.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/music_name -> AppCompatTextView#@id/artist_name -> AppCompatTextView#@id/tv_duration -> AppCompatImageView#@id/delete_btn
- `res/layout/activity_bill.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> RtlViewPagerFixed#@id/vp_bill
- `res/layout/activity_binder_phone_number.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dt_phone_item -> RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_phone_county_code -> AppCompatEditText#@id/phone_edt -> DrawableTextView#@id/dt_verify_item -> AppCompatEditText#@id/code_edt -> DrawableTextView#@id/code_get_tv -> AppCompatButton#@id/btn_binder_request
- `res/layout/activity_common_web_view.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> WebView#@id/webview
- `res/layout/activity_complete_info.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> REditText#@id/ed_input -> RTextView#@id/tv_male_bg -> RTextView#@id/tv_male -> RTextView#@id/tv_female_bg -> RTextView#@id/tv_female -> RTextView#@id/dtv_confirm
- `res/layout/activity_custom_room_background.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_upload_state -> AppCompatTextView#@id/tv_upload_state -> AppCompatImageView#@id/iv_review_upload -> DrawableTextView#@id/tv_upload -> AppCompatTextView#@id/tv_upload_title -> AppCompatTextView#@id/tv_upload_price -> AppCompatTextView#@id/tv_rule_title -> AppCompatImageView#@id/iv_first -> AppCompatTextView#@id/tv_first -> AppCompatTextView -> AppCompatImageView#@id/iv_second -> AppCompatTextView#@id/tv_second -> AppCompatTextView#@id/tv_second_content -> AppCompatImageView#@id/iv_third -> AppCompatTextView#@id/tv_third
- `res/layout/activity_debug_lazy_fragment.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> RtlViewPagerFixed#@id/view_pager
- `res/layout/activity_debug_play_lottie.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatButton#@id/showGiftView
- `res/layout/activity_debug_tool.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatButton#@id/showGiftView -> AppCompatButton("lazyFragment")
- `res/layout/activity_dress_up_mall_backpack.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> RtlViewPagerFixed#@id/vp_shop -> SVGAImageView#@id/svga_imageview
- `res/layout/activity_dress_up_mall.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_rules -> AppCompatImageView#@id/iv_my -> RtlViewPagerFixed#@id/vp_shop -> SVGAImageView#@id/svga_imageview
- `res/layout/activity_fans_list.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> RecyclerView#@id/common_id_recycler_view
- `res/layout/activity_feedback.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatTextView -> AppCompatEditText#@id/edt_content -> AppCompatButton#@id/btn_commit
- `res/layout/activity_forget_psw.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dt_phone_item -> RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_phone_county_code -> AppCompatEditText#@id/phone_edt -> DrawableTextView#@id/dt_verify_item -> AppCompatEditText#@id/code_edt -> DrawableTextView#@id/code_get_tv -> AppCompatEditText#@id/et_password -> AppCompatEditText#@id/et_password_again -> AppCompatTextView#@id/btn_modify
- `res/layout/activity_gift_good_list_item.xml` (root: `FrameLayout`): RecycledImageView#@id/imageView -> AppCompatTextView#@id/tv_item_name -> DrawableTextView#@id/bu_invite
- `res/layout/activity_gift_wall_state_edit_list_item.xml` (root: `RelativeLayout`): AppCompatImageView#@id/item_pic_iv -> DrawableTextView#@id/tv_hide_background -> AppCompatImageView#@id/iv_lock -> AppCompatTextView#@id/gift_name_tv
- `res/layout/activity_gift_wall_state_eidt.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatTextView#@id/tv_gift_wall_tips -> RecyclerView#@id/rv_base_list
- `res/layout/activity_give_goods.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> RtlViewPagerFixed#@id/vp_give_goods
- `res/layout/activity_invitation_division.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_invite_bg -> AppCompatTextView#@id/tv_today_title -> AppCompatTextView("0") -> AppCompatTextView#@id/tv_cumulative_title -> AppCompatTextView("0") -> AppCompatTextView#@id/tv_time -> AppCompatImageView#@id/iv_time -> RecyclerView#@id/rv_base_list
- `res/layout/activity_invitation_people.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_invite_bg -> TextView#@id/tv_today_title -> TextView("0") -> TextView#@id/tv_cumulative_title -> TextView("0") -> TextView#@id/tv_invite_list -> TextView#@id/tv_invite_time -> RecyclerView#@id/rv_base_list -> DrawableTextView#@id/invitation_fr
- `res/layout/activity_layout_base_list.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar
- `res/layout/activity_layout_select_country.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dtv_bg -> AppCompatImageView#@id/iv_search -> EditText#@id/et_search -> TextView#@id/bt_search -> RecyclerView#@id/rv_base_list
- `res/layout/activity_local_music_list_item.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/music_name -> AppCompatTextView#@id/artist_name -> AppCompatTextView#@id/tv_duration -> AppCompatImageView#@id/add_btn -> AppCompatImageView#@id/ok_btn
- `res/layout/activity_login_main.xml` (root: `ConstraintLayout`): DrawableTextView#@id/tv_contact_us -> RecycledImageView -> RecycledImageView -> TextView("Google") -> RecycledImageView -> TextView("Facebook") -> TextView("OR") -> RecycledImageView#@id/iv_login_phone -> AppCompatTextView#@id/tv_agreement_start
- `res/layout/activity_lucky_bag_record_list_item_header.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/iv_lucky_bag_record_bg -> RecycledImageView#@id/iv_avatar -> AppCompatTextView#@id/tv_nick -> AppCompatTextView#@id/tv_nick_suf -> AppCompatTextView#@id/tv_receive_count -> AppCompatTextView#@id/tv_total_count
- `res/layout/activity_lucky_bag_record_list_item.xml` (root: `ConstraintLayout`): RecycledImageView#@id/iv_avatar -> AppCompatTextView#@id/tv_nick -> AppCompatTextView#@id/tv_time -> AppCompatImageView#@id/iv_gold -> AppCompatTextView#@id/tv_gold
- `res/layout/activity_main_splash.xml` (root: `FrameLayout`): RecycledImageView#@id/iv_activity -> SVGAImageView#@id/svga_activity -> DrawableTextView#@id/tv_skip
- `res/layout/activity_main.xml` (root: `RelativeLayout`): container layout
- `res/layout/activity_medal_list.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/tv_wear -> DrawableTextView#@id/dt_background -> RtlViewPagerFixed#@id/viewPager
- `res/layout/activity_message_setting.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> TextView -> TextView -> ImageView#@id/iv_all -> TextView -> ImageView#@id/iv_friend -> TextView -> ImageView#@id/iv_follow
- `res/layout/activity_modify_info.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> CardView -> AppCompatEditText#@id/et_content -> AppCompatEditText#@id/et_content_nick
- `res/layout/activity_music_player_list.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/image_bg -> AppToolBar#@id/toolbar -> RecyclerView#@id/rv_base_list -> DrawableTextView#@id/tv_controller -> AppCompatImageView#@id/iv_music_play_pause_btn -> AppCompatTextView#@id/tv_song_name -> AppCompatTextView#@id/tv_artist_name -> AppCompatImageView#@id/iv_music_adjust_voice
- `res/layout/activity_my_wallet_layout_list_item.xml` (root: `CardView`): CardView -> AppCompatTextView("Discount") -> AppCompatImageView#@id/iv_hot -> AppCompatImageView#@id/iv_coin -> TextView#@id/tv_diamond_count -> TextView#@id/tv_special_notice -> AppCompatTextView#@id/tv_cost_count
- `res/layout/activity_pwd_login.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dt_phone_item -> RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_phone_county_code -> AppCompatEditText#@id/phone_edt -> AppCompatEditText#@id/pwd_edt -> AppCompatTextView("SMS Login") -> AppCompatTextView#@id/contact_us_tv -> AppCompatTextView#@id/forget_pwd_tv -> AppCompatTextView#@id/next_btn
- `res/layout/activity_rank_contribute_list.xml` (root: `ConstraintLayout`): TopCropImageView#@id/iv_bg -> RtlViewPagerFixed#@id/view_pager -> ImageView#@id/imageBack -> AppCompatImageView#@id/iv_reward -> DrawableTextView#@id/tv_reward -> AppCompatTextView#@id/tv_area_name -> AppCompatImageView#@id/iv_flip
- `res/layout/activity_ranking_chat_list.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatButton#@id/top_ranking_bt -> AppCompatButton#@id/charm_ranking_bt -> RtlViewPagerFixed#@id/viewPager
- `res/layout/activity_reset_pwd.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dt_phone_item -> RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_phone_county_code -> AppCompatEditText#@id/phone_edt -> DrawableTextView#@id/dt_verify_item -> AppCompatEditText#@id/code_edt -> DrawableTextView#@id/code_get_tv -> DrawableTextView#@id/dt_pwd_item -> AppCompatTextView#@id/tv_pwd_title -> AppCompatEditText#@id/input_new_pwd_edt -> DrawableTextView#@id/dt_new_pwd_item -> AppCompatTextView#@id/tv_new_pwd_title -> AppCompatEditText#@id/input_pwd_ensure_edt -> AppCompatButton#@id/commit_btn
- `res/layout/activity_room_chat.xml` (root: `FrameLayout`): AppToolBar#@id/toolbar
- `res/layout/activity_room_finished.xml` (root: `NestedScrollView`): AppCompatImageView -> RecycledImageView#@id/avatar -> AppCompatTextView#@id/nick -> AppCompatTextView -> DrawableTextView#@id/home_page_btn -> DrawableTextView#@id/open_user_info_tv -> DrawableTextView#@id/close_tv -> AppCompatImageView#@id/left -> AppCompatTextView#@id/tv_more -> AppCompatImageView -> RecyclerView#@id/recycler_view
- `res/layout/activity_room_play_tip.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatTextView -> AppCompatEditText#@id/et_room_play
- `res/layout/activity_room_seelct_background.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/tv_custom -> RecyclerView#@id/rv_base_list
- `res/layout/activity_room_setting.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatTextView#@id/name_text -> AppCompatEditText#@id/name_edit -> AppCompatTextView#@id/pwd_text -> AppCompatEditText#@id/pwd_edit -> AppCompatTextView#@id/bg_layout -> AppCompatTextView -> AppCompatTextView -> AppCompatTextView#@id/tv_seats -> TextView -> SwitchButton#@id/sb_small_gift_effect -> AppCompatTextView -> SwitchButton#@id/sb_block_chat_zone -> AppCompatTextView#@id/manager_layout -> AppCompatTextView#@id/black_layout -> AppCompatTextView#@id/rl_room_tip
- `res/layout/activity_room_settings_by_audience.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/tv_all_notices -> AppCompatTextView -> SwitchButton#@id/sb_all_notices -> AppCompatTextView -> SwitchButton#@id/sb_coin_return_notice -> AppCompatTextView -> SwitchButton#@id/sb_gift_announcement -> AppCompatTextView#@id/tv_room_entry_information -> SwitchButton#@id/sb_room_entry_information -> AppCompatTextView#@id/tv_room_entry_information_tips -> AppCompatTextView#@id/tv_gift_effect -> SwitchButton#@id/sb_gift_effect -> AppCompatTextView#@id/tv_gift_effect_tips -> AppCompatTextView#@id/tv_public_screen_news -> SwitchButton#@id/sb_public_screen_news
- `res/layout/activity_room.xml` (root: `FrameLayout`): container layout
- `res/layout/activity_scan_local_music_list.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/image_bg -> AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_refresh_btn -> RecyclerView#@id/rv_base_list
- `res/layout/activity_search_room.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/iv_back -> AppCompatEditText#@id/search_edit -> AppCompatTextView#@id/tv_cancel -> AppCompatTextView#@id/tv_search_history_title -> AppCompatImageView#@id/iv_search_clear_history -> RecyclerView#@id/recycler_view
- `res/layout/activity_select_country_item.xml` (root: `FrameLayout`): RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_country_area -> AppCompatImageView
- `res/layout/activity_settings.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatTextView#@id/tv_language -> AppCompatTextView#@id/binding_ll -> AppCompatTextView#@id/rly_password -> AppCompatTextView#@id/clear_cache_ll -> AppCompatTextView -> AppCompatTextView#@id/version_tv -> AppCompatImageView -> AppCompatTextView#@id/user_agreement_ll -> AppCompatTextView#@id/logout_tv
- `res/layout/activity_share_to_fans.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/tv_search_background -> AppCompatEditText#@id/et_search_input -> AppCompatTextView#@id/tv_search -> RecyclerView#@id/common_id_recycler_view -> AppCompatTextView#@id/tv_share
- `res/layout/activity_share_to_list_item.xml` (root: `ConstraintLayout`): RecycledImageView#@id/iv_avatar -> AppCompatTextView#@id/tv_nick -> AppCompatTextView#@id/tv_ids -> AppCompatImageView#@id/iv_choice_state
- `res/layout/activity_user_info_modify.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> AppCompatTextView#@id/avatar_text_view -> RecycledImageView#@id/civ_avatar -> RecycledImageView#@id/avatar_next_image_view -> AppCompatTextView#@id/nick_text_view -> AppCompatTextView#@id/tv_nick -> AppCompatTextView#@id/sex_text_view -> AppCompatTextView#@id/tv_sex -> AppCompatTextView#@id/birth_text_view -> AppCompatTextView#@id/tv_birth -> AppCompatTextView#@id/country_text_view -> AppCompatTextView#@id/tv_country -> AppCompatTextView#@id/signature_text_view -> AppCompatTextView#@id/tv_desc -> RecycledImageView#@id/signature_next_image_view -> AppCompatTextView#@id/tv_title
- `res/layout/activity_user_info.xml` (root: `ConstraintLayout`): DrawableTextView#@id/dt_content -> AppCompatTextView#@id/tv_nick -> AppCompatImageView#@id/iv_agent_flag -> AppCompatImageView#@id/iv_agency_flag -> SVGAImageView#@id/iv_noble_frame -> ImageView#@id/copy_id -> RecycledImageView#@id/iv_country -> AppCompatImageView#@id/iv_broadcast_flag -> AppCompatTextView#@id/tv_signature -> TextView("0") -> TextView#@id/tv_follow_title -> TextView("0") -> TextView#@id/tv_fans_title -> TextView("0") -> TextView#@id/tv_visitor_title -> AppCompatTextView#@id/tv_supporter_title
- `res/layout/activity_user_invitation.xml` (root: `ConstraintLayout`): AppCompatImageView -> AppToolBar#@id/toolbar -> AppCompatTextView -> AppCompatTextView -> DrawableTextView#@id/tv_my_invitation_code -> AppCompatTextView -> DrawableTextView#@id/invitation_fr -> DrawableTextView#@id/input_invitation_code -> AppCompatTextView#@id/accumulative_division_l -> AppCompatTextView#@id/today_invitation_num -> AppCompatTextView#@id/invitation_num -> ImageView -> AppCompatTextView#@id/invitation_p_l -> AppCompatTextView#@id/today_invitation_p -> AppCompatTextView#@id/invitation_p
- `res/layout/activity_verify_login.xml` (root: `ConstraintLayout`): AppToolBar#@id/toolbar -> DrawableTextView#@id/dt_phone_item -> RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_phone_county_code -> AppCompatEditText#@id/phone_edt -> DrawableTextView#@id/dt_verify_item -> AppCompatEditText#@id/code_edt -> DrawableTextView#@id/code_get_tv -> AppCompatTextView#@id/pwd_tv -> AppCompatTextView#@id/contact_us_tv -> AppCompatTextView#@id/next_btn
- `res/layout/activity_video_rank_list.xml` (root: `LinearLayout`): AppToolBar#@id/toolbar -> RtlViewPagerFixed#@id/viewpager
- `res/layout/activity_video_room_master_finished.xml` (root: `ConstraintLayout`): RecycledImageView#@id/avatar_iv -> AppCompatImageView -> AppCompatTextView#@id/tv_title -> AppCompatImageView -> AppCompatTextView#@id/tv_content -> AppCompatImageView -> AppCompatTextView#@id/live_time_tv -> AppCompatTextView#@id/live_time_tv_title -> AppCompatTextView#@id/earnings_tv -> AppCompatTextView -> AppCompatTextView#@id/beholder_tv -> AppCompatTextView#@id/beholder_tv_title -> AppCompatTextView#@id/add_fans_tv -> AppCompatTextView -> DrawableTextView#@id/exit_btn
- `res/layout/activity_wallet_normal.xml` (root: `ConstraintLayout`): AppCompatImageView -> AppToolBar#@id/toolbar -> AppCompatImageView#@id/iv_recharge_bg -> AppCompatTextView#@id/tv_diamond_title -> AppCompatTextView#@id/tv_diamond_count -> AppCompatTextView#@id/tv_recharge -> RecyclerView#@id/rv_list -> DrawableTextView#@id/tv_h5_pay -> AppCompatTextView#@id/tv_recharge_tip -> AppCompatTextView#@id/tv_feedback
- `res/layout/activity_watch_live_list_item_over.xml` (root: `AppCompatTextView`): AppCompatTextView
- `res/layout/activity_watch_live_list_item.xml` (root: `CardView`): CardView -> RecycledImageView#@id/iv_avatar -> AppCompatTextView#@id/tv_nick -> AppCompatTextView#@id/tv_signature -> DrawableTextView#@id/tv_follow
- `res/layout/fragment_audio_room_detail.xml` (root: `ConstraintLayout`): RecycledImageView#@id/iv_room_bg -> RoomBannerViewPager#@id/ic_room_banner -> AppCompatImageView#@id/ic_room_youxi
- `res/layout/fragment_bill_base.xml` (root: `ConstraintLayout`): RecyclerView#@id/rv_base_list -> AppCompatImageView#@id/tv_date -> AppCompatImageView#@id/iv_filter -> AppCompatImageView#@id/iv_go_today
- `res/layout/fragment_continents_detail_list_item.xml` (root: `FrameLayout`): RecycledImageView#@id/iv_national_flag -> AppCompatTextView#@id/tv_national_name -> DrawableTextView -> RecycledImageView#@id/iv -> TextView("Hot")
- `res/layout/fragment_debug_lazy_item.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/tv_content_detail -> RtlViewPagerFixed#@id/view_pager
- `res/layout/fragment_dress_up_mall_list_item.xml` (root: `ConstraintLayout`): DrawableTextView#@id/tv_select -> AppCompatTextView#@id/title_tab_tv -> AppCompatTextView#@id/tv_car_time -> RecycledImageView#@id/iv_car_style -> SVGAImageView#@id/svga_wear -> AppCompatTextView#@id/tv_car_name -> AppCompatTextView#@id/tv_car_price -> DrawableTextView("Renew") -> AppCompatImageView#@id/play -> AppCompatImageView#@id/tv_car_type
- `res/layout/fragment_dress_up_mall.xml` (root: `ConstraintLayout`): RecyclerView#@id/rv_base_list -> AppCompatTextView#@id/tv_car_price -> DrawableTextView#@id/give -> DrawableTextView#@id/buy
- `res/layout/fragment_game_room_detail.xml` (root: `ConstraintRootView`): RecycledImageView#@id/iv_close -> DrawableTextView("0") -> RoomBannerViewPager#@id/ic_room_banner -> SVGAImageView#@id/ic_room_send_gift -> DrawableTextView("50+") -> RecycledImageView#@id/iv_mission
- `res/layout/fragment_home_attention.xml` (root: `LinearLayout`): container layout
- `res/layout/fragment_home_live_pager.xml` (root: `ConstraintLayout`): AppCompatImageView -> AppCompatImageView#@id/user_scan_iv -> AppCompatImageView#@id/iv_start_live -> RtlViewPagerFixed#@id/vp_home_content
- `res/layout/fragment_home_popular_pager.xml` (root: `VpSwipeRefreshLayout`): CollapsingToolbarLayout#@id/collapsing_view -> BannerViewPager#@id/banner_view -> RtlViewPagerFixed#@id/vp_content
- `res/layout/fragment_layout_rank_list_item.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/tv_position -> RecycledImageView#@id/iv_avatar -> RecycledImageView#@id/iv_headwear -> SVGAImageView#@id/svga_wear -> AppCompatTextView#@id/tv_nick -> AppCompatImageView#@id/iv_national_flag -> RecycledImageView#@id/iv_medal -> ImageView#@id/iv_diamond -> AppCompatTextView#@id/tv_number
- `res/layout/fragment_layout_room_level_info.xml` (root: `NestedScrollView`): TextView#@id/title -> DrawableTextView#@id/content -> DrawableTextView#@id/bg_level -> RecycledImageView#@id/ic_level -> DrawableTextView#@id/tv_level -> TextView#@id/progress_value
- `res/layout/fragment_layout_room_level_reward.xml` (root: `LinearLayoutCompat`): TextView#@id/title -> TextView#@id/title_for_room_owner -> RecyclerView#@id/list_for_room_owner -> TextView#@id/title_for_room -> RecyclerView#@id/list_for_room -> TextView#@id/btn_detail
- `res/layout/fragment_layout_room_level_task.xml` (root: `ConstraintLayout`): TextView#@id/title -> RecyclerView#@id/task_list
- `res/layout/fragment_list_charge_bills_item.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/tv_money -> AppCompatTextView#@id/tv_unit_gold -> AppCompatTextView#@id/tv_proportion -> AppCompatTextView#@id/tv_gold -> AppCompatTextView#@id/tv_charge_time
- `res/layout/fragment_list_expend_gift_item.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/img_avatar -> AppCompatTextView#@id/tv_user_name -> AppCompatTextView#@id/tv_send_name -> AppCompatTextView#@id/tv_gift_income -> AppCompatImageView#@id/image -> AppCompatTextView#@id/gift_date
- `res/layout/fragment_list_room_game_item.xml` (root: `ConstraintLayout`): DrawableTextView#@id/tv_win_bg -> TextView("won") -> RecycledImageView#@id/img_avatar -> AppCompatTextView#@id/tv_user_name -> AppCompatTextView#@id/tv_gift_income -> AppCompatTextView#@id/gift_date
- `res/layout/fragment_live_preview.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/iv_audio_mask -> AppToolBar#@id/toolbar -> AppCompatTextView#@id/tv_lian_micro -> AppCompatTextView#@id/tv_camera_flip -> AppCompatImageView#@id/iv_cover -> AppCompatImageView#@id/iv_cover_warn -> DrawableTextView -> AppCompatTextView -> AppCompatTextView#@id/tv_limit -> AppCompatEditText#@id/et_live_title -> AppCompatTextView#@id/tv_multi_rule -> ImageView#@id/tv_beauty -> DrawableTextView#@id/tv_start_live -> AppCompatTextView#@id/tv_agreement -> AppCompatImageView -> TabLayout#@id/tabLayout
- `res/layout/fragment_loading.xml` (root: `RelativeLayout`): ImageView#@id/loadingIv -> TextView#@id/loading_text
- `res/layout/fragment_me_main.xml` (root: `ObservableScrollView`): SVGAImageView#@id/iv_bg -> AppCompatTextView#@id/tv_nick_name -> ImageView#@id/copy_id -> TextView("0") -> TextView#@id/tv_friends_title -> TextView("0") -> TextView#@id/tv_attentions_title -> TextView("0") -> TextView#@id/tv_fans_title -> AppCompatImageView#@id/bg_wallet -> AppCompatImageView#@id/iv_wallet -> TextView#@id/tv_wallet -> DrawableTextView#@id/wallet_check -> RecyclerView#@id/rv_list_1 -> RecyclerView#@id/rv_list_2
- `res/layout/fragment_medal_list_item.xml` (root: `ConstraintLayout`): AppCompatImageView#@id/iv_medal -> SVGAImageView#@id/iv_vgg_medal -> AppCompatTextView#@id/tv_medal_time -> AppCompatTextView#@id/tv_medal_name
- `res/layout/fragment_network_error.xml` (root: `LinearLayout`): ImageView -> TextView#@id/error_text
- `res/layout/fragment_nim_recent_contacts.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/tv_title -> AppCompatImageView#@id/iv_msg_clean -> AppCompatImageView#@id/iv_msg_set -> RecyclerView#@id/recycler_view
- `res/layout/fragment_no_data.xml` (root: `LinearLayout`): ImageView#@id/no_data_icon -> TextView#@id/no_data_text
- `res/layout/fragment_private_chat.xml` (root: `ConstraintLayout`): AppCompatTextView#@id/tv_content -> SVGAImageView#@id/svga_wave -> AppCompatImageView#@id/attention_iv
- `res/layout/fragment_rank_contribute_game_list_group_item_game.xml` (root: `ConstraintLayout`): DrawableTextView#@id/tv_background -> AppCompatImageView#@id/iv_special -> RecycledImageView#@id/iv_avatar -> RecycledImageView#@id/iv_headwear -> AppCompatImageView#@id/iv_national_flag -> RecycledImageView#@id/iv_medal -> AppCompatTextView#@id/tv_nick -> DrawableTextView -> AppCompatTextView#@id/tv_gold_number
- `res/layout/fragment_rank_contribute_game_list_group_item_record_header.xml` (root: `ConstraintLayout`): DrawableTextView#@id/dt_background -> AppCompatImageView -> AppCompatImageView -> RecycledImageView#@id/iv_game_type -> AppCompatTextView#@id/tv_won_gold_number -> AppCompatTextView#@id/tv_won_time -> RecycledImageView#@id/iv_avatar -> AppCompatImageView -> AppCompatTextView#@id/tv_nick
- `res/layout/fragment_rank_contribute_game_list_group_item_record_normal.xml` (root: `ConstraintLayout`): DrawableTextView#@id/dt_background -> RecycledImageView#@id/iv_game_type -> AppCompatTextView#@id/tv_won_gold_number -> AppCompatTextView#@id/tv_won_time -> AppCompatImageView -> AppCompatImageView -> RecycledShapeableImageView#@id/iv_avatar -> AppCompatTextView#@id/tv_nick
- `res/layout/fragment_rank_contribute_game_list_group_item.xml` (root: `SwipeRefreshLayout`): AppCompatTextView#@id/tv_countdown -> RecyclerView#@id/rv_base_list
- `res/layout/fragment_rank_contribute_game_list_group_record.xml` (root: `SwipeRefreshLayout`): RecyclerView#@id/rv_base_list

---

## 5. Sample UI Text Labels (Extracted from `resources.arsc`)
`Navigate home` · `Navigate up` · `More options` · `Done` · `See all` · `Choose an app` · `OFF` · `ON` · `Clear query` · `Search query` · `Search` · `Submit query` · `Voice search` · `Share with` · `Collapse` · `KIYO` · `Above` · `Successfully banned` · `Visit homepage` · `Account` · `Accumulative Division` · `Activity Rules` · `Add` · `Add following` · `Add to blacklist successfully` · `Join` · `Add to blacklist list` · `Add to personal blacklist` · `Add to the room blacklist` · `You have no room to manage` · `Advanced team` · `Agency data` · `Agency` · `Agree` · `Me` · `Album` · `ALL` · `All friends` · `All In The Room` · `All mic` · `All` · `All Room User` · `Received` · `Already received` · `AM` · `Host salary` · `Host does not accept guest living` · `Host will come back soon` · `Any question about recharge?` · `Kiyo` · `Go to update` · `Applying` · `Approved` · `Follow` · `Following failed` · `Follow success` · `Followed you` · `Initiate an auction` · `Current highest bid price` · `You have already bid` · `You also need to bid` · `No auction description` · `To exceed the maximum bid price` · `Current round of auction settings` · `Start bidding` · `Starting price:` · `Current starting price` · `Offline` · `Automatically Connect` · `Avatar` · `Back to home` · `Balloon` · `Ban details:` · `Ban reason:` · `Ban time:` · `Ban type:` · `Inviter` · `Other reason` · `Personal abuse` · `Politically sensitive issue`

---

## 6. Strict Grounded Prompt for Google AI Studio (Copy & Paste)
```text
You are reconstructing the EXACT Android app "com.kiyo.mobile" from its extracted source files.
MANDATORY INSTRUCTIONS:
1. First read 00_READ_THIS_FIRST_AI_GUIDE.md, 01_PROJECT_AND_MANIFEST.md, 02_ARCHITECTURE_API_AND_NAVIGATION.md, 03_RESOURCES_VALUES_AND_LAYOUTS.md, and all 04_APP_SOURCE_PART_*.java.txt files before generating any code.
2. In your first reply, list the exact Package ID, Launcher Activity (com.kiyo.mobile.ui.launch.activity.SplashActivity), and 5 real Activity/Fragment/Layout names you verified in the uploaded files.
3. Do NOT invent a generic app or fictional features. Reproduce ONLY the real screens, navigation flow, Arabic/English UI labels (Section 5), color tokens (Section 2), and data/API contracts defined in 02_ARCHITECTURE_API_AND_NAVIGATION.md and 04_APP_SOURCE_PART_*.java.txt.
4. Keep security fixes applied: never embed hardcoded secrets, disabled TLS checks, or cleartext HTTP endpoints.
```
