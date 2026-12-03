package com.onesignal;

import android.os.SystemClock;

// Source file: SourceFile
public class OSTimeImpl implements com.onesignal.OSTime {
    public OSTimeImpl() {
        super();
    }

    public long getCurrentTimeMillis() {
        long v0 = System.currentTimeMillis();
        return v0;
    }

    public long getElapsedRealtime() {
        long v0 = SystemClock.elapsedRealtime();
        return v0;
    }

}