package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class NovaHomeBadger implements com.onesignal.shortcutbadger.Badger {
    private static final String CONTENT_URI;
    private static final String COUNT;
    private static final String TAG;

    public NovaHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        ContentValues v0 = new ContentValues();
        StringBuilder v1 = new StringBuilder();
        String v2 = p1.getPackageName();
        v1.append(v2);
        v1.append("/");
        String p1 = p1.getClassName();
        v1.append(p1);
        String p1 = v1.toString();
        v0.put("tag", p1);
        Integer p2 = Integer.valueOf(p2);
        v0.put("count", p2);
        ContentResolver p0 = p0.getContentResolver();
        Uri p1 = Uri.parse("content://com.teslacoilsw.notifier/unread_count");
        p0.insert(p1, v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.teslacoilsw.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}