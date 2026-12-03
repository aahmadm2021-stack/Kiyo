package com.kiyo.mobile.room.avroom.fragment.base;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class f0 implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment a;
    public final long b;

    public f0(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        BaseRoomDetailFragment.P3(this.a, this.b, v2);
    }

    public void onCancel() {
        j.a(this);
    }

}