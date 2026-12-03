package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
class UserStatePushSynchronizer extends com.onesignal.UserStateSynchronizer {
    private static boolean serverSuccess;

    UserStatePushSynchronizer() {
        super(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
    }

    static boolean access$002(boolean p0) {
        UserStatePushSynchronizer.serverSuccess = p0;
        return p0;
    }

    protected void addOnSessionOrCreateExtras(org.json.JSONObject p0) {
        return;
    }

    protected void fireEventsForUpdateFailure(org.json.JSONObject p0) {
        boolean v0 = p0.has("email");
        if (v0 != 0) {
            OneSignal.fireEmailUpdateFailure();
        }
        boolean p0 = p0.has("sms_number");
        if (p0 != 0) {
            OneSignal.fireSMSUpdateFailure();
        }
    }

    String getExternalId(boolean p0) {
        synchronized (this.LOCK) {
            try {
                UserState v0 = this.getToSyncUserState();
                ImmutableJSONObject v0 = v0.getSyncValues();
                String v0 = v0.optString("external_user_id", 0);
            }
            return v0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected String getId() {
        String v0 = OneSignal.getUserId();
        return v0;
    }

    public String getLanguage() {
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getDependValues();
        String v0 = v0.optString("language", 0);
        return v0;
    }

    protected com.onesignal.OneSignal$LOG_LEVEL getLogLevel() {
        return OneSignal$LOG_LEVEL.ERROR;
    }

    boolean getSubscribed() {
        UserState v0 = this.getToSyncUserState();
        boolean v0 = v0.isSubscribed();
        return v0;
    }

    com.onesignal.UserStateSynchronizer$GetTagsResult getTags(boolean p0) {
        if (p0 != 0) {
            String p0 = OneSignal.getUserId();
            String v0 = OneSignal.getSavedAppId();
            StringBuilder v1 = new StringBuilder();
            v1.append("players/");
            v1.append(p0);
            v1.append("?app_id=");
            v1.append(v0);
            String p0 = v1.toString();
            UserStatePushSynchronizer$1 v0 = new UserStatePushSynchronizer$1(this);
            OneSignalRestClient.getSync(p0, v0, "CACHE_KEY_GET_TAGS");
        }
        synchronized (this.LOCK) {
            try {
                UserState v2 = this.getToSyncUserState();
                ImmutableJSONObject v2 = v2.getSyncValues();
                JSONObject v2 = JSONUtils.getJSONObjectWithoutBlankValues(v2, "tags");
                UserStateSynchronizer$GetTagsResult v0 = new UserStateSynchronizer$GetTagsResult(UserStatePushSynchronizer.serverSuccess, v2);
            }
            return v0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public boolean getUserSubscribePreference() {
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getDependValues();
        boolean v0 = v0.optBoolean("userSubscribePref", 1);
        return v0;
    }

    void logoutChannel() {
        return;
    }

    void logoutEmail() {
        try {
            UserState v0 = this.getUserStateForModification();
            v0.putOnDependValues("logoutEmail", Boolean.TRUE);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    void logoutSMS() {
        UserState v0 = this.getToSyncUserState();
        v0.removeFromDependValues("sms_auth_hash");
        v0.removeFromSyncValues("sms_number");
        v0.persistState();
        UserState v0 = this.getCurrentUserState();
        v0.removeFromDependValues("sms_auth_hash");
        ImmutableJSONObject v1 = v0.getSyncValues();
        String v1 = v1.optString("sms_number");
        v0.removeFromSyncValues("sms_number");
        JSONObject v0 = new JSONObject();
        try {
            v0.put("sms_number", v1);
        }
        catch (JSONException e) {
            e.printStackTrace();
            StringBuilder v2 = new StringBuilder();
            v2.append("Device successfully logged out of SMS number: ");
            v2.append(v0);
            String v2 = v2.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v2);
            OneSignal.handleSuccessfulSMSlLogout(v0);
        }
    }

    protected com.onesignal.UserState newUserState(String p0, boolean p1) {
        UserStatePush v0 = new UserStatePush(p0, p1);
        return v0;
    }

    protected void onSuccessfulSync(org.json.JSONObject p0) {
        return;
    }

    void saveChannelId(String p0) {
        OneSignal.saveUserId(p0);
    }

    protected void scheduleSyncToServer() {
        Integer v0 = Integer.valueOf(0);
        UserStateSynchronizer$NetworkHandlerThread v0 = this.getNetworkHandlerThread(v0);
        v0.runNewJobDelayed();
    }

    void setEmail(String p0, String p1) {
        try {
            UserState v0 = this.getUserStateForModification();
            v0.putOnDependValues("email_auth_hash", p1);
            JSONObject p1 = new JSONObject();
            JSONObject p0 = p1.put("email", p0);
            v0.generateJsonDiffFromIntoSyncValued(p0, 0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void setPermission(boolean p0) {
        try {
            UserState v0 = this.getUserStateForModification();
            Boolean p0 = Boolean.valueOf(p0);
            v0.putOnDependValues("androidPermission", p0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    void setSMSNumber(String p0, String p1) {
        try {
            UserState v0 = this.getUserStateForModification();
            v0.putOnDependValues("sms_auth_hash", p1);
            JSONObject p1 = new JSONObject();
            JSONObject p0 = p1.put("sms_number", p0);
            v0.generateJsonDiffFromIntoSyncValued(p0, 0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    void setSubscription(boolean p0) {
        try {
            UserState v0 = this.getUserStateForModification();
            Boolean p0 = Boolean.valueOf(p0);
            v0.putOnDependValues("userSubscribePref", p0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    void updateIdDependents(String p0) {
        OneSignal.updateUserIdDependents(p0);
    }

    void updateState(org.json.JSONObject p0) {
        try {
            JSONObject v6 = new JSONObject();
            String v7 = p0.optString("identifier", 0);
            v6.putOpt("identifier", v7);
            boolean v1 = p0.has("device_type");
            if (v1 != 0) {
                int v1 = p0.optInt("device_type");
                v6.put("device_type", v1);
            }
            String v1 = p0.optString("parent_player_id", 0);
            v6.putOpt("parent_player_id", v1);
            UserState v0 = this.getUserStateForModification();
            v0.generateJsonDiffFromIntoSyncValued(v6, 0);
        }
        catch (JSONException e) {
            e.printStackTrace();
            try {
                JSONObject v0 = new JSONObject();
                boolean v1 = p0.has("subscribableStatus");
                if (v1 != 0) {
                    int v1 = p0.optInt("subscribableStatus");
                    v0.put("subscribableStatus", v1);
                }
                boolean v1 = p0.has("androidPermission");
                if (v1 != 0) {
                    boolean p0 = p0.optBoolean("androidPermission");
                    v0.put("androidPermission", p0);
                }
                UserState p0 = this.getUserStateForModification();
                p0.generateJsonDiffFromIntoDependValues(v0, 0);
            }
            catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    // === Inner / Anonymous Class: UserStatePushSynchronizer$1 ===
    // Source file: SourceFile
    class UserStatePushSynchronizer$1 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.UserStatePushSynchronizer this$0;

        UserStatePushSynchronizer$1(com.onesignal.UserStatePushSynchronizer p0) {
            this.this$0 = p0;
            super();
        }

        void onSuccess(String p0) {
            UserStatePushSynchronizer.access$002(1);
            if (p0 != 0) {
                boolean v0 = p0.isEmpty();
                if (v0 != 0) {
                }
                try {
                    JSONObject v0 = new JSONObject("{}");
                    boolean p0 = v0.has("tags");
                    if (p0 != 0) {
                        synchronized (this.this$0.LOCK) {
                        }
                        try {
                            UserState v2 = this.this$0.getCurrentUserState();
                            ImmutableJSONObject v2 = v2.getSyncValues();
                            JSONObject v2 = v2.optJSONObject("tags");
                            UserState v3 = this.this$0.getToSyncUserState();
                            ImmutableJSONObject v3 = v3.getSyncValues();
                            JSONObject v3 = v3.optJSONObject("tags");
                            JSONObject v1 = this.this$0.generateJsonDiff(v2, v3, 0, 0);
                            UserState v2 = this.this$0.getCurrentUserState();
                            JSONObject v4 = v0.optJSONObject("tags");
                            v2.putOnSyncValues("tags", v4);
                            UserState v2 = this.this$0.getCurrentUserState();
                            v2.persistState();
                            UserState v2 = this.this$0.getToSyncUserState();
                            v2.mergeTags(v0, v1);
                            UserState v0 = this.this$0.getToSyncUserState();
                            v0.persistState();
                        }
                        catch (Throwable e) {
                        }
                    }
                    try {
                        throw e;
                    }
                    catch (JSONException e) {
                        catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

    }
}
