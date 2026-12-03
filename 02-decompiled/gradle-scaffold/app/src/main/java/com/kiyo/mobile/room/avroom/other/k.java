package com.kiyo.mobile.room.avroom.other;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class k implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final long a;
    public final String b;
    public final String c;

    public k(long p0, String p1, String p2) {
        super();
        this.a = p0;
        this.b = p2;
        this.c = p3;
    }

    public final void a() {
        ButtonItemFactory.a(this.a, v1, this.b, this.c);
    }

    public void onCancel() {
        j.a(this);
    }

}