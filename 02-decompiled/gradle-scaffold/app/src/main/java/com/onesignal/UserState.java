package com.onesignal;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

// Source file: SourceFile
abstract class UserState {
    public static final int DEVICE_TYPE_ANDROID;
    public static final int DEVICE_TYPE_EMAIL;
    public static final int DEVICE_TYPE_FIREOS;
    public static final int DEVICE_TYPE_HUAWEI;
    public static final int DEVICE_TYPE_SMS;
    private static final String[] LOCATION_FIELDS;
    private static final java.util.Set LOCATION_FIELDS_SET;
    private static final Object LOCK;
    public static final int PUSH_STATUS_FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
    static final int PUSH_STATUS_FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
    static final int PUSH_STATUS_FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
    static final int PUSH_STATUS_FIREBASE_FCM_ERROR_MISC_EXCEPTION;
    static final int PUSH_STATUS_FIREBASE_FCM_INIT_ERROR;
    public static final int PUSH_STATUS_HMS_API_EXCEPTION_OTHER;
    public static final int PUSH_STATUS_HMS_ARGUMENTS_INVALID;
    public static final int PUSH_STATUS_HMS_TOKEN_TIMEOUT;
    static final int PUSH_STATUS_INVALID_FCM_SENDER_ID;
    static final int PUSH_STATUS_MISSING_ANDROID_SUPPORT_LIBRARY;
    static final int PUSH_STATUS_MISSING_FIREBASE_FCM_LIBRARY;
    public static final int PUSH_STATUS_MISSING_HMS_PUSHKIT_LIBRARY;
    static final int PUSH_STATUS_NO_PERMISSION;
    static final int PUSH_STATUS_OUTDATED_ANDROID_SUPPORT_LIBRARY;
    static final int PUSH_STATUS_OUTDATED_GOOGLE_PLAY_SERVICES_APP;
    public static final int PUSH_STATUS_SUBSCRIBED;
    static final int PUSH_STATUS_UNSUBSCRIBE;
    public static final String TAGS;
    private org.json.JSONObject dependValues;
    private String persistKey;
    private org.json.JSONObject syncValues;

    static {
        Object v0 = new Object();
        UserState.LOCK = v0;
        String[] v0 = new String[]{"lat", "long", "loc_acc", "loc_type", "loc_bg", "loc_time_stamp"};
        UserState.LOCATION_FIELDS = v0;
        List v0 = Arrays.asList(v0);
        HashSet v1 = new HashSet(v0);
        UserState.LOCATION_FIELDS_SET = v1;
    }

    UserState(String p0, boolean p1) {
        super();
        this.persistKey = p0;
        if (p1 != 0) {
            this.loadState();
        } else {
            JSONObject p0 = new JSONObject();
            this.dependValues = p0;
            JSONObject p0 = new JSONObject();
            this.syncValues = p0;
        }
    }

    // Signature: (Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    private static org.json.JSONObject generateJsonDiff(org.json.JSONObject p0, org.json.JSONObject p1, org.json.JSONObject p2, java.util.Set p3) {
        synchronized (UserState.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(p0, p1, p2, p3);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Lcom/onesignal/UserState;)Ljava/util/Set<Ljava/lang/String;>;
    private java.util.Set getGroupChangeFields(com.onesignal.UserState p0) {
        try {
            long v2 = this.dependValues.optLong("loc_time_stamp");
            long v4 = p0.dependValues.getLong("loc_time_stamp");
            if (Double.compare(v2, v4) != 0) {
                HashMap v2 = new HashMap();
                Object v3 = p0.dependValues.opt("loc_bg");
                v2.put("loc_bg", v3);
                Object v0 = p0.dependValues.opt("loc_time_stamp");
                v2.put("loc_time_stamp", v0);
                this.putValues(p0.syncValues, v2);
            }
            return UserState.LOCATION_FIELDS_SET;
        }
        catch (Throwable e) {
            return 0;
        }
    }

    private void loadState() {
        StringBuilder v1 = new StringBuilder();
        v1.append("ONESIGNAL_USERSTATE_DEPENDVALYES_");
        v1.append(this.persistKey);
        String v1 = v1.toString();
        String v1 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, v1, 0);
        if (v1 == 0) {
            JSONObject v1 = new JSONObject();
            this.setDependValues(v1);
            try {
                boolean v1 = this.persistKey.equals("CURRENT_STATE");
                if (v1 != 0) {
                    int v0 = OneSignalPrefs.getInt(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_SUBSCRIPTION", 1);
                } else {
                    int v0 = OneSignalPrefs.getInt(v0, "ONESIGNAL_SYNCED_SUBSCRIPTION", 1);
                }
                if (v0 == -2) {
                } else {
                }
                HashMap v1 = new HashMap();
                Integer v3 = Integer.valueOf(0);
                v1.put("subscribableStatus", v3);
                Boolean v0 = Boolean.valueOf(1);
                v1.put("userSubscribePref", v0);
                this.putValues(this.dependValues, v1);
            }
        } else {
            try {
                JSONObject v0 = new JSONObject(v1);
                this.setDependValues(v0);
            }
            catch (JSONException e) {
                e.printStackTrace();
                catch (JSONException e) {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("ONESIGNAL_USERSTATE_SYNCVALYES_");
                    v1.append(this.persistKey);
                    String v1 = v1.toString();
                    String v1 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, v1, 0);
                    JSONObject v3 = new JSONObject();
                    if (v1 == 0) {
                        try {
                            String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "GT_REGISTRATION_ID", 0);
                            v3.put("identifier", v0);
                        } else {
                            JSONObject v0 = new JSONObject("identifier");
                        }
                        catch (JSONException e) {
                            e.printStackTrace();
                            this.setSyncValues(v0);
                        }
                    }
                }
            }
        }
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/HashMap<Ljava/lang/String;Ljava/lang/Object;>;)V
    private void putValues(org.json.JSONObject p0, java.util.HashMap p1) {
        synchronized (UserState.LOCK) {
            try {
                Set p1 = p1.entrySet();
                Iterator p1 = p1.iterator();
                boolean v1 = p1.hasNext();
                if (v1 != 0) {
                    Object v1 = p1.next();
                    Object v2 = ((Map$Entry) v1).getKey();
                    Object v1 = ((Map$Entry) v1).getValue();
                    p0.put(((String) v2), v1);
                    // loop back -> :goto_b
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected abstract void addDependFields();

    void clearLocation() {
        try {
            HashMap v2 = new HashMap();
            v2.put("lat", 0);
            v2.put("long", 0);
            v2.put("loc_acc", 0);
            v2.put("loc_type", 0);
            v2.put("loc_bg", 0);
            v2.put("loc_time_stamp", 0);
            this.putValues(this.syncValues, v2);
            HashMap v2 = new HashMap();
            v2.put("loc_bg", 0);
            v2.put("loc_time_stamp", 0);
            this.putValues(this.dependValues, v2);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    com.onesignal.UserState deepClone(String p0) {
        UserState p0 = this.newInstance(p0);
        try {
            JSONObject v0 = this.getDependValuesCopy();
            p0.dependValues = v0;
            JSONObject v0 = this.getSyncValuesCopy();
            p0.syncValues = v0;
        }
        catch (JSONException e) {
            e.printStackTrace();
            return p0;
        }
    }

    org.json.JSONObject generateJsonDiff(com.onesignal.UserState p0, boolean p1) {
        this.addDependFields();
        p0.addDependFields();
        Set v4 = this.getGroupChangeFields(p0);
        JSONObject p0 = UserState.generateJsonDiff(this.syncValues, p0.syncValues, 0, v4);
        if (p1 == 0) {
            String p1 = p0.toString();
            boolean p1 = p1.equals("{}");
            if (p1 != 0) {
                return 0;
            }
        }
        try {
            boolean p1 = p0.has("app_id");
            if (p1 == 0) {
                String p1 = this.syncValues.optString("app_id");
                p0.put("app_id", p1);
            }
            boolean p1 = this.syncValues.has("email_auth_hash");
            if (p1 != 0) {
                String p1 = this.syncValues.optString("email_auth_hash");
                p0.put("email_auth_hash", p1);
            }
            boolean p1 = this.syncValues.has("sms_auth_hash");
            if (p1 != 0) {
                String p1 = this.syncValues.optString("sms_auth_hash");
                p0.put("sms_auth_hash", p1);
            }
            boolean p1 = this.syncValues.has("external_user_id_auth_hash");
            if (p1 != 0) {
                boolean p1 = p0.has("external_user_id_auth_hash");
                if (p1 == 0) {
                    String p1 = this.syncValues.optString("external_user_id_auth_hash");
                    p0.put("external_user_id_auth_hash", p1);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                    return p0;
                }
            }
        }
    }

    // Signature: (Lcom/onesignal/UserState;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    org.json.JSONObject generateJsonDiffFromDependValues(com.onesignal.UserState p0, java.util.Set p1) {
        synchronized (UserState.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(this.dependValues, p0.dependValues, 0, p1);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    org.json.JSONObject generateJsonDiffFromIntoDependValues(org.json.JSONObject p0, java.util.Set p1) {
        synchronized (UserState.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(this.dependValues, p0, this.dependValues, p1);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    org.json.JSONObject generateJsonDiffFromIntoSyncValued(org.json.JSONObject p0, java.util.Set p1) {
        synchronized (UserState.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(this.syncValues, p0, this.syncValues, p1);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Lcom/onesignal/UserState;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    org.json.JSONObject generateJsonDiffFromSyncValued(com.onesignal.UserState p0, java.util.Set p1) {
        synchronized (UserState.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(this.syncValues, p0.syncValues, 0, p1);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public com.onesignal.ImmutableJSONObject getDependValues() {
        try {
            JSONObject v1 = this.getDependValuesCopy();
            ImmutableJSONObject v0 = new ImmutableJSONObject(v1);
        }
        return v0;
        catch (JSONException e) {
            e.printStackTrace();
            ImmutableJSONObject v0 = new ImmutableJSONObject();
            return v0;
        }
    }

    org.json.JSONObject getDependValuesCopy() {
        synchronized (UserState.LOCK) {
            try {
                String v2 = this.dependValues.toString();
                JSONObject v1 = new JSONObject(v2);
            }
            return v1;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public com.onesignal.ImmutableJSONObject getSyncValues() {
        try {
            JSONObject v1 = this.getSyncValuesCopy();
            ImmutableJSONObject v0 = new ImmutableJSONObject(v1);
        }
        return v0;
        catch (JSONException e) {
            e.printStackTrace();
            ImmutableJSONObject v0 = new ImmutableJSONObject();
            return v0;
        }
    }

    public org.json.JSONObject getSyncValuesCopy() {
        synchronized (UserState.LOCK) {
            try {
                String v2 = this.syncValues.toString();
                JSONObject v1 = new JSONObject(v2);
            }
            return v1;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    abstract boolean isSubscribed();

    void mergeTags(org.json.JSONObject p0, org.json.JSONObject p1) {
        boolean v0 = p0.has("tags");
        if (v0 == 0) {
            return;
        }
        try {
            JSONObject v0 = this.getSyncValuesCopy();
            boolean v1 = v0.has("tags");
        }
        if (v1 != 0) {
            try {
                String v0 = v0.optString("tags");
                JSONObject v1 = new JSONObject(v0);
            }
            catch (JSONException e) {
                try {
                    JSONObject v1 = new JSONObject();
                    JSONObject v1 = new JSONObject();
                    JSONObject p0 = p0.optJSONObject("tags");
                    Iterator v0 = p0.keys();
                    boolean v2 = v0.hasNext();
                    if (v2 != 0) {
                        Object v2 = v0.next();
                        String v4 = p0.optString(((String) v2));
                        boolean v3 = "".equals(v4);
                        if (v3 != 0) {
                            v1.remove(((String) v2));
                            // loop back -> :goto_36
                        }
                        if (p1 != 0) {
                            boolean v3 = p1.has(((String) v2));
                            if (v3 != 0) { /* -> :cond_36 */ }
                        }
                        String v3 = p0.optString(((String) v2));
                        v1.put(((String) v2), v3);
                        // loop back -> :goto_36
                    }
                    synchronized (UserState.LOCK) {
                    }
                    try {
                        String p1 = v1.toString();
                        boolean p1 = p1.equals("{}");
                        if (p1 != 0) {
                            this.syncValues.remove("tags");
                        } else {
                            this.syncValues.put("tags", v1);
                        }
                    }
                    catch (Throwable e) {
                    }
                }
                try {
                    throw e;
                }
                catch (JSONException e) {
                    catch (JSONException e) {
                        catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    abstract com.onesignal.UserState newInstance(String p0);

    void persistState() {
        synchronized (UserState.LOCK) {
            try {
                boolean v1 = this.syncValues.has("external_user_id_auth_hash");
                if (v1 != 0) {
                    boolean v1 = this.syncValues.has("external_user_id");
                    if (v1 != 0) {
                        Object v1 = this.syncValues.get("external_user_id");
                        String v1 = v1.toString();
                        if (v1 != "") {
                            boolean v1 = this.syncValues.has("external_user_id");
                            if (v1 == 0) {
                                this.syncValues.remove("external_user_id_auth_hash");
                            }
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (JSONException e) {
                                try {
                                e.printStackTrace();
                                StringBuilder v2 = new StringBuilder();
                                v2.append("ONESIGNAL_USERSTATE_SYNCVALYES_");
                                v2.append(this.persistKey);
                                String v2 = v2.toString();
                                String v3 = this.syncValues.toString();
                                OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, v2, v3);
                                StringBuilder v2 = new StringBuilder();
                                v2.append("ONESIGNAL_USERSTATE_DEPENDVALYES_");
                                v2.append(this.persistKey);
                                String v2 = v2.toString();
                                String v3 = this.dependValues.toString();
                                OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, v2, v3);
                                }
                                return;
                                }
                                }
                                throw OneSignalPrefs.PREFS_ONESIGNAL;
                            }
                        }
                    }
                }
            }
        }
    }

    void persistStateAfterSync(org.json.JSONObject p0, org.json.JSONObject p1) {
        if (p0 != 0) {
            UserState.generateJsonDiff(this.dependValues, p0, this.dependValues, 0);
        }
        if (p1 != 0) {
            UserState.generateJsonDiff(this.syncValues, p1, this.syncValues, 0);
            this.mergeTags(p1, 0);
        }
        if (p0 == 0) {
            if (p1 != 0) {
                this.persistState();
            }
        }
    }

    void putOnDependValues(String p0, Object p1) {
        synchronized (UserState.LOCK) {
            try {
                this.dependValues.put(p0, p1);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void putOnSyncValues(String p0, Object p1) {
        synchronized (UserState.LOCK) {
            try {
                this.syncValues.put(p0, p1);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void removeFromDependValues(String p0) {
        synchronized (UserState.LOCK) {
            try {
                this.dependValues.remove(p0);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Ljava/util/List<Ljava/lang/String;>;)V
    void removeFromDependValues(java.util.List p0) {
        synchronized (UserState.LOCK) {
            try {
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    this.dependValues.remove(((String) v1));
                    // loop back -> :goto_7
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void removeFromSyncValues(String p0) {
        synchronized (UserState.LOCK) {
            try {
                this.syncValues.remove(p0);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Ljava/util/List<Ljava/lang/String;>;)V
    void removeFromSyncValues(java.util.List p0) {
        synchronized (UserState.LOCK) {
            try {
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    this.syncValues.remove(((String) v1));
                    // loop back -> :goto_7
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public void setDependValues(org.json.JSONObject p0) {
        synchronized (UserState.LOCK) {
            try {
                this.dependValues = p0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void setLocation(com.onesignal.LocationController$LocationPoint p0) {
        try {
            HashMap v0 = new HashMap();
            v0.put("lat", p0.lat);
            v0.put("long", p0.log);
            v0.put("loc_acc", p0.accuracy);
            v0.put("loc_type", p0.type);
            this.putValues(this.syncValues, v0);
            HashMap v0 = new HashMap();
            v0.put("loc_bg", p0.bg);
            v0.put("loc_time_stamp", p0.timeStamp);
            this.putValues(this.dependValues, v0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void setSyncValues(org.json.JSONObject p0) {
        synchronized (UserState.LOCK) {
            try {
                this.syncValues = p0;
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("UserState{persistKey='");
        v0.append(this.persistKey);
        v0.append(39);
        v0.append(", dependValues=");
        v0.append(this.dependValues);
        v0.append(", syncValues=");
        v0.append(this.syncValues);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}