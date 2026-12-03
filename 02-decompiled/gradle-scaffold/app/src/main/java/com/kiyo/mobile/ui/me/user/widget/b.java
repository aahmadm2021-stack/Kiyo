package com.kiyo.mobile.ui.me.user.widget;

// Source file: SourceFile
public final class b implements android.view.View$OnClickListener {
    public final android.content.Context a;
    public final com.kiyo.mobile.ui.me.user.widget.SupporterRankView b;

    public b(android.content.Context p0, com.kiyo.mobile.ui.me.user.widget.SupporterRankView p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onClick(android.view.View p0) {
        SupporterRankView.m(this.a, this.b, p0);
    }

}