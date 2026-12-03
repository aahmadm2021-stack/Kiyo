package com.onesignal;

import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import org.json.JSONObject;

// Source file: SourceFile
class OSNotificationFormatHelper {
    public static final String PAYLOAD_OS_NOTIFICATION_ID;
    public static final String PAYLOAD_OS_ROOT_CUSTOM;

    OSNotificationFormatHelper() {
        super();
    }

    private static String getOSNotificationIdFromBundle(android.os.Bundle p0) {
        if (p0 != 0) {
            boolean v1 = p0.isEmpty();
            if (v1 != 0) {
            } else {
                String p0 = p0.getString("custom", 0);
                if (p0 != 0) {
                    String p0 = OSNotificationFormatHelper.getOSNotificationIdFromJsonString(p0);
                    return p0;
                }
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Not a OneSignal formatted Bundle. No 'custom' field in the bundle.");
            }
        }
        return 0;
    }

    static String getOSNotificationIdFromJson(org.json.JSONObject p0) {
        if (p0 == 0) {
            return 0;
        }
        String p0 = p0.optString("custom", 0);
        String p0 = OSNotificationFormatHelper.getOSNotificationIdFromJsonString(p0);
        return p0;
    }

    private static String getOSNotificationIdFromJsonString(String p0) {
        try {
            JSONObject v2 = new JSONObject(p0);
            boolean p0 = v2.has("i");
            if (p0 != 0) {
                String p0 = v2.optString("i", 0);
                return p0;
            }
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Not a OneSignal formatted JSON string. No 'i' field in custom.");
        }
        catch (JSONException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Not a OneSignal formatted JSON String, error parsing string as JSON.");
            return 0;
        }
    }

    static boolean isOneSignalBundle(android.os.Bundle p0) {
        String p0 = OSNotificationFormatHelper.getOSNotificationIdFromBundle(p0);
        if (p0 != 0) {
        } else {
        }
        return 0;
    }

    static boolean isOneSignalIntent(android.content.Intent p0) {
        if (p0 == 0) {
            return 0;
        }
        Bundle p0 = 0.getExtras();
        boolean p0 = OSNotificationFormatHelper.isOneSignalBundle(p0);
        return p0;
    }

}