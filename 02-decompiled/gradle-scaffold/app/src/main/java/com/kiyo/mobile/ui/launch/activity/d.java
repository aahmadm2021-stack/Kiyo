package com.kiyo.mobile.ui.launch.activity;

// Source file: SourceFile
public final class d implements Runnable {
    public final com.kiyo.mobile.ui.launch.activity.SplashActivity a;
    public final android.content.Intent b;

    public d(com.kiyo.mobile.ui.launch.activity.SplashActivity p0, android.content.Intent p1) {
        super();
        this.a = p0;
        this.b = p1;
    }

    public final void run() {
        SplashActivity.t1(this.a, this.b);
    }

}