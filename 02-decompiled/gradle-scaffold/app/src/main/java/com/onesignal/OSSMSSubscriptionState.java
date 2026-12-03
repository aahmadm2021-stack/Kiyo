package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSSMSSubscriptionState implements Cloneable {
    private static final String CHANGED_KEY;
    private static final String SMS_NUMBER;
    private static final String SMS_USER_ID;
    private static final String SUBSCRIBED;
    private com.onesignal.OSObservable observable;
    private String smsNumber;
    private String smsUserId;

    OSSMSSubscriptionState(boolean p0) {
        super();
        OSObservable v0 = new OSObservable("changed", 0);
        this.observable = v0;
        if (p0 != 0) {
            String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_ID_LAST", 0);
            this.smsUserId = v0;
            String p0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_NUMBER_LAST", 0);
            this.smsNumber = p0;
        } else {
            String p0 = OneSignal.getSMSId();
            this.smsUserId = p0;
            UserStateSMSSynchronizer p0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
            String p0 = p0.getRegistrationId();
            this.smsNumber = p0;
        }
    }

    void clearSMSAndId() {
        if (this.smsUserId == 0) {
            if (this.smsNumber != 0) {
            } else {
            } else {
            }
            this.smsUserId = 0;
            this.smsNumber = 0;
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

    boolean compare(com.onesignal.OSSMSSubscriptionState p0) {
        if (this.smsUserId != 0) {
        } else {
        }
        if (p0.smsUserId != 0) {
        } else {
        }
        boolean v0 = "".equals("");
        if (v0 != 0) {
            if (this.smsNumber != 0) {
            } else {
            }
            if (p0.smsNumber != 0) {
            }
            boolean p0 = "".equals(p0.smsNumber);
            if (p0 == 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    // Signature: ()Lcom/onesignal/OSObservable<Ljava/lang/Object;Lcom/onesignal/OSSMSSubscriptionState;>;
    public com.onesignal.OSObservable getObservable() {
        return this.observable;
    }

    public String getSMSNumber() {
        return this.smsNumber;
    }

    public String getSmsUserId() {
        return this.smsUserId;
    }

    public boolean isSubscribed() {
        if (this.smsUserId != 0) {
            if (this.smsNumber != 0) {
            } else {
            }
            return 0;
        }
    }

    void persistAsFrom() {
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_ID_LAST", this.smsUserId);
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_NUMBER_LAST", this.smsNumber);
    }

    void setSMSNumber(String p0) {
        boolean v0 = p0.equals(this.smsNumber);
        this.smsNumber = p0;
        if ((v0 ^ 1) != 0) {
            this.observable.notifyChange(this);
        }
    }

    void setSMSUserId(String p0) {
        if (p0 == 0) {
            if (this.smsUserId != 0) {
                boolean v2 = p0.equals(this.smsUserId);
                if (v2 == 0) {
                } else {
                }
                this.smsUserId = p0;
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
        if (this.smsUserId != 0) {
            try {
                v0.put("smsUserId", this.smsUserId);
            } else {
                v0.put("smsUserId", JSONObject.NULL);
            }
        }
        if (this.smsNumber != 0) {
            try {
                v0.put("smsNumber", this.smsNumber);
            } else {
                v0.put("smsNumber", JSONObject.NULL);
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