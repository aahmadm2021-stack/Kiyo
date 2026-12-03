package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import com.amazon.device.messaging.ADMMessageReceiver;
import org.json.JSONObject;

// Source file: SourceFile
public class ADMMessageHandler extends com.amazon.device.messaging.ADMMessageHandlerBase {
    private static final int JOB_ID;

    public ADMMessageHandler() {
        super("ADMMessageHandler");
    }

    protected void onMessage(android.content.Intent p0) {
        Context v0 = this.getApplicationContext();
        Bundle p0 = p0.getExtras();
        ADMMessageHandler$1 v1 = new ADMMessageHandler$1(this, p0, v0);
        NotificationBundleProcessor.processBundleFromReceiver(v0, p0, v1);
    }

    protected void onRegistered(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("ADM registration ID: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v1);
        PushRegistratorADM.fireCallback(p0);
    }

    protected void onRegistrationError(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("ADM:onRegistrationError: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v1);
        boolean p0 = "INVALID_SENDER".equals(p0);
        if (p0 != 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.");
        }
        PushRegistratorADM.fireCallback(0);
    }

    protected void onUnregistered(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("ADM:onUnregistered: ");
        v1.append(p0);
        String p0 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p0);
    }

    // === Inner / Anonymous Class: ADMMessageHandler$1 ===
    // Source file: SourceFile
    class ADMMessageHandler$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final com.onesignal.ADMMessageHandler this$0;
        final android.os.Bundle val$bundle;
        final android.content.Context val$context;

        ADMMessageHandler$1(com.onesignal.ADMMessageHandler p0, android.os.Bundle p1, android.content.Context p2) {
            this.this$0 = p0;
            this.val$bundle = p1;
            this.val$context = p2;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            boolean p0 = p0.processed();
            if (p0 != 0) {
                return;
            }
            JSONObject p0 = NotificationBundleProcessor.bundleAsJSONObject(this.val$bundle);
            OSNotification v0 = new OSNotification(p0);
            OSNotificationGenerationJob v1 = new OSNotificationGenerationJob(this.val$context);
            v1.setJsonPayload(p0);
            v1.setContext(this.val$context);
            v1.setNotification(v0);
            NotificationBundleProcessor.processJobForDisplay(v1, 1);
        }

    }

    // === Inner / Anonymous Class: ADMMessageHandler$Receiver ===
    // Source file: SourceFile
    public class ADMMessageHandler$Receiver extends com.amazon.device.messaging.ADMMessageReceiver {
        public ADMMessageHandler$Receiver() {
            super(ADMMessageHandler.class);
            try {
                Class.forName("com.amazon.device.messaging.ADMMessageHandlerJobBase");
            }
            catch (ClassNotFoundException e) {
                if (0 != 0) {
                    this.registerJobServiceClass(ADMMessageHandlerJob.class, 123891);
                }
                StringBuilder v2 = new StringBuilder();
                v2.append("ADM latest available: ");
                v2.append(0);
                String v0 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
            }
        }

    }
}
