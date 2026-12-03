package com.onesignal;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.database.Cursor;
import android.service.notification.StatusBarNotification;
import androidx.core.app.k0;
import androidx.core.app.n;
import java.util.ArrayList;
import java.util.Iterator;
import l.b;
import l.c;
import l.d;

// Source file: SourceFile
public class OneSignalNotificationManager {
    private static final int GROUPLESS_SUMMARY_ID;
    private static final String GROUPLESS_SUMMARY_KEY;

    public OneSignalNotificationManager() {
        super();
    }

    public static boolean areNotificationsEnabled(android.content.Context p0, String p1) {
        k0 v0 = k0.d(p0);
        boolean v0 = v0.a();
        if (v0 == 0) {
            return 0;
        }
        if (Build$VERSION.SDK_INT >= 26) {
            NotificationManager p0 = OneSignalNotificationManager.getNotificationManager(p0);
            NotificationChannel p0 = b.a(p0, p1);
            if (p0 != 0) {
                int p0 = c.a(p0);
                if (p0 != 0) {
                }
                return 1;
                return 1;
            }
        }
    }

    // Signature: (Landroid/content/Context;Ljava/util/ArrayList<Landroid/service/notification/StatusBarNotification;>;)V
    static void assignGrouplessNotifications(android.content.Context p0, java.util.ArrayList p1) {
        Iterator p1 = p1.iterator();
        boolean v0 = p1.hasNext();
        if (v0 != 0) {
            Object v0 = p1.next();
            Notification v1 = ((StatusBarNotification) v0).getNotification();
            Notification$Builder v1 = d.a(p0, v1);
            Notification$Builder v1 = v1.setGroup("os_group_undefined");
            Notification$Builder v1 = v1.setOnlyAlertOnce(1);
            Notification v1 = v1.build();
            k0 v2 = k0.d(p0);
            int v0 = ((StatusBarNotification) v0).getId();
            v2.f(v0, v1);
            // loop back -> :goto_4
        }
    }

    // Signature: (Landroid/content/Context;)Ljava/util/ArrayList<Landroid/service/notification/StatusBarNotification;>;
    static java.util.ArrayList getActiveGrouplessNotifications(android.content.Context p0) {
        ArrayList v0 = new ArrayList();
        StatusBarNotification[] p0 = OneSignalNotificationManager.getActiveNotifications(p0);
        if (0 < p0.length) {
            Notification v5 = p0[0].getNotification();
            boolean v6 = NotificationLimitManager.isGroupSummary(p0[0]);
            String v7 = v5.getGroup();
            if (v7 != 0) {
                String v5 = v5.getGroup();
                String v7 = OneSignalNotificationManager.getGrouplessSummaryKey();
                boolean v5 = v5.equals(v7);
                if (v5 != 0) {
                } else {
                } else {
                }
                if (v6 == 0) {
                    if (1 != 0) {
                        v0.add(p0[0]);
                    }
                }
                // loop back -> :goto_c
                return v0;
            }
        }
    }

    static android.service.notification.StatusBarNotification[] getActiveNotifications(android.content.Context p0) {
        try {
            NotificationManager p0 = OneSignalNotificationManager.getNotificationManager(p0);
            StatusBarNotification[] v0 = p0.getActiveNotifications();
        }
        catch (Throwable e) {
            return v0;
        }
    }

    static Integer getGrouplessNotifsCount(android.content.Context p0) {
        StatusBarNotification[] p0 = OneSignalNotificationManager.getActiveNotifications(p0);
        if (0 < p0.length) {
            Notification v4 = p0[0].getNotification();
            boolean v4 = n.b(v4);
            if (v4 == 0) {
                Notification v3 = p0[0].getNotification();
                String v3 = v3.getGroup();
                boolean v3 = "os_group_undefined".equals(v3);
                if (v3 != 0) {
                }
            }
            // loop back -> :goto_7
        }
        Integer p0 = Integer.valueOf((0 + 1));
        return p0;
    }

    static int getGrouplessSummaryId() {
        return -718463522;
    }

    static String getGrouplessSummaryKey() {
        return "os_group_undefined";
    }

    static Integer getMostRecentNotifIdFromGroup(com.onesignal.OneSignalDbHelper p0, String p1, boolean p2) {
        if (p2 != 0) {
        } else {
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("group_id = ?");
        v1.append(" AND dismissed = 0 AND opened = 0 AND is_summary = 0");
        String v5 = v1.toString();
        if (p2 != 0) {
        } else {
            String[] p1 = new String[]{p1};
        }
        Cursor p0 = p0.query("notification", 0, v5, p1, 0, 0, "created_time DESC", "1");
        boolean p1 = p0.moveToFirst();
        if (p1 == 0) {
            p0.close();
            return 0;
        }
        int p1 = p0.getColumnIndex("android_notification_id");
        int p1 = p0.getInt(p1);
        Integer p1 = Integer.valueOf(p1);
        p0.close();
        return p1;
    }

    static android.app.NotificationManager getNotificationManager(android.content.Context p0) {
        Object p0 = p0.getSystemService("notification");
        return ((NotificationManager) p0);
    }

}