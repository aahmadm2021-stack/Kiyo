package com.onesignal;

import com.amazon.device.messaging.ADM;

// Source file: SourceFile
public class PushRegistratorADM implements com.onesignal.PushRegistrator {
    private static boolean callbackSuccessful;
    private static com.onesignal.PushRegistrator$RegisteredHandler registeredCallback;

    static {
        return;
    }

    public PushRegistratorADM() {
        super();
    }

    static boolean access$000() {
        return PushRegistratorADM.callbackSuccessful;
    }

    public static void fireCallback(String p0) {
        if (PushRegistratorADM.registeredCallback == 0) {
            return;
        }
        PushRegistratorADM.callbackSuccessful = 1;
        PushRegistratorADM.registeredCallback.complete(p0, 1);
    }

    public void registerForPush(android.content.Context p0, String p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
        PushRegistratorADM.registeredCallback = p2;
        PushRegistratorADM$1 v0 = new PushRegistratorADM$1(this, p0, p2);
        Thread p1 = new Thread(v0);
        p1.start();
    }

    // === Inner / Anonymous Class: PushRegistratorADM$1 ===
    // Source file: SourceFile
    class PushRegistratorADM$1 implements Runnable {
        final com.onesignal.PushRegistratorADM this$0;
        final com.onesignal.PushRegistrator$RegisteredHandler val$callback;
        final android.content.Context val$context;

        PushRegistratorADM$1(com.onesignal.PushRegistratorADM p0, android.content.Context p1, com.onesignal.PushRegistrator$RegisteredHandler p2) {
            this.this$0 = p0;
            this.val$context = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            ADM v0 = new ADM(this.val$context);
            String v1 = v0.getRegistrationId();
            if (v1 == 0) {
                v0.startRegister();
            } else {
                StringBuilder v2 = new StringBuilder();
                v2.append("ADM Already registered with ID:");
                v2.append(v1);
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
                this.val$callback.complete(v1, 1);
            }
            try {
                Thread.sleep(30000, v1);
            }
            catch (InterruptedException e) {
                boolean v0 = PushRegistratorADM.access$000();
                if (v0 == 0) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions.");
                    PushRegistratorADM.fireCallback(0);
                }
            }
        }

    }
}
