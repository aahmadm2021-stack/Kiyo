package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;
import tb.a;

// Source file: SourceFile
public class DefaultBadger implements rb.a {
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
        a.b(p0, v0);
    }

    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"fr.neamar.kiss", "com.quaap.launchtime", "com.quaap.launchtime_official"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}