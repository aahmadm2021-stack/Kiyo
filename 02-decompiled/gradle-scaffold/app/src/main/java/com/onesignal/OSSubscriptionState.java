package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSSubscriptionState implements Cloneable {
    private static final String CHANGED_KEY;
    private boolean accepted;
    private com.onesignal.OSObservable observable;
    private boolean pushDisabled;
    private String pushToken;
    private String userId;

    OSSubscriptionState(boolean p0, boolean p1) {
        super();
        OSObservable v0 = new OSObservable("changed", 0);
        this.observable = v0;
        if (p0 != 0) {
            boolean p1 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_SUBSCRIPTION_LAST", 1);
            this.pushDisabled = p1;
            String p1 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PLAYER_ID_LAST", 0);
            this.userId = p1;
            String p1 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PUSH_TOKEN_LAST", 0);
            this.pushToken = p1;
            boolean p0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PERMISSION_ACCEPTED_LAST", 0);
            this.accepted = p0;
        } else {
            boolean p0 = OneSignalStateSynchronizer.getUserSubscribePreference();
            this.pushDisabled = (p0 ^ 0);
            String p0 = OneSignal.getUserId();
            this.userId = p0;
            String p0 = OneSignalStateSynchronizer.getRegistrationId();
            this.pushToken = p0;
            this.accepted = "ONESIGNAL_PERMISSION_ACCEPTED_LAST";
        }
    }

    private void setAccepted(boolean p0) {
        boolean v0 = this.isSubscribed();
        this.accepted = p0;
        boolean p0 = this.isSubscribed();
        if (v0 != p0) {
            this.observable.notifyChange(this);
        }
    }

    void changed(com.onesignal.OSPermissionState p0) {
        boolean p0 = p0.areNotificationsEnabled();
        this.setAccepted(p0);
    }

    protected Object clone() {
        try {
            Object v0 = this.clone();
        }
        return v0;
        catch (CloneNotSupportedException e) {
            return 0;
        }
    }

    boolean compare(com.onesignal.OSSubscriptionState p0) {
        if (this.pushDisabled == p0.pushDisabled) {
            if (this.userId != 0) {
            } else {
            }
            if (p0.userId != 0) {
            } else {
            }
            boolean v0 = "".equals("");
            if (v0 != 0) {
                if (this.pushToken != 0) {
                } else {
                }
                if (p0.pushToken != 0) {
                }
                boolean v0 = "".equals(p0.pushToken);
                if (v0 != 0) {
                    if (this.accepted != p0.accepted) {
                    } else {
                    } else {
                    }
                    return 1;
                }
            }
        }
    }

    // Signature: ()Lcom/onesignal/OSObservable<Ljava/lang/Object;Lcom/onesignal/OSSubscriptionState;>;
    public com.onesignal.OSObservable getObservable() {
        return this.observable;
    }

    public String getPushToken() {
        return this.pushToken;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isPushDisabled() {
        return this.pushDisabled;
    }

    public boolean isSubscribed() {
        if (this.userId != 0) {
            if (this.pushToken != 0) {
                if (this.pushDisabled == 0) {
                    if (this.accepted != 0) {
                    } else {
                    }
                    return 0;
                }
            }
        }
    }

    void persistAsFrom() {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_SUBSCRIPTION_LAST", this.pushDisabled);
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PLAYER_ID_LAST", this.userId);
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PUSH_TOKEN_LAST", this.pushToken);
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_PERMISSION_ACCEPTED_LAST", this.accepted);
    }

    void setPushDisabled(boolean p0) {
        if (this.pushDisabled != p0) {
        } else {
        }
        this.pushDisabled = p0;
        if (0 != 0) {
            this.observable.notifyChange(this);
        }
    }

    void setPushToken(String p0) {
        if (p0 == 0) {
            return;
        }
        boolean v0 = p0.equals(this.pushToken);
        this.pushToken = p0;
        if ((v0 ^ 1) != 0) {
            this.observable.notifyChange(this);
        }
    }

    void setUserId(String p0) {
        if (p0 == 0) {
            if (this.userId != 0) {
                boolean v2 = p0.equals(this.userId);
                if (v2 == 0) {
                } else {
                }
                this.userId = p0;
                if (0 != 0) {
                    this.observable.notifyChange(this);
                }
            }
        }
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
        }
        if (this.userId != 0) {
            try {
                v0.put("userId", this.userId);
            } else {
                v0.put("userId", JSONObject.NULL);
            }
        }
        if (this.pushToken != 0) {
            try {
                v0.put("pushToken", this.pushToken);
            } else {
                v0.put("pushToken", JSONObject.NULL);
            }
            boolean v2 = this.isPushDisabled();
            v0.put("isPushDisabled", v2);
            boolean v2 = this.isSubscribed();
            v0.put("isSubscribed", v2);
        }
        catch (JSONException e) {
            catch (JSONException e) {
                catch (JSONException e) {
                    e.printStackTrace();
                    return v0;
                }
            }
        }
    }

    public String toString() {
        JSONObject v0 = this.toJSONObject();
        String v0 = v0.toString();
        return v0;
    }

}