package com.onesignal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

// Source file: SourceFile
class OneSignalStateSynchronizer {
    private static final Object LOCK;
    private static java.util.HashMap userStateSynchronizers;

    static {
        Object v0 = new Object();
        OneSignalStateSynchronizer.LOCK = v0;
        HashMap v0 = new HashMap();
        OneSignalStateSynchronizer.userStateSynchronizers = v0;
    }

    OneSignalStateSynchronizer() {
        super();
    }

    static java.util.HashMap access$000() {
        return OneSignalStateSynchronizer.userStateSynchronizers;
    }

    static void clearLocation() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.clearLocation();
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.clearLocation();
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.clearLocation();
    }

    static com.onesignal.UserStateEmailSynchronizer getEmailStateSynchronizer() {
        boolean v0 = OneSignalStateSynchronizer.userStateSynchronizers.containsKey(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
        if (v0 != 0) {
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
            if (v0 == 0) {
                synchronized (OneSignalStateSynchronizer.LOCK) {
                    try {
                        Object v2 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
                        if (v2 == 0) {
                            UserStateEmailSynchronizer v3 = new UserStateEmailSynchronizer();
                            OneSignalStateSynchronizer.userStateSynchronizers.put(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL, v3);
                        }
                    }
                }
            }
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
            return ((UserStateEmailSynchronizer) v0);
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }
    }

    static String getLanguage() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        String v0 = v0.getLanguage();
        return v0;
    }

    static com.onesignal.UserStatePushSynchronizer getPushStateSynchronizer() {
        boolean v0 = OneSignalStateSynchronizer.userStateSynchronizers.containsKey(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
        if (v0 != 0) {
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
            if (v0 == 0) {
                synchronized (OneSignalStateSynchronizer.LOCK) {
                    try {
                        Object v2 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
                        if (v2 == 0) {
                            UserStatePushSynchronizer v3 = new UserStatePushSynchronizer();
                            OneSignalStateSynchronizer.userStateSynchronizers.put(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH, v3);
                        }
                    }
                }
            }
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
            return ((UserStatePushSynchronizer) v0);
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }
    }

    static String getRegistrationId() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        String v0 = v0.getRegistrationId();
        return v0;
    }

    static com.onesignal.UserStateSMSSynchronizer getSMSStateSynchronizer() {
        boolean v0 = OneSignalStateSynchronizer.userStateSynchronizers.containsKey(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
        if (v0 != 0) {
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
            if (v0 == 0) {
                synchronized (OneSignalStateSynchronizer.LOCK) {
                    try {
                        Object v2 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
                        if (v2 == 0) {
                            UserStateSMSSynchronizer v3 = new UserStateSMSSynchronizer();
                            OneSignalStateSynchronizer.userStateSynchronizers.put(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS, v3);
                        }
                    }
                }
            }
            Object v0 = OneSignalStateSynchronizer.userStateSynchronizers.get(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
            return ((UserStateSMSSynchronizer) v0);
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }
    }

    static boolean getSubscribed() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        boolean v0 = v0.getSubscribed();
        return v0;
    }

    static boolean getSyncAsNewSession() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        boolean v0 = v0.getSyncAsNewSession();
        if (v0 == 0) {
            UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
            boolean v0 = v0.getSyncAsNewSession();
            if (v0 == 0) {
                UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
                boolean v0 = v0.getSyncAsNewSession();
                if (v0 != 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    static com.onesignal.UserStateSynchronizer$GetTagsResult getTags(boolean p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        UserStateSynchronizer$GetTagsResult p0 = v0.getTags(p0);
        return p0;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/UserStateSynchronizer;>;
    static java.util.List getUserStateSynchronizers() {
        ArrayList v0 = new ArrayList();
        UserStatePushSynchronizer v1 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.add(v1);
        boolean v1 = OneSignal.hasEmailId();
        if (v1 != 0) {
            UserStateEmailSynchronizer v1 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
            v0.add(v1);
        }
        boolean v1 = OneSignal.hasSMSlId();
        if (v1 != 0) {
            UserStateSMSSynchronizer v1 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
            v0.add(v1);
        }
        return v0;
    }

    static boolean getUserSubscribePreference() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        boolean v0 = v0.getUserSubscribePreference();
        return v0;
    }

    static void initUserState() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.initUserState();
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.initUserState();
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.initUserState();
    }

    static void logoutEmail() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.logoutEmail();
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.logoutChannel();
    }

    static void logoutSMS() {
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.logoutChannel();
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.logoutSMS();
    }

    static boolean persist() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        boolean v0 = v0.persist();
        UserStateEmailSynchronizer v1 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        boolean v1 = v1.persist();
        UserStateSMSSynchronizer v2 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        boolean v2 = v2.persist();
        if (v1 != 0) {
            UserStateEmailSynchronizer v1 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
            String v1 = v1.getRegistrationId();
            if (v1 != 0) {
            } else {
            }
        }
        if (v2 != 0) {
            UserStateSMSSynchronizer v2 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
            String v2 = v2.getRegistrationId();
            if (v2 != 0) {
            } else {
            }
        }
        if (v0 == 0) {
            if (0 == 0) {
                if (0 != 0) {
                } else {
                }
            }
        }
        return 0;
    }

    static void readyToUpdate(boolean p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.readyToUpdate(p0);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.readyToUpdate(p0);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.readyToUpdate(p0);
    }

    static void refreshSecondaryChannelState() {
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.refresh();
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.refresh();
    }

    static void resetCurrentState() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.resetCurrentState();
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.resetCurrentState();
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.resetCurrentState();
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.saveChannelId(0);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.saveChannelId(0);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.saveChannelId(0);
        OneSignal.setLastSessionTime(-3660, 0);
    }

    static void sendPurchases(org.json.JSONObject p0, com.onesignal.OneSignalRestClient$ResponseHandler p1) {
        List v0 = OneSignalStateSynchronizer.getUserStateSynchronizers();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((UserStateSynchronizer) v1).sendPurchases(p0, p1);
            // loop back -> :goto_8
        }
    }

    static void sendTags(org.json.JSONObject p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        try {
            JSONObject v0 = new JSONObject();
            JSONObject p0 = v0.put("tags", p0);
            UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
            v0.sendTags(p0, p1);
            UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
            v0.sendTags(p0, p1);
            UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
            v0.sendTags(p0, p1);
        }
        catch (JSONException e) {
            if (p1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Encountered an error attempting to serialize your tags into JSON: ");
                String v2 = e.getMessage();
                v1.append(v2);
                v1.append("\n");
                StackTraceElement[] v2 = e.getStackTrace();
                v1.append(v2);
                String v1 = v1.toString();
                OneSignal$SendTagsError v0 = new OneSignal$SendTagsError(-1, v1);
                p1.onFailure(v0);
            }
            e.printStackTrace();
        }
    }

    static void setEmail(String p0, String p1) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.setEmail(p0, p1);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.setChannelId(p0, p1);
    }

    static void setExternalUserId(String p0, String p1, com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p2) {
        JSONObject v0 = new JSONObject();
        OneSignalStateSynchronizer$1 v1 = new OneSignalStateSynchronizer$1(v0, p2);
        List p2 = OneSignalStateSynchronizer.getUserStateSynchronizers();
        Iterator p2 = p2.iterator();
        boolean v0 = p2.hasNext();
        if (v0 != 0) {
            Object v0 = p2.next();
            ((UserStateSynchronizer) v0).setExternalUserId(p0, p1, v1);
            // loop back -> :goto_12
        }
    }

    static void setNewSession() {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.setNewSession();
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.setNewSession();
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.setNewSession();
    }

    static void setNewSessionForEmail() {
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.setNewSession();
    }

    static void setPermission(boolean p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.setPermission(p0);
    }

    static void setSMSNumber(String p0, String p1) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.setSMSNumber(p0, p1);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.setChannelId(p0, p1);
    }

    static void setSubscription(boolean p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.setSubscription(p0);
    }

    static void syncUserState(boolean p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.syncUserState(p0);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.syncUserState(p0);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.syncUserState(p0);
    }

    static void updateDeviceInfo(org.json.JSONObject p0, com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler p1) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.updateDeviceInfo(p0, p1);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.updateDeviceInfo(p0, p1);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.updateDeviceInfo(p0, p1);
    }

    static void updateLocation(com.onesignal.LocationController$LocationPoint p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.updateLocation(p0);
        UserStateEmailSynchronizer v0 = OneSignalStateSynchronizer.getEmailStateSynchronizer();
        v0.updateLocation(p0);
        UserStateSMSSynchronizer v0 = OneSignalStateSynchronizer.getSMSStateSynchronizer();
        v0.updateLocation(p0);
    }

    static void updatePushState(org.json.JSONObject p0) {
        UserStatePushSynchronizer v0 = OneSignalStateSynchronizer.getPushStateSynchronizer();
        v0.updateState(p0);
    }

    // === Inner / Anonymous Class: OneSignalStateSynchronizer$1 ===
    // Source file: SourceFile
    class OneSignalStateSynchronizer$1 implements com.onesignal.OneSignal$OSInternalExternalUserIdUpdateCompletionHandler {
        final com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler val$completionHandler;
        final org.json.JSONObject val$responses;

        OneSignalStateSynchronizer$1(org.json.JSONObject p0, com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p1) {
            this.val$responses = p0;
            this.val$completionHandler = p1;
            super();
        }

        public void onComplete(String p0, boolean p1) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Completed request to update external user id for channel: ");
            v1.append(p0);
            v1.append(" and success: ");
            v1.append(p1);
            String v1 = v1.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, v1);
            try {
                JSONObject v1 = new JSONObject();
                JSONObject p1 = v1.put("success", p1);
                this.val$responses.put(p0, p1);
            }
            catch (JSONException e) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Error while adding the success status of external id for channel: ");
                v1.append(p0);
                String p0 = v1.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, p0);
                e.printStackTrace();
                HashMap p0 = OneSignalStateSynchronizer.access$000();
                Collection p0 = p0.values();
                Iterator p0 = p0.iterator();
                boolean p1 = p0.hasNext();
                if (p1 != 0) {
                    Object p1 = p0.next();
                    boolean v0 = ((UserStateSynchronizer) p1).hasQueuedHandlers();
                    if (v0 == 0) { /* -> :cond_55 */ }
                    StringBuilder v0 = new StringBuilder();
                    v0.append("External user id handlers are still being processed for channel: ");
                    String p1 = ((UserStateSynchronizer) p1).getChannelString();
                    v0.append(p1);
                    v0.append(" , wait until finished before proceeding");
                    String p1 = v0.toString();
                    OneSignal.onesignalLog(OneSignal$LOG_LEVEL.VERBOSE, p1);
                    return;
                }
                OneSignalStateSynchronizer$1$1 p0 = new OneSignalStateSynchronizer$1$1(this);
                OSUtils.runOnMainUIThread(p0);
            }
        }

    }

    // === Inner / Anonymous Class: OneSignalStateSynchronizer$1$1 ===
    // Source file: SourceFile
    class OneSignalStateSynchronizer$1$1 implements Runnable {
        final com.onesignal.OneSignalStateSynchronizer$1 this$0;

        OneSignalStateSynchronizer$1$1(com.onesignal.OneSignalStateSynchronizer$1 p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            if (this.this$0.val$completionHandler != 0) {
                this.this$0.val$completionHandler.onSuccess(this.this$0.val$responses);
            }
        }

    }

    // === Inner / Anonymous Class: OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler ===
    // Source file: SourceFile
    abstract interface OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler {
        public abstract void onFailure(com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoError p0);

        public abstract void onSuccess(String p0);

    }

    // === Inner / Anonymous Class: OneSignalStateSynchronizer$OSDeviceInfoError ===
    // Source file: SourceFile
    class OneSignalStateSynchronizer$OSDeviceInfoError {
        public int errorCode;
        public String message;

        OneSignalStateSynchronizer$OSDeviceInfoError(int p0, String p1) {
            super();
            this.errorCode = p0;
            this.message = p1;
        }

        public int getCode() {
            return this.errorCode;
        }

        public String getMessage() {
            return this.message;
        }

    }

    // === Inner / Anonymous Class: OneSignalStateSynchronizer$UserStateSynchronizerType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignalStateSynchronizer$UserStateSynchronizerType;>;
    final enum OneSignalStateSynchronizer$UserStateSynchronizerType {
        private static final com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType[] $VALUES;
        public static final com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType EMAIL;
        public static final com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType PUSH;
        public static final com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType SMS;

        static {
            OneSignalStateSynchronizer$UserStateSynchronizerType v0 = new OneSignalStateSynchronizer$UserStateSynchronizerType("PUSH", 0);
            OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH = v0;
            OneSignalStateSynchronizer$UserStateSynchronizerType v1 = new OneSignalStateSynchronizer$UserStateSynchronizerType("EMAIL", 1);
            OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL = v1;
            OneSignalStateSynchronizer$UserStateSynchronizerType v3 = new OneSignalStateSynchronizer$UserStateSynchronizerType("SMS", 2);
            OneSignalStateSynchronizer$UserStateSynchronizerType.SMS = v3;
            new OneSignalStateSynchronizer$UserStateSynchronizerType[][3][0] = v0;
            new OneSignalStateSynchronizer$UserStateSynchronizerType[][3][1] = v1;
            new OneSignalStateSynchronizer$UserStateSynchronizerType[][3][2] = v3;
            OneSignalStateSynchronizer$UserStateSynchronizerType.$VALUES = new OneSignalStateSynchronizer$UserStateSynchronizerType[][3];
        }

        // Signature: ()V
        private OneSignalStateSynchronizer$UserStateSynchronizerType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignalStateSynchronizer$UserStateSynchronizerType.class, p0);
            return ((OneSignalStateSynchronizer$UserStateSynchronizerType) p0);
        }

        public static com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType[] values() {
            Object v0 = OneSignalStateSynchronizer$UserStateSynchronizerType.$VALUES.clone();
            return ((OneSignalStateSynchronizer$UserStateSynchronizerType[]) v0);
        }

        public boolean isEmail() {
            boolean v0 = this.equals(OneSignalStateSynchronizer$UserStateSynchronizerType.EMAIL);
            return v0;
        }

        public boolean isPush() {
            boolean v0 = this.equals(OneSignalStateSynchronizer$UserStateSynchronizerType.PUSH);
            return v0;
        }

        public boolean isSMS() {
            boolean v0 = this.equals(OneSignalStateSynchronizer$UserStateSynchronizerType.SMS);
            return v0;
        }

    }
}
