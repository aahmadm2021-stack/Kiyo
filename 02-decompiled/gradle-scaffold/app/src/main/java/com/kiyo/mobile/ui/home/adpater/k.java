package com.kiyo.mobile.ui.home.adpater;

// Source file: SourceFile
public final class k implements com.chad.library.adapter.base.BaseQuickAdapter$SpanSizeLookup {
    public final com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter a;

    public k(com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter p0) {
        super();
        this.a = p0;
    }

    public final int getSpanSize(androidx.recyclerview.widget.GridLayoutManager p0, int p1) {
        int p0 = LiveStreamRecyclerAdapter.g(this.a, p0, p1);
        return p0;
    }

}