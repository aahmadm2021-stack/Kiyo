package com.kiyo.mobile.ui.search;

// Source file: SourceFile
public final class d implements com.tongdaxing.xchat_core.callback.BaseAdapterItemListener {
    public final com.kiyo.mobile.ui.search.SearchActivity a;

    public d(com.kiyo.mobile.ui.search.SearchActivity p0) {
        super();
        this.a = p0;
    }

    public final void onItemClick(int p0) {
        SearchActivity.p1(this.a, p0);
    }

}