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
