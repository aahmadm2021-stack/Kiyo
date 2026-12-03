package com.onesignal;

import com.onesignal.influence.data.OSTrackerFactory;

// Source file: SourceFile
class OSRemoteParamController {
    private com.onesignal.OneSignalRemoteParams$Params remoteParams;

    OSRemoteParamController() {
        super();
        this.remoteParams = 0;
    }

    private void saveReceiveReceiptEnabled(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_RECEIVE_RECEIPTS_ENABLED", p0);
    }

    private void saveRestoreTTLFilter(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "OS_RESTORE_TTL_FILTER", this.remoteParams.restoreTTLFilter);
    }

    void clearRemoteParams() {
        this.remoteParams = 0;
    }

    boolean getClearGroupSummaryClick() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "OS_CLEAR_GROUP_SUMMARY_CLICK", 1);
        return v0;
    }

    boolean getFirebaseAnalyticsEnabled() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "GT_FIREBASE_TRACKING_ENABLED", 0);
        return v0;
    }

    com.onesignal.OneSignalRemoteParams$Params getRemoteParams() {
        return this.remoteParams;
    }

    boolean getSavedUserConsentStatus() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_USER_PROVIDED_CONSENT", 0);
        return v0;
    }

    boolean hasDisableGMSMissingPromptKey() {
        if (this.remoteParams != 0) {
            if (this.remoteParams.disableGMSMissingPrompt != 0) {
            } else {
            }
            return 0;
        }
    }

    boolean hasLocationKey() {
        if (this.remoteParams != 0) {
            if (this.remoteParams.locationShared != 0) {
            } else {
            }
            return 0;
        }
    }

    boolean hasPrivacyConsentKey() {
        if (this.remoteParams != 0) {
            if (this.remoteParams.requiresUserPrivacyConsent != 0) {
            } else {
            }
            return 0;
        }
    }

    boolean hasUnsubscribeNotificationKey() {
        if (this.remoteParams != 0) {
            if (this.remoteParams.unsubscribeWhenNotificationsDisabled != 0) {
            } else {
            }
            return 0;
        }
    }

    boolean isGMSMissingPromptDisable() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISABLE_GMS_MISSING_PROMPT", 0);
        return v0;
    }

    boolean isLocationShared() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_LOCATION_SHARED", 1);
        return v0;
    }

    boolean isPrivacyConsentRequired() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_REQUIRES_USER_PRIVACY_CONSENT", 0);
        return v0;
    }

    boolean isReceiveReceiptEnabled() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_RECEIVE_RECEIPTS_ENABLED", 0);
        return v0;
    }

    boolean isRemoteParamsCallDone() {
        if (this.remoteParams != 0) {
        } else {
        }
        return 0;
    }

    boolean isRestoreTTLFilterActive() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "OS_RESTORE_TTL_FILTER", 1);
        return v0;
    }

    void saveGMSMissingPromptDisable(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISABLE_GMS_MISSING_PROMPT", p0);
    }

    void saveLocationShared(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_LOCATION_SHARED", p0);
    }

    void savePrivacyConsentRequired(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_REQUIRES_USER_PRIVACY_CONSENT", p0);
    }

    void saveRemoteParams(com.onesignal.OneSignalRemoteParams$Params p0, com.onesignal.influence.data.OSTrackerFactory p1, com.onesignal.OSSharedPreferences p2, com.onesignal.OSLogger p3) {
        this.remoteParams = p0;
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "GT_FIREBASE_TRACKING_ENABLED", p0.firebaseAnalytics);
        this.saveRestoreTTLFilter(p0.restoreTTLFilter);
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "OS_CLEAR_GROUP_SUMMARY_CLICK", p0.clearGroupOnSummaryClick);
        String p2 = p2.getOutcomesV2KeyName();
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, p2, p0.influenceParams.outcomesV2ServiceEnabled);
        this.saveReceiveReceiptEnabled(p0.receiveReceiptEnabled);
        StringBuilder p2 = new StringBuilder();
        p2.append("OneSignal saveInfluenceParams: ");
        String v0 = p0.influenceParams.toString();
        p2.append(v0);
        String p2 = p2.toString();
        p3.debug(p2);
        p1.saveInfluenceParams(p0.influenceParams);
        if (p0.disableGMSMissingPrompt != 0) {
            boolean p1 = p0.disableGMSMissingPrompt.booleanValue();
            this.saveGMSMissingPromptDisable(p1);
        }
        if (p0.unsubscribeWhenNotificationsDisabled != 0) {
            boolean p1 = p0.unsubscribeWhenNotificationsDisabled.booleanValue();
            this.saveUnsubscribeWhenNotificationsAreDisabled(p1);
        }
        if (p0.locationShared != 0) {
            boolean p1 = p0.locationShared.booleanValue();
            OneSignal.startLocationShared(p1);
        }
        if (p0.requiresUserPrivacyConsent != 0) {
            boolean p0 = p0.requiresUserPrivacyConsent.booleanValue();
            this.savePrivacyConsentRequired(p0);
        }
    }

    void saveUnsubscribeWhenNotificationsAreDisabled(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_UNSUBSCRIBE_WHEN_NOTIFICATIONS_DISABLED", p0);
    }

    void saveUserConsentStatus(boolean p0) {
        OneSignalPrefs.saveBool(OneSignalPrefs.PREFS_ONESIGNAL, "ONESIGNAL_USER_PROVIDED_CONSENT", p0);
    }

    boolean unsubscribeWhenNotificationsAreDisabled() {
        boolean v0 = OneSignalPrefs.getBool(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_UNSUBSCRIBE_WHEN_NOTIFICATIONS_DISABLED", 1);
        return v0;
    }

}