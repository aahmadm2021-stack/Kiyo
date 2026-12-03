package com.kiyo.mobile.ui.home.adpater;

// Source file: SourceFile
public final class e implements android.view.View$OnClickListener {
    public final com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter a;
    public final int b;
    public final com.tongdaxing.xchat_core.bean.home.TabInfo c;

    public e(com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter p0, int p1, com.tongdaxing.xchat_core.bean.home.TabInfo p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void onClick(android.view.View p0) {
        HomeMagicIndicatorAdapter.h(this.a, this.b, this.c, p0);
    }

}