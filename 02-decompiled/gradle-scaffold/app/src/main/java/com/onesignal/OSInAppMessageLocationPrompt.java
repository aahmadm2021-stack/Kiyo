package com.onesignal;

// Source file: SourceFile
class OSInAppMessageLocationPrompt extends com.onesignal.OSInAppMessagePrompt {
    static final String LOCATION_PROMPT_KEY;

    OSInAppMessageLocationPrompt() {
        super();
    }

    String getPromptKey() {
        return "location";
    }

    void handlePrompt(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0) {
        OneSignal.promptLocation(p0, 1);
    }

}