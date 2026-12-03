package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
class OSReceiveReceiptRepository {
    private static final String APP_ID;
    private static final String DEVICE_TYPE;
    private static final String PLAYER_ID;

    OSReceiveReceiptRepository() {
        super();
    }

    void sendReceiveReceipt(String p0, String p1, Integer p2, String p3, com.onesignal.OneSignalRestClient$ResponseHandler p4) {
        try {
            JSONObject v0 = new JSONObject();
            JSONObject p0 = v0.put("app_id", p0);
            JSONObject p0 = p0.put("player_id", p1);
            if (p2 != 0) {
                p0.put("device_type", p2);
            }
            StringBuilder p1 = new StringBuilder();
            p1.append("notifications/");
            p1.append(p3);
            p1.append("/report_received");
            String p1 = p1.toString();
            OneSignalRestClient.put(p1, p0, p4);
        }
        catch (JSONException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Generating direct receive receipt:JSON Failed.", e);
        }
    }

}