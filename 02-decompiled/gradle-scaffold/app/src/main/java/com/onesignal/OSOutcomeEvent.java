package com.onesignal;

import com.onesignal.influence.domain.OSInfluenceType;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import com.onesignal.outcomes.domain.OSOutcomeSource;
import com.onesignal.outcomes.domain.OSOutcomeSourceBody;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OSOutcomeEvent {
    private static final String NOTIFICATION_IDS;
    private static final String OUTCOME_ID;
    private static final String SESSION;
    private static final String TIMESTAMP;
    private static final String WEIGHT;
    private String name;
    private org.json.JSONArray notificationIds;
    private com.onesignal.influence.domain.OSInfluenceType session;
    private long timestamp;
    private Float weight;

    public OSOutcomeEvent(com.onesignal.influence.domain.OSInfluenceType p0, org.json.JSONArray p1, String p2, long p3, float p4) {
        super();
        this.session = p0;
        this.notificationIds = p1;
        this.name = p2;
        this.timestamp = p3;
        Float p0 = Float.valueOf(p5);
        this.weight = p0;
    }

    public static com.onesignal.OSOutcomeEvent fromOutcomeEventParamsV2toOutcomeEventV1(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        OSOutcomeSource v1 = p0.getOutcomeSource();
        if (v1 != 0) {
            OSOutcomeSource v1 = p0.getOutcomeSource();
            OSOutcomeSourceBody v2 = v1.getDirectBody();
            if (v2 != 0) {
                OSOutcomeSourceBody v2 = v1.getDirectBody();
                JSONArray v2 = v2.getNotificationIds();
                if (v2 != 0) {
                    OSOutcomeSourceBody v2 = v1.getDirectBody();
                    JSONArray v2 = v2.getNotificationIds();
                    int v2 = v2.length();
                    if (v2 > 0) {
                        OSOutcomeSourceBody v1 = v1.getDirectBody();
                        JSONArray v1 = v1.getNotificationIds();
                    } else {
                        OSOutcomeSourceBody v2 = v1.getIndirectBody();
                        if (v2 != 0) {
                            OSOutcomeSourceBody v2 = v1.getIndirectBody();
                            JSONArray v2 = v2.getNotificationIds();
                            if (v2 != 0) {
                                OSOutcomeSourceBody v2 = v1.getIndirectBody();
                                JSONArray v2 = v2.getNotificationIds();
                                int v2 = v2.length();
                                if (v2 > 0) {
                                OSOutcomeSourceBody v1 = v1.getIndirectBody();
                                JSONArray v1 = v1.getNotificationIds();
                                } else {
                                }
                                String v5 = p0.getOutcomeId();
                                long v6 = p0.getTimestamp();
                                float v8 = p0.getWeight();
                                new OSOutcomeEvent().<init>(OSInfluenceType.INDIRECT, 0, v5, v6, v7, v8);
                                return new OSOutcomeEvent();
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (p0 != 0) {
            Class v2 = this.getClass();
            Class v3 = p0.getClass();
            if (v2 != v3) {
            } else {
                boolean v2 = this.session.equals(((OSOutcomeEvent) p0).session);
                if (v2 != 0) {
                    boolean v2 = this.notificationIds.equals(((OSOutcomeEvent) p0).notificationIds);
                    if (v2 != 0) {
                        boolean v2 = this.name.equals(((OSOutcomeEvent) p0).name);
                        if (v2 != 0) {
                            if (Double.compare(this.timestamp, ((OSOutcomeEvent) p0).timestamp) == 0) {
                                boolean p0 = this.weight.equals(((OSOutcomeEvent) p0).weight);
                                if (p0 != 0) {
                                } else {
                                }
                                return 0;
                                return 0;
                            }
                        }
                    }
                }
            }
        }
    }

    public String getName() {
        return this.name;
    }

    public org.json.JSONArray getNotificationIds() {
        return this.notificationIds;
    }

    public com.onesignal.influence.domain.OSInfluenceType getSession() {
        return this.session;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public float getWeight() {
        float v0 = this.weight.floatValue();
        return v0;
    }

    public int hashCode() {
        new Object[][5][0] = this.session;
        new Object[][5][1] = this.notificationIds;
        new Object[][5][2] = this.name;
        Long v2 = Long.valueOf(this.timestamp, v6);
        new Object[][5][3] = v2;
        new Object[][5][4] = this.weight;
        if (0 < 5) {
            if (new Object[][5][0] == 0) {
            } else {
                int v5 = 0.hashCode();
            }
            // loop back -> :goto_21
        }
        return ((1 * 31) + v5);
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        v0.put("session", this.session);
        v0.put("notification_ids", this.notificationIds);
        v0.put("id", this.name);
        v0.put("timestamp", this.timestamp, v3);
        v0.put("weight", this.weight);
        return v0;
    }

    public org.json.JSONObject toJSONObjectForMeasure() {
        JSONObject v0 = new JSONObject();
        if (this.notificationIds != 0) {
            int v1 = this.notificationIds.length();
            if (v1 > 0) {
                v0.put("notification_ids", this.notificationIds);
            }
        }
        v0.put("id", this.name);
        float v1 = this.weight.floatValue();
        if (Double.compare(v1, 0) > 0) {
            v0.put("weight", this.weight);
        }
        if (Double.compare(this.timestamp, 0) > 0) {
            v0.put("timestamp", this.timestamp, this.weight);
        }
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OutcomeEvent{session=");
        v0.append(this.session);
        v0.append(", notificationIds=");
        v0.append(this.notificationIds);
        v0.append(", name='");
        v0.append(this.name);
        v0.append(39);
        v0.append(", timestamp=");
        v0.append(this.timestamp, v2);
        v0.append(", weight=");
        v0.append(this.weight);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}