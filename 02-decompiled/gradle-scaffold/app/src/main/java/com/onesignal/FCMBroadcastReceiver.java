package com.onesignal;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import org.json.JSONObject;

// Source file: SourceFile
public class FCMBroadcastReceiver extends androidx.legacy.content.WakefulBroadcastReceiver {
    private static final String FCM_RECEIVE_ACTION;
    private static final String FCM_TYPE;
    private static final String MESSAGE_TYPE_EXTRA_KEY;

    public FCMBroadcastReceiver() {
        super();
    }

    static void access$000(com.onesignal.FCMBroadcastReceiver p0) {
        p0.setSuccessfulResultCode();
    }

    static void access$100(com.onesignal.FCMBroadcastReceiver p0) {
        p0.setAbort();
    }

    private static boolean isFCMMessage(android.content.Intent p0) {
        String v0 = p0.getAction();
        boolean v0 = "com.google.android.c2dm.intent.RECEIVE".equals(v0);
        if (v0 != 0) {
            String p0 = p0.getStringExtra("message_type");
            if (p0 != 0) {
                boolean p0 = "gcm".equals(p0);
                if (p0 != 0) {
                }
                return 1;
            }
        }
    }

    private static void processOrderBroadcast(android.content.Context p0, android.content.Intent p1, android.os.Bundle p2, com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback p3) {
        boolean p1 = FCMBroadcastReceiver.isFCMMessage(p1);
        if (p1 == 0) {
            p3.onBundleProcessed(0);
        }
        FCMBroadcastReceiver$2 p1 = new FCMBroadcastReceiver$2(p3, p0, p2);
        NotificationBundleProcessor.processBundleFromReceiver(p0, p2, p1);
    }

    private void setAbort() {
        boolean v0 = this.isOrderedBroadcast();
        if (v0 != 0) {
            this.abortBroadcast();
            this.setResultCode(-1);
        }
    }

    private static com.onesignal.BundleCompat setCompatBundleForServer(android.os.Bundle p0, com.onesignal.BundleCompat p1) {
        JSONObject p0 = NotificationBundleProcessor.bundleAsJSONObject(p0);
        String p0 = p0.toString();
        p1.putString("json_payload", p0);
        OSTime p0 = OneSignal.getTime();
        long v0 = p0.getCurrentTimeMillis();
        Long p0 = Long.valueOf((v0 / 1000), v1);
        p1.putLong("timestamp", p0);
        return p1;
    }

    private void setSuccessfulResultCode() {
        boolean v0 = this.isOrderedBroadcast();
        if (v0 != 0) {
            this.setResultCode(-1);
        }
    }

    static void startFCMService(android.content.Context p0, android.os.Bundle p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("startFCMService from: ");
        v1.append(p0);
        v1.append(" and bundle: ");
        v1.append(p1);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        boolean v1 = NotificationBundleProcessor.hasRemoteResource(p1);
        if (v1 == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "startFCMService with no remote resources, no need for services");
            BundleCompat v0 = BundleCompatFactory.getInstance();
            BundleCompat p1 = FCMBroadcastReceiver.setCompatBundleForServer(p1, v0);
            NotificationBundleProcessor.processFromFCMIntentService(p0, p1);
            return;
        }
        String v0 = p1.getString("pri", "0");
        int v0 = Integer.parseInt(v0);
        if (v0 > 9) {
        } else {
        }
        if (0 == 0) {
            if (Build$VERSION.SDK_INT >= 26) {
                FCMBroadcastReceiver.startFCMServiceWithJobIntentService(p0, p1);
            } else {
                try {
                    FCMBroadcastReceiver.startFCMServiceWithWakefulService(p0, p1);
                }
                catch (IllegalStateException e) {
                    FCMBroadcastReceiver.startFCMServiceWithJobIntentService(p0, p1);
                }
            }
        }
    }

    @TargetApi(21)
    private static void startFCMServiceWithJobIntentService(android.content.Context p0, android.os.Bundle p1) {
        BundleCompat v0 = BundleCompatFactory.getInstance();
        BundleCompat p1 = FCMBroadcastReceiver.setCompatBundleForServer(p1, v0);
        Intent v0 = new Intent(p0, FCMIntentJobService.class);
        Object p1 = p1.getBundle();
        v0.putExtra("Bundle:Parcelable:Extras", ((Parcelable) p1));
        FCMIntentJobService.enqueueWork(p0, v0);
    }

    private static void startFCMServiceWithWakefulService(android.content.Context p0, android.os.Bundle p1) {
        String v1 = p0.getPackageName();
        String v2 = FCMIntentService.class.getName();
        ComponentName v0 = new ComponentName(v1, v2);
        BundleCompatBundle v1 = new BundleCompatBundle();
        BundleCompat p1 = FCMBroadcastReceiver.setCompatBundleForServer(p1, v1);
        Intent v1 = new Intent();
        Object p1 = p1.getBundle();
        Intent p1 = v1.replaceExtras(((Bundle) p1));
        Intent p1 = p1.setComponent(v0);
        WakefulBroadcastReceiver.startWakefulService(p0, p1);
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        Bundle v0 = p1.getExtras();
        if (v0 != 0) {
            String v1 = v0.getString("from");
            boolean v1 = "google.com/iid".equals(v1);
            if (v1 != 0) {
            } else {
                OneSignal.initWithContext(p0);
                FCMBroadcastReceiver$1 v1 = new FCMBroadcastReceiver$1(this);
                FCMBroadcastReceiver.processOrderBroadcast(p0, p1, v0, v1);
            }
        }
    }

    // === Inner / Anonymous Class: FCMBroadcastReceiver$1 ===
    // Source file: SourceFile
    class FCMBroadcastReceiver$1 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final com.onesignal.FCMBroadcastReceiver this$0;

        FCMBroadcastReceiver$1(com.onesignal.FCMBroadcastReceiver p0) {
            this.this$0 = p0;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            if (p0 == 0) {
                FCMBroadcastReceiver.access$000(this.this$0);
                return;
            }
            boolean v0 = this.this$0.isDup();
            if (v0 == 0) {
                boolean p0 = this.this$0.isWorkManagerProcessing();
                if (p0 != 0) {
                } else {
                    FCMBroadcastReceiver.access$000(this.this$0);
                    return;
                }
            }
            FCMBroadcastReceiver.access$100(this.this$0);
        }

    }

    // === Inner / Anonymous Class: FCMBroadcastReceiver$2 ===
    // Source file: SourceFile
    class FCMBroadcastReceiver$2 implements com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback {
        final android.os.Bundle val$bundle;
        final android.content.Context val$context;
        final com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback val$fcmBundleReceiver;

        FCMBroadcastReceiver$2(com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback p0, android.content.Context p1, android.os.Bundle p2) {
            this.val$fcmBundleReceiver = p0;
            this.val$context = p1;
            this.val$bundle = p2;
            super();
        }

        public void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0) {
            if (p0 != 0) {
                boolean v0 = p0.processed();
                if (v0 != 0) {
                    this.val$fcmBundleReceiver.onBundleProcessed(p0);
                    return;
                }
            }
            FCMBroadcastReceiver.startFCMService(this.val$context, this.val$bundle);
            this.val$fcmBundleReceiver.onBundleProcessed(p0);
        }

    }
}
