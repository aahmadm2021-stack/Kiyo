package com.onesignal;

// Source file: SourceFile
class UserStatePush extends com.onesignal.UserState {
    UserStatePush(String p0, boolean p1) {
        super(p0, p1);
    }

    private int getNotificationTypes() {
        ImmutableJSONObject v0 = this.getDependValues();
        int v0 = v0.optInt("subscribableStatus", 1);
        if (v0 < -2) {
            return v0;
        }
        ImmutableJSONObject v0 = this.getDependValues();
        boolean v0 = v0.optBoolean("androidPermission", 1);
        if (v0 == 0) {
            return 0;
        }
        ImmutableJSONObject v0 = this.getDependValues();
        boolean v0 = v0.optBoolean("userSubscribePref", 1);
        if (v0 == 0) {
            return -2;
        }
        return 1;
    }

    protected void addDependFields() {
        try {
            int v1 = this.getNotificationTypes();
            Integer v1 = Integer.valueOf(v1);
            this.putOnSyncValues("notification_types", v1);
        }
        catch (JSONException e) {
        }
    }

    boolean isSubscribed() {
        int v0 = this.getNotificationTypes();
        if (v0 > 0) {
        } else {
        }
        return 0;
    }

    com.onesignal.UserState newInstance(String p0) {
        UserStatePush v0 = new UserStatePush(p0, 0);
        return v0;
    }

}