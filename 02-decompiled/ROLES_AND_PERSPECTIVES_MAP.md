# خريطة الأدوار وطرق الظهور حسب المستخدم — com.kiyo.mobile

> يوضح هذا التقرير كل شاشة أو كلاس يتغير سلوكه أو مظهره حسب **دور المستخدم** (المالك مقابل الزائر، المضيف `Master` مقابل المساعد `Slave` والجمهور، المشرف والمحظور، هرم العائلة والنادي، الوكالة والمشاهير، قائد PK مقابل المتحدي، VIP/CP، وتوثيق الهاتف)، ويفصل بين **الشارات السبع لهوية المستخدم**.
> كما تمت إضافة تعليقات توضيحية `[ROLE: ...]` و`[ROLE-UI: ...]` مباشرة داخل ملفات `.java` النظيفة في `gradle-scaffold/app/src/main/java/`.

- **إجمالي الكلاسات ذات الأدوار المكتشفة**: 216 (+ 1 في R8)
- **شاشات العرض المزدوج (المالك مقابل مستخدم آخر)**: 12
- **شاشات المضيف `Master` / المساعد `Slave` / الجمهور**: 75
- **شاشات المشرفين والحظر والرقابة**: 23
- **شاشات العائلة / النادي (القائد، المشرف، العضو، المتقدم)**: 1
- **شاشات الوكالة / الوكلاء / المشاهير**: 3
- **شاشات تحدي PK (القائد مقابل المتحدي)**: 12
- **شاشات VIP / CP / البث المدفوع**: 37
- **شاشات التحقق وتوثيق الحساب مقابل الزائر**: 15

## 0. مصفوفة فصل شارات هوية المستخدم (7 Independent Badge Types — DO NOT MERGE!)
> **قاعدة حاسمة**: لا تدمج شارة **النوع/العمر** مع **مستوى الحساب/الثروة** أو **مستوى الغرفة** أو **الـ VIP** أو **الميداليات**؛ كل واحدة لها مصدر بيانات وأيقونة مستقلة:

| نوع الشارة | القاعدة البصرية ومنع الخلط | المعرفات والملفات المكتشفة في الكود |
| --- | --- | --- |
| **1) شارة النوع والعمر (Gender & Age Pill)** | كبسولة صغيرة بجانب الاسم للذكر/الأنثى + العمر — لا تدمجها مع المستوى أو VIP | gender (RoomHourRankListAdapter), sex (RoomInviteAdapter), sex (MultiRoomInviteAdapter), gender (RoomContributeRankListAdapter), gender (RoomLevelInfoFragment), isMale (AudioMicView), gender (activity_user_info_modify.xml), birthday (activity_user_info_modify.xml) |
| **2) شارة مستوى الحساب / الثروة / الجاذبية (User / Wealth / Charm Level)** | مستوى إنفاق أو جاذبية الحساب الشخصي (`createLevelUrl` / `Wealth` / `Charm` / `Exper`) — منفصل تماماً عن النوع ومستوى الغرفة | wealthLevel (GameListInfo), getGrade (LuckyPoundView), getGrade (MedalListFragment), getGrade (UserInfoMedalListFragment), charmLevel (RankingItemInfo), experLevel (RankingItemInfo) |
| **3) شارة مستوى الغرفة (Room Level)** | مستوى الغرفة نفسه من هدايا الحضور — لا يُخلط بمستوى حساب المستخدم | RoomLevelContributionItemInfo (RoomLevelContributerRankAdapter), RoomLevelContributerRankAdapter (RoomLevelContributerRankAdapter), roomLevelContributionItemInfo (RoomLevelContributerRankAdapter), RoomLevelManagerInfo (RoomLevelManagerAdapter), RoomLevelManagerAdapter (RoomLevelManagerAdapter), roomLevelManagerInfo (RoomLevelManagerAdapter), RoomLevelTaskFloatView (fragment_audio_room_detail.xml), RoomLevelTaskFloatView (fragment_game_room_detail.xml) |
| **4) شارة مستوى المنشورات/اللحظات (Dynamic Level)** | مستوى تفاعل المنشورات فقط (`DynamicLevelHelpActivity`) | _None_ |
| **5) شارة الـ VIP والنبلاء (VIP / Noble)** | اشتراك مدفوع بامتيازات (`vipGrade`, `nobleLevel`, `loadNobleIcon`) — منفصل عن مستوى الثروة المجاني | VipDetailInfo (AudioRoomBlackAdapter), VipDetailInfo (RoomLevelManagerAdapter), VipDetailInfo (MessageAdapter), vipDetailInfo (MessageAdapter), VipDetailInfo (RoomManagerListAdapter), VipDetailInfo (VideoRoomOnlineUserAdapter) |
| **6) شارة الوكالة / المشاهير / الرسمية (Agency / Celebrity / Official)** | اعتماد وكيل شحن أو مضيف وكالة أو شخصية مشهورة (`isAgent`, `isGuildManager`, `svga_user_info_agent`) | isGuildManager (RankListPresenter), isGuildManager (PersonalChatFragment), isGuildManager (UserInfoDialog), isGuildManager (DressUpPreviewUserInfoDialog), isGuildManager (UserInfoActivity), isAgent (UserInfoHeadView) |
| **7) الميداليات وشارات الإهداء (Medals & WearBadges)** | ميداليات إنجاز أو هدايا قابلة للارتداء (`WearBadgeView`, `UserBadgeView2`, `MedalWall`, `setupGiftBadgeView`) | user_medals_view (RankListItemAdapter), user_medals_view (RankListItemGameAdapter), MedalWallInfo (MinePresenter), MedalListFragment (MedalListActivity), MedalListActivity (MedalListActivity), medalListActivity (MedalListActivity), user_medals_view (fragment_layout_rank_game_list_item.xml), user_medals_view (fragment_layout_rank_list_item.xml) |


## 1. الشاشات المتقابلة لنفس الميزة حسب الدور (Paired Role-Screen Contrast)
| الميزة / المجال | منظور الدور الأول | منظور الدور المقابل |
| --- | --- | --- |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareAdapter` | **Viewer / Ticket Purchase**: `PaidLiveDetailAdapter` |
| البث المدفوع (Ticket Flow) | **Host Setup (Prepare)**: `PaidLivePrepareDialog` | **Viewer / Ticket Purchase**: `PaidLiveDetailDialog` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterDetailFragment` | **Slave / Co-Host**: `VideoRoomSlaveDetailFragment` |
| غرفة البث (Host vs Co-Host) | **Master / Host**: `VideoRoomMasterMultiDetailFragment` | **Slave / Co-Host**: `VideoRoomSlaveMultiDetailFragment` |
| الملف الشخصي (Self vs Visitor) | **للمستخدم نفسه (Owner)**: `ModifyUserInfoActivity / UserInfoModifyActivity` | **لمستخدم آخر (Visitor)**: `UserInfoActivity / ModifyUserInfoActivity` |
| رقابة الغرفة (Moderation) | **المشرفون والتحذير**: `RoomManagerListActivity, RoomManagerListAdapter` | **المحظورون / القائمة السوداء**: `AudioRoomBlackListActivity, RoomExceptionUserDialog` |

## 2. شاشات العرض المزدوج داخل نفس الشاشة (Self / Owner vs. Other-User / Visitor)
| الشاشة / الكلاس | عناصر ظهورها للمستخدم نفسه (Self) | عناصر ظهورها لمستخدم آخر (Visitor) | أبرز شرط في الكود |
| --- | --- | --- | --- |
| `DressUpPresenter` | getCurrentUserId | targetUid | - |
| `MessageAdapter` | isOwner | Blacklist | L195 [Self vs Other]: if (luckyBagInfo == null || AvRoomDataManager.ge |
| `BaseRoomDetailFragment` | getCurrentUserId, wallet, WalletHalfScreenActivity | targetUid | L1387 [Host / Master / Slave]: if (AvRoomDataManager.get().isOnMic(Cor |
| `VideoRoomDetailFragment` | getCurrentUserId | Blacklist | L420 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner( |
| `AudioMicroView` | isOwner | ivFollow | L292 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner( |
| `VideoMultiMicroView` | isOwner | targetUid | L131 [Self vs Other]: if (AvRoomDataManager.get().isOwner(account)) {  |
| `PkDetailInfoView` | isOwner | ivFollow | L197 [Self vs Other]: if (this.f != 1 || AvRoomDataManager.get().isOwn |
| `RoomModel` | getCurrentUserId | targetUid, sendGiftV4 | L160 [Host / Master / Slave]: if ((i != AvRoomDataManager.get().getRoo |
| `ModifyUserInfoActivity` | - | - | - |
| `UserInfoActivity` | getCurrentUserId, wallet, WalletActivity | ivFollow | L357 [Store / Equip / Wear]: if (carUrl.length() > 0) { // [ROLE: Stor |
| `GiftReceiveInfo` | currentUid | targetUid | - |
| `AvRoomDataManager` | isOwner | Blacklist | L373 [Host / Master / Slave]: if (isRoomOwner(j6)) { // [ROLE: Host /  |

## 3. تصنيف الأدوار المتخصصة داخل الحزمة

### أ) المضيف (Master) مقابل المساعد (Slave) والجمهور (75)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `VoiceSeekView` | Host vs Audience | isRoomOwner, isOwner |
| `AudioRoomBlackListActivity` | Audio/Voice Room (Mic Seat System) | isRoomOwner, RoomBlackPresenter |
| `RoomSelectBackgroundActivity` | Host vs Audience | isRoomOwner |
| `RoomSettingsActivity` | Host vs Audience | MultiMicroApplySettingsDialog, isRoomOwner, settings |
| `RoomSettingsByAudienceActivity` | Co-Host / Slave / Audience View | settings |
| `VideoRoomMasterFinishedActivity` | Video Live Room — Host / Master | Video Live Room — Host / Master |
| `RoomLevelManagerAdapter` | Host vs Audience | isRoomOwner |
| `MessageAdapter` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, isOwner |
| `RoomMovieAdapter` | Host vs Audience | isRoomOwner |
| `MultiMicroApplyAdapter` | Audio/Voice Room (Mic Seat System) | MultiMicroApplyAdapter, isOwner |
| `PaidLiveDetailAdapter` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter |
| `PaidLiveListDetailAdapter` | Host vs Audience | PaidLiveListDetailAdapter |
| `PaidLivePrepareAdapter` | Video Live Room — Host / Master | PaidLivePrepareAdapter |
| `MicroApplyListDialog` | Host vs Audience | micPosition |
| `MicroAudioApplyListDialog` | Host vs Audience | MultiMicroApplyAdapter, isOwner |
| `MultiMicroApplyMasterDialog` | Audio/Voice Room (Mic Seat System) | MultiMicroApplyMasterDialog, MultiMicroApplyListFragment, MultiMicroApplyMasterDialogDelegate, multiMicroApplyMasterDialog |
| `MultiMicroApplySettingsDialog` | Audio/Voice Room (Mic Seat System) | MultiMicroApplySettingsDialog, multiMicroApplySettingsDialog |
| `VideoRoomMasterExitDialog` | Video Live Room — Host / Master | Video Live Room — Host / Master |
| `MovieListDialog` | Host vs Audience | isRoomOwner |
| `PaidLiveDetailDialog` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog |
| `PaidLiveListDetailDialog` | Host vs Audience | PaidLiveListDetailAdapter, PaidLiveListDetailDialog, paidLiveListDetailDialog |
| `PaidLivePrepareDialog` | Video Live Room — Host / Master | PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareDialog |
| `MultiMicroApplyListFragment` | Audio/Voice Room (Mic Seat System) | MultiMicroApplyAdapter, MultiMicroApplyListFragment, multiMicroApplyListFragment |
| `AudioRoomDetailFragment` | Audio/Voice Room (Mic Seat System) | MultiMicroApplySettingsDialog, isRoomOwner, micPosition, RoomManagerListActivity, isManager |
| `BaseRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, micPosition, redpacket, LuckyBox, getCurrentUserId |
| `LivePreviewFragment` | Host vs Audience | isRoomOwner |
| `VideoRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, LiveCheckWarnDialog, Blacklist, liveCheckWarnDialogA, getCurrentUserId |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialogA, paidLiveDetailDialogA |
| `VideoRoomMasterMultiDetailFragment` | Video Live Room — Host / Master | MultiMicroApplyMasterDialog, MultiMicroApplySettingsDialog, multiMicroApplyMasterDialogA, multiMicroApplyMasterDialogB, RoomManagerListActivity |
| `VideoRoomSlaveDetailFragment` | Video Live Room — Co-Host / Slave | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, isRoomOwner, paidLivePrepareDialogA |


### ب) مشرفو الغرف والمحظورون (Moderator & Blacklist) (23)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AudioRoomBlackListActivity` | Audio/Voice Room (Mic Seat System) | isRoomOwner, RoomBlackPresenter |
| `RoomManagerListActivity` | Moderator / Ban / Blacklist Control | RoomManagerListActivity, RoomManagerListAdapter, RoomManagerPresenter, Blacklist, roomManagerListActivity |
| `MessageAdapter` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, isOwner |
| `RoomManagerListAdapter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerListAdapter |
| `VideoRoomOnlineUserAdapter` | Moderator / Ban / Blacklist Control | Blacklist, isManager |
| `LiveCheckWarnDialog` | Moderator / Ban / Blacklist Control | LiveCheckWarnDialog, Blacklist, LiveCheckWarnDialogDelegate, liveCheckWarnDialog |
| `RoomExceptionUserDialog` | Moderator / Ban / Blacklist Control | Blacklist |
| `AudioRoomDetailFragment` | Audio/Voice Room (Mic Seat System) | MultiMicroApplySettingsDialog, isRoomOwner, micPosition, RoomManagerListActivity, isManager |
| `VideoRoomDetailFragment` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, LiveCheckWarnDialog, Blacklist, liveCheckWarnDialogA, getCurrentUserId |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialogA, paidLiveDetailDialogA |
| `VideoRoomMasterMultiDetailFragment` | Video Live Room — Host / Master | MultiMicroApplyMasterDialog, MultiMicroApplySettingsDialog, multiMicroApplyMasterDialogA, multiMicroApplyMasterDialogB, RoomManagerListActivity |
| `BlackListActivity` | Moderator / Ban / Blacklist Control | Blacklist |
| `IMChatRoomMember` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isManager, headwear_customize, headwear_name, headwear_url, headwear_vgg_url |
| `RoomManagers` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagers, roomManagerVersion |
| `RoomQueueMsgAttachment` | Moderator / Ban / Blacklist Control | micPosition, Blacklist, isManager |
| `RoomUserRoleBean` | Moderator / Ban / Blacklist Control | Blacklist, roleType |
| `AvRoomDataManager` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, Blacklist, isManager, roomManagerVersion, isOwner |
| `FriendDataCache` | Moderator / Ban / Blacklist Control | Blacklist, blackList |
| `RoomBlackPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomBlackPresenter |
| `RoomManagerPresenter` | Moderator / Ban / Blacklist Control | Blacklist, RoomManagerPresenter |
| `IRoomBlackView` | Moderator / Ban / Blacklist Control | Blacklist |
| `IRoomManagerView` | Moderator / Ban / Blacklist Control | Blacklist |
| `IMKey` | Moderator / Ban / Blacklist Control | Blacklist, roomManagerVersion |


### ج) العائلة والنادي (Leader / Admin / Member / Applicant) (1)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `UserInfoGuildView` | Family / Club Role Hierarchy | Family / Club Role Hierarchy |


### د) الوكالة والوكلاء والمشاهير (Agency / Agent / Celebrity) (3)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `UserJoinAgencyActivity` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity Role |
| `UserInfoHeadView` | Agency / Agent / Celebrity Role | isAgent, vipGrade |
| `UserInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | isAnchor, isAgent, carUrl, headwearCustomize, headwearName |


### هـ) تحدي PK (Leader vs Challenger) (12)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `AudioRoomDetailFragment` | Audio/Voice Room (Mic Seat System) | MultiMicroApplySettingsDialog, isRoomOwner, micPosition, RoomManagerListActivity, isManager |
| `PkPreparedStartFriendItemFragment` | PK Leader vs Competitor | PkPreparedStartFriendItemFragment, Challenger, pkPreparedStartFriendItemFragment |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialogA, paidLiveDetailDialogA |
| `PkPageDetailView` | PK Leader vs Competitor | isRoomOwner, micPosition, Challenger, startPk |
| `PkInviteRejectDialog` | PK Leader vs Competitor | Challenger, PkInviteRejectDialog, pkInviteRejectDialog |
| `PkInviteWaitDialog` | PK Leader vs Competitor | PkInviteWaitDialog, Challenger, PkInviteWaitDialogDelegate, pkInviteWaitDialog |
| `PkInvitedInfoDialog` | PK Leader vs Competitor | Challenger, PkInvitedInfoDialog, pkInvitedInfoDialog |
| `PkPreparedStartDialog` | PK Leader vs Competitor | PkPreparedStartDialog, Challenger, pkPreparedStartDialog |
| `PkPreparedStartFriendDialog` | PK Leader vs Competitor | PkPreparedStartFriendItemFragment, PkPreparedStartFriendDialog, Challenger, pkPreparedStartFriendDialog, pkPreparedStartFriendItemFragmentA |
| `PkPreparedStartSearchDialog` | PK Leader vs Competitor | PkPreparedStartSearchDialog, Challenger, pkPreparedStartSearchDialog |
| `RoomModel` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, micPosition, Challenger, pkInviteAgree, pkInvite |
| `AudioPkHelper` | PK Leader vs Competitor | isRoomOwner, Challenger, pkInviteAttachment, pkInviteTime |


### و) VIP و CP والغرف المدفوعة (37)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `PaidLiveDetailAdapter` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter |
| `PaidLiveListDetailAdapter` | Host vs Audience | PaidLiveListDetailAdapter |
| `PaidLivePrepareAdapter` | Video Live Room — Host / Master | PaidLivePrepareAdapter |
| `PaidLiveDetailDialog` | Video Live Room — Co-Host / Slave | PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog |
| `PaidLiveListDetailDialog` | Host vs Audience | PaidLiveListDetailAdapter, PaidLiveListDetailDialog, paidLiveListDetailDialog |
| `PaidLivePrepareDialog` | Video Live Room — Host / Master | PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareDialog |
| `VideoRoomMasterDetailFragment` | Video Live Room — Host / Master | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, paidLivePrepareDialogA, paidLiveDetailDialogA |
| `VideoRoomSlaveDetailFragment` | Video Live Room — Co-Host / Slave | PaidLiveDetailDialog, PaidLiveListDetailDialog, PaidLivePrepareDialog, isRoomOwner, paidLivePrepareDialogA |
| `UserInfoActivity` | Dual-Mode (Self/Owner vs Other-User/Visitor) | isRoomOwner, HeadWearDetailDialog, carUrl, headwear, Equip |
| `UserInfoModifyActivity` | VIP / CP / Paid Tier | vipGrade |
| `BecomeCoupleDialog` | VIP / CP / Paid Tier | BecomeCoupleDialog, becomeCoupleDialog |
| `UserInfoHeadView` | Agency / Agent / Celebrity Role | isAgent, vipGrade |
| `AttentionListAdapter` | VIP / CP / Paid Tier | vipGrade |
| `FansListAdapter` | VIP / CP / Paid Tier | vipGrade, isFollow |
| `FriendsListAdapter` | VIP / CP / Paid Tier | vipGrade |
| `PrivateChatListAdapter` | Bomb / LuckyBox Trigger & Claim | redpacket, LuckyBox, vipGrade |
| `VisitorsListFragment` | VIP / CP / Paid Tier | vipGrade |
| `RankingItemInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearVggUrl, headwear_url, vipGrade |
| `HomeRoom` | VIP / CP / Paid Tier | vipGrade |
| `RankItemInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearUrl, headwearVggUrl, vipGrade |
| `RoomRankInfo` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | headwearCustomize, headwearUrl, headwearVggUrl, vipGrade |
| `MicroApplyInfo` | VIP / CP / Paid Tier | vipGrade |
| `RoomClosedInfo` | VIP / CP / Paid Tier | vipGrade |
| `RoomLevelInfo` | VIP / CP / Paid Tier | vipGrade |
| `LuckyBagInfo` | VIP / CP / Paid Tier | vipGrade |
| `LuckyBagRecordInfo` | VIP / CP / Paid Tier | vipGrade |
| `PkReadyInfo` | VIP / CP / Paid Tier | vipGrade |
| `AttentionNormalInfo` | VIP / CP / Paid Tier | vipGrade, isFollow |
| `FanNormalInfo` | VIP / CP / Paid Tier | vipGrade, isFollow |
| `FriendNormalInfo` | VIP / CP / Paid Tier | vipGrade, isFollow |


### ز) التحقق وتوثيق الهاتف والحساب (15)
| الكلاس / الشاشة | نمط الدور | الإشارات المكتشفة |
| --- | --- | --- |
| `InitPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `BaseCertMvpPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `IBaseCertMvpView` | Auth / Verified / Guest Gated | Auth / Verified / Guest Gated |
| `LoginPresenter` | Auth / Verified / Guest Gated | BaseCertMvpPresenter |
| `RoomNotificationActivity` | Auth / Verified / Guest Gated | isLogin |
| `VerificationLoginAuthDebugActivity` | Auth / Verified / Guest Gated | VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity |
| `SplashActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity |
| `BaseCertMvpActivity` | Auth / Verified / Guest Gated | BaseCertMvpPresenter, BaseCertMvpActivity |
| `LoginActivity` | Auth / Verified / Guest Gated | BaseCertMvpActivity |
| `PasswordLoginActivity` | Auth / Verified / Guest Gated | VerificationLoginAuthActivity, BaseCertMvpActivity |
| `ResetBindPhoneActivity` | Auth / Verified / Guest Gated | Auth / Verified / Guest Gated |
| `VerificationLoginAuthActivity` | Auth / Verified / Guest Gated | VerificationLoginAuthActivity, verificationLoginAuthActivity |
| `AuthCoreImpl` | Self / Owner Perspective | isLogin, logout |
| `IAuthCore` | Self / Owner Perspective | isLogin, logout |
| `BindAccountInfo` | Auth / Verified / Guest Gated | bindPhone |


## 4. ملفات Layout المرتبطة بأدوار المشاهد (Role UI IDs)
| ملف الـ XML | نمط العرض | المعرفات المكتشفة |
| --- | --- | --- |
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
| `res/layout/fragment_video_slave_room_detail.xml` | Other-User/Visitor UI controls | send_gift, slave, Slave |
| `res/layout/item_mine_main_top.xml` | Self/Owner UI controls | my_wallet |
| `res/layout/item_room_level_manager.xml` | Domain Role Layout | master |
| `res/layout/item_user_info_head.xml` | Other-User/Visitor UI controls | tv_follow |
| `res/layout/layout_game_room_bottom_view.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_room_audio_bottom_view.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/layout_room_video_master_bottom_view.xml` | Domain Role Layout | master |
| `res/layout/layout_room_video_multi_master_bottom_view.xml` | Other-User/Visitor UI controls | send_gift, master |
| `res/layout/layout_room_video_slave_bottom_view.xml` | Other-User/Visitor UI controls | send_gift, slave |
| `res/layout/layout_video_micro_guest.xml` | Domain Role Layout | slave |
| `res/layout/layout_widget_load_transition.xml` | Domain Role Layout | slave |
| `res/layout/layout_widget_pk_micro_item.xml` | Domain Role Layout | slave |
| `res/layout/list_item_gift_avatar.xml` | Other-User/Visitor UI controls | send_gift |
| `res/layout/multi_normal_micro_item.xml` | Domain Role Layout | slave |
| `res/layout/view_room_loading_mask.xml` | Domain Role Layout | master, slave |
| `res/layout/view_user_dialog_info.xml` | Other-User/Visitor UI controls | tv_follow |

## 5. الفهرس الكامل للأدوار والصلاحيات في الكود (217)
| المسار | نمط الظهور | الأدوار المكتشفة |
| --- | --- | --- |
| `com/kiyo/mobile/presenter/init/InitPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/presenter/login/BaseCertMvpPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/presenter/login/IBaseCertMvpView.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/presenter/login/LoginPresenter.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/presenter/shopping/DressUpPresenter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/room/RoomFrameActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/audio/activity/MusicPlayerListActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/audio/activity/ScanLocalMusicListActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/audio/widget/MusicPlayerView.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/audio/widget/VoiceSeekView.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/activity/AudioRoomBlackListActivity.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/activity/RoomInviteActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/avroom/activity/RoomManagerListActivity.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/activity/RoomPersonalChatDialog.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/avroom/activity/RoomSelectBackgroundActivity.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/activity/RoomSettingsActivity.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/activity/RoomSettingsByAudienceActivity.java` | Co-Host / Slave / Audience View | Room Slave / Co-Host / Audience Perspective |
| `com/kiyo/mobile/room/avroom/activity/VideoRoomMasterFinishedActivity.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective |
| `com/kiyo/mobile/room/avroom/adapter/func/RoomBannerAdapter.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/kiyo/mobile/room/avroom/adapter/func/RoomHourRankListAdapter.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/room/avroom/adapter/level/RoomLevelManagerAdapter.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/adapter/message/MessageAdapter.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/adapter/movie/RoomMovieAdapter.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/adapter/multi/MultiMicroApplyAdapter.java` | Audio/Voice Room (Mic Seat System) | Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/adapter/paid/PaidLiveDetailAdapter.java` | Video Live Room — Co-Host / Slave | Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/adapter/paid/PaidLiveListDetailAdapter.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/adapter/paid/PaidLivePrepareAdapter.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/adapter/set/RoomManagerListAdapter.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/adapter/video/VideoRoomOnlineUserAdapter.java` | Moderator / Ban / Blacklist Control | Video Live Room (Camera / Stream), Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/dialog/apply/MicroApplyListDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/dialog/apply/MicroAudioApplyListDialog.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/dialog/apply/MultiMicroApplyMasterDialog.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/dialog/apply/MultiMicroApplySettingsDialog.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/dialog/check/LiveCheckWarnDialog.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/dialog/check/RoomExceptionUserDialog.java` | Moderator / Ban / Blacklist Control | Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/dialog/exit/VideoRoomMasterExitDialog.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective |
| `com/kiyo/mobile/room/avroom/dialog/movie/MovieListDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/dialog/paid/PaidLiveDetailDialog.java` | Video Live Room — Co-Host / Slave | Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/dialog/paid/PaidLiveListDetailDialog.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/dialog/paid/PaidLivePrepareDialog.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/fragment/apply/MultiMicroApplyListFragment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/fragment/apply/MultiMicroInviteListFragment.java` | Audio/Voice Room (Mic Seat System) | Audio / Voice Room (Mic Seats) |
| `com/kiyo/mobile/room/avroom/fragment/audio/AudioRoomDetailFragment.java` | Audio/Voice Room (Mic Seat System) | Self / Owner View, Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/avroom/fragment/base/BaseRoomDetailFragment.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Bomb / LuckyBox / Red-Packet Mechanics |
| `com/kiyo/mobile/room/avroom/fragment/level/RoomLevelInfoFragment.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/room/avroom/fragment/pk/PkPreparedStartFriendItemFragment.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/avroom/fragment/prepare/LivePreviewFragment.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/fragment/video/VideoRoomDetailFragment.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Video Live Room (Camera / Stream), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/fragment/video/VideoRoomMasterDetailFragment.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/fragment/video/VideoRoomMasterMultiDetailFragment.java` | Video Live Room — Host / Master | Video Live Room (Camera / Stream), Room Master / Host Perspective, Room Moderator / Banned / Blacklisted |
| `com/kiyo/mobile/room/avroom/fragment/video/VideoRoomSlaveDetailFragment.java` | Video Live Room — Co-Host / Slave | Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/room/avroom/fragment/video/VideoRoomSlaveMultiDetailFragment.java` | Video Live Room — Co-Host / Slave | Self / Owner View, Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective |
| `com/kiyo/mobile/room/avroom/other/ButtonItemFactory.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/bottom/AudioBottomView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/game/WebGameView.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/avroom/widget/gift/GiftTrackView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/link/MicroUserInfoView.java` | Host vs Audience | Other User / Visitor View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/micro/AudioMicNormalLayout.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/room/avroom/widget/micro/AudioMicView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/micro/AudioMicroView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/room/avroom/widget/micro/VideoMicroView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/micro/VideoMultiMicroView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/movie/YoutubeView.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/pk/PkCountDownTimerView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/avroom/widget/pk/PkDetailInfoView.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/kiyo/mobile/room/avroom/widget/pk/PkPageDetailView.java` | PK Leader vs Competitor | Host / Room Owner vs Audience, PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/avroom/widget/room/RoomBannerViewPager.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/kiyo/mobile/room/dialog/RoomBannerDialog.java` | Bomb / LuckyBox Trigger & Claim | Bomb / LuckyBox / Red-Packet Mechanics |
| `com/kiyo/mobile/room/dialog/UserInfoDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/dialog/VideoRoomOnlineDialog.java` | Auth / Verified / Guest Gated | Video Live Room (Camera / Stream) |
| `com/kiyo/mobile/room/dialog/audioPk/AudioPkCreatePkDialogFragment.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/dialog/level/RoomLevelInfoDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/dialog/pk/PkInviteRejectDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/pk/PkInviteWaitDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/pk/PkInvitedInfoDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/pk/PkPreparedStartDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/pk/PkPreparedStartFriendDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/pk/PkPreparedStartSearchDialog.java` | PK Leader vs Competitor | PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/dialog/roomModel/RoomModelDialog.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/gift/adapter/GiftAvatarAdapter.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/gift/widget/GiftPagerSelector.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/model/RoomModel.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, PK Team Leader vs Challenger |
| `com/kiyo/mobile/room/presenter/audio/AudioRoomDetailPresenter.java` | Audio/Voice Room (Mic Seat System) | Other User / Visitor View, Audio / Voice Room (Mic Seats) |
| `com/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter.java` | Bomb / LuckyBox Trigger & Claim | Host / Room Owner vs Audience, Bomb / LuckyBox / Red-Packet Mechanics |
| `com/kiyo/mobile/room/presenter/frame/RoomFramePresenter.java` | Host vs Audience | Self / Owner View, Host / Room Owner vs Audience |
| `com/kiyo/mobile/room/presenter/video/MicroApplyListPresenter.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter.java` | Host vs Audience | Video Live Room (Camera / Stream), Host / Room Owner vs Audience |
| `com/kiyo/mobile/ui/MainActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/RoomNotificationActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/example/verify/VerificationLoginAuthDebugActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/launch/activity/SplashActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/activity/BaseCertMvpActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/activity/CompleteInfoActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/login/activity/LoginActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/activity/PasswordLoginActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/activity/ResetBindPhoneActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/activity/VerificationLoginAuthActivity.java` | Auth / Verified / Guest Gated | Authenticated / Verified / Phone-Bound vs Guest |
| `com/kiyo/mobile/ui/login/dialog/BinderPhoneDialog.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/me/model/UserMvpModel.java` | Other-User / Visitor Perspective | Other User / Visitor View |
| `com/kiyo/mobile/ui/me/presenter/MinePresenter.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/me/shopping/activity/DressUpMallActivity.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/shopping/activity/DressUpMallBackpackActivity.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/shopping/dialog/DressUpPreviewEnterDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/shopping/dialog/DressUpPreviewRoomChatDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/shopping/dialog/DressUpPreviewUserInfoDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Self / Owner View, Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/shopping/fragment/DressUpMallItemFragment.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/user/activity/GiftWallStateEditActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/me/user/activity/InvitationPeopleActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/me/user/activity/ModifyUserInfoActivity.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor) |
| `com/kiyo/mobile/ui/me/user/activity/UserInfoActivity.java` | Dual-Mode (Self/Owner vs Other-User/Visitor) | Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/ui/me/user/activity/UserInfoModifyActivity.java` | VIP / CP / Paid Tier | Self / Owner View, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/ui/me/user/activity/UserInvitationActivity.java` | Self / Owner Perspective | Self / Owner View |
| `com/kiyo/mobile/ui/me/user/activity/UserJoinAgencyActivity.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official |
| `com/kiyo/mobile/ui/me/user/dialog/BecomeCoupleDialog.java` | VIP / CP / Paid Tier | VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/ui/me/user/dialog/HeadWearDetailDialog.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/user/fragment/UserInfoDressUpListFragment.java` | Store Buyer/Gifter vs Wearer (Frames & Entrances) | Store Buyer / Gifter vs Wearer (Frames & Entrances) |
| `com/kiyo/mobile/ui/me/user/widget/UserDialogInfoView.java` | Host vs Audience | Host / Room Owner vs Audience |
| `com/kiyo/mobile/ui/me/user/widget/UserInfoGuildView.java` | Family / Club Role Hierarchy | Family / Club Hierarchy (Leader vs Admin vs Member) |
| `com/kiyo/mobile/ui/me/user/widget/UserInfoHeadView.java` | Agency / Agent / Celebrity Role | Agency / Agent / Celebrity / Official, VIP / Noble / CP Couple / Paid Access |
| `com/kiyo/mobile/ui/me/viewmodels/MedalViewModel.java` | Self / Owner Perspective | Self / Owner View |
