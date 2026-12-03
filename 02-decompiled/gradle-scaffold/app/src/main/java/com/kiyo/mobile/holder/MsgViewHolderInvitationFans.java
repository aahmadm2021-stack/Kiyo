package com.kiyo.mobile.holder;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.xchat_core.bean.im.ShareFansAttachment;
import h9.h;

// Source file: SourceFile
public class MsgViewHolderInvitationFans extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase {
    private android.view.View bg;
    protected androidx.appcompat.widget.AppCompatTextView bodyTextView;
    private androidx.appcompat.widget.AppCompatImageView imageViewIcon;

    public MsgViewHolderInvitationFans(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    public static void f(com.tongdaxing.xchat_core.bean.im.ShareFansAttachment p0, android.view.View p1) {
        MsgViewHolderInvitationFans.lambda$bindContentView$0(p0, p1);
    }

    private static void lambda$bindContentView$0(com.tongdaxing.xchat_core.bean.im.ShareFansAttachment p0, android.view.View p1) {
        Context p1 = p1.getContext();
        long v0 = p0.getRoomUid();
        int v2 = p0.getType();
        String p0 = p0.getAvatar();
        p.k(p1, v0, v1, v2, p0);
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        String v2 = ((ShareFansAttachment) v0).getRoomTitle();
        boolean v2 = TextUtils.isEmpty(v2);
        if (v2 != 0) {
            String v2 = ((ShareFansAttachment) v0).getNick();
        } else {
            String v2 = ((ShareFansAttachment) v0).getRoomTitle();
        }
        this.bodyTextView.setText(v2);
        MovementMethod v2 = LinkMovementMethod.getInstance();
        this.bodyTextView.setMovementMethod(v2);
        this.bodyTextView.setOnLongClickListener(this.longClickListener);
        String v2 = ((ShareFansAttachment) v0).getAvatar();
        h.H(this.imageViewIcon, v2, R.dimen.dp_8, 120, 120);
        d v2 = new d(((ShareFansAttachment) v0));
        this.bg.setOnClickListener(v2);
    }

    protected int getContentResId() {
        return R.layout.nim_message_item_share_fans;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.tv_title);
        this.bodyTextView = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.iv_user_icon);
        this.imageViewIcon = ((AppCompatImageView) v0);
        View v0 = this.findViewById(R.id.ll_bg);
        this.bg = v0;
    }

    protected int leftBackground() {
        return 0;
    }

    protected int rightBackground() {
        return 0;
    }

}