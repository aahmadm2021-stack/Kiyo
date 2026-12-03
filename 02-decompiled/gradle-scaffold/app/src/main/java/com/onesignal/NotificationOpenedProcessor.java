package com.onesignal;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.core.app.k0;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class NotificationOpenedProcessor {
    private static final String TAG;

    static {
        return;
    }

    NotificationOpenedProcessor() {
        super();
    }

    private static void addChildNotifications(org.json.JSONArray p0, String p1, com.onesignal.OneSignalDbHelper p2) {
        String[] v3 = new String[]{"full_data"};
        String[] v5 = new String[]{p1};
        Cursor p2 = p2.query("notification", v3, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", v5, 0, 0, 0);
        int v1 = p2.getCount();
        if (v1 > 1) {
            p2.moveToFirst();
            try {
                int v1 = p2.getColumnIndex("full_data");
                String v1 = p2.getString(v1);
                JSONObject v2 = new JSONObject(v1);
                p0.put(v2);
            }
            catch (JSONException e) {
                StringBuilder v2 = new StringBuilder();
                v2.append("Could not parse JSON of sub notification in group: ");
                v2.append(p1);
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v2);
                boolean v1 = p2.moveToNext();
                if (v1 != 0) { /* -> :cond_20 */ }
                p2.close();
            }
        }
    }

    private static void clearStatusBarNotifications(android.content.Context p0, com.onesignal.OneSignalDbHelper p1, String p2) {
        if (p2 != 0) {
            NotificationSummaryManager.clearNotificationOnSummaryClick(p0, p1, p2);
        } else {
            Integer p1 = OneSignalNotificationManager.getGrouplessNotifsCount(p0);
            int p1 = p1.intValue();
            if (p1 < 1) {
                int p1 = OneSignalNotificationManager.getGrouplessSummaryId();
                NotificationManager p0 = OneSignalNotificationManager.getNotificationManager(p0);
                p0.cancel(p1);
            }
        }
    }

    private static void handleDismissFromActionButtonPress(android.content.Context p0, android.content.Intent p1) {
        boolean v0 = p1.getBooleanExtra("action_button", 0);
        if (v0 != 0) {
            k0 v0 = k0.d(p0);
            int p1 = p1.getIntExtra("androidNotificationId", 0);
            v0.b(p1);
            if (Build$VERSION.SDK_INT < 31) {
                Intent p1 = new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                p0.sendBroadcast(p1);
            }
        }
    }

    private static boolean isOneSignalIntent(android.content.Intent p0) {
        boolean v0 = p0.hasExtra("onesignalData");
        if (v0 == 0) {
            boolean v0 = p0.hasExtra("summary");
            if (v0 == 0) {
                boolean p0 = p0.hasExtra("androidNotificationId");
                if (p0 != 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    private static void markNotificationsConsumed(android.content.Context p0, android.content.Intent p1, com.onesignal.OneSignalDbHelper p2, boolean p3) {
        String v0 = p1.getStringExtra("summary");
        if (v0 != 0) {
            String v2 = OneSignalNotificationManager.getGrouplessSummaryKey();
            boolean v2 = v0.equals(v2);
            if (v2 != 0) {
            } else {
                String[] v1 = new String[]{v0};
            }
            if (p3 == 0) {
                boolean p3 = OneSignal.getClearGroupSummaryClick();
                if (p3 == 0) {
                    Integer p3 = OneSignalNotificationManager.getMostRecentNotifIdFromGroup(p2, v0, v2);
                    String p3 = String.valueOf(p3);
                    StringBuilder v1 = new StringBuilder();
                    v1.append("group_id = ?");
                    v1.append(" AND android_notification_id = ?");
                    String v3 = v1.toString();
                    if (v2 != 0) {
                        String[] p3 = new String[]{p3};
                    } else {
                        String[] p3 = new String[]{v0, p3};
                    }
                    StringBuilder p3 = new StringBuilder();
                    p3.append("android_notification_id = ");
                    int v2 = p1.getIntExtra("androidNotificationId", 0);
                    p3.append(v2);
                    String v3 = p3.toString();
                }
            }
            NotificationOpenedProcessor.clearStatusBarNotifications(p0, p2, v0);
            ContentValues p1 = NotificationOpenedProcessor.newContentValuesWithConsumed(p1);
            p2.update("notification", p1, v3, p3);
            BadgeCountUpdater.update(p2, p0);
        }
    }

    private static android.content.ContentValues newContentValuesWithConsumed(android.content.Intent p0) {
        ContentValues v0 = new ContentValues();
        boolean p0 = p0.getBooleanExtra("dismissed", 0);
        Integer v1 = Integer.valueOf(1);
        if (p0 != 0) {
            v0.put("dismissed", v1);
        } else {
            v0.put("opened", v1);
        }
        return v0;
    }

    static void processFromContext(android.content.Context p0, android.content.Intent p1) {
        boolean v0 = NotificationOpenedProcessor.isOneSignalIntent(p1);
        if (v0 == 0) {
            return;
        }
        if (p0 != 0) {
            Context v0 = p0.getApplicationContext();
            OneSignal.initWithContext(v0);
        }
        NotificationOpenedProcessor.handleDismissFromActionButtonPress(p0, p1);
        NotificationOpenedProcessor.processIntent(p0, p1);
    }

    static void processIntent(android.content.Context p0, android.content.Intent p1) {
        OneSignalDbHelper v0 = OneSignalDbHelper.getInstance(p0);
        String v1 = p1.getStringExtra("summary");
        boolean v2 = p1.getBooleanExtra("dismissed", 0);
        if (v2 == 0) {
            OSNotificationIntentExtras v3 = NotificationOpenedProcessor.processToOpenIntent(p0, p1, v0, v1);
            if (v3 == 0) {
                return;
            }
            NotificationOpenedProcessor.markNotificationsConsumed(p0, p1, v0, v2);
            if (v1 == 0) {
                String v1 = p1.getStringExtra("grp");
                if (v1 != 0) {
                    NotificationSummaryManager.updateSummaryNotificationAfterChildRemoved(p0, v0, v1, v2);
                }
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("processIntent from context: ");
            v1.append(p0);
            v1.append(" and intent: ");
            v1.append(p1);
            String v1 = v1.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
            Bundle v1 = p1.getExtras();
            if (v1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("processIntent intent extras: ");
                Bundle p1 = p1.getExtras();
                String p1 = p1.toString();
                v1.append(p1);
                String p1 = v1.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, p1);
            }
            if (v2 == 0) {
                if ((p0 instanceof Activity) == 0) {
                    StringBuilder v0 = new StringBuilder();
                    v0.append("NotificationOpenedProcessor processIntent from an non Activity context: ");
                    v0.append(p0);
                    String p0 = v0.toString();
                    OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p0);
                } else {
                    JSONArray p1 = 0.getDataArray();
                    JSONObject v0 = 0.getJsonData();
                    String v0 = OSNotificationFormatHelper.getOSNotificationIdFromJson(v0);
                    OneSignal.handleNotificationOpen(((Activity) p0), p1, v0);
                }
            }
        }
    }

    static com.onesignal.OSNotificationIntentExtras processToOpenIntent(android.content.Context p0, android.content.Intent p1, com.onesignal.OneSignalDbHelper p2, String p3) {
        try {
            String v4 = p1.getStringExtra("onesignalData");
            JSONObject v3 = new JSONObject(v4);
        }
        try {
            if ((p0 instanceof Activity) == 0) {
                StringBuilder v5 = new StringBuilder();
                v5.append("NotificationOpenedProcessor processIntent from an non Activity context: ");
                v5.append(p0);
                String p0 = v5.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p0);
            } else {
                boolean p0 = OSInAppMessagePreviewHandler.notificationOpened(((Activity) p0), v3);
                if (p0 != 0) {
                    return 0;
                }
            }
            int p0 = p1.getIntExtra("androidNotificationId", 0);
            v3.put("androidNotificationId", p0);
            String p0 = v3.toString();
            p1.putExtra("onesignalData", p0);
            String p1 = p1.getStringExtra("onesignalData");
            JSONObject p0 = new JSONObject(p1);
            JSONArray v2 = NotificationBundleProcessor.newJsonArray(p0);
        }
        catch (JSONException e) {
            catch (JSONException e) {
                e.printStackTrace();
                if (p3 != 0) {
                    NotificationOpenedProcessor.addChildNotifications(v2, p3, p2);
                }
                OSNotificationIntentExtras p0 = new OSNotificationIntentExtras(v2, v2);
                return p0;
            }
        }
    }

}