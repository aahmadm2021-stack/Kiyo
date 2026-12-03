package com.kiyo.mobile.room.gift.adapter;

// Source file: SourceFile
public final class a implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter a;
    public final com.tongdaxing.xchat_core.bean.room.MicMemberInfo b;
    public final com.chad.library.adapter.base.BaseViewHolder c;

    public a(com.kiyo.mobile.room.gift.adapter.GiftAvatarAdapter p0, com.tongdaxing.xchat_core.bean.room.MicMemberInfo p1, com.chad.library.adapter.base.BaseViewHolder p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onClick(android.view.View p0) {
        GiftAvatarAdapter.g(this.a, this.b, this.c, p0);
    }

}