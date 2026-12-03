package com.kiyo.mobile.ui.search;

// Source file: SourceFile
public final class e implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.ui.search.SearchAdapter a;
    public final com.tongdaxing.xchat_core.bean.home.HomeRoom b;
    public final com.chad.library.adapter.base.BaseViewHolder c;

    public e(com.kiyo.mobile.ui.search.SearchAdapter p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1, com.chad.library.adapter.base.BaseViewHolder p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onClick(android.view.View p0) {
        SearchAdapter.g(this.a, this.b, this.c, p0);
    }

}