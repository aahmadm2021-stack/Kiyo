package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import java.util.HashMap;

// Source file: SourceFile
public class PermissionsActivity extends android.app.Activity {
    private static final int DELAY_TIME_CALLBACK_CALL;
    private static final String INTENT_EXTRA_ANDROID_PERMISSION_STRING;
    private static final String INTENT_EXTRA_CALLBACK_CLASS;
    private static final String INTENT_EXTRA_PERMISSION_TYPE;
    private static final int ONESIGNAL_PERMISSION_REQUEST_CODE;
    private static final int REQUEST_SETTINGS;
    private static final String TAG;
    private static com.onesignal.ActivityLifecycleHandler$ActivityAvailableListener activityAvailableListener;
    private static final java.util.HashMap callbackMap;
    private static boolean fallbackToSettings;
    private static boolean neverAskAgainClicked;
    private static boolean waiting;
    private String androidPermissionString;
    private String permissionRequestType;

    static {
        HashMap v0 = new HashMap();
        PermissionsActivity.callbackMap = v0;
    }

    public PermissionsActivity() {
        super();
    }

    static String access$000(com.onesignal.PermissionsActivity p0) {
        return p0.permissionRequestType;
    }

    static java.util.HashMap access$100() {
        return PermissionsActivity.callbackMap;
    }

    static boolean access$200(com.onesignal.PermissionsActivity p0) {
        boolean p0 = p0.shouldShowSettings();
        return p0;
    }

    private void handleBundleParams(android.os.Bundle p0) {
        this.reregisterCallbackHandlers(p0);
        String v0 = p0.getString("INTENT_EXTRA_PERMISSION_TYPE");
        this.permissionRequestType = v0;
        String p0 = p0.getString("INTENT_EXTRA_ANDROID_PERMISSION_STRING");
        this.androidPermissionString = p0;
        this.requestPermission(p0);
    }

    public static void registerAsCallback(String p0, com.onesignal.PermissionsActivity$PermissionCallback p1) {
        PermissionsActivity.callbackMap.put(p0, p1);
    }

    private void requestPermission(String p0) {
        if (PermissionsActivity.waiting == 0) {
            PermissionsActivity.waiting = 1;
            boolean v1 = AndroidSupportV4Compat$ActivityCompat.shouldShowRequestPermissionRationale(this, p0);
            PermissionsActivity.neverAskAgainClicked = (1 ^ v1);
            String[] p0 = new String[]{p0};
            AndroidSupportV4Compat$ActivityCompat.requestPermissions(this, p0, 2);
        }
    }

    private void reregisterCallbackHandlers(android.os.Bundle p0) {
        String p0 = p0.getString("INTENT_EXTRA_CALLBACK_CLASS");
        try {
            Class.forName(p0);
        }
        return;
        catch (ClassNotFoundException e) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Could not find callback class for PermissionActivity: ");
            v1.append(p0);
            String p0 = v1.toString();
            RuntimeException v0 = new RuntimeException(p0);
            throw v0;
        }
    }

    private boolean shouldShowSettings() {
        if (PermissionsActivity.fallbackToSettings != 0) {
            if (PermissionsActivity.neverAskAgainClicked != 0) {
                boolean v0 = AndroidSupportV4Compat$ActivityCompat.shouldShowRequestPermissionRationale(this, this.androidPermissionString);
                if (v0 == 0) {
                } else {
                }
                return 0;
            }
        }
    }

    // Signature: (ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Class<*>;)V
    static void startPrompt(boolean p0, String p1, String p2, Class p3) {
        if (PermissionsActivity.waiting != 0) {
            return;
        }
        PermissionsActivity.fallbackToSettings = p0;
        PermissionsActivity$2 p0 = new PermissionsActivity$2(p1, p2, p3);
        PermissionsActivity.activityAvailableListener = p0;
        ActivityLifecycleHandler p0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        if (p0 != 0) {
            p0.addActivityAvailableListener(PermissionsActivity.TAG, PermissionsActivity.activityAvailableListener);
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        OneSignal.initWithContext(this);
        Intent p0 = this.getIntent();
        Bundle p0 = p0.getExtras();
        this.handleBundleParams(p0);
    }

    protected void onNewIntent(android.content.Intent p0) {
        this.onNewIntent(p0);
        Bundle p0 = p0.getExtras();
        this.handleBundleParams(p0);
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        PermissionsActivity.waiting = 0;
        if (p0 == 2) {
            Handler p0 = new Handler();
            PermissionsActivity$1 p1 = new PermissionsActivity$1(this, p2);
            p0.postDelayed(p1, 500, v1);
        }
        ActivityLifecycleHandler p0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        if (p0 != 0) {
            p0.removeActivityAvailableListener(PermissionsActivity.TAG);
        }
        this.finish();
        this.overridePendingTransition(R$anim.onesignal_fade_in, R$anim.onesignal_fade_out);
    }

    // === Inner / Anonymous Class: PermissionsActivity$1 ===
    // Source file: SourceFile
    class PermissionsActivity$1 implements Runnable {
        final com.onesignal.PermissionsActivity this$0;
        final int[] val$grantResults;

        PermissionsActivity$1(com.onesignal.PermissionsActivity p0, int[] p1) {
            this.this$0 = p0;
            this.val$grantResults = p1;
            super();
        }

        public void run() {
            if (this.val$grantResults.length > 0) {
                if (this.val$grantResults[0] == 0) {
                }
            }
            HashMap v0 = PermissionsActivity.access$100();
            String v1 = PermissionsActivity.access$000(this.this$0);
            Object v0 = v0.get(v1);
            if (((PermissionsActivity$PermissionCallback) v0) != 0) {
                if (1 != 0) {
                    ((PermissionsActivity$PermissionCallback) v0).onAccept();
                } else {
                    boolean v1 = PermissionsActivity.access$200(this.this$0);
                    ((PermissionsActivity$PermissionCallback) v0).onReject(v1);
                }
                return;
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("Missing handler for permissionRequestType: ");
            String v2 = PermissionsActivity.access$000(this.this$0);
            v1.append(v2);
            String v1 = v1.toString();
            RuntimeException v0 = new RuntimeException(v1);
            throw v0;
        }

    }

    // === Inner / Anonymous Class: PermissionsActivity$2 ===
    // Source file: SourceFile
    class PermissionsActivity$2 extends com.onesignal.ActivityLifecycleHandler$ActivityAvailableListener {
        final String val$androidPermissionString;
        final Class val$callbackClass;
        final String val$permissionRequestType;

        PermissionsActivity$2(String p0, String p1, Class p2) {
            this.val$permissionRequestType = p0;
            this.val$androidPermissionString = p1;
            this.val$callbackClass = p2;
            super();
        }

        public void available(android.app.Activity p0) {
            Class v0 = p0.getClass();
            boolean v0 = v0.equals(PermissionsActivity.class);
            if (v0 == 0) {
                Intent v0 = new Intent(p0, PermissionsActivity.class);
                v0.setFlags(131072);
                Intent v1 = v0.putExtra("INTENT_EXTRA_PERMISSION_TYPE", this.val$permissionRequestType);
                Intent v1 = v1.putExtra("INTENT_EXTRA_ANDROID_PERMISSION_STRING", this.val$androidPermissionString);
                String v2 = this.val$callbackClass.getName();
                v1.putExtra("INTENT_EXTRA_CALLBACK_CLASS", v2);
                p0.startActivity(v0);
                p0.overridePendingTransition(R$anim.onesignal_fade_in, R$anim.onesignal_fade_out);
            }
        }

    }

    // === Inner / Anonymous Class: PermissionsActivity$PermissionCallback ===
    // Source file: SourceFile
    abstract interface PermissionsActivity$PermissionCallback {
        public abstract void onAccept();

        public abstract void onReject(boolean p0);

    }
}
