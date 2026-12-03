package com.kiyo.mobile.holder;

// Source file: SourceFile
public final class a implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.holder.MsgViewHolderInvitationAgency a;
    public final com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment b;

    public a(com.kiyo.mobile.holder.MsgViewHolderInvitationAgency p0, com.tongdaxing.xchat_core.bean.im.AgencyInviteAttachment p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick(android.view.View p0) {
        MsgViewHolderInvitationAgency.f(this.a, this.b, p0);
    }

}