package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GenerateNotificationOpenIntent {
    private final android.content.Context context;
    private final android.content.Intent intent;
    private final boolean startApp;

    public GenerateNotificationOpenIntent(android.content.Context p0, android.content.Intent p1, boolean p2) {
        t.f(p0, "context");
        super();
        this.context = p0;
        this.intent = p1;
        this.startApp = p2;
    }

    private final android.content.Intent getIntentAppOpen() {
        if (this.startApp == 0) {
            return 0;
        }
        PackageManager v0 = this.context.getPackageManager();
        String v2 = this.context.getPackageName();
        Intent v0 = v0.getLaunchIntentForPackage(v2);
        if (v0 != 0) {
            t.e(v0, "context.packageManager.g…           ?: return null");
            v0.setPackage(0);
            v0.setFlags(270532608);
            return v0;
        }
        return 270532608;
    }

    public final android.content.Intent getIntentVisible() {
        if (this.intent != 0) {
            return this.intent;
        }
        Intent v0 = this.getIntentAppOpen();
        return v0;
    }

}