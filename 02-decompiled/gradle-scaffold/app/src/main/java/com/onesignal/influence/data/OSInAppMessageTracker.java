package com.onesignal.influence.data;

import com.onesignal.OSLogger;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import kotlin.jvm.internal.t;
import kotlin.v;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSInAppMessageTracker extends com.onesignal.influence.data.OSChannelTracker {
    public OSInAppMessageTracker(com.onesignal.influence.data.OSInfluenceDataRepository p0, com.onesignal.OSLogger p1, com.onesignal.OSTime p2) {
        t.f(p0, "dataRepository");
        t.f(p1, "logger");
        t.f(p2, "timeProvider");
        super(p0, p1, p2);
    }

    public void addSessionData(org.json.JSONObject p0, com.onesignal.influence.domain.OSInfluence p1) {
        t.f(p0, "jsonObject");
        t.f(p1, "influence");
    }

    public void cacheState() {
        OSInfluenceType v0 = this.getInfluenceType();
        if (v0 != 0) {
        } else {
        }
        OSInfluenceDataRepository v1 = this.getDataRepository();
        if (OSInfluenceType.UNATTRIBUTED == OSInfluenceType.DIRECT) {
        }
        v1.cacheIAMInfluenceType(OSInfluenceType.INDIRECT);
    }

    public int getChannelLimit() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        int v0 = v0.getIamLimit();
        return v0;
    }

    public com.onesignal.influence.domain.OSInfluenceChannel getChannelType() {
        return OSInfluenceChannel.IAM;
    }

    public String getIdTag() {
        return "iam_id";
    }

    public int getIndirectAttributionWindow() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        int v0 = v0.getIamIndirectAttributionWindow();
        return v0;
    }

    public org.json.JSONArray getLastChannelObjects() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        JSONArray v0 = v0.getLastIAMsReceivedData();
        return v0;
    }

    public org.json.JSONArray getLastChannelObjectsReceivedByNewId(String p0) {
        try {
            JSONArray v0 = this.getLastChannelObjects();
        }
        try {
            JSONArray v1 = new JSONArray();
            int v2 = v0.length();
            if (0 < v2) {
                JSONObject v4 = v0.getJSONObject(0);
                String v5 = this.getIdTag();
                String v4 = v4.getString(v5);
                boolean v4 = t.a(p0, v4);
                if ((v4 ^ 1) != 0) {
                    JSONObject v4 = v0.getJSONObject(0);
                    v1.put(v4);
                }
            }
            // loop back -> :goto_e
        }
        catch (JSONException e) {
            OSLogger v1 = this.getLogger();
            v1.error("Generating tracker lastChannelObjectReceived get JSONObject ", e);
            return v1;
            catch (JSONException e) {
                OSLogger v0 = this.getLogger();
                v0.error("Generating IAM tracker getLastChannelObjects JSONObject ", e);
                JSONArray p0 = new JSONArray();
                return p0;
            }
        }
    }

    public void initInfluencedTypeFromCache() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        OSInfluenceType v0 = v0.getIamCachedInfluenceType();
        boolean v1 = v0.isIndirect();
        if (v1 != 0) {
            JSONArray v1 = this.getLastReceivedIds();
            this.setIndirectIds(v1);
        }
        this.setInfluenceType(v0);
        OSLogger v0 = this.getLogger();
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal InAppMessageTracker initInfluencedTypeFromCache: ");
        v1.append(this);
        String v1 = v1.toString();
        v0.debug(v1);
    }

    public void saveChannelObjects(org.json.JSONArray p0) {
        t.f(p0, "channelObjects");
        OSInfluenceDataRepository v0 = this.getDataRepository();
        v0.saveIAMs(p0);
    }

}