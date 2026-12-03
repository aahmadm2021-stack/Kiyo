package com.onesignal;

// Source file: SourceFile
public final class l implements com.onesignal.OneSignal$PromptForPushNotificationPermissionResponseHandler {
    public final com.onesignal.OneSignal$OSPromptActionCompletionCallback a;

    public l(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0) {
        super();
        this.a = p0;
    }

    public final void response(boolean p0) {
        OSInAppMessagePushPrompt.a(this.a, p0);
    }

}