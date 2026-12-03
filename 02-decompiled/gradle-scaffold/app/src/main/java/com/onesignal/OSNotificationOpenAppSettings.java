package com.onesignal;

import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class OSNotificationOpenAppSettings {
    public static final com.onesignal.OSNotificationOpenAppSettings INSTANCE;

    static {
        OSNotificationOpenAppSettings v0 = new OSNotificationOpenAppSettings();
        OSNotificationOpenAppSettings.INSTANCE = v0;
    }

    private OSNotificationOpenAppSettings() {
        super();
    }

    public final boolean getShouldOpenActivity(android.content.Context p0) {
        t.f(p0, "context");
        String p0 = OSUtils.getManifestMeta(p0, "com.onesignal.NotificationOpened.DEFAULT");
        boolean p0 = t.a("DISABLE", p0);
        return (p0 ^ 1);
    }

    public final boolean getSuppressLaunchURL(android.content.Context p0) {
        t.f(p0, "context");
        boolean p0 = OSUtils.getManifestMetaBoolean(p0, "com.onesignal.suppressLaunchURLs");
        return p0;
    }

}