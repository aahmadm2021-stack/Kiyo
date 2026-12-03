package com.onesignal;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.d;
import androidx.work.k;
import androidx.work.l;
import androidx.work.q;
import androidx.work.r;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

// Source file: SourceFile
class OSNotificationWorkManager {
    private static final String ANDROID_NOTIF_ID_WORKER_DATA_PARAM;
    private static final String IS_RESTORING_WORKER_DATA_PARAM;
    private static final String JSON_PAYLOAD_WORKER_DATA_PARAM;
    private static final String TIMESTAMP_WORKER_DATA_PARAM;
    private static java.util.Set notificationIds;

    static {
        Set v0 = OSUtils.newConcurrentSet();
        OSNotificationWorkManager.notificationIds = v0;
    }

    OSNotificationWorkManager() {
        super();
    }

    static boolean addNotificationIdProcessed(String p0) {
        boolean v0 = OSUtils.isStringNotEmpty(p0);
        if (v0 != 0) {
            boolean v0 = OSNotificationWorkManager.notificationIds.contains(p0);
            if (v0 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("OSNotificationWorkManager notification with notificationId: ");
                v1.append(p0);
                v1.append(" already queued");
                String p0 = v1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
                return 0;
            }
            OSNotificationWorkManager.notificationIds.add(0);
        }
        return 1;
    }

    static void beginEnqueueingWork(android.content.Context p0, String p1, int p2, String p3, long p4, boolean p5, boolean p6) {
        d$a p7 = new d$a();
        d$a p2 = p7.f("android_notif_id", p2);
        d$a p2 = p2.h("json_payload", p3);
        d$a p2 = p2.g("timestamp", p4, p5);
        d$a p2 = p2.e("is_restoring", p6);
        d p2 = p2.a();
        k$a p4 = new k$a(OSNotificationWorkManager$NotificationWorker.class);
        r$a p2 = p4.g(p2);
        r p2 = ((k$a) p2).b();
        StringBuilder p5 = new StringBuilder();
        p5.append("OSNotificationWorkManager enqueueing notification work with notificationId: ");
        p5.append(p1);
        p5.append(" and jsonPayload: ");
        p5.append(p3);
        String p3 = p5.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p3);
        q p0 = q.f(p0);
        p0.d(p1, ExistingWorkPolicy.KEEP, ((k) p2));
    }

    static void removeNotificationIdProcessed(String p0) {
        boolean v0 = OSUtils.isStringNotEmpty(p0);
        if (v0 != 0) {
            OSNotificationWorkManager.notificationIds.remove(p0);
        }
    }

    // === Inner / Anonymous Class: OSNotificationWorkManager$NotificationWorker ===
    // Source file: SourceFile
    public class OSNotificationWorkManager$NotificationWorker extends androidx.work.Worker {
        public OSNotificationWorkManager$NotificationWorker(android.content.Context p0, androidx.work.WorkerParameters p1) {
            super(p0, p1);
        }

        private void processNotificationData(android.content.Context p0, int p1, org.json.JSONObject p2, boolean p3, Long p4) {
            OSNotification v7 = new OSNotification(0, p2, p1);
            new OSNotificationController().<init>(p0, v7, p2, p3, 1, p4);
            OSNotificationReceivedEvent p2 = new OSNotificationReceivedEvent(new OSNotificationController(), v7);
            if (OneSignal.remoteNotificationReceivedHandler != 0) {
                try {
                    OneSignal.remoteNotificationReceivedHandler.remoteNotificationReceived(p0, p2);
                }
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "remoteNotificationReceived throw an exception. Displaying normal OneSignal notification.", e);
                    p2.complete(v7);
                    throw e;
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "remoteNotificationReceivedHandler not setup, displaying normal OneSignal notification");
                    p2.complete(v7);
                }
            }
        }

        public androidx.work.ListenableWorker$a doWork() {
            d v0 = this.getInputData();
            try {
                StringBuilder v2 = new StringBuilder();
                v2.append("NotificationWorker running doWork with data: ");
                v2.append(v0);
                String v2 = v2.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v2);
                int v5 = v0.i("android_notif_id", 0);
                String v1 = v0.l("json_payload");
                JSONObject v6 = new JSONObject(v1);
                long v3 = System.currentTimeMillis();
                long v3 = v0.k("timestamp", (v3 / 1000), v4);
                boolean v7 = v0.h("is_restoring", 0);
                Context v0 = this.getApplicationContext();
                Long v8 = Long.valueOf(v3, v4);
                this.processNotificationData(v0, v5, v6, v7, v8);
            }
            ListenableWorker$a v0 = ListenableWorker$a.c();
            return v0;
            catch (JSONException e) {
                StringBuilder v2 = new StringBuilder();
                v2.append("Error occurred doing work for job with id: ");
                UUID v3 = this.getId();
                String v3 = v3.toString();
                v2.append(v3);
                String v2 = v2.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, v2);
                e.printStackTrace();
                ListenableWorker$a v0 = ListenableWorker$a.a();
                return v0;
            }
        }

    }
}
