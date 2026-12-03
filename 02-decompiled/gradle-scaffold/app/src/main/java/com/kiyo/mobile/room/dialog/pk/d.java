package com.kiyo.mobile.room.dialog.pk;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class d implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog a;
    public final com.tongdaxing.xchat_core.bean.home.HomeRoom b;

    public d(com.kiyo.mobile.room.dialog.pk.PkPreparedStartDialog p0, com.tongdaxing.xchat_core.bean.home.HomeRoom p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        PkPreparedStartDialog.t4(this.a, this.b);
    }

    public void onCancel() {
        j.a(this);
    }

}