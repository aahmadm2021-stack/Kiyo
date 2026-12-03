package com.onesignal;

// Source file: SourceFile
public abstract interface OneSignalDb {
    public abstract void delete(String p0, String p1, String[] p2);

    public abstract void insert(String p0, String p1, android.content.ContentValues p2);

    public abstract void insertOrThrow(String p0, String p1, android.content.ContentValues p2);

    public abstract android.database.Cursor query(String p0, String[] p1, String p2, String[] p3, String p4, String p5, String p6);

    public abstract android.database.Cursor query(String p0, String[] p1, String p2, String[] p3, String p4, String p5, String p6, String p7);

    public abstract int update(String p0, android.content.ContentValues p1, String p2, String[] p3);

}