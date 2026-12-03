package com.onesignal.influence.domain;

import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSInfluence {
    private org.json.JSONArray ids;
    private com.onesignal.influence.domain.OSInfluenceChannel influenceChannel;
    private com.onesignal.influence.domain.OSInfluenceType influenceType;

    public OSInfluence(com.onesignal.influence.domain.OSInfluenceChannel p0, com.onesignal.influence.domain.OSInfluenceType p1, org.json.JSONArray p2) {
        t.f(p0, "influenceChannel");
        t.f(p1, "influenceType");
        super();
        this.influenceChannel = p0;
        this.influenceType = p1;
        this.ids = p2;
    }

    public OSInfluence(String p0) {
        t.f(p0, "jsonString");
        super();
        JSONObject v0 = new JSONObject(p0);
        String p0 = v0.getString("influence_channel");
        String v1 = v0.getString("influence_type");
        String v0 = v0.getString("influence_ids");
        OSInfluenceChannel p0 = OSInfluenceChannel.Companion.fromString(p0);
        this.influenceChannel = p0;
        OSInfluenceType p0 = OSInfluenceType.Companion.fromString(v1);
        this.influenceType = p0;
        t.e(v0, "ids");
        int p0 = v0.length();
        if (p0 == 0) {
        } else {
        }
        if (0 != 0) {
        } else {
            JSONArray p0 = new JSONArray(v0);
        }
        this.ids = p0;
    }

    public final com.onesignal.influence.domain.OSInfluence copy() {
        OSInfluence v0 = new OSInfluence(this.influenceChannel, this.influenceType, this.ids);
        return v0;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v3 = p0.getClass();
            boolean v2 = t.a(OSInfluence.class, v3);
            if ((v2 ^ 1) != 0) {
            } else {
                if (this.influenceChannel == ((OSInfluence) p0).influenceChannel) {
                    if (this.influenceType == ((OSInfluence) p0).influenceType) {
                    } else {
                    }
                    return 0;
                    return 0;
                }
            }
        }
    }

    public final String getDirectId() {
        if (this.ids != 0) {
            int v2 = this.ids.length();
            if (v2 > 0) {
                String v0 = this.ids.getString(0);
            }
        }
        return v0;
    }

    public final org.json.JSONArray getIds() {
        return this.ids;
    }

    public final com.onesignal.influence.domain.OSInfluenceChannel getInfluenceChannel() {
        return this.influenceChannel;
    }

    public final com.onesignal.influence.domain.OSInfluenceType getInfluenceType() {
        return this.influenceType;
    }

    public int hashCode() {
        int v0 = this.influenceChannel.hashCode();
        int v1 = this.influenceType.hashCode();
        return ((v0 * 31) + v1);
    }

    public final void setIds(org.json.JSONArray p0) {
        this.ids = p0;
    }

    public final void setInfluenceType(com.onesignal.influence.domain.OSInfluenceType p0) {
        t.f(p0, "<set-?>");
        this.influenceType = p0;
    }

    public final String toJSONString() {
        JSONObject v0 = new JSONObject();
        String v1 = this.influenceChannel.toString();
        JSONObject v0 = v0.put("influence_channel", v1);
        String v1 = this.influenceType.toString();
        JSONObject v0 = v0.put("influence_type", v1);
        if (this.ids != 0) {
            String v1 = String.valueOf(this.ids);
        } else {
        }
        JSONObject v0 = v0.put("influence_ids", "");
        String v0 = v0.toString();
        t.e(v0, "JSONObject()\n        .pu…e \"\")\n        .toString()");
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("SessionInfluence{influenceChannel=");
        v0.append(this.influenceChannel);
        v0.append(", influenceType=");
        v0.append(this.influenceType);
        v0.append(", ids=");
        v0.append(this.ids);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}