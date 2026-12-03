package com.onesignal;

import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import com.onesignal.outcomes.data.OSOutcomeEventsFactory;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import com.onesignal.outcomes.domain.OSOutcomeEventsRepository;
import com.onesignal.outcomes.domain.OSOutcomeSource;
import com.onesignal.outcomes.domain.OSOutcomeSourceBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

// Source file: SourceFile
class OSOutcomeEventsController {
    private static final String OS_DELETE_CACHED_UNIQUE_OUTCOMES_NOTIFICATIONS_THREAD;
    private static final String OS_SAVE_OUTCOMES;
    private static final String OS_SAVE_UNIQUE_OUTCOME_NOTIFICATIONS;
    private static final String OS_SEND_SAVED_OUTCOMES;
    private final com.onesignal.OSSessionManager osSessionManager;
    private final com.onesignal.outcomes.data.OSOutcomeEventsFactory outcomeEventsFactory;
    private java.util.Set unattributedUniqueOutcomeEventsSentOnSession;

    public OSOutcomeEventsController(com.onesignal.OSSessionManager p0, com.onesignal.outcomes.data.OSOutcomeEventsFactory p1) {
        super();
        this.osSessionManager = p0;
        this.outcomeEventsFactory = p1;
        this.initUniqueOutcomeEventsSentSets();
    }

    static com.onesignal.outcomes.data.OSOutcomeEventsFactory access$000(com.onesignal.OSOutcomeEventsController p0) {
        return p0.outcomeEventsFactory;
    }

    static void access$100(com.onesignal.OSOutcomeEventsController p0, com.onesignal.outcomes.domain.OSOutcomeEventParams p1) {
        p0.sendSavedOutcomeEvent(p1);
    }

    static void access$200(com.onesignal.OSOutcomeEventsController p0, com.onesignal.outcomes.domain.OSOutcomeEventParams p1) {
        p0.saveUniqueOutcome(p1);
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    private java.util.List getUniqueIds(String p0, java.util.List p1) {
        OSOutcomeEventsRepository v0 = this.outcomeEventsFactory.getRepository();
        List p0 = v0.getNotCachedUniqueOutcome(p0, p1);
        int p1 = p0.size();
        if (p1 > 0) {
        } else {
        }
        return 0;
    }

    private void initUniqueOutcomeEventsSentSets() {
        Set v0 = OSUtils.newConcurrentSet();
        this.unattributedUniqueOutcomeEventsSentOnSession = v0;
        OSOutcomeEventsRepository v0 = this.outcomeEventsFactory.getRepository();
        Set v0 = v0.getUnattributedUniqueOutcomeEventsSent();
        if (v0 != 0) {
            this.unattributedUniqueOutcomeEventsSentOnSession = v0;
        }
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
    private java.util.List removeDisabledInfluences(java.util.List p0) {
        ArrayList v0 = new ArrayList(p0);
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            OSInfluenceType v2 = ((OSInfluence) v1).getInfluenceType();
            boolean v2 = v2.isDisabled();
            if (v2 == 0) { /* -> :cond_9 */ }
            StringBuilder v3 = new StringBuilder();
            v3.append("Outcomes disabled for channel: ");
            OSInfluenceChannel v4 = ((OSInfluence) v1).getInfluenceChannel();
            String v4 = v4.toString();
            v3.append(v4);
            String v3 = v3.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v3);
            v0.remove(((OSInfluence) v1));
            // loop back -> :goto_9
        }
        return v0;
    }

    private void saveAttributedUniqueOutcomeNotifications(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        OSOutcomeEventsController$5 v1 = new OSOutcomeEventsController$5(this, p0);
        Thread v0 = new Thread(v1, "OS_SAVE_UNIQUE_OUTCOME_NOTIFICATIONS");
        v0.start();
    }

    private void saveUnattributedUniqueOutcomeEvents() {
        OSOutcomeEventsRepository v0 = this.outcomeEventsFactory.getRepository();
        v0.saveUnattributedUniqueOutcomeEventsSent(this.unattributedUniqueOutcomeEventsSentOnSession);
    }

    private void saveUniqueOutcome(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        boolean v0 = p0.isUnattributed();
        if (v0 != 0) {
            this.saveUnattributedUniqueOutcomeEvents();
        } else {
            this.saveAttributedUniqueOutcomeNotifications(p0);
        }
    }

    // Signature: (Ljava/lang/String;FLjava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;Lcom/onesignal/OneSignal$OutcomeCallback;)V
    private void sendAndCreateOutcomeEvent(String p0, float p1, java.util.List p2, com.onesignal.OneSignal$OutcomeCallback p3) {
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        OSUtils v0 = new OSUtils();
        int v8 = v0.getDeviceType();
        Iterator v0 = p2.iterator();
        boolean v11 = v0.hasNext();
        if (v11 != 0) {
            Object v11 = v0.next();
            OSInfluenceType v13 = ((OSInfluence) v11).getInfluenceType();
            int v13 = v13.ordinal();
            if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v13] != 1) {
                if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v13] != 2) {
                    if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v13] != 3) {
                        if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v13] != 4) {
                            // loop back -> :goto_23
                        }
                        StringBuilder v2 = new StringBuilder();
                        v2.append("Outcomes disabled for channel: ");
                        OSInfluenceChannel v4 = ((OSInfluence) v11).getInfluenceChannel();
                        v2.append(v4);
                        String v2 = v2.toString();
                        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, v2);
                        if (p3 != 0) {
                            p3.onSuccess(0);
                        }
                        return;
                    }
                    // loop back -> :goto_23
                }
                if (0 == 0) {
                    OSOutcomeSourceBody v10 = new OSOutcomeSourceBody();
                }
                OSOutcomeSourceBody v10 = this.setSourceChannelIds(((OSInfluence) v11), v10);
                // loop back -> :goto_23
            }
            if (0 == 0) {
                OSOutcomeSourceBody v6 = new OSOutcomeSourceBody();
            }
            OSOutcomeSourceBody v6 = this.setSourceChannelIds(((OSInfluence) v11), v6);
            // loop back -> :goto_23
        }
        if (v6 == 0) {
            if (v10 == 0) {
                if (4 == 0) {
                    OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, "Outcomes disabled for all channels");
                    if (p3 != 0) {
                        p3.onSuccess(0);
                    }
                    return;
                }
            }
        }
        OSOutcomeSource v12 = new OSOutcomeSource(v6, v10);
        new OSOutcomeEventParams().<init>(p0, v12, p1, 0, v15);
        new OSOutcomeEventsController$4().<init>(this, new OSOutcomeEventParams(), p3, v4, v5, p0);
        OSOutcomeEventsRepository v0 = this.outcomeEventsFactory.getRepository();
        v0.requestMeasureOutcomeEvent(OneSignal.appId, v8, new OSOutcomeEventParams(), new OSOutcomeEventsController$4());
    }

    private void sendSavedOutcomeEvent(com.onesignal.outcomes.domain.OSOutcomeEventParams p0) {
        OSUtils v0 = new OSUtils();
        int v0 = v0.getDeviceType();
        OSOutcomeEventsController$3 v2 = new OSOutcomeEventsController$3(this, p0);
        OSOutcomeEventsRepository v3 = this.outcomeEventsFactory.getRepository();
        v3.requestMeasureOutcomeEvent(OneSignal.appId, v0, p0, v2);
    }

    // Signature: (Ljava/lang/String;Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;Lcom/onesignal/OneSignal$OutcomeCallback;)V
    private void sendUniqueOutcomeEvent(String p0, java.util.List p1, com.onesignal.OneSignal$OutcomeCallback p2) {
        List p1 = this.removeDisabledInfluences(p1);
        boolean v0 = p1.isEmpty();
        if (v0 != 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Unique Outcome disabled for current session");
            return;
        }
        Iterator v0 = "Unique Outcome disabled for current session".iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            OSInfluenceType v1 = ((OSInfluence) v1).getInfluenceType();
            boolean v1 = v1.isAttributed();
            if (v1 == 0) { /* -> :cond_16 */ }
        } else {
        }
        if (0 != 0) {
            List v0 = this.getUniqueIds(OneSignal$LOG_LEVEL.DEBUG, "Unique Outcome disabled for current session");
            if (v0 == 0) {
                StringBuilder v3 = new StringBuilder();
                v3.append("Measure endpoint will not send because unique outcome already sent for: \nSessionInfluences: ");
                String p1 = "Unique Outcome disabled for current session".toString();
                v3.append(p1);
                v3.append("\nOutcome name: ");
                v3.append(OneSignal$LOG_LEVEL.DEBUG);
                String p0 = v3.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
                if (p2 != 0) {
                    p2.onSuccess(0);
                }
                return;
            }
            this.sendAndCreateOutcomeEvent(p0, v3, OneSignal$LOG_LEVEL.DEBUG, p2);
        } else {
            boolean v0 = this.unattributedUniqueOutcomeEventsSentOnSession.contains(p0);
            if (v0 != 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("Measure endpoint will not send because unique outcome already sent for: \nSession: ");
                v0.append(OSInfluenceType.UNATTRIBUTED);
                v0.append("\nOutcome name: ");
                v0.append(p0);
                String p0 = v0.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
                if (p2 != 0) {
                    p2.onSuccess(0);
                }
                return;
            }
            this.unattributedUniqueOutcomeEventsSentOnSession.add(p0);
            this.sendAndCreateOutcomeEvent(p0, OSInfluenceType.UNATTRIBUTED, OneSignal$LOG_LEVEL.DEBUG, p2);
        }
    }

    private com.onesignal.outcomes.domain.OSOutcomeSourceBody setSourceChannelIds(com.onesignal.influence.domain.OSInfluence p0, com.onesignal.outcomes.domain.OSOutcomeSourceBody p1) {
        OSInfluenceChannel v1 = p0.getInfluenceChannel();
        int v1 = v1.ordinal();
        if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceChannel[v1] != 1) {
            if (OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceChannel[v1] != 2) {
            } else {
                JSONArray p0 = p0.getIds();
                p1.setNotificationIds(p0);
                JSONArray p0 = p0.getIds();
                p1.setInAppMessagesIds(p0);
            }
            return p1;
        }
    }

    void cleanCachedUniqueOutcomes() {
        OSOutcomeEventsController$1 v1 = new OSOutcomeEventsController$1(this);
        Thread v0 = new Thread(v1, "OS_DELETE_CACHED_UNIQUE_OUTCOMES_NOTIFICATIONS_THREAD");
        v0.start();
    }

    void cleanOutcomes() {
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "OneSignal cleanOutcomes for session");
        Set v0 = OSUtils.newConcurrentSet();
        this.unattributedUniqueOutcomeEventsSentOnSession = v0;
        this.saveUnattributedUniqueOutcomeEvents();
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/OSInAppMessageOutcome;>;)V
    void sendClickActionOutcomes(java.util.List p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            String v1 = ((OSInAppMessageOutcome) v0).getName();
            boolean v2 = ((OSInAppMessageOutcome) v0).isUnique();
            if (v2 != 0) {
                this.sendUniqueOutcomeEvent(v1, 0);
                // loop back -> :goto_4
            }
            float v2 = ((OSInAppMessageOutcome) v0).getWeight();
            if (Double.compare(v2, 0) > 0) {
                float v0 = ((OSInAppMessageOutcome) v0).getWeight();
                this.sendOutcomeEventWithValue(v1, v0, 0);
                // loop back -> :goto_4
            }
            this.sendOutcomeEvent(v1, 0);
            // loop back -> :goto_4
        }
    }

    void sendOutcomeEvent(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
        List v0 = this.osSessionManager.getInfluences();
        this.sendAndCreateOutcomeEvent(p0, 0, v0, p1);
    }

    void sendOutcomeEventWithValue(String p0, float p1, com.onesignal.OneSignal$OutcomeCallback p2) {
        List v0 = this.osSessionManager.getInfluences();
        this.sendAndCreateOutcomeEvent(p0, p1, v0, p2);
    }

    void sendSavedOutcomes() {
        OSOutcomeEventsController$2 v1 = new OSOutcomeEventsController$2(this);
        Thread v0 = new Thread(v1, "OS_SEND_SAVED_OUTCOMES");
        v0.start();
    }

    void sendUniqueOutcomeEvent(String p0, com.onesignal.OneSignal$OutcomeCallback p1) {
        List v0 = this.osSessionManager.getInfluences();
        this.sendUniqueOutcomeEvent(p0, v0, p1);
    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$1 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$1 implements Runnable {
        final com.onesignal.OSOutcomeEventsController this$0;

        OSOutcomeEventsController$1(com.onesignal.OSOutcomeEventsController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            v0.setPriority(10);
            OSOutcomeEventsFactory v0 = OSOutcomeEventsController.access$000(this.this$0);
            OSOutcomeEventsRepository v0 = v0.getRepository();
            v0.cleanCachedUniqueOutcomeEventNotifications("notification", "notification_id");
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$2 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$2 implements Runnable {
        final com.onesignal.OSOutcomeEventsController this$0;

        OSOutcomeEventsController$2(com.onesignal.OSOutcomeEventsController p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            v0.setPriority(10);
            OSOutcomeEventsFactory v0 = OSOutcomeEventsController.access$000(this.this$0);
            OSOutcomeEventsRepository v0 = v0.getRepository();
            List v0 = v0.getSavedOutcomeEvents();
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                OSOutcomeEventsController.access$100(this.this$0, ((OSOutcomeEventParams) v1));
                // loop back -> :goto_1b
            }
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$3 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$3 implements com.onesignal.OneSignalApiResponseHandler {
        final com.onesignal.OSOutcomeEventsController this$0;
        final com.onesignal.outcomes.domain.OSOutcomeEventParams val$event;

        OSOutcomeEventsController$3(com.onesignal.OSOutcomeEventsController p0, com.onesignal.outcomes.domain.OSOutcomeEventParams p1) {
            this.this$0 = p0;
            this.val$event = p1;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            return;
        }

        public void onSuccess(String p0) {
            OSOutcomeEventsFactory p0 = OSOutcomeEventsController.access$000(this.this$0);
            OSOutcomeEventsRepository p0 = p0.getRepository();
            p0.removeEvent(this.val$event);
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$4 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$4 implements com.onesignal.OneSignalApiResponseHandler {
        final com.onesignal.OSOutcomeEventsController this$0;
        final com.onesignal.OneSignal$OutcomeCallback val$callback;
        final com.onesignal.outcomes.domain.OSOutcomeEventParams val$eventParams;
        final String val$name;
        final long val$timestampSeconds;

        OSOutcomeEventsController$4(com.onesignal.OSOutcomeEventsController p0, com.onesignal.outcomes.domain.OSOutcomeEventParams p1, com.onesignal.OneSignal$OutcomeCallback p2, long p3, String p4) {
            this.this$0 = p0;
            this.val$eventParams = p1;
            this.val$callback = p2;
            this.val$timestampSeconds = p3;
            this.val$name = p5;
            super();
        }

        public void onFailure(int p0, String p1, Throwable p2) {
            OSOutcomeEventsController$4$1 v0 = new OSOutcomeEventsController$4$1(this);
            Thread p2 = new Thread(v0, "OS_SAVE_OUTCOMES");
            p2.start();
            StringBuilder v0 = new StringBuilder();
            v0.append("Sending outcome with name: ");
            v0.append(this.val$name);
            v0.append(" failed with status code: ");
            v0.append(p0);
            v0.append(" and response: ");
            v0.append(p1);
            v0.append("\nOutcome event was cached and will be reattempted on app cold start");
            String p0 = v0.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, p0);
            if (this.val$callback != 0) {
                this.val$callback.onSuccess(0);
            }
        }

        public void onSuccess(String p0) {
            OSOutcomeEventsController.access$200(this.this$0, this.val$eventParams);
            if (this.val$callback != 0) {
                OSOutcomeEvent v0 = OSOutcomeEvent.fromOutcomeEventParamsV2toOutcomeEventV1(this.val$eventParams);
                this.val$callback.onSuccess(v0);
            }
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$4$1 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$4$1 implements Runnable {
        final com.onesignal.OSOutcomeEventsController$4 this$1;

        OSOutcomeEventsController$4$1(com.onesignal.OSOutcomeEventsController$4 p0) {
            this.this$1 = p0;
            super();
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            v0.setPriority(10);
            this.this$1.val$eventParams.setTimestamp(this.this$1.val$timestampSeconds, v3);
            OSOutcomeEventsFactory v0 = OSOutcomeEventsController.access$000(this.this$1.this$0);
            OSOutcomeEventsRepository v0 = v0.getRepository();
            v0.saveOutcomeEvent(this.this$1.val$eventParams);
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$5 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$5 implements Runnable {
        final com.onesignal.OSOutcomeEventsController this$0;
        final com.onesignal.outcomes.domain.OSOutcomeEventParams val$eventParams;

        OSOutcomeEventsController$5(com.onesignal.OSOutcomeEventsController p0, com.onesignal.outcomes.domain.OSOutcomeEventParams p1) {
            this.this$0 = p0;
            this.val$eventParams = p1;
            super();
        }

        public void run() {
            Thread v0 = Thread.currentThread();
            v0.setPriority(10);
            OSOutcomeEventsFactory v0 = OSOutcomeEventsController.access$000(this.this$0);
            OSOutcomeEventsRepository v0 = v0.getRepository();
            v0.saveUniqueOutcomeNotifications(this.val$eventParams);
        }

    }

    // === Inner / Anonymous Class: OSOutcomeEventsController$6 ===
    // Source file: SourceFile
    class OSOutcomeEventsController$6 {
        static final int[] $SwitchMap$com$onesignal$influence$domain$OSInfluenceChannel;
        static final int[] $SwitchMap$com$onesignal$influence$domain$OSInfluenceType;

        static {
            OSInfluenceChannel[] v0 = OSInfluenceChannel.values();
            OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceChannel = new int[][v0.length];
            try {
                int v2 = OSInfluenceChannel.IAM.ordinal();
                new int[][v0.length][v2] = 1;
            }
            catch (NoSuchFieldError e) {
                try {
                    int v3 = OSInfluenceChannel.NOTIFICATION.ordinal();
                    OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceChannel[v3] = 2;
                }
                catch (NoSuchFieldError e) {
                    OSInfluenceType[] v2 = OSInfluenceType.values();
                    OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType = new int[][v2.length];
                    try {
                        int v3 = OSInfluenceType.DIRECT.ordinal();
                        new int[][v2.length][v3] = 1;
                    }
                    catch (NoSuchFieldError e) {
                        try {
                            int v2 = OSInfluenceType.INDIRECT.ordinal();
                            OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v2] = 2;
                        }
                        catch (NoSuchFieldError e) {
                            try {
                                int v1 = OSInfluenceType.UNATTRIBUTED.ordinal();
                                OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v1] = 3;
                            }
                            catch (NoSuchFieldError e) {
                                try {
                                    int v1 = OSInfluenceType.DISABLED.ordinal();
                                    OSOutcomeEventsController$6.$SwitchMap$com$onesignal$influence$domain$OSInfluenceType[v1] = 4;
                                }
                                catch (NoSuchFieldError e) {
                                }
                            }
                        }
                    }
                }
            }
        }

    }
}
