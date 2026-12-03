package com.kiyo.mobile.room.avroom.other;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class c implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final String a;

    public c(String p0) {
        super();
        this.a = p0;
    }

    public final void a() {
        ButtonItemFactory.e(this.a);
    }

    public void onCancel() {
        j.a(this);
    }

}