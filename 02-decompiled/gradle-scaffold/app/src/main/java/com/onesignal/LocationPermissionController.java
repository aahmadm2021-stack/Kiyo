package com.onesignal;

import android.app.Activity;
import android.content.Context;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class LocationPermissionController implements com.onesignal.PermissionsActivity$PermissionCallback {
    public static final com.onesignal.LocationPermissionController INSTANCE;
    private static final String PERMISSION_TYPE;

    static {
        LocationPermissionController v0 = new LocationPermissionController();
        LocationPermissionController.INSTANCE = v0;
        PermissionsActivity.registerAsCallback("LOCATION", v0);
    }

    private LocationPermissionController() {
        super();
    }

    private final void onResponse(com.onesignal.OneSignal$PromptActionResult p0) {
        LocationController.sendAndClearPromptHandlers(1, p0);
    }

    private final void showFallbackAlertDialog() {
        Activity v0 = OneSignal.getCurrentActivity();
        if (v0 != 0) {
            t.e(v0, "OneSignal.getCurrentActivity() ?: return");
            String v2 = v0.getString(R$string.location_permission_name_for_title);
            t.e(v2, "activity.getString(R.str…ermission_name_for_title)");
            String v3 = v0.getString(R$string.location_permission_settings_message);
            t.e(v3, "activity.getString(R.str…mission_settings_message)");
            LocationPermissionController$showFallbackAlertDialog$1 v4 = new LocationPermissionController$showFallbackAlertDialog$1(v0);
            AlertDialogPrepromptForAndroidSettings.INSTANCE.show(v0, v2, v3, v4);
        }
    }

    public void onAccept() {
        this.onResponse(OneSignal$PromptActionResult.PERMISSION_GRANTED);
        LocationController.startGetLocation();
    }

    public void onReject(boolean p0) {
        this.onResponse(OneSignal$PromptActionResult.PERMISSION_DENIED);
        if (p0 != 0) {
            this.showFallbackAlertDialog();
        }
        LocationController.fireFailedComplete();
    }

    public final void prompt(boolean p0, String p1) {
        t.f(p1, "androidPermissionString");
        PermissionsActivity.startPrompt(p0, "LOCATION", p1, LocationPermissionController.class);
    }

    // === Inner / Anonymous Class: LocationPermissionController$showFallbackAlertDialog$1 ===
    // Source file: SourceFile
    public final class LocationPermissionController$showFallbackAlertDialog$1 implements com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback {
        final android.app.Activity $activity;

        LocationPermissionController$showFallbackAlertDialog$1(android.app.Activity p0) {
            this.$activity = p0;
            super();
        }

        public void onAccept() {
            NavigateToAndroidSettingsForLocation.INSTANCE.show(this.$activity);
            LocationController.sendAndClearPromptHandlers(1, OneSignal$PromptActionResult.PERMISSION_DENIED);
        }

        public void onDecline() {
            LocationController.sendAndClearPromptHandlers(1, OneSignal$PromptActionResult.PERMISSION_DENIED);
        }

    }
}
