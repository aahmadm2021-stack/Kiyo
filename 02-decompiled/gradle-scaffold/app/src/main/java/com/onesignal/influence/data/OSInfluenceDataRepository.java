package com.onesignal.influence.data;

import com.onesignal.OSSharedPreferences;
import com.onesignal.influence.domain.OSInfluenceType;
import kotlin.jvm.internal.t;
import org.json.JSONArray;

// Source file: SourceFile
public final class OSInfluenceDataRepository {
    private final com.onesignal.OSSharedPreferences preferences;

    public OSInfluenceDataRepository(com.onesignal.OSSharedPreferences p0) {
        t.f(p0, "preferences");
        super();
        this.preferences = p0;
    }

    public final void cacheIAMInfluenceType(com.onesignal.influence.domain.OSInfluenceType p0) {
        t.f(p0, "influenceType");
        String v1 = this.preferences.getPreferencesName();
        String p0 = p0.toString();
        this.preferences.saveString(v1, "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", p0);
    }

    public final void cacheNotificationInfluenceType(com.onesignal.influence.domain.OSInfluenceType p0) {
        t.f(p0, "influenceType");
        String v1 = this.preferences.getPreferencesName();
        String p0 = p0.toString();
        this.preferences.saveString(v1, "PREFS_OS_OUTCOMES_CURRENT_SESSION", p0);
    }

    public final void cacheNotificationOpenId(String p0) {
        String v1 = this.preferences.getPreferencesName();
        this.preferences.saveString(v1, "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", p0);
    }

    public final String getCachedNotificationOpenId() {
        String v1 = this.preferences.getPreferencesName();
        String v0 = this.preferences.getString(v1, "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", 0);
        return v0;
    }

    public final com.onesignal.influence.domain.OSInfluenceType getIamCachedInfluenceType() {
        String v0 = OSInfluenceType.UNATTRIBUTED.toString();
        String v2 = this.preferences.getPreferencesName();
        String v0 = this.preferences.getString(v2, "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", v0);
        OSInfluenceType v0 = OSInfluenceType.Companion.fromString(v0);
        return v0;
    }

    public final int getIamIndirectAttributionWindow() {
        String v1 = this.preferences.getPreferencesName();
        int v0 = this.preferences.getInt(v1, "PREFS_OS_IAM_INDIRECT_ATTRIBUTION_WINDOW", 1440);
        return v0;
    }

    public final int getIamLimit() {
        String v1 = this.preferences.getPreferencesName();
        int v0 = this.preferences.getInt(v1, "PREFS_OS_IAM_LIMIT", 10);
        return v0;
    }

    public final org.json.JSONArray getLastIAMsReceivedData() {
        String v1 = this.preferences.getPreferencesName();
        String v0 = this.preferences.getString(v1, "PREFS_OS_LAST_IAMS_RECEIVED", "[]");
        if (v0 != 0) {
            JSONArray v1 = new JSONArray(v0);
        } else {
            new JSONArray();
        }
        return v1;
    }

    public final org.json.JSONArray getLastNotificationsReceivedData() {
        String v1 = this.preferences.getPreferencesName();
        String v0 = this.preferences.getString(v1, "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", "[]");
        if (v0 != 0) {
            JSONArray v1 = new JSONArray(v0);
        } else {
            new JSONArray();
        }
        return v1;
    }

    public final com.onesignal.influence.domain.OSInfluenceType getNotificationCachedInfluenceType() {
        String v1 = this.preferences.getPreferencesName();
        String v2 = OSInfluenceType.UNATTRIBUTED.toString();
        String v0 = this.preferences.getString(v1, "PREFS_OS_OUTCOMES_CURRENT_SESSION", v2);
        OSInfluenceType v0 = OSInfluenceType.Companion.fromString(v0);
        return v0;
    }

    public final int getNotificationIndirectAttributionWindow() {
        String v1 = this.preferences.getPreferencesName();
        int v0 = this.preferences.getInt(v1, "PREFS_OS_INDIRECT_ATTRIBUTION_WINDOW", 1440);
        return v0;
    }

    public final int getNotificationLimit() {
        String v1 = this.preferences.getPreferencesName();
        int v0 = this.preferences.getInt(v1, "PREFS_OS_NOTIFICATION_LIMIT", 10);
        return v0;
    }

    public final boolean isDirectInfluenceEnabled() {
        String v1 = this.preferences.getPreferencesName();
        boolean v0 = this.preferences.getBool(v1, "PREFS_OS_DIRECT_ENABLED", 0);
        return v0;
    }

    public final boolean isIndirectInfluenceEnabled() {
        String v1 = this.preferences.getPreferencesName();
        boolean v0 = this.preferences.getBool(v1, "PREFS_OS_INDIRECT_ENABLED", 0);
        return v0;
    }

    public final boolean isUnattributedInfluenceEnabled() {
        String v1 = this.preferences.getPreferencesName();
        boolean v0 = this.preferences.getBool(v1, "PREFS_OS_UNATTRIBUTED_ENABLED", 0);
        return v0;
    }

    public final void saveIAMs(org.json.JSONArray p0) {
        t.f(p0, "iams");
        String v1 = this.preferences.getPreferencesName();
        String p0 = p0.toString();
        this.preferences.saveString(v1, "PREFS_OS_LAST_IAMS_RECEIVED", p0);
    }

    public final void saveInfluenceParams(com.onesignal.OneSignalRemoteParams$InfluenceParams p0) {
        t.f(p0, "influenceParams");
        String v1 = this.preferences.getPreferencesName();
        boolean v2 = p0.isDirectEnabled();
        this.preferences.saveBool(v1, "PREFS_OS_DIRECT_ENABLED", v2);
        String v1 = this.preferences.getPreferencesName();
        boolean v3 = p0.isIndirectEnabled();
        this.preferences.saveBool(v1, "PREFS_OS_INDIRECT_ENABLED", v3);
        String v1 = this.preferences.getPreferencesName();
        boolean v3 = p0.isUnattributedEnabled();
        this.preferences.saveBool(v1, "PREFS_OS_UNATTRIBUTED_ENABLED", v3);
        String v1 = this.preferences.getPreferencesName();
        int v3 = p0.getNotificationLimit();
        this.preferences.saveInt(v1, "PREFS_OS_NOTIFICATION_LIMIT", v3);
        String v1 = this.preferences.getPreferencesName();
        int v3 = p0.getIndirectNotificationAttributionWindow();
        this.preferences.saveInt(v1, "PREFS_OS_INDIRECT_ATTRIBUTION_WINDOW", v3);
        String v1 = this.preferences.getPreferencesName();
        int v3 = p0.getIamLimit();
        this.preferences.saveInt(v1, "PREFS_OS_IAM_LIMIT", v3);
        String v1 = this.preferences.getPreferencesName();
        int p0 = p0.getIndirectIAMAttributionWindow();
        this.preferences.saveInt(v1, "PREFS_OS_IAM_INDIRECT_ATTRIBUTION_WINDOW", p0);
    }

    public final void saveNotifications(org.json.JSONArray p0) {
        t.f(p0, "notifications");
        String v1 = this.preferences.getPreferencesName();
        String p0 = p0.toString();
        this.preferences.saveString(v1, "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", p0);
    }

}