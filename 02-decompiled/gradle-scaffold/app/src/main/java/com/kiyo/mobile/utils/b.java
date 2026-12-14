package com.kiyo.mobile.utils;

import com.kiyo.mobile.holder.MsgViewHolderContent;
import com.kiyo.mobile.holder.MsgViewHolderGift;
import com.kiyo.mobile.holder.MsgViewHolderInvitationAgency;
import com.kiyo.mobile.holder.MsgViewHolderInvitationFans;
import com.kiyo.mobile.holder.MsgViewHolderLottery;
import com.kiyo.mobile.holder.MsgViewHolderNewFans;
import com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare;
import com.kiyo.mobile.holder.MsgViewHolderOnline;
import com.kiyo.mobile.holder.MsgViewHolderThankLetter;
import com.kiyo.mobile.room.gift.activity.SendGiftActivity;
import com.kiyo.mobile.ui.home.dialog.LetterDetailDialog;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.me.user.activity.UserJoinAgencyActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.router.Router;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import com.tongdaxing.xchat_core.bean.im.LetterAttachment;
import com.tongdaxing.xchat_core.bean.im.NewUserWelfareAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import com.tongdaxing.xchat_core.bean.im.ShareFansAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.LotteryAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.NimGiftAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.SysMsgNewFansAttachment;

public final class b {
    public static final b a = new b();

    private b() {
    }

    public static final void a() {
        Router.register(Router.UserInfoClass, UserInfoActivity.class);
        Router.register(Router.CommonWebViewClass, CommonWebViewActivity.class);
        Router.register(Router.SendGiftClass, SendGiftActivity.class);
        Router.register(Router.JoinAgencyClass, UserJoinAgencyActivity.class);
        Router.register(Router.LetterDetailDialogClass, LetterDetailDialog.class);
        NimUIKit.initP2PSessionCustomization();
        NimUIKit.registerMsgItemViewHolder(OpenRoomNotiAttachment.class, MsgViewHolderOnline.class);
        NimUIKit.registerMsgItemViewHolder(NimGiftAttachment.class, MsgViewHolderGift.class);
        NimUIKit.registerMsgItemViewHolder(NoticeAttachment.class, MsgViewHolderContent.class);
        NimUIKit.registerMsgItemViewHolder(LotteryAttachment.class, MsgViewHolderLottery.class);
        NimUIKit.registerMsgItemViewHolder(ShareFansAttachment.class, MsgViewHolderInvitationFans.class);
        NimUIKit.registerMsgItemViewHolder(AgencyInviteAttachment.class, MsgViewHolderInvitationAgency.class);
        NimUIKit.registerMsgItemViewHolder(SysMsgNewFansAttachment.class, MsgViewHolderNewFans.class);
        NimUIKit.registerMsgItemViewHolder(NewUserWelfareAttachment.class, MsgViewHolderNewUserWelfare.class);
        NimUIKit.registerMsgItemViewHolder(LetterAttachment.class, MsgViewHolderThankLetter.class);
    }
}