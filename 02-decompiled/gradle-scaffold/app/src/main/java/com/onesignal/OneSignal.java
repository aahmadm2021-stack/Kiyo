package com.onesignal;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.BaseBundle;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson2.f1;
import com.alibaba.fastjson2.n1;
import com.onesignal.influence.data.OSTrackerFactory;
import com.onesignal.language.LanguageContext;
import com.onesignal.language.LanguageProviderAppDefined;
import com.onesignal.outcomes.data.OSOutcomeEventsFactory;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OneSignal {
    static final long MIN_ON_SESSION_TIME_MILLIS;
    private static final String VERSION;
    private static boolean androidParamsRequestStarted;
    private static com.onesignal.OneSignalAPIClient apiClient;
    static java.lang.ref.WeakReference appActivity;
    static android.content.Context appContext;
    private static com.onesignal.OneSignal$AppEntryAction appEntryState;
    static String appId;
    private static com.onesignal.OSEmailSubscriptionState currentEmailSubscriptionState;
    private static com.onesignal.OSPermissionState currentPermissionState;
    private static com.onesignal.OSSMSSubscriptionState currentSMSSubscriptionState;
    private static com.onesignal.OSSubscriptionState currentSubscriptionState;
    private static com.onesignal.DelayedConsentInitializationParameters delayedInitParams;
    private static String emailId;
    private static com.onesignal.OneSignal$EmailUpdateHandler emailLogoutHandler;
    private static com.onesignal.OSObservable emailSubscriptionStateChangesObserver;
    private static com.onesignal.OneSignal$EmailUpdateHandler emailUpdateHandler;
    private static java.util.List entryStateListeners;
    private static com.onesignal.FocusTimeController focusTimeController;
    private static boolean getTagsCall;
    static String googleProjectNumber;
    private static com.onesignal.OneSignal$IAPUpdateJob iapUpdateJob;
    static com.onesignal.OneSignal$OSInAppMessageClickHandler inAppMessageClickHandler;
    private static com.onesignal.OSInAppMessageControllerFactory inAppMessageControllerFactory;
    private static boolean inForeground;
    private static boolean initDone;
    static com.onesignal.language.LanguageContext languageContext;
    static com.onesignal.OSEmailSubscriptionState lastEmailSubscriptionState;
    private static com.onesignal.LocationController$LocationPoint lastLocationPoint;
    static com.onesignal.OSPermissionState lastPermissionState;
    private static String lastRegistrationId;
    static com.onesignal.OSSMSSubscriptionState lastSMSSubscriptionState;
    static com.onesignal.OSSubscriptionState lastSubscriptionState;
    private static boolean locationFired;
    private static com.onesignal.OneSignal$LOG_LEVEL logCatLevel;
    private static com.onesignal.OSLogger logger;
    private static com.onesignal.PushRegistrator mPushRegistrator;
    private static com.onesignal.OSNotificationDataController notificationDataController;
    static com.onesignal.OneSignal$OSNotificationOpenedHandler notificationOpenedHandler;
    static com.onesignal.OneSignal$OSNotificationWillShowInForegroundHandler notificationWillShowInForegroundHandler;
    private static com.onesignal.OSUtils osUtils;
    private static com.onesignal.OSOutcomeEventsController outcomeEventsController;
    private static final Object outcomeEventsControllerSyncLock;
    private static com.onesignal.outcomes.data.OSOutcomeEventsFactory outcomeEventsFactory;
    private static final java.util.ArrayList pendingGetTagsHandlers;
    private static com.onesignal.OSObservable permissionStateChangesObserver;
    private static java.util.HashSet postedOpenedNotifIds;
    private static com.onesignal.OSSharedPreferences preferences;
    private static boolean registerForPushFired;
    static com.onesignal.OneSignal$OSRemoteNotificationReceivedHandler remoteNotificationReceivedHandler;
    private static com.onesignal.OSRemoteParamController remoteParamController;
    public static String sdkType;
    private static com.onesignal.OSSessionManager$SessionListener sessionListener;
    private static com.onesignal.OSSessionManager sessionManager;
    private static String smsId;
    private static com.onesignal.OneSignal$OSSMSUpdateHandler smsLogoutHandler;
    private static com.onesignal.OSObservable smsSubscriptionStateChangesObserver;
    private static com.onesignal.OneSignal$OSSMSUpdateHandler smsUpdateHandler;
    private static int subscribableStatus;
    private static com.onesignal.OSObservable subscriptionStateChangesObserver;
    private static com.onesignal.OSTaskController taskController;
    private static com.onesignal.OSTaskRemoteController taskRemoteController;
    private static com.onesignal.OSTime time;
    private static com.onesignal.TrackAmazonPurchase trackAmazonPurchase;
    private static com.onesignal.TrackFirebaseAnalytics trackFirebaseAnalytics;
    private static com.onesignal.TrackGooglePurchase trackGooglePurchase;
    private static com.onesignal.influence.data.OSTrackerFactory trackerFactory;
    private static java.util.Collection unprocessedOpenedNotifs;
    private static String userId;
    private static com.onesignal.OneSignal$LOG_LEVEL visualLogLevel;
    private static boolean waitingToPostStateSync;

    static {
        ArrayList v0 = new ArrayList();
        OneSignal.entryStateListeners = v0;
        OneSignal.visualLogLevel = OneSignal$LOG_LEVEL.NONE;
        OneSignal.logCatLevel = OneSignal$LOG_LEVEL.WARN;
        OneSignal.userId = 0;
        OneSignal.emailId = 0;
        OneSignal.smsId = 0;
        OneSignal.subscribableStatus = 2147483647;
        OneSignal.languageContext = 0;
        OneSignal.appEntryState = OneSignal$AppEntryAction.APP_CLOSE;
        OSLogWrapper v0 = new OSLogWrapper();
        OneSignal.logger = v0;
        OneSignal$1 v0 = new OneSignal$1();
        OneSignal.sessionListener = v0;
        OSInAppMessageControllerFactory v0 = new OSInAppMessageControllerFactory();
        OneSignal.inAppMessageControllerFactory = v0;
        OSTimeImpl v0 = new OSTimeImpl();
        OneSignal.time = v0;
        OSRemoteParamController v0 = new OSRemoteParamController();
        OneSignal.remoteParamController = v0;
        OSTaskController v0 = new OSTaskController(OneSignal.logger);
        OneSignal.taskController = v0;
        OSTaskRemoteController v0 = new OSTaskRemoteController(OneSignal.remoteParamController, OneSignal.logger);
        OneSignal.taskRemoteController = v0;
        OneSignalRestClientWrapper v0 = new OneSignalRestClientWrapper();
        OneSignal.apiClient = v0;
        OSSharedPreferencesWrapper v0 = new OSSharedPreferencesWrapper();
        OneSignal.preferences = v0;
        OSTrackerFactory v1 = new OSTrackerFactory(v0, OneSignal.logger, OneSignal.time);
        OneSignal.trackerFactory = v1;
        OSSessionManager v0 = new OSSessionManager(OneSignal.sessionListener, v1, OneSignal.logger);
        OneSignal.sessionManager = v0;
        OneSignal$2 v0 = new OneSignal$2();
        OneSignal.outcomeEventsControllerSyncLock = v0;
        OneSignal.sdkType = "native";
        OSUtils v0 = new OSUtils();
        OneSignal.osUtils = v0;
        ArrayList v0 = new ArrayList();
        OneSignal.unprocessedOpenedNotifs = v0;
        HashSet v0 = new HashSet();
        OneSignal.postedOpenedNotifIds = v0;
        ArrayList v0 = new ArrayList();
        OneSignal.pendingGetTagsHandlers = v0;
    }

    public OneSignal() {
        super();
    }

    static void Log(com.onesignal.OneSignal$LOG_LEVEL p0, String p1) {
        OneSignal.Log(p0, p1, 0);
    }

    static void Log(com.onesignal.OneSignal$LOG_LEVEL p0, String p1, Throwable p2) {
        int v0 = p0.compareTo(OneSignal.logCatLevel);
        if (v0 < 1) {
            if (p0 == OneSignal$LOG_LEVEL.VERBOSE) {
            } else {
                if (p0 == OneSignal$LOG_LEVEL.DEBUG) {
                } else {
                    if (p0 == OneSignal$LOG_LEVEL.INFO) {
                    } else {
                        if (p0 == OneSignal$LOG_LEVEL.WARN) {
                        } else {
                            if (p0 != OneSignal$LOG_LEVEL.ERROR) {
                            }
                        }
                    }
                }
            }
        }
        int v0 = p0.compareTo(OneSignal.visualLogLevel);
        if (v0 < 1) {
            Activity v0 = OneSignal.getCurrentActivity();
            if (v0 != 0) {
                try {
                    StringBuilder v0 = new StringBuilder();
                    v0.append(p1);
                    v0.append("\n");
                    String p1 = v0.toString();
                    if (p2 != 0) {
                        StringBuilder v0 = new StringBuilder();
                        v0.append(p1);
                        String p1 = p2.getMessage();
                        v0.append(p1);
                        String p1 = v0.toString();
                        StringWriter v0 = new StringWriter();
                        PrintWriter v1 = new PrintWriter(v0);
                        p2.printStackTrace(v1);
                        StringBuilder p2 = new StringBuilder();
                        p2.append(p1);
                        String p1 = v0.toString();
                        p2.append(p1);
                        String p1 = p2.toString();
                    }
                    OneSignal$8 p2 = new OneSignal$8(p0, p1);
                    OSUtils.runOnMainUIThread(p2);
                }
            }
        }
        catch (Throwable e) {
        }
    }

    static com.onesignal.OSOutcomeEventsController access$000() {
        return OneSignal.outcomeEventsController;
    }

    static com.onesignal.OSLogger access$100() {
        return OneSignal.logger;
    }

    static boolean access$1002(boolean p0) {
        OneSignal.androidParamsRequestStarted = p0;
        return p0;
    }

    static com.onesignal.influence.data.OSTrackerFactory access$1100() {
        return OneSignal.trackerFactory;
    }

    static com.onesignal.OSSharedPreferences access$1200() {
        return OneSignal.preferences;
    }

    static com.onesignal.OSRemoteParamController access$1300() {
        return OneSignal.remoteParamController;
    }

    static void access$1400() {
        OneSignal.registerForPushToken();
    }

    static void access$1500() {
        OneSignal.registerUserTask();
    }

    static java.util.ArrayList access$1600() {
        return OneSignal.pendingGetTagsHandlers;
    }

    static void access$1700() {
        OneSignal.runGetTags();
    }

    static boolean access$1800() {
        return OneSignal.getTagsCall;
    }

    static boolean access$1802(boolean p0) {
        OneSignal.getTagsCall = p0;
        return p0;
    }

    static com.onesignal.LocationController$LocationPoint access$202(com.onesignal.LocationController$LocationPoint p0) {
        OneSignal.lastLocationPoint = p0;
        return p0;
    }

    static boolean access$302(boolean p0) {
        OneSignal.locationFired = p0;
        return p0;
    }

    static void access$400() {
        OneSignal.registerUser();
    }

    static int access$500() {
        return OneSignal.subscribableStatus;
    }

    static int access$502(int p0) {
        OneSignal.subscribableStatus = p0;
        return p0;
    }

    static boolean access$600(int p0) {
        boolean p0 = OneSignal.pushStatusRuntimeError(p0);
        return p0;
    }

    static String access$702(String p0) {
        OneSignal.lastRegistrationId = p0;
        return p0;
    }

    static boolean access$802(boolean p0) {
        OneSignal.registerForPushFired = p0;
        return p0;
    }

    static com.onesignal.OSSubscriptionState access$900(android.content.Context p0) {
        OSSubscriptionState p0 = OneSignal.getCurrentSubscriptionState(p0);
        return p0;
    }

    public static void addEmailSubscriptionObserver(com.onesignal.OSEmailSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not add email subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getEmailSubscriptionStateChangesObserver();
        v0.addObserver(OneSignal.logger);
        OSEmailSubscriptionState p0 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
        OSEmailSubscriptionState v0 = OneSignal.getLastEmailSubscriptionState(OneSignal.appContext);
        boolean p0 = p0.compare(v0);
        if (p0 != 0) {
            OSEmailSubscriptionState p0 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
            OSEmailSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
        }
    }

    static void addEntryStateListener(com.onesignal.OneSignal$EntryStateListener p0, com.onesignal.OneSignal$AppEntryAction p1) {
        boolean p1 = p1.equals(OneSignal$AppEntryAction.NOTIFICATION_CLICK);
        if (p1 == 0) {
            OneSignal.entryStateListeners.add(p0);
        }
    }

    static void addNetType(org.json.JSONObject p0) {
        try {
            Integer v1 = OneSignal.osUtils.getNetType();
            p0.put("net_type", v1);
        }
        catch (Throwable e) {
        }
    }

    public static void addPermissionObserver(com.onesignal.OSPermissionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not add permission observer");
            return;
        }
        OSObservable v0 = OneSignal.getPermissionStateChangesObserver();
        v0.addObserver(OneSignal.logger);
        OSPermissionState p0 = OneSignal.getCurrentPermissionState(OneSignal.appContext);
        OSPermissionState v0 = OneSignal.getLastPermissionState(OneSignal.appContext);
        boolean p0 = p0.compare(v0);
        if (p0 != 0) {
            OSPermissionState p0 = OneSignal.getCurrentPermissionState(OneSignal.appContext);
            OSPermissionChangedInternalObserver.fireChangesToPublicObserver(p0);
        }
    }

    public static void addSMSSubscriptionObserver(com.onesignal.OSSMSSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not add sms subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getSMSSubscriptionStateChangesObserver();
        v0.addObserver(OneSignal.logger);
        OSSMSSubscriptionState p0 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
        OSSMSSubscriptionState v0 = OneSignal.getLastSMSSubscriptionState(OneSignal.appContext);
        boolean p0 = p0.compare(v0);
        if (p0 != 0) {
            OSSMSSubscriptionState p0 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
            OSSMSSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
        }
    }

    public static void addSubscriptionObserver(com.onesignal.OSSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not add subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getSubscriptionStateChangesObserver();
        v0.addObserver(OneSignal.logger);
        OSSubscriptionState p0 = OneSignal.getCurrentSubscriptionState(OneSignal.appContext);
        OSSubscriptionState v0 = OneSignal.getLastSubscriptionState(OneSignal.appContext);
        boolean p0 = p0.compare(v0);
        if (p0 != 0) {
            OSSubscriptionState p0 = OneSignal.getCurrentSubscriptionState(OneSignal.appContext);
            OSSubscriptionChangedInternalObserver.fireChangesToPublicObserver(p0);
        }
    }

    public static void addTrigger(String p0, Object p1) {
        HashMap v0 = new HashMap();
        v0.put(p0, p1);
        OSInAppMessageController p0 = OneSignal.getInAppMessageController();
        p0.addTriggers(v0);
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)V
    public static void addTriggers(java.util.Map p0) {
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        v0.addTriggers(p0);
    }

    static void applicationOpenedByNotification(String p0) {
        OneSignal.appEntryState = OneSignal$AppEntryAction.NOTIFICATION_CLICK;
        OneSignal.sessionManager.onDirectInfluenceFromNotificationOpen(OneSignal$AppEntryAction.NOTIFICATION_CLICK, p0);
    }

    static boolean areNotificationsEnabledForSubscribedState() {
        boolean v0 = OneSignal.remoteParamController.unsubscribeWhenNotificationsAreDisabled();
        if (v0 != 0) {
            boolean v0 = OSUtils.areNotificationsEnabled(OneSignal.appContext);
            return v0;
        }
        return 1;
    }

    static boolean atLogLevel(com.onesignal.OneSignal$LOG_LEVEL p0) {
        int v0 = p0.compareTo(OneSignal.visualLogLevel);
        if (v0 >= 1) {
            int p0 = p0.compareTo(OneSignal.logCatLevel);
            if (p0 < 1) {
            } else {
            }
        }
        return 0;
    }

    static void backgroundSyncLogic() {
        if (OneSignal.inForeground != 0) {
            return;
        }
        if (OneSignal.trackAmazonPurchase != 0) {
            OneSignal.trackAmazonPurchase.checkListener();
        }
        FocusTimeController v0 = OneSignal.getFocusTimeController();
        v0.appBackgrounded();
        OneSignal.scheduleSyncService();
    }

    static void callEntryStateListeners(com.onesignal.OneSignal$AppEntryAction p0) {
        ArrayList v0 = new ArrayList(OneSignal.entryStateListeners);
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((OneSignal$EntryStateListener) v1).onEntryStateChange(p0);
            // loop back -> :goto_b
        }
    }

    public static void clearOneSignalNotifications() {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("clearOneSignalNotifications()");
        if (v0 == 0) {
            if (OneSignal.notificationDataController == 0) {
            } else {
                WeakReference v1 = new WeakReference(OneSignal.appContext);
                OneSignal.notificationDataController.clearOneSignalNotifications(v1);
                return;
            }
        }
        OneSignal.logger.error("Waiting for remote params. Moving clearOneSignalNotifications() operation to a pending queue.");
        OneSignal$31 v1 = new OneSignal$31();
        OneSignal.taskRemoteController.addTaskToQueue(v1);
    }

    public static void deleteTag(String p0) {
        OneSignal.deleteTag(p0, 0);
    }

    public static void deleteTag(String p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("deleteTag()");
        if (v0 != 0) {
            return;
        }
        ArrayList v0 = new ArrayList(1);
        v0.add(p0);
        OneSignal.deleteTags(v0, p1);
    }

    public static void deleteTags(String p0) {
        OneSignal.deleteTags(p0, 0);
    }

    public static void deleteTags(String p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        try {
            JSONArray v0 = new JSONArray(p0);
            OneSignal.deleteTags(v0, p1);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to generate JSON for deleteTags.", e);
        }
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    public static void deleteTags(java.util.Collection p0) {
        OneSignal.deleteTags(p0, 0);
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;Lcom/onesignal/OneSignal$ChangeTagsUpdateHandler;)V
    public static void deleteTags(java.util.Collection p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("deleteTags()");
        if (v0 != 0) {
            return;
        }
        try {
            JSONObject v0 = new JSONObject();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                v0.put(((String) v1), "");
                // loop back -> :goto_12
            }
            OneSignal.sendTags(v0, p1);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to generate JSON for deleteTags.", e);
        }
    }

    public static void deleteTags(org.json.JSONArray p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("deleteTags()");
        if (v0 != 0) {
            return;
        }
        try {
            JSONObject v0 = new JSONObject();
            int v2 = p0.length();
            if (0 < v2) {
                String v2 = p0.getString(0);
                v0.put(v2, "");
                // loop back -> :goto_f
            }
            OneSignal.sendTags(v0, p1);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to generate JSON for deleteTags.", e);
        }
    }

    public static void disableGMSMissingPrompt(boolean p0) {
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        boolean v0 = v0.hasDisableGMSMissingPromptKey();
        if (v0 != 0) {
            return;
        }
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        v0.saveGMSMissingPromptDisable(p0);
    }

    public static void disablePush(boolean p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setSubscription()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setSubscription() operation to a pending queue.");
            OneSignal$27 v1 = new OneSignal$27(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        OSSubscriptionState v0 = OneSignal.getCurrentSubscriptionState(OneSignal.appContext);
        v0.setPushDisabled(p0);
        OneSignalStateSynchronizer.setSubscription((p0 ^ 1));
    }

    private static void doSessionInit() {
        boolean v0 = OneSignal.shouldStartNewSession();
        if (v0 != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Starting new session with appEntryState: ");
            OneSignal$AppEntryAction v2 = OneSignal.getAppEntryState();
            v1.append(v2);
            String v1 = v1.toString();
            OneSignal.logger.debug(v1);
            OneSignalStateSynchronizer.setNewSession();
            OSOutcomeEventsController v0 = OneSignal.getOutcomeEventsController();
            v0.cleanOutcomes();
            OneSignal$AppEntryAction v1 = OneSignal.getAppEntryState();
            OneSignal.sessionManager.restartSessionIfNeeded(v1);
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            v0.resetSessionLaunchTime();
            long v0 = OneSignal.time.getCurrentTimeMillis();
            OneSignal.setLastSessionTime(v0, v1);
        } else {
            boolean v0 = OneSignal.isInForeground();
            if (v0 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Continue on same session with appEntryState: ");
                OneSignal$AppEntryAction v2 = OneSignal.getAppEntryState();
                v1.append(v2);
                String v1 = v1.toString();
                OneSignal.logger.debug(v1);
                OneSignal$AppEntryAction v1 = OneSignal.getAppEntryState();
                OneSignal.sessionManager.attemptSessionUpgrade(v1);
            }
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        v0.initWithCachedInAppMessages();
        if (OneSignal.inForeground == 0) {
            boolean v0 = OneSignal.hasUserId();
            if (v0 != 0) {
                OneSignal.logger.debug("doSessionInit on background with already registered user");
            }
        }
        OneSignal.startRegistrationOrOnSession();
    }

    private static void fireCallbackForOpenedNotifications() {
        Iterator v0 = OneSignal.unprocessedOpenedNotifs.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            OneSignal.runNotificationOpenedCallback(((JSONArray) v1));
            // loop back -> :goto_6
        }
        OneSignal.unprocessedOpenedNotifs.clear();
    }

    static void fireEmailUpdateFailure() {
        if (OneSignal.emailUpdateHandler != 0) {
            OneSignal$EmailUpdateError v1 = new OneSignal$EmailUpdateError(OneSignal$EmailErrorType.NETWORK, "Failed due to network failure. Will retry on next sync.");
            OneSignal.emailUpdateHandler.onFailure(v1);
            OneSignal.emailUpdateHandler = 0;
        }
    }

    static void fireEmailUpdateSuccess() {
        if (OneSignal.emailUpdateHandler != 0) {
            OneSignal.emailUpdateHandler.onSuccess();
            OneSignal.emailUpdateHandler = 0;
        }
    }

    static void fireForegroundHandlers(com.onesignal.OSNotificationController p0) {
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, "Fire notificationWillShowInForegroundHandler");
        OSNotificationReceivedEvent p0 = p0.getNotificationReceivedEvent();
        try {
            OneSignal.notificationWillShowInForegroundHandler.notificationWillShowInForeground(p0);
        }
        return;
        catch (Throwable e) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, "Exception thrown while notification was being processed for display by notificationWillShowInForegroundHandler, showing notification in foreground!");
            OSNotification v1 = p0.getNotification();
            p0.complete(v1);
            throw e;
        }
    }

    private static void fireNotificationOpenedHandler(com.onesignal.OSNotificationOpenedResult p0) {
        OneSignal$25 v0 = new OneSignal$25(p0);
        OSUtils.runOnMainUIThread(v0);
    }

    static void fireSMSUpdateFailure() {
        if (OneSignal.smsUpdateHandler != 0) {
            OneSignal$OSSMSUpdateError v1 = new OneSignal$OSSMSUpdateError(OneSignal$SMSErrorType.NETWORK, "Failed due to network failure. Will retry on next sync.");
            OneSignal.smsUpdateHandler.onFailure(v1);
            OneSignal.smsUpdateHandler = 0;
        }
    }

    static void fireSMSUpdateSuccess(org.json.JSONObject p0) {
        if (OneSignal.smsUpdateHandler != 0) {
            OneSignal.smsUpdateHandler.onSuccess(p0);
            OneSignal.smsUpdateHandler = 0;
        }
    }

    private static com.onesignal.OSNotificationOpenedResult generateNotificationOpenedResult(org.json.JSONArray p0) {
        int v1 = p0.length();
        JSONObject v3 = p0.optJSONObject(0);
        int v3 = v3.optInt("androidNotificationId");
        ArrayList v4 = new ArrayList();
        if (0 < v1) {
            try {
                JSONObject v9 = p0.getJSONObject(0);
                if (0 == 0) {
                    boolean v10 = v9.has("actionId");
                    if (v10 != 0) {
                        String v8 = v9.optString("actionId", 0);
                    }
                }
                if (1 != 0) {
                } else {
                    OSNotification v10 = new OSNotification(v9);
                    v4.add(v10);
                }
                catch (Throwable e) {
                    StringBuilder v12 = new StringBuilder();
                    v12.append("Error parsing JSON item ");
                    v12.append(0);
                    v12.append("/");
                    v12.append(v1);
                    v12.append(" for callback.");
                    String v12 = v12.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v12, e);
                    // loop back -> :goto_1b
                    if (v8 != 0) {
                    } else {
                    }
                    OSNotificationAction v0 = new OSNotificationAction(OSNotificationAction$ActionType.Opened, v8);
                    OSNotification p0 = new OSNotification(v4, v9, v3);
                    OSNotificationOpenedResult v1 = new OSNotificationOpenedResult(p0, v0);
                    return v1;
                }
            }
        }
    }

    static com.onesignal.OneSignal$AppEntryAction getAppEntryState() {
        return OneSignal.appEntryState;
    }

    static boolean getClearGroupSummaryClick() {
        boolean v0 = OneSignal.remoteParamController.getClearGroupSummaryClick();
        return v0;
    }

    static android.app.Activity getCurrentActivity() {
        ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        if (v0 != 0) {
            Activity v0 = v0.getCurActivity();
        } else {
        }
        return 0;
    }

    private static com.onesignal.OSEmailSubscriptionState getCurrentEmailSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.currentEmailSubscriptionState == 0) {
            OSEmailSubscriptionState p0 = new OSEmailSubscriptionState(0);
            OneSignal.currentEmailSubscriptionState = p0;
            OSObservable p0 = p0.getObservable();
            OSEmailSubscriptionChangedInternalObserver v0 = new OSEmailSubscriptionChangedInternalObserver();
            p0.addObserverStrong(v0);
        }
        return OneSignal.currentEmailSubscriptionState;
    }

    private static com.onesignal.OSPermissionState getCurrentPermissionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.currentPermissionState == 0) {
            OSPermissionState p0 = new OSPermissionState(0);
            OneSignal.currentPermissionState = p0;
            OSObservable p0 = p0.getObservable();
            OSPermissionChangedInternalObserver v0 = new OSPermissionChangedInternalObserver();
            p0.addObserverStrong(v0);
        }
        return OneSignal.currentPermissionState;
    }

    private static com.onesignal.OSSMSSubscriptionState getCurrentSMSSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.currentSMSSubscriptionState == 0) {
            OSSMSSubscriptionState p0 = new OSSMSSubscriptionState(0);
            OneSignal.currentSMSSubscriptionState = p0;
            OSObservable p0 = p0.getObservable();
            OSSMSSubscriptionChangedInternalObserver v0 = new OSSMSSubscriptionChangedInternalObserver();
            p0.addObserverStrong(v0);
        }
        return OneSignal.currentSMSSubscriptionState;
    }

    private static com.onesignal.OSSubscriptionState getCurrentSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.currentSubscriptionState == 0) {
            OSPermissionState v1 = OneSignal.getCurrentPermissionState(0);
            boolean v1 = v1.areNotificationsEnabled();
            OSSubscriptionState v0 = new OSSubscriptionState(0, v1);
            OneSignal.currentSubscriptionState = v0;
            OSPermissionState p0 = OneSignal.getCurrentPermissionState(0);
            OSObservable p0 = p0.getObservable();
            p0.addObserver(OneSignal.currentSubscriptionState);
            OSObservable p0 = OneSignal.currentSubscriptionState.getObservable();
            OSSubscriptionChangedInternalObserver v0 = new OSSubscriptionChangedInternalObserver();
            p0.addObserverStrong(v0);
        }
        return OneSignal.currentSubscriptionState;
    }

    static com.onesignal.OneSignalDbHelper getDBHelperInstance() {
        OneSignalDbHelper v0 = OneSignalDbHelper.getInstance(OneSignal.appContext);
        return v0;
    }

    static com.onesignal.OneSignalDbHelper getDBHelperInstance(android.content.Context p0) {
        OneSignalDbHelper p0 = OneSignalDbHelper.getInstance(p0);
        return p0;
    }

    static com.onesignal.DelayedConsentInitializationParameters getDelayedInitParams() {
        return OneSignal.delayedInitParams;
    }

    public static com.onesignal.OSDeviceState getDeviceState() {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not get OSDeviceState");
            return 0;
        }
        OSSubscriptionState v0 = OneSignal.getCurrentSubscriptionState(0);
        OSPermissionState v1 = OneSignal.getCurrentPermissionState(OneSignal.appContext);
        OSEmailSubscriptionState v2 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
        OSSMSSubscriptionState v3 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
        OSDeviceState v4 = new OSDeviceState(v0, v1, v2, v3);
        return v4;
    }

    static boolean getDisableGMSMissingPrompt() {
        boolean v0 = OneSignal.remoteParamController.isGMSMissingPromptDisable();
        return v0;
    }

    static String getEmailId() {
        if (OneSignal.emailId == 0) {
            if (OneSignal.appContext != 0) {
                String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "OS_EMAIL_ID", 0);
                OneSignal.emailId = v0;
            }
        }
        boolean v0 = TextUtils.isEmpty(OneSignal.emailId);
        if (v0 != 0) {
            return 0;
        }
        return OneSignal.emailId;
    }

    static com.onesignal.OSEmailSubscriptionState getEmailSubscriptionState() {
        OSEmailSubscriptionState v0 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
        return v0;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Lcom/onesignal/OSEmailSubscriptionObserver;Lcom/onesignal/OSEmailSubscriptionStateChanges;>;
    static com.onesignal.OSObservable getEmailSubscriptionStateChangesObserver() {
        if (OneSignal.emailSubscriptionStateChangesObserver == 0) {
            OSObservable v0 = new OSObservable("onOSEmailSubscriptionChanged", 1);
            OneSignal.emailSubscriptionStateChangesObserver = v0;
        }
        return OneSignal.emailSubscriptionStateChangesObserver;
    }

    static boolean getFirebaseAnalyticsEnabled() {
        boolean v0 = OneSignal.remoteParamController.getFirebaseAnalyticsEnabled();
        return v0;
    }

    static com.onesignal.FocusTimeController getFocusTimeController() {
        if (OneSignal.focusTimeController == 0) {
            OSFocusTimeProcessorFactory v1 = new OSFocusTimeProcessorFactory();
            FocusTimeController v0 = new FocusTimeController(v1, OneSignal.logger);
            OneSignal.focusTimeController = v0;
        }
        return OneSignal.focusTimeController;
    }

    static com.onesignal.OSInAppMessageController getInAppMessageController() {
        OneSignalDbHelper v1 = OneSignal.getDBHelperInstance();
        OSLogger v3 = OneSignal.getLogger();
        OSSharedPreferences v4 = OneSignal.getSharedPreferences();
        OSInAppMessageController v0 = OneSignal.inAppMessageControllerFactory.getController(v1, OneSignal.taskController, v3, v4, OneSignal.languageContext);
        return v0;
    }

    private static com.onesignal.OSEmailSubscriptionState getLastEmailSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.lastEmailSubscriptionState == 0) {
            OSEmailSubscriptionState p0 = new OSEmailSubscriptionState(1);
            OneSignal.lastEmailSubscriptionState = p0;
        }
        return OneSignal.lastEmailSubscriptionState;
    }

    private static com.onesignal.OSPermissionState getLastPermissionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.lastPermissionState == 0) {
            OSPermissionState p0 = new OSPermissionState(1);
            OneSignal.lastPermissionState = p0;
        }
        return OneSignal.lastPermissionState;
    }

    private static com.onesignal.OSSMSSubscriptionState getLastSMSSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.lastSMSSubscriptionState == 0) {
            OSSMSSubscriptionState p0 = new OSSMSSubscriptionState(1);
            OneSignal.lastSMSSubscriptionState = p0;
        }
        return OneSignal.lastSMSSubscriptionState;
    }

    private static long getLastSessionTime() {
        long v0 = OneSignalPrefs.getLong(OneSignalPrefs.PREFS_ONESIGNAL, "OS_LAST_SESSION_TIME", -31000, v3);
        return v0;
    }

    private static com.onesignal.OSSubscriptionState getLastSubscriptionState(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        if (OneSignal.lastSubscriptionState == 0) {
            OSSubscriptionState p0 = new OSSubscriptionState(1, 0);
            OneSignal.lastSubscriptionState = p0;
        }
        return OneSignal.lastSubscriptionState;
    }

    private static com.onesignal.OneSignal$LOG_LEVEL getLogLevel(int p0) {
        switch (p0) {
            case 0: /* branch -> @0x1a */ break;
            case 1: /* branch -> @0x17 */ break;
            case 2: /* branch -> @0x14 */ break;
            case 3: /* branch -> @0x11 */ break;
            case 4: /* branch -> @0xe */ break;
            case 5: /* branch -> @0xb */ break;
            case 6: /* branch -> @0x8 */ break;
        }
        if (p0 < 0) {
            return OneSignal$LOG_LEVEL.NONE;
            return OneSignal$LOG_LEVEL.VERBOSE;
            return OneSignal$LOG_LEVEL.DEBUG;
            return OneSignal$LOG_LEVEL.INFO;
            return OneSignal$LOG_LEVEL.WARN;
            return OneSignal$LOG_LEVEL.ERROR;
            return OneSignal$LOG_LEVEL.FATAL;
            return OneSignal$LOG_LEVEL.NONE;
        }
        return OneSignal$LOG_LEVEL.VERBOSE;
    }

    static com.onesignal.OSLogger getLogger() {
        return OneSignal.logger;
    }

    static String getNotificationIdFromFCMJson(org.json.JSONObject p0) {
        if (p0 == 0) {
            return 0;
        }
        try {
            String p0 = p0.getString("custom");
            JSONObject v2 = new JSONObject(p0);
            boolean p0 = v2.has("i");
            if (p0 != 0) {
                String p0 = v2.optString("i", 0);
                return p0;
            }
            OneSignal.logger.debug("Not a OneSignal formatted FCM message. No 'i' field in custom.");
        }
        catch (JSONException e) {
            OneSignal.logger.debug("Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.");
            return 0;
        }
    }

    static com.onesignal.OSOutcomeEventsController getOutcomeEventsController() {
        if (OneSignal.outcomeEventsController == 0) {
            synchronized (OneSignal.outcomeEventsControllerSyncLock) {
                try {
                    if (OneSignal.outcomeEventsController == 0) {
                        if (OneSignal.outcomeEventsFactory == 0) {
                            OneSignalDbHelper v1 = OneSignal.getDBHelperInstance();
                            OSOutcomeEventsFactory v2 = new OSOutcomeEventsFactory(OneSignal.logger, OneSignal.apiClient, v1, OneSignal.preferences);
                            OneSignal.outcomeEventsFactory = v2;
                        }
                        OSOutcomeEventsController v1 = new OSOutcomeEventsController(OneSignal.sessionManager, OneSignal.outcomeEventsFactory);
                        OneSignal.outcomeEventsController = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return OneSignal.outcomeEventsController;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Lcom/onesignal/OSPermissionObserver;Lcom/onesignal/OSPermissionStateChanges;>;
    static com.onesignal.OSObservable getPermissionStateChangesObserver() {
        if (OneSignal.permissionStateChangesObserver == 0) {
            OSObservable v0 = new OSObservable("onOSPermissionChanged", 1);
            OneSignal.permissionStateChangesObserver = v0;
        }
        return OneSignal.permissionStateChangesObserver;
    }

    private static com.onesignal.PushRegistrator getPushRegistrator() {
        if (OneSignal.mPushRegistrator != 0) {
            return OneSignal.mPushRegistrator;
        }
        boolean v0 = OSUtils.isFireOSDeviceType();
        if (v0 != 0) {
            PushRegistratorADM v0 = new PushRegistratorADM();
            OneSignal.mPushRegistrator = v0;
        } else {
            boolean v0 = OSUtils.isAndroidDeviceType();
            if (v0 != 0) {
                boolean v0 = OSUtils.hasFCMLibrary();
                if (v0 != 0) {
                    PushRegistratorFCM v0 = OneSignal.getPushRegistratorFCM();
                    OneSignal.mPushRegistrator = v0;
                    PushRegistratorHMS v0 = new PushRegistratorHMS();
                    OneSignal.mPushRegistrator = v0;
                }
                return OneSignal.mPushRegistrator;
            }
        }
    }

    private static com.onesignal.PushRegistratorFCM getPushRegistratorFCM() {
        OneSignalRemoteParams$Params v0 = OneSignal.remoteParamController.getRemoteParams();
        if (v0.fcmParams != 0) {
            PushRegistratorFCM$Params v1 = new PushRegistratorFCM$Params(v0.fcmParams.projectId, v0.fcmParams.appId, v0.fcmParams.apiKey);
        } else {
        }
        PushRegistratorFCM v0 = new PushRegistratorFCM(OneSignal.appContext, 0);
        return v0;
    }

    static com.onesignal.OSRemoteParamController getRemoteParamController() {
        return OneSignal.remoteParamController;
    }

    static com.onesignal.OneSignalRemoteParams$Params getRemoteParams() {
        OneSignalRemoteParams$Params v0 = OneSignal.remoteParamController.getRemoteParams();
        return v0;
    }

    static String getSMSId() {
        if (OneSignal.smsId == 0) {
            if (OneSignal.appContext != 0) {
                String v0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_ID", 0);
                OneSignal.smsId = v0;
            }
        }
        boolean v0 = TextUtils.isEmpty(OneSignal.smsId);
        if (v0 != 0) {
            return 0;
        }
        return OneSignal.smsId;
    }

    static com.onesignal.OSSMSSubscriptionState getSMSSubscriptionState() {
        OSSMSSubscriptionState v0 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
        return v0;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Lcom/onesignal/OSSMSSubscriptionObserver;Lcom/onesignal/OSSMSSubscriptionStateChanges;>;
    static com.onesignal.OSObservable getSMSSubscriptionStateChangesObserver() {
        if (OneSignal.smsSubscriptionStateChangesObserver == 0) {
            OSObservable v0 = new OSObservable("onSMSSubscriptionChanged", 1);
            OneSignal.smsSubscriptionStateChangesObserver = v0;
        }
        return OneSignal.smsSubscriptionStateChangesObserver;
    }

    static String getSavedAppId() {
        String v0 = OneSignal.getSavedAppId(OneSignal.appContext);
        return v0;
    }

    private static String getSavedAppId(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        String p0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "GT_APP_ID", 0);
        return p0;
    }

    private static String getSavedUserId(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        String p0 = OneSignalPrefs.getString(OneSignalPrefs.PREFS_ONESIGNAL, "GT_PLAYER_ID", 0);
        return p0;
    }

    public static String getSdkVersionRaw() {
        return "040803";
    }

    static com.onesignal.OSSessionManager$SessionListener getSessionListener() {
        return OneSignal.sessionListener;
    }

    static com.onesignal.OSSessionManager getSessionManager() {
        return OneSignal.sessionManager;
    }

    static com.onesignal.OSSharedPreferences getSharedPreferences() {
        return OneSignal.preferences;
    }

    // Signature: ()Lcom/onesignal/OSObservable<Lcom/onesignal/OSSubscriptionObserver;Lcom/onesignal/OSSubscriptionStateChanges;>;
    static com.onesignal.OSObservable getSubscriptionStateChangesObserver() {
        if (OneSignal.subscriptionStateChangesObserver == 0) {
            OSObservable v0 = new OSObservable("onOSSubscriptionChanged", 1);
            OneSignal.subscriptionStateChangesObserver = v0;
        }
        return OneSignal.subscriptionStateChangesObserver;
    }

    public static void getTags(com.onesignal.OneSignal$OSGetTagsHandler p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("getTags()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving getTags() operation to a pending queue.");
            OneSignal$22 v1 = new OneSignal$22(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        if (p0 == 0) {
            OneSignal.logger.error("getTags called with null GetTagsHandler!");
            return;
        }
        OneSignal$23 v1 = new OneSignal$23(OneSignal.logger);
        Thread v0 = new Thread(v1, "OS_GETTAGS");
        v0.start();
    }

    static com.onesignal.OSTaskController getTaskController() {
        return OneSignal.taskController;
    }

    static com.onesignal.OSTaskController getTaskRemoteController() {
        return OneSignal.taskRemoteController;
    }

    static com.onesignal.OSTime getTime() {
        return OneSignal.time;
    }

    private static String getTimeZoneId() {
        if (Build$VERSION.SDK_INT >= 26) {
            ZoneId v0 = n1.a();
            String v0 = f1.a(v0);
            return v0;
        }
        TimeZone v0 = TimeZone.getDefault();
        String v0 = v0.getID();
        return v0;
    }

    private static int getTimeZoneOffset() {
        Calendar v0 = Calendar.getInstance();
        TimeZone v0 = v0.getTimeZone();
        int v1 = v0.getRawOffset();
        Date v2 = new Date();
        boolean v2 = v0.inDaylightTime(v2);
        if (v2 != 0) {
            int v0 = v0.getDSTSavings();
        }
        return ((v1 + v0) / 1000);
    }

    public static Object getTriggerValueForKey(String p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("Before calling getTriggerValueForKey, Make sure OneSignal initWithContext and setAppId is called first");
            return 0;
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        Object p0 = v0.getTriggerValue(0);
        return p0;
    }

    // Signature: ()Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;
    public static java.util.Map getTriggers() {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("Before calling getTriggers, Make sure OneSignal initWithContext and setAppId is called first");
            HashMap v0 = new HashMap();
            return v0;
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        Map v0 = v0.getTriggers();
        return v0;
    }

    static String getUserId() {
        if (OneSignal.userId == 0) {
            if (OneSignal.appContext != 0) {
                String v0 = OneSignal.getSavedUserId(OneSignal.appContext);
                OneSignal.userId = v0;
            }
        }
        return OneSignal.userId;
    }

    private static void handleActivityLifecycleHandler(android.content.Context p0) {
        ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
        Activity v2 = OneSignal.getCurrentActivity();
        if (v2 == 0) {
        } else {
        }
        if (0 != 0) {
            if ((p0 instanceof Activity) != 0) {
            } else {
            } else {
            }
            OneSignal.setInForeground(1);
            StringBuilder v6 = new StringBuilder();
            v6.append("OneSignal handleActivityLifecycleHandler inForeground: ");
            v6.append(OneSignal.inForeground);
            String v6 = v6.toString();
            OneSignal.logger.debug(v6);
            if (OneSignal.inForeground != 0) {
                if (0 != 0) {
                    if ((p0 instanceof Activity) != 0) {
                        if (v0 != 0) {
                            v0.setCurActivity(((Activity) p0));
                            v0.setNextResumeIsFirstActivity(1);
                        }
                    }
                }
                OSNotificationRestoreWorkManager.beginEnqueueingWork(p0, 0);
                FocusTimeController p0 = OneSignal.getFocusTimeController();
                p0.appForegrounded();
            } else {
                if (v0 != 0) {
                    v0.setNextResumeIsFirstActivity(1);
                }
            }
        }
    }

    private static void handleAmazonPurchase() {
        try {
            Class.forName("com.amazon.device.iap.PurchasingListener");
            TrackAmazonPurchase v0 = new TrackAmazonPurchase(OneSignal.appContext);
            OneSignal.trackAmazonPurchase = v0;
        }
        catch (ClassNotFoundException e) {
        }
    }

    private static void handleAppIdChange() {
        String v0 = OneSignal.getSavedAppId();
        if (v0 != 0) {
            boolean v1 = v0.equals(OneSignal.appId);
            if (v1 == 0) {
                StringBuilder v2 = new StringBuilder();
                v2.append("App id has changed:\nFrom: ");
                v2.append(v0);
                v2.append("\n To: ");
                v2.append(OneSignal.appId);
                v2.append("\nClearing the user id, app state, and remoteParams as they are no longer valid");
                String v0 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
                OneSignal.saveAppId(OneSignal.appId);
                OneSignalStateSynchronizer.resetCurrentState();
                OneSignal.remoteParamController.clearRemoteParams();
                StringBuilder v1 = new StringBuilder();
                v1.append("App id set for first time:  ");
                v1.append(OneSignal.appId);
                String v1 = v1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
                BadgeCountUpdater.updateCount(0, OneSignal.appContext);
                OneSignal.saveAppId(OneSignal.appId);
            }
        }
    }

    static void handleFailedEmailLogout() {
        if (OneSignal.emailLogoutHandler != 0) {
            OneSignal$EmailUpdateError v1 = new OneSignal$EmailUpdateError(OneSignal$EmailErrorType.NETWORK, "Failed due to network failure. Will retry on next sync.");
            OneSignal.emailLogoutHandler.onFailure(v1);
            OneSignal.emailLogoutHandler = 0;
        }
    }

    static void handleFailedSMSLogout() {
        if (OneSignal.smsLogoutHandler != 0) {
            OneSignal$OSSMSUpdateError v1 = new OneSignal$OSSMSUpdateError(OneSignal$SMSErrorType.NETWORK, "Failed due to network failure. Will retry on next sync.");
            OneSignal.smsLogoutHandler.onFailure(v1);
            OneSignal.smsLogoutHandler = 0;
        }
    }

    static void handleNotificationOpen(android.app.Activity p0, org.json.JSONArray p1, String p2) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(0);
        if (v0 != 0) {
            return;
        }
        OneSignal.notificationOpenedRESTCall(p0, p1);
        if (OneSignal.trackFirebaseAnalytics != 0) {
            boolean v0 = OneSignal.getFirebaseAnalyticsEnabled();
            if (v0 != 0) {
                OSNotificationOpenedResult v1 = OneSignal.generateNotificationOpenedResult(p1);
                OneSignal.trackFirebaseAnalytics.trackOpenedEvent(v1);
            }
        }
        boolean v0 = OneSignal.shouldInitDirectSessionFromNotificationOpen(p0, p1);
        if (v0 != 0) {
            OneSignal.applicationOpenedByNotification(p2);
        }
        OneSignal.openDestinationActivity(p0, p1);
        OneSignal.runNotificationOpenedCallback(p1);
    }

    static void handleNotificationReceived(com.onesignal.OSNotificationGenerationJob p0) {
        try {
            JSONObject v1 = p0.getJsonPayload();
            String v1 = v1.toString();
            JSONObject v0 = new JSONObject(v1);
            Integer p0 = p0.getAndroidId();
            v0.put("androidNotificationId", p0);
            JSONArray p0 = NotificationBundleProcessor.newJsonArray(v0);
            OSNotificationOpenedResult p0 = OneSignal.generateNotificationOpenedResult(p0);
            if (OneSignal.trackFirebaseAnalytics != 0) {
                boolean v0 = OneSignal.getFirebaseAnalyticsEnabled();
                if (v0 != 0) {
                    OneSignal.trackFirebaseAnalytics.trackReceivedEvent(p0);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static void handleSuccessfulEmailLogout() {
        if (OneSignal.emailLogoutHandler != 0) {
            OneSignal.emailLogoutHandler.onSuccess();
            OneSignal.emailLogoutHandler = 0;
        }
    }

    static void handleSuccessfulSMSlLogout(org.json.JSONObject p0) {
        if (OneSignal.smsLogoutHandler != 0) {
            OneSignal.smsLogoutHandler.onSuccess(p0);
            OneSignal.smsLogoutHandler = 0;
        }
    }

    static boolean hasEmailId() {
        boolean v0 = TextUtils.isEmpty(OneSignal.emailId);
        return (v0 ^ 1);
    }

    static boolean hasSMSlId() {
        boolean v0 = TextUtils.isEmpty(OneSignal.smsId);
        return (v0 ^ 1);
    }

    static boolean hasUserId() {
        String v0 = OneSignal.getUserId();
        if (v0 != 0) {
        } else {
        }
        return 0;
    }

    private static void init(android.content.Context p0) {
        synchronized (OneSignal.class) {
            try {
                OneSignal.logger.verbose("Starting OneSignal initialization!");
                OSNotificationController.setupNotificationServiceExtension(OneSignal.appContext);
                boolean v1 = OneSignal.requiresUserPrivacyConsent();
                if (v1 == 0) {
                    boolean v1 = OneSignal.remoteParamController.isRemoteParamsCallDone();
                    if (v1 == 0) {
                    } else {
                        if (OneSignal.subscribableStatus != 2147483647) {
                        } else {
                            int v1 = OneSignal.osUtils.initializationChecker(OneSignal.appContext, OneSignal.appId);
                        }
                        OneSignal.subscribableStatus = v1;
                        boolean v1 = OneSignal.isSubscriptionStatusUninitializable();
                    }
                    if (v1 != 0) {
                        return;
                    }
                    try {
                        if (OneSignal.initDone != 0) {
                            if (OneSignal.notificationOpenedHandler != 0) {
                                OneSignal.fireCallbackForOpenedNotifications();
                            }
                            OneSignal.logger.debug("OneSignal SDK initialization already completed.");
                        }
                        return;
                    }
                    try {
                        OneSignal.handleActivityLifecycleHandler(OneSignal.logger);
                        OneSignal.appActivity = 0;
                        OneSignalStateSynchronizer.initUserState();
                        OneSignal.handleAppIdChange();
                        OneSignal.handleAmazonPurchase();
                        OSPermissionState p0 = OneSignal.getCurrentPermissionState(OneSignal.appContext);
                        OSPermissionChangedInternalObserver.handleInternalChanges(p0);
                        OneSignal.doSessionInit();
                        if (OneSignal.notificationOpenedHandler != 0) {
                            OneSignal.fireCallbackForOpenedNotifications();
                        }
                        boolean p0 = TrackGooglePurchase.CanTrack(OneSignal.appContext);
                        if (p0 != 0) {
                            TrackGooglePurchase p0 = new TrackGooglePurchase(OneSignal.appContext);
                            OneSignal.trackGooglePurchase = p0;
                        }
                        boolean p0 = TrackFirebaseAnalytics.CanTrack();
                        if (p0 != 0) {
                            TrackFirebaseAnalytics p0 = new TrackFirebaseAnalytics(OneSignal.appContext);
                            OneSignal.trackFirebaseAnalytics = p0;
                        }
                        OneSignal.initDone = 1;
                        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, "OneSignal SDK initialization done.");
                        OSOutcomeEventsController p0 = OneSignal.getOutcomeEventsController();
                        p0.sendSavedOutcomes();
                        OneSignal.taskRemoteController.startPendingTasks();
                    }
                    return;
                }
            }
            try {
                boolean v1 = OneSignal.remoteParamController.isRemoteParamsCallDone();
                if (v1 == 0) {
                    OneSignal.logger.verbose("OneSignal SDK initialization delayed, waiting for remote params.");
                } else {
                    OneSignal.logger.verbose("OneSignal SDK initialization delayed, waiting for privacy consent to be set.");
                }
                DelayedConsentInitializationParameters v1 = new DelayedConsentInitializationParameters(OneSignal.appContext, OneSignal.appId);
                OneSignal.delayedInitParams = v1;
                OneSignal.appId = 0;
                if (OneSignal.appId != 0) {
                    if (OneSignal.taskRemoteController != 0) {
                        String p0 = OneSignal.getUserId();
                        OneSignal.makeAndroidParamsRequest(OneSignal.appId, p0, 0);
                    }
                }
            }
        }
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                catch (Throwable e) {
                    catch (Throwable e) {
                    }
                    throw e;
                }
            }
        }
    }

    public static void initWithContext(android.content.Context p0) {
        if (p0 == 0) {
            OneSignal.logger.warning("initWithContext called with null context, ignoring!");
            return;
        }
        if ((OneSignal.logger instanceof Activity) != 0) {
            WeakReference v0 = new WeakReference(((Activity) OneSignal.logger));
            OneSignal.appActivity = v0;
        }
        if (OneSignal.appContext == 0) {
        } else {
        }
        Context v1 = OneSignal.logger.getApplicationContext();
        OneSignal.appContext = v1;
        OneSignal.setupContextListeners(0);
        OneSignal.setupPrivacyConsent(OneSignal.appContext);
        if (OneSignal.appId == 0) {
            String p0 = OneSignal.getSavedAppId();
            if (p0 == 0) {
                OneSignal.logger.warning("appContext set, but please call setAppId(appId) with a valid appId to complete OneSignal init!");
            } else {
                StringBuilder v1 = new StringBuilder();
                v1.append("appContext set and cached app id found, calling setAppId with: ");
                v1.append(OneSignal.logger);
                String v1 = v1.toString();
                OneSignal.logger.verbose(v1);
                OneSignal.setAppId(OneSignal.logger);
            }
            return;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("initWithContext called with: ");
        v1.append(OneSignal.logger);
        String v1 = v1.toString();
        OneSignal.logger.verbose(v1);
        OneSignal.init(OneSignal.logger);
    }

    private static void internalFireGetTagsCallbacks() {
        synchronized (OneSignal.pendingGetTagsHandlers) {
            try {
                int v1 = OneSignal.pendingGetTagsHandlers.size();
                if (v1 == 0) {
                    return;
                }
            }
        }
        OneSignal$24 v1 = new OneSignal$24();
        Thread v0 = new Thread(v1, "OS_GETTAGS_CALLBACK");
        v0.start();
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    static boolean isAppActive() {
        if (OneSignal.initDone != 0) {
            boolean v0 = OneSignal.isInForeground();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    public static boolean isInAppMessagingPaused() {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("Before calling isInAppMessagingPaused, Make sure OneSignal initWithContext and setAppId is called first");
            return 0;
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        boolean v0 = v0.inAppMessagingEnabled();
        return (v0 ^ 1);
    }

    static boolean isInForeground() {
        return OneSignal.inForeground;
    }

    static boolean isInitDone() {
        return OneSignal.initDone;
    }

    public static boolean isLocationShared() {
        boolean v0 = OneSignal.remoteParamController.isLocationShared();
        return v0;
    }

    private static boolean isPastOnSessionTime() {
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        long v2 = OneSignal.getLastSessionTime();
        StringBuilder v7 = new StringBuilder();
        v7.append("isPastOnSessionTime currentTimeMillis: ");
        v7.append(v0, v1);
        v7.append(" lastSessionTime: ");
        v7.append(v2, v3);
        v7.append(" difference: ");
        v7.append((v0 - v2), v5);
        String v0 = v7.toString();
        OneSignal.logger.debug(v0);
        if (Double.compare((v0 - v2), 30000) >= 0) {
        } else {
        }
        return 0;
    }

    private static boolean isSubscriptionStatusUninitializable() {
        if (OneSignal.subscribableStatus == -999) {
        } else {
        }
        return 0;
    }

    static boolean isUserPrivacyConsentRequired() {
        boolean v0 = OneSignal.remoteParamController.isPrivacyConsentRequired();
        return v0;
    }

    private static boolean isValidOutcomeEntry(String p0) {
        if (p0 != 0) {
            boolean p0 = p0.isEmpty();
            if (p0 != 0) {
            } else {
                return 1;
            }
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Outcome name must not be empty");
        return 0;
    }

    private static boolean isValidOutcomeValue(float p0) {
        if (Double.compare(p0, 0) <= 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Outcome value must be greater than 0");
            return 0;
        }
        return 1;
    }

    static void logHttpError(String p0, int p1, Throwable p2, String p3) {
        if (p3 != 0) {
            boolean v0 = OneSignal.atLogLevel(OneSignal$LOG_LEVEL.INFO);
            if (v0 != 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("\n");
                v0.append(p3);
                v0.append("\n");
                String p3 = v0.toString();
            } else {
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("HTTP code: ");
            v1.append(p1);
            v1.append(" ");
            v1.append(p0);
            v1.append("");
            String p0 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.WARN, p0, p2);
        }
    }

    public static void logoutEmail() {
        OneSignal.logoutEmail(0);
    }

    public static void logoutEmail(com.onesignal.OneSignal$EmailUpdateHandler p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("logoutEmail()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving logoutEmail() operation to a pending task queue.");
            OneSignal$14 v1 = new OneSignal$14(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        String v0 = OneSignal.getEmailId();
        if (v0 == 0) {
            if (p0 != 0) {
                OneSignal$EmailUpdateError v1 = new OneSignal$EmailUpdateError(OneSignal$EmailErrorType.INVALID_OPERATION, "logoutEmail not valid as email was not set or already logged out!");
                p0.onFailure(v1);
            }
            OneSignal.logger.error("logoutEmail not valid as email was not set or already logged out!");
            return;
        }
        OneSignal.emailLogoutHandler = OneSignal.logger;
        OneSignalStateSynchronizer.logoutEmail();
    }

    public static void logoutSMSNumber() {
        OneSignal.logoutSMSNumber(0);
    }

    public static void logoutSMSNumber(com.onesignal.OneSignal$OSSMSUpdateHandler p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("logoutSMSNumber()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving logoutSMSNumber() operation to a pending task queue.");
            OneSignal$12 v1 = new OneSignal$12(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        String v0 = OneSignal.getSMSId();
        if (v0 == 0) {
            if (p0 != 0) {
                OneSignal$OSSMSUpdateError v1 = new OneSignal$OSSMSUpdateError(OneSignal$SMSErrorType.INVALID_OPERATION, "logoutSMSNumber() not valid as sms number was not set or already logged out!");
                p0.onFailure(v1);
            }
            OneSignal.logger.error("logoutSMSNumber() not valid as sms number was not set or already logged out!");
            return;
        }
        OneSignal.smsLogoutHandler = OneSignal.logger;
        OneSignalStateSynchronizer.logoutSMS();
    }

    private static void makeAndroidParamsRequest(String p0, String p1, boolean p2) {
        OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
        if (v0 == 0) {
            if (OneSignal.androidParamsRequestStarted != 0) {
            } else {
                OneSignal.androidParamsRequestStarted = 1;
                OneSignal$7 v0 = new OneSignal$7(p2);
                OneSignalRemoteParams.makeAndroidParamsRequest(p0, p1, v0);
            }
        }
    }

    static void notValidOrDuplicated(android.content.Context p0, org.json.JSONObject p1, com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback p2) {
        if (OneSignal.notificationDataController == 0) {
            OneSignalDbHelper p0 = OneSignal.getDBHelperInstance(p0);
            OSNotificationDataController v0 = new OSNotificationDataController(p0, OneSignal.logger);
            OneSignal.notificationDataController = v0;
        }
        OneSignal.notificationDataController.notValidOrDuplicated(p1, p2);
    }

    private static void notificationOpenedRESTCall(android.content.Context p0, org.json.JSONArray p1) {
        int v1 = p1.length();
        if (0 < v1) {
            try {
                JSONObject v1 = p1.getJSONObject(0);
                String v1 = v1.optString("custom", 0);
                JSONObject v2 = new JSONObject(v1);
                String v1 = v2.optString("i", 0);
                boolean v2 = OneSignal.postedOpenedNotifIds.contains(v1);
                if (v2 != 0) {
                } else {
                    OneSignal.postedOpenedNotifIds.add(v1);
                    JSONObject v2 = new JSONObject();
                    String v4 = OneSignal.getSavedAppId(p0);
                    v2.put("app_id", v4);
                    String v4 = OneSignal.getSavedUserId(p0);
                    v2.put("player_id", v4);
                    v2.put("opened", 1);
                    int v4 = OneSignal.osUtils.getDeviceType();
                    v2.put("device_type", v4);
                    StringBuilder v3 = new StringBuilder();
                    v3.append("notifications/");
                    v3.append(v1);
                    String v1 = v3.toString();
                    OneSignal$26 v3 = new OneSignal$26();
                    OneSignalRestClient.put(v1, v2, v3);
                }
                catch (Throwable e) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to generate JSON to send notification opened.", e);
                    // loop back -> :goto_1
                }
            }
        }
    }

    static void onAppFocus() {
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Application on focus");
        OneSignal.setInForeground(1);
        boolean v1 = OneSignal.appEntryState.equals(OneSignal$AppEntryAction.NOTIFICATION_CLICK);
        if (v1 == 0) {
            OneSignal.callEntryStateListeners(OneSignal.appEntryState);
            boolean v1 = OneSignal.appEntryState.equals(OneSignal$AppEntryAction.NOTIFICATION_CLICK);
            if (v1 == 0) {
                OneSignal.appEntryState = OneSignal$AppEntryAction.APP_OPEN;
            }
        }
        LocationController.onFocusChange();
        NotificationPermissionController.INSTANCE.onAppForegrounded();
        boolean v1 = OSUtils.shouldLogMissingAppIdError(OneSignal.appId);
        if (v1 != 0) {
            return;
        }
        boolean v1 = OneSignal.remoteParamController.isRemoteParamsCallDone();
        if (v1 == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Delay onAppFocus logic due to missing remote params");
            String v1 = OneSignal.getUserId();
            OneSignal.makeAndroidParamsRequest(OneSignal.appId, v1, 0);
            return;
        }
        OneSignal.onAppFocusLogic();
    }

    private static void onAppFocusLogic() {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("onAppFocus");
        if (v0 != 0) {
            return;
        }
        FocusTimeController v0 = OneSignal.getFocusTimeController();
        v0.appForegrounded();
        OneSignal.doSessionInit();
        if (OneSignal.trackGooglePurchase != 0) {
            OneSignal.trackGooglePurchase.trackIAP();
        }
        OSNotificationRestoreWorkManager.beginEnqueueingWork(OneSignal.appContext, 0);
        OneSignal.refreshNotificationPermissionState();
        if (OneSignal.trackFirebaseAnalytics != 0) {
            boolean v0 = OneSignal.getFirebaseAnalyticsEnabled();
            if (v0 != 0) {
                OneSignal.trackFirebaseAnalytics.trackInfluenceOpenEvent();
            }
        }
        OSSyncService v0 = OSSyncService.getInstance();
        v0.cancelSyncTask(OneSignal.appContext);
    }

    static void onAppLostFocus() {
        StringBuilder v1 = new StringBuilder();
        v1.append("Application lost focus initDone: ");
        v1.append(OneSignal.initDone);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        OneSignal.setInForeground(0);
        OneSignal.appEntryState = OneSignal$AppEntryAction.APP_CLOSE;
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        OneSignal.setLastSessionTime(v0, v1);
        LocationController.onFocusChange();
        if (OneSignal.initDone == 0) {
            boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("onAppLostFocus()");
            if (v0 != 0) {
                OneSignal.logger.error("Waiting for remote params. Moving onAppLostFocus() operation to a pending task queue.");
                OneSignal$9 v1 = new OneSignal$9();
                OneSignal.taskRemoteController.addTaskToQueue(v1);
            }
            return;
        }
        OneSignal.backgroundSyncLogic();
    }

    static void onAppStartFocusLogic() {
        OneSignal.refreshNotificationPermissionState();
    }

    static void onRemoteParamSet() {
        boolean v0 = OneSignal.reassignDelayedInitParams();
        if (v0 == 0) {
            if (OneSignal.inForeground != 0) {
                OneSignal.onAppFocusLogic();
            }
        }
    }

    public static void onesignalLog(com.onesignal.OneSignal$LOG_LEVEL p0, String p1) {
        OneSignal.Log(p0, p1);
    }

    static void openDestinationActivity(android.app.Activity p0, org.json.JSONArray p1) {
        try {
            JSONObject p1 = p1.getJSONObject(0);
            GenerateNotificationOpenIntent p1 = GenerateNotificationOpenIntentFromPushPayload.INSTANCE.create(p0, p1);
            Intent p1 = p1.getIntentVisible();
            if (p1 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("SDK running startActivity with Intent: ");
                v1.append(p1);
                String v1 = v1.toString();
                OneSignal.logger.info(v1);
                p0.startActivity(p1);
            } else {
                OneSignal.logger.info("SDK not showing an Activity automatically due to it's settings.");
            }
            catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static void pauseInAppMessages(boolean p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("Waiting initWithContext. Moving pauseInAppMessages() operation to a pending task queue.");
            OneSignal$34 v1 = new OneSignal$34(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        v0.setInAppMessagingEnabled((p0 ^ 1));
    }

    public static void postNotification(String p0, com.onesignal.OneSignal$PostNotificationResponseHandler p1) {
        try {
            JSONObject v0 = new JSONObject(p0);
            OneSignal.postNotification(v0, p1);
        }
        catch (JSONException e) {
            StringBuilder v0 = new StringBuilder();
            v0.append("Invalid postNotification JSON format: ");
            v0.append(p0);
            String p0 = v0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p0);
        }
    }

    public static void postNotification(org.json.JSONObject p0, com.onesignal.OneSignal$PostNotificationResponseHandler p1) {
        boolean v1 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("postNotification()");
        if (v1 != 0) {
            return;
        }
        try {
            boolean v1 = p0.has("app_id");
            if (v1 == 0) {
                String v1 = OneSignal.getSavedAppId();
                p0.put("app_id", v1);
            }
            boolean v0 = p0.has("app_id");
            if (v0 == 0) {
                if (p1 != 0) {
                    JSONObject p0 = new JSONObject();
                    JSONObject p0 = p0.put("error", "Missing app_id");
                    p1.onFailure(p0);
                }
                return;
            }
            OneSignal$21 v1 = new OneSignal$21(p1);
            OneSignalRestClient.post("notifications/", p0, v1);
        }
        catch (JSONException e) {
            OneSignal.logger.error("HTTP create notification json exception!", e);
            if (p1 != 0) {
                try {
                    JSONObject p0 = new JSONObject("{'error': 'HTTP create notification json exception!'}");
                    p1.onFailure(p0);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void promptForPushNotifications() {
        OneSignal.promptForPushNotifications(0);
    }

    public static void promptForPushNotifications(boolean p0) {
        OneSignal.promptForPushNotifications(p0, 0);
    }

    public static void promptForPushNotifications(boolean p0, com.onesignal.OneSignal$PromptForPushNotificationPermissionResponseHandler p1) {
        NotificationPermissionController.INSTANCE.prompt(p0, p1);
    }

    public static void promptLocation() {
        OneSignal.promptLocation(0, 0);
    }

    static void promptLocation(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0, boolean p1) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("promptLocation()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving promptLocation() operation to a pending queue.");
            OneSignal$29 v1 = new OneSignal$29(p0, p1);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        OneSignal$30 v0 = new OneSignal$30(p0);
        LocationController.getLocation(OneSignal.appContext, 1, p1, v0);
    }

    public static void provideUserConsent(boolean p0) {
        boolean v0 = OneSignal.userProvidedPrivacyConsent();
        OneSignal.remoteParamController.saveUserConsentStatus(p0);
        if (v0 == 0) {
            if (p0 != 0) {
                if (OneSignal.delayedInitParams != 0) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, "Privacy consent provided, reassigning all delayed init params and attempting init again...");
                    OneSignal.reassignDelayedInitParams();
                }
            }
        }
    }

    private static boolean pushStatusRuntimeError(int p0) {
        if (p0 < -6) {
        } else {
        }
        return 0;
    }

    private static boolean reassignDelayedInitParams() {
        if (OneSignal.initDone != 0) {
            return 0;
        }
        if (OneSignal.delayedInitParams == 0) {
            String v0 = OneSignal.getSavedAppId();
            OneSignal.logger.error("Trying to continue OneSignal with null delayed params");
        } else {
            String v0 = v0.getAppId();
            Context v2 = OneSignal.delayedInitParams.getContext();
        }
        StringBuilder v4 = new StringBuilder();
        v4.append("reassignDelayedInitParams with appContext: ");
        v4.append(OneSignal.appContext);
        String v4 = v4.toString();
        OneSignal.logger.debug(v4);
        OneSignal.delayedInitParams = 0;
        OneSignal.setAppId(v0);
        if (OneSignal.initDone == 0) {
            if (v2 == 0) {
                OneSignal.logger.error("Trying to continue OneSignal with null delayed params context");
                return 0;
            }
            OneSignal.initWithContext("Trying to continue OneSignal with null delayed params context");
        }
        return 1;
    }

    static void refreshNotificationPermissionState() {
        OSPermissionState v0 = OneSignal.getCurrentPermissionState(OneSignal.appContext);
        v0.refreshAsTo();
    }

    private static void registerForPushToken() {
        PushRegistrator v0 = OneSignal.getPushRegistrator();
        OneSignal$6 v3 = new OneSignal$6();
        v0.registerForPush(OneSignal.appContext, OneSignal.googleProjectNumber, v3);
    }

    private static void registerUser() {
        StringBuilder v1 = new StringBuilder();
        v1.append("registerUser:registerForPushFired:");
        v1.append(OneSignal.registerForPushFired);
        v1.append(", locationFired: ");
        v1.append(OneSignal.locationFired);
        v1.append(", remoteParams: ");
        OneSignalRemoteParams$Params v2 = OneSignal.getRemoteParams();
        v1.append(v2);
        v1.append(", appId: ");
        v1.append(OneSignal.appId);
        String v1 = v1.toString();
        OneSignal.logger.debug(v1);
        if (OneSignal.registerForPushFired != 0) {
            if (OneSignal.locationFired != 0) {
                OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
                if (v0 != 0) {
                    if (OneSignal.appId == 0) {
                    } else {
                        OneSignal$10 v1 = new OneSignal$10();
                        Thread v0 = new Thread(v1, "OS_REG_USER");
                        v0.start();
                        return;
                    }
                }
            }
        }
        OneSignal.logger.debug("registerUser not possible");
    }

    private static void registerUserTask() {
        String v0 = OneSignal.appContext.getPackageName();
        PackageManager v1 = OneSignal.appContext.getPackageManager();
        JSONObject v2 = new JSONObject();
        String v4 = OneSignal.getSavedAppId();
        v2.put("app_id", v4);
        v2.put("device_os", Build$VERSION.RELEASE);
        int v4 = OneSignal.getTimeZoneOffset();
        v2.put("timezone", v4);
        String v4 = OneSignal.getTimeZoneId();
        v2.put("timezone_id", v4);
        String v3 = OneSignal.languageContext.getLanguage();
        v2.put("language", v3);
        v2.put("sdk", "040803");
        v2.put("sdk_type", OneSignal.sdkType);
        v2.put("android_package", v0);
        v2.put("device_model", Build.MODEL);
        try {
            PackageInfo v0 = v1.getPackageInfo(v0, 0);
            v2.put("game_version", v0.versionCode);
        }
        catch (PackageManager$NameNotFoundException e) {
            Integer v0 = OneSignal.osUtils.getNetType();
            v2.put("net_type", v0);
            String v0 = OneSignal.osUtils.getCarrierName();
            v2.put("carrier", v0);
            boolean v1 = RootToolsInternalMethods.isRooted();
            v2.put("rooted", v1);
            OneSignalStateSynchronizer.updateDeviceInfo(v2, 0);
            JSONObject v0 = new JSONObject();
            v0.put("identifier", OneSignal.lastRegistrationId);
            v0.put("subscribableStatus", OneSignal.subscribableStatus);
            boolean v2 = OneSignal.areNotificationsEnabledForSubscribedState();
            v0.put("androidPermission", v2);
            int v1 = OneSignal.osUtils.getDeviceType();
            v0.put("device_type", v1);
            OneSignalStateSynchronizer.updatePushState(v0);
            boolean v0 = OneSignal.isLocationShared();
            if (v0 != 0) {
                if (OneSignal.lastLocationPoint != 0) {
                    OneSignalStateSynchronizer.updateLocation(OneSignal.lastLocationPoint);
                }
            }
            OneSignal.logger.debug("registerUserTask calling readyToUpdate");
            OneSignalStateSynchronizer.readyToUpdate(1);
            OneSignal.waitingToPostStateSync = 0;
        }
    }

    public static void removeEmailSubscriptionObserver(com.onesignal.OSEmailSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not modify email subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getEmailSubscriptionStateChangesObserver();
        v0.removeObserver(OneSignal.logger);
    }

    static void removeEntryStateListener(com.onesignal.OneSignal$EntryStateListener p0) {
        OneSignal.entryStateListeners.remove(p0);
    }

    public static void removeExternalUserId() {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("removeExternalUserId()");
        if (v0 != 0) {
            return;
        }
        OneSignal.removeExternalUserId(0);
    }

    public static void removeExternalUserId(com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p0) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("removeExternalUserId()");
        if (v0 != 0) {
            return;
        }
        OneSignal.setExternalUserId("", p0);
    }

    public static void removeGroupedNotifications(String p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("removeGroupedNotifications()");
        if (v0 == 0) {
            if (OneSignal.notificationDataController == 0) {
            } else {
                boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("removeGroupedNotifications()");
                if (v0 != 0) {
                    return;
                }
                WeakReference v1 = new WeakReference(OneSignal.appContext);
                OneSignal.notificationDataController.removeGroupedNotifications(p0, v1);
                return;
            }
        }
        OneSignal.logger.error("Waiting for remote params. Moving removeGroupedNotifications() operation to a pending queue.");
        OneSignal$33 v1 = new OneSignal$33(p0);
        OneSignal.taskRemoteController.addTaskToQueue(v1);
    }

    public static void removeNotification(int p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("removeNotification()");
        if (v0 == 0) {
            if (OneSignal.notificationDataController == 0) {
            } else {
                boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("removeNotification()");
                if (v0 != 0) {
                    return;
                }
                WeakReference v1 = new WeakReference(OneSignal.appContext);
                OneSignal.notificationDataController.removeNotification(p0, v1);
                return;
            }
        }
        OneSignal.logger.error("Waiting for remote params. Moving removeNotification() operation to a pending queue.");
        OneSignal$32 v1 = new OneSignal$32(p0);
        OneSignal.taskRemoteController.addTaskToQueue(v1);
    }

    public static void removePermissionObserver(com.onesignal.OSPermissionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not modify permission observer");
            return;
        }
        OSObservable v0 = OneSignal.getPermissionStateChangesObserver();
        v0.removeObserver(OneSignal.logger);
    }

    public static void removeSMSSubscriptionObserver(com.onesignal.OSSMSSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not modify sms subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getSMSSubscriptionStateChangesObserver();
        v0.removeObserver(OneSignal.logger);
    }

    public static void removeSubscriptionObserver(com.onesignal.OSSubscriptionObserver p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("OneSignal.initWithContext has not been called. Could not modify subscription observer");
            return;
        }
        OSObservable v0 = OneSignal.getSubscriptionStateChangesObserver();
        v0.removeObserver(OneSignal.logger);
    }

    public static void removeTriggerForKey(String p0) {
        ArrayList v0 = new ArrayList();
        v0.add(p0);
        OSInAppMessageController p0 = OneSignal.getInAppMessageController();
        p0.removeTriggersForKeys(v0);
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    public static void removeTriggersForKeys(java.util.Collection p0) {
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        v0.removeTriggersForKeys(p0);
    }

    public static boolean requiresUserPrivacyConsent() {
        if (OneSignal.appContext != 0) {
            boolean v0 = OneSignal.isUserPrivacyConsentRequired();
            if (v0 != 0) {
                boolean v0 = OneSignal.userProvidedPrivacyConsent();
                if (v0 == 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    private static void runGetTags() {
        String v0 = OneSignal.getUserId();
        if (v0 == 0) {
            OneSignal.logger.warning("getTags called under a null user!");
            return;
        }
        OneSignal.internalFireGetTagsCallbacks();
    }

    private static void runNotificationOpenedCallback(org.json.JSONArray p0) {
        if (OneSignal.notificationOpenedHandler == 0) {
            OneSignal.unprocessedOpenedNotifs.add(p0);
            return;
        }
        OSNotificationOpenedResult p0 = OneSignal.generateNotificationOpenedResult(p0);
        OneSignal.addEntryStateListener(p0, OneSignal.appEntryState);
        OneSignal.fireNotificationOpenedHandler(p0);
    }

    private static void saveAppId(String p0) {
        if (OneSignal.appContext == 0) {
            return;
        }
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "GT_APP_ID", p0);
    }

    static void saveEmailId(String p0) {
        OneSignal.emailId = p0;
        if (OneSignal.appContext == 0) {
            return;
        }
        boolean v0 = "".equals(OneSignal.emailId);
        if (v0 != 0) {
        } else {
        }
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "OS_EMAIL_ID", OneSignal.emailId);
    }

    static void saveSMSId(String p0) {
        OneSignal.smsId = p0;
        if (OneSignal.appContext == 0) {
            return;
        }
        boolean v0 = "".equals(OneSignal.smsId);
        if (v0 != 0) {
        } else {
        }
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_SMS_ID", OneSignal.smsId);
    }

    static void saveUserId(String p0) {
        OneSignal.userId = p0;
        if (OneSignal.appContext == 0) {
            return;
        }
        OneSignalPrefs.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "GT_PLAYER_ID", OneSignal.userId);
    }

    private static boolean scheduleSyncService() {
        boolean v0 = OneSignalStateSynchronizer.persist();
        StringBuilder v2 = new StringBuilder();
        v2.append("OneSignal scheduleSyncService unsyncedChanges: ");
        v2.append(v0);
        String v2 = v2.toString();
        OneSignal.logger.debug(v2);
        if (v0 != 0) {
            OSSyncService v1 = OSSyncService.getInstance();
            v1.scheduleSyncTask(OneSignal.appContext);
        }
        boolean v1 = LocationController.scheduleUpdate(OneSignal.appContext);
        StringBuilder v3 = new StringBuilder();
        v3.append("OneSignal scheduleSyncService locationScheduled: ");
        v3.append(v1);
        String v3 = v3.toString();
        OneSignal.logger.debug(v3);
        if (v1 == 0) {
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/OSInAppMessageOutcome;>;)V
    static void sendClickActionOutcomes(java.util.List p0) {
        if (OneSignal.outcomeEventsController != 0) {
            if (OneSignal.appId == 0) {
            } else {
                OneSignal.outcomeEventsController.sendClickActionOutcomes(p0);
                return;
            }
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Make sure OneSignal.init is called first");
    }

    public static void sendOutcome(String p0) {
        OneSignal.sendOutcome(p0, 0);
    }

    public static void sendOutcome(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
        boolean v0 = OneSignal.isValidOutcomeEntry(p0);
        if (v0 == 0) {
            OneSignal.logger.error("Make sure OneSignal initWithContext and setAppId is called first");
            return;
        }
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("sendOutcome()");
        if (v0 == 0) {
            if (OneSignal.outcomeEventsController == 0) {
            } else {
                boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("sendOutcome()");
                if (v0 != 0) {
                    return;
                }
                OneSignal.outcomeEventsController.sendOutcomeEvent(OneSignal.logger, "Make sure OneSignal initWithContext and setAppId is called first");
                return;
            }
        }
        OneSignal.logger.error("Waiting for remote params. Moving sendOutcome() operation to a pending queue.");
        OneSignal$35 v1 = new OneSignal$35(OneSignal.logger, "Make sure OneSignal initWithContext and setAppId is called first");
        OneSignal.taskRemoteController.addTaskToQueue(v1);
    }

    public static void sendOutcomeWithValue(String p0, float p1) {
        OneSignal.sendOutcomeWithValue(p0, p1, 0);
    }

    public static void sendOutcomeWithValue(String p0, float p1, com.onesignal.OneSignal$OutcomeCallback p2) {
        boolean v0 = OneSignal.isValidOutcomeEntry(p0);
        if (v0 != 0) {
            boolean v0 = OneSignal.isValidOutcomeValue(p1);
            if (v0 == 0) {
            } else {
                boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("sendOutcomeWithValue()");
                if (v0 == 0) {
                    if (OneSignal.outcomeEventsController == 0) {
                    } else {
                        OneSignal.outcomeEventsController.sendOutcomeEventWithValue(p0, p1, p2);
                        return;
                    }
                }
                OneSignal.logger.error("Waiting for remote params. Moving sendOutcomeWithValue() operation to a pending queue.");
                OneSignal$37 v1 = new OneSignal$37(p0, p1, p2);
                OneSignal.taskRemoteController.addTaskToQueue(v1);
            }
        }
    }

    static void sendPurchases(org.json.JSONArray p0, boolean p1, com.onesignal.OneSignalRestClient$ResponseHandler p2) {
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("sendPurchases()");
        if (v0 != 0) {
            return;
        }
        String v0 = OneSignal.getUserId();
        if (v0 == 0) {
            OneSignal$IAPUpdateJob v0 = new OneSignal$IAPUpdateJob(p0);
            OneSignal.iapUpdateJob = v0;
            v0.newAsExisting = p1;
            v0.restResponseHandler = p2;
            return;
        }
        try {
            JSONObject v0 = new JSONObject();
            String v2 = OneSignal.getSavedAppId();
            v0.put("app_id", v2);
            if (p1 != 0) {
                v0.put("existing", 1);
            }
            v0.put("purchases", p0);
            OneSignalStateSynchronizer.sendPurchases(v0, p2);
        }
        catch (Throwable e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Failed to generate JSON for sendPurchases.", e);
        }
    }

    public static void sendTag(String p0, String p1) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("sendTag()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving sendTag() operation to a pending task queue.");
            OneSignal$18 v1 = new OneSignal$18(p0, p1);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        try {
            JSONObject v0 = new JSONObject();
            JSONObject p0 = v0.put(p0, p1);
            OneSignal.sendTags(p0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void sendTags(String p0) {
        try {
            JSONObject v0 = new JSONObject(p0);
            OneSignal.sendTags(v0);
        }
        catch (JSONException e) {
            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Generating JSONObject for sendTags failed!", e);
        }
    }

    public static void sendTags(org.json.JSONObject p0) {
        OneSignal.sendTags(p0, 0);
    }

    public static void sendTags(org.json.JSONObject p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("sendTags()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving sendTags() operation to a pending task queue.");
            OneSignal$19 v1 = new OneSignal$19(p0, p1);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        OneSignal$20 v0 = new OneSignal$20(p0, p1);
        boolean p0 = OneSignal.taskRemoteController.shouldRunTaskThroughQueue();
        if (p0 != 0) {
            OneSignal.logger.debug("Sending sendTags() operation to pending task queue.");
            OneSignal.taskRemoteController.addTaskToQueue(v0);
            return;
        }
        v0.run();
    }

    public static void sendUniqueOutcome(String p0) {
        OneSignal.sendUniqueOutcome(p0, 0);
    }

    public static void sendUniqueOutcome(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
        boolean v0 = OneSignal.isValidOutcomeEntry(p0);
        if (v0 == 0) {
            return;
        }
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("sendUniqueOutcome()");
        if (v0 == 0) {
            if (OneSignal.outcomeEventsController == 0) {
            } else {
                boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("sendUniqueOutcome()");
                if (v0 != 0) {
                    return;
                }
                OneSignal.outcomeEventsController.sendUniqueOutcomeEvent(p0, p1);
                return;
            }
        }
        OneSignal.logger.error("Waiting for remote params. Moving sendUniqueOutcome() operation to a pending queue.");
        OneSignal$36 v1 = new OneSignal$36(p0, p1);
        OneSignal.taskRemoteController.addTaskToQueue(v1);
    }

    public static void setAppId(String p0) {
        if (p0 != 0) {
            boolean v1 = p0.isEmpty();
            if (v1 != 0) {
            } else {
                boolean v1 = p0.equals(OneSignal.appId);
                if (v1 == 0) {
                    OneSignal.initDone = 0;
                    StringBuilder v2 = new StringBuilder();
                    v2.append("setAppId called with id: ");
                    v2.append(p0);
                    v2.append(" changing id from: ");
                    v2.append(OneSignal.appId);
                    String v0 = v2.toString();
                    OneSignal.logger.verbose(v0);
                }
                OneSignal.appId = p0;
                if (OneSignal.appContext == 0) {
                    OneSignal.logger.warning("appId set, but please call initWithContext(appContext) with Application context to complete OneSignal init!");
                    return;
                }
                if (OneSignal.appActivity != 0) {
                    Object p0 = OneSignal.appActivity.get();
                    if (p0 != 0) {
                        Object p0 = OneSignal.appActivity.get();
                        OneSignal.init(((Context) p0));
                    } else {
                        OneSignal.init(OneSignal.appContext);
                    }
                    return;
                    StringBuilder v2 = new StringBuilder();
                    v2.append("appId set, but please call initWithContext(appContext) with Application context to complete OneSignal init!");
                    v2.append(OneSignal.appContext);
                    v2.append(", ignoring!");
                    String p0 = v2.toString();
                    OneSignal.logger.warning(p0);
                }
            }
        }
    }

    public static void setEmail(String p0) {
        OneSignal.setEmail(p0, 0, 0);
    }

    public static void setEmail(String p0, com.onesignal.OneSignal$EmailUpdateHandler p1) {
        OneSignal.setEmail(p0, 0, p1);
    }

    public static void setEmail(String p0, String p1) {
        OneSignal.setEmail(p0, p1, 0);
    }

    public static void setEmail(String p0, String p1, com.onesignal.OneSignal$EmailUpdateHandler p2) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setEmail()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setEmail() operation to a pending task queue.");
            OneSignal$13 v1 = new OneSignal$13(p0, p1, p2);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        boolean v0 = OSUtils.isValidEmail(p0);
        if (v0 == 0) {
            if (p2 != 0) {
                OneSignal$EmailUpdateError p1 = new OneSignal$EmailUpdateError(OneSignal$EmailErrorType.VALIDATION, "Email is invalid");
                p2.onFailure(p1);
            }
            OneSignal.logger.error("Email is invalid");
            return;
        }
        OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
        if (v0.useEmailAuth != 0) {
            if (OneSignal.logger != 0) {
                int v0 = OneSignal.logger.length();
                if (v0 == 0) {
                    if (p2 != 0) {
                        OneSignal$EmailUpdateError p1 = new OneSignal$EmailUpdateError(OneSignal$EmailErrorType.REQUIRES_EMAIL_AUTH, "Email authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                        p2.onFailure(p1);
                    }
                    OneSignal.logger.error("Email authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                    return;
                }
                OneSignal.emailUpdateHandler = p2;
                String p0 = "Email authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.".trim();
                if (OneSignal.logger != 0) {
                    String p1 = OneSignal.logger.toLowerCase();
                }
                OSEmailSubscriptionState p2 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
                p2.setEmailAddress(p0);
                String p0 = p0.toLowerCase();
                OneSignalStateSynchronizer.setEmail(p0, p1);
            }
        }
    }

    public static void setExternalUserId(String p0) {
        OneSignal.setExternalUserId(p0, 0, 0);
    }

    public static void setExternalUserId(String p0, com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p1) {
        OneSignal.setExternalUserId(p0, 0, p1);
    }

    public static void setExternalUserId(String p0, String p1) {
        OneSignal.setExternalUserId(p0, p1, 0);
    }

    public static void setExternalUserId(String p0, String p1, com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p2) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setExternalUserId()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setExternalUserId() operation to a pending task queue.");
            OneSignal$17 v1 = new OneSignal$17(p0, p1, p2);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        if (p0 == 0) {
            OneSignal.logger.warning("External id can't be null, set an empty string to remove an external id");
            return;
        }
        boolean v0 = OneSignal.logger.isEmpty();
        if (v0 == 0) {
            OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
            if (v0 != 0) {
                OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
                if (v0.useUserIdAuth != 0) {
                    if ("External id can't be null, set an empty string to remove an external id" != 0) {
                        int v0 = "External id can't be null, set an empty string to remove an external id".length();
                        if (v0 == 0) {
                            if (p2 != 0) {
                                OneSignal$ExternalIdError p1 = new OneSignal$ExternalIdError(OneSignal$ExternalIdErrorType.REQUIRES_EXTERNAL_ID_AUTH, "External Id authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                                p2.onFailure(p1);
                            }
                            OneSignal.logger.error("External Id authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                            return;
                        }
                        if (OneSignal.logger != 0) {
                            String p1 = OneSignal.logger.toLowerCase();
                        }
                        try {
                            OneSignalStateSynchronizer.setExternalUserId("External Id authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.", p1, p2);
                        }
                        catch (JSONException e) {
                            boolean p0 = "External Id authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.".equals("");
                            if (p0 != 0) {
                            } else {
                            }
                            StringBuilder v0 = new StringBuilder();
                            v0.append("Attempted to ");
                            v0.append("set");
                            v0.append(" external ID but encountered a JSON exception");
                            String p0 = v0.toString();
                            OneSignal.logger.error(p0);
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public static void setInAppMessageClickHandler(com.onesignal.OneSignal$OSInAppMessageClickHandler p0) {
        OneSignal.inAppMessageClickHandler = p0;
    }

    public static void setInAppMessageLifecycleHandler(com.onesignal.OSInAppMessageLifecycleHandler p0) {
        if (OneSignal.appContext == 0) {
            OneSignal.logger.error("Waiting initWithContext. Moving setInAppMessageLifecycleHandler() operation to a pending task queue.");
            OneSignal$4 v1 = new OneSignal$4(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        OSInAppMessageController v0 = OneSignal.getInAppMessageController();
        v0.setInAppMessageLifecycleHandler(p0);
    }

    static void setInForeground(boolean p0) {
        OneSignal.inForeground = p0;
    }

    public static void setLanguage(String p0) {
        OneSignal.setLanguage(p0, 0);
    }

    public static void setLanguage(String p0, com.onesignal.OneSignal$OSSetLanguageCompletionHandler p1) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setLanguage()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setLanguage() operation to a pending task queue.");
            OneSignal$15 v1 = new OneSignal$15(p0, p1);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        if (p1 != 0) {
            OneSignal$16 v0 = new OneSignal$16(p1);
        } else {
        }
        boolean p1 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (p1 != 0) {
            return;
        }
        LanguageProviderAppDefined p1 = new LanguageProviderAppDefined(OneSignal.preferences);
        p1.setLanguage(p0);
        OneSignal.languageContext.setStrategy(p1);
        try {
            JSONObject p0 = new JSONObject();
            String v1 = OneSignal.languageContext.getLanguage();
            p0.put("language", v1);
            OneSignalStateSynchronizer.updateDeviceInfo(p0, 0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    static void setLastSessionTime(long p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Last session time set to: ");
        v1.append(p0, p1);
        String v1 = v1.toString();
        OneSignal.logger.debug(v1);
        OneSignalPrefs.saveLong(OneSignalPrefs.PREFS_ONESIGNAL, "OS_LAST_SESSION_TIME", p0, p1);
    }

    public static void setLocationShared(boolean p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setLocationShared()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setLocationShared() operation to a pending task queue.");
            OneSignal$28 v1 = new OneSignal$28(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        boolean v0 = v0.hasLocationKey();
        if (v0 != 0) {
            return;
        }
        OneSignal.startLocationShared(p0);
    }

    public static void setLogLevel(int p0, int p1) {
        OneSignal$LOG_LEVEL p0 = OneSignal.getLogLevel(p0);
        OneSignal$LOG_LEVEL p1 = OneSignal.getLogLevel(p1);
        OneSignal.setLogLevel(p0, p1);
    }

    public static void setLogLevel(com.onesignal.OneSignal$LOG_LEVEL p0, com.onesignal.OneSignal$LOG_LEVEL p1) {
        OneSignal.logCatLevel = p0;
        OneSignal.visualLogLevel = p1;
    }

    public static void setNotificationOpenedHandler(com.onesignal.OneSignal$OSNotificationOpenedHandler p0) {
        OneSignal.notificationOpenedHandler = p0;
        if (OneSignal.initDone != 0) {
            if (p0 != 0) {
                OneSignal.fireCallbackForOpenedNotifications();
            }
        }
    }

    public static void setNotificationWillShowInForegroundHandler(com.onesignal.OneSignal$OSNotificationWillShowInForegroundHandler p0) {
        OneSignal.notificationWillShowInForegroundHandler = p0;
    }

    static void setRemoteNotificationReceivedHandler(com.onesignal.OneSignal$OSRemoteNotificationReceivedHandler p0) {
        if (OneSignal.remoteNotificationReceivedHandler == 0) {
            OneSignal.remoteNotificationReceivedHandler = p0;
        }
    }

    public static void setRequiresUserPrivacyConsent(boolean p0) {
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        boolean v0 = v0.hasPrivacyConsentKey();
        if (v0 != 0) {
            OneSignal.logger.warning("setRequiresUserPrivacyConsent already called by remote params!, ignoring user set");
            return;
        }
        boolean v0 = OneSignal.requiresUserPrivacyConsent();
        if (v0 != 0) {
            if (OneSignal.logger == 0) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Cannot change requiresUserPrivacyConsent() from TRUE to FALSE");
                return;
            }
        }
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        v0.savePrivacyConsentRequired(OneSignal$LOG_LEVEL.ERROR);
    }

    public static void setSMSNumber(String p0) {
        OneSignal.setSMSNumber(p0, 0, 0);
    }

    public static void setSMSNumber(String p0, com.onesignal.OneSignal$OSSMSUpdateHandler p1) {
        OneSignal.setSMSNumber(p0, 0, p1);
    }

    public static void setSMSNumber(String p0, String p1) {
        OneSignal.setSMSNumber(p0, p1, 0);
    }

    public static void setSMSNumber(String p0, String p1, com.onesignal.OneSignal$OSSMSUpdateHandler p2) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("setSMSNumber()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving setSMSNumber() operation to a pending task queue.");
            OneSignal$11 v1 = new OneSignal$11(p0, p1, p2);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName(v1);
        if (v0 != 0) {
            return;
        }
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            if (p2 != 0) {
                OneSignal$OSSMSUpdateError p1 = new OneSignal$OSSMSUpdateError(OneSignal$SMSErrorType.VALIDATION, "SMS number is invalid");
                p2.onFailure(p1);
            }
            OneSignal.logger.error("SMS number is invalid");
            return;
        }
        OneSignalRemoteParams$Params v0 = OneSignal.getRemoteParams();
        if (v0.useSMSAuth != 0) {
            if (OneSignal.logger != 0) {
                int v0 = OneSignal.logger.length();
                if (v0 == 0) {
                    if (p2 != 0) {
                        OneSignal$OSSMSUpdateError p1 = new OneSignal$OSSMSUpdateError(OneSignal$SMSErrorType.REQUIRES_SMS_AUTH, "SMS authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                        p2.onFailure(p1);
                    }
                    OneSignal.logger.error("SMS authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                    return;
                }
                OneSignal.smsUpdateHandler = p2;
                OSSMSSubscriptionState p2 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
                p2.setSMSNumber("SMS authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.");
                OneSignalStateSynchronizer.setSMSNumber("SMS authentication (auth token) is set to REQUIRED for this application. Please provide an auth token from your backend server or change the setting in the OneSignal dashboard.", OneSignal.logger);
            }
        }
    }

    static void setSessionManager(com.onesignal.OSSessionManager p0) {
        OneSignal.sessionManager = p0;
    }

    static void setSharedPreferences(com.onesignal.OSSharedPreferences p0) {
        OneSignal.preferences = p0;
    }

    static void setTime(com.onesignal.OSTime p0) {
        OneSignal.time = p0;
    }

    static void setTrackerFactory(com.onesignal.influence.data.OSTrackerFactory p0) {
        OneSignal.trackerFactory = p0;
    }

    private static void setupContextListeners(boolean p0) {
        ActivityLifecycleListener.registerActivityLifecycleCallbacks(((Application) OneSignal.appContext));
        if (p0 != 0) {
            LanguageContext p0 = new LanguageContext(OneSignal.preferences);
            OneSignal.languageContext = p0;
            OneSignalPrefs.startDelayedWrite();
            OneSignalDbHelper p0 = OneSignal.getDBHelperInstance();
            OSNotificationDataController v0 = new OSNotificationDataController(p0, OneSignal.logger);
            OneSignal.notificationDataController = v0;
            v0.cleanOldCachedData();
            OSInAppMessageController v0 = OneSignal.getInAppMessageController();
            v0.cleanCachedInAppMessages();
            if (OneSignal.outcomeEventsFactory == 0) {
                OSOutcomeEventsFactory v0 = new OSOutcomeEventsFactory(OneSignal.logger, OneSignal.apiClient, p0, OneSignal.preferences);
                OneSignal.outcomeEventsFactory = v0;
            }
            OneSignal.sessionManager.initSessionFromCache();
            OSOutcomeEventsController p0 = OneSignal.getOutcomeEventsController();
            p0.cleanCachedUniqueOutcomes();
        }
    }

    private static void setupPrivacyConsent(android.content.Context p0) {
        try {
            PackageManager v0 = p0.getPackageManager();
            String p0 = p0.getPackageName();
            ApplicationInfo p0 = v0.getApplicationInfo(p0, 128);
            String p0 = p0.metaData.getString("com.onesignal.PrivacyConsent");
            if (p0 != 0) {
                boolean p0 = "ENABLE".equalsIgnoreCase(p0);
                OneSignal.setRequiresUserPrivacyConsent(p0);
            }
            catch (Throwable e) {
                e.printStackTrace();
            }
        }
    }

    static boolean shouldFireForegroundHandlers(com.onesignal.OSNotificationGenerationJob p0) {
        boolean v0 = OneSignal.isInForeground();
        if (v0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, "App is in background, show notification");
            return 0;
        }
        if (OneSignal.notificationWillShowInForegroundHandler == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, "No NotificationWillShowInForegroundHandler setup, show notification");
            return 0;
        }
        boolean p0 = OneSignal$LOG_LEVEL.INFO.isRestoring();
        if (p0 != 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, "Not firing notificationWillShowInForegroundHandler for restored notifications");
            return 0;
        }
        return 1;
    }

    private static boolean shouldInitDirectSessionFromNotificationOpen(android.app.Activity p0, org.json.JSONArray p1) {
        if (OneSignal.inForeground != 0) {
            return 0;
        }
        try {
            JSONObject p1 = p1.getJSONObject(0);
            OSNotificationOpenBehaviorFromPushPayload v0 = new OSNotificationOpenBehaviorFromPushPayload(p0, p1);
            boolean p0 = v0.getShouldOpenApp();
        }
        return p0;
        catch (JSONException e) {
            e.printStackTrace();
            return 1;
        }
    }

    static boolean shouldLogUserPrivacyConsentErrorMessageForMethodName(String p0) {
        boolean v0 = OneSignal.requiresUserPrivacyConsent();
        if (v0 != 0) {
            if (p0 != 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Method ");
                v1.append(p0);
                v1.append(" was called before the user provided privacy consent. Your application is set to require the user's privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.userProvidedPrivacyConsent()");
                String p0 = v1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.WARN, p0);
            }
            return 1;
        }
        return 0;
    }

    private static boolean shouldStartNewSession() {
        boolean v0 = OneSignal.isInForeground();
        if (v0 == 0) {
            return 0;
        }
        boolean v0 = OneSignal.isPastOnSessionTime();
        if (v0 == 0) {
            return 0;
        }
        return 1;
    }

    static void startLocationShared(boolean p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("OneSignal startLocationShared: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.logger.debug(v1);
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        v0.saveLocationShared(p0);
        if (p0 == 0) {
            OneSignal.logger.debug("OneSignal is shareLocation set false, clearing last location!");
            OneSignalStateSynchronizer.clearLocation();
        }
    }

    private static void startLocationUpdate() {
        OneSignal$5 v0 = new OneSignal$5();
        LocationController.getLocation(OneSignal.appContext, 0, 0, v0);
    }

    private static void startRegistrationOrOnSession() {
        if (OneSignal.waitingToPostStateSync != 0) {
            return;
        }
        OneSignal.waitingToPostStateSync = 1;
        if (OneSignal.inForeground != 0) {
            boolean v1 = OneSignalStateSynchronizer.getSyncAsNewSession();
            if (v1 != 0) {
                OneSignal.locationFired = 0;
            }
        }
        OneSignal.startLocationUpdate();
        OneSignal.registerForPushFired = 0;
        OneSignalRemoteParams$Params v1 = OneSignal.getRemoteParams();
        if (v1 != 0) {
            OneSignal.registerForPushToken();
        } else {
            String v2 = OneSignal.getUserId();
            OneSignal.makeAndroidParamsRequest(OneSignal.appId, v2, 1);
        }
    }

    public static void unsubscribeWhenNotificationsAreDisabled(boolean p0) {
        boolean v0 = OneSignal.taskRemoteController.shouldQueueTaskForInit("unsubscribeWhenNotificationsAreDisabled()");
        if (v0 != 0) {
            OneSignal.logger.error("Waiting for remote params. Moving unsubscribeWhenNotificationsAreDisabled() operation to a pending task queue.");
            OneSignal$3 v1 = new OneSignal$3(p0);
            OneSignal.taskRemoteController.addTaskToQueue(v1);
            return;
        }
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        boolean v0 = v0.hasUnsubscribeNotificationKey();
        if (v0 != 0) {
            OneSignal.logger.warning("unsubscribeWhenNotificationsAreDisabled already called by remote params!, ignoring user set");
            return;
        }
        OSRemoteParamController v0 = OneSignal.getRemoteParamController();
        v0.saveUnsubscribeWhenNotificationsAreDisabled(OneSignal.logger);
    }

    static void updateEmailIdDependents(String p0) {
        OneSignal.saveEmailId(p0);
        OSEmailSubscriptionState v0 = OneSignal.getCurrentEmailSubscriptionState(OneSignal.appContext);
        v0.setEmailUserId(p0);
        try {
            JSONObject v0 = new JSONObject();
            JSONObject p0 = v0.put("parent_player_id", p0);
            OneSignalStateSynchronizer.updatePushState(p0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    static void updateSMSIdDependents(String p0) {
        OneSignal.saveSMSId(p0);
        OSSMSSubscriptionState v0 = OneSignal.getCurrentSMSSubscriptionState(OneSignal.appContext);
        v0.setSMSUserId(p0);
    }

    static void updateUserIdDependents(String p0) {
        OneSignal.saveUserId(p0);
        OneSignal.internalFireGetTagsCallbacks();
        OSSubscriptionState v0 = OneSignal.getCurrentSubscriptionState(OneSignal.appContext);
        v0.setUserId(p0);
        if (OneSignal.iapUpdateJob != 0) {
            OneSignal.sendPurchases(OneSignal.iapUpdateJob.toReport, OneSignal.iapUpdateJob.newAsExisting, OneSignal.iapUpdateJob.restResponseHandler);
            OneSignal.iapUpdateJob = 0;
        }
        OneSignalStateSynchronizer.refreshSecondaryChannelState();
    }

    public static boolean userProvidedPrivacyConsent() {
        boolean v0 = OneSignal.remoteParamController.getSavedUserConsentStatus();
        return v0;
    }

    // === Inner / Anonymous Class: OneSignal$1 ===
    // Source file: SourceFile
    class OneSignal$1 implements com.onesignal.OSSessionManager$SessionListener {
        OneSignal$1() {
            super();
        }

        // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        public void onSessionEnding(java.util.List p0) {
            OSOutcomeEventsController v0 = OneSignal.access$000();
            if (v0 == 0) {
                OneSignal.Log(OneSignal$LOG_LEVEL.WARN, "OneSignal onSessionEnding called before init!");
            }
            OSOutcomeEventsController v0 = OneSignal.access$000();
            if (v0 != 0) {
                OSOutcomeEventsController v0 = OneSignal.access$000();
                v0.cleanOutcomes();
            }
            FocusTimeController v0 = OneSignal.getFocusTimeController();
            v0.onSessionEnded(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$10 ===
    // Source file: SourceFile
    class OneSignal$10 implements Runnable {
        OneSignal$10() {
            super();
        }

        public void run() {
            try {
                OneSignal.access$1500();
            }
            catch (JSONException e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "FATAL Error registering device!", e);
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$11 ===
    // Source file: SourceFile
    class OneSignal$11 implements Runnable {
        final com.onesignal.OneSignal$OSSMSUpdateHandler val$callback;
        final String val$smsAuthHash;
        final String val$smsNumber;

        OneSignal$11(String p0, String p1, com.onesignal.OneSignal$OSSMSUpdateHandler p2) {
            this.val$smsNumber = p0;
            this.val$smsAuthHash = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setSMSNumber() operation from a pending task queue.");
            OneSignal.setSMSNumber(this.val$smsNumber, this.val$smsAuthHash, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$12 ===
    // Source file: SourceFile
    class OneSignal$12 implements Runnable {
        final com.onesignal.OneSignal$OSSMSUpdateHandler val$callback;

        OneSignal$12(com.onesignal.OneSignal$OSSMSUpdateHandler p0) {
            this.val$callback = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running  logoutSMSNumber() operation from pending task queue.");
            OneSignal.logoutSMSNumber(this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$13 ===
    // Source file: SourceFile
    class OneSignal$13 implements Runnable {
        final com.onesignal.OneSignal$EmailUpdateHandler val$callback;
        final String val$email;
        final String val$emailAuthHash;

        OneSignal$13(String p0, String p1, com.onesignal.OneSignal$EmailUpdateHandler p2) {
            this.val$email = p0;
            this.val$emailAuthHash = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setEmail() operation from a pending task queue.");
            OneSignal.setEmail(this.val$email, this.val$emailAuthHash, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$14 ===
    // Source file: SourceFile
    class OneSignal$14 implements Runnable {
        final com.onesignal.OneSignal$EmailUpdateHandler val$callback;

        OneSignal$14(com.onesignal.OneSignal$EmailUpdateHandler p0) {
            this.val$callback = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running  logoutEmail() operation from pending task queue.");
            OneSignal.logoutEmail(this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$15 ===
    // Source file: SourceFile
    class OneSignal$15 implements Runnable {
        final com.onesignal.OneSignal$OSSetLanguageCompletionHandler val$completionCallback;
        final String val$language;

        OneSignal$15(String p0, com.onesignal.OneSignal$OSSetLanguageCompletionHandler p1) {
            this.val$language = p0;
            this.val$completionCallback = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setLanguage() operation from pending task queue.");
            OneSignal.setLanguage(this.val$language, this.val$completionCallback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$16 ===
    // Source file: SourceFile
    class OneSignal$16 implements com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoCompletionHandler {
        final com.onesignal.OneSignal$OSSetLanguageCompletionHandler val$completionCallback;

        OneSignal$16(com.onesignal.OneSignal$OSSetLanguageCompletionHandler p0) {
            this.val$completionCallback = p0;
            super();
        }

        public void onFailure(com.onesignal.OneSignalStateSynchronizer$OSDeviceInfoError p0) {
            OneSignal$OSLanguageError v0 = new OneSignal$OSLanguageError(p0.errorCode, p0.message);
            this.val$completionCallback.onFailure(v0);
        }

        public void onSuccess(String p0) {
            this.val$completionCallback.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$17 ===
    // Source file: SourceFile
    class OneSignal$17 implements Runnable {
        final com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler val$completionCallback;
        final String val$externalId;
        final String val$externalIdAuthHash;

        OneSignal$17(String p0, String p1, com.onesignal.OneSignal$OSExternalUserIdUpdateCompletionHandler p2) {
            this.val$externalId = p0;
            this.val$externalIdAuthHash = p1;
            this.val$completionCallback = p2;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setExternalUserId() operation from pending task queue.");
            OneSignal.setExternalUserId(this.val$externalId, this.val$externalIdAuthHash, this.val$completionCallback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$18 ===
    // Source file: SourceFile
    class OneSignal$18 implements Runnable {
        final String val$key;
        final String val$value;

        OneSignal$18(String p0, String p1) {
            this.val$key = p0;
            this.val$value = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running sendTag() operation from pending task queue.");
            OneSignal.sendTag(this.val$key, this.val$value);
        }

    }

    // === Inner / Anonymous Class: OneSignal$19 ===
    // Source file: SourceFile
    class OneSignal$19 implements Runnable {
        final com.onesignal.OneSignal$ChangeTagsUpdateHandler val$changeTagsUpdateHandler;
        final org.json.JSONObject val$keyValues;

        OneSignal$19(org.json.JSONObject p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
            this.val$keyValues = p0;
            this.val$changeTagsUpdateHandler = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running sendTags() operation from pending task queue.");
            OneSignal.sendTags(this.val$keyValues, this.val$changeTagsUpdateHandler);
        }

    }

    // === Inner / Anonymous Class: OneSignal$2 ===
    // Source file: SourceFile
    class OneSignal$2 {
        OneSignal$2() {
            super();
        }

    }

    // === Inner / Anonymous Class: OneSignal$20 ===
    // Source file: SourceFile
    class OneSignal$20 implements Runnable {
        final com.onesignal.OneSignal$ChangeTagsUpdateHandler val$changeTagsUpdateHandler;
        final org.json.JSONObject val$keyValues;

        OneSignal$20(org.json.JSONObject p0, com.onesignal.OneSignal$ChangeTagsUpdateHandler p1) {
            this.val$keyValues = p0;
            this.val$changeTagsUpdateHandler = p1;
            super();
        }

        public void run() {
            if (this.val$keyValues == 0) {
                OSLogger v0 = OneSignal.access$100();
                v0.error("Attempted to send null tags");
                if (this.val$changeTagsUpdateHandler != 0) {
                    OneSignal$SendTagsError v2 = new OneSignal$SendTagsError(-1, "Attempted to send null tags");
                    this.val$changeTagsUpdateHandler.onFailure(v2);
                }
                return;
            }
            UserStateSynchronizer$GetTagsResult v0 = OneSignalStateSynchronizer.getTags(0);
            JSONObject v1 = new JSONObject();
            Iterator v2 = this.val$keyValues.keys();
            catch (Throwable e) {
                catch (Throwable e) {
                    boolean v3 = v2.hasNext();
                    if (v3 != 0) {
                        Object v3 = v2.next();
                        try {
                            Object v4 = this.val$keyValues.opt(((String) v3));
                            if ((v4 instanceof JSONArray) == 0) {
                                if ((v4 instanceof JSONObject) != 0) {
                                } else {
                                    boolean v5 = this.val$keyValues.isNull(((String) v3));
                                }
                                if (v5 == 0) {
                                    try {
                                    boolean v5 = "".equals(v4);
                                    if (v5 != 0) {
                                    } else {
                                    String v4 = v4.toString();
                                    v1.put(((String) v3), v4);
                                    // loop back -> :goto_2d
                                    }
                                    }
                                    if (v0.result == 0) { /* -> :cond_2d */ }
                                    boolean v4 = v0.result.has(((String) v3));
                                    if (v4 == 0) { /* -> :cond_2d */ }
                                    v1.put(((String) v3), "");
                                    // loop back -> :goto_2d
                                }
                            }
                            StringBuilder v5 = new StringBuilder();
                            v5.append("Omitting key '");
                            v5.append(((String) v3));
                            v5.append("'! sendTags DO NOT supported nested values!");
                            String v3 = v5.toString();
                            OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v3);
                        }
                        // loop back -> :goto_2d
                    }
                    String v2 = v1.toString();
                    boolean v2 = v2.equals("{}");
                    if (v2 == 0) {
                        OSLogger v0 = OneSignal.access$100();
                        StringBuilder v2 = new StringBuilder();
                        v2.append("Available tags to send: ");
                        String v3 = v1.toString();
                        v2.append(v3);
                        String v2 = v2.toString();
                        v0.debug(v2);
                        OneSignalStateSynchronizer.sendTags(v1, this.val$changeTagsUpdateHandler);
                    } else {
                        OSLogger v1 = OneSignal.access$100();
                        v1.debug("Send tags ended successfully");
                        if (this.val$changeTagsUpdateHandler != 0) {
                            this.val$changeTagsUpdateHandler.onSuccess(this.val$changeTagsUpdateHandler);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$21 ===
    // Source file: SourceFile
    class OneSignal$21 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OneSignal$PostNotificationResponseHandler val$handler;

        OneSignal$21(com.onesignal.OneSignal$PostNotificationResponseHandler p0) {
            this.val$handler = p0;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OneSignal.logHttpError("create notification failed", p0, p2, p1);
            if (this.val$handler != 0) {
                if (p0 == 0) {
                    try {
                    }
                    JSONObject p0 = new JSONObject("{\"error\": \"HTTP no response error\"}");
                    this.val$handler.onFailure(p0);
                }
                catch (Throwable e) {
                    try {
                        JSONObject p1 = new JSONObject("{\"error\": \"Unknown response!\"}");
                        this.val$handler.onFailure(p1);
                    }
                    catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public void onSuccess(String p0) {
            OSLogger v0 = OneSignal.access$100();
            StringBuilder v1 = new StringBuilder();
            v1.append("HTTP create notification success: ");
            if (p0 != 0) {
            } else {
            }
            v1.append("null");
            String v1 = v1.toString();
            v0.debug(v1);
            if (this.val$handler != 0) {
                try {
                    JSONObject v0 = new JSONObject(p0);
                    boolean v1 = v0.has("errors");
                    if (v1 != 0) {
                        this.val$handler.onFailure(v0);
                    } else {
                        JSONObject v1 = new JSONObject(this.val$handler);
                        this.val$handler.onSuccess(v1);
                    }
                    catch (Throwable e) {
                        e.printStackTrace();
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$22 ===
    // Source file: SourceFile
    class OneSignal$22 implements Runnable {
        final com.onesignal.OneSignal$OSGetTagsHandler val$getTagsHandler;

        OneSignal$22(com.onesignal.OneSignal$OSGetTagsHandler p0) {
            this.val$getTagsHandler = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running getTags() operation from pending queue.");
            OneSignal.getTags(this.val$getTagsHandler);
        }

    }

    // === Inner / Anonymous Class: OneSignal$23 ===
    // Source file: SourceFile
    class OneSignal$23 implements Runnable {
        final com.onesignal.OneSignal$OSGetTagsHandler val$getTagsHandler;

        OneSignal$23(com.onesignal.OneSignal$OSGetTagsHandler p0) {
            this.val$getTagsHandler = p0;
            super();
        }

        public void run() {
            ArrayList v0 = OneSignal.access$1600();
            synchronized (v0) {
                try {
                    ArrayList v1 = OneSignal.access$1600();
                    v1.add(this.val$getTagsHandler);
                    ArrayList v1 = OneSignal.access$1600();
                    int v1 = v1.size();
                    if (v1 > 1) {
                        return;
                    }
                }
            }
            OneSignal.access$1700();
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

    // === Inner / Anonymous Class: OneSignal$24 ===
    // Source file: SourceFile
    class OneSignal$24 implements Runnable {
        OneSignal$24() {
            super();
        }

        public void run() {
            boolean v0 = OneSignal.access$1800();
            UserStateSynchronizer$GetTagsResult v0 = OneSignalStateSynchronizer.getTags((v0 ^ 1));
            if (v0.serverSuccess != 0) {
                OneSignal.access$1802(1);
            }
            ArrayList v1 = OneSignal.access$1600();
            synchronized (v1) {
                try {
                    ArrayList v2 = OneSignal.access$1600();
                    Iterator v2 = v2.iterator();
                    boolean v3 = v2.hasNext();
                    if (v3 != 0) {
                        Object v3 = v2.next();
                        if (v0.result != 0) {
                            String v4 = v0.toString();
                            boolean v4 = v4.equals("{}");
                            if (v4 != 0) {
                            } else {
                            } else {
                            }
                            ((OneSignal$OSGetTagsHandler) v3).tagsAvailable(0);
                            // loop back -> :goto_1e
                            ArrayList v0 = OneSignal.access$1600();
                            v0.clear();
                            return;
                            catch (Throwable e) {
                            }
                        }
                        throw e;
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$25 ===
    // Source file: SourceFile
    class OneSignal$25 implements Runnable {
        final com.onesignal.OSNotificationOpenedResult val$openedResult;

        OneSignal$25(com.onesignal.OSNotificationOpenedResult p0) {
            this.val$openedResult = p0;
            super();
        }

        public void run() {
            OneSignal.notificationOpenedHandler.notificationOpened(this.val$openedResult);
        }

    }

    // === Inner / Anonymous Class: OneSignal$26 ===
    // Source file: SourceFile
    class OneSignal$26 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        OneSignal$26() {
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OneSignal.logHttpError("sending Notification Opened Failed", p0, p2, p1);
        }

    }

    // === Inner / Anonymous Class: OneSignal$27 ===
    // Source file: SourceFile
    class OneSignal$27 implements Runnable {
        final boolean val$disable;

        OneSignal$27(boolean p0) {
            this.val$disable = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setSubscription() operation from pending queue.");
            OneSignal.disablePush(this.val$disable);
        }

    }

    // === Inner / Anonymous Class: OneSignal$28 ===
    // Source file: SourceFile
    class OneSignal$28 implements Runnable {
        final boolean val$enable;

        OneSignal$28(boolean p0) {
            this.val$enable = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setLocationShared() operation from pending task queue.");
            OneSignal.setLocationShared(this.val$enable);
        }

    }

    // === Inner / Anonymous Class: OneSignal$29 ===
    // Source file: SourceFile
    class OneSignal$29 implements Runnable {
        final com.onesignal.OneSignal$OSPromptActionCompletionCallback val$callback;
        final boolean val$fallbackToSettings;

        OneSignal$29(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0, boolean p1) {
            this.val$callback = p0;
            this.val$fallbackToSettings = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running promptLocation() operation from pending queue.");
            OneSignal.promptLocation(this.val$callback, this.val$fallbackToSettings);
        }

    }

    // === Inner / Anonymous Class: OneSignal$3 ===
    // Source file: SourceFile
    class OneSignal$3 implements Runnable {
        final boolean val$set;

        OneSignal$3(boolean p0) {
            this.val$set = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running unsubscribeWhenNotificationsAreDisabled() operation from pending task queue.");
            OneSignal.unsubscribeWhenNotificationsAreDisabled(this.val$set);
        }

    }

    // === Inner / Anonymous Class: OneSignal$30 ===
    // Source file: SourceFile
    class OneSignal$30 extends com.onesignal.LocationController$LocationPromptCompletionHandler {
        final com.onesignal.OneSignal$OSPromptActionCompletionCallback val$callback;

        OneSignal$30(com.onesignal.OneSignal$OSPromptActionCompletionCallback p0) {
            this.val$callback = p0;
            super();
        }

        public com.onesignal.LocationController$PermissionType getType() {
            return LocationController$PermissionType.PROMPT_LOCATION;
        }

        void onAnswered(com.onesignal.OneSignal$PromptActionResult p0) {
            this.onAnswered(p0);
            if (this.val$callback != 0) {
                this.val$callback.onCompleted(p0);
            }
        }

        public void onComplete(com.onesignal.LocationController$LocationPoint p0) {
            boolean v0 = OneSignal.shouldLogUserPrivacyConsentErrorMessageForMethodName("promptLocation()");
            if (v0 != 0) {
                return;
            }
            if (p0 != 0) {
                OneSignalStateSynchronizer.updateLocation(p0);
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$31 ===
    // Source file: SourceFile
    class OneSignal$31 implements Runnable {
        OneSignal$31() {
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running clearOneSignalNotifications() operation from pending queue.");
            OneSignal.clearOneSignalNotifications();
        }

    }

    // === Inner / Anonymous Class: OneSignal$32 ===
    // Source file: SourceFile
    class OneSignal$32 implements Runnable {
        final int val$id;

        OneSignal$32(int p0) {
            this.val$id = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running removeNotification() operation from pending queue.");
            OneSignal.removeNotification(this.val$id);
        }

    }

    // === Inner / Anonymous Class: OneSignal$33 ===
    // Source file: SourceFile
    class OneSignal$33 implements Runnable {
        final String val$group;

        OneSignal$33(String p0) {
            this.val$group = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running removeGroupedNotifications() operation from pending queue.");
            OneSignal.removeGroupedNotifications(this.val$group);
        }

    }

    // === Inner / Anonymous Class: OneSignal$34 ===
    // Source file: SourceFile
    class OneSignal$34 implements Runnable {
        final boolean val$pause;

        OneSignal$34(boolean p0) {
            this.val$pause = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running pauseInAppMessages() operation from pending queue.");
            OneSignal.pauseInAppMessages(this.val$pause);
        }

    }

    // === Inner / Anonymous Class: OneSignal$35 ===
    // Source file: SourceFile
    class OneSignal$35 implements Runnable {
        final com.onesignal.OneSignal$OutcomeCallback val$callback;
        final String val$name;

        OneSignal$35(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
            this.val$name = p0;
            this.val$callback = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running sendOutcome() operation from pending queue.");
            OneSignal.sendOutcome(this.val$name, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$36 ===
    // Source file: SourceFile
    class OneSignal$36 implements Runnable {
        final com.onesignal.OneSignal$OutcomeCallback val$callback;
        final String val$name;

        OneSignal$36(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
            this.val$name = p0;
            this.val$callback = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running sendUniqueOutcome() operation from pending queue.");
            OneSignal.sendUniqueOutcome(this.val$name, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$37 ===
    // Source file: SourceFile
    class OneSignal$37 implements Runnable {
        final com.onesignal.OneSignal$OutcomeCallback val$callback;
        final String val$name;
        final float val$value;

        OneSignal$37(String p0, float p1, com.onesignal.OneSignal$OutcomeCallback p2) {
            this.val$name = p0;
            this.val$value = p1;
            this.val$callback = p2;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running sendOutcomeWithValue() operation from pending queue.");
            OneSignal.sendOutcomeWithValue(this.val$name, this.val$value, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignal$4 ===
    // Source file: SourceFile
    class OneSignal$4 implements Runnable {
        final com.onesignal.OSInAppMessageLifecycleHandler val$handler;

        OneSignal$4(com.onesignal.OSInAppMessageLifecycleHandler p0) {
            this.val$handler = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running setInAppMessageLifecycleHandler() operation from pending queue.");
            OneSignal.setInAppMessageLifecycleHandler(this.val$handler);
        }

    }

    // === Inner / Anonymous Class: OneSignal$5 ===
    // Source file: SourceFile
    class OneSignal$5 implements com.onesignal.LocationController$LocationHandler {
        OneSignal$5() {
            super();
        }

        public com.onesignal.LocationController$PermissionType getType() {
            return LocationController$PermissionType.STARTUP;
        }

        public void onComplete(com.onesignal.LocationController$LocationPoint p0) {
            OneSignal.access$202(p0);
            OneSignal.access$302(1);
            OneSignal.access$400();
        }

    }

    // === Inner / Anonymous Class: OneSignal$6 ===
    // Source file: SourceFile
    class OneSignal$6 implements com.onesignal.PushRegistrator$RegisteredHandler {
        OneSignal$6() {
            super();
        }

        public void complete(String p0, int p1) {
            OSLogger v0 = OneSignal.access$100();
            StringBuilder v1 = new StringBuilder();
            v1.append("registerForPushToken completed with id: ");
            v1.append(p0);
            v1.append(" status: ");
            v1.append(p1);
            String v1 = v1.toString();
            v0.debug(v1);
            if (p1 < 1) {
                String v1 = OneSignalStateSynchronizer.getRegistrationId();
                if (v1 == 0) {
                    int v1 = OneSignal.access$500();
                    if (v1 != 1) {
                        int v1 = OneSignal.access$500();
                        boolean v1 = OneSignal.access$600(v1);
                        if (v1 != 0) {
                            OneSignal.access$502(p1);
                            int v1 = OneSignal.access$500();
                            boolean v1 = OneSignal.access$600(v1);
                            if (v1 != 0) {
                                OneSignal.access$502(p1);
                            }
                        }
                        OneSignal.access$702(p0);
                        OneSignal.access$802(1);
                        OSSubscriptionState p1 = OneSignal.access$900(OneSignal.appContext);
                        p1.setPushToken(p0);
                        OneSignal.access$400();
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$7 ===
    // Source file: SourceFile
    class OneSignal$7 implements com.onesignal.OneSignalRemoteParams$Callback {
        final boolean val$queuePushRegistration;

        OneSignal$7(boolean p0) {
            this.val$queuePushRegistration = p0;
            super();
        }

        public void complete(com.onesignal.OneSignalRemoteParams$Params p0) {
            OneSignal.access$1002(0);
            if (p0.googleProjectNumber != 0) {
                OneSignal.googleProjectNumber = p0.googleProjectNumber;
            }
            OSRemoteParamController v0 = OneSignal.access$1300();
            OSTrackerFactory v1 = OneSignal.access$1100();
            OSSharedPreferences v2 = OneSignal.access$1200();
            OSLogger v3 = OneSignal.access$100();
            v0.saveRemoteParams(p0, v1, v2, v3);
            OneSignal.onRemoteParamSet();
            NotificationChannelManager.processChannelList(OneSignal.appContext, p0.notificationChannels);
            if (this.val$queuePushRegistration != 0) {
                OneSignal.access$1400();
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$8 ===
    // Source file: SourceFile
    class OneSignal$8 implements Runnable {
        final String val$finalFullMessage;
        final com.onesignal.OneSignal$LOG_LEVEL val$level;

        OneSignal$8(com.onesignal.OneSignal$LOG_LEVEL p0, String p1) {
            this.val$level = p0;
            this.val$finalFullMessage = p1;
            super();
        }

        public void run() {
            Activity v0 = OneSignal.getCurrentActivity();
            if (v0 != 0) {
                Activity v1 = OneSignal.getCurrentActivity();
                AlertDialog$Builder v0 = new AlertDialog$Builder(v1);
                String v1 = this.val$level.toString();
                AlertDialog$Builder v0 = v0.setTitle(v1);
                AlertDialog$Builder v0 = v0.setMessage(this.val$finalFullMessage);
                v0.show();
            }
        }

    }

    // === Inner / Anonymous Class: OneSignal$9 ===
    // Source file: SourceFile
    class OneSignal$9 implements Runnable {
        OneSignal$9() {
            super();
        }

        public void run() {
            OSLogger v0 = OneSignal.access$100();
            v0.debug("Running onAppLostFocus() operation from a pending task queue.");
            OneSignal.backgroundSyncLogic();
        }

    }

    // === Inner / Anonymous Class: OneSignal$AppEntryAction ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$AppEntryAction;>;
    public final enum OneSignal$AppEntryAction {
        private static final com.onesignal.OneSignal$AppEntryAction[] $VALUES;
        public static final com.onesignal.OneSignal$AppEntryAction APP_CLOSE;
        public static final com.onesignal.OneSignal$AppEntryAction APP_OPEN;
        public static final com.onesignal.OneSignal$AppEntryAction NOTIFICATION_CLICK;

        static {
            OneSignal$AppEntryAction v0 = new OneSignal$AppEntryAction("NOTIFICATION_CLICK", 0);
            OneSignal$AppEntryAction.NOTIFICATION_CLICK = v0;
            OneSignal$AppEntryAction v1 = new OneSignal$AppEntryAction("APP_OPEN", 1);
            OneSignal$AppEntryAction.APP_OPEN = v1;
            OneSignal$AppEntryAction v3 = new OneSignal$AppEntryAction("APP_CLOSE", 2);
            OneSignal$AppEntryAction.APP_CLOSE = v3;
            new OneSignal$AppEntryAction[][3][0] = v0;
            new OneSignal$AppEntryAction[][3][1] = v1;
            new OneSignal$AppEntryAction[][3][2] = v3;
            OneSignal$AppEntryAction.$VALUES = new OneSignal$AppEntryAction[][3];
        }

        // Signature: ()V
        private OneSignal$AppEntryAction(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$AppEntryAction valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$AppEntryAction.class, p0);
            return ((OneSignal$AppEntryAction) p0);
        }

        public static com.onesignal.OneSignal$AppEntryAction[] values() {
            Object v0 = OneSignal$AppEntryAction.$VALUES.clone();
            return ((OneSignal$AppEntryAction[]) v0);
        }

        public boolean isAppClose() {
            boolean v0 = this.equals(OneSignal$AppEntryAction.APP_CLOSE);
            return v0;
        }

        public boolean isAppOpen() {
            boolean v0 = this.equals(OneSignal$AppEntryAction.APP_OPEN);
            return v0;
        }

        public boolean isNotificationClick() {
            boolean v0 = this.equals(OneSignal$AppEntryAction.NOTIFICATION_CLICK);
            return v0;
        }

    }

    // === Inner / Anonymous Class: OneSignal$ChangeTagsUpdateHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$ChangeTagsUpdateHandler {
        public abstract void onFailure(com.onesignal.OneSignal$SendTagsError p0);

        public abstract void onSuccess(org.json.JSONObject p0);

    }

    // === Inner / Anonymous Class: OneSignal$EmailErrorType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$EmailErrorType;>;
    public final enum OneSignal$EmailErrorType {
        private static final com.onesignal.OneSignal$EmailErrorType[] $VALUES;
        public static final com.onesignal.OneSignal$EmailErrorType INVALID_OPERATION;
        public static final com.onesignal.OneSignal$EmailErrorType NETWORK;
        public static final com.onesignal.OneSignal$EmailErrorType REQUIRES_EMAIL_AUTH;
        public static final com.onesignal.OneSignal$EmailErrorType VALIDATION;

        static {
            OneSignal$EmailErrorType v0 = new OneSignal$EmailErrorType("VALIDATION", 0);
            OneSignal$EmailErrorType.VALIDATION = v0;
            OneSignal$EmailErrorType v1 = new OneSignal$EmailErrorType("REQUIRES_EMAIL_AUTH", 1);
            OneSignal$EmailErrorType.REQUIRES_EMAIL_AUTH = v1;
            OneSignal$EmailErrorType v3 = new OneSignal$EmailErrorType("INVALID_OPERATION", 2);
            OneSignal$EmailErrorType.INVALID_OPERATION = v3;
            OneSignal$EmailErrorType v5 = new OneSignal$EmailErrorType("NETWORK", 3);
            OneSignal$EmailErrorType.NETWORK = v5;
            new OneSignal$EmailErrorType[][4][0] = v0;
            new OneSignal$EmailErrorType[][4][1] = v1;
            new OneSignal$EmailErrorType[][4][2] = v3;
            new OneSignal$EmailErrorType[][4][3] = v5;
            OneSignal$EmailErrorType.$VALUES = new OneSignal$EmailErrorType[][4];
        }

        // Signature: ()V
        private OneSignal$EmailErrorType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$EmailErrorType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$EmailErrorType.class, p0);
            return ((OneSignal$EmailErrorType) p0);
        }

        public static com.onesignal.OneSignal$EmailErrorType[] values() {
            Object v0 = OneSignal$EmailErrorType.$VALUES.clone();
            return ((OneSignal$EmailErrorType[]) v0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$EmailUpdateError ===
    // Source file: SourceFile
    public class OneSignal$EmailUpdateError {
        private String message;
        private com.onesignal.OneSignal$EmailErrorType type;

        OneSignal$EmailUpdateError(com.onesignal.OneSignal$EmailErrorType p0, String p1) {
            super();
            this.type = p0;
            this.message = p1;
        }

        public String getMessage() {
            return this.message;
        }

        public com.onesignal.OneSignal$EmailErrorType getType() {
            return this.type;
        }

    }

    // === Inner / Anonymous Class: OneSignal$EmailUpdateHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$EmailUpdateHandler {
        public abstract void onFailure(com.onesignal.OneSignal$EmailUpdateError p0);

        public abstract void onSuccess();

    }

    // === Inner / Anonymous Class: OneSignal$EntryStateListener ===
    // Source file: SourceFile
    abstract interface OneSignal$EntryStateListener {
        public abstract void onEntryStateChange(com.onesignal.OneSignal$AppEntryAction p0);

    }

    // === Inner / Anonymous Class: OneSignal$ExternalIdError ===
    // Source file: SourceFile
    public class OneSignal$ExternalIdError {
        private String message;
        private com.onesignal.OneSignal$ExternalIdErrorType type;

        OneSignal$ExternalIdError(com.onesignal.OneSignal$ExternalIdErrorType p0, String p1) {
            super();
            this.type = p0;
            this.message = p1;
        }

        public String getMessage() {
            return this.message;
        }

        public com.onesignal.OneSignal$ExternalIdErrorType getType() {
            return this.type;
        }

    }

    // === Inner / Anonymous Class: OneSignal$ExternalIdErrorType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$ExternalIdErrorType;>;
    public final enum OneSignal$ExternalIdErrorType {
        private static final com.onesignal.OneSignal$ExternalIdErrorType[] $VALUES;
        public static final com.onesignal.OneSignal$ExternalIdErrorType INVALID_OPERATION;
        public static final com.onesignal.OneSignal$ExternalIdErrorType NETWORK;
        public static final com.onesignal.OneSignal$ExternalIdErrorType REQUIRES_EXTERNAL_ID_AUTH;

        static {
            OneSignal$ExternalIdErrorType v0 = new OneSignal$ExternalIdErrorType("REQUIRES_EXTERNAL_ID_AUTH", 0);
            OneSignal$ExternalIdErrorType.REQUIRES_EXTERNAL_ID_AUTH = v0;
            OneSignal$ExternalIdErrorType v1 = new OneSignal$ExternalIdErrorType("INVALID_OPERATION", 1);
            OneSignal$ExternalIdErrorType.INVALID_OPERATION = v1;
            OneSignal$ExternalIdErrorType v3 = new OneSignal$ExternalIdErrorType("NETWORK", 2);
            OneSignal$ExternalIdErrorType.NETWORK = v3;
            new OneSignal$ExternalIdErrorType[][3][0] = v0;
            new OneSignal$ExternalIdErrorType[][3][1] = v1;
            new OneSignal$ExternalIdErrorType[][3][2] = v3;
            OneSignal$ExternalIdErrorType.$VALUES = new OneSignal$ExternalIdErrorType[][3];
        }

        // Signature: ()V
        private OneSignal$ExternalIdErrorType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$ExternalIdErrorType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$ExternalIdErrorType.class, p0);
            return ((OneSignal$ExternalIdErrorType) p0);
        }

        public static com.onesignal.OneSignal$ExternalIdErrorType[] values() {
            Object v0 = OneSignal$ExternalIdErrorType.$VALUES.clone();
            return ((OneSignal$ExternalIdErrorType[]) v0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$IAPUpdateJob ===
    // Source file: SourceFile
    class OneSignal$IAPUpdateJob {
        boolean newAsExisting;
        com.onesignal.OneSignalRestClient$ResponseHandler restResponseHandler;
        org.json.JSONArray toReport;

        OneSignal$IAPUpdateJob(org.json.JSONArray p0) {
            super();
            this.toReport = p0;
        }

    }

    // === Inner / Anonymous Class: OneSignal$LOG_LEVEL ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$LOG_LEVEL;>;
    public final enum OneSignal$LOG_LEVEL {
        private static final com.onesignal.OneSignal$LOG_LEVEL[] $VALUES;
        public static final com.onesignal.OneSignal$LOG_LEVEL DEBUG;
        public static final com.onesignal.OneSignal$LOG_LEVEL ERROR;
        public static final com.onesignal.OneSignal$LOG_LEVEL FATAL;
        public static final com.onesignal.OneSignal$LOG_LEVEL INFO;
        public static final com.onesignal.OneSignal$LOG_LEVEL NONE;
        public static final com.onesignal.OneSignal$LOG_LEVEL VERBOSE;
        public static final com.onesignal.OneSignal$LOG_LEVEL WARN;

        static {
            OneSignal$LOG_LEVEL v0 = new OneSignal$LOG_LEVEL("NONE", 0);
            OneSignal$LOG_LEVEL.NONE = v0;
            OneSignal$LOG_LEVEL v1 = new OneSignal$LOG_LEVEL("FATAL", 1);
            OneSignal$LOG_LEVEL.FATAL = v1;
            OneSignal$LOG_LEVEL v3 = new OneSignal$LOG_LEVEL("ERROR", 2);
            OneSignal$LOG_LEVEL.ERROR = v3;
            OneSignal$LOG_LEVEL v5 = new OneSignal$LOG_LEVEL("WARN", 3);
            OneSignal$LOG_LEVEL.WARN = v5;
            OneSignal$LOG_LEVEL v7 = new OneSignal$LOG_LEVEL("INFO", 4);
            OneSignal$LOG_LEVEL.INFO = v7;
            OneSignal$LOG_LEVEL v9 = new OneSignal$LOG_LEVEL("DEBUG", 5);
            OneSignal$LOG_LEVEL.DEBUG = v9;
            OneSignal$LOG_LEVEL v11 = new OneSignal$LOG_LEVEL("VERBOSE", 6);
            OneSignal$LOG_LEVEL.VERBOSE = v11;
            new OneSignal$LOG_LEVEL[][7][0] = v0;
            new OneSignal$LOG_LEVEL[][7][1] = v1;
            new OneSignal$LOG_LEVEL[][7][2] = v3;
            new OneSignal$LOG_LEVEL[][7][3] = v5;
            new OneSignal$LOG_LEVEL[][7][4] = v7;
            new OneSignal$LOG_LEVEL[][7][5] = v9;
            new OneSignal$LOG_LEVEL[][7][6] = v11;
            OneSignal$LOG_LEVEL.$VALUES = new OneSignal$LOG_LEVEL[][7];
        }

        // Signature: ()V
        private OneSignal$LOG_LEVEL(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$LOG_LEVEL valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$LOG_LEVEL.class, p0);
            return ((OneSignal$LOG_LEVEL) p0);
        }

        public static com.onesignal.OneSignal$LOG_LEVEL[] values() {
            Object v0 = OneSignal$LOG_LEVEL.$VALUES.clone();
            return ((OneSignal$LOG_LEVEL[]) v0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$OSExternalUserIdUpdateCompletionHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSExternalUserIdUpdateCompletionHandler {
        public abstract void onFailure(com.onesignal.OneSignal$ExternalIdError p0);

        public abstract void onSuccess(org.json.JSONObject p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSGetTagsHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSGetTagsHandler {
        public abstract void tagsAvailable(org.json.JSONObject p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSInAppMessageClickHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSInAppMessageClickHandler {
        public abstract void inAppMessageClicked(com.onesignal.OSInAppMessageAction p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSInternalExternalUserIdUpdateCompletionHandler ===
    // Source file: SourceFile
    abstract interface OneSignal$OSInternalExternalUserIdUpdateCompletionHandler {
        public abstract void onComplete(String p0, boolean p1);

    }

    // === Inner / Anonymous Class: OneSignal$OSLanguageError ===
    // Source file: SourceFile
    public class OneSignal$OSLanguageError {
        private int errorCode;
        private String message;

        OneSignal$OSLanguageError(int p0, String p1) {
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

    // === Inner / Anonymous Class: OneSignal$OSNotificationOpenedHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSNotificationOpenedHandler {
        public abstract void notificationOpened(com.onesignal.OSNotificationOpenedResult p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSNotificationWillShowInForegroundHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSNotificationWillShowInForegroundHandler {
        public abstract void notificationWillShowInForeground(com.onesignal.OSNotificationReceivedEvent p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSPromptActionCompletionCallback ===
    // Source file: SourceFile
    abstract interface OneSignal$OSPromptActionCompletionCallback {
        public abstract void onCompleted(com.onesignal.OneSignal$PromptActionResult p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSRemoteNotificationReceivedHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSRemoteNotificationReceivedHandler {
        public abstract void remoteNotificationReceived(android.content.Context p0, com.onesignal.OSNotificationReceivedEvent p1);

    }

    // === Inner / Anonymous Class: OneSignal$OSSetLanguageCompletionHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSSetLanguageCompletionHandler {
        public abstract void onFailure(com.onesignal.OneSignal$OSLanguageError p0);

        public abstract void onSuccess(String p0);

    }

    // === Inner / Anonymous Class: OneSignal$OSSMSUpdateError ===
    // Source file: SourceFile
    public class OneSignal$OSSMSUpdateError {
        private String message;
        private com.onesignal.OneSignal$SMSErrorType type;

        OneSignal$OSSMSUpdateError(com.onesignal.OneSignal$SMSErrorType p0, String p1) {
            super();
            this.type = p0;
            this.message = p1;
        }

        public String getMessage() {
            return this.message;
        }

        public com.onesignal.OneSignal$SMSErrorType getType() {
            return this.type;
        }

    }

    // === Inner / Anonymous Class: OneSignal$OSSMSUpdateHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$OSSMSUpdateHandler {
        public abstract void onFailure(com.onesignal.OneSignal$OSSMSUpdateError p0);

        public abstract void onSuccess(org.json.JSONObject p0);

    }

    // === Inner / Anonymous Class: OneSignal$OutcomeCallback ===
    // Source file: SourceFile
    public abstract interface OneSignal$OutcomeCallback {
        public abstract void onSuccess(com.onesignal.OSOutcomeEvent p0);

    }

    // === Inner / Anonymous Class: OneSignal$PostNotificationResponseHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$PostNotificationResponseHandler {
        public abstract void onFailure(org.json.JSONObject p0);

        public abstract void onSuccess(org.json.JSONObject p0);

    }

    // === Inner / Anonymous Class: OneSignal$PromptActionResult ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$PromptActionResult;>;
    final enum OneSignal$PromptActionResult {
        private static final com.onesignal.OneSignal$PromptActionResult[] $VALUES;
        public static final com.onesignal.OneSignal$PromptActionResult ERROR;
        public static final com.onesignal.OneSignal$PromptActionResult LOCATION_PERMISSIONS_MISSING_MANIFEST;
        public static final com.onesignal.OneSignal$PromptActionResult PERMISSION_DENIED;
        public static final com.onesignal.OneSignal$PromptActionResult PERMISSION_GRANTED;

        static {
            OneSignal$PromptActionResult v0 = new OneSignal$PromptActionResult("PERMISSION_GRANTED", 0);
            OneSignal$PromptActionResult.PERMISSION_GRANTED = v0;
            OneSignal$PromptActionResult v1 = new OneSignal$PromptActionResult("PERMISSION_DENIED", 1);
            OneSignal$PromptActionResult.PERMISSION_DENIED = v1;
            OneSignal$PromptActionResult v3 = new OneSignal$PromptActionResult("LOCATION_PERMISSIONS_MISSING_MANIFEST", 2);
            OneSignal$PromptActionResult.LOCATION_PERMISSIONS_MISSING_MANIFEST = v3;
            OneSignal$PromptActionResult v5 = new OneSignal$PromptActionResult("ERROR", 3);
            OneSignal$PromptActionResult.ERROR = v5;
            new OneSignal$PromptActionResult[][4][0] = v0;
            new OneSignal$PromptActionResult[][4][1] = v1;
            new OneSignal$PromptActionResult[][4][2] = v3;
            new OneSignal$PromptActionResult[][4][3] = v5;
            OneSignal$PromptActionResult.$VALUES = new OneSignal$PromptActionResult[][4];
        }

        // Signature: ()V
        private OneSignal$PromptActionResult(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$PromptActionResult valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$PromptActionResult.class, p0);
            return ((OneSignal$PromptActionResult) p0);
        }

        public static com.onesignal.OneSignal$PromptActionResult[] values() {
            Object v0 = OneSignal$PromptActionResult.$VALUES.clone();
            return ((OneSignal$PromptActionResult[]) v0);
        }

    }

    // === Inner / Anonymous Class: OneSignal$PromptForPushNotificationPermissionResponseHandler ===
    // Source file: SourceFile
    public abstract interface OneSignal$PromptForPushNotificationPermissionResponseHandler {
        public abstract void response(boolean p0);

    }

    // === Inner / Anonymous Class: OneSignal$SendTagsError ===
    // Source file: SourceFile
    public class OneSignal$SendTagsError {
        private int code;
        private String message;

        OneSignal$SendTagsError(int p0, String p1) {
            super();
            this.message = p1;
            this.code = p0;
        }

        public int getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }

    }

    // === Inner / Anonymous Class: OneSignal$SMSErrorType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/OneSignal$SMSErrorType;>;
    public final enum OneSignal$SMSErrorType {
        private static final com.onesignal.OneSignal$SMSErrorType[] $VALUES;
        public static final com.onesignal.OneSignal$SMSErrorType INVALID_OPERATION;
        public static final com.onesignal.OneSignal$SMSErrorType NETWORK;
        public static final com.onesignal.OneSignal$SMSErrorType REQUIRES_SMS_AUTH;
        public static final com.onesignal.OneSignal$SMSErrorType VALIDATION;

        static {
            OneSignal$SMSErrorType v0 = new OneSignal$SMSErrorType("VALIDATION", 0);
            OneSignal$SMSErrorType.VALIDATION = v0;
            OneSignal$SMSErrorType v1 = new OneSignal$SMSErrorType("REQUIRES_SMS_AUTH", 1);
            OneSignal$SMSErrorType.REQUIRES_SMS_AUTH = v1;
            OneSignal$SMSErrorType v3 = new OneSignal$SMSErrorType("INVALID_OPERATION", 2);
            OneSignal$SMSErrorType.INVALID_OPERATION = v3;
            OneSignal$SMSErrorType v5 = new OneSignal$SMSErrorType("NETWORK", 3);
            OneSignal$SMSErrorType.NETWORK = v5;
            new OneSignal$SMSErrorType[][4][0] = v0;
            new OneSignal$SMSErrorType[][4][1] = v1;
            new OneSignal$SMSErrorType[][4][2] = v3;
            new OneSignal$SMSErrorType[][4][3] = v5;
            OneSignal$SMSErrorType.$VALUES = new OneSignal$SMSErrorType[][4];
        }

        // Signature: ()V
        private OneSignal$SMSErrorType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.OneSignal$SMSErrorType valueOf(String p0) {
            Enum p0 = Enum.valueOf(OneSignal$SMSErrorType.class, p0);
            return ((OneSignal$SMSErrorType) p0);
        }

        public static com.onesignal.OneSignal$SMSErrorType[] values() {
            Object v0 = OneSignal$SMSErrorType.$VALUES.clone();
            return ((OneSignal$SMSErrorType[]) v0);
        }

    }
}
