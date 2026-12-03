package com.onesignal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.BaseBundle;
import android.service.notification.StatusBarNotification;
import com.onesignal.shortcutbadger.ShortcutBadger;

// Source file: SourceFile
class BadgeCountUpdater {
    private static int badgesEnabled;

    static {
        return;
    }

    BadgeCountUpdater() {
        super();
    }

    private static boolean areBadgeSettingsEnabled(android.content.Context p0) {
        if (BadgeCountUpdater.badgesEnabled != -1) {
            if (BadgeCountUpdater.badgesEnabled == 1) {
            }
            return 1;
        }
        try {
            PackageManager v0 = p0.getPackageManager();
            String p0 = p0.getPackageName();
            ApplicationInfo p0 = v0.getApplicationInfo(p0, 128);
            if (p0.metaData != 0) {
                String p0 = p0.metaData.getString("com.onesignal.BadgeCount");
                boolean p0 = "DISABLE".equals(p0);
                if (p0 != 0) {
                } else {
                }
                BadgeCountUpdater.badgesEnabled = 1;
            } else {
                BadgeCountUpdater.badgesEnabled = 1;
            }
            catch (PackageManager$NameNotFoundException e) {
                BadgeCountUpdater.badgesEnabled = 1;
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e);
                if (BadgeCountUpdater.badgesEnabled == 1) {
                }
                return 1;
            }
        }
    }

    private static boolean areBadgesEnabled(android.content.Context p0) {
        boolean v0 = BadgeCountUpdater.areBadgeSettingsEnabled(p0);
        if (v0 != 0) {
            boolean p0 = OSUtils.areNotificationsEnabled(p0);
            if (p0 != 0) {
            } else {
            }
            return 0;
        }
    }

    static void update(com.onesignal.OneSignalDb p0, android.content.Context p1) {
        boolean p0 = BadgeCountUpdater.areBadgesEnabled(p1);
        if (p0 == 0) {
            return;
        }
        BadgeCountUpdater.updateStandard(p1);
    }

    static void updateCount(int p0, android.content.Context p1) {
        boolean v0 = BadgeCountUpdater.areBadgeSettingsEnabled(p1);
        if (v0 == 0) {
            return;
        }
        try {
            ShortcutBadger.applyCountOrThrow(p1, p0);
        }
        catch (ShortcutBadgeException e) {
        }
    }

    private static void updateFallback(com.onesignal.OneSignalDb p0, android.content.Context p1) {
        StringBuilder v0 = OneSignalDbHelper.recentUninteractedWithNotificationsWhere();
        String v3 = v0.toString();
        Cursor p0 = p0.query("notification", 0, v3, 0, 0, 0, 0, NotificationLimitManager.MAX_NUMBER_OF_NOTIFICATIONS_STR);
        int v0 = p0.getCount();
        p0.close();
        BadgeCountUpdater.updateCount(v0, p1);
    }

    private static void updateStandard(android.content.Context p0) {
        StatusBarNotification[] v0 = OneSignalNotificationManager.getActiveNotifications(p0);
        if (0 < v0.length) {
            boolean v4 = NotificationLimitManager.isGroupSummary(v0[0]);
            if (v4 != 0) {
            } else {
            }
            // loop back -> :goto_7
        }
        BadgeCountUpdater.updateCount((0 + 1), p0);
    }

}