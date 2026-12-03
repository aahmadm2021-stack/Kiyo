package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class i implements Runnable {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;
    public final String b;

    public i(com.kiyo.mobile.ui.web.js.JSInterface p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        JSInterface.b(this.a, this.b);
    }

}