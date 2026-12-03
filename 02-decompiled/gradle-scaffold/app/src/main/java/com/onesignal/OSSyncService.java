package com.onesignal;

import android.app.Service;
import android.app.job.JobService;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

// Source file: SourceFile
class OSSyncService extends com.onesignal.OSBackgroundSync {
    private static final Object INSTANCE_LOCK;
    private static final long SYNC_AFTER_BG_DELAY_MS;
    private static final int SYNC_TASK_ID;
    private static final String SYNC_TASK_THREAD_ID;
    private static com.onesignal.OSSyncService sInstance;
    private Long nextScheduledSyncTimeMs;

    static {
        Object v0 = new Object();
        OSSyncService.INSTANCE_LOCK = v0;
    }

    OSSyncService() {
        super();
        Long v0 = Long.valueOf(0, v1);
        this.nextScheduledSyncTimeMs = v0;
    }

    static Long access$002(com.onesignal.OSSyncService p0, Long p1) {
        p0.nextScheduledSyncTimeMs = p1;
        return p1;
    }

    static com.onesignal.OSSyncService getInstance() {
        if (OSSyncService.sInstance == 0) {
            synchronized (OSSyncService.INSTANCE_LOCK) {
                try {
                    if (OSSyncService.sInstance == 0) {
                        OSSyncService v1 = new OSSyncService();
                        OSSyncService.sInstance = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return OSSyncService.sInstance;
    }

    void cancelSyncTask(android.content.Context p0) {
        synchronized (OSBackgroundSync.LOCK) {
            try {
                Long v1 = Long.valueOf(0, v2);
                this.nextScheduledSyncTimeMs = v1;
                boolean v1 = LocationController.scheduleUpdate(p0);
                if (v1 != 0) {
                    return;
                }
                this.cancelBackgroundSyncTask(p0);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected Class getSyncServiceJobClass() {
        return SyncJobService.class;
    }

    protected Class getSyncServicePendingIntentClass() {
        return SyncService.class;
    }

    protected int getSyncTaskId() {
        return 2071862118;
    }

    protected String getSyncTaskThreadId() {
        return "OS_SYNCSRV_BG_SYNC";
    }

    void scheduleLocationUpdateTask(android.content.Context p0, long p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSSyncService scheduleLocationUpdateTask:delayMs: ");
        v1.append(p1, p2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, v1);
        this.scheduleSyncTask(p0, p1, p2);
    }

    protected void scheduleSyncTask(android.content.Context p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, "OSSyncService scheduleSyncTask:SYNC_AFTER_BG_DELAY_MS: 30000");
        this.scheduleSyncTask(p0, 30000, "OSSyncService scheduleSyncTask:SYNC_AFTER_BG_DELAY_MS: 30000");
    }

    protected void scheduleSyncTask(android.content.Context p0, long p1) {
        synchronized (OSBackgroundSync.LOCK) {
            try {
                long v1 = this.nextScheduledSyncTimeMs.longValue();
                if (Double.compare(v1, 0) != 0) {
                    OSTime v1 = OneSignal.getTime();
                    long v1 = v1.getCurrentTimeMillis();
                    long v3 = this.nextScheduledSyncTimeMs.longValue();
                    if (Double.compare((v1 + p1), v3) > 0) {
                        StringBuilder p1 = new StringBuilder();
                        p1.append("OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: ");
                        p1.append(this.nextScheduledSyncTimeMs);
                        String p1 = p1.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p1);
                        return;
                    }
                }
                if (Double.compare(p1, 5000) < 0) {
                }
                this.scheduleBackgroundSyncTask(OneSignal$LOG_LEVEL.VERBOSE, 5000, this.nextScheduledSyncTimeMs);
                OSTime p0 = OneSignal.getTime();
                long v1 = p0.getCurrentTimeMillis();
                Long p0 = Long.valueOf((v1 + 5000), v2);
                this.nextScheduledSyncTimeMs = p0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // === Inner / Anonymous Class: OSSyncService$LegacySyncRunnable ===
    // Source file: SourceFile
    class OSSyncService$LegacySyncRunnable extends com.onesignal.OSSyncService$SyncRunnable {
        private java.lang.ref.WeakReference callerService;

        OSSyncService$LegacySyncRunnable(android.app.Service p0) {
            super();
            WeakReference v0 = new WeakReference(p0);
            this.callerService = v0;
        }

        protected void stopSync() {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "LegacySyncRunnable:Stopped");
            Object v0 = this.callerService.get();
            if (v0 != 0) {
                Object v0 = this.callerService.get();
                ((Service) v0).stopSelf();
            }
        }

    }

    // === Inner / Anonymous Class: OSSyncService$LollipopSyncRunnable ===
    // Source file: SourceFile
    class OSSyncService$LollipopSyncRunnable extends com.onesignal.OSSyncService$SyncRunnable {
        private android.app.job.JobParameters jobParameters;
        private java.lang.ref.WeakReference jobService;

        OSSyncService$LollipopSyncRunnable(android.app.job.JobService p0, android.app.job.JobParameters p1) {
            super();
            WeakReference v0 = new WeakReference(p0);
            this.jobService = v0;
            this.jobParameters = p1;
        }

        protected void stopSync() {
            StringBuilder v1 = new StringBuilder();
            v1.append("LollipopSyncRunnable:JobFinished needsJobReschedule: ");
            OSSyncService v2 = OSSyncService.getInstance();
            v1.append(v2.needsJobReschedule);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            OSSyncService v0 = OSSyncService.getInstance();
            OSSyncService v1 = OSSyncService.getInstance();
            v1.needsJobReschedule = 0;
            Object v1 = this.jobService.get();
            if (v1 != 0) {
                Object v1 = this.jobService.get();
                ((JobService) v1).jobFinished(this.jobParameters, v0.needsJobReschedule);
            }
        }

    }

    // === Inner / Anonymous Class: OSSyncService$SyncRunnable ===
    // Source file: SourceFile
    abstract class OSSyncService$SyncRunnable implements Runnable {
        OSSyncService$SyncRunnable() {
            super();
        }

        public final void run() {
            synchronized (OSBackgroundSync.LOCK) {
                try {
                    OSSyncService v1 = OSSyncService.getInstance();
                    Long v2 = Long.valueOf(0, v3);
                    OSSyncService.access$002(v1, v2);
                }
            }
            String v0 = OneSignal.getUserId();
            if (v0 == 0) {
                this.stopSync();
                return;
            }
            String v0 = OneSignal.getSavedAppId();
            OneSignal.appId = v0;
            OneSignalStateSynchronizer.initUserState();
            try {
                ArrayBlockingQueue v1 = new ArrayBlockingQueue(1);
                OSSyncService$SyncRunnable$1 v2 = new OSSyncService$SyncRunnable$1(this, v1);
                LocationController.getLocation(OneSignal.appContext, 0, 0, v2);
                Object v1 = v1.take();
                if ((v1 instanceof LocationController$LocationPoint) != 0) {
                    OneSignalStateSynchronizer.updateLocation(((LocationController$LocationPoint) v1));
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                    OneSignalStateSynchronizer.syncUserState(1);
                    FocusTimeController v0 = OneSignal.getFocusTimeController();
                    v0.doBlockingBackgroundSyncOfUnsentTime();
                    this.stopSync();
                    return;
                    catch (Throwable e) {
                        catch (Throwable e) {
                            try {
                            }
                        }
                        throw e;
                    }
                }
            }
        }

        protected abstract void stopSync();

    }

    // === Inner / Anonymous Class: OSSyncService$SyncRunnable$1 ===
    // Source file: SourceFile
    class OSSyncService$SyncRunnable$1 implements com.onesignal.LocationController$LocationHandler {
        final com.onesignal.OSSyncService$SyncRunnable this$0;
        final java.util.concurrent.BlockingQueue val$queue;

        OSSyncService$SyncRunnable$1(com.onesignal.OSSyncService$SyncRunnable p0, java.util.concurrent.BlockingQueue p1) {
            this.this$0 = p0;
            this.val$queue = p1;
            super();
        }

        public com.onesignal.LocationController$PermissionType getType() {
            return LocationController$PermissionType.SYNC_SERVICE;
        }

        public void onComplete(com.onesignal.LocationController$LocationPoint p0) {
            if (p0 != 0) {
            } else {
                Object p0 = new Object();
            }
            this.val$queue.offer(p0);
        }

    }
}
