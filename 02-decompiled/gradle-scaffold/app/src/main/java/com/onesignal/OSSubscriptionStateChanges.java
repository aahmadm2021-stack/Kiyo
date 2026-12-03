package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSSubscriptionStateChanges {
    private com.onesignal.OSSubscriptionState from;
    private com.onesignal.OSSubscriptionState to;

    public OSSubscriptionStateChanges(com.onesignal.OSSubscriptionState p0, com.onesignal.OSSubscriptionState p1) {
        super();
        this.from = p0;
        this.to = p1;
    }

    public com.onesignal.OSSubscriptionState getFrom() {
        return this.from;
    }

    public com.onesignal.OSSubscriptionState getTo() {
        return this.to;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            JSONObject v2 = this.from.toJSONObject();
            v0.put("from", v2);
            JSONObject v2 = this.to.toJSONObject();
            v0.put("to", v2);
        }
        catch (Throwable e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        JSONObject v0 = this.toJSONObject();
        String v0 = v0.toString();
        return v0;
    }

}