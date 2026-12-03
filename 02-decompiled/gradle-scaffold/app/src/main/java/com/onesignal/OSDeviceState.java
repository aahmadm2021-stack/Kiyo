package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSDeviceState {
    private final boolean areNotificationsEnabled;
    private final String emailAddress;
    private final boolean emailSubscribed;
    private final String emailUserId;
    private final boolean pushDisabled;
    private final String pushToken;
    private final String smsNumber;
    private final boolean smsSubscribed;
    private final String smsUserId;
    private final boolean subscribed;
    private final String userId;

    OSDeviceState(com.onesignal.OSSubscriptionState p0, com.onesignal.OSPermissionState p1, com.onesignal.OSEmailSubscriptionState p2, com.onesignal.OSSMSSubscriptionState p3) {
        super();
        boolean p1 = p1.areNotificationsEnabled();
        this.areNotificationsEnabled = p1;
        boolean p1 = p0.isPushDisabled();
        this.pushDisabled = p1;
        boolean p1 = p0.isSubscribed();
        this.subscribed = p1;
        String p1 = p0.getUserId();
        this.userId = p1;
        String p0 = p0.getPushToken();
        this.pushToken = p0;
        String p0 = p2.getEmailUserId();
        this.emailUserId = p0;
        String p0 = p2.getEmailAddress();
        this.emailAddress = p0;
        boolean p0 = p2.isSubscribed();
        this.emailSubscribed = p0;
        String p0 = p3.getSmsUserId();
        this.smsUserId = p0;
        String p0 = p3.getSMSNumber();
        this.smsNumber = p0;
        boolean p0 = p3.isSubscribed();
        this.smsSubscribed = p0;
    }

    public boolean areNotificationsEnabled() {
        return this.areNotificationsEnabled;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getEmailUserId() {
        return this.emailUserId;
    }

    public String getPushToken() {
        return this.pushToken;
    }

    public String getSMSNumber() {
        return this.smsNumber;
    }

    public String getSMSUserId() {
        return this.smsUserId;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isEmailSubscribed() {
        return this.emailSubscribed;
    }

    public boolean isPushDisabled() {
        return this.pushDisabled;
    }

    public boolean isSMSSubscribed() {
        return this.smsSubscribed;
    }

    public boolean isSubscribed() {
        return this.subscribed;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("areNotificationsEnabled", this.areNotificationsEnabled);
            v0.put("isPushDisabled", this.pushDisabled);
            v0.put("isSubscribed", this.subscribed);
            v0.put("userId", this.userId);
            v0.put("pushToken", this.pushToken);
            v0.put("isEmailSubscribed", this.emailSubscribed);
            v0.put("emailUserId", this.emailUserId);
            v0.put("emailAddress", this.emailAddress);
            v0.put("isSMSSubscribed", this.smsSubscribed);
            v0.put("smsUserId", this.smsUserId);
            v0.put("smsNumber", this.smsNumber);
        }
        catch (Throwable e) {
            e.printStackTrace();
            return v0;
        }
    }

}