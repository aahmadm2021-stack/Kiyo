package com.onesignal.outcomes.domain;

import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSOutcomeSourceBody {
    private org.json.JSONArray inAppMessagesIds;
    private org.json.JSONArray notificationIds;

    public OSOutcomeSourceBody() {
        super(0, 0, 3, 0);
    }

    public OSOutcomeSourceBody(org.json.JSONArray p0) {
        super(p0, 0, 2, 0);
    }

    public OSOutcomeSourceBody(org.json.JSONArray p0, org.json.JSONArray p1) {
        super();
        this.notificationIds = p0;
        this.inAppMessagesIds = p1;
    }

    public OSOutcomeSourceBody(org.json.JSONArray p0, org.json.JSONArray p1, int p2, kotlin.jvm.internal.o p3) {
        if ((p2 & 1) != 0) {
            JSONArray p0 = new JSONArray();
        }
        if ((p2 & 2) != 0) {
            JSONArray p1 = new JSONArray();
        }
        super(p0, p1);
    }

    public final org.json.JSONArray getInAppMessagesIds() {
        return this.inAppMessagesIds;
    }

    public final org.json.JSONArray getNotificationIds() {
        return this.notificationIds;
    }

    public final void setInAppMessagesIds(org.json.JSONArray p0) {
        this.inAppMessagesIds = p0;
    }

    public final void setNotificationIds(org.json.JSONArray p0) {
        this.notificationIds = p0;
    }

    public final org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        JSONObject v0 = v0.put("notification_ids", this.notificationIds);
        JSONObject v0 = v0.put("in_app_message_ids", this.inAppMessagesIds);
        t.e(v0, "JSONObject()\n        .pu…AM_IDS, inAppMessagesIds)");
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSOutcomeSourceBody{notificationIds=");
        v0.append(this.notificationIds);
        v0.append(", inAppMessagesIds=");
        v0.append(this.inAppMessagesIds);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}