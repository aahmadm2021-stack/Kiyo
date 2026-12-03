package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
class ImmutableJSONObject {
    private final org.json.JSONObject jsonObject;

    public ImmutableJSONObject() {
        super();
        JSONObject v0 = new JSONObject();
        this.jsonObject = v0;
    }

    public ImmutableJSONObject(org.json.JSONObject p0) {
        super();
        this.jsonObject = p0;
    }

    public long getLong(String p0) {
        long v0 = this.jsonObject.getLong(p0);
        return v0;
    }

    public boolean has(String p0) {
        boolean p0 = this.jsonObject.has(p0);
        return p0;
    }

    public Object opt(String p0) {
        Object p0 = this.jsonObject.opt(p0);
        return p0;
    }

    public boolean optBoolean(String p0) {
        boolean p0 = this.jsonObject.optBoolean(p0);
        return p0;
    }

    public boolean optBoolean(String p0, boolean p1) {
        boolean p0 = this.jsonObject.optBoolean(p0, p1);
        return p0;
    }

    public int optInt(String p0) {
        int p0 = this.jsonObject.optInt(p0);
        return p0;
    }

    public int optInt(String p0, int p1) {
        int p0 = this.jsonObject.optInt(p0, p1);
        return p0;
    }

    public org.json.JSONObject optJSONObject(String p0) {
        JSONObject p0 = this.jsonObject.optJSONObject(p0);
        return p0;
    }

    public long optLong(String p0) {
        long v0 = this.jsonObject.optLong(p0);
        return v0;
    }

    public String optString(String p0) {
        String p0 = this.jsonObject.optString(p0);
        return p0;
    }

    public String optString(String p0, String p1) {
        String p0 = this.jsonObject.optString(p0, p1);
        return p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("ImmutableJSONObject{jsonObject=");
        v0.append(this.jsonObject);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}