package com.kiyo.mobile.ui.message.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.session.helper.TeamNotificationHelper;
import com.netease.nimlib.sdk.msg.attachment.AudioAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.netease.nimlib.sdk.uinfo.UserInfoProvider;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.im.CustomAttachment;
import com.tongdaxing.xchat_core.bean.im.NoticeAttachment;
import com.tongdaxing.xchat_core.bean.im.RedPacketAttachment;
import com.tongdaxing.xchat_core.bean.im.nim.SysMsgNewFansAttachment;
import com.tongdaxing.xchat_core.bean.redpacket.RedPacketInfoV2;
import com.tongdaxing.xchat_core.nim.uinfo.RobotChecker;
import com.tongdaxing.xchat_core.nim.uinfo.UserInfoHelper;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import h9.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/netease/nimlib/sdk/msg/model/RecentContact;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class PrivateChatListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    private final kotlin.f a;

    public PrivateChatListAdapter() {
        super(0, 1, 0);
    }

    public PrivateChatListAdapter(java.util.List p0) {
        super(R.layout.item_private_chat, p0);
        PrivateChatListAdapter$_systemFlag$2 p0 = new PrivateChatListAdapter$_systemFlag$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.a = p0;
    }

    public PrivateChatListAdapter(java.util.List p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super(0);
    }

    public static final android.content.Context g(com.kiyo.mobile.ui.message.adapter.PrivateChatListAdapter p0) {
        return p0.mContext;
    }

    private final String i(com.netease.nimlib.sdk.msg.model.RecentContact p0) {
        MsgTypeEnum v0 = p0.getMsgType();
        if (v0 == MsgTypeEnum.text) {
            String p0 = p0.getContent();
            t.e(p0, "getContent(...)");
            return p0;
        }
        MsgTypeEnum v0 = p0.getMsgType();
        if (v0 == MsgTypeEnum.tip) {
            String p0 = this.j(0, p0);
            return p0;
        }
        MsgAttachment v0 = p0.getAttachment();
        if (v0 != 0) {
            MsgAttachment v0 = p0.getAttachment();
            String p0 = this.j(v0, p0);
            return p0;
        }
        return "";
    }

    private final String j(com.netease.nimlib.sdk.msg.attachment.MsgAttachment p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        MsgTypeEnum v0 = p1.getMsgType();
        if (v0 == 0) {
        } else {
            int v0 = -1.ordinal();
        }
        switch (PrivateChatListAdapter$a.a[v0]) {
            case 1: /* branch -> @0x11f */ break;
            case 2: /* branch -> @0x103 */ break;
            case 3: /* branch -> @0xe7 */ break;
            case 4: /* branch -> @0xcb */ break;
            case 5: /* branch -> @0xaf */ break;
            case 6: /* branch -> @0x92 */ break;
            case 7: /* branch -> @0x75 */ break;
            case 8: /* branch -> @0x57 */ break;
            case 9: /* branch -> @0x3a */ break;
            case 10: /* branch -> @0x3a */ break;
            case 11: /* branch -> @0x34 */ break;
        }
        String p0 = this.mContext.getString(R.string.custom_msg);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("]");
        String p0 = p1.toString();
        String p0 = this.k(p0);
        String p0 = this.mContext.getString(R.string.robot_msg);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("]");
        String p0 = p1.toString();
        String p0 = p1.getContactId();
        String v0 = p1.getFromAccount();
        MsgAttachment p1 = p1.getAttachment();
        t.d(p1, "null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = TeamNotificationHelper.getTeamNotificationText(p0, v0, ((NotificationAttachment) p1));
        t.e(p0, "getTeamNotificationText(...)");
        String p0 = this.mContext.getString(R.string.inform);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = this.mContext.getString(R.string.file);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = this.mContext.getString(R.string.position);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = this.mContext.getString(R.string.msg_type_audio);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = this.mContext.getString(R.string.video);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = this.mContext.getString(R.string.msg_type_image);
        StringBuilder p1 = new StringBuilder();
        p1.append("[");
        p1.append(p0);
        p1.append("null cannot be cast to non-null type com.netease.nimlib.sdk.msg.attachment.NotificationAttachment");
        String p0 = p1.toString();
        String p0 = p1.getContent();
        t.e(p0, "getContent(...)");
        return p0;
    }

    private final String k(com.netease.nimlib.sdk.msg.attachment.MsgAttachment p0) {
        if (p0 == 0) {
            return "";
        }
        if ((p0 instanceof SysMsgNewFansAttachment) != 0) {
            String p0 = ((SysMsgNewFansAttachment) p0).getNick();
            String v0 = this.mContext.getString(R.string.attention_you);
            StringBuilder v1 = new StringBuilder();
            v1.append(p0);
            v1.append(" ");
            v1.append(v0);
            String v0 = v1.toString();
        } else {
            if ((" " instanceof CustomAttachment) != 0) {
                String v0 = this.m(((CustomAttachment) " "));
            } else {
                if ((((CustomAttachment) " ") instanceof AudioAttachment) != 0) {
                    String p0 = this.mContext.getString(R.string.msg_type_audio);
                    StringBuilder v0 = new StringBuilder();
                    v0.append("[");
                    v0.append(p0);
                    v0.append("]");
                    String v0 = v0.toString();
                }
            }
        }
        return v0;
    }

    private final android.graphics.drawable.Drawable l() {
        Object v0 = this.a.getValue();
        return ((Drawable) v0);
    }

    private final String m(com.tongdaxing.xchat_core.bean.im.CustomAttachment p0) {
        int v0 = p0.getFirst();
        if (v0 != 3) {
            if (v0 != 6) {
                if (v0 != 13) {
                    if (v0 != 10) {
                        if (v0 != 11) {
                            if (v0 != 157) {
                                if (v0 != 158) {
                                } else {
                                String p0 = this.mContext.getString(R.string.invite_guild_msg);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("[");
                                v0.append(p0);
                                v0.append("]");
                                String p0 = v0.toString();
                                String p0 = this.mContext.getString(R.string.room_invite);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("[");
                                v0.append(p0);
                                v0.append("]");
                                String p0 = v0.toString();
                                return p0;
                                t.d(p0, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.RedPacketAttachment");
                                RedPacketInfoV2 p0 = ((RedPacketAttachment) p0).getRedPacketInfo();
                                if (p0 == 0) {
                                String p0 = this.mContext.getString(R.string.msg_you_receive_red_package);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("[");
                                v0.append(p0);
                                v0.append("]");
                                String p0 = v0.toString();
                                return p0;
                                }
                                String v0 = this.mContext.getString(R.string.msg_you_receive);
                                String p0 = p0.getPacketName();
                                String v1 = this.mContext.getString(R.string.msg_red_package);
                                StringBuilder v4 = new StringBuilder();
                                v4.append("[");
                                v4.append(v0);
                                v4.append(p0);
                                v4.append(v1);
                                v4.append("]");
                                String p0 = v4.toString();
                                t.d(p0, "null cannot be cast to non-null type com.tongdaxing.xchat_core.bean.im.NoticeAttachment");
                                String p0 = ((NoticeAttachment) p0).getTitle();
                                t.e(p0, "getTitle(...)");
                                String p0 = this.mContext.getString(R.string.msg_you_get_lucky);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("[");
                                v0.append(p0);
                                v0.append("]");
                                String p0 = v0.toString();
                                String p0 = this.mContext.getString(R.string.ta_online_tip);
                                t.e(p0, "getString(...)");
                                String p0 = this.mContext.getString(R.string.gift);
                                StringBuilder v0 = new StringBuilder();
                                v0.append("[");
                                v0.append(p0);
                                v0.append("]");
                                String p0 = v0.toString();
                                }
                                return p0;
                            }
                        }
                    }
                }
            }
        }
    }

    private final String n(int p0) {
        if (p0 > 99) {
        } else {
            String p0 = String.valueOf("99+");
        }
        return p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.h(p0, ((RecentContact) p1));
    }

    protected void h(com.chad.library.adapter.base.BaseViewHolder p0, com.netease.nimlib.sdk.msg.model.RecentContact p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        UserInfoProvider v0 = NimUIKit.getUserInfoProvider();
        String v1 = p1.getContactId();
        UserInfo v0 = v0.getUserInfo(v1);
        View v1 = p0.getView(R.id.iv_avatar);
        if (v0 != 0) {
            String v0 = v0.getAvatar();
        } else {
        }
        h.h(((ImageView) v1), 0, 1, 0, 0, 12, 0);
        View v0 = p0.getView(R.id.tv_gift_name);
        String v2 = p1.getContactId();
        SessionTypeEnum v3 = p1.getSessionType();
        String v2 = UserInfoHelper.getUserTitleName(v2, v3);
        ((AppCompatTextView) v0).setText(v2);
        t.c(((AppCompatTextView) v0));
        String v2 = p1.getContactId();
        boolean v2 = RobotChecker.isRobotUid(v2);
        if (v2 != 0) {
            Drawable v1 = this.l();
        }
        c.g(((AppCompatTextView) v0), v1);
        String v1 = this.i(p1);
        p0.setText(R.id.tv_content, v1);
        long v0 = p1.getTime();
        String v0 = TimeUtils.getTimeShowString(v0, v1, 1);
        p0.setText(R.id.tv_time, v0);
        int v0 = p1.getUnreadCount();
        if (v0 > 0) {
        } else {
        }
        BaseViewHolder v2 = p0.setGone(R.id.dt_unread_count, 0);
        String v0 = this.n(v0);
        v2.setText(R.id.dt_unread_count, v0);
        long v0 = p1.getTag();
        if (Double.compare((v0 & 1), 0) == 0) {
        } else {
        }
        p0.itemView.setBackgroundResource(R.drawable.nim_recent_contact_sticky_selecter);
    }

    // === Inner / Anonymous Class: PrivateChatListAdapter$a ===
    // Source file: SourceFile
    public abstract class PrivateChatListAdapter$a {
        public static final int[] a;

        static {
            MsgTypeEnum[] v0 = MsgTypeEnum.values();
            try {
                int v1 = MsgTypeEnum.text.ordinal();
                new int[][v0.length][v1] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v1 = MsgTypeEnum.image.ordinal();
                    new int[][v0.length][v1] = 2;
                }
                catch (NoSuchFieldError e) {
                    try {
                        int v1 = MsgTypeEnum.video.ordinal();
                        new int[][v0.length][v1] = 3;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v1 = MsgTypeEnum.audio.ordinal();
                            new int[][v0.length][v1] = 4;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = MsgTypeEnum.location.ordinal();
                                new int[][v0.length][v1] = 5;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = MsgTypeEnum.file.ordinal();
                                    new int[][v0.length][v1] = 6;
                                }
                                catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = MsgTypeEnum.tip.ordinal();
                                    new int[][v0.length][v1] = 7;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = MsgTypeEnum.notification.ordinal();
                                    new int[][v0.length][v1] = 8;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = MsgTypeEnum.avchat.ordinal();
                                    new int[][v0.length][v1] = 9;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = MsgTypeEnum.robot.ordinal();
                                    new int[][v0.length][v1] = 10;
                                    }
                                    catch (NoSuchFieldError e) {
                                    try {
                                    int v1 = MsgTypeEnum.custom.ordinal();
                                    new int[][v0.length][v1] = 11;
                                    }
                                    catch (NoSuchFieldError e) {
                                    PrivateChatListAdapter$a.a = new int[][v0.length];
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}
