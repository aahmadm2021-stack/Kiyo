package com.kiyo.mobile.room.avroom.fragment.base;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class l implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment a;
    public final long b;
    public final int c;
    public final String d;

    public l(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1, int p2, String p3) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p3;
        this.d = p4;
    }

    public final void a() {
        BaseRoomDetailFragment.m4(this.a, this.b, v2, this.c, this.d);
    }

    public void onCancel() {
        j.a(this);
    }

}