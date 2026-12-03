package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
class OSInAppMessageRedisplayStats {
    private static final String DISPLAY_DELAY;
    private static final String DISPLAY_LIMIT;
    private long displayDelay;
    private int displayLimit;
    private int displayQuantity;
    private long lastDisplayTime;
    private boolean redisplayEnabled;

    OSInAppMessageRedisplayStats() {
        super();
        this.lastDisplayTime = -1;
        this.displayQuantity = 0;
        this.displayLimit = 1;
        this.displayDelay = 0;
        this.redisplayEnabled = 0;
    }

    OSInAppMessageRedisplayStats(int p0, long p1) {
        super();
        this.displayLimit = 1;
        this.displayDelay = 0;
        this.redisplayEnabled = 0;
        this.displayQuantity = p0;
        this.lastDisplayTime = p1;
    }

    OSInAppMessageRedisplayStats(org.json.JSONObject p0) {
        super();
        this.lastDisplayTime = -1;
        this.displayQuantity = 0;
        this.displayLimit = 1;
        this.displayDelay = 0;
        this.redisplayEnabled = 1;
        Object v0 = p0.get("limit");
        Object p0 = p0.get("delay");
        if ((v0 instanceof Integer) != 0) {
            int v0 = ((Integer) v0).intValue();
            this.displayLimit = v0;
        }
        if ((p0 instanceof Long) != 0) {
            long v0 = ((Long) p0).longValue();
            this.displayDelay = v0;
        } else {
            if ((((Long) p0) instanceof Integer) != 0) {
                int p0 = ((Integer) ((Long) p0)).intValue();
                this.displayDelay = ((long) p0);
            }
        }
    }

    long getDisplayDelay() {
        return this.displayDelay;
    }

    int getDisplayLimit() {
        return this.displayLimit;
    }

    int getDisplayQuantity() {
        return this.displayQuantity;
    }

    long getLastDisplayTime() {
        return this.lastDisplayTime;
    }

    void incrementDisplayQuantity() {
        this.displayQuantity = (this.displayQuantity + 1);
    }

    boolean isDelayTimeSatisfied() {
        if (Double.compare(this.lastDisplayTime, 0) < 0) {
            return 1;
        }
        OSTime v0 = OneSignal.getTime();
        long v2 = v0.getCurrentTimeMillis();
        StringBuilder v6 = new StringBuilder();
        v6.append("OSInAppMessage lastDisplayTime: ");
        v6.append(this.lastDisplayTime, v8);
        v6.append(" currentTimeInSeconds: ");
        v6.append((v2 / 1000), v3);
        v6.append(" diffInSeconds: ");
        v6.append(((v2 / 1000) - this.lastDisplayTime), v5);
        v6.append(" displayDelay: ");
        v6.append(this.displayDelay, v3);
        String v2 = v6.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
        if (Double.compare(((v2 / 1000) - this.lastDisplayTime), this.displayDelay) >= 0) {
        } else {
        }
        return 0;
    }

    public boolean isRedisplayEnabled() {
        return this.redisplayEnabled;
    }

    void setDisplayDelay(long p0) {
        this.displayDelay = p0;
    }

    void setDisplayLimit(int p0) {
        this.displayLimit = p0;
    }

    void setDisplayQuantity(int p0) {
        this.displayQuantity = p0;
    }

    void setDisplayStats(com.onesignal.OSInAppMessageRedisplayStats p0) {
        long v0 = p0.getLastDisplayTime();
        this.setLastDisplayTime(v0, v1);
        int p0 = p0.getDisplayQuantity();
        this.setDisplayQuantity(p0);
    }

    void setLastDisplayTime(long p0) {
        this.lastDisplayTime = p0;
    }

    boolean shouldDisplayAgain() {
        if (this.displayQuantity < this.displayLimit) {
        } else {
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("OSInAppMessage shouldDisplayAgain: ");
        v2.append(0);
        String v2 = v2.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
        return 0;
    }

    org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("limit", this.displayLimit);
            v0.put("delay", this.displayDelay, v3);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSInAppMessageDisplayStats{lastDisplayTime=");
        v0.append(this.lastDisplayTime, v2);
        v0.append(", displayQuantity=");
        v0.append(this.displayQuantity);
        v0.append(", displayLimit=");
        v0.append(this.displayLimit);
        v0.append(", displayDelay=");
        v0.append(this.displayDelay, v2);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}