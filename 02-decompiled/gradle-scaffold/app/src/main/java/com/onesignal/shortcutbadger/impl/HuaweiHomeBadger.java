package com.onesignal.shortcutbadger.impl;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class HuaweiHomeBadger implements com.onesignal.shortcutbadger.Badger {
    public HuaweiHomeBadger() {
        super();
    }

    @SuppressLint({"NewApi"})
    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Bundle v0 = new Bundle();
        String v1 = p0.getPackageName();
        v0.putString("package", v1);
        String p1 = p1.getClassName();
        v0.putString("class", p1);
        v0.putInt("badgenumber", p2);
        ContentResolver p0 = p0.getContentResolver();
        Uri p1 = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
        p0.call(p1, "change_badge", 0, v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.huawei.android.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}