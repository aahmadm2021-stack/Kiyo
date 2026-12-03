package com.onesignal;

import android.app.IntentService;
import android.content.Intent;
import android.os.Bundle;
import androidx.legacy.content.WakefulBroadcastReceiver;

// Source file: SourceFile
public class FCMIntentService extends android.app.IntentService {
    public FCMIntentService() {
        super("FCMIntentService");
        this.setIntentRedelivery(1);
    }

    protected void onHandleIntent(android.content.Intent p0) {
        Bundle v0 = p0.getExtras();
        if (v0 == 0) {
            return;
        }
        OneSignal.initWithContext(this);
        FCMIntentService$1 v1 = new FCMIntentService$1(this, p0);
        NotificationBundleProcessor.processBundleFromReceiver(this, v0, v1);
    }

    // === Inner / Anonymous Class: FCMIntentService$1 ===
    // Source file: SourceFile
    class FCMIntentService$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final com.onesignal.FCMIntentService this$0;
        final android.content.Intent val$intent;

        FCMIntentService$1(com.onesignal.FCMIntentService p0, android.content.Intent p1) {
            this.this$0 = p0;
            this.val$intent = p1;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            WakefulBroadcastReceiver.completeWakefulIntent(this.val$intent);
        }

    }
}
