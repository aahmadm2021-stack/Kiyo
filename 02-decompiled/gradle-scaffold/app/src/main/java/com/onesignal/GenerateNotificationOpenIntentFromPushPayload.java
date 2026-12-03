package com.onesignal;

import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GenerateNotificationOpenIntentFromPushPayload {
    public static final com.onesignal.GenerateNotificationOpenIntentFromPushPayload INSTANCE;

    static {
        GenerateNotificationOpenIntentFromPushPayload v0 = new GenerateNotificationOpenIntentFromPushPayload();
        GenerateNotificationOpenIntentFromPushPayload.INSTANCE = v0;
    }

    private GenerateNotificationOpenIntentFromPushPayload() {
        super();
    }

    private final android.content.Intent openBrowserIntent(android.net.Uri p0) {
        if (p0 == 0) {
            return 0;
        }
        Intent p0 = OSUtils.openURLInBrowserIntent(0);
        return p0;
    }

    private final boolean shouldOpenApp(boolean p0, org.json.JSONObject p1) {
        String p1 = OSInAppMessagePreviewHandler.inAppPreviewPushUUID(p1);
        if (p1 != 0) {
        } else {
        }
        return (p0 | 0);
    }

    public final com.onesignal.GenerateNotificationOpenIntent create(android.content.Context p0, org.json.JSONObject p1) {
        t.f(p0, "context");
        t.f(p1, "fcmPayload");
        OSNotificationOpenBehaviorFromPushPayload v0 = new OSNotificationOpenBehaviorFromPushPayload(p0, p1);
        Uri v2 = v0.getUri();
        Intent v2 = this.openBrowserIntent(v2);
        boolean v0 = v0.getShouldOpenApp();
        boolean p1 = this.shouldOpenApp(v0, p1);
        GenerateNotificationOpenIntent v1 = new GenerateNotificationOpenIntent(p0, v2, p1);
        return v1;
    }

}