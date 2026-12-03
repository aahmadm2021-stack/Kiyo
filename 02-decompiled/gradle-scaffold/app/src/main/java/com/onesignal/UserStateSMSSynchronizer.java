package com.onesignal;

import java.util.ArrayList;
import java.util.List;

// Source file: SourceFile
class UserStateSMSSynchronizer extends com.onesignal.UserStateSecondaryChannelSynchronizer {
    UserStateSMSSynchronizer() {
        super(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
    }

    void fireUpdateFailure() {
        OneSignal.fireSMSUpdateFailure();
    }

    void fireUpdateSuccess(org.json.JSONObject p0) {
        OneSignal.fireSMSUpdateSuccess(p0);
    }

    protected String getAuthHashKey() {
        return "sms_auth_hash";
    }

    protected String getChannelKey() {
        return "sms_number";
    }

    protected int getDeviceType() {
        return 14;
    }

    protected String getId() {
        String v0 = OneSignal.getSMSId();
        return v0;
    }

    void logoutChannel() {
        this.saveChannelId("");
        this.resetCurrentState();
        UserState v0 = this.getToSyncUserState();
        v0.removeFromSyncValues("identifier");
        ArrayList v0 = new ArrayList();
        v0.add("sms_auth_hash");
        v0.add("device_player_id");
        v0.add("external_user_id");
        UserState v1 = this.getToSyncUserState();
        v1.removeFromSyncValues(v0);
        UserState v0 = this.getToSyncUserState();
        v0.persistState();
        OSSMSSubscriptionState v0 = OneSignal.getSMSSubscriptionState();
        v0.clearSMSAndId();
    }

    protected com.onesignal.UserState newUserState(String p0, boolean p1) {
        UserStateSMS v0 = new UserStateSMS(p0, p1);
        return v0;
    }

    void saveChannelId(String p0) {
        OneSignal.saveSMSId(p0);
    }

    void updateIdDependents(String p0) {
        OneSignal.updateSMSIdDependents(p0);
    }

}