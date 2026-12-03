package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class EverythingMeHomeBadger implements com.onesignal.shortcutbadger.Badger {
    private static final String COLUMN_ACTIVITY_NAME;
    private static final String COLUMN_COUNT;
    private static final String COLUMN_PACKAGE_NAME;
    private static final String CONTENT_URI;

    public EverythingMeHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        ContentValues v0 = new ContentValues();
        String v1 = p1.getPackageName();
        v0.put("package_name", v1);
        String p1 = p1.getClassName();
        v0.put("activity_name", p1);
        Integer p2 = Integer.valueOf(p2);
        v0.put("count", p2);
        ContentResolver p0 = p0.getContentResolver();
        Uri p1 = Uri.parse("content://me.everything.badger/apps");
        p0.insert(p1, v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"me.everything.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}