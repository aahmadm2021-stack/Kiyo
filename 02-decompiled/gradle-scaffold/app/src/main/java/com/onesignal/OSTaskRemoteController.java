package com.onesignal;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

// Source file: SourceFile
class OSTaskRemoteController extends com.onesignal.OSTaskController {
    static final String APP_LOST_FOCUS;
    static final String CLEAR_NOTIFICATIONS;
    static final String GET_TAGS;
    static final String HANDLE_NOTIFICATION_OPEN;
    static final String IDS_AVAILABLE;
    static final String LOGOUT_EMAIL;
    static final String LOGOUT_SMS_NUMBER;
    static final java.util.HashSet METHODS_AVAILABLE_FOR_DELAY;
    static final String PAUSE_IN_APP_MESSAGES;
    static final String PROMPT_LOCATION;
    static final String REMOVE_GROUPED_NOTIFICATIONS;
    static final String REMOVE_NOTIFICATION;
    static final String SEND_OUTCOME;
    static final String SEND_OUTCOME_WITH_VALUE;
    static final String SEND_TAG;
    static final String SEND_TAGS;
    static final String SEND_UNIQUE_OUTCOME;
    static final String SET_DISABLE_GMS_MISSING_PROMPT;
    static final String SET_EMAIL;
    static final String SET_EXTERNAL_USER_ID;
    static final String SET_IN_APP_MESSAGE_LIFECYCLE_HANDLER;
    static final String SET_LANGUAGE;
    static final String SET_LOCATION_SHARED;
    static final String SET_REQUIRES_USER_PRIVACY_CONSENT;
    static final String SET_SMS_NUMBER;
    static final String SET_SUBSCRIPTION;
    static final String SYNC_HASHED_EMAIL;
    static final String UNSUBSCRIBE_WHEN_NOTIFICATION_ARE_DISABLED;
    private final com.onesignal.OSRemoteParamController paramController;

    static {
        String[] v1 = new String[]{"getTags()", "setSMSNumber()", "setEmail()", "logoutSMSNumber()", "logoutEmail()", "syncHashedEmail()", "setExternalUserId()", "setLanguage()", "setSubscription()", "promptLocation()", "idsAvailable()", "sendTag()", "sendTags()", "setLocationShared()", "setDisableGMSMissingPrompt()", "setRequiresUserPrivacyConsent()", "unsubscribeWhenNotificationsAreDisabled()", "handleNotificationOpen()", "onAppLostFocus()", "sendOutcome()", "sendUniqueOutcome()", "sendOutcomeWithValue()", "removeGroupedNotifications()", "removeNotification()", "clearOneSignalNotifications()"};
        List v1 = Arrays.asList(v1);
        HashSet v0 = new HashSet(v1);
        OSTaskRemoteController.METHODS_AVAILABLE_FOR_DELAY = v0;
    }

    OSTaskRemoteController(com.onesignal.OSRemoteParamController p0, com.onesignal.OSLogger p1) {
        super(p1);
        this.paramController = p0;
    }

    boolean shouldQueueTaskForInit(String p0) {
        boolean v0 = this.paramController.isRemoteParamsCallDone();
        if (v0 == 0) {
            boolean p0 = OSTaskRemoteController.METHODS_AVAILABLE_FOR_DELAY.contains(p0);
            if (p0 != 0) {
            } else {
            }
            return 0;
        }
    }

}