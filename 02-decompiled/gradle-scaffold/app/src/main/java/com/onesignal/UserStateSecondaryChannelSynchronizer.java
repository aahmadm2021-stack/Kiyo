package com.onesignal;

import org.json.JSONObject;

// Source file: SourceFile
abstract class UserStateSecondaryChannelSynchronizer extends com.onesignal.UserStateSynchronizer {
    UserStateSecondaryChannelSynchronizer(com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType p0) {
        super(p0);
    }

    protected void addOnSessionOrCreateExtras(org.json.JSONObject p0) {
        try {
            int v1 = this.getDeviceType();
            p0.put("device_type", v1);
            String v1 = OneSignal.getUserId();
            p0.putOpt("device_player_id", v1);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    protected void fireEventsForUpdateFailure(org.json.JSONObject p0) {
        boolean p0 = p0.has("identifier");
        if (p0 != 0) {
            this.fireUpdateFailure();
        }
    }

    abstract void fireUpdateFailure();

    abstract void fireUpdateSuccess(org.json.JSONObject p0);

    protected abstract String getAuthHashKey();

    protected abstract String getChannelKey();

    protected abstract int getDeviceType();

    String getExternalId(boolean p0) {
        return 0;
    }

    protected abstract String getId();

    protected com.onesignal.OneSignal$LOG_LEVEL getLogLevel() {
        return OneSignal$LOG_LEVEL.INFO;
    }

    boolean getSubscribed() {
        return 0;
    }

    com.onesignal.UserStateSynchronizer$GetTagsResult getTags(boolean p0) {
        return 0;
    }

    public boolean getUserSubscribePreference() {
        return 0;
    }

    abstract void logoutChannel();

    protected abstract com.onesignal.UserState newUserState(String p0, boolean p1);

    protected void onSuccessfulSync(org.json.JSONObject p0) {
        boolean v1 = p0.has("identifier");
        if (v1 != 0) {
            JSONObject v1 = new JSONObject();
            try {
                String v2 = this.getChannelKey();
                Object v0 = p0.get("identifier");
                v1.put(v2, v0);
                String v0 = this.getAuthHashKey();
                boolean v0 = p0.has(v0);
                if (v0 != 0) {
                    String v0 = this.getAuthHashKey();
                    String v2 = this.getAuthHashKey();
                    Object p0 = p0.get(v2);
                    v1.put(v0, p0);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                    this.fireUpdateSuccess(v1);
                }
            }
        }
    }

    void refresh() {
        this.scheduleSyncToServer();
    }

    protected void scheduleSyncToServer() {
        String v0 = this.getId();
        if (v0 == 0) {
            String v0 = this.getRegistrationId();
            if (v0 == 0) {
            } else {
            }
            if (0 == 0) {
                String v0 = OneSignal.getUserId();
                if (v0 == 0) {
                } else {
                    Integer v0 = Integer.valueOf(0);
                    UserStateSynchronizer$NetworkHandlerThread v0 = this.getNetworkHandlerThread(v0);
                    v0.runNewJobDelayed();
                }
            }
        }
    }

    void setChannelId(String p0, String p1) {
        UserState v0 = this.getUserStateForModification();
        ImmutableJSONObject v1 = v0.getSyncValues();
        String v3 = v1.optString("identifier");
        boolean v3 = p0.equals(v3);
        if (v3 != 0) {
            String v3 = this.getAuthHashKey();
            String v3 = v1.optString(v3);
            if (p1 == 0) {
            } else {
            }
            boolean v3 = v3.equals(p1);
            if (v3 != 0) {
            } else {
            }
            if (0 != 0) {
                JSONObject v0 = new JSONObject();
                try {
                    String v1 = this.getChannelKey();
                    v0.put(v1, p0);
                    String p0 = this.getAuthHashKey();
                    v0.put(p0, p1);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                    this.fireUpdateSuccess(v0);
                    return;
                    String v1 = v1.optString("identifier", 0);
                    if (v1 == 0) {
                        this.setNewSession();
                    }
                    try {
                        JSONObject v5 = new JSONObject();
                        v5.put("identifier", e);
                        if (p1 != 0) {
                            String v2 = this.getAuthHashKey();
                            v5.put(v2, p1);
                        }
                        if (p1 == 0) {
                            if (v1 != 0) {
                                boolean p0 = v1.equals(e);
                                if (p0 == 0) {
                                this.saveChannelId("");
                                this.resetCurrentState();
                                this.setNewSession();
                                }
                            }
                        }
                        v0.generateJsonDiffFromIntoSyncValued(v5, 0);
                        this.scheduleSyncToServer();
                    }
                    catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public void setPermission(boolean p0) {
        return;
    }

    void setSubscription(boolean p0) {
        return;
    }

    abstract void updateIdDependents(String p0);

    void updateState(org.json.JSONObject p0) {
        return;
    }

}