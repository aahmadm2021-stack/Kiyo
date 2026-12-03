package com.onesignal;

import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Method;

// Source file: SourceFile
class PushRegistratorFCM extends com.onesignal.PushRegistratorAbstractGoogle {
    private static final String FCM_APP_NAME;
    private final android.content.Context context;
    private com.google.firebase.FirebaseApp firebaseApp;
    private final com.onesignal.PushRegistratorFCM$Params params;

    PushRegistratorFCM(android.content.Context p0, com.onesignal.PushRegistratorFCM$Params p1) {
        super();
        this.context = p0;
        if (p1 == 0) {
            PushRegistratorFCM$Params p0 = new PushRegistratorFCM$Params();
            this.params = p0;
        } else {
            this.params = p1;
        }
    }

    @Deprecated
    private String getTokenWithClassFirebaseInstanceId(String p0) {
        try {
            Class v1 = Class.forName("com.google.firebase.iid.FirebaseInstanceId");
            new Class[][1][0] = FirebaseApp.class;
            Method v1 = v1.getMethod("getInstance", new Class[][1]);
            new Object[][1][0] = this.firebaseApp;
            Object v1 = v1.invoke(0, new Object[][1]);
            Class v2 = v1.getClass();
            new Class[][2][0] = String.class;
            new Class[][2][1] = String.class;
            Method v0 = v2.getMethod("getToken", new Class[][2]);
            new Object[][2][0] = p0;
            new Object[][2][1] = "FCM";
            Object p0 = v0.invoke(v1, new Object[][2]);
        }
        return ((String) p0);
        catch (InvocationTargetException e) {
            catch (IllegalAccessException e) {
                catch (NoSuchMethodException e) {
                    catch (ClassNotFoundException e) {
                        Error v0 = new Error("Reflection error on FirebaseInstanceId.getInstance(firebaseApp).getToken(senderId, FirebaseMessaging.INSTANCE_ID_SCOPE)", e);
                        throw v0;
                    }
                }
            }
        }
    }

    private String getTokenWithClassFirebaseMessaging() {
        Object v0 = this.firebaseApp.get(FirebaseMessaging.class);
        Task v0 = ((FirebaseMessaging) v0).getToken();
        try {
            Object v1 = Tasks.await(v0);
        }
        return ((String) v1);
        catch (ExecutionException e) {
            Exception v0 = v0.getException();
            throw v0;
        }
    }

    private void initFirebaseApp(String p0) {
        if (this.firebaseApp != 0) {
            return;
        }
        FirebaseOptions$Builder v0 = new FirebaseOptions$Builder();
        FirebaseOptions$Builder p0 = v0.setGcmSenderId(p0);
        String v0 = PushRegistratorFCM$Params.access$200(this.params);
        FirebaseOptions$Builder p0 = p0.setApplicationId(v0);
        String v0 = PushRegistratorFCM$Params.access$100(this.params);
        FirebaseOptions$Builder p0 = p0.setApiKey(v0);
        String v0 = PushRegistratorFCM$Params.access$000(this.params);
        FirebaseOptions$Builder p0 = p0.setProjectId(v0);
        FirebaseOptions p0 = p0.build();
        FirebaseApp p0 = FirebaseApp.initializeApp(this.context, p0, "ONESIGNAL_SDK_FCM_APP_NAME");
        this.firebaseApp = p0;
    }

    String getProviderName() {
        return "FCM";
    }

    String getToken(String p0) {
        this.initFirebaseApp(p0);
        try {
            String p0 = this.getTokenWithClassFirebaseMessaging();
        }
        return p0;
        catch (NoClassDefFoundError e) {
            catch (NoSuchMethodError e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.INFO, "FirebaseMessaging.getToken not found, attempting to use FirebaseInstanceId.getToken");
                String p0 = this.getTokenWithClassFirebaseInstanceId(p0);
                return p0;
            }
        }
    }

    // === Inner / Anonymous Class: PushRegistratorFCM$Params ===
    // Source file: SourceFile
    class PushRegistratorFCM$Params {
        private static final String FCM_DEFAULT_API_KEY_BASE64;
        private static final String FCM_DEFAULT_APP_ID;
        private static final String FCM_DEFAULT_PROJECT_ID;
        private final String apiKey;
        private final String appId;
        private final String projectId;

        PushRegistratorFCM$Params() {
            super(0, 0, 0);
        }

        PushRegistratorFCM$Params(String p0, String p1, String p2) {
            super();
            if (p0 != 0) {
            } else {
            }
            this.projectId = "onesignal-shared-public";
            if (p1 != 0) {
            } else {
            }
            this.appId = "1:754795614042:android:c682b8144a8dd52bc1ad63";
            byte[] p1 = Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0);
            String p0 = new String(p1);
            if (p2 != 0) {
            } else {
            }
            this.apiKey = p0;
        }

        static String access$000(com.onesignal.PushRegistratorFCM$Params p0) {
            return p0.projectId;
        }

        static String access$100(com.onesignal.PushRegistratorFCM$Params p0) {
            return p0.apiKey;
        }

        static String access$200(com.onesignal.PushRegistratorFCM$Params p0) {
            return p0.appId;
        }

    }
}
