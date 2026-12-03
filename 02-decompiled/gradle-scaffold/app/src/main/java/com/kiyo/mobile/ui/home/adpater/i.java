package com.kiyo.mobile.ui.home.adpater;

// Source file: SourceFile
public final class i implements com.chad.library.adapter.base.BaseQuickAdapter$SpanSizeLookup {
    public final com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter a;

    public i(com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter p0) {
        super();
        this.a = p0;
    }

    public final int getSpanSize(androidx.recyclerview.widget.GridLayoutManager p0, int p1) {
        int p0 = LivePagerAttentionAdapter.g(this.a, p0, p1);
        return p0;
    }

}