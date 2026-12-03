package com.onesignal;

// Source file: SourceFile
public class OSInAppMessagePushPrompt extends com.onesignal.OSInAppMessagePrompt {
    static final String PUSH_PROMPT_KEY;

    public OSInAppMessagePushPrompt() {
        super();
    }

    public static void a(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0, boolean p1) {
        OSInAppMessagePushPrompt.lambda$handlePrompt$0(p0, p1);
    }

    private static void lambda$handlePrompt$0(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0, boolean p1) {
        if (p1 != 0) {
        } else {
        }
        p0.onCompleted(OneSignal$PromptActionResult.PERMISSION_DENIED);
    }

    String getPromptKey() {
        return "push";
    }

    void handlePrompt(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0) {
        l v0 = new l(p0);
        OneSignal.promptForPushNotifications(1, v0);
    }

}