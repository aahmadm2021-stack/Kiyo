package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class NotificationPayloadProcessorHMS {
    NotificationPayloadProcessorHMS() {
        super();
    }

    private static org.json.JSONObject covertHMSOpenIntentToJson(android.content.Intent p0) {
        boolean v0 = OSNotificationFormatHelper.isOneSignalIntent(p0);
        if (v0 == 0) {
            return 0;
        }
        Bundle p0 = 0.getExtras();
        JSONObject p0 = NotificationBundleProcessor.bundleAsJSONObject(p0);
        NotificationPayloadProcessorHMS.reformatButtonClickAction(p0);
        return p0;
    }

    static void handleHMSNotificationOpenIntent(android.app.Activity p0, android.content.Intent p1) {
        Context v0 = p0.getApplicationContext();
        OneSignal.initWithContext(v0);
        if (p1 == 0) {
            return;
        }
        JSONObject p1 = NotificationPayloadProcessorHMS.covertHMSOpenIntentToJson(p1);
        if (p1 == 0) {
            return;
        }
        NotificationPayloadProcessorHMS.handleProcessJsonOpenData(p0, p1);
    }

    private static void handleProcessJsonOpenData(android.app.Activity p0, org.json.JSONObject p1) {
        boolean v0 = OSInAppMessagePreviewHandler.notificationOpened(p0, p1);
        if (v0 != 0) {
            return;
        }
        JSONArray v0 = new JSONArray();
        JSONArray v0 = v0.put(p1);
        String p1 = OSNotificationFormatHelper.getOSNotificationIdFromJson(p1);
        OneSignal.handleNotificationOpen(p0, v0, p1);
    }

    public static void processDataMessageReceived(android.content.Context p0, String p1) {
        OneSignal.initWithContext(p0);
        if (p1 == 0) {
            return;
        }
        Bundle p1 = OSUtils.jsonStringToBundle(p1);
        if (p1 == 0) {
            return;
        }
        NotificationPayloadProcessorHMS$1 v0 = new NotificationPayloadProcessorHMS$1(p0, p1);
        NotificationBundleProcessor.processBundleFromReceiver(p0, p1, v0);
    }

    private static void reformatButtonClickAction(org.json.JSONObject p0) {
        try {
            JSONObject v1 = NotificationBundleProcessor.getCustomJSONObject(p0);
            Object v1 = v1.remove("actionId");
            if (((String) v1) == 0) {
                return;
            }
            p0.put("actionId", ((String) v1));
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // === Inner / Anonymous Class: NotificationPayloadProcessorHMS$1 ===
    // Source file: SourceFile
    class NotificationPayloadProcessorHMS$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final android.os.Bundle val$bundle;
        final android.content.Context val$context;

        NotificationPayloadProcessorHMS$1(android.content.Context p0, android.os.Bundle p1) {
            this.val$context = p0;
            this.val$bundle = p1;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            if (p0 != 0) {
                boolean p0 = p0.processed();
                if (p0 != 0) {
                    return;
                }
            }
            FCMBroadcastReceiver.startFCMService(this.val$context, this.val$bundle);
        }

    }
}
