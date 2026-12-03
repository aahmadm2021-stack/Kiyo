package com.kiyo.mobile.utils;

import com.juxiao.library_utils.log.LogUtil;
import com.onesignal.OSPermissionState;
import com.onesignal.OSPermissionStateChanges;
import com.onesignal.OSSubscriptionState;
import com.onesignal.OSSubscriptionStateChanges;
import com.onesignal.OneSignal;
import com.tencent.bugly.crashreport.CrashReport;
import kotlin.jvm.internal.t;
import org.json.JSONObject;
import w5.a;

// Source file: SourceFile
public final class g {
    public static final com.kiyo.mobile.utils.g a;

    static {
        g v0 = new g();
        g.a = v0;
    }

    private g() {
        super();
    }

    public static void a(com.onesignal.OSPermissionStateChanges p0) {
        g.m(p0);
    }

    public static void b(com.onesignal.OSSubscriptionStateChanges p0) {
        g.h(p0);
    }

    public static void c(com.onesignal.OSPermissionStateChanges p0) {
        g.f(p0);
    }

    public static void d(com.onesignal.OSSubscriptionStateChanges p0) {
        g.o(p0);
    }

    private final void e() {
        f v0 = new f();
        OneSignal.addPermissionObserver(v0);
    }

    private static final void f(com.onesignal.OSPermissionStateChanges p0) {
        t.f(p0, "stateChanges");
        JSONObject v0 = p0.toJSONObject();
        StringBuilder v1 = new StringBuilder();
        v1.append("addPermissionObserver >> ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("OneSignalService", v0);
        OSPermissionState v0 = p0.getFrom();
        JSONObject v0 = v0.toJSONObject();
        StringBuilder v2 = new StringBuilder();
        v2.append("addPermissionObserver >> From : ");
        v2.append(v0);
        String v0 = v2.toString();
        LogUtil.d("OneSignalService", v0);
        OSPermissionState p0 = p0.getTo();
        JSONObject p0 = p0.toJSONObject();
        StringBuilder v0 = new StringBuilder();
        v0.append("addPermissionObserver >> To : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.d("OneSignalService", p0);
    }

    private final void g() {
        c v0 = new c();
        OneSignal.addSubscriptionObserver(v0);
    }

    private static final void h(com.onesignal.OSSubscriptionStateChanges p0) {
        t.f(p0, "stateChanges");
        JSONObject v0 = p0.toJSONObject();
        StringBuilder v1 = new StringBuilder();
        v1.append("addSubscriptionObserver >> ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("OneSignalService", v0);
        OSSubscriptionState v0 = p0.getFrom();
        JSONObject v0 = v0.toJSONObject();
        StringBuilder v2 = new StringBuilder();
        v2.append("addSubscriptionObserver >> From : ");
        v2.append(v0);
        String v0 = v2.toString();
        LogUtil.d("OneSignalService", v0);
        OSSubscriptionState p0 = p0.getTo();
        JSONObject p0 = p0.toJSONObject();
        StringBuilder v0 = new StringBuilder();
        v0.append("addSubscriptionObserver >> To : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.d("OneSignalService", p0);
    }

    public static final void j(android.content.Context p0) {
        t.f(p0, "applicationContext");
        OneSignal.setLogLevel(OneSignal$LOG_LEVEL.NONE, OneSignal$LOG_LEVEL.NONE);
        OneSignal.initWithContext(p0);
        OneSignal.setAppId("00295716-89d6-4cf0-b6a3-b6d97879e3b1");
        OneSignal.unsubscribeWhenNotificationsAreDisabled(1);
        a v0 = new a();
        OneSignal.setNotificationOpenedHandler(v0);
        OneSignal.disableGMSMissingPrompt(1);
        g.a.g();
        g.a.e();
    }

    private final void k() {
        g$a v0 = new g$a();
        OneSignal.removeExternalUserId(v0);
    }

    private final void l() {
        e v0 = new e();
        OneSignal.removePermissionObserver(v0);
    }

    private static final void m(com.onesignal.OSPermissionStateChanges p0) {
        t.f(p0, "stateChanges");
        JSONObject v0 = p0.toJSONObject();
        StringBuilder v1 = new StringBuilder();
        v1.append("addPermissionObserver >> ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("OneSignalService", v0);
        OSPermissionState v0 = p0.getFrom();
        JSONObject v0 = v0.toJSONObject();
        StringBuilder v2 = new StringBuilder();
        v2.append("addPermissionObserver >> From : ");
        v2.append(v0);
        String v0 = v2.toString();
        LogUtil.d("OneSignalService", v0);
        OSPermissionState p0 = p0.getTo();
        JSONObject p0 = p0.toJSONObject();
        StringBuilder v0 = new StringBuilder();
        v0.append("addPermissionObserver >> To : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.d("OneSignalService", p0);
    }

    private final void n() {
        d v0 = new d();
        OneSignal.removeSubscriptionObserver(v0);
    }

    private static final void o(com.onesignal.OSSubscriptionStateChanges p0) {
        t.f(p0, "stateChanges");
        JSONObject v0 = p0.toJSONObject();
        StringBuilder v1 = new StringBuilder();
        v1.append("removeSubscriptionObserver >> ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("OneSignalService", v0);
        OSSubscriptionState v0 = p0.getFrom();
        JSONObject v0 = v0.toJSONObject();
        StringBuilder v2 = new StringBuilder();
        v2.append("removeSubscriptionObserver >> From : ");
        v2.append(v0);
        String v0 = v2.toString();
        LogUtil.d("OneSignalService", v0);
        OSSubscriptionState p0 = p0.getTo();
        JSONObject p0 = p0.toJSONObject();
        StringBuilder v0 = new StringBuilder();
        v0.append("removeSubscriptionObserver >> To : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.d("OneSignalService", p0);
    }

    public final void i() {
        this.k();
        this.l();
        this.n();
    }

    public final void p(long p0) {
        String p0 = String.valueOf(p0, p1);
        g$b p1 = new g$b();
        OneSignal.setExternalUserId(p0, p1);
    }

    // === Inner / Anonymous Class: g$a ===
    // Source file: SourceFile
    public final class g$a implements com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler {
        g$a() {
            super();
        }

        public void onFailure(com.onesignal.OneSignal$ExternalIdError p0) {
            t.f(p0, "externalIdError");
        }

        public void onSuccess(org.json.JSONObject p0) {
            t.f(p0, "results");
            try {
                StringBuilder v3 = new StringBuilder();
                v3.append("Remove external user id done with results: ");
                v3.append(p0);
                String v3 = v3.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v3);
                boolean v3 = p0.has("push");
            }
            if (v3 != 0) {
                try {
                    JSONObject v3 = p0.getJSONObject("push");
                    boolean v3 = v3.has("success");
                    if (v3 != 0) {
                        JSONObject v1 = p0.getJSONObject("push");
                        boolean v1 = v1.getBoolean("success");
                        StringBuilder v3 = new StringBuilder();
                        v3.append("Remove external user id for push status: ");
                        v3.append(v1);
                        String v1 = v3.toString();
                        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v1);
                    }
                }
                boolean v1 = p0.has("email");
                if (v1 != 0) {
                    JSONObject v1 = p0.getJSONObject("email");
                    boolean v1 = v1.has("success");
                    if (v1 != 0) {
                        JSONObject p0 = p0.getJSONObject("email");
                        boolean p0 = p0.getBoolean("success");
                        StringBuilder v0 = new StringBuilder();
                        v0.append("Remove external user id for email status: ");
                        v0.append(p0);
                        String p0 = v0.toString();
                        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, p0);
                    }
                    catch (Exception e) {
                        catch (Exception e) {
                            CrashReport.postCatchedException(e);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: g$b ===
    // Source file: SourceFile
    public final class g$b implements com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler {
        g$b() {
            super();
        }

        public void onFailure(com.onesignal.OneSignal$ExternalIdError p0) {
            t.f(p0, "externalIdError");
        }

        public void onSuccess(org.json.JSONObject p0) {
            t.f(p0, "results");
            try {
                StringBuilder v3 = new StringBuilder();
                v3.append("Set external user id done with results : ");
                v3.append(p0);
                String v3 = v3.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v3);
                boolean v3 = p0.has("push");
            }
            if (v3 != 0) {
                try {
                    JSONObject v3 = p0.getJSONObject("push");
                    boolean v3 = v3.has("success");
                    if (v3 != 0) {
                        JSONObject v1 = p0.getJSONObject("push");
                        boolean v1 = v1.getBoolean("success");
                        StringBuilder v3 = new StringBuilder();
                        v3.append("Set external user id for push status:");
                        v3.append(v1);
                        String v1 = v3.toString();
                        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v1);
                    }
                }
                boolean v1 = p0.has("email");
                if (v1 != 0) {
                    JSONObject v1 = p0.getJSONObject("email");
                    boolean v1 = v1.has("success");
                    if (v1 != 0) {
                        JSONObject p0 = p0.getJSONObject("email");
                        boolean p0 = p0.getBoolean("success");
                        StringBuilder v0 = new StringBuilder();
                        v0.append("Sets external user id for email status: ");
                        v0.append(p0);
                        String p0 = v0.toString();
                        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, p0);
                    }
                    catch (Exception e) {
                        catch (Exception e) {
                            CrashReport.postCatchedException(e);
                        }
                    }
                }
            }
        }

    }
}
