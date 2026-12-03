package com.kiyo.mobile.ui.login.activity;

// Source file: SourceFile
public final class o implements Runnable {
    public final com.juxiao.androidx.international.widget.video.FixedTextureView a;
    public final com.kiyo.mobile.ui.login.activity.LoginActivity b;

    public o(com.juxiao.androidx.international.widget.video.FixedTextureView p0, com.kiyo.mobile.ui.login.activity.LoginActivity p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        LoginActivity.u1(this.a, this.b);
    }

}