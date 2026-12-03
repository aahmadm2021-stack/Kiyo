package com.kiyo.mobile.holder;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.uinfo.UserService;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.netease.nimlib.sdk.uinfo.model.UserInfo;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.im.OpenRoomNotiAttachment;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import h9.h;
import j9.c;

// Source file: SourceFile
public class MsgViewHolderOnline extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase {
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView avatar;
    private android.widget.LinearLayout container;
    private androidx.appcompat.widget.AppCompatTextView nick;

    public MsgViewHolderOnline(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    static com.netease.nimlib.sdk.msg.model.IMMessage access$000(com.kiyo.mobile.holder.MsgViewHolderOnline p0) {
        return p0.message;
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        if (((OpenRoomNotiAttachment) v0) != 0) {
            String v1 = ((OpenRoomNotiAttachment) v0).getNick();
            boolean v1 = StringUtils.isEmpty(v1);
            if (v1 == 0) {
                StringBuilder v4 = new StringBuilder();
                String v5 = ((OpenRoomNotiAttachment) v0).getNick();
                v4.append(v5);
                v4.append(" ");
                Resources v3 = this.context.getResources();
                String v2 = v3.getString(R.string.im_online_tip);
                v4.append(v2);
                String v2 = v4.toString();
                this.nick.setText(v2);
                String v0 = ((OpenRoomNotiAttachment) v0).getAvatar();
                h.e(this.avatar, v0);
            } else {
                Object v1 = NIMClient.getService(UserService.class);
                long v4 = v0.getUid();
                String v0 = String.valueOf(v4, v5);
                NimUserInfo v0 = ((UserService) v1).getUserInfo(v0);
                if (v0 != 0) {
                    StringBuilder v4 = new StringBuilder();
                    String v5 = v0.getName();
                    v4.append(v5);
                    v4.append(v3);
                    Resources v3 = this.context.getResources();
                    String v2 = v3.getString(v2);
                    v4.append(v2);
                    String v2 = v4.toString();
                    this.nick.setText(v2);
                    String v0 = v0.getAvatar();
                    h.I(this.avatar, v0);
                }
            }
            MsgViewHolderOnline$1 v1 = new MsgViewHolderOnline$1(this);
            this.container.setOnClickListener(v1);
        }
    }

    protected int getContentResId() {
        return R.layout.layout_msg_view_holder_online;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.avatar);
        this.avatar = ((RecycledImageView) v0);
        View v0 = this.findViewById(R.id.nick);
        this.nick = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.layout_container);
        this.container = ((LinearLayout) v0);
    }

    // === Inner / Anonymous Class: MsgViewHolderOnline$1 ===
    // Source file: SourceFile
    class MsgViewHolderOnline$1 extends j9.c {
        final com.kiyo.mobile.holder.MsgViewHolderOnline this$0;

        MsgViewHolderOnline$1(com.kiyo.mobile.holder.MsgViewHolderOnline p0) {
            this.this$0 = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            IMMessage v0 = MsgViewHolderOnline.access$000(this.this$0);
            MsgAttachment v0 = v0.getAttachment();
            Context p0 = p0.getContext();
            long v1 = ((OpenRoomNotiAttachment) v0).getUid();
            int v3 = ((OpenRoomNotiAttachment) v0).getRoomType();
            String v0 = ((OpenRoomNotiAttachment) v0).getAvatar();
            p.k(p0, v1, v2, v3, v0);
        }

    }
}
