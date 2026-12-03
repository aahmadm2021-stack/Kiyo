package com.kiyo.mobile.ui.me.user.adapter;

// Source file: SourceFile
public final class a implements com.chad.library.adapter.base.BaseQuickAdapter$SpanSizeLookup {
    public final com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter a;

    public a(com.kiyo.mobile.ui.me.user.adapter.GiftWallAdapter p0) {
        super();
        this.a = p0;
    }

    public final int getSpanSize(androidx.recyclerview.widget.GridLayoutManager p0, int p1) {
        int p0 = GiftWallAdapter.g(this.a, p0, p1);
        return p0;
    }

}