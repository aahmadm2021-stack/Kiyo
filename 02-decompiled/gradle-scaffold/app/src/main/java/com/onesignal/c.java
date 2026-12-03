package com.onesignal;

import android.app.job.JobScheduler;

// Source file: SourceFile
public abstract class c {
    public static int a(android.app.job.JobScheduler p0, android.app.job.JobInfo p1, android.app.job.JobWorkItem p2) {
        int p0 = p0.enqueue(p1, p2);
        return p0;
    }

}