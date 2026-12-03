package com.onesignal;

// Source file: SourceFile
public abstract interface OSSharedPreferences {
    public abstract boolean getBool(String p0, String p1, boolean p2);

    public abstract int getInt(String p0, String p1, int p2);

    public abstract long getLong(String p0, String p1, long p2);

    public abstract Object getObject(String p0, String p1, Object p2);

    public abstract String getOutcomesV2KeyName();

    public abstract String getPreferencesName();

    public abstract String getString(String p0, String p1, String p2);

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)Ljava/util/Set<Ljava/lang/String;>;
    public abstract java.util.Set getStringSet(String p0, String p1, java.util.Set p2);

    public abstract void saveBool(String p0, String p1, boolean p2);

    public abstract void saveInt(String p0, String p1, int p2);

    public abstract void saveLong(String p0, String p1, long p2);

    public abstract void saveObject(String p0, String p1, Object p2);

    public abstract void saveString(String p0, String p1, String p2);

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)V
    public abstract void saveStringSet(String p0, String p1, java.util.Set p2);

}