package com.onesignal;

import java.util.Set;

// Source file: SourceFile
class OSSharedPreferencesWrapper implements com.onesignal.OSSharedPreferences {
    OSSharedPreferencesWrapper() {
        super();
    }

    public boolean getBool(String p0, String p1, boolean p2) {
        boolean p0 = OneSignalPrefs.getBool(p0, p1, p2);
        return p0;
    }

    public int getInt(String p0, String p1, int p2) {
        int p0 = OneSignalPrefs.getInt(p0, p1, p2);
        return p0;
    }

    public long getLong(String p0, String p1, long p2) {
        long p0 = OneSignalPrefs.getLong(p0, p1, p2, p3);
        return p0;
    }

    public Object getObject(String p0, String p1, Object p2) {
        Object p0 = OneSignalPrefs.getObject(p0, p1, p2);
        return p0;
    }

    public String getOutcomesV2KeyName() {
        return "PREFS_OS_OUTCOMES_V2";
    }

    public String getPreferencesName() {
        return OneSignalPrefs.PREFS_ONESIGNAL;
    }

    public String getString(String p0, String p1, String p2) {
        String p0 = OneSignalPrefs.getString(p0, p1, p2);
        return p0;
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)Ljava/util/Set<Ljava/lang/String;>;
    public java.util.Set getStringSet(String p0, String p1, java.util.Set p2) {
        Set p0 = OneSignalPrefs.getStringSet(p0, p1, p2);
        return p0;
    }

    public void saveBool(String p0, String p1, boolean p2) {
        OneSignalPrefs.saveBool(p0, p1, p2);
    }

    public void saveInt(String p0, String p1, int p2) {
        OneSignalPrefs.saveInt(p0, p1, p2);
    }

    public void saveLong(String p0, String p1, long p2) {
        OneSignalPrefs.saveLong(p0, p1, p2, p3);
    }

    public void saveObject(String p0, String p1, Object p2) {
        OneSignalPrefs.saveObject(p0, p1, p2);
    }

    public void saveString(String p0, String p1, String p2) {
        OneSignalPrefs.saveString(p0, p1, p2);
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)V
    public void saveStringSet(String p0, String p1, java.util.Set p2) {
        OneSignalPrefs.saveStringSet(p0, p1, p2);
    }

}