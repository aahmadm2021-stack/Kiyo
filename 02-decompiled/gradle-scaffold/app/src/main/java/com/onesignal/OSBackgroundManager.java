package com.onesignal;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public class OSBackgroundManager {
    public OSBackgroundManager() {
        super();
    }

    public final void runRunnableOnThread(Runnable p0, String p1) {
        t.f(p0, "runnable");
        t.f(p1, "threadName");
        boolean v0 = OSUtils.isRunningOnMainThread();
        if (v0 != 0) {
            Thread v0 = new Thread(p0, p1);
            v0.start();
        } else {
            p0.run();
        }
    }

}