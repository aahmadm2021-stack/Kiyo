package com.onesignal;

import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessageTag {
    private static final String ADD_TAGS;
    private static final String REMOVE_TAGS;
    private org.json.JSONObject tagsToAdd;
    private org.json.JSONArray tagsToRemove;

    OSInAppMessageTag(org.json.JSONObject p0) {
        super();
        boolean v1 = p0.has("adds");
        if (v1 != 0) {
            JSONObject v0 = p0.getJSONObject("adds");
        } else {
        }
        this.tagsToAdd = 0;
        boolean v1 = p0.has("removes");
        if (v1 != 0) {
            JSONArray v2 = p0.getJSONArray("removes");
        }
        this.tagsToRemove = v2;
    }

    public org.json.JSONObject getTagsToAdd() {
        return this.tagsToAdd;
    }

    public org.json.JSONArray getTagsToRemove() {
        return this.tagsToRemove;
    }

    public void setTagsToAdd(org.json.JSONObject p0) {
        this.tagsToAdd = p0;
    }

    public void setTagsToRemove(org.json.JSONArray p0) {
        this.tagsToRemove = p0;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            if (this.tagsToAdd != 0) {
                v0.put("adds", this.tagsToAdd);
            }
            if (this.tagsToRemove != 0) {
                v0.put("removes", this.tagsToRemove);
            }
            catch (JSONException e) {
                e.printStackTrace();
                return v0;
            }
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSInAppMessageTag{adds=");
        v0.append(this.tagsToAdd);
        v0.append(", removes=");
        v0.append(this.tagsToRemove);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}