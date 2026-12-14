package com.tongdaxing.xchat_core;

import com.tongdaxing.xchat_core.constant.UriSetting;
import com.tongdaxing.xchat_framework.UriConfig;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Room Moderator / Banned / Blacklisted, PK Team Leader vs Challenger, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: logout
 * Other-User / Visitor Signals: blacklist, isLike, islike, sendGiftV3, sendGiftV4
 * Domain Role Signals: blacklist, userRole, pkInvite, pkInviteAgree, headwear, headWearList, lockmic
 */

public class UriProvider {
    public static String addPhoto() {
        return UriConfig.JAVA_WEB_URL.concat("photo/upload");
    }

    public static String addRoomBlackList() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/markChatRoomBlackList");
    }

    public static String addTurntable() {
        return UriConfig.JAVA_WEB_URL.concat("turn/establish");
    }

    public static String addUserBlackList() {
        return UriConfig.JAVA_WEB_URL.concat("user/blacklist/add");
    }

    public static String agreeMicroApply() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/agree");
    }

    public static String applyLianMicro() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/apply");
    }

    public static String audioPKCancelMatching() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/cancel");
    }

    public static String audioPKStartMatching() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/matching");
    }

    public static String audioPkAnswerInviteMatch() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/handle");
    }

    public static String audioPkInitRoomPkData() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/push/room");
    }

    public static String audioPkInviteMatch() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/invite");
    }

    public static String audioPkPickMatching() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/pickMatching");
    }

    public static String binderPhoneByFirebaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("user/phone/auth/replace");
    }

    public static String binderPhoneByNetEaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("user/replace");
    }

    public static String bubbleList() {
        return UriConfig.JAVA_WEB_URL.concat("bubble/list");
    }

    public static String cancelLianMicroApply() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/cancel");
    }

    public static String carList() {
        return UriConfig.JAVA_WEB_URL.concat("giftCar/list");
    }

    public static String changeBubbleState() {
        return UriConfig.JAVA_WEB_URL.concat("bubble/use");
    }

    public static String changeCarState() {
        return UriConfig.JAVA_WEB_URL.concat("giftCar/use");
    }

    public static String changeEntryEffectState() {
        return UriConfig.JAVA_WEB_URL.concat("entryEffect/use");
    }

    public static String changeFloatScreenState() {
        return UriConfig.JAVA_WEB_URL.concat("floatScreen/use");
    }

    public static String changeHeadWearState() {
        return UriConfig.JAVA_WEB_URL.concat("headwear/use");
    }

    public static String changeHomeDecorationState() {
        return UriConfig.JAVA_WEB_URL.concat("HomeDecoration/use");
    }

    public static String changeInfoCardState() {
        return UriConfig.JAVA_WEB_URL.concat("infoCard/use");
    }

    public static String changeMicWaveState() {
        return UriConfig.JAVA_WEB_URL.concat("micWave/use");
    }

    public static String changeThemeState() {
        return UriConfig.JAVA_WEB_URL.concat("theme/use");
    }

    public static String changedMicroMedia() {
        return UriConfig.JAVA_WEB_URL.concat("room/mic/change/media");
    }

    public static String checkAttention() {
        return UriConfig.JAVA_WEB_URL.concat("room/attention/checkAttentions");
    }

    public static String checkImages() {
        return UriConfig.JAVA_WEB_URL.concat("client/images/check");
    }

    public static String checkLiveWarnState() {
        return UriConfig.JAVA_WEB_URL.concat("room/black/report");
    }

    public static String checkOrder() {
        return UriConfig.JAVA_WEB_URL.concat("google/check/order");
    }

    public static String checkPwd() {
        return UriConfig.JAVA_WEB_URL.concat("user/checkPwd");
    }

    public static String checkPwdV2() {
        return UriConfig.JAVA_WEB_URL.concat("user/v2/checkPwd");
    }

    public static String checkUpdate() {
        return UriConfig.JAVA_WEB_URL.concat("version/checkUpdateV2");
    }

    public static String checkUserInRoom() {
        return UriConfig.JAVA_WEB_URL.concat("user/checkUserInRoom");
    }

    public static String checkUserOperation() {
        return UriConfig.JAVA_WEB_URL.concat("user/checkUserOperation");
    }

    public static String clearWatchHistoryList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/watch/history/clean");
    }

    public static String clientLogQuery() {
        return UriConfig.JAVA_WEB_URL.concat("client/log/query");
    }

    public static String closeTurntable() {
        return UriConfig.JAVA_WEB_URL.concat("turn/stop");
    }

    public static String commitFeedback() {
        return UriConfig.JAVA_WEB_URL.concat("feedback");
    }

    public static String createRoomLuckyBag() {
        return UriConfig.JAVA_WEB_URL.concat("room/lucky/bag/create");
    }

    public static String delRoomMovie() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/delete");
    }

    public static String deleteAttention() {
        return UriConfig.JAVA_WEB_URL.concat("room/attention/delAttentions");
    }

    public static String deleteCouple() {
        return UriConfig.JAVA_WEB_URL.concat("user/cp/del");
    }

    public static String deletePhoto() {
        return UriConfig.JAVA_WEB_URL.concat("photo/delPhoto");
    }

    public static String deleteVisitedRecord() {
        return UriConfig.JAVA_WEB_URL.concat("visitor/deleteRecord");
    }

    public static String doAuthVerifyCode() {
        return UriConfig.JAVA_WEB_URL.concat("user/confirm");
    }

    public static String dutyRocketBlast() {
        return UriConfig.JAVA_WEB_URL.concat("room/rocket/draw");
    }

    public static String entryEffectList() {
        return UriConfig.JAVA_WEB_URL.concat("entryEffect/list");
    }

    public static String feeRoomChangeStatus() {
        return UriConfig.JAVA_WEB_URL.concat("fee/room/change/status");
    }

    public static String feeRoomEnterRecord() {
        return UriConfig.JAVA_WEB_URL.concat("fee/room/enter/record");
    }

    public static String feeRoomGifts() {
        return UriConfig.JAVA_WEB_URL.concat("fee/room/gifts");
    }

    public static String feeRoomHaveRecord() {
        return UriConfig.JAVA_WEB_URL.concat("fee/room/have/record");
    }

    public static String fetchChatRoomMuteList() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/fetchChatRoomMuteList");
    }

    public static String fetchMyCoupleList() {
        return UriConfig.JAVA_WEB_URL.concat("user/cp/my");
    }

    public static String fetchRoomBlackList() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/fetchRoomBlackList");
    }

    public static String fetchRoomManagers() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/fetchRoomManagers");
    }

    public static String fetchRoomMembers() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/fetchRoomMembers");
    }

    public static String fetchRoomMembersWithVip() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/fetchRoomMembersWithVip");
    }

    public static String filterSmsState() {
        return UriConfig.JAVA_WEB_URL.concat("acc/sms/filter");
    }

    public static String floatScreenList() {
        return UriConfig.JAVA_WEB_URL.concat("floatScreen/list");
    }

    public static String generateOrder() {
        return UriConfig.JAVA_WEB_URL.concat("google/generate/order");
    }

    public static String getAccLogoutUrl() {
        return UriConfig.JAVA_WEB_URL.concat("acc/logout");
    }

    public static String getAccPhoneLoginByDebugTestAuth() {
        return UriConfig.JAVA_WEB_URL.concat("acc/phone/auth/login");
    }

    public static String getAccPhoneLoginByFirebaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("acc/auth/check/login");
    }

    public static String getAccPhoneLoginUrl() {
        return UriConfig.JAVA_WEB_URL.concat("acc/phone/login");
    }

    public static String getActivityBanner() {
        return UriConfig.JAVA_WEB_URL.concat("banner/getActivityBanner");
    }

    public static String getActivityBannerMerge() {
        return UriConfig.JAVA_WEB_URL.concat("banner/getActivityBannerMerge");
    }

    public static String getAllFans() {
        return UriConfig.JAVA_WEB_URL.concat("fans/following");
    }

    public static String getAnchorTagList() {
        return UriConfig.JAVA_WEB_URL.concat("anchor/tag/list");
    }

    public static String getAudioPKRankData() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/rank");
    }

    public static String getAudioPkFriendsList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/voice/friend");
    }

    public static String getAudioRoomContributeList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/user/voice/rank");
    }

    public static String getAuthTicket() {
        return UriConfig.JAVA_WEB_URL.concat("oauth/ticket");
    }

    public static String getBannedType() {
        return UriConfig.JAVA_WEB_URL.concat("banned/checkBanned");
    }

    public static String getBarrageSend() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/barrage/send");
    }

    public static String getBillRecordMenu() {
        return UriConfig.JAVA_WEB_URL.concat("billrecord/menu");
    }

    public static String getBillsRecordV2() {
        return UriConfig.JAVA_WEB_URL.concat("billrecord/getV2");
    }

    public static String getBillsRecords() {
        return UriConfig.JAVA_WEB_URL.concat("billrecord/record");
    }

    public static String getBirthdayProgress() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/upBirthdayMic");
    }

    public static String getBirthdayUnlockGift() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/unlockGift");
    }

    public static String getBonusLists() {
        return UriConfig.JAVA_WEB_URL.concat("invitation/bonus/list");
    }

    public static String getChargeBanner() {
        return UriConfig.JAVA_WEB_URL.concat("banner/getChargeBanner");
    }

    public static String getChargeList() {
        return UriConfig.JAVA_WEB_URL.concat("chargeprod/list");
    }

    public static String getCheckBlacklist() {
        return UriConfig.JAVA_WEB_URL.concat("user/blacklist/checkBothSides");
    }

    public static String getCheckUserFansAndBlack() {
        return UriConfig.JAVA_WEB_URL.concat("user/checkUserFansAndBlack");
    }

    public static String getClosedInfo() {
        return UriConfig.JAVA_WEB_URL.concat("room/getClosedInfo");
    }

    public static String getConfigUrl() {
        return UriConfig.JAVA_WEB_URL.concat("client/configure");
    }

    public static String getConfigureAfterLoginUrl() {
        return UriConfig.JAVA_WEB_URL.concat("client/configureAfterLogin");
    }

    public static String getCountryList() {
        return UriConfig.JAVA_WEB_URL.concat("client/country");
    }

    public static String getCountryVideoRoom() {
        return UriConfig.JAVA_WEB_URL.concat("home/country/videoRoom");
    }

    public static String getCoupleGift() {
        return UriConfig.JAVA_WEB_URL.concat("user/cp/cpGift");
    }

    public static String getCustomInfo() {
        return UriConfig.JAVA_WEB_URL.concat("room/bg/custom/information");
    }

    public static String getEnterRoomFailReport() {
        return UriConfig.JAVA_WEB_URL.concat("room/enter/fail/report");
    }

    public static String getFansList() {
        return UriConfig.JAVA_WEB_URL.concat("fans/fanslist");
    }

    public static String getFansListWithVip() {
        return UriConfig.JAVA_WEB_URL.concat("fans/fansListWithVip");
    }

    public static String getFirstChargeInfo() {
        return UriConfig.JAVA_WEB_URL.concat("firstCharge/info");
    }

    public static String getFirstChargeMonthlyStatus() {
        return UriConfig.JAVA_WEB_URL.concat("firstCharge/monthly/gearStatus");
    }

    public static String getFirstChargeStatus() {
        return UriConfig.JAVA_WEB_URL.concat("firstCharge/status");
    }

    public static String getFocusMsgSwitch() {
        return UriConfig.JAVA_WEB_URL.concat("user/setting/v1/get");
    }

    public static String getFollowListWithVip() {
        return UriConfig.JAVA_WEB_URL.concat("fans/followListWithVip");
    }

    public static String getFreeBarrages() {
        return UriConfig.JAVA_WEB_URL.concat("barrage/getFreeBarrage");
    }

    public static String getFriendListWithVip() {
        return UriConfig.JAVA_WEB_URL.concat("fans/friendListWithVip");
    }

    public static String getFriendsList() {
        return UriConfig.JAVA_WEB_URL.concat("fans/attention/friends");
    }

    public static String getGameSeasonInfo() {
        return UriConfig.JAVA_WEB_URL.concat("gameSeason/info");
    }

    public static String getGiftBroadCastList() {
        return UriConfig.JAVA_WEB_URL.concat("giftBroadCast/list");
    }

    public static String getGiftBroadCastPersonalRecord() {
        return UriConfig.JAVA_WEB_URL.concat("giftBroadCast/personalRecord");
    }

    public static String getGiftCarListAll() {
        return UriConfig.JAVA_WEB_URL.concat("giftCar/listAll");
    }

    public static String getGiftInHallOfFame() {
        return UriConfig.JAVA_WEB_URL.concat("gift/inHallOfFame");
    }

    public static String getGiftList() {
        return UriConfig.JAVA_WEB_URL.concat("gift/listV3");
    }

    public static String getGoldRainInfo() {
        return UriConfig.JAVA_WEB_URL.concat("goldRain/info");
    }

    public static String getGoogleTranslate() {
        return UriConfig.JAVA_WEB_URL.concat("googleTranslate/translate");
    }

    public static String getHaveMedalList() {
        return UriConfig.JAVA_WEB_URL.concat("medal/have/list");
    }

    public static String getHeadwearListAll() {
        return UriConfig.JAVA_WEB_URL.concat("headwear/listAll");
    }

    public static String getHomeRoomTagList() {
        return UriConfig.JAVA_WEB_URL.concat("home/room/tag/list");
    }

    public static String getHomeTopInfo() {
        return UriConfig.JAVA_WEB_URL.concat("home/basicInfo");
    }

    public static String getHomeVideoRoom() {
        return UriConfig.JAVA_WEB_URL.concat("home/v4/videoRoom");
    }

    public static String getInit() {
        return UriConfig.JAVA_WEB_URL.concat("client/init");
    }

    public static String getInvitationLists() {
        return UriConfig.JAVA_WEB_URL.concat("invitation/invitation/list");
    }

    public static String getInviteAgencyList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/agency/list");
    }

    public static String getInviteFollowList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/follow/list");
    }

    public static String getLaborCenterAnchorInfo() {
        return UriConfig.JAVA_WEB_URL.concat("laborUnion/center/anchor/info");
    }

    public static String getLaborCenterInfo() {
        return UriConfig.JAVA_WEB_URL.concat("laborUnion/center/info");
    }

    public static String getLaborUnionCount() {
        return UriConfig.JAVA_WEB_URL.concat("laborUnion/center/get");
    }

    public static String getLetterList() {
        return UriConfig.JAVA_WEB_URL.concat("letter/getLetter");
    }

    public static String getLianMicroStatus() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/getMyMicStatus");
    }

    public static String getLiveRoomFinish() {
        return UriConfig.JAVA_WEB_URL.concat("room/endLive");
    }

    public static String getLoginResourceUrl() {
        return UriConfig.JAVA_WEB_URL.concat("oauth/token");
    }

    public static String getLoginindexconf() {
        return UriConfig.JAVA_WEB_URL.concat("client/get/loginindexconf");
    }

    public static String getLotteryActivityPage() {
        return UriConfig.JAVA_WEB_URL.concat("mm/luckdraw/index.html");
    }

    public static String getMedalDetail() {
        return UriConfig.JAVA_WEB_URL.concat("medal/details");
    }

    public static String getMedalList() {
        return UriConfig.JAVA_WEB_URL.concat("medal/list");
    }

    public static String getMicApplyList() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/list");
    }

    public static String getModularizationGameConfig() {
        return UriConfig.JAVA_WEB_URL.concat("modularization/game/list");
    }

    public static String getMultiConnectMicroApplyList() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/apply/list");
    }

    public static String getMyVisitorList() {
        return UriConfig.JAVA_WEB_URL.concat("visitor/myVisitor");
    }

    public static String getNewUserWelfare() {
        return UriConfig.JAVA_WEB_URL.concat("user/get/newUserGiftCart");
    }

    public static String getPackageGiftList() {
        return UriConfig.JAVA_WEB_URL.concat("gift/listMystic");
    }

    public static String getPairingTime() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/startPairingTime");
    }

    public static String getPkRecommendList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/recommend/list");
    }

    public static String getPlantBeanRuleList() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/ruleDescription");
    }

    public static String getPopUpBanner() {
        return UriConfig.JAVA_WEB_URL.concat("banner/getPopUpBanner");
    }

    public static String getPoundCfg() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/v1/getDrawConf");
    }

    public static String getPoundEggFreeTimes() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/v2/freeDrawTimes");
    }

    public static String getPoundEggRank() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/getRank");
    }

    public static String getPoundEggRewordRecord() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/record");
    }

    public static String getPoundEggRewords() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/drawGiftList");
    }

    public static String getQiNiuRequestToken() {
        return UriConfig.JAVA_WEB_URL.concat("user/getQNToken");
    }

    public static String getRank() {
        return UriConfig.JAVA_WEB_URL.concat("home/getRank");
    }

    public static String getRankAreaList() {
        return UriConfig.JAVA_WEB_URL.concat("allrank/region/list");
    }

    public static String getRankList() {
        return UriConfig.JAVA_WEB_URL.concat("allrank/geth5");
    }

    public static String getRankingList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/user/rank");
    }

    public static String getRankingXCList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/user/ctrb/list");
    }

    public static String getRechargeShareInfo() {
        return UriConfig.JAVA_WEB_URL.concat("invitation/my/list");
    }

    public static String getRedBagDialogType() {
        return UriConfig.JAVA_WEB_URL.concat("activity/query");
    }

    public static String getResourceAll() {
        return UriConfig.JAVA_WEB_URL.concat("client/resource/all");
    }

    public static String getRoomAttentionById() {
        return UriConfig.JAVA_WEB_URL.concat("room/attention/v3/getRoomAttentionByUid");
    }

    public static String getRoomBackList() {
        return UriConfig.JAVA_WEB_URL.concat("room/bg/list");
    }

    public static String getRoomBeautyStickerList() {
        return UriConfig.JAVA_WEB_URL.concat("room/beauty/sticker/list");
    }

    public static String getRoomIllegal() {
        return UriConfig.JAVA_WEB_URL.concat("room/queryIllegal");
    }

    public static String getRoomInfo() {
        return UriConfig.JAVA_WEB_URL.concat("room/get");
    }

    public static String getRoomLuckyDetailList() {
        return UriConfig.JAVA_WEB_URL.concat("room/lucky/bag/detail");
    }

    public static String getRoomMission() {
        return UriConfig.JAVA_WEB_URL.concat("roomMission/missionView");
    }

    public static String getRoomMissionInfo() {
        return UriConfig.JAVA_WEB_URL.concat("roomMission/roomInfo");
    }

    public static String getRoomMissionRank() {
        return UriConfig.JAVA_WEB_URL.concat("roomMission/rank");
    }

    public static String getRoomMissionReward() {
        return UriConfig.JAVA_WEB_URL.concat("roomMission/reward");
    }

    public static String getRoomModeCpInfo() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/cpInfo");
    }

    public static String getRoomModeMusicList() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/musicList");
    }

    public static String getRoomModelInfo() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/info");
    }

    public static String getRoomMovieList() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/list");
    }

    public static String getRoomMoviePlayerInfo() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/get/player/info");
    }

    public static String getSearchList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/search");
    }

    public static String getSensitiveWord() {
        return UriConfig.JAVA_WEB_URL.concat("sensitiveWord/regex");
    }

    public static String getShareRedPacket() {
        return UriConfig.JAVA_WEB_URL.concat("usershare/save");
    }

    public static String getSignInMissions() {
        return UriConfig.JAVA_WEB_URL.concat("mcoin/v1/getCheckInMissions");
    }

    public static String getSupporterList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/user/getSupporter");
    }

    public static String getTagVideoRoom() {
        return UriConfig.JAVA_WEB_URL.concat("home/tagVideoRoom");
    }

    public static String getTurntableInfo() {
        return UriConfig.JAVA_WEB_URL.concat("turn/details");
    }

    public static String getTurntableInit() {
        return UriConfig.JAVA_WEB_URL.concat("turn/initial/information");
    }

    public static String getUserBindAccountStatus() {
        return UriConfig.JAVA_WEB_URL.concat("user/bind/status");
    }

    public static String getUserBlacklist() {
        return UriConfig.JAVA_WEB_URL.concat("user/blacklist/list");
    }

    public static String getUserExperInfo() {
        return UriConfig.JAVA_WEB_URL.concat("level/exeperience/get");
    }

    public static String getUserInfo() {
        return UriConfig.JAVA_WEB_URL.concat("user/v3/get");
    }

    public static String getUserInfoWithVisit() {
        return UriConfig.JAVA_WEB_URL.concat("user/v7/get");
    }

    public static String getUserRoomInfo() {
        return UriConfig.JAVA_WEB_URL.concat("userroom/get");
    }

    public static String getUserRoomRole() {
        return UriConfig.JAVA_WEB_URL.concat("room/userRole");
    }

    public static String getVideoChannel() {
        return UriConfig.JAVA_WEB_URL.concat("room/video/channel/list");
    }

    public static String getVideoRoomContinents() {
        return UriConfig.JAVA_WEB_URL.concat("home/get/continents");
    }

    public static String getVipGrade() {
        return UriConfig.JAVA_WEB_URL.concat("vip/getVipGrade");
    }

    public static String getVisitedList() {
        return UriConfig.JAVA_WEB_URL.concat("visitor/visited");
    }

    public static String getWalletInfos() {
        return UriConfig.JAVA_WEB_URL.concat("purse/query");
    }

    public static String getWatchHistoryList() {
        return UriConfig.JAVA_WEB_URL.concat("stat/watch/history/get");
    }

    public static String getWearMedals() {
        return UriConfig.JAVA_WEB_URL.concat("medal/list/wear");
    }

    public static String getlockMicroPhone() {
        return UriConfig.JAVA_WEB_URL.concat("room/mic/lockpos");
    }

    public static String giftBubbleGive() {
        return UriConfig.JAVA_WEB_URL.concat("bubble/give");
    }

    public static String giftCarGive() {
        return UriConfig.JAVA_WEB_URL.concat("giftCar/give");
    }

    public static String giftEntryEffectGive() {
        return UriConfig.JAVA_WEB_URL.concat("entryEffect/give");
    }

    public static String giftFloatScreenGive() {
        return UriConfig.JAVA_WEB_URL.concat("floatScreen/give");
    }

    public static String giftHeadWearGive() {
        return UriConfig.JAVA_WEB_URL.concat("headwear/give");
    }

    public static String giftHomeDecorationGive() {
        return UriConfig.JAVA_WEB_URL.concat("HomeDecoration/give");
    }

    public static String giftInfoCardGive() {
        return UriConfig.JAVA_WEB_URL.concat("infoCard/give");
    }

    public static String giftMicWaveGive() {
        return UriConfig.JAVA_WEB_URL.concat("micWave/give");
    }

    public static String giftThemeGive() {
        return UriConfig.JAVA_WEB_URL.concat("theme/give");
    }

    public static String giftWall() {
        return UriConfig.JAVA_WEB_URL.concat("giftwall/get");
    }

    public static String googleOrderStatus() {
        return UriConfig.JAVA_WEB_URL.concat("google/order/status");
    }

    public static String grabRoomLuckyBag() {
        return UriConfig.JAVA_WEB_URL.concat("room/lucky/bag/grab");
    }

    public static String headWearList() {
        return UriConfig.JAVA_WEB_URL.concat("headwear/list");
    }

    public static String hitGoldRain() {
        return UriConfig.JAVA_WEB_URL.concat("goldRain/hit");
    }

    public static String homeDecorationList() {
        return UriConfig.JAVA_WEB_URL.concat("HomeDecoration/list");
    }

    public static String infoCardList() {
        return UriConfig.JAVA_WEB_URL.concat("infoCard/list");
    }

    public static void init(UriSetting uriSetting) {
        if (uriSetting == UriSetting.Release) {
            initWebReleaseUri();
        } else if (uriSetting == UriSetting.Test) {
            initWebTestUri();
        }
    }

    public static String initRoomLuckyBag() {
        return UriConfig.JAVA_WEB_URL.concat("room/lucky/bag/get");
    }

    public static void initWebReleaseUri() {
        UriConfig.JAVA_WEB_URL = UriConfig.JAVA_WEB_RELEASE_MAIN_URL;
        UriConfig.JAVA_WEB_CDN_URL = UriConfig.JAVA_WEB_CDN_RELEASE_MAIN_URL;
        UriConfig.IM_URL = UriConfig.IM_RELEASE_MAIN_URL;
        UriConfig.LODO_SERVER_URL = "https://game-res.kiyolive.com/kiyo";
        UriConfig.JAVA_WEB_GAME_URL = "https://hule.games.kiyolive.com";
    }

    private static void initWebTestUri() {
        UriConfig.JAVA_WEB_URL = "https://beta.kiyo.wooyavip.com/";
        UriConfig.JAVA_WEB_CDN_URL = "https://kiyo.res.wooyavip.com/";
        UriConfig.IM_URL = "wss://kiyo.im.wooyavip.com/";
        UriConfig.LODO_SERVER_URL = "https://beta.games.shijianline.cn/kiyo/";
        UriConfig.JAVA_WEB_GAME_URL = "https://kiyo.game.wooyavip.com";
    }

    public static String invitationCodeCheck() {
        return UriConfig.JAVA_WEB_URL.concat("invitation/check/code");
    }

    public static String inviteUpMicroNotifyUser() {
        return UriConfig.JAVA_WEB_URL.concat("im/notify/user");
    }

    public static String isLike() {
        return UriConfig.JAVA_WEB_URL.concat("fans/islike");
    }

    public static String isPhones() {
        return UriConfig.JAVA_WEB_URL.concat("user/isBindPhone");
    }

    public static String isReceiveBindPhoneReward() {
        return UriConfig.JAVA_WEB_URL.concat("user/isReceiveBindPhoneReward");
    }

    public static String javaInRoom() {
        return UriConfig.JAVA_WEB_URL.concat("room/mic/in/room");
    }

    public static String joinAgency() {
        return UriConfig.JAVA_WEB_URL.concat("laborUnion/center/join");
    }

    public static String joinTurntable() {
        return UriConfig.JAVA_WEB_URL.concat("turn/add");
    }

    public static String kickMember() {
        return UriConfig.JAVA_WEB_URL.concat("imroom/v1/kickMember");
    }

    public static String markChatRoomManager() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/markChatRoomManager");
    }

    public static String markChatRoomMute() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/markChatRoomMute");
    }

    public static String micWaveList() {
        return UriConfig.JAVA_WEB_URL.concat("micWave/list");
    }

    public static String modifyPwdByFirebaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("acc/auth/pwd/reset");
    }

    public static String modifyPwdByNetEaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("acc/pwd/reset");
    }

    public static String multiContributeList() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/senders/rank");
    }

    public static String multiVideoAgreeUpMic() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/agree");
    }

    public static String multiVideoApplyUpMic() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/apply");
    }

    public static String multiVideoCancelUpMic() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/cancel");
    }

    public static String multiVideoGetMyMicStatus() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/getMyMicStatus");
    }

    public static String multiVideoRejectUpMic() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/reject");
    }

    public static String multiVideoSwitchForegroundState() {
        return UriConfig.JAVA_WEB_URL.concat("room/mic/change/background/status");
    }

    public static String officialBlockAnchor() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/blockAnchor");
    }

    public static String officialBlockPublicChat() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/blockPublicChat");
    }

    public static String officialBlockUpMic() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/blockUpMic");
    }

    public static String officialBlockUser() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/block");
    }

    public static String officialKickAnchor() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/kickAnchor");
    }

    public static String officialResetInfo() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/resetInfo");
    }

    public static String officialWarn() {
        return UriConfig.JAVA_WEB_URL.concat("official/app/warn");
    }

    public static String operateMicroPhone() {
        return UriConfig.JAVA_WEB_URL.concat("room/mic/lockmic");
    }

    public static String pkContributeList() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/senders/rank");
    }

    public static String pkInvite() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite");
    }

    public static String pkInviteAgree() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/agree");
    }

    public static String pkReject() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/invite/reject");
    }

    public static String postGiftWallHide() {
        return UriConfig.JAVA_WEB_URL.concat("giftwall/hide");
    }

    public static String postHangOutConnectMic() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/hangOut");
    }

    public static String postSignInMission() {
        return UriConfig.JAVA_WEB_URL.concat("mcoin/v1/gainDailyMcoin");
    }

    public static String poundEgg() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/v2/draw");
    }

    public static String poundEggFree() {
        return UriConfig.JAVA_WEB_URL.concat("user/giftPurse/v2/doFreeDraw");
    }

    public static String praise() {
        return UriConfig.JAVA_WEB_URL.concat("fans/like");
    }

    public static String processRoomMovie() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/process");
    }

    public static String purchaseRoomModel() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/purchase");
    }

    public static String purseBubble() {
        return UriConfig.JAVA_WEB_URL.concat("bubble/purse");
    }

    public static String purseCar() {
        return UriConfig.JAVA_WEB_URL.concat("giftCar/purse");
    }

    public static String purseEntryEffect() {
        return UriConfig.JAVA_WEB_URL.concat("entryEffect/purse");
    }

    public static String purseFloatScreen() {
        return UriConfig.JAVA_WEB_URL.concat("floatScreen/purse");
    }

    public static String purseHeadWear() {
        return UriConfig.JAVA_WEB_URL.concat("headwear/purse");
    }

    public static String purseHomeDecoration() {
        return UriConfig.JAVA_WEB_URL.concat("HomeDecoration/purse");
    }

    public static String purseInfoCard() {
        return UriConfig.JAVA_WEB_URL.concat("infoCard/purse");
    }

    public static String purseMicWave() {
        return UriConfig.JAVA_WEB_URL.concat("micWave/purse");
    }

    public static String purseTheme() {
        return UriConfig.JAVA_WEB_URL.concat("theme/purse");
    }

    public static String receiveLetterReward() {
        return UriConfig.JAVA_WEB_URL.concat("letter/receiveReward");
    }

    public static String rejectMicroApply() {
        return UriConfig.JAVA_WEB_URL.concat("room/connectMic/reject");
    }

    public static String removeUserBlacklist() {
        return UriConfig.JAVA_WEB_URL.concat("user/blacklist/del");
    }

    public static String replacePhoto() {
        return UriConfig.JAVA_WEB_URL.concat("photo/replace");
    }

    public static String reportSafetyCheckResult() {
        return UriConfig.JAVA_WEB_URL.concat("client/security/saveInfo");
    }

    public static String reportUserUrl() {
        return UriConfig.JAVA_WEB_URL.concat("user/report/save");
    }

    public static String requestMedalWear() {
        return UriConfig.JAVA_WEB_URL.concat("medal/wear");
    }

    public static String retractMessage() {
        return UriConfig.JAVA_WEB_URL.concat("im/java/retractMessage");
    }

    public static String roomAgoraToken() {
        return UriConfig.JAVA_WEB_URL.concat("agora/refreshAgoraKey");
    }

    public static String roomAttention() {
        return UriConfig.JAVA_WEB_URL.concat("room/attention/attentions");
    }

    public static String roomFrontCheck() {
        return UriConfig.JAVA_WEB_URL.concat("room/front/check");
    }

    public static String roomMicSetCanConnectMic() {
        return UriConfig.JAVA_WEB_URL.concat("multiple/room/mic/setCanConnectMic");
    }

    public static String roomPkInitiativeStop() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/finish");
    }

    public static String roomPkMatchCancel() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/cancel");
    }

    public static String roomPkMatchReady() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/ready");
    }

    public static String roomPkMatchStart() {
        return UriConfig.JAVA_WEB_URL.concat("room/pk/start");
    }

    public static String roomRocketReEnter() {
        return UriConfig.JAVA_WEB_URL.concat("room/rocket/reEnter");
    }

    public static String roomSearch() {
        return UriConfig.JAVA_WEB_URL.concat("search/roomV2");
    }

    public static String saveFocusMsgSwitch() {
        return UriConfig.JAVA_WEB_URL.concat("user/setting/v1/save");
    }

    public static String seekRoomMovie() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/seek/to");
    }

    public static String selectRoomModel() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/select");
    }

    public static String selectRoomModelLightMode() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/light/control");
    }

    public static String sendGiftV3() {
        return UriConfig.JAVA_WEB_URL.concat("gift/sendV3");
    }

    public static String sendGiftV4() {
        return UriConfig.JAVA_WEB_URL.concat("gift/sendV4");
    }

    public static String sendWholeGiftV4() {
        return UriConfig.JAVA_WEB_URL.concat("gift/sendWholeMicroV4");
    }

    public static String setRoomConnectMic() {
        return UriConfig.JAVA_WEB_URL.concat("room/setRoomConnectMic");
    }

    public static String setRoomModePlayMusic() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/playMusic");
    }

    public static String sortPhoto() {
        return UriConfig.JAVA_WEB_URL.concat("photo/update/sort");
    }

    public static String startPairing() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/startPairing");
    }

    public static String startTurntable() {
        return UriConfig.JAVA_WEB_URL.concat("turn/start");
    }

    public static String stopPairing() {
        return UriConfig.JAVA_WEB_URL.concat("roomMode/stopPairing");
    }

    public static String themeList() {
        return UriConfig.JAVA_WEB_URL.concat("theme/list");
    }

    public static String thirdBind() {
        return UriConfig.JAVA_WEB_URL.concat("user/third/bind");
    }

    public static String thirdLogin() {
        return UriConfig.JAVA_WEB_URL.concat("acc/third/login");
    }

    public static String topCouple() {
        return UriConfig.JAVA_WEB_URL.concat("user/cp/top");
    }

    public static String upLoadExceptionUser() {
        return UriConfig.JAVA_WEB_URL.concat("room/kickIllegal");
    }

    public static String updateByAdimin() {
        return UriConfig.JAVA_WEB_URL.concat("room/updateByAdmin");
    }

    public static String updateCurrentLanguage() {
        return UriConfig.JAVA_WEB_URL.concat("user/update/current/language");
    }

    public static String updateRoomInfo() {
        return UriConfig.JAVA_WEB_URL.concat("room/update");
    }

    public static String updateStickerTime() {
        return UriConfig.JAVA_WEB_URL.concat("statistics/sticker");
    }

    public static String updateUserInfo() {
        return UriConfig.JAVA_WEB_URL.concat("user/update");
    }

    public static String uploadCustom() {
        return UriConfig.JAVA_WEB_URL.concat("room/bg/custom");
    }

    public static String uploadHuaWeiOrderInfo() {
        return UriConfig.JAVA_WEB_URL.concat("huawei/confirm");
    }

    public static String uploadLogFile() {
        return UriConfig.JAVA_WEB_URL.concat("client/log/upload");
    }

    public static String uploadRoomMovie() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/upload");
    }

    public static String userMsgRestrict() {
        return UriConfig.JAVA_WEB_URL.concat("user/msg/restrict");
    }

    public static String userRoomOut() {
        return UriConfig.JAVA_WEB_URL.concat("userroom/out");
    }

    public static String userSetPwdByFirebaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("user/phone/auth/setPwd");
    }

    public static String userSetPwdByNetEaseAuth() {
        return UriConfig.JAVA_WEB_URL.concat("user/v2/setPwd");
    }

    public static String userSmsStateUpload() {
        return UriConfig.JAVA_WEB_URL.concat("user/smsState/upload");
    }

    public static String videoRoomAuthStatus() {
        return UriConfig.JAVA_WEB_URL.concat("videoRoomAuth/getStatus");
    }

    public static String violationRoomMovie() {
        return UriConfig.JAVA_WEB_URL.concat("room/movie/violation");
    }

    public static String vipPurse() {
        return UriConfig.JAVA_WEB_URL.concat("vip/purse");
    }
}