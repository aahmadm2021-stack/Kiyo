package com.onesignal.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import com.onesignal.shortcutbadger.util.BroadcastHelper;
import java.util.ArrayList;

// Source file: SourceFile
public class DefaultBadger implements com.onesignal.shortcutbadger.Badger {
    private static final String INTENT_ACTION;
    private static final String INTENT_EXTRA_ACTIVITY_NAME;
    private static final String INTENT_EXTRA_BADGE_COUNT;
    private static final String INTENT_EXTRA_PACKAGENAME;

    public DefaultBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        v0.putExtra("badge_count", p2);
        String p2 = p1.getPackageName();
        v0.putExtra("badge_count_package_name", p2);
        String p1 = p1.getClassName();
        v0.putExtra("badge_count_class_name", p1);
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
        ArrayList v0 = new ArrayList(0);
        return v0;
    }

    boolean isSupported(android.content.Context p0) {
        Intent v0 = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        boolean p0 = BroadcastHelper.canResolveBroadcast(p0, v0);
        return p0;
    }

}