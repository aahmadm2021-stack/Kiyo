package com.onesignal;

import android.app.Notification;
import android.database.Cursor;
import android.service.notification.StatusBarNotification;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

// Source file: SourceFile
class NotificationLimitManager {
    private static final int MAX_NUMBER_OF_NOTIFICATIONS_INT;
    static final String MAX_NUMBER_OF_NOTIFICATIONS_STR;

    static {
        String v0 = Integer.toString(49);
        NotificationLimitManager.MAX_NUMBER_OF_NOTIFICATIONS_STR = v0;
    }

    NotificationLimitManager() {
        super();
    }

    static void clearOldestOverLimit(android.content.Context p0, int p1) {
        try {
            NotificationLimitManager.clearOldestOverLimitStandard(p0, p1);
        }
        catch (Throwable e) {
            NotificationLimitManager.clearOldestOverLimitFallback(p0, p1);
        }
    }

    static void clearOldestOverLimitFallback(android.content.Context p0, int p1) {
        OneSignalDbHelper v1 = OneSignalDbHelper.getInstance(p0);
        try {
            new String[][1][0] = "android_notification_id";
            StringBuilder v4 = OneSignalDbHelper.recentUninteractedWithNotificationsWhere();
            String v4 = v4.toString();
            StringBuilder v9 = new StringBuilder();
            String v11 = NotificationLimitManager.getMaxNumberOfNotificationsString();
            v9.append(v11);
            v9.append(p1);
            String v9 = v9.toString();
            Cursor p0 = v1.query("notification", new String[][1], v4, 0, 0, 0, "_id", v9);
            int v1 = p0.getCount();
            int v2 = NotificationLimitManager.getMaxNumberOfNotificationsInt();
        }
        if (((v1 - v2) + p1) < 1) {
            boolean p1 = p0.isClosed();
            if (p1 == 0) {
                p0.close();
            }
            return;
        }
        try {
            boolean p1 = p0.moveToNext();
            if (p1 != 0) {
                int p1 = p0.getColumnIndex("android_notification_id");
                int p1 = p0.getInt(p1);
                OneSignal.removeNotification(p1);
            }
            if ((((v1 - v2) + p1) + -1) > 0) { /* -> :cond_49 */ }
        }
        boolean p1 = p0.isClosed();
        if (p1 == 0) {
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error clearing oldest notifications over limit! ", e);
                    }
                    if (p0 != 0) {
                        boolean p1 = p0.isClosed();
                        if (p1 == 0) {
                            p0.close();
                        }
                    }
                    return;
                    catch (Throwable e) {
                        if (p0 != 0) {
                            boolean v0 = p0.isClosed();
                            if (v0 == 0) {
                                p0.close();
                            }
                        }
                        throw e;
                    }
                }
            }
        }
    }

    static void clearOldestOverLimitStandard(android.content.Context p0, int p1) {
        StatusBarNotification[] p0 = OneSignalNotificationManager.getActiveNotifications(p0);
        int v1 = NotificationLimitManager.getMaxNumberOfNotificationsInt();
        if (((p0.length - v1) + p1) < 1) {
            return;
        }
        TreeMap p1 = new TreeMap();
        if (0 < p0.length) {
            boolean v4 = NotificationLimitManager.isGroupSummary(p0[0]);
            if (v4 != 0) {
            } else {
                Notification v4 = p0[0].getNotification();
                Long v4 = Long.valueOf(v4.when, v5);
                int v3 = p0[0].getId();
                Integer v3 = Integer.valueOf(v3);
                p1.put(v4, v3);
            }
            // loop back -> :goto_16
        }
        Set p0 = p1.entrySet();
        Iterator p0 = p0.iterator();
        boolean p1 = p0.hasNext();
        if (p1 != 0) {
            Object p1 = p0.next();
            Object p1 = ((Map$Entry) p1).getValue();
            int p1 = ((Integer) p1).intValue();
            OneSignal.removeNotification(p1);
            if ((((p0.length - v1) + p1) + -1) > 0) { /* -> :cond_41 */ }
        }
    }

    private static int getMaxNumberOfNotificationsInt() {
        return 49;
    }

    private static String getMaxNumberOfNotificationsString() {
        return NotificationLimitManager.MAX_NUMBER_OF_NOTIFICATIONS_STR;
    }

    static boolean isGroupSummary(android.service.notification.StatusBarNotification p0) {
        Notification p0 = p0.getNotification();
        if ((p0.flags & 512) != 0) {
        } else {
        }
        return 0;
    }

}