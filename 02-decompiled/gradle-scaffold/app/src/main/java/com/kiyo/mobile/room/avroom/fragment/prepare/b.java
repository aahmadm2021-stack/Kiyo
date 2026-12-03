package com.kiyo.mobile.room.avroom.fragment.prepare;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class b implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment a;
    public final long b;

    public b(com.kiyo.mobile.room.avroom.fragment.prepare.LivePreviewFragment p0, long p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        LivePreviewFragment.X3(this.a, this.b, v2);
    }

    public void onCancel() {
        j.a(this);
    }

}