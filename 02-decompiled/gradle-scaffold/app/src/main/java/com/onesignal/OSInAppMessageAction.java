package com.onesignal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OSInAppMessageAction {
    private static final String CLICK_NAME;
    private static final String CLICK_URL;
    private static final String CLOSE;
    private static final String CLOSES_MESSAGE;
    private static final String FIRST_CLICK;
    private static final String ID;
    private static final String NAME;
    private static final String OUTCOMES;
    private static final String PAGE_ID;
    private static final String PROMPTS;
    private static final String TAGS;
    private static final String URL;
    private static final String URL_TARGET;
    private String clickId;
    private String clickName;
    private String clickUrl;
    private boolean closesMessage;
    private boolean firstClick;
    private java.util.List outcomes;
    private String pageId;
    private java.util.List prompts;
    private com.onesignal.OSInAppMessageTag tags;
    private com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType urlTarget;

    OSInAppMessageAction(org.json.JSONObject p0) {
        super();
        ArrayList v0 = new ArrayList();
        this.outcomes = v0;
        ArrayList v0 = new ArrayList();
        this.prompts = v0;
        String v0 = p0.optString("id", 0);
        this.clickId = v0;
        String v0 = p0.optString("name", 0);
        this.clickName = v0;
        String v0 = p0.optString("url", 0);
        this.clickUrl = v0;
        String v0 = p0.optString("pageId", 0);
        this.pageId = v0;
        String v0 = p0.optString("url_target", 0);
        OSInAppMessageAction$OSInAppMessageActionUrlType v0 = OSInAppMessageAction$OSInAppMessageActionUrlType.fromString(v0);
        this.urlTarget = v0;
        if (v0 == 0) {
            this.urlTarget = OSInAppMessageAction$OSInAppMessageActionUrlType.IN_APP_WEBVIEW;
        }
        boolean v0 = p0.optBoolean("close", 1);
        this.closesMessage = v0;
        boolean v0 = p0.has("outcomes");
        if (v0 != 0) {
            this.parseOutcomes(p0);
        }
        boolean v1 = p0.has("tags");
        if (v1 != 0) {
            JSONObject v0 = p0.getJSONObject("tags");
            OSInAppMessageTag v1 = new OSInAppMessageTag(v0);
            this.tags = v1;
        }
        boolean v0 = p0.has("prompts");
        if (v0 != 0) {
            this.parsePrompts(p0);
        }
    }

    private void parseOutcomes(org.json.JSONObject p0) {
        JSONArray p0 = p0.getJSONArray("outcomes");
        int v1 = p0.length();
        if (0 < v1) {
            Object v3 = p0.get(0);
            OSInAppMessageOutcome v2 = new OSInAppMessageOutcome(((JSONObject) v3));
            this.outcomes.add(v2);
            // loop back -> :goto_7
        }
    }

    private void parsePrompts(org.json.JSONObject p0) {
        JSONArray p0 = p0.getJSONArray("prompts");
        int v1 = p0.length();
        if (0 < v1) {
            String v1 = p0.getString(0);
            v1.hashCode();
            boolean v2 = v1.equals("push");
            if (v2 == 0) {
                boolean v1 = v1.equals("location");
                if (v1 == 0) {
                } else {
                    OSInAppMessageLocationPrompt v2 = new OSInAppMessageLocationPrompt();
                    this.prompts.add(v2);
                    OSInAppMessagePushPrompt v2 = new OSInAppMessagePushPrompt();
                    this.prompts.add(v2);
                }
                // loop back -> :goto_7
            }
        }
    }

    public boolean doesCloseMessage() {
        return this.closesMessage;
    }

    String getClickId() {
        return this.clickId;
    }

    public String getClickName() {
        return this.clickName;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSInAppMessageOutcome;>;
    public java.util.List getOutcomes() {
        return this.outcomes;
    }

    String getPageId() {
        return this.pageId;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSInAppMessagePrompt;>;
    public java.util.List getPrompts() {
        return this.prompts;
    }

    public com.onesignal.OSInAppMessageTag getTags() {
        return this.tags;
    }

    public com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType getUrlTarget() {
        return this.urlTarget;
    }

    public boolean isFirstClick() {
        return this.firstClick;
    }

    void setFirstClick(boolean p0) {
        this.firstClick = p0;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("click_name", this.clickName);
            v0.put("click_url", this.clickUrl);
            v0.put("first_click", this.firstClick);
            v0.put("closes_message", this.closesMessage);
            JSONArray v1 = new JSONArray();
            Iterator v2 = this.outcomes.iterator();
            boolean v3 = v2.hasNext();
            if (v3 != 0) {
                Object v3 = v2.next();
                JSONObject v3 = ((OSInAppMessageOutcome) v3).toJSONObject();
                v1.put(v3);
                // loop back -> :goto_2c
            }
            v0.put("outcomes", v1);
            if (this.tags != 0) {
                JSONObject v1 = this.tags.toJSONObject();
                v0.put("tags", v1);
            }
            catch (JSONException e) {
                e.printStackTrace();
                return v0;
            }
        }
    }

    // === Inner / Anonymous Class: OSInAppMessageAction$OSInAppMessageActionUrlType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OSInAppMessageAction$OSInAppMessageActionUrlType;>;
    public final enum OSInAppMessageAction$OSInAppMessageActionUrlType {
        private static final com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType[] $VALUES;
        public static final com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType BROWSER;
        public static final com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType IN_APP_WEBVIEW;
        public static final com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType REPLACE_CONTENT;
        private String text;

        static {
            OSInAppMessageAction$OSInAppMessageActionUrlType v0 = new OSInAppMessageAction$OSInAppMessageActionUrlType("IN_APP_WEBVIEW", 0, "webview");
            OSInAppMessageAction$OSInAppMessageActionUrlType.IN_APP_WEBVIEW = v0;
            OSInAppMessageAction$OSInAppMessageActionUrlType v1 = new OSInAppMessageAction$OSInAppMessageActionUrlType("BROWSER", 1, "browser");
            OSInAppMessageAction$OSInAppMessageActionUrlType.BROWSER = v1;
            OSInAppMessageAction$OSInAppMessageActionUrlType v2 = new OSInAppMessageAction$OSInAppMessageActionUrlType("REPLACE_CONTENT", 2, "replacement");
            OSInAppMessageAction$OSInAppMessageActionUrlType.REPLACE_CONTENT = v2;
            new OSInAppMessageAction$OSInAppMessageActionUrlType[][3][0] = v0;
            new OSInAppMessageAction$OSInAppMessageActionUrlType[][3][1] = v1;
            new OSInAppMessageAction$OSInAppMessageActionUrlType[][3][2] = v2;
            OSInAppMessageAction$OSInAppMessageActionUrlType.$VALUES = new OSInAppMessageAction$OSInAppMessageActionUrlType[][3];
        }

        // Signature: (Ljava/lang/String;)V
        private OSInAppMessageAction$OSInAppMessageActionUrlType(String p0, int p1, String p2) {
            super(p0, p1);
            this.text = p2;
        }

        public static com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType fromString(String p0) {
            OSInAppMessageAction$OSInAppMessageActionUrlType[] v0 = OSInAppMessageAction$OSInAppMessageActionUrlType.values();
            if (0 < v0.length) {
                boolean v4 = v0[0].text.equalsIgnoreCase(p0);
                if (v4 != 0) {
                    return v0[0];
                }
                // loop back -> :goto_6
            }
            return 0;
        }

        public static com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OSInAppMessageAction$OSInAppMessageActionUrlType.class, p0);
            return ((OSInAppMessageAction$OSInAppMessageActionUrlType) p0);
        }

        public static com.onesignal.OSInAppMessageAction$OSInAppMessageActionUrlType[] values() {
            Object v0 = OSInAppMessageAction$OSInAppMessageActionUrlType.$VALUES.clone();
            return ((OSInAppMessageAction$OSInAppMessageActionUrlType[]) v0);
        }

        public org.json.JSONObject toJSONObject() {
            JSONObject v0 = new JSONObject();
            try {
                v0.put("url_type", this.text);
            }
            catch (JSONException e) {
                e.printStackTrace();
                return v0;
            }
        }

        public String toString() {
            return this.text;
        }

    }
}
