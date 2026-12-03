package com.onesignal;

import kotlin.jvm.internal.t;
import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessageContent {
    private String contentHtml;
    private Double displayDuration;
    private com.onesignal.WebViewManager$Position displayLocation;
    private boolean isFullBleed;
    private int pageHeight;
    private boolean useHeightMargin;
    private boolean useWidthMargin;

    public OSInAppMessageContent(org.json.JSONObject p0) {
        t.f(p0, "jsonObject");
        super();
        this.useHeightMargin = 1;
        this.useWidthMargin = 1;
        String v1 = p0.optString("html");
        this.contentHtml = v1;
        double v1 = p0.optDouble("display_duration");
        Double v1 = Double.valueOf(v1, v2);
        this.displayDuration = v1;
        JSONObject p0 = p0.optJSONObject("styles");
        if (p0 != 0) {
            boolean v2 = p0.optBoolean("remove_height_margin", 0);
        } else {
        }
        this.useHeightMargin = (0 ^ 1);
        if (p0 != 0) {
            boolean v1 = p0.optBoolean("remove_width_margin", 0);
        }
        this.useWidthMargin = (v1 ^ 1);
        this.isFullBleed = (this.useHeightMargin ^ 1);
    }

    public final String getContentHtml() {
        return this.contentHtml;
    }

    public final Double getDisplayDuration() {
        return this.displayDuration;
    }

    public final com.onesignal.WebViewManager$Position getDisplayLocation() {
        return this.displayLocation;
    }

    public final int getPageHeight() {
        return this.pageHeight;
    }

    public final boolean getUseHeightMargin() {
        return this.useHeightMargin;
    }

    public final boolean getUseWidthMargin() {
        return this.useWidthMargin;
    }

    public final boolean isFullBleed() {
        return this.isFullBleed;
    }

    public final void setContentHtml(String p0) {
        this.contentHtml = p0;
    }

    public final void setDisplayDuration(Double p0) {
        this.displayDuration = p0;
    }

    public final void setDisplayLocation(com.onesignal.WebViewManager$Position p0) {
        this.displayLocation = p0;
    }

    public final void setFullBleed(boolean p0) {
        this.isFullBleed = p0;
    }

    public final void setPageHeight(int p0) {
        this.pageHeight = p0;
    }

    public final void setUseHeightMargin(boolean p0) {
        this.useHeightMargin = p0;
    }

    public final void setUseWidthMargin(boolean p0) {
        this.useWidthMargin = p0;
    }

}