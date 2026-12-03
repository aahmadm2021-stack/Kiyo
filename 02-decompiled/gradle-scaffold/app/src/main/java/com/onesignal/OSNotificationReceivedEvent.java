package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSNotificationReceivedEvent {
    private static final long PROCESS_NOTIFICATION_TIMEOUT;
    private final com.onesignal.OSNotificationController controller;
    private boolean isComplete;
    private final com.onesignal.OSNotification notification;
    private final com.onesignal.OSTimeoutHandler timeoutHandler;
    private final Runnable timeoutRunnable;

    OSNotificationReceivedEvent(com.onesignal.OSNotificationController p0, com.onesignal.OSNotification p1) {
        super();
        this.isComplete = 0;
        this.notification = p1;
        this.controller = p0;
        OSTimeoutHandler p0 = OSTimeoutHandler.getTimeoutHandler();
        this.timeoutHandler = p0;
        OSNotificationReceivedEvent$1 p1 = new OSNotificationReceivedEvent$1(this);
        this.timeoutRunnable = p1;
        p0.startTimeout(25000, v1, p1);
    }

    static void access$000(com.onesignal.OSNotificationReceivedEvent p0, com.onesignal.OSNotification p1) {
        p0.processNotification(p1);
    }

    static boolean isRunningOnMainThread() {
        boolean v0 = OSUtils.isRunningOnMainThread();
        return v0;
    }

    private void processNotification(com.onesignal.OSNotification p0) {
        OSNotification v1 = this.notification.copy();
        if (p0 != 0) {
            OSNotification p0 = p0.copy();
        } else {
        }
        this.controller.processNotification(v1, 0);
    }

    public void complete(com.onesignal.OSNotification p0) {
        synchronized (this) {
            try {
                this.timeoutHandler.destroyTimeout(this.timeoutRunnable);
                if (this.isComplete != 0) {
                    OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSNotificationReceivedEvent already completed");
                }
                return;
            }
            try {
                this.isComplete = 1;
                boolean v0 = OSNotificationReceivedEvent.isRunningOnMainThread();
                if (v0 != 0) {
                    OSNotificationReceivedEvent$2 v1 = new OSNotificationReceivedEvent$2(this, OneSignal$LOG_LEVEL.DEBUG);
                    Thread v0 = new Thread(v1, "OS_COMPLETE_NOTIFICATION");
                    v0.start();
                }
                return;
            }
            try {
                this.processNotification("OS_COMPLETE_NOTIFICATION");
            }
        }
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
                }
                throw e;
            }
        }
    }

    public com.onesignal.OSNotification getNotification() {
        return this.notification;
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            JSONObject v2 = this.notification.toJSONObject();
            v0.put("notification", v2);
            v0.put("isComplete", this.isComplete);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotificationReceivedEvent{isComplete=");
        v0.append(this.isComplete);
        v0.append(", notification=");
        v0.append(this.notification);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: OSNotificationReceivedEvent$1 ===
    // Source file: SourceFile
    class OSNotificationReceivedEvent$1 implements Runnable {
        final com.onesignal.OSNotificationReceivedEvent this$0;

        OSNotificationReceivedEvent$1(com.onesignal.OSNotificationReceivedEvent p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Running complete from OSNotificationReceivedEvent timeout runnable!");
            OSNotification v1 = this.this$0.getNotification();
            this.this$0.complete(v1);
        }

    }

    // === Inner / Anonymous Class: OSNotificationReceivedEvent$2 ===
    // Source file: SourceFile
    class OSNotificationReceivedEvent$2 implements Runnable {
        final com.onesignal.OSNotificationReceivedEvent this$0;
        final com.onesignal.OSNotification val$notification;

        OSNotificationReceivedEvent$2(com.onesignal.OSNotificationReceivedEvent p0, com.onesignal.OSNotification p1) {
            this.this$0 = p0;
            this.val$notification = p1;
            super();
        }

        public void run() {
            OSNotificationReceivedEvent.access$000(this.this$0, this.val$notification);
        }

    }
}
