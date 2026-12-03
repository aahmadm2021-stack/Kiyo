package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.onesignal.shortcutbadger.util.CloseHelper;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class SamsungHomeBadger implements com.onesignal.shortcutbadger.Badger {
    private static final String[] CONTENT_PROJECTION;
    private static final String CONTENT_URI;
    private com.onesignal.shortcutbadger.impl.DefaultBadger defaultBadger;

    static {
        String[] v0 = new String[]{"_id", "class"};
        SamsungHomeBadger.CONTENT_PROJECTION = v0;
    }

    public SamsungHomeBadger() {
        super();
        DefaultBadger v0 = new DefaultBadger();
        this.defaultBadger = v0;
    }

    private android.content.ContentValues getContentValues(android.content.ComponentName p0, int p1, boolean p2) {
        ContentValues v0 = new ContentValues();
        if (p2 != 0) {
            String p2 = p0.getPackageName();
            v0.put("package", p2);
            String p0 = p0.getClassName();
            v0.put("class", p0);
        }
        Integer p1 = Integer.valueOf(p1);
        v0.put("badgecount", p1);
        return v0;
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        if (this.defaultBadger != 0) {
            boolean v0 = this.defaultBadger.isSupported(p0);
            if (v0 != 0) {
                this.defaultBadger.executeBadge(p0, p1, p2);
            } else {
                Uri v0 = Uri.parse("content://com.sec.badge/apps?notify=true");
                ContentResolver p0 = p0.getContentResolver();
                try {
                    String v1 = p1.getPackageName();
                    new String[][1][0] = v1;
                    Cursor v7 = p0.query(v0, SamsungHomeBadger.CONTENT_PROJECTION, "package=?", new String[][1], 0);
                    if (v7 != 0) {
                        String v1 = p1.getClassName();
                        boolean v3 = v7.moveToNext();
                        if (v3 != 0) {
                            int v3 = v7.getInt(0);
                            ContentValues v4 = this.getContentValues(p1, p2, 0);
                            String v3 = String.valueOf(v3);
                            new String[][1][0] = v3;
                            p0.update(v0, v4, "_id=?", new String[][1]);
                            int v3 = v7.getColumnIndex("class");
                            String v3 = v7.getString(v3);
                            boolean v3 = v1.equals(v3);
                            if (v3 == 0) { /* -> :cond_37 */ }
                            // loop back -> :goto_37
                        }
                        if (1 == 0) {
                            ContentValues p1 = this.getContentValues(p1, p2, 1);
                            p0.insert(v0, p1);
                        }
                    }
                }
                CloseHelper.close(v7);
            }
            return;
            catch (Throwable e) {
                CloseHelper.close(v7);
                throw e;
            }
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.sec.android.app.launcher", "com.sec.android.app.twlauncher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}