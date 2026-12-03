package me.leolin.shortcutbadger.impl;

import android.content.AsyncQueryHandler;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Looper;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class SonyHomeBadger implements rb.a {
    private final android.net.Uri a;
    private android.content.AsyncQueryHandler b;

    public SonyHomeBadger() {
        super();
        Uri v0 = Uri.parse("content://com.sonymobile.home.resourceprovider/badge");
        this.a = v0;
    }

    private android.content.ContentValues a(int p0, android.content.ComponentName p1) {
        ContentValues v0 = new ContentValues();
        Integer p0 = Integer.valueOf(p0);
        v0.put("badge_count", p0);
        String p0 = p1.getPackageName();
        v0.put("package_name", p0);
        String p1 = p1.getClassName();
        v0.put("activity_name", p1);
        return v0;
    }

    private static void b(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
        String v1 = p1.getPackageName();
        v0.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", v1);
        String p1 = p1.getClassName();
        v0.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", p1);
        String v1 = String.valueOf(p2);
        v0.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", v1);
        if (p2 > 0) {
        } else {
        }
        v0.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", 0);
        p0.sendBroadcast(v0);
    }

    private void c(android.content.Context p0, android.content.ComponentName p1, int p2) {
        if (p2 < 0) {
            return;
        }
        ContentValues p1 = this.a(p2, p1);
        Looper p2 = Looper.myLooper();
        Looper v0 = Looper.getMainLooper();
        if (p2 == v0) {
            if (this.b == 0) {
                Context p0 = p0.getApplicationContext();
                ContentResolver p0 = p0.getContentResolver();
                SonyHomeBadger$a p2 = new SonyHomeBadger$a(this, p0);
                this.b = p2;
            }
            this.d(p1);
        } else {
            this.e(p0, p1);
        }
    }

    private void d(android.content.ContentValues p0) {
        this.b.startInsert(0, 0, this.a, p0);
    }

    private void e(android.content.Context p0, android.content.ContentValues p1) {
        Context p0 = p0.getApplicationContext();
        ContentResolver p0 = p0.getContentResolver();
        p0.insert(this.a, p1);
    }

    private static boolean f(android.content.Context p0) {
        PackageManager p0 = p0.getPackageManager();
        ProviderInfo p0 = p0.resolveContentProvider("com.sonymobile.home.resourceprovider", 0);
        if (p0 != 0) {
        }
        return 1;
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        boolean v0 = SonyHomeBadger.f(p0);
        if (v0 != 0) {
            this.c(p0, p1, p2);
        } else {
            SonyHomeBadger.b(p0, p1, p2);
        }
    }

    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.sonyericsson.home", "com.sonymobile.home"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

    // === Inner / Anonymous Class: SonyHomeBadger$a ===
    // Source file: SourceFile
    class SonyHomeBadger$a extends android.content.AsyncQueryHandler {
        final me.leolin.shortcutbadger.impl.SonyHomeBadger a;

        SonyHomeBadger$a(me.leolin.shortcutbadger.impl.SonyHomeBadger p0, android.content.ContentResolver p1) {
            this.a = p0;
            super(p1);
        }

    }
}
