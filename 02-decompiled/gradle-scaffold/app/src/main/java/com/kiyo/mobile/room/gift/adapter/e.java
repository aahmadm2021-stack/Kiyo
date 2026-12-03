package com.kiyo.mobile.room.gift.adapter;

// Source file: SourceFile
public final class e implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter a;
    public final com.tongdaxing.xchat_core.bean.gift.GiftInfo b;
    public final int c;

    public e(com.kiyo.mobile.room.gift.adapter.GiftPagerListItemAdapter p0, com.tongdaxing.xchat_core.bean.gift.GiftInfo p1, int p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onClick(android.view.View p0) {
        GiftPagerListItemAdapter.f(this.a, this.b, this.c, p0);
    }

}