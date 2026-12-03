package com.onesignal;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;

// Source file: SourceFile
public class FCMIntentJobService extends com.onesignal.JobIntentService {
    public static final String BUNDLE_EXTRA;
    private static final int JOB_ID;

    public FCMIntentJobService() {
        super();
    }

    public static void enqueueWork(android.content.Context p0, android.content.Intent p1) {
        JobIntentService.enqueueWork(p0, FCMIntentJobService.class, 123890, p1, 0);
    }

    public boolean isStopped() {
        boolean v0 = this.isStopped();
        return v0;
    }

    public android.os.IBinder onBind(android.content.Intent p0) {
        IBinder p0 = this.onBind(p0);
        return p0;
    }

    public void onCreate() {
        this.onCreate();
    }

    public void onDestroy() {
        this.onDestroy();
    }

    protected void onHandleWork(android.content.Intent p0) {
        Bundle p0 = p0.getExtras();
        if (p0 == 0) {
            return;
        }
        OneSignal.initWithContext(this);
        FCMIntentJobService$1 v0 = new FCMIntentJobService$1(this);
        NotificationBundleProcessor.processBundleFromReceiver(this, p0, v0);
    }

    public int onStartCommand(android.content.Intent p0, int p1, int p2) {
        int p0 = this.onStartCommand(p0, p1, p2);
        return p0;
    }

    public boolean onStopCurrentWork() {
        boolean v0 = this.onStopCurrentWork();
        return v0;
    }

    public void setInterruptIfStopped(boolean p0) {
        this.setInterruptIfStopped(p0);
    }

    // === Inner / Anonymous Class: FCMIntentJobService$1 ===
    // Source file: SourceFile
    class FCMIntentJobService$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final com.onesignal.FCMIntentJobService this$0;

        FCMIntentJobService$1(com.onesignal.FCMIntentJobService p0) {
            this.this$0 = p0;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            return;
        }

    }
}
