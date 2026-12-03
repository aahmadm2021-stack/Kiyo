package com.kiyo.mobile.ui.me.shopping.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class d implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity a;
    public final String b;
    public final com.tongdaxing.xchat_core.bean.user.DressUpInfo c;

    public d(com.kiyo.mobile.ui.me.shopping.activity.GiveAwayGoodsActivity p0, String p1, com.tongdaxing.xchat_core.bean.user.DressUpInfo p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void a() {
        GiveAwayGoodsActivity.n1(this.a, this.b, this.c);
    }

    public void onCancel() {
        j.a(this);
    }

}