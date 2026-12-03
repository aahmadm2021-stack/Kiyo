package com.onesignal;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.RemoteViews;
import androidx.core.app.k0;
import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class GenerateNotification {
    public static final String BUNDLE_KEY_ACTION_ID;
    public static final String BUNDLE_KEY_ANDROID_NOTIFICATION_ID;
    public static final String BUNDLE_KEY_ONESIGNAL_DATA;
    public static final String OS_SHOW_NOTIFICATION_THREAD;
    private static android.content.res.Resources contextResources;
    private static android.content.Context currentContext;
    private static Integer groupAlertBehavior;
    private static Class notificationDismissedClass;
    private static Class notificationOpenedClass;
    private static String packageName;

    static {
        GenerateNotification.notificationOpenedClass = NotificationOpenedReceiver.class;
        GenerateNotification.notificationDismissedClass = NotificationDismissReceiver.class;
    }

    GenerateNotification() {
        super();
    }

    // Signature: (Landroid/content/Context;Lorg/json/JSONObject;Ljava/util/List<Ljava/lang/String;>;Ljava/util/List<Ljava/lang/String;>;)V
    private static void addAlertButtons(android.content.Context p0, org.json.JSONObject p1, java.util.List p2, java.util.List p3) {
        try {
            GenerateNotification.addCustomAlertButtons(p1, p2, p3);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to parse JSON for custom buttons for alert dialog.", e);
            int p1 = p2.size();
            if (p1 != 0) {
                int p1 = p2.size();
                if (p1 < 3) {
                    String p0 = OSUtils.getResourceString(p0, "onesignal_in_app_alert_ok_button_text", "Ok");
                    p2.add(p0);
                    p3.add("__DEFAULT__");
                }
            }
        }
    }

    private static void addBackgroundImage(org.json.JSONObject p0, androidx.core.app.n$e p1) {
        if (Build$VERSION.SDK_INT >= 31) {
            StringBuilder p1 = new StringBuilder();
            p1.append("Cannot use background images in notifications for device on version: ");
            p1.append(Build$VERSION.SDK_INT);
            String p1 = p1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p1);
            return;
        }
        String v0 = OneSignal$LOG_LEVEL.VERBOSE.optString("bg_img", 0);
        if (v0 != 0) {
            JSONObject v2 = new JSONObject(v0);
            String v0 = v2.optString("img", 0);
            Bitmap v0 = GenerateNotification.getBitmap(v0);
        } else {
        }
        if (0 == 0) {
            Bitmap v0 = GenerateNotification.getBitmapFromAssetsOrResourceName("onesignal_bgimage_default_image");
        }
        if (v0 != 0) {
            String v3 = GenerateNotification.currentContext.getPackageName();
            RemoteViews v9 = new RemoteViews(v3, R$layout.onesignal_bgimage_notif_layout);
            CharSequence v4 = GenerateNotification.getTitle(OneSignal$LOG_LEVEL.VERBOSE);
            v9.setTextViewText(R$id.os_bgimage_notif_title, v4);
            String p0 = OneSignal$LOG_LEVEL.VERBOSE.optString("alert");
            v9.setTextViewText(R$id.os_bgimage_notif_body, p0);
            GenerateNotification.setTextColor(v9, 0, R$id.os_bgimage_notif_title, "tc", "onesignal_bgimage_notif_title_color");
            GenerateNotification.setTextColor(v9, 0, R$id.os_bgimage_notif_body, "bc", "onesignal_bgimage_notif_body_color");
            if (0 != 0) {
                boolean v3 = 0.has("img_align");
                if (v3 != 0) {
                    String p0 = 0.getString("img_align");
                } else {
                    int p0 = GenerateNotification.contextResources.getIdentifier("onesignal_bgimage_notif_image_align", "string", GenerateNotification.packageName);
                    if (p0 != 0) {
                        String p0 = GenerateNotification.contextResources.getString(p0);
                    } else {
                    }
                }
                boolean p0 = "right".equals(0);
                if (p0 != 0) {
                    v9.setViewPadding(R$id.os_bgimage_notif_bgimage_align_layout, -5000, 0, 0, 0);
                    v9.setImageViewBitmap(R$id.os_bgimage_notif_bgimage_right_aligned, v0);
                    v9.setViewVisibility(R$id.os_bgimage_notif_bgimage_right_aligned, 0);
                    v9.setViewVisibility(R$id.os_bgimage_notif_bgimage, 2);
                } else {
                    v9.setImageViewBitmap(R$id.os_bgimage_notif_bgimage, 2);
                }
                p1.j(v9);
                p1.D(0);
            }
        }
    }

    // Signature: (Lorg/json/JSONObject;Ljava/util/List<Ljava/lang/String;>;Ljava/util/List<Ljava/lang/String;>;)V
    private static void addCustomAlertButtons(org.json.JSONObject p0, java.util.List p1, java.util.List p2) {
        String p0 = p0.optString("custom");
        JSONObject v0 = new JSONObject(p0);
        boolean v1 = v0.has("a");
        if (v1 == 0) {
            return;
        }
        JSONObject p0 = v0.getJSONObject("a");
        boolean v1 = p0.has("actionButtons");
        if (v1 == 0) {
            return;
        }
        JSONArray p0 = p0.optJSONArray("actionButtons");
        int v1 = p0.length();
        if (0 < v1) {
            JSONObject v1 = p0.getJSONObject(0);
            String v2 = v1.optString("text");
            p1.add(v2);
            String v1 = v1.optString("id");
            p2.add(v1);
            // loop back -> :goto_26
        }
    }

    private static void addNotificationActionButtons(org.json.JSONObject p0, com.onesignal.IntentGeneratorForAttachingToNotifications p1, androidx.core.app.n$e p2, int p3, String p4) {
        try {
            String v5 = p0.optString("custom");
            JSONObject v4 = new JSONObject(v5);
            boolean v5 = v4.has("a");
            if (v5 == 0) {
                return;
            }
            JSONObject v2 = v4.getJSONObject("a");
            boolean v4 = v2.has("actionButtons");
            if (v4 == 0) {
                return;
            }
            JSONArray v1 = v2.getJSONArray("actionButtons");
            int v5 = v1.length();
            if (0 < v5) {
                JSONObject v5 = v1.optJSONObject(0);
                String v7 = p0.toString();
                JSONObject v6 = new JSONObject(v7);
                Intent v7 = p1.getNewBaseIntent(p3);
                StringBuilder v8 = new StringBuilder();
                v8.append("");
                v8.append(0);
                String v8 = v8.toString();
                v7.setAction(v8);
                v7.putExtra("action_button", 1);
                String v9 = v5.optString("id");
                v6.put("actionId", v9);
                String v6 = v6.toString();
                v7.putExtra("onesignalData", v6);
                if (p4 != 0) {
                    v7.putExtra("summary", p4);
                } else {
                    boolean v6 = p0.has("grp");
                    if (v6 != 0) {
                        String v6 = p0.optString("grp");
                        v7.putExtra("grp", v6);
                    }
                }
                PendingIntent v6 = p1.getNewActionPendingIntent(p3, v7);
                boolean v7 = v5.has("icon");
                if (v7 != 0) {
                    String v7 = v5.optString("icon");
                    int v7 = GenerateNotification.getResourceIcon(v7);
                } else {
                }
                String v5 = v5.optString("text");
                p2.a(0, v5, v6);
            }
            // loop back -> :goto_2b
            catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    private static void addXiaomiSettings(com.onesignal.GenerateNotification$OneSignalNotificationBuilder p0, android.app.Notification p1) {
        if (p0.hasLargeIcon == 0) {
            return;
        }
        try {
            Class p0 = Class.forName("android.app.MiuiNotification");
            Object p0 = p0.newInstance();
            Class v0 = p0.getClass();
            Field v0 = v0.getDeclaredField("customizedIcon");
            v0.setAccessible(1);
            v0.set(p0, Boolean.TRUE);
            Class v0 = p1.getClass();
            Field v0 = v0.getField("extraNotification");
            v0.setAccessible(1);
            v0.set(p1, p0);
        }
        catch (Throwable e) {
        }
    }

    private static void applyNotificationExtender(com.onesignal.OSNotificationGenerationJob p0, androidx.core.app.n$e p1) {
        boolean v1 = p0.hasExtender();
        if (v1 == 0) {
            return;
        }
        try {
            Field v1 = n$e.class.getDeclaredField("R");
            v1.setAccessible(1);
            Object v3 = v1.get(p1);
            Integer v4 = Integer.valueOf(((Notification) v3).flags);
            p0.setOrgFlags(v4);
            p0.setOrgSound(((Notification) v3).sound);
            OSNotification v3 = p0.getNotification();
            v3.getNotificationExtender();
            p1.c(0);
            Object v1 = v1.get(p1);
            Field v3 = n$e.class.getDeclaredField("f");
            v3.setAccessible(1);
            Object v3 = v3.get(p1);
            Field v0 = n$e.class.getDeclaredField("e");
            v0.setAccessible(1);
            Object p1 = v0.get(p1);
            p0.setOverriddenBodyFromExtender(((CharSequence) v3));
            p0.setOverriddenTitleFromExtender(((CharSequence) p1));
            boolean p1 = p0.isRestoring();
            if (p1 == 0) {
                Integer p1 = Integer.valueOf(((Notification) v1).flags);
                p0.setOverriddenFlags(p1);
                p0.setOverriddenSound(((Notification) v1).sound);
            }
            catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    private static int convertOSToAndroidPriority(int p0) {
        if (p0 > 9) {
            return 2;
        }
        if (p0 > 7) {
            return 1;
        }
        if (1 > 4) {
            return 0;
        }
        if (0 > 2) {
            return -1;
        }
        return -2;
    }

    private static android.content.Intent createBaseSummaryIntent(int p0, com.onesignal.IntentGeneratorForAttachingToNotifications p1, org.json.JSONObject p2, String p3) {
        Intent p0 = p1.getNewBaseIntent(p0);
        String p2 = p2.toString();
        Intent p0 = p0.putExtra("onesignalData", p2);
        Intent p0 = p0.putExtra("summary", p3);
        return p0;
    }

    private static void createGenericPendingIntentsForGroup(androidx.core.app.n$e p0, com.onesignal.IntentGeneratorForAttachingToNotifications p1, org.json.JSONObject p2, String p3, int p4) {
        SecureRandom v0 = new SecureRandom();
        int v1 = v0.nextInt();
        Intent v2 = p1.getNewBaseIntent(p4);
        String p2 = p2.toString();
        Intent p2 = v2.putExtra("onesignalData", p2);
        Intent p2 = p2.putExtra("grp", p3);
        PendingIntent p1 = p1.getNewActionPendingIntent(v1, p2);
        p0.k(p1);
        int p1 = v0.nextInt();
        Intent p2 = GenerateNotification.getNewBaseDismissIntent(p4);
        Intent p2 = p2.putExtra("grp", p3);
        PendingIntent p1 = GenerateNotification.getNewDismissActionPendingIntent(p1, p2);
        p0.o(p1);
        p0.q(p3);
        try {
            int p1 = GenerateNotification.groupAlertBehavior.intValue();
            p0.r(p1);
        }
        catch (Throwable e) {
        }
    }

    private static android.app.Notification createGenericPendingIntentsForNotif(androidx.core.app.n$e p0, com.onesignal.IntentGeneratorForAttachingToNotifications p1, org.json.JSONObject p2, int p3) {
        SecureRandom v0 = new SecureRandom();
        int v1 = v0.nextInt();
        Intent v2 = p1.getNewBaseIntent(p3);
        String p2 = p2.toString();
        Intent p2 = v2.putExtra("onesignalData", p2);
        PendingIntent p1 = p1.getNewActionPendingIntent(v1, p2);
        p0.k(p1);
        int p1 = v0.nextInt();
        Intent p2 = GenerateNotification.getNewBaseDismissIntent(p3);
        PendingIntent p1 = GenerateNotification.getNewDismissActionPendingIntent(p1, p2);
        p0.o(p1);
        Notification p0 = p0.b();
        return p0;
    }

    private static void createGrouplessSummaryNotification(com.onesignal.OSNotificationGenerationJob p0, com.onesignal.IntentGeneratorForAttachingToNotifications p1, int p2) {
        JSONObject v0 = p0.getJsonPayload();
        SecureRandom v1 = new SecureRandom();
        String v2 = OneSignalNotificationManager.getGrouplessSummaryKey();
        StringBuilder v3 = new StringBuilder();
        v3.append(p2);
        v3.append(" new messages");
        String v3 = v3.toString();
        int v4 = OneSignalNotificationManager.getGrouplessSummaryId();
        OneSignalDbHelper v5 = OneSignalDbHelper.getInstance(GenerateNotification.currentContext);
        GenerateNotification.createSummaryIdDatabaseEntry(v5, v2, v4);
        int v5 = v1.nextInt();
        Intent v0 = GenerateNotification.createBaseSummaryIntent(v4, p1, v0, v2);
        PendingIntent p1 = p1.getNewActionPendingIntent(v5, v0);
        int v0 = v1.nextInt();
        Intent v5 = GenerateNotification.getNewBaseDismissIntent(0);
        Intent v5 = v5.putExtra("summary", v2);
        PendingIntent v0 = GenerateNotification.getNewDismissActionPendingIntent(v0, v5);
        GenerateNotification$OneSignalNotificationBuilder v5 = GenerateNotification.getBaseOneSignalNotificationBuilder(p0);
        Uri v6 = p0.getOverriddenSound();
        if (v6 != 0) {
            Uri v6 = p0.getOverriddenSound();
            v5.compatBuilder.C(v6);
        }
        Integer v6 = p0.getOverriddenFlags();
        if (v6 != 0) {
            Integer p0 = p0.getOverriddenFlags();
            int p0 = p0.intValue();
            v5.compatBuilder.n(p0);
        }
        n$e p0 = v5.compatBuilder.k(p1);
        n$e p0 = p0.o(v0);
        PackageManager p1 = GenerateNotification.currentContext.getPackageManager();
        ApplicationInfo v0 = GenerateNotification.currentContext.getApplicationInfo();
        CharSequence p1 = p1.getApplicationLabel(v0);
        n$e p0 = p0.m(p1);
        n$e p0 = p0.l(v3);
        n$e p0 = p0.w(p2);
        int p1 = GenerateNotification.getDefaultSmallIconId();
        n$e p0 = p0.B(p1);
        Bitmap p1 = GenerateNotification.getDefaultLargeIcon();
        n$e p0 = p0.t(p1);
        n$e p0 = p0.y(1);
        n$e p0 = p0.g(0);
        n$e p0 = p0.q(v2);
        p0.s(1);
        try {
            int p0 = GenerateNotification.groupAlertBehavior.intValue();
            v5.compatBuilder.r(p0);
        }
        catch (Throwable e) {
            n$g p0 = new n$g();
            p0.i(v3);
            v5.compatBuilder.D(p0);
            Notification p0 = v5.compatBuilder.b();
            k0 p1 = k0.d(GenerateNotification.currentContext);
            p1.f(v4, p0);
        }
    }

    private static android.app.Notification createSingleNotificationBeforeSummaryBuilder(com.onesignal.OSNotificationGenerationJob p0, androidx.core.app.n$e p1) {
        if (Build$VERSION.SDK_INT < 24) {
            boolean v0 = p0.isRestoring();
            if (v0 == 0) {
            } else {
            }
            if (0 != 0) {
                Uri v1 = p0.getOverriddenSound();
                if (v1 != 0) {
                    Uri v1 = p0.getOverriddenSound();
                    Uri v2 = p0.getOrgSound();
                    boolean v1 = v1.equals(v2);
                    if (v1 == 0) {
                        p1.C(0);
                    }
                }
            }
            Notification v1 = p1.b();
            if (0 != 0) {
                Uri p0 = p0.getOverriddenSound();
                p1.C(p0);
            }
            return v1;
        }
    }

    private static void createSummaryIdDatabaseEntry(com.onesignal.OneSignalDbHelper p0, String p1, int p2) {
        ContentValues v0 = new ContentValues();
        Integer p2 = Integer.valueOf(p2);
        v0.put("android_notification_id", p2);
        v0.put("group_id", p1);
        Integer p1 = Integer.valueOf(1);
        v0.put("is_summary", p1);
        p0.insertOrThrow("notification", 0, v0);
    }

    private static void createSummaryNotification(com.onesignal.OSNotificationGenerationJob p0, com.onesignal.GenerateNotification$OneSignalNotificationBuilder p1) {
        boolean v6 = p0.isRestoring();
        JSONObject v7 = p0.getJsonPayload();
        IntentGeneratorForAttachingToNotifications v8 = new IntentGeneratorForAttachingToNotifications(GenerateNotification.currentContext);
        String v9 = v7.optString("grp", 0);
        SecureRandom v11 = new SecureRandom();
        int v12 = v11.nextInt();
        Intent v14 = GenerateNotification.getNewBaseDismissIntent(0);
        Intent v14 = v14.putExtra("summary", v9);
        PendingIntent v12 = GenerateNotification.getNewDismissActionPendingIntent(v12, v14);
        OneSignalDbHelper v14 = OneSignalDbHelper.getInstance(GenerateNotification.currentContext);
        try {
            new String[][5][0] = "android_notification_id";
        }
        try {
            new String[][5][1] = "full_data";
            new String[][5][2] = "is_summary";
            new String[][5][3] = "title";
            new String[][5][4] = "message";
            String[] v19 = new String[]{v9};
        }
        if (v6 == 0) {
            try {
                StringBuilder v10 = new StringBuilder();
                v10.append("group_id = ? AND dismissed = 0 AND opened = 0");
                v10.append(" AND android_notification_id <> ");
                Integer v13 = p0.getAndroidId();
                v10.append(v13);
                String v10 = v10.toString();
            }
            catch (Throwable e) {
                try {
                    Cursor v10 = v14.query("notification", new String[][5], v13, v19, 0, 0, "_id DESC");
                }
                try {
                    boolean v13 = v10.moveToFirst();
                }
                if (v13 != 0) {
                    try {
                        ArrayList v13 = new ArrayList();
                        int v1 = v10.getColumnIndex("is_summary");
                        int v1 = v10.getInt(v1);
                        if (v1 == 1) {
                            int v1 = v10.getColumnIndex("android_notification_id");
                            int v1 = v10.getInt(v1);
                            Integer v18 = Integer.valueOf(v1);
                        } else {
                            int v1 = v10.getColumnIndex("title");
                            String v1 = v10.getString(v1);
                            if (v1 == 0) {
                            } else {
                                StringBuilder v3 = new StringBuilder();
                                v3.append("");
                                v3.append(" ");
                                String v1 = v3.toString();
                            }
                            int v3 = v10.getColumnIndex(0);
                            String v3 = v10.getString(v3);
                            StringBuilder v2 = new StringBuilder();
                            v2.append(v1);
                            v2.append(v3);
                            String v2 = v2.toString();
                            SpannableString v0 = new SpannableString(v2);
                            int v2 = v1.length();
                            if (v2 > 0) {
                                StyleSpan v2 = new StyleSpan(1);
                                int v1 = v1.length();
                                v0.setSpan(v2, 0, v1, 0);
                            }
                            v13.add(v0);
                            if (0 != 0) { /* -> :cond_bf */ }
                            int v0 = v10.getColumnIndex("full_data");
                            String v17 = v10.getString(v0);
                            // loop back -> :goto_bf
                        }
                        boolean v1 = v10.moveToNext();
                    }
                    if (v1 == 0) {
                        if (v6 != 0) {
                            if (v0 != 0) {
                                try {
                                JSONObject v1 = new JSONObject(v0);
                                }
                                catch (JSONException e) {
                                try {
                                e.printStackTrace();
                                }
                                // loop back -> :goto_a2
                                boolean v0 = v10.isClosed();
                                if (v0 == 0) {
                                v10.close();
                                }
                                if (0 == 0) {
                                int v0 = v11.nextInt();
                                Integer v18 = Integer.valueOf(v0);
                                int v0 = v18.intValue();
                                GenerateNotification.createSummaryIdDatabaseEntry(v14, v9, v0);
                                }
                                int v0 = v11.nextInt();
                                int v2 = v18.intValue();
                                Intent v2 = GenerateNotification.createBaseSummaryIntent(v2, v8, v7, v9);
                                PendingIntent v0 = v8.getNewActionPendingIntent(v0, v2);
                                if (0 != 0) {
                                if (v6 == 0) { /* -> :cond_17c */ }
                                int v2 = 0.size();
                                if (v2 > 1) { /* -> :cond_184 */ }
                                if (v6 != 0) { /* -> :cond_2b3 */ }
                                int v2 = 0.size();
                                if (v2 <= 0) { /* -> :cond_2b3 */ }
                                int v2 = 0.size();
                                String v1 = v7.optString("grp_msg", 0);
                                if (v1 != 0) { /* -> :cond_1a6 */ }
                                StringBuilder v1 = new StringBuilder();
                                v1.append((v2 + (v6 ^ 1)));
                                v1.append(" new messages");
                                String v1 = v1.toString();
                                StringBuilder v3 = new StringBuilder();
                                v3.append("");
                                v3.append((v2 + (v6 ^ 1)));
                                String v3 = v3.toString();
                                String v1 = v1.replace("$[notif_count]", v3);
                                GenerateNotification$OneSignalNotificationBuilder v3 = GenerateNotification.getBaseOneSignalNotificationBuilder(p0);
                                if (v6 == 0) { /* -> :cond_1c7 */ }
                                GenerateNotification.removeNotifyOptions(v3.compatBuilder);
                                Uri v5 = p0.getOverriddenSound();
                                if (v5 == 0) { /* -> :cond_1d4 */ }
                                Uri v5 = p0.getOverriddenSound();
                                v3.compatBuilder.C(v5);
                                Integer v5 = p0.getOverriddenFlags();
                                if (v5 == 0) { /* -> :cond_1e5 */ }
                                Integer v5 = p0.getOverriddenFlags();
                                int v5 = v5.intValue();
                                v3.compatBuilder.n(v5);
                                n$e v0 = v3.compatBuilder.k(v0);
                                n$e v0 = v0.o(v12);
                                PackageManager v5 = GenerateNotification.currentContext.getPackageManager();
                                ApplicationInfo v8 = GenerateNotification.currentContext.getApplicationInfo();
                                CharSequence v5 = v5.getApplicationLabel(v8);
                                n$e v0 = v0.m(v5);
                                n$e v0 = v0.l(v1);
                                n$e v0 = v0.w((v2 + (v6 ^ 1)));
                                int v2 = GenerateNotification.getDefaultSmallIconId();
                                n$e v0 = v0.B(v2);
                                Bitmap v2 = GenerateNotification.getDefaultLargeIcon();
                                n$e v0 = v0.t(v2);
                                n$e v0 = v0.y(v6);
                                n$e v0 = v0.g(0);
                                n$e v0 = v0.q(v9);
                                v0.s(1);
                                try {
                                int v0 = GenerateNotification.groupAlertBehavior.intValue();
                                v3.compatBuilder.r(v0);
                                }
                                catch (Throwable e) {
                                if (v6 != 0) { /* -> :cond_238 */ }
                                v3.compatBuilder.E(v1);
                                n$g v0 = new n$g();
                                if (v6 != 0) { /* -> :cond_294 */ }
                                CharSequence v2 = p0.getTitle();
                                if (v2 == 0) { /* -> :cond_24e */ }
                                CharSequence v2 = p0.getTitle();
                                String v10 = v2.toString();
                                if (0 != 0) { /* -> :cond_252 */ }
                                StringBuilder v2 = new StringBuilder();
                                v2.append(0);
                                v2.append(" ");
                                String v7 = v2.toString();
                                CharSequence v2 = p0.getBody();
                                String v2 = v2.toString();
                                StringBuilder v5 = new StringBuilder();
                                v5.append(v7);
                                v5.append(v2);
                                String v2 = v5.toString();
                                SpannableString v4 = new SpannableString(v2);
                                int v2 = v7.length();
                                if (v2 <= 0) { /* -> :cond_291 */ }
                                StyleSpan v2 = new StyleSpan(1);
                                int v5 = v7.length();
                                v4.setSpan(v2, 0, v5, 0);
                                v0.h(v4);
                                Iterator v2 = 0.iterator();
                                boolean v4 = v2.hasNext();
                                if (v4 == 0) { /* -> :cond_2a8 */ }
                                Object v4 = v2.next();
                                v0.h(((SpannableString) v4));
                                // loop back -> :goto_298
                                v0.i(v1);
                                v3.compatBuilder.D(v0);
                                Notification v0 = v3.compatBuilder.b();
                                p1.compatBuilder.b.clear();
                                int v4 = v18.intValue();
                                GenerateNotification.addNotificationActionButtons(v1, v8, p1.compatBuilder, v4, v9);
                                n$e v0 = p1.compatBuilder.k(v0);
                                n$e v0 = v0.o(v12);
                                n$e v0 = v0.y(0);
                                n$e v0 = v0.g(0);
                                n$e v0 = v0.q(v9);
                                v0.s(1);
                                try {
                                int v0 = GenerateNotification.groupAlertBehavior.intValue();
                                p1.compatBuilder.r(v0);
                                }
                                catch (Throwable e) {
                                Notification v0 = p1.compatBuilder.b();
                                GenerateNotification.addXiaomiSettings(p1, v0);
                                k0 v1 = k0.d(GenerateNotification.currentContext);
                                int v2 = v18.intValue();
                                v1.f(v2, v0);
                                return;
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                if (0 == 0) { /* -> :cond_30d */ }
                                boolean v1 = 0.isClosed();
                                if (v1 != 0) { /* -> :cond_30d */ }
                                0.close();
                                throw e;
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static boolean displayIAMPreviewNotification(com.onesignal.OSNotificationGenerationJob p0) {
        Context v0 = p0.getContext();
        GenerateNotification.setStatics(v0);
        boolean p0 = GenerateNotification.showNotification(p0);
        return p0;
    }

    static boolean displayNotification(com.onesignal.OSNotificationGenerationJob p0) {
        Context v0 = p0.getContext();
        GenerateNotification.setStatics(v0);
        GenerateNotification.isRunningOnMainThreadCheck();
        GenerateNotification.initGroupAlertBehavior();
        boolean p0 = GenerateNotification.showNotification(p0);
        return p0;
    }

    static java.math.BigInteger getAccentColor(org.json.JSONObject p0) {
        try {
            boolean v3 = p0.has("bgac");
            if (v3 != 0) {
                String p0 = p0.optString("bgac", 0);
                BigInteger v3 = new BigInteger(p0, 16);
            }
            return v3;
        }
        catch (Throwable e) {
            try {
                String p0 = OSUtils.getResourceString(OneSignal.appContext, "onesignal_notification_accent_color", 0);
                if (p0 != 0) {
                    BigInteger v0 = new BigInteger(p0, 16);
                }
                return v0;
            }
            catch (Throwable e) {
                try {
                    String p0 = OSUtils.getManifestMeta(OneSignal.appContext, "com.onesignal.NotificationAccentColor.DEFAULT");
                    if (p0 != 0) {
                        BigInteger v0 = new BigInteger(p0, 16);
                    }
                    return v0;
                }
                catch (Throwable e) {
                    return 0;
                }
            }
        }
    }

    private static com.onesignal.GenerateNotification$OneSignalNotificationBuilder getBaseOneSignalNotificationBuilder(com.onesignal.OSNotificationGenerationJob p0) {
        JSONObject v1 = p0.getJsonPayload();
        GenerateNotification$OneSignalNotificationBuilder v2 = new GenerateNotification$OneSignalNotificationBuilder(0);
        try {
            String v4 = NotificationChannelManager.createNotificationChannel(p0);
            n$e v5 = new n$e(GenerateNotification.currentContext, v4);
        }
        catch (Throwable e) {
            n$e v5 = new n$e(GenerateNotification.currentContext);
            String v4 = v1.optString("alert", 0);
            n$e v7 = v5.g(1);
            int v8 = GenerateNotification.getSmallIconId(v1);
            n$e v7 = v7.B(v8);
            n$c v8 = new n$c();
            n$c v8 = v8.h(v4);
            n$e v7 = v7.D(v8);
            n$e v7 = v7.l(v4);
            v7.E(v4);
            if (Build$VERSION.SDK_INT >= 24) {
                String v7 = v1.optString("title");
                boolean v7 = v7.equals("");
                if (v7 == 0) {
                    CharSequence v7 = GenerateNotification.getTitle(v1);
                    v5.m(v7);
                }
                try {
                    BigInteger v7 = GenerateNotification.getAccentColor(v1);
                    if (v7 != 0) {
                        int v7 = v7.intValue();
                        v5.i(v7);
                    }
                }
                catch (Throwable e) {
                    try {
                        boolean v7 = v1.has("vis");
                        if (v7 != 0) {
                            String v0 = v1.optString("vis");
                            int v0 = Integer.parseInt(v0);
                        } else {
                        }
                        v5.G(1);
                    }
                    catch (Throwable e) {
                        Bitmap v0 = GenerateNotification.getLargeIcon(v1);
                        if (v0 != 0) {
                            v2.hasLargeIcon = 1;
                            v5.t(v0);
                        }
                        String v0 = v1.optString("bicon", 0);
                        Bitmap v0 = GenerateNotification.getBitmap(v0);
                        if (v0 != 0) {
                            n$b v3 = new n$b();
                            n$b v0 = v3.i(v0);
                            n$b v0 = v0.j(v4);
                            v5.D(v0);
                        }
                        Long v0 = p0.getShownTimeStamp();
                        if (v0 != 0) {
                            try {
                                Long p0 = p0.getShownTimeStamp();
                                long v3 = p0.longValue();
                                v5.H((v3 * 1000), v4);
                            }
                        }
                        catch (Throwable e) {
                            GenerateNotification.setAlertnessOptions(v1, v5);
                            v2.compatBuilder = v5;
                            return v2;
                        }
                    }
                }
            }
        }
    }

    private static android.graphics.Bitmap getBitmap(String p0) {
        if (p0 == 0) {
            return 0;
        }
        String v0 = 0.trim();
        boolean v1 = v0.startsWith("http://");
        if (v1 == 0) {
            boolean v1 = v0.startsWith("https://");
            if (v1 != 0) {
            } else {
                Bitmap p0 = GenerateNotification.getBitmapFromAssetsOrResourceName(0);
                return p0;
            }
        }
        Bitmap p0 = GenerateNotification.getBitmapFromURL(v0);
        return p0;
    }

    private static android.graphics.Bitmap getBitmapFromAssetsOrResourceName(String p0) {
        try {
            AssetManager v1 = GenerateNotification.currentContext.getAssets();
            InputStream v1 = v1.open(p0);
            Bitmap v1 = BitmapFactory.decodeStream(v1);
        }
        catch (Throwable e) {
            if (0 != 0) {
                return 0;
            }
            try {
                new String[][5][0] = ".png";
                new String[][5][1] = ".webp";
                new String[][5][2] = ".jpg";
                new String[][5][3] = ".gif";
                new String[][5][4] = ".bmp";
                List v2 = Arrays.asList(new String[][5]);
                Iterator v2 = v2.iterator();
                boolean v3 = v2.hasNext();
                if (v3 != 0) {
                    Object v3 = v2.next();
                }
                try {
                    AssetManager v4 = GenerateNotification.currentContext.getAssets();
                    StringBuilder v5 = new StringBuilder();
                    v5.append(p0);
                    v5.append(((String) v3));
                    String v3 = v5.toString();
                    InputStream v3 = v4.open(v3);
                    Bitmap v1 = BitmapFactory.decodeStream(v3);
                }
                catch (Throwable e) {
                    if (v1 == 0) { /* -> :cond_38 */ }
                    return v1;
                    try {
                        int p0 = GenerateNotification.getResourceIcon(p0);
                        if (p0 != 0) {
                            Bitmap p0 = BitmapFactory.decodeResource(GenerateNotification.contextResources, p0);
                        }
                        return p0;
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            return 0;
                        }
                    }
                }
            }
        }
    }

    private static android.graphics.Bitmap getBitmapFromURL(String p0) {
        try {
            URL v0 = new URL(p0);
            URLConnection p0 = v0.openConnection();
            InputStream p0 = p0.getInputStream();
            Bitmap p0 = BitmapFactory.decodeStream(p0);
        }
        return p0;
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "Could not download image!", e);
            return 0;
        }
    }

    private static android.graphics.Bitmap getDefaultLargeIcon() {
        Bitmap v0 = GenerateNotification.getBitmapFromAssetsOrResourceName("ic_onesignal_large_icon_default");
        Bitmap v0 = GenerateNotification.resizeBitmapForLargeIconArea(v0);
        return v0;
    }

    private static int getDefaultSmallIconId() {
        int v0 = GenerateNotification.getDrawableId("ic_stat_onesignal_default");
        if (v0 != 0) {
            return v0;
        }
        int v0 = GenerateNotification.getDrawableId("corona_statusbar_icon_default");
        if (v0 != 0) {
            return v0;
        }
        int v0 = GenerateNotification.getDrawableId("ic_os_notification_fallback_white_24dp");
        if (v0 != 0) {
            return v0;
        }
        return 17301598;
    }

    private static int getDrawableId(String p0) {
        int p0 = GenerateNotification.contextResources.getIdentifier(p0, "drawable", GenerateNotification.packageName);
        return p0;
    }

    private static android.graphics.Bitmap getLargeIcon(org.json.JSONObject p0) {
        String p0 = p0.optString("licon");
        Bitmap p0 = GenerateNotification.getBitmap(p0);
        if (p0 == 0) {
            Bitmap p0 = GenerateNotification.getBitmapFromAssetsOrResourceName("ic_onesignal_large_icon_default");
        }
        if (p0 == 0) {
            return 0;
        }
        Bitmap p0 = GenerateNotification.resizeBitmapForLargeIconArea(0);
        return p0;
    }

    private static android.content.Intent getNewBaseDismissIntent(int p0) {
        Intent v0 = new Intent(GenerateNotification.currentContext, GenerateNotification.notificationDismissedClass);
        Intent p0 = v0.putExtra("androidNotificationId", p0);
        Intent p0 = p0.putExtra("dismissed", 1);
        return p0;
    }

    private static android.app.PendingIntent getNewDismissActionPendingIntent(int p0, android.content.Intent p1) {
        PendingIntent p0 = PendingIntent.getBroadcast(GenerateNotification.currentContext, p0, p1, 201326592);
        return p0;
    }

    private static int getResourceIcon(String p0) {
        if (p0 == 0) {
            return 0;
        }
        String v1 = p0.trim();
        boolean v2 = OSUtils.isValidResourceName(v1);
        if (v2 == 0) {
            return 0;
        }
        int v1 = GenerateNotification.getDrawableId(v1);
        if (v1 != 0) {
            return v1;
        }
        try {
            Field p0 = R$drawable.class.getField(p0);
            int p0 = p0.getInt(0);
        }
        return p0;
        catch (Throwable e) {
            return 0;
        }
    }

    private static int getSmallIconId(org.json.JSONObject p0) {
        String p0 = p0.optString("sicon", 0);
        int p0 = GenerateNotification.getResourceIcon(p0);
        if (p0 != 0) {
            return p0;
        }
        int p0 = GenerateNotification.getDefaultSmallIconId();
        return p0;
    }

    private static CharSequence getTitle(org.json.JSONObject p0) {
        String p0 = p0.optString("title", 0);
        if (p0 != 0) {
            return p0;
        }
        PackageManager p0 = GenerateNotification.currentContext.getPackageManager();
        ApplicationInfo v0 = GenerateNotification.currentContext.getApplicationInfo();
        CharSequence p0 = p0.getApplicationLabel(v0);
        return p0;
    }

    private static void initGroupAlertBehavior() {
        if (Build$VERSION.SDK_INT >= 24) {
            Integer v0 = Integer.valueOf(2);
            GenerateNotification.groupAlertBehavior = v0;
        } else {
            Integer v0 = Integer.valueOf(1);
            GenerateNotification.groupAlertBehavior = v0;
        }
    }

    static void isRunningOnMainThreadCheck() {
        boolean v0 = OSUtils.isRunningOnMainThread();
        if (v0 == 0) {
            return;
        }
        OSThrowable$OSMainThreadException v0 = new OSThrowable$OSMainThreadException("Process for showing a notification should never been done on Main Thread!");
        throw v0;
    }

    private static boolean isSoundEnabled(org.json.JSONObject p0) {
        String p0 = p0.optString("sound", 0);
        boolean v0 = "null".equals(p0);
        if (v0 == 0) {
            boolean p0 = "nil".equals(p0);
            if (p0 == 0) {
            } else {
            }
            return 0;
        }
    }

    private static void removeNotifyOptions(androidx.core.app.n$e p0) {
        n$e p0 = p0.y(1);
        n$e p0 = p0.n(0);
        n$e p0 = p0.C(0);
        n$e p0 = p0.F(0);
        p0.E(0);
    }

    private static android.graphics.Bitmap resizeBitmapForLargeIconArea(android.graphics.Bitmap p0) {
        if (p0 == 0) {
            return 0;
        }
        try {
            float v0 = GenerateNotification.contextResources.getDimension(17104902);
            float v1 = GenerateNotification.contextResources.getDimension(17104901);
            int v2 = 0.getHeight();
            int v3 = 0.getWidth();
            if (v3 <= ((int) v1)) {
                if (v2 > ((int) v0)) {
                    if (v2 > v3) {
                    } else {
                        if (v3 > (((float) ((int) v0)) * (((float) v3) / ((float) v2)))) {
                        }
                    }
                    Bitmap p0 = Bitmap.createScaledBitmap(0, ((int) (((float) ((int) v0)) * (((float) v3) / ((float) v2)))), ((int) (((float) ((int) (((float) ((int) v0)) * (((float) v3) / ((float) v2))))) * (((float) (((float) ((int) v0)) * (((float) v3) / ((float) v2)))) / ((float) v3)))), 1);
                }
            }
            catch (Throwable e) {
                return p0;
            }
        }
    }

    private static Integer safeGetColorFromHex(org.json.JSONObject p0, String p1) {
        if (p0 != 0) {
            try {
                boolean v0 = p0.has(p1);
                if (v0 != 0) {
                    String p0 = p0.optString(p1);
                    BigInteger v0 = new BigInteger(p0, 16);
                    int p0 = v0.intValue();
                    Integer p0 = Integer.valueOf(p0);
                }
                return p0;
            }
        }
        catch (Throwable e) {
            return 0;
        }
    }

    private static void setAlertnessOptions(org.json.JSONObject p0, androidx.core.app.n$e p1) {
        int v0 = p0.optInt("pri", 6);
        int v0 = GenerateNotification.convertOSToAndroidPriority(v0);
        p1.z(v0);
        if (v0 < 0) {
        } else {
        }
        if (0 != 0) {
            return;
        }
        boolean v3 = p0.has("ledc");
        if (v3 != 0) {
            int v3 = p0.optInt("led", 1);
            if (v3 == 1) {
                try {
                    String v0 = p0.optString("ledc");
                    BigInteger v3 = new BigInteger(v0, 16);
                    int v0 = v3.intValue();
                    p1.u(v0, 2000, 5000);
                }
            } else {
                catch (Throwable e) {
                    int v0 = p0.optInt("vib", 1);
                    if (v0 == 1) {
                        boolean v0 = p0.has("vib_pt");
                        if (v0 != 0) {
                            long[] v0 = OSUtils.parseVibrationPattern(p0);
                            if (v0 != 0) {
                                p1.F(v0);
                            }
                            boolean v0 = GenerateNotification.isSoundEnabled(p0);
                            if (v0 != 0) {
                                String p0 = p0.optString("sound", 0);
                                Uri p0 = OSUtils.getSoundUri(GenerateNotification.currentContext, p0);
                                if (p0 != 0) {
                                p1.C(p0);
                                } else {
                                }
                            }
                            p1.n(((4 | 2) | 1));
                        }
                    }
                }
            }
        }
    }

    private static void setStatics(android.content.Context p0) {
        GenerateNotification.currentContext = p0;
        String p0 = p0.getPackageName();
        GenerateNotification.packageName = p0;
        Resources p0 = GenerateNotification.currentContext.getResources();
        GenerateNotification.contextResources = p0;
    }

    private static void setTextColor(android.widget.RemoteViews p0, org.json.JSONObject p1, int p2, String p3, String p4) {
        Integer p1 = GenerateNotification.safeGetColorFromHex(p1, p3);
        if (p1 != 0) {
            int p1 = p1.intValue();
            p0.setTextColor(p2, p1);
        } else {
            int p1 = GenerateNotification.contextResources.getIdentifier(p4, "color", GenerateNotification.packageName);
            if (p1 != 0) {
                int p1 = AndroidSupportV4Compat$ContextCompat.getColor(GenerateNotification.currentContext, p1);
                p0.setTextColor(p2, p1);
            }
        }
    }

    private static boolean showNotification(com.onesignal.OSNotificationGenerationJob p0) {
        Integer v0 = p0.getAndroidId();
        int v0 = v0.intValue();
        JSONObject v1 = p0.getJsonPayload();
        String v2 = v1.optString("grp", 0);
        IntentGeneratorForAttachingToNotifications v4 = new IntentGeneratorForAttachingToNotifications(GenerateNotification.currentContext);
        ArrayList v5 = new ArrayList();
        if (Build$VERSION.SDK_INT >= 24) {
            ArrayList v5 = OneSignalNotificationManager.getActiveGrouplessNotifications(GenerateNotification.currentContext);
            if (v2 == 0) {
                int v6 = v5.size();
                if (v6 >= 3) {
                    String v2 = OneSignalNotificationManager.getGrouplessSummaryKey();
                    OneSignalNotificationManager.assignGrouplessNotifications(GenerateNotification.currentContext, v5);
                }
            }
        }
        GenerateNotification$OneSignalNotificationBuilder v6 = GenerateNotification.getBaseOneSignalNotificationBuilder(p0);
        GenerateNotification.addNotificationActionButtons(v1, v4, v6.compatBuilder, v0, 0);
        try {
            GenerateNotification.addBackgroundImage(v1, v6.compatBuilder);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Could not set background notification image!", e);
            GenerateNotification.applyNotificationExtender(p0, v6.compatBuilder);
            boolean v3 = p0.isRestoring();
            if (v3 != 0) {
                GenerateNotification.removeNotifyOptions(v6.compatBuilder);
            }
            if (v2 != 0) {
            } else {
            }
            NotificationLimitManager.clearOldestOverLimit(GenerateNotification.currentContext, 1);
            if (v2 != 0) {
                GenerateNotification.createGenericPendingIntentsForGroup(v6.compatBuilder, v4, v1, v2, v0);
                Notification v1 = GenerateNotification.createSingleNotificationBeforeSummaryBuilder(p0, v6.compatBuilder);
                if (Build$VERSION.SDK_INT >= 24) {
                    String v7 = OneSignalNotificationManager.getGrouplessSummaryKey();
                    boolean v7 = v2.equals(v7);
                    if (v7 != 0) {
                        int v5 = v5.size();
                        GenerateNotification.createGrouplessSummaryNotification(p0, v4, (v5 + 1));
                    } else {
                        GenerateNotification.createSummaryNotification(p0, v6);
                        Notification v1 = GenerateNotification.createGenericPendingIntentsForNotif(Build$VERSION.SDK_INT, v4, v1, v0);
                    }
                    GenerateNotification.addXiaomiSettings(v6, v1);
                    k0 p0 = k0.d(GenerateNotification.currentContext);
                    p0.f(v0, v1);
                    if (Build$VERSION.SDK_INT >= 26) {
                        String v0 = a.a(v1);
                        boolean p0 = OneSignalNotificationManager.areNotificationsEnabled(GenerateNotification.currentContext, v0);
                        return p0;
                    }
                    return 1;
                }
            }
        }
    }

    static void updateSummaryNotification(com.onesignal.OSNotificationGenerationJob p0) {
        Context v0 = p0.getContext();
        GenerateNotification.setStatics(v0);
        GenerateNotification.createSummaryNotification(p0, 0);
    }

    // === Inner / Anonymous Class: GenerateNotification$1 ===
    // Source file: SourceFile
    class GenerateNotification$1 {
    }

    // === Inner / Anonymous Class: GenerateNotification$OneSignalNotificationBuilder ===
    // Source file: SourceFile
    class GenerateNotification$OneSignalNotificationBuilder {
        androidx.core.app.n$e compatBuilder;
        boolean hasLargeIcon;

        private GenerateNotification$OneSignalNotificationBuilder() {
            super();
        }

        GenerateNotification$OneSignalNotificationBuilder(com.onesignal.GenerateNotification$1 p0) {
            super();
        }

    }
}
