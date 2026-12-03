package com.onesignal;

// Source file: SourceFile
class DelayedConsentInitializationParameters {
    private final String appId;
    private final android.content.Context context;

    DelayedConsentInitializationParameters(android.content.Context p0, String p1) {
        super();
        this.context = p0;
        this.appId = p1;
    }

    String getAppId() {
        return this.appId;
    }

    android.content.Context getContext() {
        return this.context;
    }

}