package com.onesignal;

import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

// Source file: SourceFile
public class OSNotificationGenerationJob {
    private android.content.Context context;
    private boolean isNotificationToDisplay;
    private org.json.JSONObject jsonPayload;
    private com.onesignal.OSNotification notification;
    private Integer orgFlags;
    private android.net.Uri orgSound;
    private CharSequence overriddenBodyFromExtender;
    private Integer overriddenFlags;
    private android.net.Uri overriddenSound;
    private CharSequence overriddenTitleFromExtender;
    private boolean restoring;
    private Long shownTimeStamp;

    OSNotificationGenerationJob(android.content.Context p0) {
        super();
        this.context = p0;
    }

    OSNotificationGenerationJob(android.content.Context p0, com.onesignal.OSNotification p1, org.json.JSONObject p2) {
        super();
        this.context = p0;
        this.jsonPayload = p2;
        this.setNotification(p1);
    }

    OSNotificationGenerationJob(android.content.Context p0, org.json.JSONObject p1) {
        OSNotification v0 = new OSNotification(p1);
        super(p0, v0, p1);
    }

    org.json.JSONObject getAdditionalData() {
        JSONObject v0 = this.notification.getAdditionalData();
        if (v0 != 0) {
            JSONObject v0 = this.notification.getAdditionalData();
        } else {
            JSONObject v0 = new JSONObject();
        }
        return v0;
    }

    Integer getAndroidId() {
        int v0 = this.notification.getAndroidNotificationId();
        Integer v0 = Integer.valueOf(v0);
        return v0;
    }

    String getApiNotificationId() {
        String v0 = OneSignal.getNotificationIdFromFCMJson(this.jsonPayload);
        return v0;
    }

    CharSequence getBody() {
        if (this.overriddenBodyFromExtender != 0) {
            return this.overriddenBodyFromExtender;
        }
        String v0 = this.notification.getBody();
        return v0;
    }

    public android.content.Context getContext() {
        return this.context;
    }

    public org.json.JSONObject getJsonPayload() {
        return this.jsonPayload;
    }

    public com.onesignal.OSNotification getNotification() {
        return this.notification;
    }

    public Integer getOrgFlags() {
        return this.orgFlags;
    }

    public android.net.Uri getOrgSound() {
        return this.orgSound;
    }

    public CharSequence getOverriddenBodyFromExtender() {
        return this.overriddenBodyFromExtender;
    }

    public Integer getOverriddenFlags() {
        return this.overriddenFlags;
    }

    public android.net.Uri getOverriddenSound() {
        return this.overriddenSound;
    }

    public CharSequence getOverriddenTitleFromExtender() {
        return this.overriddenTitleFromExtender;
    }

    public Long getShownTimeStamp() {
        return this.shownTimeStamp;
    }

    CharSequence getTitle() {
        if (this.overriddenTitleFromExtender != 0) {
            return this.overriddenTitleFromExtender;
        }
        String v0 = this.notification.getTitle();
        return v0;
    }

    boolean hasExtender() {
        this.notification.getNotificationExtender();
        return 0;
    }

    boolean isNotificationToDisplay() {
        return this.isNotificationToDisplay;
    }

    public boolean isRestoring() {
        return this.restoring;
    }

    public void setContext(android.content.Context p0) {
        this.context = p0;
    }

    void setIsNotificationToDisplay(boolean p0) {
        this.isNotificationToDisplay = p0;
    }

    public void setJsonPayload(org.json.JSONObject p0) {
        this.jsonPayload = p0;
    }

    public void setNotification(com.onesignal.OSNotification p0) {
        if (p0 != 0) {
            boolean v0 = p0.hasNotificationId();
            if (v0 == 0) {
                if (this.notification != 0) {
                    boolean v0 = this.notification.hasNotificationId();
                    if (v0 != 0) {
                        int v0 = this.notification.getAndroidNotificationId();
                        p0.setAndroidNotificationId(v0);
                    } else {
                        SecureRandom v0 = new SecureRandom();
                        int v0 = v0.nextInt();
                        p0.setAndroidNotificationId(v0);
                    }
                    this.notification = p0;
                }
            }
        }
    }

    public void setOrgFlags(Integer p0) {
        this.orgFlags = p0;
    }

    public void setOrgSound(android.net.Uri p0) {
        this.orgSound = p0;
    }

    public void setOverriddenBodyFromExtender(CharSequence p0) {
        this.overriddenBodyFromExtender = p0;
    }

    public void setOverriddenFlags(Integer p0) {
        this.overriddenFlags = p0;
    }

    public void setOverriddenSound(android.net.Uri p0) {
        this.overriddenSound = p0;
    }

    public void setOverriddenTitleFromExtender(CharSequence p0) {
        this.overriddenTitleFromExtender = p0;
    }

    public void setRestoring(boolean p0) {
        this.restoring = p0;
    }

    public void setShownTimeStamp(Long p0) {
        this.shownTimeStamp = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotificationGenerationJob{jsonPayload=");
        v0.append(this.jsonPayload);
        v0.append(", isRestoring=");
        v0.append(this.restoring);
        v0.append(", isNotificationToDisplay=");
        v0.append(this.isNotificationToDisplay);
        v0.append(", shownTimeStamp=");
        v0.append(this.shownTimeStamp);
        v0.append(", overriddenBodyFromExtender=");
        v0.append(this.overriddenBodyFromExtender);
        v0.append(", overriddenTitleFromExtender=");
        v0.append(this.overriddenTitleFromExtender);
        v0.append(", overriddenSound=");
        v0.append(this.overriddenSound);
        v0.append(", overriddenFlags=");
        v0.append(this.overriddenFlags);
        v0.append(", orgFlags=");
        v0.append(this.orgFlags);
        v0.append(", orgSound=");
        v0.append(this.orgSound);
        v0.append(", notification=");
        v0.append(this.notification);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}