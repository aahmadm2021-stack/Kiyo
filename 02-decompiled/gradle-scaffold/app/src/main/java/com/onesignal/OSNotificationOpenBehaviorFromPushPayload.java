package com.onesignal;

import android.net.Uri;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSNotificationOpenBehaviorFromPushPayload {
    private final android.content.Context context;
    private final org.json.JSONObject fcmPayload;

    public OSNotificationOpenBehaviorFromPushPayload(android.content.Context p0, org.json.JSONObject p1) {
        t.f(p0, "context");
        t.f(p1, "fcmPayload");
        super();
        this.context = p0;
        this.fcmPayload = p1;
    }

    public final boolean getShouldOpenApp() {
        boolean v0 = OSNotificationOpenAppSettings.INSTANCE.getShouldOpenActivity(this.context);
        if (v0 != 0) {
            Uri v0 = this.getUri();
            if (v0 == 0) {
            } else {
            }
            return 0;
        }
    }

    public final android.net.Uri getUri() {
        boolean v1 = OSNotificationOpenAppSettings.INSTANCE.getShouldOpenActivity(this.context);
        if (v1 == 0) {
            return 0;
        }
        boolean v0 = OSNotificationOpenAppSettings.INSTANCE.getSuppressLaunchURL(this.context);
        if (v0 != 0) {
            return 0;
        }
        String v1 = this.fcmPayload.optString("custom");
        JSONObject v0 = new JSONObject(v1);
        boolean v3 = v0.has("u");
        if (v3 != 0) {
            String v0 = v0.optString("u");
            boolean v1 = t.a(v0, "");
            if ((v1 ^ 1) != 0) {
                t.e(v0, "url");
                int v1 = v0.length();
                if (0 <= (v1 - 1)) {
                    if (0 == 0) {
                    } else {
                    }
                    char v6 = v0.charAt((v1 - 1));
                    int v6 = t.h(v6, 32);
                    if (v6 <= 0) {
                    } else {
                    }
                    if (0 == 0) {
                        if (0 == 0) {
                            // loop back -> :goto_45
                        }
                        // loop back -> :goto_45
                    }
                    if (0 == 0) {
                    } else {
                        // loop back -> :goto_45
                    }
                }
                CharSequence v0 = v0.subSequence((0 + 1), (((v1 - 1) + -1) + 1));
                String v0 = v0.toString();
                Uri v0 = Uri.parse(v0);
                return v0;
            }
        }
        return 0;
    }

}