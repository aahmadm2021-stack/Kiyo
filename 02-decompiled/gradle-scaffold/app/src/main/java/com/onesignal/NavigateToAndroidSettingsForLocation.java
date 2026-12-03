package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class NavigateToAndroidSettingsForLocation {
    public static final com.onesignal.NavigateToAndroidSettingsForLocation INSTANCE;

    static {
        NavigateToAndroidSettingsForLocation v0 = new NavigateToAndroidSettingsForLocation();
        NavigateToAndroidSettingsForLocation.INSTANCE = v0;
    }

    private NavigateToAndroidSettingsForLocation() {
        super();
    }

    public final void show(android.content.Context p0) {
        t.f(p0, "context");
        Intent v0 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder v1 = new StringBuilder();
        v1.append("package:");
        String v2 = p0.getPackageName();
        v1.append(v2);
        String v1 = v1.toString();
        Uri v1 = Uri.parse(v1);
        v0.setData(v1);
        p0.startActivity(v0);
    }

}