# المخطط الشامل للخادم الخلفي وصفحات H5 وإعادة البناء — com.kiyo.mobile

> يجمع هذا الدليل **كل مسارات الـ APIs** (بما فيها دوال `UriProvider.concat` و`Retrofit` و`WebSocket`)، **الحقول البرمجية للـ DTOs حتى بدون `@SerializedName`**، **جداول حالات `switch` ومفاتيح `JSONObject` المستعادة من البايت-كود (`dexlib2`)**، **بروتوكول الزمن الحقيقي (WebSocket / IM Attachments)**، و**خريطة صفحات H5 وجسر `JavascriptInterface`** بالإضافة إلى توليد نواة خادم حقيقي جاهز في `05-real-backend-starter/`.

- **إجمالي المسارات ونقاط الاتصال المكتشفة**: 184 (بما فيها دوال `UriProvider` و`Retrofit` و`WS`)
- **نطاقات الخادم الأساسية (Server Hosts)**: 15
- **نماذج البيانات المستخرجة (`DTOs / Beans / JSONObject`)**: 324
- **كلاسات أحداث السوكيت والزمن الحقيقي**: 50 | **جداول `switch` المستعادة من البايت-كود**: 126
- **روابط وصفحات H5 / دوال JSBridge**: 57 رابط H5 · 74 دالة جسر (`WebView`)

---

## 1. خوادم التطبيق الأساسية والنطاقات المكتشفة (Base Servers & Hosts)
- **`DEFAULT_FLAG_URL`** = `https://pic.vchat-onlie.com/country/flag/ic_pakistan.png`
- **`ACCESS_URL`** = `https://res.kiyolive.com`
- **`IM_RELEASE_MAIN_URL`** = `wss://im.kiyolive.com`
- **`IM_URL`** = `wss://im.kiyolive.com`
- **`JAVA_WEB_CDN_RELEASE_MAIN_URL`** = `https://res.kiyolive.com`
- **`JAVA_WEB_CDN_URL`** = `https://res.kiyolive.com`
- **`JAVA_WEB_GAME_URL`** = `https://kiyo.game.wooyavip.com`
- **`JAVA_WEB_RELEASE_MAIN_URL`** = `https://api.kiyolive.com`
- **`JAVA_WEB_URL`** = `https://api.kiyolive.com`
- **`LODO_SERVER_URL`** = `https://game-res.kiyolive.com/kiyo`

- **النطاقات غير التابعة للـ SDKs (15)**: `api.kiyolive.com`, `beta.games.shijianline.cn`, `beta.kiyo.wooyavip.com`, `game-res.kiyolive.com`, `hule.games.kiyolive.com`, `im.kiyolive.com`, `kiyo-bd32a-default-rtdb.firebaseio.com`, `kiyo.game.wooyavip.com`, `kiyo.im.wooyavip.com`, `kiyo.res.wooyavip.com`, `pic.vchat-onlie.com`, `profile.csdnimg.cn`, `res.kiyolive.com`, `www.slf4j.org`, `www.turingfraud.net:30013`
- **ترويسات الأمان والتوقيع (`Headers / Auth / Sign`)**: `sign (MsgViewHolderThankLetter)`, `ticket (WebGameView)`, `ticket (GiftPagerSelector)`, `ticket (RoomModel)`, `token (VerificationLoginAuthActivity)`, `signature (ModifyUserInfoActivity)`, `token (BaseMvpBillingActivity)`, `sign (JSInterface)`, `ticket (JSInterface)`, `sign (LayoutMsgViewHolderThankLetterBinding)`, `ticket (UriProvider)`, `token (UriProvider)`, `Ticket (AuthCoreImpl)`, `ticket (AuthCoreImpl)`, `token (FirebaseAuthManager)`, `timestamp (IMChatRoomMember)`, `sign (CustomBackgroundInfo)`, `timeStamp (PkReadyInfo)`, `sign (TurntableCreateConfig)`, `signature (ActivityExtKt$observeUiState$1)`, `timestamp (AvRoomDataManager)`, `token (IMNetEaseManager$5)`, `timestamp (IMNetEaseManager)`, `token (IMNetEaseManager)`, `ticket (IMNetEaseManager)`

---

## 2. كامل مسارات الـ APIs مقسمة حسب النظام (184)
### General / Other (75)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://res.kiyolive.com/front/share/share.html?uid=` | `BaseRoomDetailFragment` |
| `HTTP` | `https://res.kiyolive.com/front/slyder/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/luckFruit/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/luckWheel/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/roulette/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/luckChair/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/invite/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/invite/rule.html?lang=` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/real_name/index.html` | `BaseUrl` |
| `POST/HTTP` | `https://res.kiyolive.com/front/agreement/index.html` | `BaseUrl` |
| `GET` | `UriProvider.getNewUserWelfare()` | `MsgViewHolderNewUserWelfare -> MsgViewHolderNewUserWelfare` |
| `GET/HTTP` | `UriProvider.getCountryList()` | `InitModel` |
| `GET/HTTP` | `UriProvider.getHomeRoomTagList()` | `InitModel` |
| `GET/HTTP` | `UriProvider.getInit()` | `InitModel` |
| `POST` | `UriProvider.upLoadExceptionUser()` | `RoomExceptionUserDialog -> RoomExceptionUserDialog` |
| `GET/HTTP` | `UriProvider.getPairingTime()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getClosedInfo()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomModeCpInfo()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomModelInfo()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getUserRoomRole()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.checkLiveWarnState()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomIllegal()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.checkImages()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getBarrageSend()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getEnterRoomFailReport()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getBirthdayProgress()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.updateRoomInfo()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getFreeBarrages()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getLiveRoomFinish()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getCustomInfo()` | `b` |
| `GET/HTTP` | `UriProvider.getRoomBackList()` | `b` |
| `GET/HTTP` | `UriProvider.getGameSeasonInfo()` | `c` |
| `GET/HTTP` | `UriProvider.getRoomMovieList()` | `d` |
| `GET/HTTP` | `UriProvider.getRoomMoviePlayerInfo()` | `d` |
| `GET/HTTP` | `UriProvider.getInviteFollowList()` | `e` |
| `GET/HTTP` | `UriProvider.getPkRecommendList()` | `e` |
| `GET/HTTP` | `UriProvider.getSearchList()` | `e` |
| `GET/HTTP` | `UriProvider.getUserBindAccountStatus()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getWatchHistoryList()` | `UserMvpModel` |
| `HTTP` | `UriProvider.userMsgRestrict()` | `UserMvpModel` |
| `POST/HTTP` | `UriProvider.updateCurrentLanguage()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getGoogleTranslate()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getLaborCenterInfo()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.checkUserInRoom()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getLaborUnionCount()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getSupporterList()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getBonusLists()` | `a` |
| `GET/HTTP` | `UriProvider.getInvitationLists()` | `a` |
| `POST` | `UriProvider.userRoomOut()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.updateStickerTime()` | `FaceBeautySource -> FaceBeautySource` |
| `GET` | `UriProvider.getModularizationGameConfig()` | `GameManager -> GameManager (DTO: GameCocosConfigInfo)` |
| `GET` | `UriProvider.getRoomModeMusicList()` | `MusicFileManager -> MusicFileManager (DTO: List<RoomModeMusicBean>)` |
| `POST` | `UriProvider.fetchChatRoomMuteList()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.kickMember()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.markChatRoomMute()` | `IMNetEaseManager -> IMNetEaseManager` |

### 11) Rankings, Events & H5 Pages (24)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://res.kiyolive.com/build/index.html#/rankRewardNew` | `BaseUrl.getRankListRuleUrl()` |
| `GET/HTTP` | `https://res.kiyolive.com/front/luckdrawRank/index.html` | `BaseUrl` |
| `GET/HTTP` | `https://res.kiyolive.com/front/luckdrawRank/ruleIndex.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/taskCenter/index.html` | `BaseUrl` |
| `GET/HTTP` | `UriProvider.getLotteryActivityPage()` | `MsgViewHolderLottery` |
| `H5/GET` | `UriProvider.getConfigUrl()` | `InitModel` |
| `H5/GET` | `BaseUrl.getGameSeasonUrl()` | `RoomGameFuncDialog` |
| `H5/GET` | `BaseUrl.getHallFameUrl()` | `BaseRoomDetailFragment` |
| `H5/GET` | `BaseUrl.getGameTurntableRankUrl()` | `BaseRoomDetailFragment` |
| `H5/GET` | `BaseUrl.getGameTurntableRuleUrl()` | `BaseRoomDetailFragment` |
| `H5/GET` | `BaseUrl.getUserAgreementUrl()` | `LivePreviewFragment` |
| `H5/GET` | `BaseUrl.getGameLuckFruitUrl()` | `WebGameView` |
| `H5/GET` | `BaseUrl.getRealNameUrl()` | `OpenLiveVerifyDialog` |
| `H5/GET` | `BaseUrl.getRoomModelRuleUrl()` | `RoomModelRuleDialog` |
| `H5/GET` | `BaseUrl.getMissionCenterUrl()` | `LackOfCandyDialog` |
| `GET/HTTP` | `UriProvider.getRoomMission()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomMissionInfo()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomMissionRank()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRoomMissionReward()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRankList()` | `e` |
| `H5/GET` | `BaseUrl.getInvitationContentUrl()` | `InvitationPeopleActivity` |
| `H5/GET` | `BaseUrl.getInvitationRuleUrl()` | `UserInvitationActivity` |
| `GET/HTTP` | `UriProvider.getActivityBanner()` | `FindInfomationModel` |
| `GET/HTTP` | `UriProvider.getActivityBannerMerge()` | `FindInfomationModel` |

### 1) Auth, Account & Security (20)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `https://res.kiyolive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true` | `BaseUrl.getJoinAgencyUrl()` |
| `HTTP` | `https://res.kiyolive.com/front/AnchorAuthentication/index.html` | `BaseUrl` |
| `H5/GET` | `BaseUrl.getAnchorAuthenticationUrl()` | `LivePreviewFragment` |
| `GET/HTTP` | `UriProvider.getlockMicroPhone()` | `RoomModel` |
| `HTTP` | `UriProvider.userSetPwdByFirebaseAuth()` | `UserMvpModel` |
| `HTTP` | `UriProvider.userSetPwdByNetEaseAuth()` | `UserMvpModel` |
| `POST/HTTP` | `UriProvider.binderPhoneByFirebaseAuth()` | `UserMvpModel` |
| `POST/HTTP` | `UriProvider.binderPhoneByNetEaseAuth()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.checkPwdV2()` | `UserMvpModel` |
| `POST` | `UriProvider.getAccLogoutUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getConfigureAfterLoginUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getLoginResourceUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginByFirebaseAuth()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginByDebugTestAuth()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.getAccPhoneLoginUrl()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getAuthTicket()` | `AuthCoreImpl -> AuthCoreImpl` |
| `POST` | `UriProvider.thirdLogin()` | `AuthCoreImpl -> AuthCoreImpl` |
| `GET` | `UriProvider.getQiNiuRequestToken()` | `FileStorageCoreImpl -> FileStorageCoreImpl` |
| `GET` | `UriProvider.roomAgoraToken()` | `AgoraRtcEngine -> AgoraRtcEngine` |
| `POST` | `UriProvider.userSmsStateUpload()` | `d -> d` |

### 8) User Profile, Badges, Levels & Social (20)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `HTTP` | `https://res.kiyolive.com/front/medalRule/index.html` | `BaseUrl` |
| `HTTP` | `https://res.kiyolive.com/front/level/index.html` | `BaseUrl` |
| `H5/GET` | `BaseUrl.getRoomLevelRewardUrl()` | `RoomLevelContributionRankDialog` |
| `GET` | `UriProvider.getUserExperInfo()` | `GiftPagerSelector -> GiftPagerSelector` |
| `H5/GET` | `BaseUrl.getUserUpgradeRewardUrl()` | `GiftPagerSelector` |
| `H5/GET` | `BaseUrl.getMyLevelUrl()` | `GiftPagerSelector` |
| `GET/HTTP` | `UriProvider.getCheckBlacklist()` | `RoomModel` |
| `POST/HTTP` | `UriProvider.deleteCouple()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.fetchMyCoupleList()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getHaveMedalList()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getMedalDetail()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getMedalList()` | `UserMvpModel` |
| `H5/GET` | `BaseUrl.getBadgeRuleUrl()` | `MedalListActivity` |
| `POST` | `UriProvider.addRoomBlackList()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.addUserBlackList()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.removeUserBlacklist()` | `IMNetEaseManager -> IMNetEaseManager` |
| `POST` | `UriProvider.checkAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `POST` | `UriProvider.deleteAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `POST` | `UriProvider.roomAttention()` | `RoomAttentionCoreImpl -> RoomAttentionCoreImpl` |
| `GET/HTTP` | `UriProvider.fetchRoomBlackList()` | `RoomBaseModel` |

### 6) Gifts, Backpack & SVGA (12)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET` | `UriProvider.getBirthdayUnlockGift()` | `GiftPagerSelector -> GiftPagerSelector` |
| `GET` | `UriProvider.getGiftInHallOfFame()` | `GiftPagerSelector -> GiftPagerSelector` |
| `POST/HTTP` | `UriProvider.sendWholeGiftV4()` | `RoomModel` |
| `POST/HTTP` | `UriProvider.sendGiftV4()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getRedBagDialogType()` | `RoomModel` |
| `HTTP` | `UriProvider.postGiftWallHide()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getCoupleGift()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getGiftCarListAll()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getGiftList()` | `GiftCoreImpl$requestGiftInfos$1` |
| `GET` | `UriProvider.getPackageGiftList()` | `GiftCoreImpl -> GiftCoreImpl` |
| `GET/HTTP` | `UriProvider.getGiftBroadCastList()` | `FindInfomationModel` |
| `GET/HTTP` | `UriProvider.getGiftBroadCastPersonalRecord()` | `FindInfomationModel` |

### 9) Wallet, Recharge & Agency (9)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `H5/GET` | `BaseUrl.getAgencyCenterUrl()` | `UserInfoDialog` |
| `H5/GET` | `BaseUrl.getAgencyListUrl()` | `OpenLiveVerifyDialog` |
| `GET` | `UriProvider.getGoldRainInfo()` | `GiftPagerSelector -> GiftPagerSelector (DTO: GoldRainInfo)` |
| `H5/GET` | `BaseUrl.getFirstChargeUrl()` | `GiftPagerSelector` |
| `GET/HTTP` | `UriProvider.getInviteAgencyList()` | `e` |
| `GET/HTTP` | `UriProvider.getRechargeShareInfo()` | `a` |
| `H5/GET` | `BaseUrl.getThirdRechargeUrl()` | `WalletActivity` |
| `GET` | `UriProvider.getFirstChargeInfo()` | `PayCoreImpl -> PayCoreImpl` |
| `GET` | `UriProvider.getWalletInfos()` | `PayCoreImpl -> PayCoreImpl` |

### 2) Voice/Audio Room, Mic & PK (8)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `H5/GET` | `BaseUrl.getAudioPkRuleUrl()` | `AudioRoomDetailFragment` |
| `H5/GET` | `BaseUrl.getGameSeatUrl()` | `WebGameView` |
| `HTTP` | `UriProvider.postHangOutConnectMic()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getLianMicroStatus()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getMicApplyList()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getMultiConnectMicroApplyList()` | `RoomModel` |
| `GET/HTTP` | `UriProvider.getAudioPKRankData()` | `a` |
| `GET/HTTP` | `UriProvider.getAudioPkFriendsList()` | `a` |

### 5) Bombs, LuckyBoxes & Games (4)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `POST/HTTP` | `UriProvider.createRoomLuckyBag()` | `RedPacketModel` |
| `GET/HTTP` | `UriProvider.getRoomLuckyDetailList()` | `RedPacketModel` |
| `H5/GET` | `BaseUrl.getLuckyPoundHalfRuleUrl()` | `BaseRoomDetailFragment` |
| `POST` | `UriProvider.getShareRedPacket()` | `ShareCoreImpl -> ShareCoreImpl` |

### 4) VIP & Noble System (4)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `H5/GET` | `BaseUrl.getVipPrivilegeUrl()` | `VideoRoomOnlineDialog` |
| `HTTP` | `UriProvider.fetchRoomMembersWithVip()` | `RoomBaseModel` |
| `GET` | `UriProvider.getVipGrade()` | `VipCoreImpl -> VipCoreImpl` |
| `POST` | `UriProvider.vipPurse()` | `VipCoreImpl -> VipCoreImpl` |

### 3) Live Rooms & Moderation (3)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `H5/GET` | `BaseUrl.getAnchorStarTaskUrl()` | `BaseRoomDetailFragment` |
| `GET/HTTP` | `UriProvider.getLaborCenterAnchorInfo()` | `UserMvpModel` |
| `H5/GET` | `BaseUrl.getAnchorRecordUrl()` | `MineFragment` |

### Real-Time Socket / IM (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `WS` | `wss://im.kiyolive.com/` | `DomainManager$refreshReleaseDomain$1` |
| `WS` | `wss://kiyo.im.wooyavip.com/` | `UriProvider` |

### 7) Store (Frames, Entrances & Themes) (2)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getWearMedals()` | `UserMvpModel` |
| `GET/HTTP` | `UriProvider.getHeadwearListAll()` | `UserMvpModel` |

### 10) Family, Club & Moments (Dynamic) (1)
| Method | Endpoint / URL | Caller / Contract |
| --- | --- | --- |
| `GET/HTTP` | `UriProvider.getVideoChannel()` | `RoomModel` |

---

## 3. أحداث الزمن الحقيقي والغرف (WebSocket / IM Attachments & Switch Dispatchers)
| الكلاس / الحدث | الدور في الخلفية | الحقول / المعرفات |
| --- | --- | --- |
| `MsgAttachment` | IM / Socket Payload | - |
| `RoomQueueMsgAttachment` | Mic Seat Queue & Lock/Mute | is_manager: boolean, micPosition: int, roomQueueInfo: RoomQueueInfo, uid: String |
| `AgencyInviteAttachment` | IM / Socket Payload | laborUnionAvatar: String, laborUnionId: long, laborUnionName: String, presidentUid: long |
| `AudioPKInviteAttachment` | Room PK Battle Sync | avatar: String, countdown: long, guildName: String, inviteUid: String, roomId: int |
| `AudioPKPanelInfoAttachment` | Room PK Battle Sync | countdown: long, end: long, giftUrl: String, guildRank: int, inviteMode: boolean |
| `AudioPairResultAttachment` | IM / Socket Payload | roomPairResultInfo: RoomPairResultInfo |
| `AudioPairStartAttachment` | IM / Socket Payload | roomPairInfo: RoomPairInfo |
| `AudioPkNormalAttachment` | Room PK Battle Sync | roomId: int |
| `AudioPkPickInfoAttachment` | Room PK Battle Sync | avatar: String, nick: String, roomId: int |
| `AudioPkRejectedAttachment` | Room PK Battle Sync | inviteUid: long, invitedUserNick: String, roomId: int |
| `BurstGiftAttachment` | Gift / Barrage Broadcast | avatar: String, giftId: int, giftName: String, giftNum: int, giftType: int |
| `CustomAttachment` | IM / Socket Payload | CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY: int, CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY_ADD: int, CUSTOM_MSG_FIRST_TYPE_COUPLE_NOTIFY_REMOVE: int, CUSTOM_MSG_FIRST_TYPE_INVITE_AGENCY_FIRST: int, CUSTOM_MSG_FIRST_TYPE_INVITE_AGENCY_SECOND: int |
| `CustomFullServiceAttachment` | IM / Socket Payload | uid: String, url: String |
| `FaceAttachment` | IM / Socket Payload | faceReceiveInfos: List<FaceReceiveInfo>, uid: long |
| `GameFullBannerAttachment` | IM / Socket Payload | avatar: String, bgVggUrl: String, count: int, erbanNo: Long, gameConfigId: int |
| `GiftAttachment` | Gift / Barrage Broadcast | giftReceiveInfo: GiftReceiveInfo |
| `IMCustomAttachment` | IM / Socket Payload | CUSTOM_HTML_FIRST: int, CUSTOM_HTML_SECOND_PUB_OFF: int, CUSTOM_HTML_SECOND_PUB_ON: int, CUSTOM_MSG_COUPLE_UP_MICRO_FIRST: int, CUSTOM_MSG_COUPLE_UP_MICRO_SECOND: int |
| `ImageAttachment` | IM / Socket Payload | image: String, uid: long |
| `LetterAttachment` | IM / Socket Payload | awards: List<LetterRewardInfo>, content: String, letterType: int, name: String, preface: String |
| `LotteryBoxAttachment` | IM / Socket Payload | count: int, giftName: String, goldPrice: int, isFull: boolean, nick: String |
| `LuckyGiftAttachment` | Gift / Barrage Broadcast | MIN_PROPORTION: int, avatar: String, gear: Integer, giftAnim: GiftAnim, giftName: String |
| `MicInListAttachment` | Mic Seat Queue & Lock/Mute | params: String |
| `NewUserWelfareAttachment` | IM / Socket Payload | giftCarName: String, isGet: boolean, message: String |
| `NoticeAttachment` | IM / Socket Payload | desc: String, picUrl: String, skipType: int, title: String, webUrl: String |
| `OpenRoomNotiAttachment` | Room Join / Exit / Settings | avatar: String, nick: String, roomType: int, uid: long |
| `RedPacketAttachment` | Bomb / RedPacket / LuckyBox | redPacketInfo: RedPacketInfoV2 |
| `RoomCoupleUpMicroAttachment` | Mic Seat Queue & Lock/Mute | ownerNick: String, ownerUid: String, targetNick: String, targetNicks: List<String>, targetUid: String |
| `RoomHtmlTextAttachment` | Room Join / Exit / Settings | html: String |
| `RoomMatchAttachment` | Room Join / Exit / Settings | isShowd: boolean, nick: String, uid: long |
| `RoomMessageRetractAttachment` | Room Join / Exit / Settings | messageId: String |
| `RoomMicListStateUpdateAttachment` | Mic Seat Queue & Lock/Mute | data: Json |
| `RoomModeBirthdayAwardAttachment` | Room Join / Exit / Settings | roomModelBirthdayAwardInfo: RoomModelBirthdayAwardInfo |
| `RoomModeDateUpdateCpAttachment` | Room Join / Exit / Settings | cpInfo: RoomCpInfo |
| `RoomMovieAttachment` | Room Join / Exit / Settings | roomMovieInfo: RoomMovieInfo |
| `RoomRuleAttachment` | Room Join / Exit / Settings | rule: String |
| `RoomTipAttachment` | Room Join / Exit / Settings | nick: String, targetNick: String, targetUid: long, uid: long |
| `RoomTurntableAttachment` | Room Join / Exit / Settings | turntableDetails: TurntableDetails |
| `ShareFansAttachment` | IM / Socket Payload | avatar: String, nick: String, roomId: long, roomTitle: String, roomUid: long |
| `TipMsgGoAttentionAttachment` | IM / Socket Payload | isAttention: boolean, stayTime: int, uid: long |
| `LotteryAttachment` | IM / Socket Payload | - |
| `NimGiftAttachment` | Gift / Barrage Broadcast | charmLevel: int, experLevel: int, giftRecieveInfo: GiftReceiveInfo, uid: String |
| `RoomToastAttachment` | Room Join / Exit / Settings | content: String |
| `SysMsgNewFansAttachment` | IM / Socket Payload | avatar: String, nick: String, uid: long |
| `ReUsedWebSocketManager$enterWithOpenChatRoom$1` | Room Join / Exit / Settings | - |
| `ReUsedWebSocketManager$imLogin$imProCallBack$1` | IM / Socket Payload | - |
| `ReUsedWebSocketManager$initIm$1` | IM / Socket Payload | - |
| `ReUsedWebSocketManager$initIm$2` | IM / Socket Payload | - |
| `ReUsedWebSocketManager$onImLoginRenewEnterRoom$renewEnterRoomCallback$1` | Room Join / Exit / Settings | - |
| `ReUsedWebSocketManager` | IM / Socket Payload | IM_STATE_LOGGING: int, IM_STATE_LOGIN_NOT: int, IM_STATE_LOGIN_SUCCESS: int, TAG: String, INSTANCE: ReUsedWebSocketManager |
| `WebSocketManager` | IM / Socket Payload | lock: Object, mIMCallBack: IMCallBack, socketActionHandler: Handler, INSTANCE: WebSocketManager, TAG: String |

### جداول أكواد الرسائل (`switch` Cases المستعادة من `dexlib2` / الكود)
| الموزّع (`Dispatcher`) | أرقام الحالات (`case`) | المعالجات أو مفاتيح JSON |
| --- | --- | --- |
| `j.getSize()` | `0, 1, 2, 3, 4, 5, 6` | - |
| `a.l()` | `-1886648615, -54942926, 948344062, 1019184907` | - |
| `a_f_a.get()` | `0, 1, 2, 3, 4, 5, 6` | - |
| `x.j()` | `4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 2097152, 16908354, 16908382, 16908342, 16908343, 16908344` | - |
| `CocosResManager.E()` | `0, 1, 2, 3, 4, 5, 6, 7` | - |
| `OkHttpManager.dealErrorMsg()` | `502, 503, 504` | - |
| `SplashComponent.getLanguage()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9` | - |
| `SplashComponent.getLanguageValue()` | `3121, 3241, 3246, 3259, 3365, 3588, 3700, 3710, 3715, 3763, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9` | - |
| `IMNetEaseManager.dealChatMessage()` | `100022, 100023, 100024, 100025, 100026, 100027, 100028, 100029, 200030, 200031, 200033, 200034, 200035, 200036` | ChatRoomMessage.setRoute, ChatRoomMessage.setRoomId, ChatRoomMessage.setId, ChatRoomMessage.setMessageId, IMNetEaseManager.noticeRoomRocketReward, IMNetEaseManager.noticeRoomRocketBlowUp, IMNetEaseManager.parseLuckyBagCreate, IMNetEaseManager.noticeGoldRain |
| `SimulatorCheckUtil.getSimulatorEnvCrashReportValue()` | `-2069639384, -1427573947, -734035254, 3363152, 57746818, 99040292, 881365957, 1883316676, 0, 1, 2, 3, 4, 5, 6, 7` | - |
| `f_a.d()` | `3585, 3586, 3587, 3588` | - |
| `l.e()` | `-1801122596, -1450694211, -1123215065, -594356707, -573310373` | - |
| `a.j()` | `900, 901, 902, 903, 904, 905` | - |
| `a.k()` | `900, 901, 902, 903, 904, 905` | - |
| `a.q()` | `900, 901, 902, 903, 904, 905, 906` | - |
| `a.r()` | `900, 901, 902, 903, 904, 905, 906` | - |
| `a.s()` | `900, 901, 902, 903, 904, 905, 906` | - |
| `a.toString()` | `900, 901, 902, 903, 904, 905` | - |
| `c.a()` | `-1249320806, -1249320805, -1249320804, -1225497657, -1225497656, -1225497655, -1001078227, -987906986, -987906985, -908189618, -908189617, 92909918, 803192288, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10` | - |
| `e.M()` | `303, 304, 305, 306, 307, 308, 309, 310, 311, 312, 313, 314, 315, 316` | - |
| `e.N()` | `600, 601, 602` | - |
| `e.O()` | `606, 607, 608, 609, 610, 611, 612` | - |
| `f.a()` | `0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17` | - |
| `d.c()` | `-1354466595, -1263948740, -1197605014, -1102672091, -749065269, 1312628413, 0, 1, 2, 3, 4, 5` | - |
| `j.c()` | `1, 2, 3, 4, 5, 6, 7` | - |
| `r.a()` | `1, 2, 3, 4, 5, 6` | - |
| `t_a.a()` | `-1310311125, -1249320806, -1249320805, -1249320804, -1225497657, -1225497656, -1225497655, -1001078227, -987906986, -987906985, -908189618, -908189617, -880905839, -4379043, 92909918, 97692013, 579057826, 803192288, 1167159411, 1941332754, 0, 1, 2, 3` | - |
| `t_b.a()` | `-1310311125, -1249320806, -1249320805, -1249320804, -1225497657, -1225497656, -1225497655, -1001078227, -987906986, -987906985, -908189618, -908189617, 92909918, 579057826, 803192288, 1941332754, 0, 1, 2, 3, 4, 5, 6, 7` | - |
| `t_c.a()` | `-2033446275, -1532277420, -1529145600, -1498310144, -1030753096, -762370135, -232872051, 1138491429, 1539234834, 1583722451, 1639368448, 1900899336, 2109694967, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10` | - |
| `a.b()` | `1, 2, 3, 4, 5, 6, 7` | - |

---

## 4. نماذج البيانات وجداول قاعدة البيانات المستنتجة (DTOs & DB Schema — 324)
> كل نموذج هنا يمثل عقد JSON متوقع بين التطبيق والخادم الخلفي وجدولاً مكافئاً في قاعدة البيانات.

### `BlackListInfo` (8) User Profile, Badges, Levels & Social)
- `endRow`: `int`
- `firstPage`: `int`
- `hasNextPage`: `boolean`
- `hasPreviousPage`: `boolean`
- `isFirstPage`: `boolean`
- `isLastPage`: `boolean`
- `lastPage`: `int`
- `list`: `List<ListBean>`
- `navigateFirstPage`: `int`
- `navigateLastPage`: `int`
- `navigatePages`: `int`
- `navigatepageNums`: `List<Integer>`
- `nextPage`: `int`
- `pageNum`: `int`
- `pageSize`: `int`
- `pages`: `int`
- `prePage`: `int`
- `size`: `int`
- `startRow`: `int`
- `total`: `int`
- `avatar`: `String`
- `blackId`: `int`
- `blacklistUid`: `int`
- `createTime`: `long`

### `DressUpInfo` (7) Store (Frames, Entrances & Themes))
- `allowPurse`: `boolean`
- `backgroundPicUrl`: `String`
- `bubbleId`: `int`
- `bubbleName`: `String`
- `carCustomize`: `List<SVGADynamicEntityInfo>`
- `carId`: `int`
- `carName`: `String`
- `color`: `String`
- `createTime`: `long`
- `daysRemaining`: `String`
- `effectiveTime`: `String`
- `entryEffectId`: `int`
- `entryEffectName`: `String`
- `floatScreenId`: `int`
- `floatScreenName`: `String`
- `goldPrice`: `int`
- `hasVapPic`: `boolean`
- `hasVggPic`: `boolean`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearId`: `int`
- `headwearName`: `String`
- `homeDecorationId`: `int`
- `homeDecorationName`: `String`
- `infoCardId`: `int`

### `GiftAttachment` (6) Gifts, Backpack & SVGA (JSONObject Recovered))
- `uid`: `JsonKey`
- `giftId`: `JsonKey`
- `avatar`: `JsonKey`
- `nick`: `JsonKey`
- `targetUid`: `JsonKey`
- `giftNum`: `JsonKey`
- `targetNick`: `JsonKey`
- `targetAvatar`: `JsonKey`
- `giftSendTime`: `JsonKey`
- `roomId`: `JsonKey`
- `userNo`: `JsonKey`
- `comboId`: `JsonKey`
- `comboCount`: `JsonKey`
- `comboFrequencyCount`: `JsonKey`
- `experLevel`: `JsonKey`
- `roomType`: `JsonKey`
- `giftInfo`: `JsonKey`
- `targetUids`: `JsonKey`
- `headwearVggUrl`: `JsonKey`
- `headwearName`: `JsonKey`
- `headwearUrl`: `JsonKey`
- `isRelatedToMe`: `JsonKey`
- `useGiftPurseGold`: `JsonKey`
- `isWholeRoom`: `JsonKey`

### `GiftBroadcastInfo` (6) Gifts, Backpack & SVGA)
- `gameIcon`: `String`
- `gameId`: `int`
- `gameName`: `String`
- `gear`: `int`
- `giftId`: `int`
- `giftName`: `List<String>`
- `giftNum`: `int`
- `goldNum`: `int`
- `id`: `long`
- `original`: `int`
- `outputGold`: `int`
- `picUrl`: `String`
- `proportion`: `int`
- `receiveCountry`: `String`
- `receiveHeadwearCustomize`: `List<SVGADynamicEntityInfo>`
- `receiveHeadwearUrl`: `String`
- `receiveHeadwearVggUrl`: `String`
- `receivedAvatar`: `String`
- `receivedNick`: `String`
- `receivedNo`: `long`
- `receivedUid`: `long`
- `roomType`: `int`
- `roomUid`: `long`
- `sendAvatar`: `String`

### `GiftInfo` (6) Gifts, Backpack & SVGA)
- `celebrityErbanNo`: `long`
- `celebrityUid`: `long`
- `displayable`: `boolean`
- `gifFile`: `String`
- `gifUrl`: `String`
- `giftCustomName`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `giftUrl`: `String`
- `goldPrice`: `int`
- `hasEffect`: `boolean`
- `hasGifPic`: `boolean`
- `hasLatest`: `boolean`
- `hasTimeLimit`: `boolean`
- `hasVapPic`: `boolean`
- `hasVggPic`: `boolean`
- `isLuckyGift`: `boolean`
- `isNobleGift`: `boolean`
- `isVoice`: `boolean`
- `luckyGiftTips`: `String`
- `picUrl`: `String`
- `seqNo`: `int`

### `GiftReceiveInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `bigGift`: `int`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboId`: `long`
- `giftId`: `int`
- `giftInfo`: `GiftInfo`
- `giftNum`: `int`
- `giftSendTime`: `long`
- `headwearName`: `String`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `isRelatedToMe`: `boolean`
- `isWholeMic`: `boolean`
- `isWholeRoom`: `boolean`
- `nick`: `String`
- `personCount`: `int`
- `roomId`: `String`
- `roomIdList`: `List<Integer>`
- `roomType`: `int`
- `targetAvatar`: `String`
- `targetNick`: `String`
- `targetUid`: `long`
- `targetUids`: `List<Long>`

### `RankItemInfo` (11) Rankings, Events & H5 Pages)
- `age`: `int`
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `countryIcon`: `String`
- `distance`: `double`
- `erbanNo`: `long`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gameDrawable`: `int`
- `gameType`: `int`
- `gender`: `int`
- `hasPrettyErbanNo`: `boolean`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `hideNo`: `boolean`
- `itemType`: `int`
- `livingRoomType`: `int`
- `medalList`: `List<String>`
- `nick`: `String`
- `noLevel`: `int`
- `recordTime`: `long`
- `roomOpenFlag`: `boolean`

### `RoomEvent` (11) Rankings, Events & H5 Pages)
- `account`: `String`
- `audioMicroVolumeExceptionUid`: `String`
- `barrageMsg`: `String`
- `blockInfo`: `BlockInfo`
- `chatRoomMember`: `IMChatRoomMember`
- `clientType`: `String`
- `code`: `int`
- `feeRoomReceiveSum`: `int`
- `freeMicroState`: `boolean`
- `fullScreenText`: `String`
- `giftId`: `int`
- `homeRoom`: `HomeRoom`
- `isBanSendMsg`: `boolean`
- `isLianMicroAgree`: `boolean`
- `isMovieRestartPlay`: `boolean`
- `isSwitchMicroPos`: `boolean`
- `json`: `String`
- `luckyBagInfo`: `LuckyBagInfo`
- `luckyPoundBannerInfo`: `LuckyPoundBannerInfo`
- `mChatRoomMessage`: `ChatRoomMessage`
- `messageId`: `String`
- `micPositionList`: `List<RtcVolumeInfo>`
- `micType`: `int`
- `movieSeekProcess`: `float`

### `a` (11) Rankings, Events & H5 Pages (JSONObject Recovered))
- `name`: `JsonKey`
- `value`: `JsonKey`
- `path_type`: `JsonKey`
- `path`: `JsonKey`
- `is_deprecated_event`: `JsonKey`
- `deprecated_param`: `JsonKey`
- `restrictive_param`: `JsonKey`
- `process_event_name`: `JsonKey`
- `view`: `JsonKey`
- `screenname`: `JsonKey`
- `is_interacted`: `JsonKey`
- `childviews`: `JsonKey`
- `text`: `JsonKey`
- `hint`: `JsonKey`
- `classname`: `JsonKey`
- `inputtype`: `JsonKey`
- `rulesForLanguage`: `JsonKey`
- `rules`: `JsonKey`
- `rulesForEvent`: `JsonKey`
- `positiveRules`: `JsonKey`
- `textTypeInfo`: `JsonKey`
- `timestamp`: `JsonKey`
- `error_message`: `JsonKey`

### `RoomRankInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `itemType`: `int`
- `nick`: `String`
- `topList`: `List<RoomRankInfo>`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`
- `vipGrade`: `int`
- `goldSum`: `int`
- `sumGold`: `int`

### `d` (General / Other (JSONObject Recovered))
- `alg`: `JsonKey`
- `typ`: `JsonKey`
- `kid`: `JsonKey`
- `top`: `JsonKey`
- `left`: `JsonKey`
- `width`: `JsonKey`
- `height`: `JsonKey`
- `scrollx`: `JsonKey`
- `scrolly`: `JsonKey`
- `visibility`: `JsonKey`
- `classname`: `JsonKey`
- `classtypebitmask`: `JsonKey`
- `id`: `JsonKey`
- `text`: `JsonKey`
- `is_user_input`: `JsonKey`
- `hint`: `JsonKey`
- `tag`: `JsonKey`
- `description`: `JsonKey`
- `dimension`: `JsonKey`

### `LuckyPoundBannerInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `giftName`: `String`
- `grade`: `String`
- `nick`: `String`
- `roomId`: `long`
- `roomType`: `int`
- `roomUid`: `long`
- `showEgg`: `boolean`
- `time`: `int`
- `timestamp`: `long`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `url`: `String`
- `rocketWater`: `String`
- `rocketTime`: `String`
- `rocketGrade`: `String`
- `blastGrade`: `String`

### `RankingItemInfo` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `charmLevel`: `int`
- `charmLevelPic`: `String`
- `ctrbUid`: `long`
- `diamondSum`: `String`
- `experLevel`: `int`
- `experLevelPic`: `String`
- `gender`: `int`
- `goldSum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearVggUrl`: `String`
- `headwear_url`: `String`
- `nick`: `String`
- `rankingAvatarId`: `int`
- `sumGold`: `long`
- `videoRoomExperLevel`: `int`
- `videoRoomExperLevelPic`: `String`
- `vipGrade`: `int`

### `ComboGiftVoInfo` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `comboCount`: `long`
- `comboFrequencyCount`: `long`
- `comboId`: `String`
- `content`: `String`
- `currentNum`: `int`
- `giftAnim`: `GiftAnim`
- `giftId`: `long`
- `giftSendTime`: `long`
- `giftUrl`: `String`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `ignoreComboCount`: `int`
- `isApiRequest`: `boolean`
- `nick`: `String`
- `startTime`: `long`
- `uid`: `long`

### `GameFullBannerAttachment` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `bgVggUrl`: `String`
- `count`: `int`
- `erbanNo`: `Long`
- `gameConfigId`: `int`
- `gameType`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `isFull`: `boolean`
- `nick`: `String`
- `picUrl`: `String`
- `rewardType`: `int`
- `totalGold`: `int`
- `uid`: `long`

### `LuckyBagInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `bagNum`: `int`
- `bagStatus`: `int`
- `bagType`: `String`
- `gold`: `int`
- `grabBagNum`: `int`
- `hadGrab`: `boolean`
- `itemType`: `int`
- `luckyBagsId`: `long`
- `nick`: `String`
- `recordTime`: `long`
- `remainSecond`: `int`
- `roomType`: `int`
- `roomUid`: `long`
- `totalGold`: `long`
- `uid`: `long`
- `vipGrade`: `int`

### `LuckyGiftAttachment` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `gear`: `Integer`
- `giftAnim`: `GiftAnim`
- `giftName`: `String`
- `giftPicUrl`: `String`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `nick`: `String`
- `outputGold`: `double`
- `playSoundEffect`: `Boolean`
- `proportion`: `double`
- `roomType`: `int`
- `roomUid`: `long`
- `showRebateInfo`: `Boolean`
- `uid`: `long`

### `RoomLevelInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `currentExp`: `int`
- `erbanNo`: `long`
- `hasPrettyErbanNo`: `boolean`
- `managers`: `List<RoomLevelManagerInfo>`
- `noLevel`: `int`
- `rankVoList`: `List<RoomLevelContributionItemInfo>`
- `roomDesc`: `String`
- `roomLv`: `int`
- `roomLvIcon`: `String`
- `roomNotice`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `title`: `String`
- `totalExp`: `int`
- `vipGrade`: `int`

### `RoomTurntableAttachment` (7) Store (Frames, Entrances & Themes) (JSONObject Recovered))
- `initiatorUid`: `JsonKey`
- `run`: `JsonKey`
- `avatar`: `JsonKey`
- `people`: `JsonKey`
- `pond`: `JsonKey`
- `totalPeople`: `JsonKey`
- `gold`: `JsonKey`
- `participate`: `JsonKey`
- `uid`: `JsonKey`
- `roomUid`: `JsonKey`
- `headwearUrl`: `JsonKey`
- `headwearVggUrl`: `JsonKey`
- `headwearCustomize`: `JsonKey`
- `bgVggUrl`: `JsonKey`
- `isActive`: `JsonKey`
- `nick`: `JsonKey`

### `VideoRoomTagInfo` (10) Family, Club & Moments (Dynamic))
- `children`: `String`
- `createTime`: `long`
- `defPic`: `String`
- `description`: `String`
- `id`: `int`
- `isHot`: `int`
- `istop`: `boolean`
- `name`: `String`
- `optPic`: `String`
- `pict`: `String`
- `seq`: `int`
- `status`: `boolean`
- `subRoomTags`: `List<VideoRoomTagInfo>`
- `tmpint`: `int`
- `tmpstr`: `String`
- `type`: `int`

### `AsyncTaskScanMusicFile` (11) Rankings, Events & H5 Pages)
- `AUDIO_SUFFIX_MP3`: `String`
- `audioUri`: `Uri`
- `countDowns`: `Set<CountDownLatch>`
- `donwloadPaths`: `List<String>`
- `lastScannedSongs`: `List<LocalMusicInfo>`
- `localSongs`: `List<LocalMusicInfo>`
- `mCallback`: `ScanMediaCallback`
- `minAudioDuration`: `int`
- `minPercentInterval`: `float`
- `percent`: `float`
- `previousNotifyPercent`: `float`
- `projections`: `String[]`
- `message`: `String`
- `total`: `int`
- `countDownLatch`: `CountDownLatch`

### `AudioPkInfoDTO` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `giftUrl`: `String`
- `goldReward`: `double`
- `guildGroup`: `String`
- `guildId`: `String`
- `guildName`: `String`
- `guildUrl`: `String`
- `initiatorUid`: `long`
- `integral`: `int`
- `nick`: `String`
- `result`: `int`
- `rewardList`: `List<AudioPkTopInfo>`
- `roomId`: `int`
- `userNo`: `String`
- `value`: `double`

### `CommonParamUtil` (General / Other (JSONObject Recovered))
- `os`: `JsonKey`
- `osVersion`: `JsonKey`
- `app`: `JsonKey`
- `ispType`: `JsonKey`
- `netType`: `JsonKey`
- `model`: `JsonKey`
- `appVersion`: `JsonKey`
- `appCode`: `JsonKey`
- `language`: `JsonKey`
- `deviceId`: `JsonKey`
- `isSimulator`: `JsonKey`
- `simulatorName`: `JsonKey`
- `systemLanguage`: `JsonKey`
- `channel`: `JsonKey`
- `simCountry`: `JsonKey`

### `MedalInfo` (8) User Profile, Badges, Levels & Social)
- `details`: `String`
- `effectiveTime`: `String`
- `getTime`: `long`
- `grade`: `int`
- `have`: `boolean`
- `id`: `int`
- `isVipPit`: `boolean`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `pit`: `int`
- `state`: `boolean`
- `type`: `int`
- `url`: `String`
- `urlMin`: `String`
- `vggUrl`: `String`

### `Missions` (11) Rankings, Events & H5 Pages)
- `beginnerMissions`: `List<BeginnerMissions>`
- `checkInMissions`: `List<CheckInMissions>`
- `continuousMissions`: `List<ContinuousMissions>`
- `dailyMissions`: `List<DailyMissions>`
- `mcoinNum`: `int`
- `completeDate`: `String`
- `freebiesId`: `int`
- `freebiesType`: `int`
- `mcoinAmount`: `int`
- `missionId`: `int`
- `missionName`: `String`
- `missionStatus`: `int`
- `needDays`: `int`
- `picUrl`: `String`
- `scheme`: `String`

### `AudioPKPanelInfoAttachment` (2) Voice/Audio Room, Mic & PK)
- `countdown`: `long`
- `end`: `long`
- `giftUrl`: `String`
- `guildRank`: `int`
- `inviteMode (invite)`: `boolean`
- `join`: `int`
- `pkId`: `int`
- `preTime`: `long`
- `rank`: `int`
- `rewardList`: `List<AudioPkTopInfo>`
- `start`: `long`
- `toUserInfo (infoB)`: `AudioPkInfoDTO`
- `userInfo (infoA)`: `AudioPkInfoDTO`
- `winRate`: `double`

### `AttentionInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `valid`: `boolean`

### `BurstGiftAttachment` (6) Gifts, Backpack & SVGA)
- `avatar`: `String`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `nick`: `String`
- `picUrl`: `String`
- `sendAvatar`: `String`
- `sendNick`: `String`
- `sendUid`: `long`
- `uid`: `long`
- `vggUrl`: `String`

### `FriendInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `fansNum`: `long`
- `gender`: `int`
- `inRoom`: `boolean`
- `nick`: `String`
- `operatorStatus`: `int`
- `title`: `String`
- `type`: `int`
- `uid`: `long`
- `uidList`: `List<Long>`
- `userInRoom`: `RoomInfo`
- `valid`: `boolean`

### `RoomLevelManagerInfo` (8) User Profile, Badges, Levels & Social)
- `account`: `long`
- `age`: `int`
- `avatar`: `String`
- `charm_level_pic`: `String`
- `countryFlag`: `String`
- `gender`: `int`
- `headwear_customize`: `List<SVGADynamicEntityInfo>`
- `headwear_url`: `String`
- `headwear_vgg_url`: `String`
- `nick`: `String`
- `video_room_exper_level_pic`: `String`
- `vip`: `VipDetailInfo`

### `CoupleInfo` (8) User Profile, Badges, Levels & Social)
- `gender1`: `int`
- `gender2`: `int`
- `head1`: `String`
- `head2`: `String`
- `isTop`: `boolean`
- `nick1`: `String`
- `nick2`: `String`
- `rank`: `int`
- `sweet`: `String`
- `uid1`: `long`
- `uid2`: `long`

### `GameNotifyBannerBean` (11) Rankings, Events & H5 Pages)
- `avatar`: `String`
- `bgVggUrl`: `String`
- `gameConfigId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `headwearCustomize`: `List<SVGADynamicEntityInfo>`
- `headwearUrl`: `String`
- `headwearVggUrl`: `String`
- `nick`: `String`
- `rewardType`: `int`
- `totalGold`: `int`

### `LuckyPoundConfigure` (5) Bombs, LuckyBoxes & Games)
- `grade1`: `int`
- `grade10`: `int`
- `grade2`: `int`
- `grade3`: `int`
- `grade4`: `int`
- `grade5`: `int`
- `grade6`: `int`
- `grade7`: `int`
- `grade8`: `int`
- `grade9`: `int`
- `show`: `int`

### `ActionDialogInfo` (1) Auth, Account & Security)
- `actAlertVersion`: `String`
- `actId`: `int`
- `actName`: `String`
- `alertWin`: `boolean`
- `alertWinLoc`: `String`
- `alertWinPic`: `String`
- `skipType`: `int`
- `skipUrl`: `String`
- `isContainsWebCDN`: `boolean`
- `withoutDomainUrl`: `String`

### `AttentionNormalInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `gender`: `int`
- `isFollow`: `boolean`
- `nick`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `uid`: `long`
- `vggUrl`: `String`
- `vipGrade`: `int`

### `FriendNormalInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `gender`: `int`
- `isFollow`: `boolean`
- `nick`: `String`
- `roomType`: `int`
- `roomUid`: `long`
- `uid`: `long`
- `vggUrl`: `String`
- `vipGrade`: `int`

### `MedalWallInfo` (8) User Profile, Badges, Levels & Social)
- `details`: `String`
- `grade`: `int`
- `have`: `boolean`
- `id`: `int`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `time`: `long`
- `type`: `int`
- `url`: `String`
- `vggUrl`: `String`

### `ChargeItemInfo` (9) Wallet, Recharge & Agency)
- `channel`: `int`
- `chargeProdId`: `String`
- `giftGoldNum`: `int`
- `isSelected`: `boolean`
- `money`: `double`
- `prodDesc`: `String`
- `prodName`: `String`
- `prodNameNew`: `String`
- `specialDesc`: `String`

### `EggGiftInfo` (5) Bombs, LuckyBoxes & Games)
- `createTime`: `long`
- `giftId`: `int`
- `giftName`: `String`
- `giftNum`: `int`
- `giftType`: `int`
- `goldCost`: `int`
- `goldPrice`: `int`
- `picUrl`: `String`
- `vggUrl`: `String`

### `MicroApplyInfo` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `experLevel`: `int`
- `gender`: `int`
- `hasOperator`: `boolean`
- `nick`: `String`
- `score`: `int`
- `type`: `int`
- `uid`: `long`
- `vipGrade`: `int`

### `UserExperInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `exp`: `long`
- `leftGoldNum`: `long`
- `levelName`: `String`
- `levelPercent`: `double`
- `levelPic`: `String`
- `levelSeq`: `int`
- `maxLevel`: `boolean`
- `uid`: `long`

### `VipDetailInfo` (4) VIP & Noble System)
- `hasAntiKick`: `boolean`
- `hasAntiMute`: `boolean`
- `hasEntranceEffect`: `boolean`
- `hasVipGift`: `boolean`
- `hasVipSeat`: `boolean`
- `vggUrl`: `String`
- `vipGrade`: `int`
- `vipName`: `String`
- `vipPic`: `String`

### `g` (General / Other (JSONObject Recovered))
- `alpha`: `JsonKey`
- `layout`: `JsonKey`
- `width`: `JsonKey`
- `height`: `JsonKey`
- `transform`: `JsonKey`
- `tx`: `JsonKey`
- `ty`: `JsonKey`
- `clipPath`: `JsonKey`
- `shapes`: `JsonKey`

### `AudioPkRankInfo` (2) Voice/Audio Room, Mic & PK)
- `countdown`: `long`
- `inMatching (flag)`: `Boolean`
- `inPk (flagTwo)`: `Boolean`
- `now`: `long`
- `rankList`: `List<AudioPkRankItemBean>`
- `self`: `AudioPkRankItemBean`
- `title`: `String`
- `lastTitle`: `String`

### `BannerInfo` (11) Rankings, Events & H5 Pages)
- `active`: `boolean`
- `bannerCustomize`: `List<SVGADynamicEntityInfo>`
- `bannerId`: `int`
- `bannerName`: `String`
- `bannerPic`: `String`
- `skipType`: `int`
- `skipUri`: `String`
- `vggUrl`: `String`

### `FirstChargeInfo` (9) Wallet, Recharge & Agency)
- `awards`: `List<FirstChargeRewardInfo>`
- `chargeProdId`: `String`
- `completed`: `boolean`
- `desc`: `String`
- `gear`: `int`
- `price`: `String`
- `received`: `boolean`
- `showUp`: `boolean`

### `LuckyBagRecordInfo` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `bagNum`: `int`
- `grabBagNum`: `int`
- `nick`: `String`
- `records`: `List<LuckyBagInfo>`
- `totalGold`: `int`
- `uid`: `long`
- `vipGrade`: `int`

### `RoomLuckyTips` (5) Bombs, LuckyBoxes & Games)
- `avatar`: `String`
- `golds`: `long`
- `html`: `String`
- `msg`: `String`
- `nick`: `String`
- `notShowUids`: `List<Long>`
- `roomId`: `long`
- `roomUserNick`: `String`

### `UserExperienceUpdateInfo` (8) User Profile, Badges, Levels & Social)
- `charmLevelPic`: `String`
- `charmLevelSeq`: `int`
- `experienceLevelPic`: `String`
- `experienceLevelSeq`: `int`
- `msg`: `String`
- `uid`: `int`
- `videoRoomLevelPic`: `String`
- `videoRoomLevelSeq`: `int`

### `WalletInfo` (9) Wallet, Recharge & Agency)
- `amount`: `int`
- `depositNum`: `int`
- `diamondNum`: `double`
- `goldNum`: `double`
- `isFirstCharge`: `boolean`
- `isFirstChargeMonthly`: `boolean`
- `redbeanNum`: `double`
- `uid`: `long`

### `b` (General / Other (JSONObject Recovered))
- `v4_ips`: `JsonKey`
- `v6_ips`: `JsonKey`
- `request_name`: `JsonKey`
- `ttl`: `JsonKey`
- `client_ip`: `JsonKey`
- `expired_time`: `JsonKey`
- `text`: `JsonKey`
- `classname`: `JsonKey`

### `AnchorMissionInfo` (3) Live Rooms & Moderation)
- `hasNextMission`: `boolean`
- `missionId`: `int`
- `nextDiamondNum`: `long`
- `nextLiveTime`: `long`
- `nextMissionId`: `int`
- `roomAvatarIcon`: `String`
- `starIcon`: `String`

### `AudioPKInviteAttachment` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `countdown`: `long`
- `guildName`: `String`
- `inviteUid`: `String`
- `roomId`: `int`
- `uid`: `long`
- `userNo`: `String`

### `FansInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `isMyFriend`: `boolean`
- `isSelect`: `boolean`
- `nick`: `String`
- `uid`: `long`
- `valid`: `boolean`

### `FirstChargeRewardInfo` (9) Wallet, Recharge & Agency)
- `count`: `int`
- `giftId`: `int`
- `name`: `String`
- `picUrl`: `String`
- `type`: `String`
- `vapUrl`: `String`
- `vggUrl`: `String`

### `GiftWallInfo` (6) Gifts, Backpack & SVGA)
- `giftId`: `int`
- `giftName`: `String`
- `hide`: `int`
- `itemType`: `int`
- `picUrl`: `String`
- `receiveCount (reciveCount)`: `int`
- `uid`: `long`

### `MedalDetailInfo` (8) User Profile, Badges, Levels & Social)
- `detail`: `String`
- `grade`: `int`
- `medalCustomize`: `List<SVGADynamicEntityInfo>`
- `name`: `String`
- `time`: `long`
- `url`: `String`
- `vggUrl`: `String`

### `c` (11) Rankings, Events & H5 Pages (JSONObject Recovered))
- `is_interacted`: `JsonKey`
- `childviews`: `JsonKey`
- `classname`: `JsonKey`
- `classtypebitmask`: `JsonKey`
- `text`: `JsonKey`
- `hint`: `JsonKey`
- `inputtype`: `JsonKey`

### `GiftWallNewInfo` (6) Gifts, Backpack & SVGA)
- `giftId`: `int`
- `giftName`: `String`
- `hide`: `int`
- `picUrl`: `String`
- `receiveCount (reciveCount)`: `int`
- `uid`: `long`

### `LotteryBoxAttachment` (5) Bombs, LuckyBoxes & Games)
- `count`: `int`
- `giftName`: `String`
- `goldPrice`: `int`
- `isFull`: `boolean`
- `nick`: `String`
- `uid`: `long`

### `MicMemberInfo` (2) Voice/Audio Room, Mic & PK)
- `avatar`: `String`
- `isRoomOwner`: `boolean`
- `isSelect`: `boolean`
- `micPosition`: `int`
- `nick`: `String`
- `uid`: `long`

### `OkHttpManager` (General / Other (JSONObject Recovered))
- `code`: `JsonKey`
- `errno`: `JsonKey`
- `errmsg`: `JsonKey`
- `message`: `JsonKey`
- `errNo`: `JsonKey`
- `data`: `JsonKey`

### `RoomCoupleUpMicroAttachment` (2) Voice/Audio Room, Mic & PK)
- `ownerNick`: `String`
- `ownerUid`: `String`
- `targetNick`: `String`
- `targetNicks`: `List<String>`
- `targetUid`: `String`
- `targetUids`: `List<String>`

### `RoomLevelContributionItemInfo` (8) User Profile, Badges, Levels & Social)
- `avatar`: `String`
- `erbanNo`: `long`
- `gender`: `int`
- `nick`: `String`
- `totalNum`: `long`
- `uid`: `long`

### `RoomLevelRewardInfo` (8) User Profile, Badges, Levels & Social)
- `nextLv`: `int`
- `num`: `int`
- `roomLv`: `int`
- `roomOwnerRewards`: `List<RoomLevelRewardItemInfo>`
- `roomRewards`: `List<RoomLevelRewardItemInfo>`
- `supportRewards`: `List<RoomLevelRewardItemInfo>`

---

## 5. خريطة صفحات H5 وجسر JavaScript (`WebView` + `@JavascriptInterface`)
> **لماذا لا توجد ملفات XML لصفحات VIP/المستويات/الفعاليات؟** لأن التطبيق يعرضها كصفحات ويب H5 عبر `WebView` تتخاطب مع التطبيق عبر دوال `@JavascriptInterface` أدناه. لإعادة بنائها 100%: حوّل كل رابط H5 إلى شاشة Native تستقبل نفس الـ DTOs أو أنشئ صفحة HTML محلية في `assets/h5/` تنادي نفس دوال الجسر.

- **شاشات WebView المكتشفة (45)**: `CocosWebViewGameDialog$Companion$startGame$1`, `CocosWebViewGameDialog$Companion$startGame$2`, `CocosWebViewGameDialog$initWebView$1`, `CocosWebViewGameDialog`, `RoomGameFuncDialog`, `RoomGameLevelDialog`, `AudioRoomDetailFragment`, `BaseRoomDetailFragment`, `LivePreviewFragment`, `PersonalChatFragment`, `RoomBannerDialog`, `UserInfoDialog`, `VideoRoomOnlineDialog`, `AudioPkCreatePkDialogFragment`, `RoomLevelContributionRankDialog`, `RoomLevelTaskDialog`, `OpenLiveVerifyDialog`, `RoomModelRuleDialog`, `SendGiftActivity`, `LackOfCandyDialog`
- **ملفات HTML المحلية داخل `assets/` (0)**: _None (تُحمَّل صفحات H5 عن بُعد من خادم التطبيق)_
- **روابط ومسارات H5 المكتشفة (57)**:
- `https://res.kiyolive.com/front/share/share.html?uid=`
- `about:blank`
- `https://res.kiyolive.com/build/index.html#/rankRewardNew`
- `https://res.kiyolive.com/front/AnchorAuthentication/gonghuiSecondary.html?secondary=true`
- `https://res.kiyolive.com/front/AnchorAuthentication/index.html`
- `https://res.kiyolive.com/front/medalRule/index.html`
- `https://res.kiyolive.com/front/slyder/index.html`
- `https://res.kiyolive.com/front/luckFruit/index.html`
- `https://res.kiyolive.com/front/luckWheel/index.html`
- `https://res.kiyolive.com/front/roulette/index.html`
- `https://res.kiyolive.com/front/luckChair/index.html`
- `https://res.kiyolive.com/front/luckdrawRank/index.html`
- `https://res.kiyolive.com/front/luckdrawRank/ruleIndex.html`
- `https://res.kiyolive.com/front/invite/index.html`
- `https://res.kiyolive.com/front/invite/rule.html?lang=`
- `https://res.kiyolive.com/front/taskCenter/index.html`
- `https://res.kiyolive.com/front/level/index.html`
- `https://res.kiyolive.com/front/real_name/index.html`
- `https://res.kiyolive.com/front/agreement/index.html`
- `http://www.slf4j.org/codes.html#StaticLoggerBinder`
- `http://www.slf4j.org/codes.html#replay`
- `http://www.slf4j.org/codes.html#substituteLogger`
- `http://www.slf4j.org/codes.html#unsuccessfulInit`
- `http://www.slf4j.org/codes.html#loggerNameMismatch`
- `http://www.slf4j.org/codes.html#multiple_bindings`
- `http://www.slf4j.org/codes.html#version_mismatch`
- `UriProvider.getConfigUrl()`
- `BaseUrl.getGameSeasonUrl()`
- `BaseUrl.getAudioPkRuleUrl()`
- `BaseUrl.getHallFameUrl()`
- `BaseUrl.getAnchorStarTaskUrl()`
- `BaseUrl.getGameTurntableRankUrl()`
- `BaseUrl.getGameTurntableRuleUrl()`
- `BaseUrl.getLuckyPoundHalfRuleUrl()`
- `BaseUrl.getAnchorAuthenticationUrl()`
- `BaseUrl.getUserAgreementUrl()`
- `BaseUrl.getGameLuckFruitUrl()`
- `BaseUrl.getGameSeatUrl()`
- `BaseUrl.getAgencyCenterUrl()`
- `BaseUrl.getVipPrivilegeUrl()`
- `BaseUrl.getRoomLevelRewardUrl()`
- `BaseUrl.getAgencyListUrl()`
- `BaseUrl.getRealNameUrl()`
- `BaseUrl.getRoomModelRuleUrl()`
- `BaseUrl.getMissionCenterUrl()`

### دوال جسر JavaScript (`@JavascriptInterface`)
| اسم الجسر في JS (`window.<name>`) | كلاس Android | الدالة المتاحة لصفحة H5 |
| --- | --- | --- |
| `androidJsObj` | `LudoGameView` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `WebGameView` | `WebGameView` | `String canClose()` |
| `WebGameView` | `WebGameView` | `String canPlayMusic()` |
| `WebGameView` | `WebGameView` | `void closeLudoGamePage()` |
| `WebGameView` | `WebGameView` | `String getLanguage()` |
| `WebGameView` | `WebGameView` | `String getTicket()` |
| `WebGameView` | `WebGameView` | `String getUid()` |
| `WebGameView` | `WebGameView` | `q openChargePage()` |
| `WebGameView` | `WebGameView` | `q openPaymentPage()` |
| `androidJsObj` | `BaseWebViewActivity` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `androidJsObj` | `WebViewGameDialog` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `androidJsObj` | `WebViewStatusDialog` | `(inspect @JavascriptInterface / WebView bridge class)` |
| `JSInterface` | `JSInterface` | `String buildRequest(String str)` |
| `JSInterface` | `JSInterface` | `void closeWin()` |
| `JSInterface` | `JSInterface` | `String encryptSignKey(String str)` |
| `JSInterface` | `JSInterface` | `String extractResponse(String str)` |
| `JSInterface` | `JSInterface` | `String getAppVersion()` |
| `JSInterface` | `JSInterface` | `String getArea()` |
| `JSInterface` | `JSInterface` | `String getCommonParams()` |
| `JSInterface` | `JSInterface` | `String getDeviceId()` |
| `JSInterface` | `JSInterface` | `String getDeviceIsSimulator()` |
| `JSInterface` | `JSInterface` | `String getLanguage()` |
| `JSInterface` | `JSInterface` | `String getPosition()` |
| `JSInterface` | `JSInterface` | `String getTicket()` |
| `JSInterface` | `JSInterface` | `String getUid()` |
| `JSInterface` | `JSInterface` | `String getUserPhoneNumber()` |
| `JSInterface` | `JSInterface` | `void httpRequest(int i, final String str, String str2, String str3)` |
| `JSInterface` | `JSInterface` | `void onInviteToJoinAgencySuccess(String str)` |
| `JSInterface` | `JSInterface` | `void openChargePage()` |
| `JSInterface` | `JSInterface` | `void openDressUpMallPage()` |
| `JSInterface` | `JSInterface` | `void openPersonPage(String str)` |
| `JSInterface` | `JSInterface` | `void openRoom(String str)` |
| `JSInterface` | `JSInterface` | `void openSharePage()` |
| `JSInterface` | `JSInterface` | `void openSharePageWithInfo(String str)` |
| `JSInterface` | `JSInterface` | `void requestImageChooser()` |
| `JSInterface` | `JSInterface` | `void requestImageChooserNoCrop()` |
| `JSInterface` | `JSInterface` | `void requestImageChooserWithCropRate(int i, int i2)` |
| `b` | `b` | `String canClose()` |
| `b` | `b` | `void closeLoadingView()` |
| `b` | `b` | `void closeWin()` |
| `b` | `b` | `String getAppName()` |
| `b` | `b` | `String getAppVersion()` |
| `b` | `b` | `String getArea()` |
| `b` | `b` | `String getDeviceId()` |
| `b` | `b` | `String getDeviceIsSimulator()` |
| `b` | `b` | `String getGameConfig()` |
| `b` | `b` | `String getLanguage()` |
| `b` | `b` | `long getPlayRoomId()` |
| `b` | `b` | `String getPosition()` |
| `b` | `b` | `long getRoomId()` |
| `b` | `b` | `String getTicket()` |
| `b` | `b` | `String getUid()` |
| `b` | `b` | `String getUserPhoneNumber()` |
| `b` | `b` | `void openChargePage()` |
| `b` | `b` | `void openDressUpMallPage()` |
| `b` | `b` | `void openPersonPage(String str)` |
| `b` | `b` | `void openRoom(String str)` |
| `b` | `b` | `void showFullScreenWebView(String str)` |
| `b` | `b` | `void showGiftDialog()` |
| `b` | `b` | `void showLoadingView()` |


