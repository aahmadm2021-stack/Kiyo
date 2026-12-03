package com.onesignal;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public class BackgroundRunnable implements Runnable {
    public BackgroundRunnable() {
        super();
    }

    public void run() {
        Thread v0 = Thread.currentThread();
        t.e(v0, "Thread.currentThread()");
        v0.setPriority(10);
    }

}