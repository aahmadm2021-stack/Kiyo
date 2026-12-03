package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class VivoHomeBadger implements com.onesignal.shortcutbadger.Badger {
    public VivoHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
        String v1 = p0.getPackageName();
        v0.putExtra("packageName", v1);
        String p1 = p1.getClassName();
        v0.putExtra("className", p1);
        v0.putExtra("notificationNum", p2);
        p0.sendBroadcast(v0);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.vivo.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}