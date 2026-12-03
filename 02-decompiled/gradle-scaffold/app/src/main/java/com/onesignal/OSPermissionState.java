package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSPermissionState implements Cloneable {
    private static final String ARE_NOTIFICATION_ENABLED_KEY;
    private static final String CHANGED_KEY;
    private boolean notificationsEnabled;
    private com.onesignal.OSObservable observable;

    OSPermissionState(boolean p0) {
        super();
        OSObservable v0 = new OSObservable("changed", 0);
        this.observable = v0;
        if (p0 != 0) {
            boolean p0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_ACCEPTED_NOTIFICATION_LAST", 0);
            this.notificationsEnabled = p0;
        } else {
            this.refreshAsTo();
        }
    }

    private void setNotificationsEnabled(boolean p0) {
        if (this.notificationsEnabled != p0) {
        } else {
        }
        this.notificationsEnabled = p0;
        if (0 != 0) {
            this.observable.notifyChange(this);
        }
    }

    public boolean areNotificationsEnabled() {
        return this.notificationsEnabled;
    }

    protected Object clone() {
        try {
            Object v0 = this.clone();
        }
        return v0;
        catch (Throwable e) {
            return 0;
        }
    }

    boolean compare(com.onesignal.OSPermissionState p0) {
        if (this.notificationsEnabled != p0.notificationsEnabled) {
        } else {
        }
        return 0;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Ljava/lang/Object;Lcom/onesignal/OSPermissionState;>;
    public com.onesignal.OSObservable getObservable() {
        return this.observable;
    }

    void persistAsFrom() {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_ACCEPTED_NOTIFICATION_LAST", this.notificationsEnabled);
    }

    void refreshAsTo() {
        boolean v0 = OSUtils.areNotificationsEnabled(OneSignal.appContext);
        this.setNotificationsEnabled(v0);
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            v0.put("areNotificationsEnabled", this.notificationsEnabled);
        }
        catch (Throwable e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        JSONObject v0 = this.toJSONObject();
        String v0 = v0.toString();
        return v0;
    }

}