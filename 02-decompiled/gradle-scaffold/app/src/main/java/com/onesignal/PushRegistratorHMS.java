package com.onesignal;

import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;

// Source file: SourceFile
class PushRegistratorHMS implements com.onesignal.PushRegistrator {
    static final String HMS_CLIENT_APP_ID;
    private static final int NEW_TOKEN_TIMEOUT_MS;
    private static boolean callbackSuccessful;
    private static com.onesignal.PushRegistrator$RegisteredHandler registeredHandler;

    PushRegistratorHMS() {
        super();
    }

    static void access$000(com.onesignal.PushRegistratorHMS p0, android.content.Context p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
        p0.getHMSTokenTask(p1, p2);
    }

    private static void doTimeOutWait() {
        try {
            Thread.sleep(30000, v1);
        }
        catch (InterruptedException e) {
        }
    }

    static void fireCallback(String p0) {
        if (PushRegistratorHMS.registeredHandler == 0) {
            return;
        }
        PushRegistratorHMS.callbackSuccessful = 1;
        PushRegistratorHMS.registeredHandler.complete(p0, 1);
    }

    private void getHMSTokenTask(android.content.Context p0, com.onesignal.PushRegistrator$RegisteredHandler p1) {
        synchronized (this) {
            try {
                boolean v0 = OSUtils.hasAllHMSLibrariesForPushKit();
                if (v0 == 0) {
                    p1.complete(0, -28);
                }
                return;
            }
            try {
                AGConnectServicesConfig v0 = AGConnectServicesConfig.fromContext(0);
                String v0 = v0.getString("client/app_id");
                HmsInstanceId p0 = HmsInstanceId.getInstance(0);
                String p0 = p0.getToken(v0, "HCM");
                boolean v0 = TextUtils.isEmpty(p0);
                if (v0 == 0) {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("Device registered for HMS, push token = ");
                    v1.append(p0);
                    String v1 = v1.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v1);
                    p1.complete(p0, 1);
                } else {
                    this.waitForOnNewPushTokenEvent(p1);
                }
            }
        }
        return;
        catch (Throwable e) {
            catch (Throwable e) {
            }
            throw e;
        }
    }

    private void waitForOnNewPushTokenEvent(com.onesignal.PushRegistrator$RegisteredHandler p0) {
        PushRegistratorHMS.doTimeOutWait();
        if (PushRegistratorHMS.callbackSuccessful == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "HmsMessageServiceOneSignal.onNewToken timed out.");
            p0.complete(0, -25);
        }
    }

    public void registerForPush(android.content.Context p0, String p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
        PushRegistratorHMS.registeredHandler = p2;
        PushRegistratorHMS$1 v0 = new PushRegistratorHMS$1(this, p0, p2);
        Thread p1 = new Thread(v0, "OS_HMS_GET_TOKEN");
        p1.start();
    }

    // === Inner / Anonymous Class: PushRegistratorHMS$1 ===
    // Source file: SourceFile
    class PushRegistratorHMS$1 implements Runnable {
        final com.onesignal.PushRegistratorHMS this$0;
        final com.onesignal.PushRegistrator$RegisteredHandler val$callback;
        final android.content.Context val$context;

        PushRegistratorHMS$1(com.onesignal.PushRegistratorHMS p0, android.content.Context p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
            this.this$0 = p0;
            this.val$context = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            try {
                PushRegistratorHMS.access$000(this.this$0, this.val$context, this.val$callback);
            }
            catch (ApiException e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "HMS ApiException getting Huawei push token!", e);
                int v0 = e.getStatusCode();
                if (v0 == 907135000) {
                } else {
                }
                this.val$callback.complete(0, -27);
            }
        }

    }
}
