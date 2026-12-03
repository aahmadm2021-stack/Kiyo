package com.onesignal;

import android.app.job.JobService;

// Source file: SourceFile
public class SyncJobService extends android.app.job.JobService {
    public SyncJobService() {
        super();
    }

    public boolean onStartJob(android.app.job.JobParameters p0) {
        OSSyncService v0 = OSSyncService.getInstance();
        OSSyncService$LollipopSyncRunnable v1 = new OSSyncService$LollipopSyncRunnable(this, p0);
        v0.doBackgroundSync(this, v1);
        return 1;
    }

    public boolean onStopJob(android.app.job.JobParameters p0) {
        OSSyncService p0 = OSSyncService.getInstance();
        boolean p0 = p0.stopSyncBgThread();
        StringBuilder v1 = new StringBuilder();
        v1.append("SyncJobService onStopJob called, system conditions not available reschedule: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        return p0;
    }

}