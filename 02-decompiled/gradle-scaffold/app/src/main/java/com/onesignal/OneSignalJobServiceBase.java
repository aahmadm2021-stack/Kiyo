package com.onesignal;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;

// Source file: SourceFile
abstract class OneSignalJobServiceBase extends android.app.job.JobService {
    OneSignalJobServiceBase() {
        super();
    }

    public boolean onStartJob(android.app.job.JobParameters p0) {
        PersistableBundle v0 = p0.getExtras();
        if (v0 == 0) {
            return 0;
        }
        OneSignalJobServiceBase$1 v1 = new OneSignalJobServiceBase$1(this, this, 0);
        Thread v0 = new Thread(v1, "OS_JOBSERVICE_BASE");
        v0.start();
        return 1;
    }

    public boolean onStopJob(android.app.job.JobParameters p0) {
        return 1;
    }

    abstract void startProcessing(android.app.job.JobService p0, android.app.job.JobParameters p1);

    // === Inner / Anonymous Class: OneSignalJobServiceBase$1 ===
    // Source file: SourceFile
    class OneSignalJobServiceBase$1 implements Runnable {
        final com.onesignal.OneSignalJobServiceBase this$0;
        final android.app.job.JobParameters val$finalJobParameters;
        final android.app.job.JobService val$jobService;

        OneSignalJobServiceBase$1(com.onesignal.OneSignalJobServiceBase p0, android.app.job.JobService p1, android.app.job.JobParameters p2) {
            this.this$0 = p0;
            this.val$jobService = p1;
            this.val$finalJobParameters = p2;
            super();
        }

        public void run() {
            this.this$0.startProcessing(this.val$jobService, this.val$finalJobParameters);
            this.this$0.jobFinished(this.val$finalJobParameters, 0);
        }

    }
}
