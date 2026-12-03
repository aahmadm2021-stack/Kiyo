package com.onesignal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Collection;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
abstract class UserStateSynchronizer {
    protected static final String ANDROID_PERMISSION;
    static final String APP_ID;
    private static final String CURRENT_STATE;
    protected static final String DEVICE_PLAYER_ID;
    protected static final String DEVICE_TYPE;
    static final String EMAIL_AUTH_HASH_KEY;
    protected static final String EMAIL_KEY;
    private static final String ERRORS;
    protected static final String EXTERNAL_USER_ID;
    static final String EXTERNAL_USER_ID_AUTH_HASH;
    private static final String ID;
    protected static final String IDENTIFIER;
    protected static final String LANGUAGE;
    protected static final String LOGOUT_EMAIL;
    protected static final String PARENT_PLAYER_ID;
    private static final String SESSION;
    static final String SMS_AUTH_HASH_KEY;
    protected static final String SMS_NUMBER_KEY;
    protected static final String SUBSCRIBABLE_STATUS;
    protected static final String TAGS;
    private static final String TOSYNC_STATE;
    protected static final String USER_SUBSCRIBE_PREF;
    protected final Object LOCK;
    private boolean canMakeUpdates;
    private com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType channel;
    private com.onesignal.UserState currentUserState;
    private final java.util.Queue deviceInfoCompletionHandler;
    private final java.util.Queue externalUserIdUpdateHandlers;
    private final Object networkHandlerSyncLock;
    java.util.HashMap networkHandlerThreads;
    private java.util.concurrent.atomic.AtomicBoolean runningSyncUserState;
    private final java.util.Queue sendTagsHandlers;
    private com.onesignal.UserState toSyncUserState;
    protected boolean waitingForSessionResponse;

    UserStateSynchronizer(com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType p0) {
        super();
        Object v0 = new Object();
        this.LOCK = v0;
        AtomicBoolean v0 = new AtomicBoolean();
        this.runningSyncUserState = v0;
        ConcurrentLinkedQueue v0 = new ConcurrentLinkedQueue();
        this.sendTagsHandlers = v0;
        ConcurrentLinkedQueue v0 = new ConcurrentLinkedQueue();
        this.externalUserIdUpdateHandlers = v0;
        ConcurrentLinkedQueue v0 = new ConcurrentLinkedQueue();
        this.deviceInfoCompletionHandler = v0;
        HashMap v0 = new HashMap();
        this.networkHandlerThreads = v0;
        UserStateSynchronizer$1 v0 = new UserStateSynchronizer$1(this);
        this.networkHandlerSyncLock = v0;
        this.waitingForSessionResponse = 0;
        this.channel = p0;
    }

    static com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType access$000(com.onesignal.UserStateSynchronizer p0) {
        return p0.channel;
    }

    static boolean access$100(com.onesignal.UserStateSynchronizer p0) {
        return p0.canMakeUpdates;
    }

    static void access$1000(com.onesignal.UserStateSynchronizer p0) {
        p0.sendTagsHandlersPerformOnSuccess();
    }

    static void access$1100(com.onesignal.UserStateSynchronizer p0) {
        p0.externalUserIdUpdateHandlersPerformOnSuccess();
    }

    static void access$1200(com.onesignal.UserStateSynchronizer p0) {
        p0.deviceInfoHandlersPerformOnSuccess();
    }

    static java.util.concurrent.atomic.AtomicBoolean access$200(com.onesignal.UserStateSynchronizer p0) {
        return p0.runningSyncUserState;
    }

    static boolean access$300(com.onesignal.UserStateSynchronizer p0, int p1, String p2, String p3) {
        boolean p0 = p0.response400WithErrorsContaining(p1, p2, p3);
        return p0;
    }

    static void access$400(com.onesignal.UserStateSynchronizer p0) {
        p0.logoutEmailSyncSuccess();
    }

    static void access$500(com.onesignal.UserStateSynchronizer p0) {
        p0.handlePlayerDeletedFromServer();
    }

    static void access$600(com.onesignal.UserStateSynchronizer p0, int p1) {
        p0.handleNetworkFailure(p1);
    }

    static void access$700(com.onesignal.UserStateSynchronizer p0, com.onesignal.OneSignal$SendTagsError p1) {
        p0.sendTagsHandlersPerformOnFailure(p1);
    }

    static void access$800(com.onesignal.UserStateSynchronizer p0) {
        p0.externalUserIdUpdateHandlersPerformOnFailure();
    }

    static void access$900(com.onesignal.UserStateSynchronizer p0, com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoError p1) {
        p0.deviceInfoHandlersPerformOnFailure(p1);
    }

    private void deviceInfoHandlersPerformOnFailure(com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoError p0) {
        Object v0 = this.deviceInfoCompletionHandler.poll();
        if (((OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler) v0) != 0) {
            ((OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler) v0).onFailure(p0);
            // loop back -> :goto_0
        }
    }

    private void deviceInfoHandlersPerformOnSuccess() {
        String v0 = OneSignalStateSynchronizer.getLanguage();
        Object v1 = this.deviceInfoCompletionHandler.poll();
        if (((OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler) v1) != 0) {
            ((OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler) v1).onSuccess(v0);
            // loop back -> :goto_4
        }
    }

    private void doCreateOrNewSession(String p0, org.json.JSONObject p1, org.json.JSONObject p2) {
        if (p0 == 0) {
        } else {
            StringBuilder v0 = new StringBuilder();
            v0.append("players/");
            v0.append(p0);
            v0.append("/on_session");
            String v0 = v0.toString();
        }
        this.waitingForSessionResponse = 1;
        this.addOnSessionOrCreateExtras(p1);
        UserStateSynchronizer$4 v1 = new UserStateSynchronizer$4(this, p2, p1, p0);
        OneSignalRestClient.postSync(v0, p1, v1);
    }

    private void doEmailLogout(String p0) {
        StringBuilder v3 = new StringBuilder();
        v3.append("players/");
        v3.append(p0);
        v3.append("/email_logout");
        String p0 = v3.toString();
        JSONObject v3 = new JSONObject();
        try {
            UserState v4 = this.getCurrentUserState();
            ImmutableJSONObject v4 = v4.getDependValues();
            boolean v5 = v4.has("email_auth_hash");
            if (v5 != 0) {
                String v4 = v4.optString("email_auth_hash");
                v3.put("email_auth_hash", v4);
            }
            UserState v2 = this.getCurrentUserState();
            ImmutableJSONObject v2 = v2.getSyncValues();
            boolean v4 = v2.has("parent_player_id");
            if (v4 != 0) {
                String v4 = v2.optString("parent_player_id");
                v3.put("parent_player_id", v4);
            }
            String v1 = v2.optString("app_id");
            v3.put("app_id", v1);
        }
        catch (JSONException e) {
            e.printStackTrace();
            UserStateSynchronizer$2 v0 = new UserStateSynchronizer$2(this);
            OneSignalRestClient.postSync(p0, v3, v0);
        }
    }

    private void doPutSync(String p0, org.json.JSONObject p1, org.json.JSONObject p2) {
        if (p0 == 0) {
            OneSignal$LOG_LEVEL p0 = this.getLogLevel();
            OneSignal.onesignalLog(p0, "Error updating the user record because of the null user id");
            OneSignal$SendTagsError p0 = new OneSignal$SendTagsError(-1, "Unable to update tags: the current user is not registered with OneSignal");
            this.sendTagsHandlersPerformOnFailure(p0);
            this.externalUserIdUpdateHandlersPerformOnFailure();
            OneSignalStateSynchronizer$OSDeviceInfoError p0 = new OneSignalStateSynchronizer$OSDeviceInfoError(-1, "Unable to set Language: the current user is not registered with OneSignal");
            this.deviceInfoHandlersPerformOnFailure(p0);
            return;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("players/");
        v0.append(p0);
        String p0 = v0.toString();
        UserStateSynchronizer$3 v0 = new UserStateSynchronizer$3(this, "Unable to set Language: the current user is not registered with OneSignal", -1);
        OneSignalRestClient.putSync(p0, "Unable to set Language: the current user is not registered with OneSignal", v0);
    }

    private void externalUserIdUpdateHandlersPerformOnFailure() {
        Object v0 = this.externalUserIdUpdateHandlers.poll();
        if (((OneSignal$OSInternalExternalUserIdUpdateCompletionHandler) v0) != 0) {
            String v1 = this.getChannelString();
            ((OneSignal$OSInternalExternalUserIdUpdateCompletionHandler) v0).onComplete(v1, 0);
            // loop back -> :goto_0
        }
    }

    private void externalUserIdUpdateHandlersPerformOnSuccess() {
        Object v0 = this.externalUserIdUpdateHandlers.poll();
        if (((OneSignal$OSInternalExternalUserIdUpdateCompletionHandler) v0) != 0) {
            String v1 = this.getChannelString();
            ((OneSignal$OSInternalExternalUserIdUpdateCompletionHandler) v0).onComplete(v1, 1);
            // loop back -> :goto_0
        }
    }

    private void fireNetworkFailureEvents() {
        UserState v0 = this.getCurrentUserState();
        JSONObject v0 = v0.generateJsonDiff(this.toSyncUserState, 0);
        if (v0 != 0) {
            this.fireEventsForUpdateFailure(v0);
        }
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getDependValues();
        boolean v0 = v0.optBoolean("logoutEmail", 0);
        if (v0 != 0) {
            OneSignal.handleFailedEmailLogout();
        }
    }

    private void handleNetworkFailure(int p0) {
        if (p0 == 403) {
            OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "403 error updating player, omitting further retries!");
            this.fireNetworkFailureEvents();
            return;
        }
        Integer p0 = Integer.valueOf(0);
        UserStateSynchronizer$NetworkHandlerThread p0 = this.getNetworkHandlerThread(p0);
        boolean p0 = p0.doRetry();
        if (p0 == 0) {
            this.fireNetworkFailureEvents();
        }
    }

    private void handlePlayerDeletedFromServer() {
        OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "Creating new player based on missing player_id noted above.");
        OneSignal.handleSuccessfulEmailLogout();
        this.resetCurrentState();
        this.updateIdDependents(0);
        this.scheduleSyncToServer();
    }

    private void internalSyncUserState(boolean p0) {
        String v0 = this.getId();
        boolean v1 = this.syncEmailLogout();
        if (v1 != 0) {
            if (v0 != 0) {
                this.doEmailLogout(v0);
                return;
            }
        }
        if (this.currentUserState == 0) {
            this.initUserState();
        }
        if (p0 == 0) {
            boolean p0 = this.isSessionCall();
            if (p0 != 0) {
            } else {
            }
            synchronized (this.LOCK) {
                try {
                    UserState v2 = this.getCurrentUserState();
                    UserState v3 = this.getToSyncUserState();
                    JSONObject v2 = v2.generateJsonDiff(v3, 0);
                    UserState v3 = this.getToSyncUserState();
                    UserState v4 = this.getCurrentUserState();
                    JSONObject v3 = v4.generateJsonDiffFromDependValues(v3, 0);
                    StringBuilder v6 = new StringBuilder();
                    v6.append("UserStateSynchronizer internalSyncUserState from session call: ");
                    v6.append(0);
                    v6.append(" jsonBody: ");
                    v6.append(v2);
                    String v6 = v6.toString();
                    OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v6);
                    if (v2 == 0) {
                        UserState p0 = this.getCurrentUserState();
                        p0.persistStateAfterSync(v3, 0);
                        this.sendTagsHandlersPerformOnSuccess();
                        this.externalUserIdUpdateHandlersPerformOnSuccess();
                        this.deviceInfoHandlersPerformOnSuccess();
                        return;
                    }
                    UserState v4 = this.getToSyncUserState();
                    v4.persistState();
                }
            }
            if (p0 == 0) {
                this.doPutSync(v0, v2, v3);
            } else {
                this.doCreateOrNewSession(v0, v2, v3);
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }
    }

    private boolean isSessionCall() {
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getDependValues();
        boolean v0 = v0.optBoolean("session");
        if (v0 == 0) {
            String v0 = this.getId();
            if (v0 == 0) {
                if (this.waitingForSessionResponse == 0) {
                } else {
                }
                return 0;
            }
        }
    }

    private void logoutEmailSyncSuccess() {
        UserState v0 = this.getToSyncUserState();
        v0.removeFromDependValues("logoutEmail");
        this.toSyncUserState.removeFromDependValues("email_auth_hash");
        this.toSyncUserState.removeFromSyncValues("parent_player_id");
        this.toSyncUserState.removeFromSyncValues("email");
        this.toSyncUserState.persistState();
        UserState v0 = this.getCurrentUserState();
        v0.removeFromDependValues("email_auth_hash");
        UserState v0 = this.getCurrentUserState();
        v0.removeFromSyncValues("parent_player_id");
        UserState v0 = this.getCurrentUserState();
        ImmutableJSONObject v0 = v0.getSyncValues();
        String v0 = v0.optString("email");
        UserState v1 = this.getCurrentUserState();
        v1.removeFromSyncValues("email");
        OneSignalStateSynchronizer.setNewSessionForEmail();
        StringBuilder v2 = new StringBuilder();
        v2.append("Device successfully logged out of email: ");
        v2.append(v0);
        String v0 = v2.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v0);
        OneSignal.handleSuccessfulEmailLogout();
    }

    private boolean response400WithErrorsContaining(int p0, String p1, String p2) {
        if (p0 == 400) {
            if (p1 != 0) {
                try {
                    JSONObject p0 = new JSONObject(p1);
                    boolean p1 = p0.has("errors");
                    if (p1 != 0) {
                        String p0 = p0.optString("errors");
                        boolean p0 = p0.contains(p2);
                    }
                    if (p0 != 0) {
                    }
                }
                return 1;
                catch (JSONException e) {
                    e.printStackTrace();
                    return 1;
                }
            }
        }
    }

    private void sendTagsHandlersPerformOnFailure(com.onesignal.OneSignal$SendTagsError p0) {
        Object v0 = this.sendTagsHandlers.poll();
        if (((OneSignal$ChangeTagsUpdateHandler) v0) != 0) {
            ((OneSignal$ChangeTagsUpdateHandler) v0).onFailure(p0);
            // loop back -> :goto_0
        }
    }

    private void sendTagsHandlersPerformOnSuccess() {
        UserStateSynchronizer$GetTagsResult v0 = OneSignalStateSynchronizer.getTags(0);
        Object v1 = this.sendTagsHandlers.poll();
        if (((OneSignal$ChangeTagsUpdateHandler) v1) != 0) {
            ((OneSignal$ChangeTagsUpdateHandler) v1).onSuccess(v0.result);
            // loop back -> :goto_7
        }
    }

    private boolean syncEmailLogout() {
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getDependValues();
        boolean v0 = v0.optBoolean("logoutEmail", 0);
        return v0;
    }

    protected abstract void addOnSessionOrCreateExtras(org.json.JSONObject p0);

    void clearLocation() {
        UserState v0 = this.getToSyncUserState();
        v0.clearLocation();
        UserState v0 = this.getToSyncUserState();
        v0.persistState();
    }

    protected abstract void fireEventsForUpdateFailure(org.json.JSONObject p0);

    // Signature: (Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Set<Ljava/lang/String;>;)Lorg/json/JSONObject;
    protected org.json.JSONObject generateJsonDiff(org.json.JSONObject p0, org.json.JSONObject p1, org.json.JSONObject p2, java.util.Set p3) {
        synchronized (this.LOCK) {
            try {
                JSONObject p0 = JSONUtils.generateJsonDiff(p0, p1, p2, p3);
            }
            return p0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    String getChannelString() {
        String v0 = this.channel.name();
        String v0 = v0.toLowerCase();
        return v0;
    }

    com.onesignal.OneSignalStateSynchronizer$UserStateSynchronizerType getChannelType() {
        return this.channel;
    }

    protected com.onesignal.UserState getCurrentUserState() {
        if (this.currentUserState == 0) {
            synchronized (this.LOCK) {
                try {
                    if (this.currentUserState == 0) {
                        UserState v1 = this.newUserState("CURRENT_STATE", 1);
                        this.currentUserState = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return this.currentUserState;
    }

    abstract String getExternalId(boolean p0);

    protected abstract String getId();

    protected abstract com.onesignal.OneSignal$LOG_LEVEL getLogLevel();

    protected com.onesignal.UserStateSynchronizer$NetworkHandlerThread getNetworkHandlerThread(Integer p0) {
        synchronized (this.networkHandlerSyncLock) {
            try {
                boolean v1 = this.networkHandlerThreads.containsKey(p0);
                if (v1 == 0) {
                    int v3 = p0.intValue();
                    UserStateSynchronizer$NetworkHandlerThread v2 = new UserStateSynchronizer$NetworkHandlerThread(this, v3);
                    this.networkHandlerThreads.put(p0, v2);
                }
                Object p0 = this.networkHandlerThreads.get(p0);
            }
            return ((UserStateSynchronizer$NetworkHandlerThread) p0);
            catch (Throwable e) {
            }
        }
        throw e;
    }

    String getRegistrationId() {
        UserState v0 = this.getToSyncUserState();
        ImmutableJSONObject v0 = v0.getSyncValues();
        String v0 = v0.optString("identifier", 0);
        return v0;
    }

    abstract boolean getSubscribed();

    boolean getSyncAsNewSession() {
        UserState v0 = this.getUserStateForModification();
        ImmutableJSONObject v0 = v0.getDependValues();
        boolean v0 = v0.optBoolean("session");
        return v0;
    }

    abstract com.onesignal.UserStateSynchronizer$GetTagsResult getTags(boolean p0);

    protected com.onesignal.UserState getToSyncUserState() {
        if (this.toSyncUserState == 0) {
            synchronized (this.LOCK) {
                try {
                    if (this.toSyncUserState == 0) {
                        UserState v1 = this.newUserState("TOSYNC_STATE", 1);
                        this.toSyncUserState = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return this.toSyncUserState;
    }

    protected com.onesignal.UserState getUserStateForModification() {
        if (this.toSyncUserState == 0) {
            UserState v0 = this.getCurrentUserState();
            UserState v0 = v0.deepClone("TOSYNC_STATE");
            this.toSyncUserState = v0;
        }
        this.scheduleSyncToServer();
        return this.toSyncUserState;
    }

    public abstract boolean getUserSubscribePreference();

    boolean hasQueuedHandlers() {
        int v0 = this.externalUserIdUpdateHandlers.size();
        if (v0 > 0) {
        } else {
        }
        return 0;
    }

    void initUserState() {
        if (this.currentUserState == 0) {
            synchronized (this.LOCK) {
                try {
                    if (this.currentUserState == 0) {
                        UserState v1 = this.newUserState("CURRENT_STATE", 1);
                        this.currentUserState = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        this.getToSyncUserState();
    }

    abstract void logoutChannel();

    protected abstract com.onesignal.UserState newUserState(String p0, boolean p1);

    protected abstract void onSuccessfulSync(org.json.JSONObject p0);

    boolean persist() {
        if (this.toSyncUserState != 0) {
            synchronized (this.LOCK) {
                try {
                    UserState v2 = this.getCurrentUserState();
                    boolean v4 = this.isSessionCall();
                    JSONObject v2 = v2.generateJsonDiff(this.toSyncUserState, v4);
                    if (v2 != 0) {
                    }
                    this.toSyncUserState.persistState();
                }
                return 1;
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return e;
    }

    void readyToUpdate(boolean p0) {
        if (this.canMakeUpdates != p0) {
        } else {
        }
        this.canMakeUpdates = p0;
        if (0 != 0) {
            if (p0 != 0) {
                this.scheduleSyncToServer();
            }
        }
    }

    void resetCurrentState() {
        UserState v0 = this.getCurrentUserState();
        JSONObject v1 = new JSONObject();
        v0.setSyncValues(v1);
        UserState v0 = this.getCurrentUserState();
        v0.persistState();
    }

    abstract void saveChannelId(String p0);

    protected abstract void scheduleSyncToServer();

    void sendPurchases(org.json.JSONObject p0, com.onesignal.OneSignalRestClient$ResponseHandler p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("players/");
        String v1 = this.getId();
        v0.append(v1);
        v0.append("/on_purchase");
        String v0 = v0.toString();
        OneSignalRestClient.post(v0, p0, p1);
    }

    void sendTags(org.json.JSONObject p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        if (p1 != 0) {
            this.sendTagsHandlers.add(p1);
        }
        UserState p1 = this.getUserStateForModification();
        p1.generateJsonDiffFromIntoSyncValued(p0, 0);
    }

    void setExternalUserId(String p0, String p1, com.onesignal.OneSignal$OSInternalExternalUserIdUpdateCompletionHandler p2) {
        if (p2 != 0) {
            this.externalUserIdUpdateHandlers.add(p2);
        }
        UserState p2 = this.getUserStateForModification();
        p2.putOnSyncValues("external_user_id", p0);
        if (p1 != 0) {
            p2.putOnSyncValues("external_user_id_auth_hash", p1);
        }
    }

    void setNewSession() {
        try {
            synchronized (this.LOCK) {
            }
            try {
                UserState v1 = this.getUserStateForModification();
                v1.putOnDependValues("session", Boolean.TRUE);
                UserState v1 = this.getUserStateForModification();
                v1.persistState();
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

    public abstract void setPermission(boolean p0);

    abstract void setSubscription(boolean p0);

    void syncHashedEmail(org.json.JSONObject p0) {
        UserState v0 = this.getUserStateForModification();
        v0.generateJsonDiffFromIntoSyncValued(p0, 0);
    }

    void syncUserState(boolean p0) {
        this.runningSyncUserState.set(1);
        this.internalSyncUserState(p0);
        this.runningSyncUserState.set(0);
    }

    void updateDeviceInfo(org.json.JSONObject p0, com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler p1) {
        if (p1 != 0) {
            this.deviceInfoCompletionHandler.add(p1);
        }
        UserState p1 = this.getUserStateForModification();
        p1.generateJsonDiffFromIntoSyncValued(p0, 0);
    }

    abstract void updateIdDependents(String p0);

    void updateLocation(com.onesignal.LocationController$LocationPoint p0) {
        UserState v0 = this.getUserStateForModification();
        v0.setLocation(p0);
    }

    abstract void updateState(org.json.JSONObject p0);

    // === Inner / Anonymous Class: UserStateSynchronizer$1 ===
    // Source file: SourceFile
    class UserStateSynchronizer$1 {
        final com.onesignal.UserStateSynchronizer this$0;

        UserStateSynchronizer$1(com.onesignal.UserStateSynchronizer p0) {
            this.this$0 = p0;
            super();
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$2 ===
    // Source file: SourceFile
    class UserStateSynchronizer$2 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.UserStateSynchronizer this$0;

        UserStateSynchronizer$2(com.onesignal.UserStateSynchronizer p0) {
            this.this$0 = p0;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Failed last request. statusCode: ");
            v0.append(p0);
            v0.append("\nresponse: ");
            v0.append(p1);
            String v0 = v0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v0);
            boolean p2 = UserStateSynchronizer.access$300(this.this$0, p0, p1, "already logged out of email");
            if (p2 != 0) {
                UserStateSynchronizer.access$400(this.this$0);
                return;
            }
            boolean p1 = UserStateSynchronizer.access$300(this.this$0, this.this$0, p1, "not a valid device_type");
            if (p1 != 0) {
                UserStateSynchronizer.access$500(this.this$0);
            } else {
                UserStateSynchronizer.access$600(this.this$0, this.this$0);
            }
        }

        void onSuccess(String p0) {
            UserStateSynchronizer.access$400(this.this$0);
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$3 ===
    // Source file: SourceFile
    class UserStateSynchronizer$3 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.UserStateSynchronizer this$0;
        final org.json.JSONObject val$dependDiff;
        final org.json.JSONObject val$jsonBody;

        UserStateSynchronizer$3(com.onesignal.UserStateSynchronizer p0, org.json.JSONObject p1, org.json.JSONObject p2) {
            this.this$0 = p0;
            this.val$jsonBody = p1;
            this.val$dependDiff = p2;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Failed PUT sync request with status code: ");
            v0.append(p0);
            v0.append(" and response: ");
            v0.append(p1);
            String v0 = v0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v0);
            synchronized (this.this$0.LOCK) {
                try {
                    boolean v1 = UserStateSynchronizer.access$300(this.this$0, p0, p1, "No user with this id found");
                    if (v1 != 0) {
                        UserStateSynchronizer.access$500(this.this$0);
                    } else {
                        UserStateSynchronizer.access$600(this.this$0, p0);
                    }
                }
            }
            boolean v0 = this.val$jsonBody.has("tags");
            if (v0 != 0) {
                OneSignal$SendTagsError v1 = new OneSignal$SendTagsError(p0, p1);
                UserStateSynchronizer.access$700(this.this$0, v1);
            }
            boolean v0 = this.val$jsonBody.has("external_user_id");
            if (v0 != 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("Error setting external user id for push with status code: ");
                v0.append(p0);
                v0.append(" and message: ");
                v0.append(p1);
                String v0 = v0.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, v0);
                UserStateSynchronizer.access$800(this.this$0);
            }
            boolean p2 = this.val$jsonBody.has("language");
            if (p2 != 0) {
                OneSignalStateSynchronizer$OSDeviceInfoError v0 = new OneSignalStateSynchronizer$OSDeviceInfoError(p0, p1);
                UserStateSynchronizer.access$900(this.this$0, v0);
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }

        void onSuccess(String p0) {
            synchronized (this.this$0.LOCK) {
                try {
                    UserState v0 = this.this$0.getCurrentUserState();
                    v0.persistStateAfterSync(this.val$dependDiff, this.val$jsonBody);
                    this.this$0.onSuccessfulSync(this.val$jsonBody);
                }
            }
            boolean p0 = this.val$jsonBody.has("tags");
            if (p0 != 0) {
                UserStateSynchronizer.access$1000(this.this$0);
            }
            boolean p0 = this.val$jsonBody.has("external_user_id");
            if (p0 != 0) {
                UserStateSynchronizer.access$1100(this.this$0);
            }
            boolean p0 = this.val$jsonBody.has("language");
            if (p0 != 0) {
                UserStateSynchronizer.access$1200(this.this$0);
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                    }
                }
                throw e;
            }
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$4 ===
    // Source file: SourceFile
    class UserStateSynchronizer$4 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.UserStateSynchronizer this$0;
        final org.json.JSONObject val$dependDiff;
        final org.json.JSONObject val$jsonBody;
        final String val$userId;

        UserStateSynchronizer$4(com.onesignal.UserStateSynchronizer p0, org.json.JSONObject p1, org.json.JSONObject p2, String p3) {
            this.this$0 = p0;
            this.val$dependDiff = p1;
            this.val$jsonBody = p2;
            this.val$userId = p3;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            synchronized (this.this$0.LOCK) {
                try {
                    this.this$0.waitingForSessionResponse = 0;
                    StringBuilder v1 = new StringBuilder();
                    v1.append("Failed last request. statusCode: ");
                    v1.append(p0);
                    v1.append("\nresponse: ");
                    v1.append(p1);
                    String v1 = v1.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v1);
                    boolean p1 = UserStateSynchronizer.access$300(this.this$0, p0, p1, "not a valid device_type");
                    if (p1 != 0) {
                        UserStateSynchronizer.access$500(this.this$0);
                    } else {
                        UserStateSynchronizer.access$600(this.this$0, this.this$0);
                    }
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        void onSuccess(String p0) {
            synchronized (this.this$0.LOCK) {
                try {
                    this.this$0.waitingForSessionResponse = 0;
                    UserState v1 = this.this$0.getCurrentUserState();
                    v1.persistStateAfterSync(this.val$dependDiff, this.val$jsonBody);
                }
                try {
                    StringBuilder v2 = new StringBuilder();
                    v2.append("doCreateOrNewSession:response: ");
                    v2.append(p0);
                    String v2 = v2.toString();
                    OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v2);
                    JSONObject v1 = new JSONObject(p0);
                    boolean p0 = v1.has("id");
                    if (p0 != 0) {
                        String p0 = v1.optString("id");
                        this.this$0.updateIdDependents(p0);
                        StringBuilder v3 = new StringBuilder();
                        v3.append("Device registered, UserId = ");
                        v3.append(p0);
                        String p0 = v3.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p0);
                    } else {
                        StringBuilder v2 = new StringBuilder();
                        v2.append("session sent, UserId = ");
                        v2.append(this.val$userId);
                        String v2 = v2.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v2);
                    }
                    UserState p0 = this.this$0.getUserStateForModification();
                    p0.putOnDependValues("session", Boolean.FALSE);
                    UserState p0 = this.this$0.getUserStateForModification();
                    p0.persistState();
                    boolean p0 = v1.has("in_app_messages");
                    if (p0 != 0) {
                        OSInAppMessageController p0 = OneSignal.getInAppMessageController();
                        JSONArray v1 = v1.getJSONArray("in_app_messages");
                        p0.receivedInAppMessageJson(v1);
                    }
                    this.this$0.onSuccessfulSync(this.val$jsonBody);
                }
                catch (JSONException e) {
                    try {
                        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "ERROR parsing on_session or create JSON Response.", e);
                    }
                    return;
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                            }
                        }
                        throw e;
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$GetTagsResult ===
    // Source file: SourceFile
    class UserStateSynchronizer$GetTagsResult {
        org.json.JSONObject result;
        boolean serverSuccess;

        UserStateSynchronizer$GetTagsResult(boolean p0, org.json.JSONObject p1) {
            super();
            this.serverSuccess = p0;
            this.result = p1;
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$NetworkHandlerThread ===
    // Source file: SourceFile
    class UserStateSynchronizer$NetworkHandlerThread extends android.os.HandlerThread {
        static final int MAX_RETRIES;
        static final int NETWORK_CALL_DELAY_TO_BUFFER_MS;
        protected static final int NETWORK_HANDLER_USERSTATE;
        private static final String THREAD_NAME_PREFIX;
        int currentRetry;
        android.os.Handler mHandler;
        int mType;
        final com.onesignal.UserStateSynchronizer this$0;

        UserStateSynchronizer$NetworkHandlerThread(com.onesignal.UserStateSynchronizer p0, int p1) {
            this.this$0 = p0;
            StringBuilder v0 = new StringBuilder();
            v0.append("OSH_NetworkHandlerThread_");
            OneSignalStateSynchronizer$UserStateSynchronizerType p0 = UserStateSynchronizer.access$000(p0);
            v0.append(p0);
            String p0 = v0.toString();
            super(p0);
            this.mType = p1;
            this.start();
            Looper p1 = this.getLooper();
            Handler p0 = new Handler(p1);
            this.mHandler = p0;
        }

        private Runnable getNewRunnable() {
            if (this.mType != 0) {
                return 0;
            }
            UserStateSynchronizer$NetworkHandlerThread$1 v0 = new UserStateSynchronizer$NetworkHandlerThread$1(this);
            return v0;
        }

        boolean doRetry() {
            synchronized (this.mHandler) {
                try {
                    if (this.currentRetry < 3) {
                    } else {
                    }
                    boolean v2 = this.mHandler.hasMessages(0);
                    if (0 != 0) {
                        if (v2 == 0) {
                            this.currentRetry = (this.currentRetry + 1);
                            Runnable v2 = this.getNewRunnable();
                            this.mHandler.postDelayed(v2, ((long) (this.currentRetry * 15000)), v6);
                        }
                    }
                    boolean v1 = this.mHandler.hasMessages(0);
                }
                return v1;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        void runNewJobDelayed() {
            boolean v0 = UserStateSynchronizer.access$100(this.this$0);
            if (v0 == 0) {
                return;
            }
            synchronized (this.mHandler) {
                try {
                    this.currentRetry = 0;
                    this.mHandler.removeCallbacksAndMessages(0);
                    Runnable v2 = this.getNewRunnable();
                    this.mHandler.postDelayed(v2, 5000, v4);
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        void stopScheduledRunnable() {
            this.mHandler.removeCallbacksAndMessages(0);
        }

    }

    // === Inner / Anonymous Class: UserStateSynchronizer$NetworkHandlerThread$1 ===
    // Source file: SourceFile
    class UserStateSynchronizer$NetworkHandlerThread$1 implements Runnable {
        final com.onesignal.UserStateSynchronizer$NetworkHandlerThread this$1;

        UserStateSynchronizer$NetworkHandlerThread$1(com.onesignal.UserStateSynchronizer$NetworkHandlerThread p0) {
            this.this$1 = p0;
            super();
        }

        public void run() {
            AtomicBoolean v0 = UserStateSynchronizer.access$200(this.this$1.this$0);
            boolean v0 = v0.get();
            if ((v0 ^ 1) != 0) {
                this.this$1.this$0.syncUserState(0);
            }
        }

    }
}
