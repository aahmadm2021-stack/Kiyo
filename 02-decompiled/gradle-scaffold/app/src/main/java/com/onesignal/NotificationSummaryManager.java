package com.onesignal;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.database.Cursor;
import org.json.JSONObject;

// Source file: SourceFile
class NotificationSummaryManager {
    NotificationSummaryManager() {
        super();
    }

    static void clearNotificationOnSummaryClick(android.content.Context p0, com.onesignal.OneSignalDbHelper p1, String p2) {
        Integer v0 = NotificationSummaryManager.getSummaryNotificationId(p1, p2);
        String v1 = OneSignalNotificationManager.getGrouplessSummaryKey();
        boolean v1 = p2.equals(v1);
        NotificationManager p0 = OneSignalNotificationManager.getNotificationManager(p0);
        Integer p1 = OneSignalNotificationManager.getMostRecentNotifIdFromGroup(p1, p2, v1);
        if (p1 != 0) {
            boolean p2 = OneSignal.getClearGroupSummaryClick();
            if (p2 != 0) {
                if (v1 != 0) {
                    int p1 = OneSignalNotificationManager.getGrouplessSummaryId();
                    Integer v0 = Integer.valueOf(p1);
                }
                if (v0 != 0) {
                    int p1 = v0.intValue();
                    p0.cancel(p1);
                    int p0 = p1.intValue();
                    OneSignal.removeNotification(p0);
                }
            }
        }
    }

    static Integer getSummaryNotificationId(com.onesignal.OneSignalDb p0, String p1) {
        String[] v5 = new String[]{p1};
        try {
            new String[][1][0] = "android_notification_id";
            Cursor p0 = p0.query("notification", new String[][1], "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 1", v5, 0, 0, 0);
        }
        try {
            boolean v1 = p0.moveToFirst();
            if (v1 == 0) {
                p0.close();
            }
            boolean p1 = p0.isClosed();
            if (p1 == 0) {
                p0.close();
            }
            return 0;
        }
        try {
            int v0 = p0.getColumnIndex("android_notification_id");
            int v0 = p0.getInt(v0);
            Integer v9 = Integer.valueOf(v0);
            p0.close();
        }
        boolean p1 = p0.isClosed();
        if (p1 == 0) {
            p0.close();
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                        try {
                            StringBuilder v2 = new StringBuilder();
                            v2.append("Error getting android notification id for summary notification group: ");
                            v2.append(p1);
                            String p1 = v2.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p1, e);
                        }
                        if (p0 != 0) {
                            boolean p1 = p0.isClosed();
                            if (p1 == 0) {
                                p0.close();
                            }
                        }
                        return p0;
                        catch (Throwable e) {
                            if (p0 != 0) {
                                boolean p1 = p0.isClosed();
                                if (p1 == 0) {
                                p0.close();
                                }
                            }
                            throw e;
                        }
                    }
                }
            }
        }
    }

    private static android.database.Cursor internalUpdateSummaryNotificationAfterChildRemoved(android.content.Context p0, com.onesignal.OneSignalDb p1, String p2, boolean p3) {
        String[] v2 = new String[]{"android_notification_id", "created_time", "full_data"};
        String[] v4 = new String[]{p2};
        Cursor v0 = p1.query("notification", v2, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", v4, 0, 0, "_id DESC");
        int v1 = v0.getCount();
        if (v1 == 0) {
            v0.close();
            Integer p2 = NotificationSummaryManager.getSummaryNotificationId(p1, p2);
            if (p2 == 0) {
                return v0;
            }
            NotificationManager p0 = OneSignalNotificationManager.getNotificationManager(p0);
            int v1 = p2.intValue();
            p0.cancel(v1);
            ContentValues p0 = new ContentValues();
            if (p3 != 0) {
            } else {
            }
            Integer v1 = Integer.valueOf(1);
            p0.put("opened", v1);
            StringBuilder p3 = new StringBuilder();
            p3.append("android_notification_id = ");
            p3.append(p2);
            String p2 = p3.toString();
            p1.update("notification", p0, p2, 0);
            return v0;
        }
        if ("notification" == 1) {
            v0.close();
            Integer p1 = NotificationSummaryManager.getSummaryNotificationId(p1, p2);
            if (p1 == 0) {
                return v0;
            }
            NotificationSummaryManager.restoreSummary(p0, p2);
            return v0;
        }
        try {
            v0.moveToFirst();
            int p3 = v0.getColumnIndex("created_time");
            long v3 = v0.getLong(p3);
            Long p3 = Long.valueOf(v3, v4);
            int v1 = v0.getColumnIndex("full_data");
            String v1 = v0.getString(v1);
            v0.close();
            Integer p1 = NotificationSummaryManager.getSummaryNotificationId(p1, p2);
            if (p1 == 0) {
                return v0;
            }
            OSNotificationGenerationJob p1 = new OSNotificationGenerationJob(p0);
            p1.setRestoring(1);
            p1.setShownTimeStamp(p3);
            JSONObject p0 = new JSONObject(v1);
            p1.setJsonPayload(p0);
            GenerateNotification.updateSummaryNotification(p1);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    private static void restoreSummary(android.content.Context p0, String p1) {
        OneSignalDbHelper v0 = OneSignalDbHelper.getInstance(p0);
        String[] v4 = new String[]{p1};
        try {
            Cursor p1 = v0.query("notification", OSNotificationRestoreWorkManager.COLUMNS_FOR_RESTORE, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", v4, 0, 0, 0);
            OSNotificationRestoreWorkManager.showNotificationsFromCursor(p0, p1, 0);
        }
        if (p1 != 0) {
            boolean p0 = p1.isClosed();
            if (p0 == 0) {
                catch (Throwable e) {
                    try {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error restoring notification records! ", e);
                    }
                    if (p1 != 0) {
                        boolean p0 = p1.isClosed();
                        if (p0 == 0) {
                            p1.close();
                        }
                    }
                    return;
                    catch (Throwable e) {
                        if (p1 != 0) {
                            boolean v0 = p1.isClosed();
                            if (v0 == 0) {
                                p1.close();
                            }
                        }
                        throw e;
                    }
                }
            }
        }
    }

    static void updatePossibleDependentSummaryOnDismiss(android.content.Context p0, com.onesignal.OneSignalDb p1, int p2) {
        String[] v2 = new String[]{"group_id"};
        StringBuilder v0 = new StringBuilder();
        v0.append("android_notification_id = ");
        v0.append(p2);
        String v3 = v0.toString();
        Cursor p2 = p1.query("notification", v2, v3, 0, 0, 0, 0);
        boolean v0 = p2.moveToFirst();
        if (v0 != 0) {
            int v0 = p2.getColumnIndex("group_id");
            String v0 = p2.getString(v0);
            p2.close();
            if (v0 != 0) {
                NotificationSummaryManager.updateSummaryNotificationAfterChildRemoved(p0, p1, v0, 1);
                1.close();
            }
        }
    }

    static void updateSummaryNotificationAfterChildRemoved(android.content.Context p0, com.onesignal.OneSignalDb p1, String p2, boolean p3) {
        try {
            Cursor p0 = NotificationSummaryManager.internalUpdateSummaryNotificationAfterChildRemoved(p0, p1, p2, p3);
        }
        if (p0 != 0) {
            boolean p1 = p0.isClosed();
            if (p1 == 0) {
                p0.close();
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Error running updateSummaryNotificationAfterChildRemoved!", e);
                }
            }
        }
    }

}