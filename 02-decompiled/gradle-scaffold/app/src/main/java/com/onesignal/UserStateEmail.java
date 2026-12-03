package com.onesignal;

// Source file: SourceFile
class UserStateEmail extends com.onesignal.UserState {
    private static final String EMAIL;

    UserStateEmail(String p0, boolean p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("email");
        v0.append(p0);
        String p0 = v0.toString();
        super(p0, p1);
    }

    protected void addDependFields() {
        return;
    }

    boolean isSubscribed() {
        return 1;
    }

    com.onesignal.UserState newInstance(String p0) {
        UserStateEmail v0 = new UserStateEmail(p0, 0);
        return v0;
    }

}