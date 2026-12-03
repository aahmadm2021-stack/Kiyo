package com.onesignal;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import com.blankj.utilcode.util.r;
import com.netease.nimlib.m.o;
import com.netease.nimlib.m.p;
import com.onesignal.language.LanguageContext;
import g7.b;
import g7.c;
import g7.d;
import g7.e;
import g7.f;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l.a;
import l.b;
import l.f;
import m8.a;
import m8.c;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class NotificationChannelManager {
    private static final String CHANNEL_PREFIX;
    private static final String DEFAULT_CHANNEL_ID;
    private static final String RESTORE_CHANNEL_ID;
    private static final java.util.regex.Pattern hexPattern;

    static {
        Pattern v0 = Pattern.compile("^([A-Fa-f0-9]{8})$");
        NotificationChannelManager.hexPattern = v0;
    }

    NotificationChannelManager() {
        super();
    }

    private static String createChannel(android.content.Context p0, android.app.NotificationManager p1, org.json.JSONObject p2) {
        Object v0 = p2.opt("chnl");
        if ((v0 instanceof String) != 0) {
            JSONObject v1 = new JSONObject(((String) v0));
        } else {
        }
        String v0 = ((JSONObject) ((String) v0)).optString("id", "fcm_fallback_notification_channel");
        boolean v3 = v0.equals("miscellaneous");
        if (v3 != 0) {
        } else {
        }
        boolean v3 = ((JSONObject) ((String) v0)).has("langs");
        if (v3 != 0) {
            JSONObject v0 = ((JSONObject) ((String) v0)).getJSONObject("langs");
            LanguageContext v3 = LanguageContext.getInstance();
            String v3 = v3.getLanguage();
            boolean v4 = v0.has(v3);
            if (v4 != 0) {
                JSONObject v0 = v0.optJSONObject(v3);
            } else {
            }
            String v3 = ((JSONObject) ((String) v0)).optString("nm", "Miscellaneous");
            int v4 = p2.optInt("pri", 6);
            int v4 = NotificationChannelManager.priorityToImportance(v4);
            NotificationChannel v3 = f.a(v0, v3, v4);
            String v4 = ((JSONObject) ((String) v0)).optString("dscr", 0);
            o.a(v3, v4);
            boolean v6 = ((JSONObject) ((String) v0)).has("grp_id");
            if (v6 != 0) {
                String v1 = ((JSONObject) ((String) v0)).optString("grp_id");
                String v0 = ((JSONObject) ((String) v0)).optString("grp_nm");
                NotificationChannelGroup v0 = k.a(v1, v0);
                i.a(p1, v0);
                j.a(v3, v1);
            }
            boolean v1 = p2.has("ledc");
            if (v1 != 0) {
                String v0 = p2.optString("ledc");
                Matcher v1 = NotificationChannelManager.hexPattern.matcher(v0);
                boolean v1 = v1.matches();
                if (v1 == 0) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)");
                }
                try {
                    BigInteger v1 = new BigInteger("FFFFFFFF", 16);
                    int v0 = v1.intValue();
                    a.a(v3, v0);
                }
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Couldn't convert ARGB Hex value to BigInteger:", e);
                    int v0 = p2.optInt("led", 1);
                    if (v0 == 1) {
                    } else {
                    }
                    b.a(v3, 0);
                    boolean v0 = p2.has("vib_pt");
                    if (v0 != 0) {
                        long[] v0 = OSUtils.parseVibrationPattern(p2);
                        if (v0 != 0) {
                            d.a(v3, v0);
                        }
                    }
                    int v0 = p2.optInt("vib", 1);
                    if (v0 == 1) {
                    } else {
                    }
                    c.a(v3, 0);
                    boolean v6 = p2.has("sound");
                    if (v6 != 0) {
                        String v0 = p2.optString("sound", 0);
                        Uri p0 = OSUtils.getSoundUri(p0, v0);
                        if (p0 != 0) {
                            e.a(v3, p0, 0);
                        } else {
                            boolean p0 = "null".equals(v0);
                            if (p0 == 0) {
                                boolean p0 = "nil".equals(v0);
                                if (p0 != 0) {
                                e.a(v3, 0, 0);
                                }
                                int p0 = p2.optInt("vis", 0);
                                f.a(v3, p0);
                                int p0 = p2.optInt("bdg", 1);
                                if (p0 == 1) {
                                } else {
                                }
                                p.a(v3, 0);
                                int p0 = p2.optInt("bdnd", 0);
                                if (p0 == 1) {
                                } else {
                                }
                                c.a(v3, 0);
                                StringBuilder p2 = new StringBuilder();
                                p2.append("Creating notification channel with channel:\n");
                                String v0 = h.a(v3);
                                p2.append(v0);
                                String p2 = p2.toString();
                                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, p2);
                                try {
                                a.a(p1, v3);
                                }
                                catch (IllegalArgumentException e) {
                                e.printStackTrace();
                                return v0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static String createDefaultChannel(android.app.NotificationManager p0) {
        NotificationChannel v0 = f.a("fcm_fallback_notification_channel", "Miscellaneous", 3);
        b.a(v0, 1);
        c.a(v0, 1);
        a.a(p0, v0);
        return "fcm_fallback_notification_channel";
    }

    static String createNotificationChannel(com.onesignal.OSNotificationGenerationJob p0) {
        if (Build$VERSION.SDK_INT < 26) {
            return "fcm_fallback_notification_channel";
        }
        Context v0 = p0.getContext();
        JSONObject v1 = p0.getJsonPayload();
        NotificationManager v3 = OneSignalNotificationManager.getNotificationManager(v0);
        boolean p0 = p0.isRestoring();
        if (p0 != 0) {
            String p0 = NotificationChannelManager.createRestoreChannel(v3);
            return p0;
        }
        boolean v4 = v1.has("oth_chnl");
        if (v4 != 0) {
            String p0 = v1.optString("oth_chnl");
            NotificationChannel v4 = b.a(v3, p0);
            if (v4 != 0) {
                return p0;
            }
        }
        boolean p0 = v1.has("chnl");
        if (p0 == 0) {
            String p0 = NotificationChannelManager.createDefaultChannel(v3);
            return p0;
        }
        try {
            String p0 = NotificationChannelManager.createChannel(v0, v3, v1);
        }
        return p0;
        catch (JSONException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Could not create notification channel due to JSON payload error!", e);
            return "fcm_fallback_notification_channel";
        }
    }

    private static String createRestoreChannel(android.app.NotificationManager p0) {
        NotificationChannel v0 = f.a("restored_OS_notifications", "Restored", 2);
        a.a(p0, v0);
        return "restored_OS_notifications";
    }

    private static int priorityToImportance(int p0) {
        if (p0 > 9) {
            return 5;
        }
        if (p0 > 7) {
            return 4;
        }
        if (4 > 5) {
            return 3;
        }
        if (4 > 3) {
            return 2;
        }
        if (2 > 1) {
            return 1;
        }
        return 0;
    }

    static void processChannelList(android.content.Context p0, org.json.JSONArray p1) {
        if (Build$VERSION.SDK_INT < 26) {
            return;
        }
        if (p1 != 0) {
            int v0 = p1.length();
            if (v0 == 0) {
            } else {
                NotificationManager v0 = OneSignalNotificationManager.getNotificationManager(p0);
                HashSet v1 = new HashSet();
                int v2 = p1.length();
                if (0 < v2) {
                    try {
                        JSONObject v4 = p1.getJSONObject(0);
                        String v4 = NotificationChannelManager.createChannel(p0, v0, v4);
                        v1.add(v4);
                    }
                    catch (JSONException e) {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Could not create notification channel due to JSON payload error!", e);
                        // loop back -> :goto_1f
                        boolean p0 = v1.isEmpty();
                        if (p0 != 0) {
                            return;
                        }
                        ArrayList p0 = new ArrayList();
                        try {
                            List p0 = e.a(v0);
                        }
                        catch (NullPointerException e) {
                            StringBuilder v3 = new StringBuilder();
                            v3.append("Error when trying to delete notification channel: ");
                            String p1 = e.getMessage();
                            v3.append(p1);
                            String p1 = v3.toString();
                            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p1);
                            Iterator p0 = p0.iterator();
                            boolean p1 = p0.hasNext();
                            if (p1 != 0) {
                                Object p1 = p0.next();
                                NotificationChannel p1 = f.a(p1);
                                String p1 = r.a(p1);
                                boolean v2 = p1.startsWith("OS_");
                                if (v2 == 0) { /* -> :cond_68 */ }
                                boolean v2 = v1.contains(p1);
                                if (v2 != 0) { /* -> :cond_68 */ }
                                g.a(v0, p1);
                                // loop back -> :goto_68
                            }
                        }
                    }
                }
            }
        }
    }

}