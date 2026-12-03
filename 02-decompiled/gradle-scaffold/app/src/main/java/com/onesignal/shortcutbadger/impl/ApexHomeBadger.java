package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import com.onesignal.shortcutbadger.util.BroadcastHelper;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
public class ApexHomeBadger implements com.onesignal.shortcutbadger.Badger {
    private static final String CLASS;
    private static final String COUNT;
    private static final String INTENT_UPDATE_COUNTER;
    private static final String PACKAGENAME;

    public ApexHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        String v1 = p1.getPackageName();
        v0.putExtra("package", v1);
        v0.putExtra("count", p2);
        String p1 = p1.getClassName();
        v0.putExtra("class", p1);
        boolean p1 = BroadcastHelper.canResolveBroadcast(p0, v0);
        if (p1 != 0) {
            p0.sendBroadcast(v0);
            return;
        }
        StringBuilder p1 = new StringBuilder();
        p1.append("unable to resolve intent: ");
        String p2 = v0.toString();
        p1.append(p2);
        String p1 = p1.toString();
        ShortcutBadgeException p0 = new ShortcutBadgeException(p1);
        throw p0;
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.anddoes.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}