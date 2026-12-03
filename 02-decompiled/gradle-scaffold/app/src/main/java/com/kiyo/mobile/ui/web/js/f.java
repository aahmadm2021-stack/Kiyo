package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class f implements Runnable {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;
    public final String b;

    public f(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        JSInterface.h(this.a, this.b);
    }

}