package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;
import tb.a;

// Source file: SourceFile
public class ApexHomeBadger implements rb.a {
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
        a.c(p0, v0);
    }

    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.anddoes.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}