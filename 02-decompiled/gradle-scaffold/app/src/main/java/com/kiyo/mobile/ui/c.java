package com.kiyo.mobile.ui;

// Source file: SourceFile
public final class c implements android.os.MessageQueue$IdleHandler {
    public final com.kiyo.mobile.ui.MainActivity a;

    public c(com.kiyo.mobile.ui.MainActivity p0) {
        super();
        this.a = p0;
    }

    public final boolean queueIdle() {
        boolean v0 = MainActivity.s1(this.a);
        return v0;
    }

}