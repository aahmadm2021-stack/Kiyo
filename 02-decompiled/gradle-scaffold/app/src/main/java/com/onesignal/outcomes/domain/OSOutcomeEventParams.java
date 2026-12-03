package com.onesignal.outcomes.domain;

import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public final class OSOutcomeEventParams {
    private final String outcomeId;
    private final com.onesignal.outcomes.domain.OSOutcomeSource outcomeSource;
    private long timestamp;
    private float weight;

    public OSOutcomeEventParams(String p0, com.onesignal.outcomes.domain.OSOutcomeSource p1, float p2, long p3) {
        t.f(p0, "outcomeId");
        super();
        this.outcomeId = p0;
        this.outcomeSource = p1;
        this.weight = p2;
        this.timestamp = p3;
    }

    public OSOutcomeEventParams(String p0, com.onesignal.outcomes.domain.OSOutcomeSource p1, float p2, long p3, int p4, kotlin.jvm.internal.o p5) {
        if ((p5 & 8) != 0) {
        }
        this.<init>(p0, p1, p2, 0, v5);
    }

    public final String getOutcomeId() {
        return this.outcomeId;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeSource getOutcomeSource() {
        return this.outcomeSource;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final boolean isUnattributed() {
        if (this.outcomeSource != 0) {
            OSOutcomeSourceBody v0 = this.outcomeSource.getDirectBody();
            if (v0 == 0) {
                OSOutcomeSourceBody v0 = this.outcomeSource.getIndirectBody();
                if (v0 == 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    public final void setTimestamp(long p0) {
        this.timestamp = p0;
    }

    public final void setWeight(float p0) {
        this.weight = p0;
    }

    public final org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        JSONObject v0 = v0.put("id", this.outcomeId);
        if (this.outcomeSource != 0) {
            JSONObject v1 = this.outcomeSource.toJSONObject();
            v0.put("sources", v1);
        }
        if (Double.compare(this.weight, ((float) 0)) > 0) {
            Float v1 = Float.valueOf(this.weight);
            v0.put("weight", v1);
        }
        if (Double.compare(this.timestamp, 0) > 0) {
            v0.put("timestamp", this.timestamp, "weight");
        }
        t.e(v0, "json");
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSOutcomeEventParams{outcomeId='");
        v0.append(this.outcomeId);
        v0.append(39);
        v0.append(", outcomeSource=");
        v0.append(this.outcomeSource);
        v0.append(", weight=");
        v0.append(this.weight);
        v0.append(", timestamp=");
        v0.append(this.timestamp, v2);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}