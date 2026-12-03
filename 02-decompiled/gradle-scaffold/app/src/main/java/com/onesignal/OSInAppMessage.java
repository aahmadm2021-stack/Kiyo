package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessage {
    public static final String IAM_ID;
    protected String messageId;

    OSInAppMessage(String p0) {
        super();
        this.messageId = p0;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("messageId", this.messageId);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

}