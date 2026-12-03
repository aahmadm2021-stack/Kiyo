package com.onesignal;

// Source file: SourceFile
public abstract class OSInAppMessageLifecycleHandler {
    public OSInAppMessageLifecycleHandler() {
        super();
    }

    public void onDidDismissInAppMessage(com.onesignal.OSInAppMessage p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSInAppMessageLifecycleHandler: IAM Did Dismiss: ");
        String p0 = p0.getMessageId();
        v1.append(p0);
        String p0 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p0);
    }

    public void onDidDisplayInAppMessage(com.onesignal.OSInAppMessage p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSInAppMessageLifecycleHandler: IAM Did Display: ");
        String p0 = p0.getMessageId();
        v1.append(p0);
        String p0 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p0);
    }

    public void onWillDismissInAppMessage(com.onesignal.OSInAppMessage p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSInAppMessageLifecycleHandler: IAM Will Dismiss: ");
        String p0 = p0.getMessageId();
        v1.append(p0);
        String p0 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p0);
    }

    public void onWillDisplayInAppMessage(com.onesignal.OSInAppMessage p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OSInAppMessageLifecycleHandler: IAM Will Display: ");
        String p0 = p0.getMessageId();
        v1.append(p0);
        String p0 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p0);
    }

}