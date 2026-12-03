package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Arrays;
import java.util.List;
import tb.a;

// Source file: SourceFile
public class AdwHomeBadger implements rb.a {
    public AdwHomeBadger() {
        super();
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Intent v0 = new Intent("org.adw.launcher.counter.SEND");
        String v1 = p1.getPackageName();
        v0.putExtra("PNAME", v1);
        String p1 = p1.getClassName();
        v0.putExtra("CNAME", p1);
        v0.putExtra("COUNT", p2);
        a.c(p0, v0);
    }

    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"org.adw.launcher", "org.adwfreak.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}