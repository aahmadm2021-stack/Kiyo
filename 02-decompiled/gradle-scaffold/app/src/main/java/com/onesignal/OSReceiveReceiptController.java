package com.onesignal;

import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.Worker;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.l;
import androidx.work.q;
import androidx.work.r;
import java.util.concurrent.TimeUnit;

// Source file: SourceFile
class OSReceiveReceiptController {
    private static final String OS_NOTIFICATION_ID;
    private static com.onesignal.OSReceiveReceiptController sInstance;
    private int maxDelay;
    private int minDelay;
    private final com.onesignal.OSRemoteParamController remoteParamController;

    private OSReceiveReceiptController() {
        super();
        this.minDelay = 0;
        this.maxDelay = 25;
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        this.remoteParamController = v0;
    }

    public static com.onesignal.OSReceiveReceiptController getInstance() {
        synchronized (OSReceiveReceiptController.class) {
            try {
                if (OSReceiveReceiptController.sInstance == 0) {
                    OSReceiveReceiptController v1 = new OSReceiveReceiptController();
                    OSReceiveReceiptController.sInstance = v1;
                }
            }
        }
        return OSReceiveReceiptController.sInstance;
        catch (Throwable e) {
        }
        throw e;
    }

    void beginEnqueueingWork(android.content.Context p0, String p1) {
        boolean v0 = this.remoteParamController.isReceiveReceiptEnabled();
        if (v0 == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "sendReceiveReceipt disabled");
            return;
        }
        int v0 = OSUtils.getRandomDelay(this.minDelay, this.maxDelay);
        d$a v1 = new d$a();
        d$a v1 = v1.h("os_notification_id", "sendReceiveReceipt disabled");
        d v1 = v1.a();
        b v2 = this.buildConstraints();
        k$a v3 = new k$a(OSReceiveReceiptController$ReceiveReceiptWorker.class);
        r$a v2 = v3.e(v2);
        r$a v2 = ((k$a) v2).f(((long) v0), OSReceiveReceiptController$ReceiveReceiptWorker.class, TimeUnit.SECONDS);
        r$a v1 = ((k$a) v2).g(v1);
        r v1 = ((k$a) v1).b();
        StringBuilder v3 = new StringBuilder();
        v3.append("OSReceiveReceiptController enqueueing send receive receipt work with notificationId: ");
        v3.append("sendReceiveReceipt disabled");
        v3.append(" and delay: ");
        v3.append(v0);
        v3.append(" seconds");
        String v0 = v3.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
        q p0 = q.f(OneSignal$LOG_LEVEL.DEBUG);
        StringBuilder v0 = new StringBuilder();
        v0.append("sendReceiveReceipt disabled");
        v0.append("_receive_receipt");
        String p1 = v0.toString();
        p0.d(p1, ExistingWorkPolicy.KEEP, ((k) v1));
    }

    androidx.work.b buildConstraints() {
        b$a v0 = new b$a();
        b$a v0 = v0.b(NetworkType.CONNECTED);
        b v0 = v0.a();
        return v0;
    }

    // === Inner / Anonymous Class: OSReceiveReceiptController$ReceiveReceiptWorker ===
    // Source file: SourceFile
    public class OSReceiveReceiptController$ReceiveReceiptWorker extends androidx.work.Worker {
        public OSReceiveReceiptController$ReceiveReceiptWorker(android.content.Context p0, androidx.work.WorkerParameters p1) {
            super(p0, p1);
        }

        public androidx.work.ListenableWorker$a doWork() {
            d v0 = this.getInputData();
            String v0 = v0.l("os_notification_id");
            this.sendReceiveReceipt(v0);
            ListenableWorker$a v0 = ListenableWorker$a.c();
            return v0;
        }

        void sendReceiveReceipt(String p0) {
            if (OneSignal.appId != 0) {
                boolean v0 = OneSignal.appId.isEmpty();
                if (v0 != 0) {
                } else {
                } else {
                    String v0 = OneSignal.getSavedAppId();
                }
                String v3 = OneSignal.getUserId();
                OSReceiveReceiptRepository v1 = new OSReceiveReceiptRepository();
                try {
                    OSUtils v0 = new OSUtils();
                    int v0 = v0.getDeviceType();
                    Integer v0 = Integer.valueOf(v0);
                }
                catch (NullPointerException e) {
                    e.printStackTrace();
                    StringBuilder v5 = new StringBuilder();
                    v5.append("ReceiveReceiptWorker: Device Type is: ");
                    v5.append(0);
                    String v5 = v5.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v5);
                    OSReceiveReceiptController$ReceiveReceiptWorker$1 v6 = new OSReceiveReceiptController$ReceiveReceiptWorker$1(this, p0);
                    v1.sendReceiveReceipt(v0, v3, 0, p0, v6);
                }
            }
        }

    }

    // === Inner / Anonymous Class: OSReceiveReceiptController$ReceiveReceiptWorker$1 ===
    // Source file: SourceFile
    class OSReceiveReceiptController$ReceiveReceiptWorker$1 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSReceiveReceiptController$ReceiveReceiptWorker this$0;
        final String val$notificationId;

        OSReceiveReceiptController$ReceiveReceiptWorker$1(com.onesignal.OSReceiveReceiptController$ReceiveReceiptWorker p0, String p1) {
            this.this$0 = p0;
            this.val$notificationId = p1;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Receive receipt failed with statusCode: ");
            v0.append(p0);
            v0.append(" response: ");
            v0.append(p1);
            String p0 = v0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p0);
        }

        void onSuccess(String p0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Receive receipt sent for notificationID: ");
            v0.append(this.val$notificationId);
            String v0 = v0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
        }

    }
}
