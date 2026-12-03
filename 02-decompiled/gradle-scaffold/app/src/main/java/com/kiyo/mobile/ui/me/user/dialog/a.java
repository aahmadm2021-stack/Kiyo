package com.kiyo.mobile.ui.me.user.dialog;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class a implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog a;
    public final com.tongdaxing.xchat_core.bean.couple.CoupleInfo b;
    public final int c;

    public a(com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog p0, com.tongdaxing.xchat_core.bean.couple.CoupleInfo p1, int p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public final void a() {
        CoupleListDialog.t4(this.a, this.b, this.c);
    }

    public void onCancel() {
        j.a(this);
    }

}