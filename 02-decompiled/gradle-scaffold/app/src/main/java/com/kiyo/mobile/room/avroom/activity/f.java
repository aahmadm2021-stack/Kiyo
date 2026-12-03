package com.kiyo.mobile.room.avroom.activity;

import com.tongdaxing.erban.libcommon.widget.dialog.j;

// Source file: SourceFile
public final class f implements com.tongdaxing.erban.libcommon.widget.dialog.i$c {
    public final com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity a;
    public final java.io.File b;

    public f(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, java.io.File p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void a() {
        CustomRoomBackgroundActivity.p1(this.a, this.b);
    }

    public void onCancel() {
        j.a(this);
    }

}