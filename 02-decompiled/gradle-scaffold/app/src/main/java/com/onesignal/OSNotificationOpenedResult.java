package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
public class OSNotificationOpenedResult implements com.onesignal.OneSignal$EntryStateListener {
    private static final long PROCESS_NOTIFICATION_TIMEOUT;
    private com.onesignal.OSNotificationAction action;
    private boolean isComplete;
    private com.onesignal.OSNotification notification;
    private final com.onesignal.OSTimeoutHandler timeoutHandler;
    private final Runnable timeoutRunnable;

    public OSNotificationOpenedResult(com.onesignal.OSNotification p0, com.onesignal.OSNotificationAction p1) {
        super();
        this.isComplete = 0;
        this.notification = p0;
        this.action = p1;
        OSTimeoutHandler p0 = OSTimeoutHandler.getTimeoutHandler();
        this.timeoutHandler = p0;
        OSNotificationOpenedResult$1 p1 = new OSNotificationOpenedResult$1(this);
        this.timeoutRunnable = p1;
        p0.startTimeout(5000, v1, p1);
    }

    static void access$000(com.onesignal.OSNotificationOpenedResult p0, boolean p1) {
        p0.complete(p1);
    }

    private void complete(boolean p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSNotificationOpenedResult complete called with opened: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        this.timeoutHandler.destroyTimeout(this.timeoutRunnable);
        if (this.isComplete != 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSNotificationOpenedResult already completed");
            return;
        }
        this.isComplete = 1;
        if ("OSNotificationOpenedResult already completed" != 0) {
            String p0 = this.notification.getNotificationId();
            OneSignal.applicationOpenedByNotification(p0);
        }
        OneSignal.removeEntryStateListener(this);
    }

    public com.onesignal.OSNotificationAction getAction() {
        return this.action;
    }

    public com.onesignal.OSNotification getNotification() {
        return this.notification;
    }

    public void onEntryStateChange(com.onesignal.OneSignal$AppEntryAction p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSNotificationOpenedResult onEntryStateChange called with appEntryState: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        boolean p0 = OneSignal$AppEntryAction.APP_CLOSE.equals(p0);
        this.complete(p0);
    }

    @Deprecated
    public String stringify() {
        JSONObject v0 = new JSONObject();
        try {
            JSONObject v2 = this.action.toJSONObject();
            v0.put("action", v2);
            JSONObject v2 = this.notification.toJSONObject();
            v0.put("notification", v2);
        }
        catch (JSONException e) {
            e.printStackTrace();
            String v0 = v0.toString();
            return v0;
        }
    }

    public org.json.JSONObject toJSONObject() {
        JSONObject v0 = new JSONObject();
        try {
            JSONObject v2 = this.action.toJSONObject();
            v0.put("action", v2);
            JSONObject v2 = this.notification.toJSONObject();
            v0.put("notification", v2);
        }
        catch (JSONException e) {
            e.printStackTrace();
            return v0;
        }
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("OSNotificationOpenedResult{notification=");
        v0.append(this.notification);
        v0.append(", action=");
        v0.append(this.action);
        v0.append(", isComplete=");
        v0.append(this.isComplete);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: OSNotificationOpenedResult$1 ===
    // Source file: SourceFile
    class OSNotificationOpenedResult$1 implements Runnable {
        final com.onesignal.OSNotificationOpenedResult this$0;

        OSNotificationOpenedResult$1(com.onesignal.OSNotificationOpenedResult p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Running complete from OSNotificationOpenedResult timeout runnable!");
            OSNotificationOpenedResult.access$000(this.this$0, 0);
        }

    }
}
