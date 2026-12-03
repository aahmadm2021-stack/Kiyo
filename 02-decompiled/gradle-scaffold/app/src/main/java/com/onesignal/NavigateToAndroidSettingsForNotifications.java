package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class NavigateToAndroidSettingsForNotifications {
    public static final com.onesignal.NavigateToAndroidSettingsForNotifications INSTANCE;

    static {
        NavigateToAndroidSettingsForNotifications v0 = new NavigateToAndroidSettingsForNotifications();
        NavigateToAndroidSettingsForNotifications.INSTANCE = v0;
    }

    private NavigateToAndroidSettingsForNotifications() {
        super();
    }

    public final void show(android.content.Context p0) {
        t.f(p0, "context");
        Intent v0 = new Intent();
        v0.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        v0.addFlags(268435456);
        String v1 = p0.getPackageName();
        v0.putExtra("app_package", v1);
        ApplicationInfo v1 = p0.getApplicationInfo();
        v0.putExtra("app_uid", v1.uid);
        String v2 = p0.getPackageName();
        v0.putExtra("android.provider.extra.APP_PACKAGE", v2);
        p0.startActivity(v0);
    }

}