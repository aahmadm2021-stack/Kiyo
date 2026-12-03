package com.kiyo.mobile.ui.home.fragment.rank.base;

// Source file: SourceFile
public final class d implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.chad.library.adapter.base.BaseQuickAdapter a;
    public final com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment b;

    public d(com.chad.library.adapter.base.BaseQuickAdapter p0, com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        LazyRankItemFragment.Y3(this.a, this.b, p0, p1, p2);
    }

}