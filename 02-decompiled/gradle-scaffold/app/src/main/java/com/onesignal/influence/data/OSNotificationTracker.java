package com.onesignal.influence.data;

import com.onesignal.OSLogger;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import kotlin.jvm.internal.t;
import kotlin.v;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSNotificationTracker extends com.onesignal.influence.data.OSChannelTracker {
    public OSNotificationTracker(com.onesignal.influence.data.OSInfluenceDataRepository p0, com.onesignal.OSLogger p1, com.onesignal.OSTime p2) {
        t.f(p0, "dataRepository");
        t.f(p1, "logger");
        t.f(p2, "timeProvider");
        super(p0, p1, p2);
    }

    public void addSessionData(org.json.JSONObject p0, com.onesignal.influence.domain.OSInfluence p1) {
        t.f(p0, "jsonObject");
        t.f(p1, "influence");
        OSInfluenceType v0 = p1.getInfluenceType();
        boolean v0 = v0.isAttributed();
        if (v0 != 0) {
            try {
                OSInfluenceType v1 = p1.getInfluenceType();
                boolean v1 = v1.isDirect();
                p0.put("direct", v1);
                JSONArray p1 = p1.getIds();
                p0.put("notification_ids", p1);
            }
            catch (JSONException e) {
                OSLogger p1 = this.getLogger();
                p1.error("Generating notification tracker addSessionData JSONObject ", e);
            }
        }
    }

    public void cacheState() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        OSInfluenceType v1 = this.getInfluenceType();
        if (v1 != 0) {
        } else {
        }
        v0.cacheNotificationInfluenceType(OSInfluenceType.UNATTRIBUTED);
        OSInfluenceDataRepository v0 = this.getDataRepository();
        String v1 = this.getDirectId();
        v0.cacheNotificationOpenId(v1);
    }

    public int getChannelLimit() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        int v0 = v0.getNotificationLimit();
        return v0;
    }

    public com.onesignal.influence.domain.OSInfluenceChannel getChannelType() {
        return OSInfluenceChannel.NOTIFICATION;
    }

    public String getIdTag() {
        return "notification_id";
    }

    public int getIndirectAttributionWindow() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        int v0 = v0.getNotificationIndirectAttributionWindow();
        return v0;
    }

    public org.json.JSONArray getLastChannelObjects() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        JSONArray v0 = v0.getLastNotificationsReceivedData();
        return v0;
    }

    public org.json.JSONArray getLastChannelObjectsReceivedByNewId(String p0) {
        try {
            JSONArray p0 = this.getLastChannelObjects();
        }
        catch (JSONException e) {
            OSLogger v0 = this.getLogger();
            v0.error("Generating Notification tracker getLastChannelObjects JSONObject ", e);
            JSONArray p0 = new JSONArray();
            return p0;
        }
    }

    public void initInfluencedTypeFromCache() {
        OSInfluenceDataRepository v0 = this.getDataRepository();
        OSInfluenceType v0 = v0.getNotificationCachedInfluenceType();
        boolean v1 = v0.isIndirect();
        if (v1 != 0) {
            JSONArray v1 = this.getLastReceivedIds();
            this.setIndirectIds(v1);
        } else {
            boolean v1 = v0.isDirect();
            if (v1 != 0) {
                OSInfluenceDataRepository v1 = this.getDataRepository();
                String v1 = v1.getCachedNotificationOpenId();
                this.setDirectId(v1);
            }
        }
        this.setInfluenceType(v0);
        OSLogger v0 = this.getLogger();
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal NotificationTracker initInfluencedTypeFromCache: ");
        v1.append(this);
        String v1 = v1.toString();
        v0.debug(v1);
    }

    public void saveChannelObjects(org.json.JSONArray p0) {
        t.f(p0, "channelObjects");
        OSInfluenceDataRepository v0 = this.getDataRepository();
        v0.saveNotifications(p0);
    }

}