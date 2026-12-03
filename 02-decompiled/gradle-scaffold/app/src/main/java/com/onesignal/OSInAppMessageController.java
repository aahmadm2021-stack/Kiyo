package com.onesignal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import com.onesignal.language.LanguageContext;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class OSInAppMessageController extends com.onesignal.OSBackgroundManager implements com.onesignal.OSDynamicTriggerController$OSDynamicTriggerControllerObserver, com.onesignal.OSSystemConditionController$OSSystemConditionObserver {
    public static final String IN_APP_MESSAGES_JSON_KEY;
    private static final String LIQUID_TAG_SCRIPT;
    private static final Object LOCK;
    private static final String OS_IAM_DB_ACCESS;
    private static java.util.ArrayList PREFERRED_VARIANT_ORDER;
    private final java.util.Set clickedClickIds;
    private com.onesignal.OSInAppMessagePrompt currentPrompt;
    private final java.util.Set dismissedMessages;
    private final java.util.Set impressionedMessages;
    private com.onesignal.OSInAppMessageLifecycleHandler inAppMessageLifecycleHandler;
    private com.onesignal.OSInAppMessageRepository inAppMessageRepository;
    private boolean inAppMessageShowing;
    private boolean inAppMessagingEnabled;
    private final com.onesignal.language.LanguageContext languageContext;
    java.util.Date lastTimeInAppDismissed;
    private final com.onesignal.OSLogger logger;
    private final java.util.ArrayList messageDisplayQueue;
    private java.util.ArrayList messages;
    private com.onesignal.OSInAppMessageContent pendingMessageContent;
    private java.util.List redisplayedInAppMessages;
    private com.onesignal.OSSystemConditionController systemConditionController;
    private final com.onesignal.OSTaskController taskController;
    com.onesignal.OSTriggerController triggerController;
    private String userTagsString;
    private final java.util.Set viewedPageIds;
    private boolean waitForTags;

    static {
        Object v0 = new Object();
        OSInAppMessageController.LOCK = v0;
        OSInAppMessageController$1 v0 = new OSInAppMessageController$1();
        OSInAppMessageController.PREFERRED_VARIANT_ORDER = v0;
    }

    protected OSInAppMessageController(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSTaskController p1, com.onesignal.OSLogger p2, com.onesignal.OSSharedPreferences p3, com.onesignal.language.LanguageContext p4) {
        super();
        this.redisplayedInAppMessages = 0;
        this.currentPrompt = 0;
        this.inAppMessagingEnabled = 1;
        this.inAppMessageShowing = 0;
        this.userTagsString = 0;
        this.pendingMessageContent = 0;
        this.waitForTags = 0;
        this.lastTimeInAppDismissed = 0;
        this.taskController = p1;
        ArrayList p1 = new ArrayList();
        this.messages = p1;
        Set p1 = OSUtils.newConcurrentSet();
        this.dismissedMessages = p1;
        ArrayList v0 = new ArrayList();
        this.messageDisplayQueue = v0;
        Set v0 = OSUtils.newConcurrentSet();
        this.impressionedMessages = v0;
        Set v1 = OSUtils.newConcurrentSet();
        this.viewedPageIds = v1;
        Set v2 = OSUtils.newConcurrentSet();
        this.clickedClickIds = v2;
        OSTriggerController v3 = new OSTriggerController(this);
        this.triggerController = v3;
        OSSystemConditionController v3 = new OSSystemConditionController(this);
        this.systemConditionController = v3;
        this.languageContext = p4;
        this.logger = p2;
        OSInAppMessageRepository p0 = this.getInAppMessageRepository(p0, p2, p3);
        this.inAppMessageRepository = p0;
        Set p0 = p0.getDismissedMessagesId();
        if (p0 != 0) {
            p1.addAll(p0);
        }
        Set p0 = this.inAppMessageRepository.getImpressionesMessagesId();
        if (p0 != 0) {
            v0.addAll(p0);
        }
        Set p0 = this.inAppMessageRepository.getViewPageImpressionedIds();
        if (p0 != 0) {
            v1.addAll(p0);
        }
        Set p0 = this.inAppMessageRepository.getClickedMessagesId();
        if (p0 != 0) {
            v2.addAll(p0);
        }
        Date p0 = this.inAppMessageRepository.getLastTimeInAppDismissed();
        if (p0 != 0) {
            this.lastTimeInAppDismissed = p0;
        }
        this.initRedisplayData();
    }

    static Object access$000() {
        return OSInAppMessageController.LOCK;
    }

    static java.util.List access$100(com.onesignal.OSInAppMessageController p0) {
        return p0.redisplayedInAppMessages;
    }

    static void access$1000(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1, java.util.List p2) {
        p0.showMultiplePrompts(p1, p2);
    }

    static java.util.List access$102(com.onesignal.OSInAppMessageController p0, java.util.List p1) {
        p0.redisplayedInAppMessages = p1;
        return p1;
    }

    static java.util.Set access$1100(com.onesignal.OSInAppMessageController p0) {
        return p0.viewedPageIds;
    }

    static java.util.Set access$1200(com.onesignal.OSInAppMessageController p0) {
        return p0.clickedClickIds;
    }

    static boolean access$1300(com.onesignal.OSInAppMessageController p0) {
        return p0.waitForTags;
    }

    static boolean access$1302(com.onesignal.OSInAppMessageController p0, boolean p1) {
        p0.waitForTags = p1;
        return p1;
    }

    static String access$1402(com.onesignal.OSInAppMessageController p0, String p1) {
        p0.userTagsString = p1;
        return p1;
    }

    static com.onesignal.OSInAppMessageContent access$1500(com.onesignal.OSInAppMessageController p0) {
        return p0.pendingMessageContent;
    }

    static com.onesignal.OSInAppMessageContent access$1502(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageContent p1) {
        p0.pendingMessageContent = p1;
        return p1;
    }

    static com.onesignal.OSInAppMessageContent access$1600(com.onesignal.OSInAppMessageController p0, org.json.JSONObject p1, com.onesignal.OSInAppMessageInternal p2) {
        OSInAppMessageContent p0 = p0.parseMessageContentData(p1, p2);
        return p0;
    }

    static boolean access$1702(com.onesignal.OSInAppMessageController p0, boolean p1) {
        p0.inAppMessageShowing = p1;
        return p1;
    }

    static void access$1800(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
        p0.queueMessageForDisplay(p1);
    }

    static void access$1900(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
        p0.dismissCurrentMessage(p1);
    }

    static com.onesignal.OSInAppMessageRepository access$200(com.onesignal.OSInAppMessageController p0) {
        return p0.inAppMessageRepository;
    }

    static void access$2000(com.onesignal.OSInAppMessageController p0, java.util.Collection p1) {
        p0.checkRedisplayMessagesAndEvaluate(p1);
    }

    static com.onesignal.OSLogger access$300(com.onesignal.OSInAppMessageController p0) {
        return p0.logger;
    }

    static void access$400(com.onesignal.OSInAppMessageController p0) {
        p0.resetRedisplayMessagesBySession();
    }

    static void access$500(com.onesignal.OSInAppMessageController p0, org.json.JSONArray p1) {
        p0.processInAppMessageJson(p1);
    }

    static void access$600(com.onesignal.OSInAppMessageController p0) {
        p0.evaluateInAppMessages();
    }

    static java.util.Set access$700(com.onesignal.OSInAppMessageController p0) {
        return p0.impressionedMessages;
    }

    static com.onesignal.OSInAppMessagePrompt access$802(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessagePrompt p1) {
        p0.currentPrompt = p1;
        return p1;
    }

    static void access$900(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1, java.util.List p2) {
        p0.showAlertDialogMessage(p1, p2);
    }

    private void attemptToShowInAppMessage() {
        synchronized (this.messageDisplayQueue) {
            try {
                boolean v1 = this.systemConditionController.systemConditionsAvailable();
                if (v1 == 0) {
                    this.logger.warning("In app message not showing due to system condition not correct");
                    return;
                }
                StringBuilder v2 = new StringBuilder();
                v2.append("displayFirstIAMOnQueue: ");
                v2.append(this.messageDisplayQueue);
                String v2 = v2.toString();
                this.logger.debug(v2);
                int v1 = this.messageDisplayQueue.size();
                if (v1 > 0) {
                    boolean v1 = this.isInAppMessageShowing();
                    if (v1 == 0) {
                        this.logger.debug("No IAM showing currently, showing first item in the queue!");
                        Object v1 = this.messageDisplayQueue.get(0);
                        this.displayMessage(((OSInAppMessageInternal) v1));
                        return;
                    }
                }
                StringBuilder v2 = new StringBuilder();
                v2.append("In app message is currently showing or there are no IAMs left in the queue! isInAppMessageShowing: ");
                boolean v3 = this.isInAppMessageShowing();
                v2.append(v3);
                String v2 = v2.toString();
                this.logger.debug(v2);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    // Signature: (Lcom/onesignal/OSInAppMessageInternal;Ljava/util/List<Lcom/onesignal/OSInAppMessagePrompt;>;)V
    private void beginProcessingPrompts(com.onesignal.OSInAppMessageInternal p0, java.util.List p1) {
        int v0 = p1.size();
        if (v0 > 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("IAM showing prompts from IAM: ");
            String v2 = p0.toString();
            v1.append(v2);
            String v1 = v1.toString();
            this.logger.debug(v1);
            WebViewManager.dismissCurrentInAppMessage();
            this.showMultiplePrompts(p0, p1);
        }
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    private void checkRedisplayMessagesAndEvaluate(java.util.Collection p0) {
        this.makeRedisplayMessagesAvailableWithTriggers(p0);
        this.evaluateInAppMessages();
    }

    private void dismissCurrentMessage(com.onesignal.OSInAppMessageInternal p0) {
        OSSessionManager v0 = OneSignal.getSessionManager();
        v0.onDirectInfluenceFromIAMClickFinished();
        boolean v0 = this.shouldWaitForPromptsBeforeDismiss();
        if (v0 != 0) {
            this.logger.debug("Stop evaluateMessageDisplayQueue because prompt is currently displayed");
            return;
        }
        this.inAppMessageShowing = 0;
        synchronized (this.messageDisplayQueue) {
            if (this.logger != 0) {
                try {
                    if (this.logger.isPreview == 0) {
                        int v2 = this.messageDisplayQueue.size();
                        if (v2 > 0) {
                            boolean p0 = this.messageDisplayQueue.contains(this.logger);
                            if (p0 == 0) {
                                this.logger.debug("Message already removed from the queue!");
                                return;
                            }
                            Object p0 = this.messageDisplayQueue.remove("Message already removed from the queue!");
                            StringBuilder v3 = new StringBuilder();
                            v3.append("In app message with id: ");
                            v3.append(((OSInAppMessageInternal) p0).messageId);
                            v3.append(", dismissed (removed) from the queue!");
                            String p0 = v3.toString();
                            this.logger.debug(p0);
                        }
                    }
                }
                int p0 = this.messageDisplayQueue.size();
                if (p0 > 0) {
                    StringBuilder v2 = new StringBuilder();
                    v2.append("In app message on queue available: ");
                    Object v3 = this.messageDisplayQueue.get("Message already removed from the queue!");
                    v2.append(((OSInAppMessageInternal) v3).messageId);
                    String v2 = v2.toString();
                    this.logger.debug(v2);
                    Object p0 = this.messageDisplayQueue.get("Message already removed from the queue!");
                    this.displayMessage(((OSInAppMessageInternal) p0));
                } else {
                    this.logger.debug("In app message dismissed evaluating messages");
                    this.evaluateInAppMessages();
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void displayMessage(com.onesignal.OSInAppMessageInternal p0) {
        if (this.inAppMessagingEnabled == 0) {
            this.logger.verbose("In app messaging is currently paused, in app messages will not be shown!");
            return;
        }
        this.inAppMessageShowing = 1;
        this.getTagsForLiquidTemplating(this.logger, 0);
        String v3 = this.variantIdForMessage(this.logger);
        OSInAppMessageController$13 v4 = new OSInAppMessageController$13(this, this.logger);
        this.inAppMessageRepository.getIAMData(OneSignal.appId, this.logger.messageId, v3, v4);
    }

    private void evaluateInAppMessages() {
        this.logger.debug("Starting evaluateInAppMessages");
        boolean v0 = this.shouldRunTaskThroughQueue();
        if (v0 != 0) {
            OSInAppMessageController$4 v1 = new OSInAppMessageController$4(this);
            this.taskController.addTaskToQueue(v1);
            return;
        }
        Iterator v0 = this.messages.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            boolean v2 = this.triggerController.evaluateMessageTriggers(((OSInAppMessageInternal) v1));
            if (v2 == 0) { /* -> :cond_1e */ }
            this.setDataForRedisplay(((OSInAppMessageInternal) v1));
            boolean v2 = this.dismissedMessages.contains(((OSInAppMessageInternal) v1).messageId);
            if (v2 != 0) { /* -> :cond_1e */ }
            boolean v2 = ((OSInAppMessageInternal) v1).isFinished();
            if (v2 != 0) { /* -> :cond_1e */ }
            this.queueMessageForDisplay(((OSInAppMessageInternal) v1));
            // loop back -> :goto_1e
        }
    }

    private void fireClickAction(com.onesignal.OSInAppMessageAction p0) {
        String v0 = p0.getClickUrl();
        if (v0 != 0) {
            String v0 = p0.getClickUrl();
            boolean v0 = v0.isEmpty();
            if (v0 == 0) {
                OSInAppMessageAction$OSInAppMessageActionUrlType v0 = p0.getUrlTarget();
                if (v0 == OSInAppMessageAction$OSInAppMessageActionUrlType.BROWSER) {
                    String p0 = p0.getClickUrl();
                    OSUtils.openURLInBrowser(p0);
                } else {
                    OSInAppMessageAction$OSInAppMessageActionUrlType v0 = p0.getUrlTarget();
                    if (v0 == OSInAppMessageAction$OSInAppMessageActionUrlType.IN_APP_WEBVIEW) {
                        String p0 = p0.getClickUrl();
                        OneSignalChromeTab.open(p0, 1);
                    }
                }
            }
        }
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/OSInAppMessageOutcome;>;)V
    private void fireOutcomesForClick(String p0, java.util.List p1) {
        OSSessionManager v0 = OneSignal.getSessionManager();
        v0.onDirectInfluenceFromIAMClick(p0);
        OneSignal.sendClickActionOutcomes(p1);
    }

    private void firePublicClickHandler(String p0, com.onesignal.OSInAppMessageAction p1) {
        if (OneSignal.inAppMessageClickHandler == 0) {
            return;
        }
        OSInAppMessageController$8 v0 = new OSInAppMessageController$8(this, p0, p1);
        OSUtils.runOnMainUIThread(v0);
    }

    private void fireRESTCallForClick(com.onesignal.OSInAppMessageInternal p0, com.onesignal.OSInAppMessageAction p1) {
        String v3 = this.variantIdForMessage(p0);
        if (v3 == 0) {
            return;
        }
        String v6 = p1.getClickId();
        OSInAppMessageRedisplayStats v0 = p0.getRedisplayStats();
        boolean v0 = v0.isRedisplayEnabled();
        if (v0 != 0) {
            boolean v0 = p0.isClickAvailable(v6);
            if (v0 != 0) {
            } else {
            }
            if (0 == 0) {
                boolean v0 = this.clickedClickIds.contains(v6);
                if (v0 != 0) {
                    return;
                }
            }
            this.clickedClickIds.add(v6);
            p0.addClickId(v6);
            String v2 = OneSignal.getUserId();
            OSUtils v4 = new OSUtils();
            int v4 = v4.getDeviceType();
            boolean v7 = p1.isFirstClick();
            OSInAppMessageController$10 v9 = new OSInAppMessageController$10(this, v6, p0);
            this.inAppMessageRepository.sendIAMClick(OneSignal.appId, v2, v3, v4, p0.messageId, v6, v7, this.clickedClickIds, v9);
        }
    }

    private void fireRESTCallForPageChange(com.onesignal.OSInAppMessageInternal p0, com.onesignal.OSInAppMessagePage p1) {
        String v3 = this.variantIdForMessage(p0);
        if (v3 == 0) {
            return;
        }
        String v6 = p1.getPageId();
        StringBuilder p1 = new StringBuilder();
        p1.append(p0.messageId);
        p1.append(v6);
        String p1 = p1.toString();
        boolean v0 = this.viewedPageIds.contains(p1);
        if (v0 != 0) {
            StringBuilder p1 = new StringBuilder();
            p1.append("Already sent page impression for id: ");
            p1.append(v6);
            String p1 = p1.toString();
            this.logger.verbose(p1);
            return;
        }
        this.viewedPageIds.add(p1);
        String v2 = OneSignal.getUserId();
        OSUtils v4 = new OSUtils();
        int v4 = v4.getDeviceType();
        OSInAppMessageController$9 v8 = new OSInAppMessageController$9(this, p1);
        this.inAppMessageRepository.sendIAMPageImpression(OneSignal.appId, v2, v3, v4, this.logger.messageId, v6, this.viewedPageIds, v8);
    }

    private void fireTagCallForClick(com.onesignal.OSInAppMessageAction p0) {
        OSInAppMessageTag v0 = p0.getTags();
        if (v0 != 0) {
            OSInAppMessageTag p0 = p0.getTags();
            JSONObject v0 = p0.getTagsToAdd();
            if (v0 != 0) {
                JSONObject v0 = p0.getTagsToAdd();
                OneSignal.sendTags(v0);
            }
            JSONArray v0 = p0.getTagsToRemove();
            if (v0 != 0) {
                JSONArray p0 = p0.getTagsToRemove();
                OneSignal.deleteTags(p0, 0);
            }
        }
    }

    private void getTagsForLiquidTemplating(com.onesignal.OSInAppMessageInternal p0, boolean p1) {
        this.waitForTags = 0;
        if (p1 == 0) {
            boolean v0 = p0.getHasLiquid();
            if (v0 != 0) {
                this.waitForTags = 1;
                OSInAppMessageController$12 v0 = new OSInAppMessageController$12(this, p1, p0);
                OneSignal.getTags(v0);
            }
        }
    }

    private boolean hasMessageTriggerChanged(com.onesignal.OSInAppMessageInternal p0) {
        boolean v0 = this.triggerController.messageHasOnlyDynamicTriggers(p0);
        if (v0 != 0) {
            boolean p0 = p0.isDisplayedInSession();
            return (p0 ^ 1);
        }
        boolean v0 = (p0 ^ 1).isDisplayedInSession();
        if (v0 == 0) {
            boolean v0 = (p0 ^ 1).triggers.isEmpty();
            if (v0 != 0) {
            } else {
            }
            boolean p0 = (p0 ^ 1).isTriggerChanged();
            if (p0 == 0) {
                if (0 != 0) {
                } else {
                }
            }
            return 0;
        }
    }

    private void logInAppMessagePreviewActions(com.onesignal.OSInAppMessageAction p0) {
        OSInAppMessageTag v0 = p0.getTags();
        if (v0 != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Tags detected inside of the action click payload, ignoring because action came from IAM preview:: ");
            OSInAppMessageTag v2 = p0.getTags();
            String v2 = v2.toString();
            v1.append(v2);
            String v1 = v1.toString();
            this.logger.debug(v1);
        }
        List v0 = p0.getOutcomes();
        int v0 = v0.size();
        if (v0 > 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: ");
            List p0 = p0.getOutcomes();
            String p0 = p0.toString();
            v1.append(p0);
            String p0 = v1.toString();
            this.logger.debug(p0);
        }
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    private void makeRedisplayMessagesAvailableWithTriggers(java.util.Collection p0) {
        Iterator v0 = this.messages.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            boolean v2 = ((OSInAppMessageInternal) v1).isTriggerChanged();
            if (v2 != 0) { /* -> :cond_6 */ }
            boolean v2 = this.redisplayedInAppMessages.contains(((OSInAppMessageInternal) v1));
            if (v2 == 0) { /* -> :cond_6 */ }
            boolean v2 = this.triggerController.isTriggerOnMessage(((OSInAppMessageInternal) v1), p0);
            if (v2 == 0) { /* -> :cond_6 */ }
            StringBuilder v3 = new StringBuilder();
            v3.append("Trigger changed for message: ");
            String v4 = ((OSInAppMessageInternal) v1).toString();
            v3.append(v4);
            String v3 = v3.toString();
            this.logger.debug(v3);
            ((OSInAppMessageInternal) v1).setTriggerChanged(1);
            // loop back -> :goto_6
        }
    }

    private com.onesignal.OSInAppMessageContent parseMessageContentData(org.json.JSONObject p0, com.onesignal.OSInAppMessageInternal p1) {
        OSInAppMessageContent v0 = new OSInAppMessageContent(p0);
        Double p0 = v0.getDisplayDuration();
        double v1 = p0.doubleValue();
        p1.setDisplayDuration(v1, v2);
        return v0;
    }

    private void persistInAppMessage(com.onesignal.OSInAppMessageInternal p0) {
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        OSInAppMessageRedisplayStats v2 = p0.getRedisplayStats();
        v2.setLastDisplayTime((v0 / 1000), v1);
        OSInAppMessageRedisplayStats v0 = p0.getRedisplayStats();
        v0.incrementDisplayQuantity();
        p0.setTriggerChanged(0);
        p0.setDisplayedInSession(1);
        OSInAppMessageController$11 v0 = new OSInAppMessageController$11(this, p0);
        this.runRunnableOnThread(v0, "OS_IAM_DB_ACCESS");
        int v0 = this.redisplayedInAppMessages.indexOf(p0);
        if (v0 != -1) {
            this.redisplayedInAppMessages.set(v0, p0);
        } else {
            this.redisplayedInAppMessages.add(p0);
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("persistInAppMessageForRedisplay: ");
        String p0 = p0.toString();
        v1.append(p0);
        v1.append(" with msg array data: ");
        String p0 = this.redisplayedInAppMessages.toString();
        v1.append(p0);
        String p0 = v1.toString();
        this.logger.debug(p0);
    }

    private void processInAppMessageJson(org.json.JSONArray p0) {
        synchronized (OSInAppMessageController.LOCK) {
            try {
                ArrayList v1 = new ArrayList();
                int v3 = p0.length();
                if (0 < v3) {
                    JSONObject v3 = p0.getJSONObject(0);
                    OSInAppMessageInternal v4 = new OSInAppMessageInternal(v3);
                    if (v4.messageId != 0) {
                        v1.add(v4);
                    }
                    // loop back -> :goto_9
                }
                this.messages = v1;
            }
        }
        this.evaluateInAppMessages();
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    private void queueMessageForDisplay(com.onesignal.OSInAppMessageInternal p0) {
        synchronized (this.messageDisplayQueue) {
            try {
                boolean v1 = this.messageDisplayQueue.contains(p0);
                if (v1 == 0) {
                    this.messageDisplayQueue.add(p0);
                    StringBuilder v2 = new StringBuilder();
                    v2.append("In app message with id: ");
                    v2.append(p0.messageId);
                    v2.append(", added to the queue");
                    String p0 = v2.toString();
                    this.logger.debug(p0);
                }
                this.attemptToShowInAppMessage();
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    private void resetRedisplayMessagesBySession() {
        Iterator v0 = this.redisplayedInAppMessages.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((OSInAppMessageInternal) v1).setDisplayedInSession(0);
            // loop back -> :goto_6
        }
    }

    private void setDataForRedisplay(com.onesignal.OSInAppMessageInternal p0) {
        boolean v0 = this.dismissedMessages.contains(p0.messageId);
        int v1 = this.redisplayedInAppMessages.indexOf(p0);
        if (v0 != 0) {
            if (v1 != -1) {
                Object v0 = this.redisplayedInAppMessages.get(v1);
                OSInAppMessageRedisplayStats v1 = p0.getRedisplayStats();
                OSInAppMessageRedisplayStats v2 = ((OSInAppMessageInternal) v0).getRedisplayStats();
                v1.setDisplayStats(v2);
                boolean v0 = ((OSInAppMessageInternal) v0).isDisplayedInSession();
                p0.setDisplayedInSession(v0);
                boolean v0 = this.hasMessageTriggerChanged(p0);
                StringBuilder v2 = new StringBuilder();
                v2.append("setDataForRedisplay: ");
                String v3 = p0.toString();
                v2.append(v3);
                v2.append(" triggerHasChanged: ");
                v2.append(v0);
                String v2 = v2.toString();
                this.logger.debug(v2);
                if (v0 != 0) {
                    OSInAppMessageRedisplayStats v0 = p0.getRedisplayStats();
                    boolean v0 = v0.isDelayTimeSatisfied();
                    if (v0 != 0) {
                        OSInAppMessageRedisplayStats v0 = p0.getRedisplayStats();
                        boolean v0 = v0.shouldDisplayAgain();
                        if (v0 != 0) {
                            StringBuilder v1 = new StringBuilder();
                            v1.append("setDataForRedisplay message available for redisplay: ");
                            v1.append(p0.messageId);
                            String v1 = v1.toString();
                            this.logger.debug(v1);
                            this.dismissedMessages.remove(p0.messageId);
                            this.impressionedMessages.remove(p0.messageId);
                            this.viewedPageIds.clear();
                            this.inAppMessageRepository.saveViewPageImpressionedIds(this.viewedPageIds);
                            p0.clearClickIds();
                        }
                    }
                }
            }
        }
    }

    private boolean shouldWaitForPromptsBeforeDismiss() {
        if (this.currentPrompt != 0) {
        } else {
        }
        return 0;
    }

    // Signature: (Lcom/onesignal/OSInAppMessageInternal;Ljava/util/List<Lcom/onesignal/OSInAppMessagePrompt;>;)V
    private void showAlertDialogMessage(com.onesignal.OSInAppMessageInternal p0, java.util.List p1) {
        String v0 = OneSignal.appContext.getString(R$string.location_permission_missing_title);
        String v1 = OneSignal.appContext.getString(R$string.location_permission_missing_message);
        Activity v3 = OneSignal.getCurrentActivity();
        AlertDialog$Builder v2 = new AlertDialog$Builder(v3);
        AlertDialog$Builder v0 = v2.setTitle(v0);
        AlertDialog$Builder v0 = v0.setMessage(v1);
        OSInAppMessageController$7 v1 = new OSInAppMessageController$7(this, p0, p1);
        AlertDialog$Builder p0 = v0.setPositiveButton(17039370, v1);
        p0.show();
    }

    // Signature: (Lcom/onesignal/OSInAppMessageInternal;Ljava/util/List<Lcom/onesignal/OSInAppMessagePrompt;>;)V
    private void showMultiplePrompts(com.onesignal.OSInAppMessageInternal p0, java.util.List p1) {
        Iterator v0 = p1.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            boolean v2 = ((OSInAppMessagePrompt) v1).hasPrompted();
            if (v2 != 0) { /* -> :cond_4 */ }
            this.currentPrompt = ((OSInAppMessagePrompt) v1);
        }
        if (this.currentPrompt != 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("IAM prompt to handle: ");
            String v2 = this.currentPrompt.toString();
            v1.append(v2);
            String v1 = v1.toString();
            this.logger.debug(v1);
            this.currentPrompt.setPrompted(1);
            OSInAppMessageController$6 v1 = new OSInAppMessageController$6(this, p0, p1);
            this.currentPrompt.handlePrompt(v1);
        } else {
            StringBuilder v0 = new StringBuilder();
            v0.append("No IAM prompt to handle, dismiss message: ");
            v0.append(p0.messageId);
            String v0 = v0.toString();
            this.logger.debug(v0);
            this.messageWasDismissed(p0);
        }
    }

    private String variantIdForMessage(com.onesignal.OSInAppMessageInternal p0) {
        String v0 = this.languageContext.getLanguage();
        Iterator v1 = OSInAppMessageController.PREFERRED_VARIANT_ORDER.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            boolean v3 = p0.variants.containsKey(((String) v2));
            if (v3 == 0) {
                // loop back -> :goto_c
            }
            Object p0 = p0.variants.get(((String) v2));
            boolean v1 = ((HashMap) p0).containsKey(v0);
            if (v1 != 0) {
                Object p0 = ((HashMap) p0).get(v0);
                return ((String) p0);
            }
            Object p0 = ((String) p0).get("default");
            return ((String) p0);
        }
        return 0;
    }

    // Signature: (Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)V
    void addTriggers(java.util.Map p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Triggers added: ");
        String v2 = p0.toString();
        v1.append(v2);
        String v1 = v1.toString();
        this.logger.debug(v1);
        this.triggerController.addTriggers(p0);
        boolean v0 = this.shouldRunTaskThroughQueue();
        if (v0 != 0) {
            OSInAppMessageController$16 v1 = new OSInAppMessageController$16(this, p0);
            this.taskController.addTaskToQueue(v1);
        } else {
            Set p0 = p0.keySet();
            this.checkRedisplayMessagesAndEvaluate(p0);
        }
    }

    void cleanCachedInAppMessages() {
        OSInAppMessageController$15 v0 = new OSInAppMessageController$15(this);
        this.runRunnableOnThread(v0, "OS_IAM_DB_ACCESS");
    }

    void displayPreviewMessage(String p0) {
        this.inAppMessageShowing = 1;
        OSInAppMessageInternal v1 = new OSInAppMessageInternal(1);
        this.getTagsForLiquidTemplating(v1, 1);
        OSInAppMessageController$14 v3 = new OSInAppMessageController$14(this, v1);
        this.inAppMessageRepository.getIAMPreviewData(OneSignal.appId, p0, v3);
    }

    void executeRedisplayIAMDataDependantTask(Runnable p0) {
        synchronized (OSInAppMessageController.LOCK) {
            try {
                boolean v1 = this.shouldRunTaskThroughQueue();
                if (v1 != 0) {
                    this.logger.debug("Delaying task due to redisplay data not retrieved yet");
                    this.taskController.addTaskToQueue(p0);
                } else {
                    p0.run();
                }
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    com.onesignal.OSInAppMessageInternal getCurrentDisplayedInAppMessage() {
        if (this.inAppMessageShowing != 0) {
            Object v0 = this.messageDisplayQueue.get(0);
        } else {
        }
        return 0;
    }

    // Signature: ()Ljava/util/ArrayList<Lcom/onesignal/OSInAppMessageInternal;>;
    public java.util.ArrayList getInAppMessageDisplayQueue() {
        return this.messageDisplayQueue;
    }

    com.onesignal.OSInAppMessageRepository getInAppMessageRepository(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSLogger p1, com.onesignal.OSSharedPreferences p2) {
        if (this.inAppMessageRepository == 0) {
            OSInAppMessageRepository v0 = new OSInAppMessageRepository(p0, p1, p2);
            this.inAppMessageRepository = v0;
        }
        return this.inAppMessageRepository;
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSInAppMessageInternal;>;
    public java.util.List getRedisplayedInAppMessages() {
        return this.redisplayedInAppMessages;
    }

    Object getTriggerValue(String p0) {
        Object p0 = this.triggerController.getTriggerValue(p0);
        return p0;
    }

    // Signature: ()Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;
    java.util.Map getTriggers() {
        ConcurrentHashMap v1 = this.triggerController.getTriggers();
        HashMap v0 = new HashMap(v1);
        return v0;
    }

    boolean inAppMessagingEnabled() {
        return this.inAppMessagingEnabled;
    }

    protected void initRedisplayData() {
        OSInAppMessageController$2 v0 = new OSInAppMessageController$2(this);
        this.taskController.addTaskToQueue(v0);
        this.taskController.startPendingTasks();
    }

    void initWithCachedInAppMessages() {
        boolean v0 = this.messages.isEmpty();
        if (v0 == 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("initWithCachedInAppMessages with already in memory messages: ");
            v1.append(this.messages);
            String v1 = v1.toString();
            this.logger.debug(v1);
            return;
        }
        String v0 = this.inAppMessageRepository.getSavedIAMs();
        StringBuilder v2 = new StringBuilder();
        v2.append("initWithCachedInAppMessages: ");
        v2.append(v0);
        String v2 = v2.toString();
        this.logger.debug(v2);
        if (v0 != 0) {
            boolean v1 = v0.isEmpty();
            if (v1 != 0) {
            } else {
                synchronized (OSInAppMessageController.LOCK) {
                    try {
                        boolean v2 = this.messages.isEmpty();
                    }
                    if (v2 == 0) {
                        try {
                        }
                        return;
                    }
                    try {
                        JSONArray v2 = new JSONArray(v0);
                        this.processInAppMessageJson(v2);
                    }
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (JSONException e) {
                                catch (JSONException e) {
                                try {
                                e.printStackTrace();
                                }
                                return;
                                }
                                }
                                throw e;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    boolean isInAppMessageShowing() {
        return this.inAppMessageShowing;
    }

    public void messageDynamicTriggerCompleted(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("messageDynamicTriggerCompleted called with triggerId: ");
        v1.append(p0);
        String v1 = v1.toString();
        this.logger.debug(v1);
        HashSet v0 = new HashSet();
        v0.add(p0);
        this.makeRedisplayMessagesAvailableWithTriggers(v0);
    }

    public void messageTriggerConditionChanged() {
        this.logger.debug("messageTriggerConditionChanged called");
        this.evaluateInAppMessages();
    }

    void messageWasDismissed(com.onesignal.OSInAppMessageInternal p0) {
        this.messageWasDismissed(p0, 0);
    }

    void messageWasDismissed(com.onesignal.OSInAppMessageInternal p0, boolean p1) {
        if (p0.isPreview == 0) {
            this.dismissedMessages.add(p0.messageId);
            if (p1 == 0) {
                this.inAppMessageRepository.saveDismissedMessagesId(this.dismissedMessages);
                Date p1 = new Date();
                this.lastTimeInAppDismissed = p1;
                this.persistInAppMessage(p0);
            }
            StringBuilder v0 = new StringBuilder();
            v0.append("OSInAppMessageController messageWasDismissed dismissedMessages: ");
            String v1 = this.dismissedMessages.toString();
            v0.append(v1);
            String v0 = v0.toString();
            this.logger.debug(v0);
        }
        boolean p1 = this.shouldWaitForPromptsBeforeDismiss();
        if (p1 == 0) {
            this.onMessageDidDismiss(p0);
        }
        this.dismissCurrentMessage(p0);
    }

    void onMessageActionOccurredOnMessage(com.onesignal.OSInAppMessageInternal p0, org.json.JSONObject p1) {
        OSInAppMessageAction v0 = new OSInAppMessageAction(p1);
        boolean p1 = p0.takeActionAsUnique();
        v0.setFirstClick(p1);
        this.firePublicClickHandler(p0.messageId, v0);
        List p1 = v0.getPrompts();
        this.beginProcessingPrompts(p0, p1);
        this.fireClickAction(v0);
        this.fireRESTCallForClick(p0, v0);
        this.fireTagCallForClick(v0);
        List p1 = v0.getOutcomes();
        this.fireOutcomesForClick(p0.messageId, p1);
    }

    void onMessageActionOccurredOnPreview(com.onesignal.OSInAppMessageInternal p0, org.json.JSONObject p1) {
        OSInAppMessageAction v0 = new OSInAppMessageAction(p1);
        boolean p1 = p0.takeActionAsUnique();
        v0.setFirstClick(p1);
        this.firePublicClickHandler(p0.messageId, v0);
        List p1 = v0.getPrompts();
        this.beginProcessingPrompts(p0, p1);
        this.fireClickAction(v0);
        this.logInAppMessagePreviewActions(v0);
    }

    void onMessageDidDismiss(com.onesignal.OSInAppMessageInternal p0) {
        if (this.inAppMessageLifecycleHandler == 0) {
            this.logger.verbose("OSInAppMessageController onMessageDidDismiss: inAppMessageLifecycleHandler is null");
            return;
        }
        "OSInAppMessageController onMessageDidDismiss: inAppMessageLifecycleHandler is null".onDidDismissInAppMessage(this.logger);
    }

    void onMessageDidDisplay(com.onesignal.OSInAppMessageInternal p0) {
        if (this.inAppMessageLifecycleHandler == 0) {
            this.logger.verbose("OSInAppMessageController onMessageDidDisplay: inAppMessageLifecycleHandler is null");
            return;
        }
        "OSInAppMessageController onMessageDidDisplay: inAppMessageLifecycleHandler is null".onDidDisplayInAppMessage(this.logger);
    }

    void onMessageWasShown(com.onesignal.OSInAppMessageInternal p0) {
        this.onMessageDidDisplay(p0);
        if (p0.isPreview != 0) {
            return;
        }
        boolean v0 = this.impressionedMessages.contains(p0.messageId);
        if (v0 != 0) {
            return;
        }
        this.impressionedMessages.add(p0.messageId);
        String v5 = this.variantIdForMessage(p0);
        if (v5 == 0) {
            return;
        }
        String v4 = OneSignal.getUserId();
        OSUtils v0 = new OSUtils();
        int v6 = v0.getDeviceType();
        OSInAppMessageController$5 v9 = new OSInAppMessageController$5(this, p0);
        this.inAppMessageRepository.sendIAMImpression(OneSignal.appId, v4, v5, v6, p0.messageId, this.impressionedMessages, v9);
    }

    void onMessageWillDismiss(com.onesignal.OSInAppMessageInternal p0) {
        if (this.inAppMessageLifecycleHandler == 0) {
            this.logger.verbose("OSInAppMessageController onMessageWillDismiss: inAppMessageLifecycleHandler is null");
            return;
        }
        "OSInAppMessageController onMessageWillDismiss: inAppMessageLifecycleHandler is null".onWillDismissInAppMessage(this.logger);
    }

    void onMessageWillDisplay(com.onesignal.OSInAppMessageInternal p0) {
        if (this.inAppMessageLifecycleHandler == 0) {
            this.logger.verbose("OSInAppMessageController onMessageWillDisplay: inAppMessageLifecycleHandler is null");
            return;
        }
        "OSInAppMessageController onMessageWillDisplay: inAppMessageLifecycleHandler is null".onWillDisplayInAppMessage(this.logger);
    }

    void onPageChanged(com.onesignal.OSInAppMessageInternal p0, org.json.JSONObject p1) {
        OSInAppMessagePage v0 = new OSInAppMessagePage(p1);
        if (p0.isPreview != 0) {
            return;
        }
        this.fireRESTCallForPageChange(p0, v0);
    }

    void receivedInAppMessageJson(org.json.JSONArray p0) {
        String v1 = p0.toString();
        this.inAppMessageRepository.saveIAMs(v1);
        OSInAppMessageController$3 v0 = new OSInAppMessageController$3(this, p0);
        this.executeRedisplayIAMDataDependantTask(v0);
    }

    // Signature: (Ljava/util/Collection<Ljava/lang/String;>;)V
    void removeTriggersForKeys(java.util.Collection p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Triggers key to remove: ");
        String v2 = p0.toString();
        v1.append(v2);
        String v1 = v1.toString();
        this.logger.debug(v1);
        this.triggerController.removeTriggersForKeys(p0);
        boolean v0 = this.shouldRunTaskThroughQueue();
        if (v0 != 0) {
            OSInAppMessageController$17 v1 = new OSInAppMessageController$17(this, p0);
            this.taskController.addTaskToQueue(v1);
        } else {
            this.checkRedisplayMessagesAndEvaluate(p0);
        }
    }

    void resetSessionLaunchTime() {
        OSDynamicTriggerController.resetSessionLaunchTime();
    }

    void setInAppMessageLifecycleHandler(com.onesignal.OSInAppMessageLifecycleHandler p0) {
        this.inAppMessageLifecycleHandler = p0;
    }

    void setInAppMessagingEnabled(boolean p0) {
        this.inAppMessagingEnabled = p0;
        if (p0 != 0) {
            this.evaluateInAppMessages();
        }
    }

    boolean shouldRunTaskThroughQueue() {
        synchronized (OSInAppMessageController.LOCK) {
            try {
                if (this.redisplayedInAppMessages == 0) {
                    boolean v1 = this.taskController.shouldRunTaskThroughQueue();
                    if (v1 != 0) {
                    } else {
                    }
                    return 0;
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }
    }

    public void systemConditionChanged() {
        this.attemptToShowInAppMessage();
    }

    String taggedHTMLString(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append(p0);
        new Object[][1][0] = this.userTagsString;
        String p0 = String.format("\n\n<script>\n    setPlayerTags(%s);\n</script>", new Object[][1]);
        v1.append(p0);
        String p0 = v1.toString();
        return p0;
    }

    // === Inner / Anonymous Class: OSInAppMessageController$1 ===
    // Source file: SourceFile
    // Generic Signature: Ljava/util/ArrayList<Ljava/lang/String;>;
    class OSInAppMessageController$1 extends java.util.ArrayList {
        OSInAppMessageController$1() {
            super();
            this.add("android");
            this.add("app");
            this.add("all");
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$10 ===
    // Source file: SourceFile
    class OSInAppMessageController$10 implements com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse {
        final com.onesignal.OSInAppMessageController this$0;
        final String val$clickId;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$10(com.onesignal.OSInAppMessageController p0, String p1, com.onesignal.OSInAppMessageInternal p2) {
            this.this$0 = p0;
            this.val$clickId = p1;
            this.val$message = p2;
            super();
        }

        public void onFailure(String p0) {
            Set p0 = OSInAppMessageController.access$1200(this.this$0);
            p0.remove(this.val$clickId);
            this.val$message.removeClickId(this.val$clickId);
        }

        public void onSuccess(String p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$11 ===
    // Source file: SourceFile
    class OSInAppMessageController$11 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$11(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
            this.this$0 = p0;
            this.val$message = p1;
            super();
        }

        public void run() {
            this.run();
            OSInAppMessageRepository v0 = OSInAppMessageController.access$200(this.this$0);
            v0.saveInAppMessage(this.val$message);
            OSInAppMessageRepository v0 = OSInAppMessageController.access$200(this.this$0);
            v0.saveLastTimeInAppDismissed(this.this$0.lastTimeInAppDismissed);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$12 ===
    // Source file: SourceFile
    class OSInAppMessageController$12 implements com.onesignal.OneSignal$OSGetTagsHandler {
        final com.onesignal.OSInAppMessageController this$0;
        final boolean val$isPreview;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$12(com.onesignal.OSInAppMessageController p0, boolean p1, com.onesignal.OSInAppMessageInternal p2) {
            this.this$0 = p0;
            this.val$isPreview = p1;
            this.val$message = p2;
            super();
        }

        public void tagsAvailable(org.json.JSONObject p0) {
            OSInAppMessageController.access$1302(this.this$0, 0);
            if (p0 != 0) {
                String p0 = p0.toString();
                OSInAppMessageController.access$1402(this.this$0, p0);
            }
            OSInAppMessageContent p0 = OSInAppMessageController.access$1500(this.this$0);
            if (p0 != 0) {
                if (this.val$isPreview == 0) {
                    OSSessionManager p0 = OneSignal.getSessionManager();
                    p0.onInAppMessageReceived(this.val$message.messageId);
                }
                OSInAppMessageContent p0 = OSInAppMessageController.access$1500(this.this$0);
                OSInAppMessageContent v1 = OSInAppMessageController.access$1500(this.this$0);
                String v1 = v1.getContentHtml();
                String v0 = this.this$0.taggedHTMLString(v1);
                p0.setContentHtml(v0);
                OSInAppMessageContent v0 = OSInAppMessageController.access$1500(this.this$0);
                WebViewManager.showMessageContent(this.val$message, v0);
                OSInAppMessageController.access$1502(this.this$0, 0);
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$13 ===
    // Source file: SourceFile
    class OSInAppMessageController$13 implements com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$13(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
            this.this$0 = p0;
            this.val$message = p1;
            super();
        }

        public void onFailure(String p0) {
            OSInAppMessageController.access$1702(this.this$0, 0);
            try {
                JSONObject v0 = new JSONObject(p0);
                boolean p0 = v0.getBoolean("retry");
                if (p0 != 0) {
                    OSInAppMessageController.access$1800(this.this$0, this.val$message);
                } else {
                    this.this$0.messageWasDismissed(this.val$message, 1);
                }
                catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        public void onSuccess(String p0) {
            try {
                JSONObject v0 = new JSONObject(p0);
                OSInAppMessageContent p0 = OSInAppMessageController.access$1600(this.this$0, v0, this.val$message);
                String v0 = p0.getContentHtml();
                if (v0 == 0) {
                    OSLogger p0 = OSInAppMessageController.access$300(this.this$0);
                    p0.debug("displayMessage:OnSuccess: No HTML retrieved from loadMessageContent");
                    return;
                }
                boolean v0 = OSInAppMessageController.access$1300(this.this$0);
                if (v0 != 0) {
                    OSInAppMessageController.access$1502(this.this$0, p0);
                    return;
                }
                OSSessionManager v0 = OneSignal.getSessionManager();
                v0.onInAppMessageReceived(this.val$message.messageId);
                this.this$0.onMessageWillDisplay(this.val$message);
                String v1 = p0.getContentHtml();
                String v0 = this.this$0.taggedHTMLString(v1);
                p0.setContentHtml(v0);
                WebViewManager.showMessageContent(this.val$message, p0);
            }
            catch (JSONException e) {
                e.printStackTrace();
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$14 ===
    // Source file: SourceFile
    class OSInAppMessageController$14 implements com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$14(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
            this.this$0 = p0;
            this.val$message = p1;
            super();
        }

        public void onFailure(String p0) {
            OSInAppMessageController.access$1900(this.this$0, 0);
        }

        public void onSuccess(String p0) {
            try {
                JSONObject v0 = new JSONObject(p0);
                OSInAppMessageContent p0 = OSInAppMessageController.access$1600(this.this$0, v0, this.val$message);
                String v0 = p0.getContentHtml();
                if (v0 == 0) {
                    OSLogger p0 = OSInAppMessageController.access$300(this.this$0);
                    p0.debug("displayPreviewMessage:OnSuccess: No HTML retrieved from loadMessageContent");
                    return;
                }
                boolean v0 = OSInAppMessageController.access$1300(this.this$0);
                if (v0 != 0) {
                    OSInAppMessageController.access$1502(this.this$0, p0);
                    return;
                }
                this.this$0.onMessageWillDisplay(this.val$message);
                String v1 = p0.getContentHtml();
                String v0 = this.this$0.taggedHTMLString(v1);
                p0.setContentHtml(v0);
                WebViewManager.showMessageContent(this.val$message, p0);
            }
            catch (JSONException e) {
                e.printStackTrace();
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$15 ===
    // Source file: SourceFile
    class OSInAppMessageController$15 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSInAppMessageController this$0;

        OSInAppMessageController$15(com.onesignal.OSInAppMessageController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            this.run();
            OSInAppMessageRepository v0 = OSInAppMessageController.access$200(this.this$0);
            v0.cleanCachedInAppMessages();
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$16 ===
    // Source file: SourceFile
    class OSInAppMessageController$16 implements Runnable {
        final com.onesignal.OSInAppMessageController this$0;
        final java.util.Map val$newTriggers;

        OSInAppMessageController$16(com.onesignal.OSInAppMessageController p0, java.util.Map p1) {
            this.this$0 = p0;
            this.val$newTriggers = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OSInAppMessageController.access$300(this.this$0);
            v0.debug("Delaying addTriggers due to redisplay data not retrieved yet");
            Set v1 = this.val$newTriggers.keySet();
            OSInAppMessageController.access$2000(this.this$0, v1);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$17 ===
    // Source file: SourceFile
    class OSInAppMessageController$17 implements Runnable {
        final com.onesignal.OSInAppMessageController this$0;
        final java.util.Collection val$keys;

        OSInAppMessageController$17(com.onesignal.OSInAppMessageController p0, java.util.Collection p1) {
            this.this$0 = p0;
            this.val$keys = p1;
            super();
        }

        public void run() {
            OSLogger v0 = OSInAppMessageController.access$300(this.this$0);
            v0.debug("Delaying removeTriggersForKeys due to redisplay data not retrieved yet");
            OSInAppMessageController.access$2000(this.this$0, this.val$keys);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$2 ===
    // Source file: SourceFile
    class OSInAppMessageController$2 extends com.onesignal.BackgroundRunnable {
        final com.onesignal.OSInAppMessageController this$0;

        OSInAppMessageController$2(com.onesignal.OSInAppMessageController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            this.run();
            Object v0 = OSInAppMessageController.access$000();
            synchronized (v0) {
                try {
                    OSInAppMessageRepository v2 = OSInAppMessageController.access$200(this.this$0);
                    List v2 = v2.getCachedInAppMessages();
                    OSInAppMessageController.access$102(this.this$0, v2);
                    OSLogger v1 = OSInAppMessageController.access$300(this.this$0);
                    StringBuilder v2 = new StringBuilder();
                    v2.append("Retrieved IAMs from DB redisplayedInAppMessages: ");
                    List v3 = OSInAppMessageController.access$100(this.this$0);
                    String v3 = v3.toString();
                    v2.append(v3);
                    String v2 = v2.toString();
                    v1.debug(v2);
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$3 ===
    // Source file: SourceFile
    class OSInAppMessageController$3 implements Runnable {
        final com.onesignal.OSInAppMessageController this$0;
        final org.json.JSONArray val$json;

        OSInAppMessageController$3(com.onesignal.OSInAppMessageController p0, org.json.JSONArray p1) {
            this.this$0 = p0;
            this.val$json = p1;
            super();
        }

        public void run() {
            OSInAppMessageController.access$400(this.this$0);
            try {
                OSInAppMessageController.access$500(this.this$0, this.val$json);
            }
            catch (JSONException e) {
                OSLogger v1 = OSInAppMessageController.access$300(this.this$0);
                v1.error("ERROR processing InAppMessageJson JSON Response.", e);
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$4 ===
    // Source file: SourceFile
    class OSInAppMessageController$4 implements Runnable {
        final com.onesignal.OSInAppMessageController this$0;

        OSInAppMessageController$4(com.onesignal.OSInAppMessageController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            OSLogger v0 = OSInAppMessageController.access$300(this.this$0);
            v0.debug("Delaying evaluateInAppMessages due to redisplay data not retrieved yet");
            OSInAppMessageController.access$600(this.this$0);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$5 ===
    // Source file: SourceFile
    class OSInAppMessageController$5 implements com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$message;

        OSInAppMessageController$5(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1) {
            this.this$0 = p0;
            this.val$message = p1;
            super();
        }

        public void onFailure(String p0) {
            Set p0 = OSInAppMessageController.access$700(this.this$0);
            p0.remove(this.val$message.messageId);
        }

        public void onSuccess(String p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$6 ===
    // Source file: SourceFile
    class OSInAppMessageController$6 implements com.onesignal.OneSignal$OSPromptActionCompletionCallback {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$inAppMessage;
        final java.util.List val$prompts;

        OSInAppMessageController$6(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1, java.util.List p2) {
            this.this$0 = p0;
            this.val$inAppMessage = p1;
            this.val$prompts = p2;
            super();
        }

        public void onCompleted(com.onesignal.OneSignal$PromptActionResult p0) {
            OSInAppMessageController.access$802(this.this$0, 0);
            OSLogger v0 = OSInAppMessageController.access$300(this.this$0);
            StringBuilder v1 = new StringBuilder();
            v1.append("IAM prompt to handle finished with result: ");
            v1.append(p0);
            String v1 = v1.toString();
            v0.debug(v1);
            if (this.val$inAppMessage.isPreview != 0) {
                if (p0 == OneSignal$PromptActionResult.LOCATION_PERMISSIONS_MISSING_MANIFEST) {
                    OSInAppMessageController.access$900(this.this$0, this.val$inAppMessage, this.val$prompts);
                } else {
                    OSInAppMessageController.access$1000(this.this$0, this.val$inAppMessage, this.val$prompts);
                }
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$7 ===
    // Source file: SourceFile
    class OSInAppMessageController$7 implements android.content.DialogInterface$OnClickListener {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageInternal val$inAppMessage;
        final java.util.List val$prompts;

        OSInAppMessageController$7(com.onesignal.OSInAppMessageController p0, com.onesignal.OSInAppMessageInternal p1, java.util.List p2) {
            this.this$0 = p0;
            this.val$inAppMessage = p1;
            this.val$prompts = p2;
            super();
        }

        public void onClick(android.content.DialogInterface p0, int p1) {
            OSInAppMessageController.access$1000(this.this$0, this.val$inAppMessage, this.val$prompts);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$8 ===
    // Source file: SourceFile
    class OSInAppMessageController$8 implements Runnable {
        final com.onesignal.OSInAppMessageController this$0;
        final com.onesignal.OSInAppMessageAction val$action;
        final String val$messageId;

        OSInAppMessageController$8(com.onesignal.OSInAppMessageController p0, String p1, com.onesignal.OSInAppMessageAction p2) {
            this.this$0 = p0;
            this.val$messageId = p1;
            this.val$action = p2;
            super();
        }

        public void run() {
            OSSessionManager v0 = OneSignal.getSessionManager();
            v0.onDirectInfluenceFromIAMClick(this.val$messageId);
            OneSignal.inAppMessageClickHandler.inAppMessageClicked(this.val$action);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageController$9 ===
    // Source file: SourceFile
    class OSInAppMessageController$9 implements com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse {
        final com.onesignal.OSInAppMessageController this$0;
        final String val$messagePrefixedPageId;

        OSInAppMessageController$9(com.onesignal.OSInAppMessageController p0, String p1) {
            this.this$0 = p0;
            this.val$messagePrefixedPageId = p1;
            super();
        }

        public void onFailure(String p0) {
            Set p0 = OSInAppMessageController.access$1100(this.this$0);
            p0.remove(this.val$messagePrefixedPageId);
        }

        public void onSuccess(String p0) {
            return;
        }

    }
}
