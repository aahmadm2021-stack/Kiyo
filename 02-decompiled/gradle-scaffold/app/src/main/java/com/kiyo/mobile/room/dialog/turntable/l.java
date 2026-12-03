package com.kiyo.mobile.room.dialog.turntable;

// Source file: SourceFile
public final class l implements Runnable {
    public final com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails a;
    public final com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog b;

    public l(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0, com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        TurntableGameDialog.a4(this.a, this.b);
    }

}