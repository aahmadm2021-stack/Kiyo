package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSEmailSubscriptionState implements Cloneable {
    private static final String CHANGED_KEY;
    private String emailAddress;
    private String emailUserId;
    private com.onesignal.OSObservable observable;

    OSEmailSubscriptionState(boolean p0) {
        super();
        OSObservable v0 = new OSObservable("changed", 0);
        this.observable = v0;
        if (p0 != 0) {
            String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_ONESIGNAL_EMAIL_ID_LAST", 0);
            this.emailUserId = v0;
            String p0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_ONESIGNAL_EMAIL_ADDRESS_LAST", 0);
            this.emailAddress = p0;
        } else {
            String p0 = OneSignal.getEmailId();
            this.emailUserId = p0;
            UserStateEmailSynchronizer p0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
            String p0 = p0.getRegistrationId();
            this.emailAddress = p0;
        }
    }

    void clearEmailAndId() {
        if (this.emailUserId == 0) {
            if (this.emailAddress != 0) {
            } else {
            } else {
            }
            this.emailUserId = 0;
            this.emailAddress = 0;
            if (1 != 0) {
                this.observable.notifyChange(this);
            }
        }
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

    boolean compare(com.onesignal.OSEmailSubscriptionState p0) {
        if (this.emailUserId != 0) {
        } else {
        }
        if (p0.emailUserId != 0) {
        } else {
        }
        boolean v0 = "".equals("");
        if (v0 != 0) {
            if (this.emailAddress != 0) {
            } else {
            }
            if (p0.emailAddress != 0) {
            }
            boolean p0 = "".equals(p0.emailAddress);
            if (p0 == 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getEmailUserId() {
        return this.emailUserId;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Ljava/lang/Object;Lcom/onesignal/OSEmailSubscriptionState;>;
    public com.onesignal.OSObservable getObservable() {
        return this.observable;
    }

    public boolean isSubscribed() {
        if (this.emailUserId != 0) {
            if (this.emailAddress != 0) {
            } else {
            }
            return 0;
        }
    }

    void persistAsFrom() {
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_ONESIGNAL_EMAIL_ID_LAST", this.emailUserId);
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_ONESIGNAL_EMAIL_ADDRESS_LAST", this.emailAddress);
    }

    void setEmailAddress(String p0) {
        boolean v0 = p0.equals(this.emailAddress);
        this.emailAddress = p0;
        if ((v0 ^ 1) != 0) {
            this.observable.notifyChange(this);
        }
    }

    void setEmailUserId(String p0) {
        if (p0 == 0) {
            if (this.emailUserId != 0) {
                boolean v2 = p0.equals(this.emailUserId);
                if (v2 == 0) {
                } else {
                }
                this.emailUserId = p0;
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
        if (this.emailUserId != 0) {
            try {
                v0.put("emailUserId", this.emailUserId);
            } else {
                v0.put("emailUserId", JSONObject.NULL);
            }
        }
        if (this.emailAddress != 0) {
            try {
                v0.put("emailAddress", this.emailAddress);
            } else {
                v0.put("emailAddress", JSONObject.NULL);
            }
            boolean v2 = this.isSubscribed();
            v0.put("isSubscribed", v2);
        }
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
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