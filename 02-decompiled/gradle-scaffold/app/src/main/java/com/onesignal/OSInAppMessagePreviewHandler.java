package com.onesignal;

import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSInAppMessagePreviewHandler {
    public static final com.onesignal.OSInAppMessagePreviewHandler INSTANCE;

    static {
        OSInAppMessagePreviewHandler v0 = new OSInAppMessagePreviewHandler();
        OSInAppMessagePreviewHandler.INSTANCE = v0;
    }

    private OSInAppMessagePreviewHandler() {
        super();
    }

    public static final String inAppPreviewPushUUID(org.json.JSONObject p0) {
        t.f(p0, "payload");
        try {
            JSONObject p0 = NotificationBundleProcessor.getCustomJSONObject(p0);
            t.e(p0, "NotificationBundleProces…CustomJSONObject(payload)");
        }
        boolean v2 = p0.has("a");
        if (v2 == 0) {
            return 0;
        }
        JSONObject p0 = p0.optJSONObject("a");
        if (p0 != 0) {
            boolean v2 = p0.has("os_in_app_message_preview_id");
            if (v2 != 0) {
                String p0 = p0.optString("os_in_app_message_preview_id");
            }
        }
        catch (JSONException e) {
            return p0;
        }
    }

    public static final boolean notificationOpened(android.app.Activity p0, org.json.JSONObject p1) {
        t.f(p0, "activity");
        t.f(p1, "jsonData");
        String v0 = OSInAppMessagePreviewHandler.inAppPreviewPushUUID(p1);
        if (v0 != 0) {
            JSONArray v1 = new JSONArray();
            JSONArray p1 = v1.put(p1);
            OneSignal.openDestinationActivity(p0, p1);
            OSInAppMessageController p0 = OneSignal.getInAppMessageController();
            p0.displayPreviewMessage(v0);
            return 1;
        }
        return 0;
    }

    public static final boolean notificationReceived(android.content.Context p0, android.os.Bundle p1) {
        JSONObject p1 = NotificationBundleProcessor.bundleAsJSONObject(p1);
        t.e(p1, "NotificationBundleProces…undleAsJSONObject(bundle)");
        String v0 = OSInAppMessagePreviewHandler.inAppPreviewPushUUID(p1);
        if (v0 != 0) {
            boolean v1 = OneSignal.isAppActive();
            if (v1 != 0) {
                OSInAppMessageController p0 = OneSignal.getInAppMessageController();
                p0.displayPreviewMessage(v0);
            } else {
                boolean v0 = OSInAppMessagePreviewHandler.INSTANCE.shouldDisplayNotification();
                if (v0 != 0) {
                    OSNotificationGenerationJob v0 = new OSNotificationGenerationJob(p0, p1);
                    GenerateNotification.displayIAMPreviewNotification(v0);
                }
            }
            return 1;
        }
        return 0;
    }

    private final boolean shouldDisplayNotification() {
        return 1;
    }

}