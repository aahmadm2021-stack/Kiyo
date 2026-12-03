package com.onesignal.shortcutbadger.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

// Source file: SourceFile
public class BroadcastHelper {
    public BroadcastHelper() {
        super();
    }

    public static boolean canResolveBroadcast(android.content.Context p0, android.content.Intent p1) {
        PackageManager p0 = p0.getPackageManager();
        List p0 = p0.queryBroadcastReceivers(p1, 0);
        if (p0 != 0) {
            int p0 = p0.size();
            if (p0 > 0) {
            }
        }
        return 1;
    }

    // Signature: (Landroid/content/Context;Landroid/content/Intent;)Ljava/util/List<Landroid/content/pm/ResolveInfo;>;
    public static java.util.List resolveBroadcast(android.content.Context p0, android.content.Intent p1) {
        PackageManager p0 = p0.getPackageManager();
        List p0 = p0.queryBroadcastReceivers(p1, 0);
        if (p0 != 0) {
        } else {
            List p0 = Collections.emptyList();
        }
        return p0;
    }

    public static void sendIntentExplicitly(android.content.Context p0, android.content.Intent p1) {
        List v0 = BroadcastHelper.resolveBroadcast(p0, p1);
        int v1 = v0.size();
        if (v1 != 0) {
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                Intent v2 = new Intent(p1);
                if (((ResolveInfo) v1) == 0) { /* -> :cond_e */ }
                v2.setPackage(((ResolveInfo) v1).resolvePackageName);
                p0.sendBroadcast(v2);
                // loop back -> :goto_e
            }
            return;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("unable to resolve intent: ");
        String p1 = p1.toString();
        v0.append(p1);
        String p1 = v0.toString();
        ShortcutBadgeException p0 = new ShortcutBadgeException(p1);
        throw p0;
    }

}