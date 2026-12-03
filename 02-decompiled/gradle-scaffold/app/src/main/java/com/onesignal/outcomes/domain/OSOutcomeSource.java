package com.onesignal.outcomes.domain;

import org.json.JSONObject;

// Source file: SourceFile
public final class OSOutcomeSource {
    private com.onesignal.outcomes.domain.OSOutcomeSourceBody directBody;
    private com.onesignal.outcomes.domain.OSOutcomeSourceBody indirectBody;

    public OSOutcomeSource(com.onesignal.outcomes.domain.OSOutcomeSourceBody p0, com.onesignal.outcomes.domain.OSOutcomeSourceBody p1) {
        super();
        this.directBody = p0;
        this.indirectBody = p1;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeSourceBody getDirectBody() {
        return this.directBody;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeSourceBody getIndirectBody() {
        return this.indirectBody;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeSource setDirectBody(com.onesignal.outcomes.domain.OSOutcomeSourceBody p0) {
        this.directBody = p0;
        return this;
    }

    public final void setDirectBody(com.onesignal.outcomes.domain.OSOutcomeSourceBody p0) {
        this.directBody = p0;
    }

    public final com.onesignal.outcomes.domain.OSOutcomeSource setIndirectBody(com.onesignal.outcomes.domain.OSOutcomeSourceBody p0) {
        this.indirectBody = p0;
        return this;
    }

    public final void setIndirectBody(com.onesignal.outcomes.domain.OSOutcomeSourceBody p0) {
        this.indirectBody = p0;
    }

    public final org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        if (this.directBody != 0) {
            JSONObject v1 = this.directBody.toJSONObject();
            v0.put("direct", v1);
        }
        if (this.indirectBody != 0) {
            JSONObject v1 = this.indirectBody.toJSONObject();
            v0.put("indirect", v1);
        }
        return v0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSOutcomeSource{directBody=");
        v0.append(this.directBody);
        v0.append(", indirectBody=");
        v0.append(this.indirectBody);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}