package com.onesignal;

// Source file: SourceFile
class OSInAppMessageDummyController extends com.onesignal.OSInAppMessageController {
    OSInAppMessageDummyController(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSTaskController p1, com.onesignal.OSLogger p2, com.onesignal.OSSharedPreferences p3, com.onesignal.language.LanguageContext p4) {
        this.<init>(p0, p1, p2, p3, p4);
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)V
    void addTriggers(java.util.Map p0) {
        return;
    }

    void cleanCachedInAppMessages() {
        return;
    }

    void displayPreviewMessage(String p0) {
        return;
    }

    com.onesignal.OSInAppMessageInternal getCurrentDisplayedInAppMessage() {
        return 0;
    }

    Object getTriggerValue(String p0) {
        return 0;
    }

    public void initRedisplayData() {
        return;
    }

    void initWithCachedInAppMessages() {
        return;
    }

    boolean isInAppMessageShowing() {
        return 0;
    }

    public void messageTriggerConditionChanged() {
        return;
    }

    public void messageWasDismissed(com.onesignal.OSInAppMessageInternal p0) {
        return;
    }

    void onMessageActionOccurredOnMessage(com.onesignal.OSInAppMessageInternal p0, org.json.JSONObject p1) {
        return;
    }

    void onMessageActionOccurredOnPreview(com.onesignal.OSInAppMessageInternal p0, org.json.JSONObject p1) {
        return;
    }

    void receivedInAppMessageJson(org.json.JSONArray p0) {
        return;
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    void removeTriggersForKeys(java.util.Collection p0) {
        return;
    }

    void setInAppMessagingEnabled(boolean p0) {
        return;
    }

}