package com.onesignal;

import java.util.ArrayList;
import java.util.List;

// Source file: SourceFile
class UserStateEmailSynchronizer extends com.onesignal.UserStateSecondaryChannelSynchronizer {
    UserStateEmailSynchronizer() {
        super(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
    }

    void fireUpdateFailure() {
        OneSignal.fireEmailUpdateFailure();
    }

    void fireUpdateSuccess(org.json.JSONObject p0) {
        OneSignal.fireEmailUpdateSuccess();
    }

    protected String getAuthHashKey() {
        return "email_auth_hash";
    }

    protected String getChannelKey() {
        return "email";
    }

    protected int getDeviceType() {
        return 11;
    }

    protected String getId() {
        String v0 = OneSignal.getEmailId();
        return v0;
    }

    void logoutChannel() {
        OneSignal.saveEmailId("");
        this.resetCurrentState();
        UserState v0 = this.getToSyncUserState();
        v0.removeFromSyncValues("identifier");
        ArrayList v0 = new ArrayList();
        v0.add("email_auth_hash");
        v0.add("device_player_id");
        v0.add("external_user_id");
        UserState v1 = this.getToSyncUserState();
        v1.removeFromSyncValues(v0);
        UserState v0 = this.getToSyncUserState();
        v0.persistState();
        OSEmailSubscriptionState v0 = OneSignal.getEmailSubscriptionState();
        v0.clearEmailAndId();
    }

    protected com.onesignal.UserState newUserState(String p0, boolean p1) {
        UserStateEmail v0 = new UserStateEmail(p0, p1);
        return v0;
    }

    void saveChannelId(String p0) {
        OneSignal.saveEmailId(p0);
    }

    void updateIdDependents(String p0) {
        OneSignal.updateEmailIdDependents(p0);
    }

}