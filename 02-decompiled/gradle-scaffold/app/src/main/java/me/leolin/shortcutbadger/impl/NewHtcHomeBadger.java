package me.leolin.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Intent;
import java.util.Collections;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import tb.a;

// Source file: SourceFile
public class NewHtcHomeBadger implements rb.a {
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
        try {
            a.c(p0, v0);
        }
        catch (ShortcutBadgeException e) {
            try {
                a.c(p0, v1);
            }
            catch (ShortcutBadgeException e) {
                if (0 == 0) {
                    if (1 != 0) {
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
            }
        }
    }

    public java.util.List getSupportLaunchers() {
        List v0 = Collections.singletonList("com.htc.launcher");
        return v0;
    }

}