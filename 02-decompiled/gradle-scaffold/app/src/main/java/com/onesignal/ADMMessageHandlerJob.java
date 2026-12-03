package com.onesignal;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public final class ADMMessageHandlerJob extends com.amazon.device.messaging.ADMMessageHandlerJobBase {
    public ADMMessageHandlerJob() {
        super();
    }

    protected void onMessage(android.content.Context p0, android.content.Intent p1) {
        if (p1 != 0) {
            Bundle p1 = p1.getExtras();
        } else {
        }
        ADMMessageHandlerJob$onMessage$bundleReceiverCallback$1 v0 = new ADMMessageHandlerJob$onMessage$bundleReceiverCallback$1(0, p0);
        NotificationBundleProcessor.processBundleFromReceiver(p0, 0, v0);
    }

    protected void onRegistered(android.content.Context p0, String p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("ADM registration ID: ");
        v0.append(p1);
        String v0 = v0.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v0);
        PushRegistratorADM.fireCallback(p1);
    }

    protected void onRegistrationError(android.content.Context p0, String p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("ADM:onRegistrationError: ");
        v0.append(p1);
        String v0 = v0.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v0);
        boolean p1 = t.a("INVALID_SENDER", p1);
        if (p1 != 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.");
        }
        PushRegistratorADM.fireCallback(0);
    }

    protected void onUnregistered(android.content.Context p0, String p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("ADM:onUnregistered: ");
        v0.append(p1);
        String p1 = v0.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p1);
    }

    // === Inner / Anonymous Class: ADMMessageHandlerJob$onMessage$bundleReceiverCallback$1 ===
    // Source file: SourceFile
    public final class ADMMessageHandlerJob$onMessage$bundleReceiverCallback$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final android.os.Bundle $bundle;
        final android.content.Context $context;

        ADMMessageHandlerJob$onMessage$bundleReceiverCallback$1(android.os.Bundle p0, android.content.Context p1) {
            this.$bundle = p0;
            this.$context = p1;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            if (p0 != 0) {
                boolean p0 = p0.processed();
                if (p0 != 0) {
                    return;
                }
            }
            JSONObject p0 = NotificationBundleProcessor.bundleAsJSONObject(this.$bundle);
            t.e(p0, "NotificationBundleProces…undleAsJSONObject(bundle)");
            OSNotification v0 = new OSNotification(p0);
            OSNotificationGenerationJob v1 = new OSNotificationGenerationJob(this.$context);
            v1.setJsonPayload(p0);
            v1.setContext(this.$context);
            v1.setNotification(v0);
            NotificationBundleProcessor.processJobForDisplay(v1, 1);
        }

    }
}
