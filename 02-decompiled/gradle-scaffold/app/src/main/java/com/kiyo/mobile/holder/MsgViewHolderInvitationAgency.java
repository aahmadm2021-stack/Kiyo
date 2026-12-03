package com.kiyo.mobile.holder;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.collection.a;
import androidx.collection.g;
import androidx.core.content.a;
import com.kiyo.mobile.R;
import com.netease.nim.uikit.NimUIKit;
import com.netease.nim.uikit.session.activity.PersonalChatDelegate;
import com.netease.nim.uikit.session.viewholder.MsgViewHolderBase;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment;
import h9.h;
import java.util.Map;

// Source file: SourceFile
public class MsgViewHolderInvitationAgency extends com.netease.nim.uikit.session.viewholder.MsgViewHolderBase {
    private androidx.appcompat.widget.AppCompatTextView btnCancel;
    private androidx.appcompat.widget.AppCompatTextView btnEnter;
    private androidx.appcompat.widget.AppCompatTextView btnOk;
    private androidx.appcompat.widget.AppCompatImageView ivAvatar;
    private androidx.appcompat.widget.AppCompatTextView tvNick;
    private androidx.appcompat.widget.AppCompatTextView tvReject;

    public MsgViewHolderInvitationAgency(com.netease.nim.uikit.common.ui.recyclerview.adapter.BaseMultiItemFetchLoadAdapter p0) {
        super(p0);
    }

    public static void f(com.kiyo.mobile.holder.MsgViewHolderInvitationAgency p0, com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment p1, android.view.View p2) {
        p0.lambda$bindContentView$0(p1, p2);
    }

    public static void g(com.kiyo.mobile.holder.MsgViewHolderInvitationAgency p0, android.view.View p1) {
        p0.lambda$bindContentView$1(p1);
    }

    public static void h(com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment p0, android.view.View p1) {
        MsgViewHolderInvitationAgency.lambda$bindContentView$2(p0, p1);
    }

    private void lambda$bindContentView$0(com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment p0, android.view.View p1) {
        PersonalChatDelegate p1 = NimUIKit.getPersonalChatDelegate();
        if (p1 != 0) {
            PersonalChatDelegate v0 = NimUIKit.getPersonalChatDelegate();
            long v1 = p0.getLaborUnionId();
            long v3 = p0.getPresidentUid();
            v0.personalChatDelegateInviteAgencySelected(v1, v2, v3, v4, this.message);
        }
    }

    private void lambda$bindContentView$1(android.view.View p0) {
        this.updateImMessage(this.message);
    }

    private static void lambda$bindContentView$2(com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment p0, android.view.View p1) {
        PersonalChatDelegate p1 = NimUIKit.getPersonalChatDelegate();
        if (p1 != 0) {
            PersonalChatDelegate p1 = NimUIKit.getPersonalChatDelegate();
            long v0 = p0.getLaborUnionId();
            p1.personalChatDelegateEnterAgency(v0, v1);
        }
    }

    private void updateImMessage(com.netease.nimlib.sdk.msg.model.IMMessage p0) {
        a v0 = new a(1);
        Integer v1 = Integer.valueOf(3);
        v0.put("status", v1);
        p0.setLocalExtension(v0);
        Object v0 = NIMClient.getService(MsgService.class);
        ((MsgService) v0).updateIMMessage(p0);
        this.refresh();
    }

    protected void bindContentView() {
        MsgAttachment v0 = this.message.getAttachment();
        String v2 = ((AgencyInviteAttachment) v0).getLaborUnionAvatar();
        h.H(this.ivAvatar, v2, R.dimen.dp_6, 120, 120);
        String v2 = ((AgencyInviteAttachment) v0).getLaborUnionName();
        this.tvNick.setText(v2);
        Map v1 = this.message.getLocalExtension();
        if (v1 != 0) {
            boolean v4 = v1.containsKey("status");
            if (v4 != 0) {
                Object v1 = v1.get("status");
                int v1 = ((Integer) v1).intValue();
            } else {
            }
            boolean v3 = this.isReceivedMessage();
            if (v3 != 0) {
                int v6 = a.getColor(this.context, R.color.color_ff2b2c40);
                this.tvNick.setTextColor(v6);
                int v6 = a.getColor(this.context, R.color.color_666666);
                this.tvReject.setTextColor(v6);
                if (0 == 0) {
                    this.btnOk.setVisibility(0);
                    this.btnCancel.setVisibility(0);
                    this.btnEnter.setVisibility(8);
                    String v2 = this.context.getString(R.string.invite_join_guild);
                    this.tvReject.setText(v2);
                } else {
                    if (this.tvReject == 1) {
                        this.btnOk.setVisibility(8);
                        this.btnCancel.setVisibility(8);
                        this.btnEnter.setVisibility(v2);
                        String v2 = this.context.getString(R.string.join_guild);
                        this.tvReject.setText(v2);
                        String v2 = this.context.getString(R.string.enter_the_guild);
                        this.btnEnter.setText(v2);
                        this.btnEnter.setEnabled(1);
                    } else {
                        if (this.btnEnter != 2) {
                            if (this.btnEnter == 3) {
                                this.btnOk.setVisibility(8);
                                this.btnCancel.setVisibility(8);
                                this.btnEnter.setVisibility(v2);
                                if (this.btnEnter == 2) {
                                } else {
                                }
                                String v1 = this.context.getString(R.string.reject_invite);
                                this.tvReject.setText(v1);
                                String v3 = this.context.getString(R.string.disagree);
                                this.btnEnter.setText(v3);
                                this.btnEnter.setEnabled(v2);
                                int v3 = a.getColor(this.context, R.color.white);
                                this.tvNick.setTextColor(v3);
                                int v3 = a.getColor(this.context, R.color.white);
                                this.tvReject.setTextColor(v3);
                                this.btnEnter.setEnabled(v2);
                                this.btnOk.setVisibility(this.context);
                                this.btnCancel.setVisibility(this.context);
                                this.btnEnter.setVisibility(v2);
                                this.btnEnter.setText(R.string.invited_guild);
                                String v2 = this.context.getString(R.string.disagree);
                                this.tvReject.setText(v2);
                            }
                            a v2 = new a(this, ((AgencyInviteAttachment) v0));
                            this.btnOk.setOnClickListener(v2);
                            b v2 = new b(this);
                            this.btnCancel.setOnClickListener(v2);
                            c v2 = new c(((AgencyInviteAttachment) v0));
                            this.btnEnter.setOnClickListener(v2);
                        }
                    }
                }
            }
        }
    }

    protected int getContentResId() {
        return R.layout.nim_message_item_invite_anchor;
    }

    protected void inflateContentView() {
        View v0 = this.findViewById(R.id.iv_avatar);
        this.ivAvatar = ((AppCompatImageView) v0);
        View v0 = this.findViewById(R.id.btn_ok);
        this.btnOk = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.btn_cancel);
        this.btnCancel = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.btn_enter);
        this.btnEnter = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.tv_reject);
        this.tvReject = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.nick_text_view);
        this.tvNick = ((AppCompatTextView) v0);
    }

}