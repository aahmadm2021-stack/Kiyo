package com.kiyo.mobile.ui.web.js;

// Source file: SourceFile
public final class g implements Runnable {
    public final com.kiyo.mobile.ui.web.js.JSInterface a;

    public g(com.kiyo.mobile.ui.web.js.JSInterface p0) {
        super();
        this.a = p0;
    }

    public final void run() {
        JSInterface.f(this.a);
    }

}