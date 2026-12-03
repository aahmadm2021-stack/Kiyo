package com.onesignal.shortcutbadger.impl;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import com.onesignal.shortcutbadger.util.BroadcastHelper;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

// Source file: SourceFile
@Deprecated
public class XiaomiHomeBadger implements com.onesignal.shortcutbadger.Badger {
    public static final String EXTRA_UPDATE_APP_COMPONENT_NAME;
    public static final String EXTRA_UPDATE_APP_MSG_TEXT;
    public static final String INTENT_ACTION;
    private android.content.pm.ResolveInfo resolveInfo;

    public XiaomiHomeBadger() {
        super();
    }

    @TargetApi(16)
    private void tryNewMiuiBadge(android.content.Context p0, int p1) {
        if (this.resolveInfo == 0) {
            Intent v0 = new Intent("android.intent.action.MAIN");
            v0.addCategory("android.intent.category.HOME");
            PackageManager v1 = p0.getPackageManager();
            ResolveInfo v0 = v1.resolveActivity(v0, 65536);
            this.resolveInfo = v0;
        }
        if (this.resolveInfo != 0) {
            Object v0 = p0.getSystemService("notification");
            Notification$Builder v1 = new Notification$Builder(p0);
            Notification$Builder v1 = v1.setContentTitle("");
            Notification$Builder p0 = v1.setContentText("");
            int v1 = this.resolveInfo.getIconResource();
            Notification$Builder p0 = p0.setSmallIcon(v1);
            Notification p0 = p0.build();
            try {
                Class v1 = p0.getClass();
                Field v1 = v1.getDeclaredField("extraNotification");
                Object v1 = v1.get(p0);
                Class v2 = v1.getClass();
                new Class[][1][0] = Integer.TYPE;
                Method v2 = v2.getDeclaredMethod("setMessageCount", new Class[][1]);
                Integer p1 = Integer.valueOf(p1);
                new Object[][1][0] = p1;
                v2.invoke(v1, new Object[][1]);
                ((NotificationManager) v0).notify(0, p0);
            }
            catch (Exception e) {
                ShortcutBadgeException p1 = new ShortcutBadgeException("not able to set badge", e);
                throw p1;
            }
        }
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        try {
            Class v1 = Class.forName("android.app.MiuiNotification");
            Object v1 = v1.newInstance();
            Class v2 = v1.getClass();
            Field v2 = v2.getDeclaredField("messageCount");
            v2.setAccessible(1);
        }
        if (p2 == 0) {
        } else {
            try {
                Integer v3 = Integer.valueOf(p2);
            }
            String v3 = String.valueOf(v3);
            v2.set(v1, v3);
        }
        catch (Exception e) {
            try {
                Integer v3 = Integer.valueOf(p2);
                v2.set(v1, v3);
            }
            catch (Exception e) {
                catch (Exception e) {
                    Intent v1 = new Intent("android.intent.action.APPLICATION_MESSAGE_UPDATE");
                    StringBuilder v2 = new StringBuilder();
                    String v3 = p1.getPackageName();
                    v2.append(v3);
                    v2.append("/");
                    String p1 = p1.getClassName();
                    v2.append(p1);
                    String p1 = v2.toString();
                    v1.putExtra("android.intent.extra.update_application_component_name", p1);
                    if (p2 == 0) {
                    } else {
                        Integer v0 = Integer.valueOf(p2);
                    }
                    String p1 = String.valueOf(v0);
                    v1.putExtra("android.intent.extra.update_application_message_text", p1);
                    boolean p1 = BroadcastHelper.canResolveBroadcast(p0, v1);
                    if (p1 != 0) {
                        p0.sendBroadcast(v1);
                    }
                    boolean p1 = Build.MANUFACTURER.equalsIgnoreCase("Xiaomi");
                    if (p1 != 0) {
                        this.tryNewMiuiBadge(p0, p2);
                    }
                }
            }
        }
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        String[] v0 = new String[]{"com.miui.miuilite", "com.miui.home", "com.miui.miuihome", "com.miui.miuihome2", "com.miui.mihome", "com.miui.mihome2", "com.i.miui.launcher"};
        List v0 = Arrays.asList(v0);
        return v0;
    }

}