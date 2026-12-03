package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import com.onesignal.shortcutbadger.util.BroadcastHelper;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class NewHtcHomeBadger implements com.onesignal.shortcutbadger.Badger {
    public static final String COUNT;
    public static final String EXTRA_COMPONENT;
    public static final String EXTRA_COUNT;
    public static final String INTENT_SET_NOTIFICATION;
    public static final String INTENT_UPDATE_SHORTCUT;
    public static final String PACKAGENAME;

    public NewHtcHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        String v1 = p1.flattenToShortString();
        v0.putExtra("com.htc.launcher.extra.COMPONENT", v1);
        v0.putExtra("com.htc.launcher.extra.COUNT", p2);
        Intent v1 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        String p1 = p1.getPackageName();
        v1.putExtra("packagename", p1);
        v1.putExtra("count", p2);
        boolean p1 = BroadcastHelper.canResolveBroadcast(p0, v0);
        if (p1 == 0) {
            boolean p1 = BroadcastHelper.canResolveBroadcast(p0, v1);
            if (p1 != 0) {
            } else {
                StringBuilder p1 = new StringBuilder();
                p1.append("unable to resolve intent: ");
                String p2 = v1.toString();
                p1.append(p2);
                String p1 = p1.toString();
                ShortcutBadgeException p0 = new ShortcutBadgeException(p1);
                throw p0;
            }
        }
        p0.sendBroadcast(v0);
        p0.sendBroadcast(v1);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.htc.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}