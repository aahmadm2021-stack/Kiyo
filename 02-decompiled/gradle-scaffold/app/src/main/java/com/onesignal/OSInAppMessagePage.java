package com.onesignal;

import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessagePage {
    private String pageId;
    private String pageIndex;

    public OSInAppMessagePage(org.json.JSONObject p0) {
        t.f(p0, "jsonObject");
        super();
        String v0 = p0.optString("pageId", 0);
        this.pageId = v0;
        String p0 = p0.optString("pageIndex", 0);
        this.pageIndex = p0;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageIndex() {
        return this.pageIndex;
    }

    public final void setPageId(String p0) {
        this.pageId = p0;
    }

    public final void setPageIndex(String p0) {
        this.pageIndex = p0;
    }

    public final org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("pageId", this.pageId);
            v0.put("pageIndex", this.pageIndex);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

}