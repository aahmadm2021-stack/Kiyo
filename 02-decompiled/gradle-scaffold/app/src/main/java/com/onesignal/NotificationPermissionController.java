package com.onesignal;

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class NotificationPermissionController implements com.onesignal.PermissionsActivity$PermissionCallback {
    private static final String ANDROID_PERMISSION_STRING;
    public static final com.onesignal.NotificationPermissionController INSTANCE;
    private static final String PERMISSION_TYPE;
    private static boolean awaitingForReturnFromSystemSettings;
    private static final java.util.Set callbacks;
    private static final boolean supportsNativePrompt;

    static {
        NotificationPermissionController v0 = new NotificationPermissionController();
        NotificationPermissionController.INSTANCE = v0;
        HashSet v1 = new HashSet();
        NotificationPermissionController.callbacks = v1;
        PermissionsActivity.registerAsCallback("NOTIFICATION", v0);
        if (Build$VERSION.SDK_INT > 32) {
            int v0 = OSUtils.getTargetSdkVersion(OneSignal.appContext);
            if (v0 > 32) {
            } else {
            }
            NotificationPermissionController.supportsNativePrompt = 0;
        }
    }

    private NotificationPermissionController() {
        super();
    }

    public static final void access$fireCallBacks(com.onesignal.NotificationPermissionController p0, boolean p1) {
        p0.fireCallBacks(p1);
    }

    public static final boolean access$getAwaitingForReturnFromSystemSettings$p(com.onesignal.NotificationPermissionController p0) {
        return NotificationPermissionController.awaitingForReturnFromSystemSettings;
    }

    public static final void access$setAwaitingForReturnFromSystemSettings$p(com.onesignal.NotificationPermissionController p0, boolean p1) {
        NotificationPermissionController.awaitingForReturnFromSystemSettings = p1;
    }

    private final void fireCallBacks(boolean p0) {
        Iterator v0 = NotificationPermissionController.callbacks.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((OneSignal$PromptForPushNotificationPermissionResponseHandler) v1).response(p0);
            // loop back -> :goto_6
        }
        NotificationPermissionController.callbacks.clear();
    }

    private final boolean notificationsEnabled() {
        boolean v0 = OSUtils.areNotificationsEnabled(OneSignal.appContext);
        return v0;
    }

    private final boolean showFallbackAlertDialog() {
        Activity v0 = OneSignal.getCurrentActivity();
        if (v0 != 0) {
            t.e(v0, "OneSignal.getCurrentActivity() ?: return false");
            String v2 = v0.getString(R$string.notification_permission_name_for_title);
            t.e(v2, "activity.getString(R.str…ermission_name_for_title)");
            String v3 = v0.getString(R$string.notification_permission_settings_message);
            t.e(v3, "activity.getString(R.str…mission_settings_message)");
            NotificationPermissionController$showFallbackAlertDialog$1 v4 = new NotificationPermissionController$showFallbackAlertDialog$1(v0);
            AlertDialogPrepromptForAndroidSettings.INSTANCE.show(v0, v2, v3, v4);
            return 1;
        }
        return 0;
    }

    public final boolean getSupportsNativePrompt() {
        return NotificationPermissionController.supportsNativePrompt;
    }

    public void onAccept() {
        OneSignal.refreshNotificationPermissionState();
        this.fireCallBacks(1);
    }

    public final void onAppForegrounded() {
        if (NotificationPermissionController.awaitingForReturnFromSystemSettings == 0) {
            return;
        }
        NotificationPermissionController.awaitingForReturnFromSystemSettings = 0;
        boolean v0 = this.notificationsEnabled();
        this.fireCallBacks(v0);
    }

    public void onReject(boolean p0) {
        if (p0 != 0) {
            boolean p0 = this.showFallbackAlertDialog();
        } else {
        }
        if (0 == 0) {
            this.fireCallBacks(0);
        }
    }

    public final void prompt(boolean p0, com.onesignal.OneSignal$PromptForPushNotificationPermissionResponseHandler p1) {
        if (p1 != 0) {
            NotificationPermissionController.callbacks.add(p1);
        }
        boolean p1 = this.notificationsEnabled();
        if (p1 != 0) {
            this.fireCallBacks(1);
            return;
        }
        if (NotificationPermissionController.supportsNativePrompt == 0) {
            if (1 != 0) {
                this.showFallbackAlertDialog();
            } else {
                this.fireCallBacks(0);
            }
            return;
        }
        PermissionsActivity.startPrompt(0, "NOTIFICATION", "android.permission.POST_NOTIFICATIONS", NotificationPermissionController.class);
    }

    // === Inner / Anonymous Class: NotificationPermissionController$showFallbackAlertDialog$1 ===
    // Source file: SourceFile
    public final class NotificationPermissionController$showFallbackAlertDialog$1 implements com.onesignal.AlertDialogPrepromptForAndroidSettings$Callback {
        final android.app.Activity $activity;

        NotificationPermissionController$showFallbackAlertDialog$1(android.app.Activity p0) {
            this.$activity = p0;
            super();
        }

        public void onAccept() {
            NavigateToAndroidSettingsForNotifications.INSTANCE.show(this.$activity);
            NotificationPermissionController.access$setAwaitingForReturnFromSystemSettings$p(NotificationPermissionController.INSTANCE, 1);
        }

        public void onDecline() {
            NotificationPermissionController.access$fireCallBacks(NotificationPermissionController.INSTANCE, 0);
        }

    }
}
