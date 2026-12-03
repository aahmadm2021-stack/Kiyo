package com.kiyo.mobile.ui.me.user.activity;

// Source file: SourceFile
public final class z implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity a;
    public final com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter b;

    public z(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0, com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        UserInfoActivity.p1(this.a, this.b, p0, p1, p2);
    }

}