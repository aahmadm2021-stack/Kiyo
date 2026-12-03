package com.kiyo.mobile.holder;

// Source file: SourceFile
public final class d implements android.view.View$OnClickListener {
    public final com.tongdaxing.xchat_core.bean.im.ShareFansAttachment a;

    public d(com.tongdaxing.xchat_core.bean.im.ShareFansAttachment p0) {
        super();
        this.a = p0;
    }

    public final void onClick(android.view.View p0) {
        MsgViewHolderInvitationFans.f(this.a, p0);
    }

}