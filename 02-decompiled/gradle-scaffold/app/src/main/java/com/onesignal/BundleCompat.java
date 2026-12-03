package com.onesignal;

// Source file: SourceFile
// Generic Signature: <T:Ljava/lang/Object;>Ljava/lang/Object;
public abstract interface BundleCompat {
    public abstract boolean containsKey(String p0);

    public abstract boolean getBoolean(String p0);

    public abstract boolean getBoolean(String p0, boolean p1);

    // Signature: ()TT;
    public abstract Object getBundle();

    public abstract Integer getInt(String p0);

    public abstract Long getLong(String p0);

    public abstract String getString(String p0);

    public abstract void putBoolean(String p0, Boolean p1);

    public abstract void putInt(String p0, Integer p1);

    public abstract void putLong(String p0, Long p1);

    public abstract void putString(String p0, String p1);

    public abstract void setBundle(android.os.Parcelable p0);

}