package com.kiyo.mobile.ui.me.user.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class c implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity a;
    public final String b;

    public c(com.kiyo.mobile.ui.me.user.activity.GiftWallStateEditActivity p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        GiftWallStateEditActivity.l1(this.a, this.b);
    }

    public void onCancel() {
        j.a(this);
    }

}