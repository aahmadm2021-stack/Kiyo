package com.kiyo.mobile.ui.me.user.activity;

// Source file: SourceFile
public final class b0 implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter a;
    public final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity b;

    public b0(com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p0, com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        UserInfoActivity.O1(this.a, this.b, p0, p1, p2);
    }

}