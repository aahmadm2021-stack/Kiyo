package com.kiyo.mobile.ui.me.user.activity;

// Source file: SourceFile
public final class p implements com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public final com.kiyo.mobile.ui.me.user.activity.UserInfoActivity a;

    public p(com.kiyo.mobile.ui.me.user.activity.UserInfoActivity p0) {
        super();
        this.a = p0;
    }

    public final void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        UserInfoActivity.t1(this.a, p0, p1, p2);
    }

}