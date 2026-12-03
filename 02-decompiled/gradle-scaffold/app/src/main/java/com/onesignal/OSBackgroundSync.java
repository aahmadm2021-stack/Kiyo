package com.onesignal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
abstract class OSBackgroundSync {
    protected static final Object LOCK;
    protected boolean needsJobReschedule;
    private Thread syncBgThread;

    static {
        Object v0 = new Object();
        OSBackgroundSync.LOCK = v0;
    }

    OSBackgroundSync() {
        super();
        this.needsJobReschedule = 0;
    }

    private boolean hasBootPermission(android.content.Context p0) {
        int p0 = AndroidSupportV4Compat$ContextCompat.checkSelfPermission(p0, "android.permission.RECEIVE_BOOT_COMPLETED");
        if (p0 == 0) {
        } else {
        }
        return 0;
    }

    private boolean isJobIdRunning(android.content.Context p0) {
        Object p0 = p0.getSystemService("jobscheduler");
        List p0 = ((JobScheduler) p0).getAllPendingJobs();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            int v0 = ((JobInfo) v0).getId();
            int v1 = this.getSyncTaskId();
            if (v0 != v1) { /* -> :cond_10 */ }
            if (this.syncBgThread == 0) { /* -> :cond_10 */ }
            boolean v0 = this.syncBgThread.isAlive();
            if (v0 == 0) { /* -> :cond_10 */ }
            return 1;
        }
        return 0;
    }

    private void scheduleSyncServiceAsAlarm(android.content.Context p0, long p1) {
        StringBuilder v1 = new StringBuilder();
        Class v2 = this.getClass();
        String v2 = v2.getSimpleName();
        v1.append(v2);
        v1.append(" scheduleServiceSyncTask:atTime: ");
        v1.append(p1, p2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, v1);
        PendingIntent v0 = this.syncServicePendingIntent(p0);
        Object p0 = p0.getSystemService("alarm");
        OSTime v1 = OneSignal.getTime();
        long v1 = v1.getCurrentTimeMillis();
        ((AlarmManager) p0).set(0, (v1 + p1), " scheduleServiceSyncTask:atTime: ", v0);
    }

    private void scheduleSyncServiceAsJob(android.content.Context p0, long p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSBackgroundSync scheduleSyncServiceAsJob:atTime: ");
        v1.append(p1, p2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, v1);
        boolean v1 = this.isJobIdRunning(p0);
        if (v1 != 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, "OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!");
            this.needsJobReschedule = 1;
            return;
        }
        int v1 = this.getSyncTaskId();
        Class v4 = this.getSyncServiceJobClass();
        ComponentName v3 = new ComponentName("OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!", v4);
        JobInfo$Builder v0 = new JobInfo$Builder(v1, v3);
        JobInfo$Builder p1 = v0.setMinimumLatency(p1, p2);
        p1.setRequiredNetworkType(1);
        boolean p1 = this.hasBootPermission("OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!");
        if (p1 != 0) {
            v0.setPersisted(1);
        }
        Object p0 = "OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!".getSystemService("jobscheduler");
        try {
            JobInfo p1 = v0.build();
            int p0 = ((JobScheduler) p0).schedule(p1);
            StringBuilder p2 = new StringBuilder();
            p2.append("OSBackgroundSync scheduleSyncServiceAsJob:result: ");
            p2.append(p0);
            String p0 = p2.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p0);
        }
        catch (NullPointerException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e);
        }
    }

    private android.app.PendingIntent syncServicePendingIntent(android.content.Context p0) {
        int v0 = this.getSyncTaskId();
        Class v2 = this.getSyncServicePendingIntentClass();
        Intent v1 = new Intent(p0, v2);
        PendingIntent p0 = PendingIntent.getService(p0, v0, v1, 201326592);
        return p0;
    }

    private static boolean useJob() {
        return 1;
    }

    protected void cancelBackgroundSyncTask(android.content.Context p0) {
        StringBuilder v1 = new StringBuilder();
        Class v2 = this.getClass();
        String v2 = v2.getSimpleName();
        v1.append(v2);
        v1.append(" cancel background sync");
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        synchronized (OSBackgroundSync.LOCK) {
            try {
                boolean v1 = OSBackgroundSync.useJob();
                if (v1 != 0) {
                    Object p0 = p0.getSystemService("jobscheduler");
                    int v1 = this.getSyncTaskId();
                    ((JobScheduler) p0).cancel(v1);
                } else {
                    Object v1 = ((JobScheduler) p0).getSystemService("alarm");
                    PendingIntent p0 = this.syncServicePendingIntent(((JobScheduler) p0));
                    ((AlarmManager) v1).cancel(p0);
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void doBackgroundSync(android.content.Context p0, Runnable p1) {
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSBackground sync, calling initWithContext");
        OneSignal.initWithContext(p0);
        String v0 = this.getSyncTaskThreadId();
        Thread p0 = new Thread(p1, v0);
        this.syncBgThread = p0;
        p0.start();
    }

    protected abstract Class getSyncServiceJobClass();

    protected abstract Class getSyncServicePendingIntentClass();

    protected abstract int getSyncTaskId();

    protected abstract String getSyncTaskThreadId();

    protected void scheduleBackgroundSyncTask(android.content.Context p0, long p1) {
        synchronized (OSBackgroundSync.LOCK) {
            try {
                boolean v1 = OSBackgroundSync.useJob();
                if (v1 != 0) {
                    this.scheduleSyncServiceAsJob(p0, p1, p2);
                } else {
                    this.scheduleSyncServiceAsAlarm(p0, p1, p2);
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected abstract void scheduleSyncTask(android.content.Context p0);

    boolean stopSyncBgThread() {
        if (this.syncBgThread == 0) {
            return 0;
        }
        boolean v0 = this.syncBgThread.isAlive();
        if (v0 == 0) {
            return 0;
        }
        this.syncBgThread.interrupt();
        return 1;
    }

}