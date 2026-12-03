package com.kiyo.mobile.utils;

import com.kiyo.mobile.holder.MsgViewHolderContent;
import com.kiyo.mobile.holder.MsgViewHolderGift;
import com.kiyo.mobile.holder.MsgViewHolderInvitationAgency;
import com.kiyo.mobile.holder.MsgViewHolderInvitationFans;
import com.kiyo.mobile.holder.MsgViewHolderLottery;
import com.kiyo.mobile.holder.MsgViewHolderNewFans;
import com.kiyo.mobile.holder.MsgViewHolderNewUserWelfare;
import com.kiyo.mobile.holder.MsgViewHolderOnline;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.router.Router;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import com.tongdaxing.xchat_core.bean.im.NewUserWelfareAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import com.tongdaxing.xchat_core.bean.im.ShareFansAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.LotteryAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.NimGiftAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.SysMsgNewFansAttachment;

// Source file: SourceFile
public final class b {
    public static final com.kiyo.mobile.utils.b a;

    static {
        b v0 = new b();
        b.a = v0;
    }

    private b() {
        super();
    }

    public static final void a() {
        Router.register("UserInfoClass", UserInfoActivity.class);
        Router.register("CommonWebViewClass", CommonWebViewActivity.class);
        NimUIKit.initP2PSessionCustomization();
        NimUIKit.registerMsgItemViewHolder(OpenRoomNotiAttachment.class, MsgViewHolderOnline.class);
        NimUIKit.registerMsgItemViewHolder(NimGiftAttachment.class, MsgViewHolderGift.class);
        NimUIKit.registerMsgItemViewHolder(NoticeAttachment.class, MsgViewHolderContent.class);
        NimUIKit.registerMsgItemViewHolder(LotteryAttachment.class, MsgViewHolderLottery.class);
        NimUIKit.registerMsgItemViewHolder(ShareFansAttachment.class, MsgViewHolderInvitationFans.class);
        NimUIKit.registerMsgItemViewHolder(AgencyInviteAttachment.class, MsgViewHolderInvitationAgency.class);
        NimUIKit.registerMsgItemViewHolder(SysMsgNewFansAttachment.class, MsgViewHolderNewFans.class);
        NimUIKit.registerMsgItemViewHolder(NewUserWelfareAttachment.class, MsgViewHolderNewUserWelfare.class);
    }

}