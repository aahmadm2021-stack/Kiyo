package com.onesignal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class OSInAppMessageInternal extends com.onesignal.OSInAppMessage {
    private static final String DISPLAY_DURATION;
    private static final String END_TIME;
    private static final String HAS_LIQUID;
    private static final String IAM_ID;
    private static final String IAM_REDISPLAY_STATS;
    private static final String IAM_TRIGGERS;
    private static final String IAM_VARIANTS;
    private static final String ID;
    private boolean actionTaken;
    private java.util.Set clickedClickIds;
    private double displayDuration;
    private boolean displayedInSession;
    private java.util.Date endTime;
    private boolean hasLiquid;
    boolean isPreview;
    private com.onesignal.OSInAppMessageRedisplayStats redisplayStats;
    private boolean triggerChanged;
    public java.util.ArrayList triggers;
    public java.util.HashMap variants;

    // Signature: (Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;ZLcom/onesignal/OSInAppMessageRedisplayStats;)V
    OSInAppMessageInternal(String p0, java.util.Set p1, boolean p2, com.onesignal.OSInAppMessageRedisplayStats p3) {
        super(p0);
        OSInAppMessageRedisplayStats p0 = new OSInAppMessageRedisplayStats();
        this.triggerChanged = 0;
        this.clickedClickIds = p1;
        this.displayedInSession = p2;
        this.redisplayStats = p3;
    }

    OSInAppMessageInternal(org.json.JSONObject p0) {
        String v0 = p0.getString("id");
        super(v0);
        OSInAppMessageRedisplayStats v0 = new OSInAppMessageRedisplayStats();
        this.redisplayStats = v0;
        this.displayedInSession = 0;
        this.triggerChanged = 0;
        JSONObject v0 = p0.getJSONObject("variants");
        HashMap v0 = this.parseVariants(v0);
        this.variants = v0;
        JSONArray v0 = p0.getJSONArray("triggers");
        ArrayList v0 = this.parseTriggerJson(v0);
        this.triggers = v0;
        HashSet v0 = new HashSet();
        this.clickedClickIds = v0;
        Date v0 = this.parseEndTimeJson(p0);
        this.endTime = v0;
        boolean v1 = p0.has("has_liquid");
        if (v1 != 0) {
            boolean v0 = p0.getBoolean("has_liquid");
            this.hasLiquid = v0;
        }
        boolean v1 = p0.has("redisplay");
        if (v1 != 0) {
            JSONObject p0 = p0.getJSONObject("redisplay");
            OSInAppMessageRedisplayStats v1 = new OSInAppMessageRedisplayStats(p0);
            this.redisplayStats = v1;
        }
    }

    OSInAppMessageInternal(boolean p0) {
        super("");
        OSInAppMessageRedisplayStats v0 = new OSInAppMessageRedisplayStats();
        this.redisplayStats = v0;
        this.displayedInSession = 0;
        this.triggerChanged = 0;
        this.isPreview = p0;
    }

    private java.util.Date parseEndTimeJson(org.json.JSONObject p0) {
        try {
            String p0 = p0.getString("end_time");
        }
        boolean v1 = p0.equals("null");
        if (v1 != 0) {
            return 0;
        }
        try {
            SimpleDateFormat v1 = OneSignalSimpleDateFormat.iso8601Format();
            Date p0 = v1.parse(p0);
        }
        return p0;
        catch (ParseException e) {
            e.printStackTrace();
            catch (JSONException e) {
                return 0;
            }
        }
    }

    // Signature: (Lorg/json/JSONObject;)Ljava/util/HashMap<Ljava/lang/String;Ljava/util/HashMap<Ljava/lang/String;Ljava/lang/String;>;>;
    private java.util.HashMap parseVariants(org.json.JSONObject p0) {
        HashMap v0 = new HashMap();
        Iterator v1 = p0.keys();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            JSONObject v3 = p0.getJSONObject(((String) v2));
            HashMap v4 = new HashMap();
            Iterator v5 = v3.keys();
            boolean v6 = v5.hasNext();
            if (v6 != 0) {
                Object v6 = v5.next();
                String v7 = v3.getString(((String) v6));
                v4.put(((String) v6), v7);
                // loop back -> :goto_22
            }
            v0.put(((String) v2), v4);
            // loop back -> :goto_9
        }
        return v0;
    }

    void addClickId(String p0) {
        this.clickedClickIds.add(p0);
    }

    void clearClickIds() {
        this.clickedClickIds.clear();
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return 1;
        }
        if (1 != 0) {
            Class v0 = this.getClass();
            Class v1 = 1.getClass();
            if (v0 != v1) {
            } else {
                boolean p0 = this.messageId.equals(((OSInAppMessageInternal) 1).messageId);
                return p0;
            }
        }
        return 0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    java.util.Set getClickedClickIds() {
        return this.clickedClickIds;
    }

    double getDisplayDuration() {
        return this.displayDuration;
    }

    boolean getHasLiquid() {
        return this.hasLiquid;
    }

    com.onesignal.OSInAppMessageRedisplayStats getRedisplayStats() {
        return this.redisplayStats;
    }

    public int hashCode() {
        int v0 = this.messageId.hashCode();
        return v0;
    }

    boolean isClickAvailable(String p0) {
        boolean p0 = this.clickedClickIds.contains(p0);
        return (p0 ^ 1);
    }

    public boolean isDisplayedInSession() {
        return this.displayedInSession;
    }

    public boolean isFinished() {
        if (this.endTime == 0) {
            return 0;
        }
        Date v0 = new Date();
        boolean v0 = this.endTime.before(v0);
        return v0;
    }

    boolean isTriggerChanged() {
        return this.triggerChanged;
    }

    // Signature: (Lorg/json/JSONArray;)Ljava/util/ArrayList<Ljava/util/ArrayList<Lcom/onesignal/OSTrigger;>;>;
    protected java.util.ArrayList parseTriggerJson(org.json.JSONArray p0) {
        ArrayList v0 = new ArrayList();
        int v3 = p0.length();
        if (0 < v3) {
            JSONArray v3 = p0.getJSONArray(0);
            ArrayList v4 = new ArrayList();
            int v6 = v3.length();
            if (0 < v6) {
                JSONObject v7 = v3.getJSONObject(0);
                OSTrigger v6 = new OSTrigger(v7);
                v4.add(v6);
                // loop back -> :goto_17
            }
            v0.add(v4);
            // loop back -> :goto_7
        }
        return v0;
    }

    void removeClickId(String p0) {
        this.clickedClickIds.remove(p0);
    }

    void setDisplayDuration(double p0) {
        this.displayDuration = p0;
    }

    public void setDisplayedInSession(boolean p0) {
        this.displayedInSession = p0;
    }

    void setHasLiquid(boolean p0) {
        this.hasLiquid = p0;
    }

    void setRedisplayStats(int p0, long p1) {
        OSInAppMessageRedisplayStats v0 = new OSInAppMessageRedisplayStats(p0, p1, p2);
        this.redisplayStats = v0;
    }

    void setTriggerChanged(boolean p0) {
        this.triggerChanged = p0;
    }

    boolean takeActionAsUnique() {
        if (this.actionTaken != 0) {
            return 0;
        }
        this.actionTaken = 1;
        return 1;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("messageId", this.messageId);
            JSONObject v1 = new JSONObject();
            Set v2 = this.variants.keySet();
            Iterator v2 = v2.iterator();
            boolean v3 = v2.hasNext();
            if (v3 != 0) {
                Object v3 = v2.next();
                Object v4 = this.variants.get(((String) v3));
                JSONObject v5 = new JSONObject();
                Set v6 = ((HashMap) v4).keySet();
                Iterator v6 = v6.iterator();
                boolean v7 = v6.hasNext();
                if (v7 != 0) {
                    Object v7 = v6.next();
                    Object v8 = ((HashMap) v4).get(((String) v7));
                    v5.put(((String) v7), v8);
                    // loop back -> :goto_3c
                }
                v1.put(((String) v3), v5);
                // loop back -> :goto_1b
            }
            v0.put("variants", v1);
            v0.put("displayDuration", this.displayDuration, ((String) v3));
            JSONObject v2 = this.redisplayStats.toJSONObject();
            v0.put("redisplay", v2);
            JSONArray v1 = new JSONArray();
            Iterator v2 = this.triggers.iterator();
            boolean v3 = v2.hasNext();
            if (v3 != 0) {
                Object v3 = v2.next();
                JSONArray v4 = new JSONArray();
                Iterator v3 = ((ArrayList) v3).iterator();
                boolean v5 = v3.hasNext();
                if (v5 != 0) {
                    Object v5 = v3.next();
                    JSONObject v5 = ((OSTrigger) v5).toJSONObject();
                    v4.put(v5);
                    // loop back -> :goto_8b
                }
                v1.put(v4);
                // loop back -> :goto_76
            }
            v0.put("triggers", v1);
            if (this.endTime != 0) {
                SimpleDateFormat v1 = OneSignalSimpleDateFormat.iso8601Format();
                String v1 = v1.format(this.endTime);
                v0.put("end_time", v1);
            }
            v0.put("has_liquid", this.hasLiquid);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSInAppMessage{messageId='");
        v0.append(this.messageId);
        v0.append(39);
        v0.append(", variants=");
        v0.append(this.variants);
        v0.append(", triggers=");
        v0.append(this.triggers);
        v0.append(", clickedClickIds=");
        v0.append(this.clickedClickIds);
        v0.append(", redisplayStats=");
        v0.append(this.redisplayStats);
        v0.append(", displayDuration=");
        v0.append(this.displayDuration, v2);
        v0.append(", displayedInSession=");
        v0.append(this.displayedInSession);
        v0.append(", triggerChanged=");
        v0.append(this.triggerChanged);
        v0.append(", actionTaken=");
        v0.append(this.actionTaken);
        v0.append(", isPreview=");
        v0.append(this.isPreview);
        v0.append(", endTime=");
        v0.append(this.endTime);
        v0.append(", hasLiquid=");
        v0.append(this.hasLiquid);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}