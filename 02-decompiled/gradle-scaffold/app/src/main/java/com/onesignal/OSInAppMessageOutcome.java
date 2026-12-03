package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessageOutcome {
    private static final String OUTCOME_NAME;
    private static final String OUTCOME_UNIQUE;
    private static final String OUTCOME_WEIGHT;
    private String name;
    private boolean unique;
    private float weight;

    OSInAppMessageOutcome(org.json.JSONObject p0) {
        super();
        String v0 = p0.getString("name");
        this.name = v0;
        boolean v1 = p0.has("weight");
        if (v1 != 0) {
            double v0 = p0.getDouble("weight");
        } else {
        }
        this.weight = 0;
        boolean v1 = p0.has("unique");
        if (v1 != 0) {
            boolean p0 = p0.getBoolean("unique");
            if (p0 != 0) {
            } else {
            }
            this.unique = 0;
        }
    }

    public String getName() {
        return this.name;
    }

    public float getWeight() {
        return this.weight;
    }

    public boolean isUnique() {
        return this.unique;
    }

    public void setName(String p0) {
        this.name = p0;
    }

    public void setUnique(boolean p0) {
        this.unique = p0;
    }

    public void setWeight(float p0) {
        this.weight = p0;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("name", this.name);
            v0.put("weight", ((double) this.weight), v3);
            v0.put("unique", this.unique);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSInAppMessageOutcome{name='");
        v0.append(this.name);
        v0.append(39);
        v0.append(", weight=");
        v0.append(this.weight);
        v0.append(", unique=");
        v0.append(this.unique);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}