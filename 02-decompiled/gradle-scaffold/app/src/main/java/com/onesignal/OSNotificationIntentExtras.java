package com.onesignal;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSNotificationIntentExtras {
    private org.json.JSONArray dataArray;
    private org.json.JSONObject jsonData;

    public OSNotificationIntentExtras(org.json.JSONArray p0, org.json.JSONObject p1) {
        super();
        this.dataArray = p0;
        this.jsonData = p1;
    }

    public static com.onesignal.OSNotificationIntentExtras copy$default(com.onesignal.OSNotificationIntentExtras p0, org.json.JSONArray p1, org.json.JSONObject p2, int p3, Object p4) {
        if ((p3 & 1) != 0) {
        }
        if ((p3 & 2) != 0) {
        }
        OSNotificationIntentExtras p0 = p0.copy(p0.dataArray, p0.jsonData);
        return p0;
    }

    public final org.json.JSONArray component1() {
        return this.dataArray;
    }

    public final org.json.JSONObject component2() {
        return this.jsonData;
    }

    public final com.onesignal.OSNotificationIntentExtras copy(org.json.JSONArray p0, org.json.JSONObject p1) {
        OSNotificationIntentExtras v0 = new OSNotificationIntentExtras(p0, p1);
        return v0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            if ((p0 instanceof OSNotificationIntentExtras) != 0) {
                boolean v0 = t.a(this.dataArray, ((OSNotificationIntentExtras) p0).dataArray);
                if (v0 != 0) {
                    boolean p0 = t.a(this.jsonData, ((OSNotificationIntentExtras) p0).jsonData);
                    if (p0 != 0) {
                    } else {
                        return 0;
                    }
                    return 1;
                }
            }
        }
    }

    public final org.json.JSONArray getDataArray() {
        return this.dataArray;
    }

    public final org.json.JSONObject getJsonData() {
        return this.jsonData;
    }

    public int hashCode() {
        if (this.dataArray != 0) {
            int v0 = this.dataArray.hashCode();
        } else {
        }
        if (this.jsonData != 0) {
            int v1 = this.jsonData.hashCode();
        }
        return ((0 * 31) + v1);
    }

    public final void setDataArray(org.json.JSONArray p0) {
        this.dataArray = p0;
    }

    public final void setJsonData(org.json.JSONObject p0) {
        this.jsonData = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotificationIntentExtras(dataArray=");
        v0.append(this.dataArray);
        v0.append(", jsonData=");
        v0.append(this.jsonData);
        v0.append(")");
        String v0 = v0.toString();
        return v0;
    }

}