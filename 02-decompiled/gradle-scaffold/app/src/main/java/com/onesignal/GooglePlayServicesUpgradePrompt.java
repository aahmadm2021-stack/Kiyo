package com.onesignal;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.common.GoogleApiAvailability;

// Source file: SourceFile
class GooglePlayServicesUpgradePrompt {
    private static final int PLAY_SERVICES_RESOLUTION_REQUEST;

    GooglePlayServicesUpgradePrompt() {
        super();
    }

    private static void OpenPlayStoreToApp(android.app.Activity p0) {
        try {
            GoogleApiAvailability v0 = GoogleApiAvailability.getInstance();
            int v1 = v0.isGooglePlayServicesAvailable(OneSignal.appContext);
            PendingIntent p0 = v0.getErrorResolutionPendingIntent(p0, v1, 9000);
            if (p0 != 0) {
                p0.send();
            }
            catch (PendingIntent$CanceledException e) {
                e.printStackTrace();
            }
        }
    }

    static void access$000(android.app.Activity p0) {
        GooglePlayServicesUpgradePrompt.OpenPlayStoreToApp(p0);
    }

    private static boolean isGooglePlayStoreInstalled() {
        try {
            PackageManager v0 = OneSignal.appContext.getPackageManager();
            PackageInfo v1 = v0.getPackageInfo("com.google.android.gms", 128);
            CharSequence v0 = v1.applicationInfo.loadLabel(v0);
            boolean v0 = ((String) v0).equals("Market");
        }
        return (v0 ^ 1);
        catch (PackageManager$NameNotFoundException e) {
            return 0;
        }
    }

    static void showUpdateGPSDialog() {
        boolean v0 = OSUtils.isAndroidDeviceType();
        if (v0 == 0) {
            return;
        }
        boolean v0 = GooglePlayServicesUpgradePrompt.isGooglePlayStoreInstalled();
        if (v0 != 0) {
            boolean v0 = OneSignal.getDisableGMSMissingPrompt();
            if (v0 != 0) {
            } else {
                boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "GT_DO_NOT_SHOW_MISSING_GPS", 0);
                if (v0 != 0) {
                    return;
                }
                GooglePlayServicesUpgradePrompt$1 v0 = new GooglePlayServicesUpgradePrompt$1();
                OSUtils.runOnMainUIThread(v0);
            }
        }
    }

    // === Inner / Anonymous Class: GooglePlayServicesUpgradePrompt$1 ===
    // Source file: SourceFile
    class GooglePlayServicesUpgradePrompt$1 implements Runnable {
        GooglePlayServicesUpgradePrompt$1() {
            super();
        }

        public void run() {
            Activity v0 = OneSignal.getCurrentActivity();
            if (v0 == 0) {
                return;
            }
            String v1 = OSUtils.getResourceString(v0, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
            String v2 = OSUtils.getResourceString(v0, "onesignal_gms_missing_alert_button_update", "Update");
            String v3 = OSUtils.getResourceString(v0, "onesignal_gms_missing_alert_button_skip", "Skip");
            String v4 = OSUtils.getResourceString(v0, "onesignal_gms_missing_alert_button_close", "Close");
            AlertDialog$Builder v5 = new AlertDialog$Builder(v0);
            AlertDialog$Builder v1 = v5.setMessage(v1);
            GooglePlayServicesUpgradePrompt$1$2 v5 = new GooglePlayServicesUpgradePrompt$1$2(this, v0);
            AlertDialog$Builder v0 = v1.setPositiveButton(v2, v5);
            GooglePlayServicesUpgradePrompt$1$1 v1 = new GooglePlayServicesUpgradePrompt$1$1(this);
            AlertDialog$Builder v0 = v0.setNegativeButton(v3, v1);
            AlertDialog$Builder v0 = v0.setNeutralButton(v4, 0);
            AlertDialog v0 = v0.create();
            v0.show();
        }

    }

    // === Inner / Anonymous Class: GooglePlayServicesUpgradePrompt$1$1 ===
    // Source file: SourceFile
    class GooglePlayServicesUpgradePrompt$1$1 implements android.content.DialogInterface$OnClickListener {
        final com.onesignal.GooglePlayServicesUpgradePrompt$1 this$0;

        GooglePlayServicesUpgradePrompt$1$1(com.onesignal.GooglePlayServicesUpgradePrompt$1 p0) {
            this.this$0 = p0;
            super();
        }

        public void onClick(android.content.DialogInterface p0, int p1) {
            OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "GT_DO_NOT_SHOW_MISSING_GPS", 1);
        }

    }

    // === Inner / Anonymous Class: GooglePlayServicesUpgradePrompt$1$2 ===
    // Source file: SourceFile
    class GooglePlayServicesUpgradePrompt$1$2 implements android.content.DialogInterface$OnClickListener {
        final com.onesignal.GooglePlayServicesUpgradePrompt$1 this$0;
        final android.app.Activity val$activity;

        GooglePlayServicesUpgradePrompt$1$2(com.onesignal.GooglePlayServicesUpgradePrompt$1 p0, android.app.Activity p1) {
            this.this$0 = p0;
            this.val$activity = p1;
            super();
        }

        public void onClick(android.content.DialogInterface p0, int p1) {
            GooglePlayServicesUpgradePrompt.access$000(this.val$activity);
        }

    }
}
