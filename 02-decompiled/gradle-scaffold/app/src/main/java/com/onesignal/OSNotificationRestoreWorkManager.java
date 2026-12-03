package com.onesignal;

import android.content.Context;
import android.database.Cursor;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.k;
import androidx.work.l;
import androidx.work.q;
import androidx.work.r;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

// Source file: SourceFile
class OSNotificationRestoreWorkManager {
    static final String[] COLUMNS_FOR_RESTORE;
    static final int DEFAULT_TTL_IF_NOT_IN_PAYLOAD;
    private static final int DELAY_BETWEEN_NOTIFICATION_RESTORES_MS;
    private static final String NOTIFICATION_RESTORE_WORKER_IDENTIFIER;
    public static boolean restored;

    static {
        String[] v0 = new String[]{"notification_id", "android_notification_id", "full_data", "created_time"};
        OSNotificationRestoreWorkManager.COLUMNS_FOR_RESTORE = v0;
        String v0 = OSNotificationRestoreWorkManager$NotificationRestoreWorker.class.getCanonicalName();
        OSNotificationRestoreWorkManager.NOTIFICATION_RESTORE_WORKER_IDENTIFIER = v0;
    }

    OSNotificationRestoreWorkManager() {
        super();
    }

    static void access$000(android.content.Context p0, StringBuilder p1) {
        OSNotificationRestoreWorkManager.skipVisibleNotifications(p0, p1);
    }

    static void access$100(android.content.Context p0, com.onesignal.OneSignalDbHelper p1, StringBuilder p2) {
        OSNotificationRestoreWorkManager.queryAndRestoreNotificationsAndBadgeCount(p0, p1, p2);
    }

    public static void beginEnqueueingWork(android.content.Context p0, boolean p1) {
        if (p1 != 0) {
        } else {
        }
        k$a v0 = new k$a(OSNotificationRestoreWorkManager$NotificationRestoreWorker.class);
        r$a p1 = v0.f(((long) 0), v2, TimeUnit.SECONDS);
        r p1 = ((k$a) p1).b();
        q p0 = q.f(p0);
        p0.d(OSNotificationRestoreWorkManager.NOTIFICATION_RESTORE_WORKER_IDENTIFIER, ExistingWorkPolicy.KEEP, ((k) p1));
    }

    private static void queryAndRestoreNotificationsAndBadgeCount(android.content.Context p0, com.onesignal.OneSignalDbHelper p1, StringBuilder p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Querying DB for notifications to restore: ");
        String v2 = p2.toString();
        v1.append(v2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v1);
        try {
            String v4 = p2.toString();
            Cursor v0 = p1.query("notification", OSNotificationRestoreWorkManager.COLUMNS_FOR_RESTORE, v4, 0, 0, 0, "_id DESC", NotificationLimitManager.MAX_NUMBER_OF_NOTIFICATIONS_STR);
            OSNotificationRestoreWorkManager.showNotificationsFromCursor(p0, v0, 200);
            BadgeCountUpdater.update(p1, p0);
        }
        if (v0 != 0) {
            boolean p0 = v0.isClosed();
            if (p0 == 0) {
                catch (Throwable e) {
                    try {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error restoring notification records! ", e);
                    }
                    if (v0 != 0) {
                        boolean p0 = v0.isClosed();
                        if (p0 == 0) {
                            v0.close();
                        }
                    }
                    return;
                    catch (Throwable e) {
                        if (v0 != 0) {
                            boolean p1 = v0.isClosed();
                            if (p1 == 0) {
                                v0.close();
                            }
                        }
                        throw e;
                    }
                }
            }
        }
    }

    static void showNotificationsFromCursor(android.content.Context p0, android.database.Cursor p1, int p2) {
        boolean v0 = p1.moveToFirst();
        if (v0 == 0) {
            return;
        }
        int v0 = p1.getColumnIndex("notification_id");
        String v2 = p1.getString(v0);
        int v0 = p1.getColumnIndex("android_notification_id");
        int v3 = p1.getInt(v0);
        int v0 = p1.getColumnIndex("full_data");
        String v4 = p1.getString(v0);
        int v0 = p1.getColumnIndex("created_time");
        long v5 = p1.getLong(v0);
        OSNotificationWorkManager.beginEnqueueingWork(p0, v2, v3, v4, v5, v6, 1, 0);
        if (p2 > 0) {
            OSUtils.sleep(p2);
        }
        boolean v0 = p1.moveToNext();
        if (v0 != 0) { /* -> :cond_7 */ }
    }

    private static void skipVisibleNotifications(android.content.Context p0, StringBuilder p1) {
        StatusBarNotification[] p0 = OneSignalNotificationManager.getActiveNotifications(p0);
        if (p0.length == 0) {
            return;
        }
        ArrayList v0 = new ArrayList();
        if (0 < p0.length) {
            int v3 = p0[0].getId();
            Integer v3 = Integer.valueOf(v3);
            v0.add(v3);
            // loop back -> :goto_f
        }
        p1.append(" AND android_notification_id NOT IN (");
        String p0 = TextUtils.join(",", v0);
        p1.append(p0);
        p1.append(")");
    }

    // === Inner / Anonymous Class: OSNotificationRestoreWorkManager$NotificationRestoreWorker ===
    // Source file: SourceFile
    public class OSNotificationRestoreWorkManager$NotificationRestoreWorker extends androidx.work.Worker {
        public OSNotificationRestoreWorkManager$NotificationRestoreWorker(android.content.Context p0, androidx.work.WorkerParameters p1) {
            super(p0, p1);
        }

        public androidx.work.ListenableWorker$a doWork() {
            Context v0 = this.getApplicationContext();
            if (OneSignal.appContext == 0) {
                OneSignal.initWithContext(v0);
            }
            boolean v1 = OSUtils.areNotificationsEnabled(v0);
            if (v1 == 0) {
                ListenableWorker$a v0 = ListenableWorker$a.a();
                return v0;
            }
            if (OSNotificationRestoreWorkManager.restored != 0) {
                ListenableWorker$a v0 = ListenableWorker$a.a();
                return v0;
            }
            OSNotificationRestoreWorkManager.restored = 1;
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, "Restoring notifications");
            OneSignalDbHelper v1 = OneSignalDbHelper.getInstance(v0);
            StringBuilder v2 = OneSignalDbHelper.recentUninteractedWithNotificationsWhere();
            OSNotificationRestoreWorkManager.access$000(v0, v2);
            OSNotificationRestoreWorkManager.access$100(v0, v1, v2);
            ListenableWorker$a v0 = ListenableWorker$a.c();
            return v0;
        }

    }
}
