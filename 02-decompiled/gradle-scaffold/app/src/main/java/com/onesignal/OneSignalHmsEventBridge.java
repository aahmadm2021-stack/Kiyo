package com.onesignal;

import com.huawei.hms.push.RemoteMessage;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

// Source file: SourceFile
public class OneSignalHmsEventBridge {
    public static final String HMS_SENT_TIME_KEY;
    public static final String HMS_TTL_KEY;
    private static final java.util.concurrent.atomic.AtomicBoolean firstToken;

    static {
        AtomicBoolean v0 = new AtomicBoolean(1);
        OneSignalHmsEventBridge.firstToken = v0;
    }

    public OneSignalHmsEventBridge() {
        super();
    }

    public static void onMessageReceived(android.content.Context p0, com.huawei.hms.push.RemoteMessage p1) {
        String v0 = p1.getData();
        try {
            String v2 = p1.getData();
            JSONObject v1 = new JSONObject(v2);
            int v2 = p1.getTtl();
        }
        if (v2 == 0) {
            try {
                v1.put("hms.ttl", 259200);
            } else {
                int v2 = p1.getTtl();
                v1.put("hms.ttl", v2);
            }
            long v2 = p1.getSentTime();
        }
        if (Double.compare(v2, 0) == 0) {
            try {
                OSTime p1 = OneSignal.getTime();
                long v4 = p1.getCurrentTimeMillis();
                v1.put("hms.sent_time", v4, v5);
            } else {
                long v4 = p1.getSentTime();
                v1.put("hms.sent_time", v4, v5);
            }
            String v0 = v1.toString();
        }
        catch (JSONException e) {
            catch (JSONException e) {
                catch (JSONException e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "OneSignalHmsEventBridge error when trying to create RemoteMessage data JSON");
                    NotificationPayloadProcessorHMS.processDataMessageReceived(p0, v0);
                }
            }
        }
    }

    @Deprecated
    public static void onNewToken(android.content.Context p0, String p1) {
        OneSignalHmsEventBridge.onNewToken(p0, p1, 0);
    }

    public static void onNewToken(android.content.Context p0, String p1, android.os.Bundle p2) {
        boolean p0 = OneSignalHmsEventBridge.firstToken.compareAndSet(1, 0);
        if (p0 != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("OneSignalHmsEventBridge onNewToken - HMS token: ");
            v1.append(p1);
            v1.append(" Bundle: ");
            v1.append(p2);
            String p2 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p2);
            PushRegistratorHMS.fireCallback(p1);
        } else {
            StringBuilder v1 = new StringBuilder();
            v1.append("OneSignalHmsEventBridge ignoring onNewToken - HMS token: ");
            v1.append(p1);
            v1.append(" Bundle: ");
            v1.append(p2);
            String p1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p1);
        }
    }

}