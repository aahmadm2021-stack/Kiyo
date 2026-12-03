package com.onesignal.shortcutbadger;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import com.onesignal.shortcutbadger.impl.AdwHomeBadger;
import com.onesignal.shortcutbadger.impl.ApexHomeBadger;
import com.onesignal.shortcutbadger.impl.AsusHomeBadger;
import com.onesignal.shortcutbadger.impl.DefaultBadger;
import com.onesignal.shortcutbadger.impl.EverythingMeHomeBadger;
import com.onesignal.shortcutbadger.impl.HuaweiHomeBadger;
import com.onesignal.shortcutbadger.impl.NewHtcHomeBadger;
import com.onesignal.shortcutbadger.impl.NovaHomeBadger;
import com.onesignal.shortcutbadger.impl.OPPOHomeBader;
import com.onesignal.shortcutbadger.impl.SamsungHomeBadger;
import com.onesignal.shortcutbadger.impl.SonyHomeBadger;
import com.onesignal.shortcutbadger.impl.VivoHomeBadger;
import com.onesignal.shortcutbadger.impl.ZukHomeBadger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// Source file: SourceFile
public final class ShortcutBadger {
    private static final java.util.List BADGERS;
    private static final String LOG_TAG;
    private static final int SUPPORTED_CHECK_ATTEMPTS;
    private static android.content.ComponentName sComponentName;
    private static final Object sCounterSupportedLock;
    private static volatile Boolean sIsBadgeCounterSupported;
    private static com.onesignal.shortcutbadger.Badger sShortcutBadger;

    static {
        LinkedList v0 = new LinkedList();
        ShortcutBadger.BADGERS = v0;
        Object v1 = new Object();
        ShortcutBadger.sCounterSupportedLock = v1;
        v0.add(AdwHomeBadger.class);
        v0.add(ApexHomeBadger.class);
        v0.add(NewHtcHomeBadger.class);
        v0.add(NovaHomeBadger.class);
        v0.add(SonyHomeBadger.class);
        v0.add(AsusHomeBadger.class);
        v0.add(HuaweiHomeBadger.class);
        v0.add(OPPOHomeBader.class);
        v0.add(SamsungHomeBadger.class);
        v0.add(ZukHomeBadger.class);
        v0.add(VivoHomeBadger.class);
        v0.add(EverythingMeHomeBadger.class);
    }

    private ShortcutBadger() {
        super();
    }

    public static boolean applyCount(android.content.Context p0, int p1) {
        try {
            ShortcutBadger.applyCountOrThrow(p0, p1);
        }
        return 1;
        catch (ShortcutBadgeException e) {
            Log.isLoggable("ShortcutBadger", 3);
            return 0;
        }
    }

    public static void applyCountOrThrow(android.content.Context p0, int p1) {
        if (ShortcutBadger.sShortcutBadger == 0) {
            boolean v0 = ShortcutBadger.initBadger(p0);
            if (v0 != 0) {
            } else {
                ShortcutBadgeException p0 = new ShortcutBadgeException("No default launcher available");
                throw p0;
            }
        }
        try {
            ShortcutBadger.sShortcutBadger.executeBadge(p0, ShortcutBadger.sComponentName, "No default launcher available");
        }
        return;
        catch (Exception e) {
            ShortcutBadgeException p1 = new ShortcutBadgeException("Unable to execute badge", e);
            throw p1;
        }
    }

    public static void applyNotification(android.content.Context p0, android.app.Notification p1, int p2) {
        boolean p0 = Build.MANUFACTURER.equalsIgnoreCase("Xiaomi");
        if (p0 != 0) {
            try {
                Class p0 = p1.getClass();
                Field p0 = p0.getDeclaredField("extraNotification");
                Object p0 = p0.get(p1);
                Class p1 = p0.getClass();
                new Class[][1][0] = Integer.TYPE;
                Method p1 = p1.getDeclaredMethod("setMessageCount", new Class[][1]);
                Integer p2 = Integer.valueOf(p2);
                new Object[][1][0] = p2;
                p1.invoke(p0, new Object[][1]);
            }
            catch (Exception e) {
                Log.isLoggable("ShortcutBadger", 3);
            }
        }
    }

    private static boolean initBadger(android.content.Context p0) {
        PackageManager v0 = p0.getPackageManager();
        String v1 = p0.getPackageName();
        Intent v0 = v0.getLaunchIntentForPackage(v1);
        if (v0 == 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Unable to find launch intent for package ");
            String p0 = p0.getPackageName();
            v0.append(p0);
            return 0;
        }
        ComponentName v0 = v0.getComponent();
        ShortcutBadger.sComponentName = v0;
        Intent v0 = new Intent("android.intent.action.MAIN");
        v0.addCategory("android.intent.category.HOME");
        PackageManager p0 = p0.getPackageManager();
        ResolveInfo p0 = p0.resolveActivity(v0, 65536);
        if (p0 != 0) {
            String v0 = p0.activityInfo.name.toLowerCase();
            boolean v0 = v0.contains("resolver");
            if (v0 != 0) {
            } else {
                Iterator v0 = ShortcutBadger.BADGERS.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    try {
                        Object v1 = ((Class) v1).newInstance();
                    }
                    catch (Exception e) {
                        if (0 == 0) { /* -> :cond_5a */ }
                        List v2 = 0.getSupportLaunchers();
                        boolean v2 = v2.contains(p0.activityInfo.packageName);
                        if (v2 == 0) { /* -> :cond_5a */ }
                        ShortcutBadger.sShortcutBadger = 0;
                        if (ShortcutBadger.sShortcutBadger == 0) {
                            boolean v0 = Build.MANUFACTURER.equalsIgnoreCase("ZUK");
                            if (v0 != 0) {
                                ZukHomeBadger p0 = new ZukHomeBadger();
                                ShortcutBadger.sShortcutBadger = p0;
                            } else {
                                boolean v0 = p0.equalsIgnoreCase("OPPO");
                                if (v0 != 0) {
                                OPPOHomeBader p0 = new OPPOHomeBader();
                                ShortcutBadger.sShortcutBadger = p0;
                                } else {
                                boolean p0 = p0.equalsIgnoreCase("VIVO");
                                if (p0 != 0) {
                                VivoHomeBadger p0 = new VivoHomeBadger();
                                ShortcutBadger.sShortcutBadger = p0;
                                } else {
                                DefaultBadger p0 = new DefaultBadger();
                                ShortcutBadger.sShortcutBadger = p0;
                                }
                                }
                            }
                        }
                        return 1;
                        return 0;
                    }
                }
            }
        }
    }

    public static boolean isBadgeCounterSupported(android.content.Context p0) {
        if (ShortcutBadger.sIsBadgeCounterSupported == 0) {
            synchronized (ShortcutBadger.sCounterSupportedLock) {
                try {
                }
                if (ShortcutBadger.sIsBadgeCounterSupported == 0) {
                    if (0 < 3) {
                        try {
                            StringBuilder v5 = new StringBuilder();
                            v5.append("Checking if platform supports badge counters, attempt ");
                            Integer v8 = Integer.valueOf((0 + 1));
                            new Object[][2][0] = v8;
                            Integer v4 = Integer.valueOf(3);
                            new Object[][2][1] = v4;
                            String v4 = String.format("%d/%d.", new Object[][2]);
                            v5.append(v4);
                            boolean v4 = ShortcutBadger.initBadger(p0);
                            if (v4 != 0) {
                                ShortcutBadger.sShortcutBadger.executeBadge(p0, ShortcutBadger.sComponentName, 0);
                                ShortcutBadger.sIsBadgeCounterSupported = Boolean.TRUE;
                            } else {
                            }
                            catch (Exception e) {
                                try {
                                String v2 = e.getMessage();
                                // loop back -> :goto_e
                                if (ShortcutBadger.sIsBadgeCounterSupported == 0) {
                                StringBuilder p0 = new StringBuilder();
                                p0.append("Badge counter seems not supported for this platform: ");
                                p0.append(v2);
                                ShortcutBadger.sIsBadgeCounterSupported = Boolean.FALSE;
                                }
                                }
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                }
                                }
                                throw e;
                                boolean p0 = ShortcutBadger.sIsBadgeCounterSupported.booleanValue();
                                return p0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean removeCount(android.content.Context p0) {
        boolean p0 = ShortcutBadger.applyCount(p0, 0);
        return p0;
    }

    public static void removeCountOrThrow(android.content.Context p0) {
        ShortcutBadger.applyCountOrThrow(p0, 0);
    }

}