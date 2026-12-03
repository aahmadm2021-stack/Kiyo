package com.onesignal;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import java.lang.ref.Reference;

// Source file: SourceFile
class OSNotificationDataController extends com.onesignal.OSBackgroundManager {
    private static final long NOTIFICATION_CACHE_DATA_LIFETIME;
    private static final String OS_NOTIFICATIONS_THREAD;
    private final com.onesignal.OneSignalDbHelper dbHelper;
    private final com.onesignal.OSLogger logger;

    public OSNotificationDataController(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSLogger p1) {
        super();
        this.dbHelper = p0;
        this.logger = p1;
    }

    static com.onesignal.OneSignalDbHelper access$000(com.onesignal.OSNotificationDataController p0) {
        return p0.dbHelper;
    }

    static com.onesignal.OSLogger access$100(com.onesignal.OSNotificationDataController p0) {
        return p0.logger;
    }

    private void cleanNotificationCache() {
        OSNotificationDataController$1 v0 = new OSNotificationDataController$1(this);
        this.runRunnableOnThread(v0, "OS_NOTIFICATIONS_THREAD");
    }

    private void isDuplicateNotification(String p0, com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback p1) {
        if (p0 != 0) {
            boolean v0 = "".equals(p0);
            if (v0 != 0) {
            } else {
                boolean v0 = OSNotificationWorkManager.addNotificationIdProcessed(p0);
                if (v0 == 0) {
                    this.logger.debug("Notification notValidOrDuplicated with id duplicated");
                    p1.onResult(1);
                    return;
                }
                OSNotificationDataController$5 v0 = new OSNotificationDataController$5(this, 1, p1);
                this.runRunnableOnThread(v0, "OS_NOTIFICATIONS_THREAD");
                return;
            }
        }
        p1.onResult(0);
    }

    void cleanOldCachedData() {
        this.cleanNotificationCache();
    }

    // Signature: (Ljava/lang/ref/WeakReference<Landroid/content/Context;>;)V
    void clearOneSignalNotifications(java.lang.ref.WeakReference p0) {
        OSNotificationDataController$2 v0 = new OSNotificationDataController$2(this, p0);
        this.runRunnableOnThread(v0, "OS_NOTIFICATIONS_THREAD");
    }

    void notValidOrDuplicated(org.json.JSONObject p0, com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback p1) {
        String p0 = OSNotificationFormatHelper.getOSNotificationIdFromJson(p0);
        if (p0 == 0) {
            this.logger.debug("Notification notValidOrDuplicated with id null");
            p1.onResult(1);
            return;
        }
        this.isDuplicateNotification(1, p1);
    }

    // Signature: (Ljava/lang/String;Ljava/lang/ref/WeakReference<Landroid/content/Context;>;)V
    void removeGroupedNotifications(String p0, java.lang.ref.WeakReference p1) {
        OSNotificationDataController$3 v0 = new OSNotificationDataController$3(this, p1, p0);
        this.runRunnableOnThread(v0, "OS_NOTIFICATIONS_THREAD");
    }

    // Signature: (ILjava/lang/ref/WeakReference<Landroid/content/Context;>;)V
    void removeNotification(int p0, java.lang.ref.WeakReference p1) {
        OSNotificationDataController$4 v0 = new OSNotificationDataController$4(this, p1, p0);
        this.runRunnableOnThread(v0, "OS_NOTIFICATIONS_THREAD");
    }

    // === Inner / Anonymous Class: OSNotificationDataController$1 ===
    // Source file: SourceFile
    class OSNotificationDataController$1 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSNotificationDataController this$0;

        OSNotificationDataController$1(com.onesignal.OSNotificationDataController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            this.run();
            OSTime v0 = OneSignal.getTime();
            long v0 = v0.getCurrentTimeMillis();
            String v0 = String.valueOf(((v0 / 1000) - 604800), v1);
            String[] v0 = new String[]{v0};
            OneSignalDbHelper v1 = OSNotificationDataController.access$000(this.this$0);
            v1.delete("notification", "created_time < ?", v0);
        }

    }

    // === Inner / Anonymous Class: OSNotificationDataController$2 ===
    // Source file: SourceFile
    class OSNotificationDataController$2 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSNotificationDataController this$0;
        final java.lang.ref.WeakReference val$weakReference;

        OSNotificationDataController$2(com.onesignal.OSNotificationDataController p0, java.lang.ref.WeakReference p1) {
            this.this$0 = p0;
            this.val$weakReference = p1;
            super();
        }

        public void run() {
            this.run();
            Object v0 = this.val$weakReference.get();
            if (((Context) v0) == 0) {
                return;
            }
            NotificationManager v1 = OneSignalNotificationManager.getNotificationManager(((Context) v0));
            String[] v5 = new String[]{"android_notification_id"};
            OneSignalDbHelper v3 = OSNotificationDataController.access$000(this.this$0);
            Cursor v3 = v3.query("notification", v5, "dismissed = 0 AND opened = 0", 0, 0, 0, 0);
            boolean v4 = v3.moveToFirst();
            if (v4 != 0) {
                int v4 = v3.getColumnIndex("android_notification_id");
                int v4 = v3.getInt(v4);
                v1.cancel(v4);
                boolean v4 = v3.moveToNext();
                if (v4 != 0) { /* -> :cond_30 */ }
            }
            ContentValues v1 = new ContentValues();
            Integer v2 = Integer.valueOf(1);
            v1.put("dismissed", v2);
            OneSignalDbHelper v2 = OSNotificationDataController.access$000(this.this$0);
            v2.update("notification", v1, "opened = 0", 0);
            BadgeCountUpdater.updateCount(0, ((Context) v0));
            v3.close();
        }

    }

    // === Inner / Anonymous Class: OSNotificationDataController$3 ===
    // Source file: SourceFile
    class OSNotificationDataController$3 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSNotificationDataController this$0;
        final String val$group;
        final java.lang.ref.WeakReference val$weakReference;

        OSNotificationDataController$3(com.onesignal.OSNotificationDataController p0, java.lang.ref.WeakReference p1, String p2) {
            this.this$0 = p0;
            this.val$weakReference = p1;
            this.val$group = p2;
            super();
        }

        public void run() {
            this.run();
            Object v0 = this.val$weakReference.get();
            if (((Context) v0) == 0) {
                return;
            }
            NotificationManager v1 = OneSignalNotificationManager.getNotificationManager(((Context) v0));
            String[] v5 = new String[]{"android_notification_id"};
            String[] v11 = new String[]{this.val$group};
            OneSignalDbHelper v3 = OSNotificationDataController.access$000(this.this$0);
            Cursor v3 = v3.query("notification", v5, "group_id = ? AND dismissed = 0 AND opened = 0", v11, 0, 0, 0);
            boolean v4 = v3.moveToNext();
            if (v4 != 0) {
                int v4 = v3.getColumnIndex("android_notification_id");
                int v4 = v3.getInt(v4);
                if (v4 == -1) { /* -> :cond_30 */ }
                v1.cancel(v4);
                // loop back -> :goto_30
            }
            v3.close();
            ContentValues v1 = new ContentValues();
            Integer v2 = Integer.valueOf(1);
            v1.put("dismissed", v2);
            OneSignalDbHelper v2 = OSNotificationDataController.access$000(this.this$0);
            v2.update("notification", v1, "group_id = ? AND opened = 0 AND dismissed = 0", v11);
            OneSignalDbHelper v1 = OSNotificationDataController.access$000(this.this$0);
            BadgeCountUpdater.update(v1, ((Context) v0));
        }

    }

    // === Inner / Anonymous Class: OSNotificationDataController$4 ===
    // Source file: SourceFile
    class OSNotificationDataController$4 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSNotificationDataController this$0;
        final int val$id;
        final java.lang.ref.WeakReference val$weakReference;

        OSNotificationDataController$4(com.onesignal.OSNotificationDataController p0, java.lang.ref.WeakReference p1, int p2) {
            this.this$0 = p0;
            this.val$weakReference = p1;
            this.val$id = p2;
            super();
        }

        public void run() {
            this.run();
            Object v0 = this.val$weakReference.get();
            if (((Context) v0) == 0) {
                return;
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("android_notification_id = ");
            v1.append(this.val$id);
            v1.append(" AND ");
            v1.append("opened");
            v1.append(" = 0 AND ");
            v1.append("dismissed");
            v1.append(" = 0");
            String v1 = v1.toString();
            ContentValues v3 = new ContentValues();
            Integer v4 = Integer.valueOf(1);
            v3.put("dismissed", v4);
            OneSignalDbHelper v2 = OSNotificationDataController.access$000(this.this$0);
            int v1 = v2.update("notification", v3, v1, 0);
            if (v1 > 0) {
                OneSignalDbHelper v1 = OSNotificationDataController.access$000(this.this$0);
                NotificationSummaryManager.updatePossibleDependentSummaryOnDismiss(((Context) v0), v1, this.val$id);
            }
            OneSignalDbHelper v1 = OSNotificationDataController.access$000(this.this$0);
            BadgeCountUpdater.update(v1, ((Context) v0));
            NotificationManager v0 = OneSignalNotificationManager.getNotificationManager(((Context) v0));
            v0.cancel(this.val$id);
        }

    }

    // === Inner / Anonymous Class: OSNotificationDataController$5 ===
    // Source file: SourceFile
    class OSNotificationDataController$5 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSNotificationDataController this$0;
        final com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback val$callback;
        final String val$id;

        OSNotificationDataController$5(com.onesignal.OSNotificationDataController p0, String p1, com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback p2) {
            this.this$0 = p0;
            this.val$id = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            this.run();
            String[] v3 = new String[]{"notification_id"};
            String[] v5 = new String[]{this.val$id};
            OneSignalDbHelper v1 = OSNotificationDataController.access$000(this.this$0);
            Cursor v0 = v1.query("notification", v3, "notification_id = ?", v5, 0, 0, 0);
            boolean v1 = v0.moveToFirst();
            v0.close();
            if (v1 != 0) {
                OSLogger v0 = OSNotificationDataController.access$100(this.this$0);
                StringBuilder v1 = new StringBuilder();
                v1.append("Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of ");
                v1.append(this.val$id);
                String v1 = v1.toString();
                v0.debug(v1);
            } else {
            }
            this.val$callback.onResult(0);
        }

    }

    // === Inner / Anonymous Class: OSNotificationDataController$InvalidOrDuplicateNotificationCallback ===
    // Source file: SourceFile
    abstract interface OSNotificationDataController$InvalidOrDuplicateNotificationCallback {
        public abstract void onResult(boolean p0);

    }
}
