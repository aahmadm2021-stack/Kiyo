package com.onesignal;

import com.onesignal.influence.domain.OSInfluence;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

// Source file: SourceFile
class FocusTimeController {
    private com.onesignal.OSLogger logger;
    private com.onesignal.OSFocusTimeProcessorFactory processorFactory;
    private Long timeFocusedAtMs;

    FocusTimeController(com.onesignal.OSFocusTimeProcessorFactory p0, com.onesignal.OSLogger p1) {
        super();
        this.processorFactory = p0;
        this.logger = p1;
    }

    private Long getTimeFocusedElapsed() {
        if (this.timeFocusedAtMs == 0) {
            return 0;
        }
        OSTime v0 = OneSignal.getTime();
        long v2 = v0.getElapsedRealtime();
        long v4 = this.timeFocusedAtMs.longValue();
        if (Double.compare(((long) ((((double) (v2 - v4)) / 0x408f400000000000L) + 1071644672)), 1) >= 0) {
            if (Double.compare(((long) ((((double) (v2 - v4)) / 0x408f400000000000L) + 1071644672)), 86400) > 0) {
            } else {
                Long v0 = Long.valueOf(((long) ((((double) (v2 - v4)) / 0x408f400000000000L) + 1071644672)), v3);
                return v0;
            }
        }
        return 0;
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;Lcom/onesignal/FocusTimeController$FocusEventType;)Z
    private boolean giveProcessorsValidFocusTime(java.util.List p0, com.onesignal.FocusTimeController$FocusEventType p1) {
        Long v0 = this.getTimeFocusedElapsed();
        if (v0 == 0) {
            return 0;
        }
        FocusTimeController$FocusTimeProcessorBase v1 = this.processorFactory.getTimeProcessorWithInfluences(0);
        long v2 = v0.longValue();
        FocusTimeController$FocusTimeProcessorBase.access$400(v1, v2, v3, 0, p1);
        return 1;
    }

    void appBackgrounded() {
        StringBuilder v1 = new StringBuilder();
        v1.append("Application backgrounded focus time: ");
        v1.append(this.timeFocusedAtMs);
        String v1 = v1.toString();
        this.logger.debug(v1);
        FocusTimeController$FocusTimeProcessorBase v0 = this.processorFactory.getTimeProcessorSaved();
        FocusTimeController$FocusTimeProcessorBase.access$100(v0);
        this.timeFocusedAtMs = 0;
    }

    void appForegrounded() {
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getElapsedRealtime();
        Long v0 = Long.valueOf(v0, v1);
        this.timeFocusedAtMs = v0;
        StringBuilder v1 = new StringBuilder();
        v1.append("Application foregrounded focus time: ");
        v1.append(this.timeFocusedAtMs);
        String v1 = v1.toString();
        this.logger.debug(v1);
    }

    void appStopped() {
        Long v0 = this.getTimeFocusedElapsed();
        StringBuilder v2 = new StringBuilder();
        v2.append("Application stopped focus time: ");
        v2.append(this.timeFocusedAtMs);
        v2.append(" timeElapsed: ");
        v2.append(v0);
        String v2 = v2.toString();
        this.logger.debug(v2);
        if (v0 == 0) {
            return;
        }
        OSSessionManager v1 = OneSignal.getSessionManager();
        List v1 = v1.getSessionInfluences();
        FocusTimeController$FocusTimeProcessorBase v2 = this.processorFactory.getTimeProcessorWithInfluences(v1);
        long v3 = v0.longValue();
        FocusTimeController$FocusTimeProcessorBase.access$000(v2, v3, v4, v1);
    }

    void doBlockingBackgroundSyncOfUnsentTime() {
        boolean v0 = OneSignal.isInForeground();
        if (v0 != 0) {
            return;
        }
        FocusTimeController$FocusTimeProcessorBase v0 = this.processorFactory.getTimeProcessorSaved();
        FocusTimeController$FocusTimeProcessorBase.access$200(v0);
    }

    // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
    void onSessionEnded(java.util.List p0) {
        boolean v1 = this.giveProcessorsValidFocusTime(p0, FocusTimeController$FocusEventType.END_SESSION);
        if (v1 == 0) {
            FocusTimeController$FocusTimeProcessorBase p0 = this.processorFactory.getTimeProcessorWithInfluences(p0);
            FocusTimeController$FocusTimeProcessorBase.access$300(p0, FocusTimeController$FocusEventType.END_SESSION);
        }
    }

    // === Inner / Anonymous Class: FocusTimeController$FocusEventType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/onesignal/FocusTimeController$FocusEventType;>;
    final enum FocusTimeController$FocusEventType {
        private static final com.onesignal.FocusTimeController$FocusEventType[] $VALUES;
        public static final com.onesignal.FocusTimeController$FocusEventType BACKGROUND;
        public static final com.onesignal.FocusTimeController$FocusEventType END_SESSION;

        static {
            FocusTimeController$FocusEventType v0 = new FocusTimeController$FocusEventType("BACKGROUND", 0);
            FocusTimeController$FocusEventType.BACKGROUND = v0;
            FocusTimeController$FocusEventType v1 = new FocusTimeController$FocusEventType("END_SESSION", 1);
            FocusTimeController$FocusEventType.END_SESSION = v1;
            new FocusTimeController$FocusEventType[][2][0] = v0;
            new FocusTimeController$FocusEventType[][2][1] = v1;
            FocusTimeController$FocusEventType.$VALUES = new FocusTimeController$FocusEventType[][2];
        }

        // Signature: ()V
        private FocusTimeController$FocusEventType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.onesignal.FocusTimeController$FocusEventType valueOf(String p0) {
            Enum p0 = Enum.valueOf(FocusTimeController$FocusEventType.class, p0);
            return ((FocusTimeController$FocusEventType) p0);
        }

        public static com.onesignal.FocusTimeController$FocusEventType[] values() {
            Object v0 = FocusTimeController$FocusEventType.$VALUES.clone();
            return ((FocusTimeController$FocusEventType[]) v0);
        }

    }

    // === Inner / Anonymous Class: FocusTimeController$FocusTimeProcessorAttributed ===
    // Source file: SourceFile
    class FocusTimeController$FocusTimeProcessorAttributed extends com.onesignal.FocusTimeController$FocusTimeProcessorBase {
        FocusTimeController$FocusTimeProcessorAttributed() {
            super();
            this.MIN_ON_FOCUS_TIME_SEC = 1;
            this.PREF_KEY_FOR_UNSENT_TIME = "OS_UNSENT_ATTRIBUTED_ACTIVE_TIME";
        }

        protected void additionalFieldsToAddToOnFocusPayload(org.json.JSONObject p0) {
            OSSessionManager v0 = OneSignal.getSessionManager();
            List v1 = this.getInfluences();
            v0.addSessionIds(p0, v1);
        }

        // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
        protected java.util.List getInfluences() {
            ArrayList v0 = new ArrayList();
            HashSet v2 = new HashSet();
            Set v1 = OneSignalPrefs.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_ATTRIBUTED_INFLUENCES", v2);
            Iterator v1 = v1.iterator();
            boolean v2 = v1.hasNext();
            if (v2 != 0) {
                Object v2 = v1.next();
                try {
                    OSInfluence v3 = new OSInfluence(((String) v2));
                    v0.add(v3);
                }
                // loop back -> :goto_16
                catch (JSONException e) {
                    StringBuilder v4 = new StringBuilder();
                    Class v5 = this.getClass();
                    String v5 = v5.getSimpleName();
                    v4.append(v5);
                    v4.append(": error generation OSInfluence from json object: ");
                    v4.append(e);
                    String v2 = v4.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v2);
                    // loop back -> :goto_16
                    return v0;
                }
            }
        }

        // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        protected void saveInfluences(java.util.List p0) {
            HashSet v0 = new HashSet();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                try {
                    String v1 = ((OSInfluence) v1).toJSONString();
                    v0.add(v1);
                }
                // loop back -> :goto_9
                catch (JSONException e) {
                    StringBuilder v3 = new StringBuilder();
                    Class v4 = this.getClass();
                    String v4 = v4.getSimpleName();
                    v3.append(v4);
                    v3.append(": error generation json object OSInfluence: ");
                    v3.append(e);
                    String v1 = v3.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v1);
                    // loop back -> :goto_9
                    OneSignalPrefs.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_ATTRIBUTED_INFLUENCES", v0);
                }
            }
        }

        protected void sendTime(com.onesignal.FocusTimeController$FocusEventType p0) {
            StringBuilder v1 = new StringBuilder();
            Class v2 = this.getClass();
            String v2 = v2.getSimpleName();
            v1.append(v2);
            v1.append(" sendTime with: ");
            v1.append(p0);
            String v1 = v1.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
            boolean p0 = p0.equals(FocusTimeController$FocusEventType.END_SESSION);
            if (p0 != 0) {
                this.syncOnFocusTime();
            } else {
                OSSyncService p0 = OSSyncService.getInstance();
                p0.scheduleSyncTask(OneSignal.appContext);
            }
        }

    }

    // === Inner / Anonymous Class: FocusTimeController$FocusTimeProcessorBase ===
    // Source file: SourceFile
    abstract class FocusTimeController$FocusTimeProcessorBase {
        protected long MIN_ON_FOCUS_TIME_SEC;
        protected String PREF_KEY_FOR_UNSENT_TIME;
        private final java.util.concurrent.atomic.AtomicBoolean runningOnFocusTime;
        private Long unsentActiveTime;

        FocusTimeController$FocusTimeProcessorBase() {
            super();
            this.unsentActiveTime = 0;
            AtomicBoolean v0 = new AtomicBoolean();
            this.runningOnFocusTime = v0;
        }

        static void access$000(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0, long p1, java.util.List p2) {
            p0.saveUnsentActiveData(p1, p2, p3);
        }

        static void access$100(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0) {
            p0.sendUnsentTimeNow();
        }

        static void access$200(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0) {
            p0.syncUnsentTimeFromSyncJob();
        }

        static void access$300(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0, com.onesignal.FocusTimeController$FocusEventType p1) {
            p0.sendUnsentTimeNow(p1);
        }

        static void access$400(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0, long p1, java.util.List p2, com.onesignal.FocusTimeController$FocusEventType p3) {
            p0.addTime(p1, p2, p3, p4);
        }

        static void access$500(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0, long p1) {
            p0.saveUnsentActiveTime(p1, p2);
        }

        // Signature: (JLjava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;Lcom/onesignal/FocusTimeController$FocusEventType;)V
        private void addTime(long p0, java.util.List p1, com.onesignal.FocusTimeController$FocusEventType p2) {
            this.saveUnsentActiveData(p0, p1, p2);
            this.sendUnsentTimeNow(p3);
        }

        private org.json.JSONObject generateOnFocusPayload(long p0) {
            JSONObject v0 = new JSONObject();
            String v2 = OneSignal.getSavedAppId();
            JSONObject v0 = v0.put("app_id", v2);
            JSONObject v0 = v0.put("type", 1);
            JSONObject v0 = v0.put("state", "ping");
            JSONObject p0 = v0.put("active_time", p0, p1);
            OSUtils p1 = new OSUtils();
            int p1 = p1.getDeviceType();
            JSONObject p0 = p0.put("device_type", p1);
            OneSignal.addNetType(p0);
            return p0;
        }

        private long getUnsentActiveTime() {
            if (this.unsentActiveTime == 0) {
                long v0 = OneSignalPrefs.getLong(OneSignalPrefs.PREFS_ONESIGNAL, this.PREF_KEY_FOR_UNSENT_TIME, 0, v3);
                Long v0 = Long.valueOf(v0, this.PREF_KEY_FOR_UNSENT_TIME);
                this.unsentActiveTime = v0;
            }
            StringBuilder v1 = new StringBuilder();
            Class v2 = this.getClass();
            String v2 = v2.getSimpleName();
            v1.append(v2);
            v1.append(":getUnsentActiveTime: ");
            v1.append(this.unsentActiveTime);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            long v0 = this.unsentActiveTime.longValue();
            return v0;
        }

        private boolean hasMinSyncTime() {
            long v0 = this.getUnsentActiveTime();
            if (Double.compare(v0, this.MIN_ON_FOCUS_TIME_SEC) >= 0) {
            } else {
            }
            return 0;
        }

        // Signature: (JLjava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        private void saveUnsentActiveData(long p0, java.util.List p1) {
            StringBuilder v1 = new StringBuilder();
            Class v2 = this.getClass();
            String v2 = v2.getSimpleName();
            v1.append(v2);
            v1.append(":saveUnsentActiveData with lastFocusTimeInfluences: ");
            String v2 = p2.toString();
            v1.append(v2);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            long v0 = this.getUnsentActiveTime();
            this.saveInfluences(p2);
            this.saveUnsentActiveTime((v0 + p0), v1);
        }

        private void saveUnsentActiveTime(long p0) {
            Long v0 = Long.valueOf(p0, p1);
            this.unsentActiveTime = v0;
            StringBuilder v1 = new StringBuilder();
            Class v2 = this.getClass();
            String v2 = v2.getSimpleName();
            v1.append(v2);
            v1.append(":saveUnsentActiveTime: ");
            v1.append(this.unsentActiveTime);
            String v1 = v1.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
            OneSignalPrefs.saveLong(OneSignalPrefs.PREFS_ONESIGNAL, this.PREF_KEY_FOR_UNSENT_TIME, p0, p1);
        }

        private void sendOnFocus(long p0) {
            try {
                StringBuilder v1 = new StringBuilder();
                Class v2 = this.getClass();
                String v2 = v2.getSimpleName();
                v1.append(v2);
                v1.append(":sendOnFocus with totalTimeActive: ");
                v1.append(p0, p1);
                String v1 = v1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
                JSONObject v0 = this.generateOnFocusPayload(p0, p1);
                this.additionalFieldsToAddToOnFocusPayload(v0);
                String v1 = OneSignal.getUserId();
                this.sendOnFocusToPlayer(v1, v0);
                boolean v0 = OneSignal.hasEmailId();
                if (v0 != 0) {
                    String v0 = OneSignal.getEmailId();
                    JSONObject v1 = this.generateOnFocusPayload(p0, p1);
                    this.sendOnFocusToPlayer(v0, v1);
                }
                boolean v0 = OneSignal.hasSMSlId();
                if (v0 != 0) {
                    String v0 = OneSignal.getSMSId();
                    JSONObject p0 = this.generateOnFocusPayload(p0, p1);
                    this.sendOnFocusToPlayer(v0, p0);
                }
                ArrayList p0 = new ArrayList();
                this.saveInfluences(p0);
            }
            catch (JSONException e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Generating on_focus:JSON Failed.", e);
            }
        }

        private void sendOnFocusToPlayer(String p0, org.json.JSONObject p1) {
            FocusTimeController$FocusTimeProcessorBase$1 v0 = new FocusTimeController$FocusTimeProcessorBase$1(this);
            StringBuilder v1 = new StringBuilder();
            v1.append("players/");
            v1.append(p0);
            v1.append("/on_focus");
            String p0 = v1.toString();
            OneSignalRestClient.postSync(p0, p1, v0);
        }

        private void sendUnsentTimeNow() {
            List v0 = this.getInfluences();
            long v1 = this.getUnsentActiveTime();
            StringBuilder v4 = new StringBuilder();
            Class v5 = this.getClass();
            String v5 = v5.getSimpleName();
            v4.append(v5);
            v4.append(":sendUnsentTimeNow with time: ");
            v4.append(v1, v2);
            v4.append(" and influences: ");
            String v0 = v0.toString();
            v4.append(v0);
            String v0 = v4.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
            this.sendUnsentTimeNow(FocusTimeController$FocusEventType.BACKGROUND);
        }

        private void sendUnsentTimeNow(com.onesignal.FocusTimeController$FocusEventType p0) {
            boolean v0 = OneSignal.hasUserId();
            if (v0 == 0) {
                StringBuilder v0 = new StringBuilder();
                Class v1 = this.getClass();
                String v1 = v1.getSimpleName();
                v0.append(v1);
                v0.append(":sendUnsentTimeNow not possible due to user id null");
                String v0 = v0.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.WARN, v0);
                return;
            }
            this.sendTime(OneSignal$LOG_LEVEL.WARN);
        }

        private void syncUnsentTimeFromSyncJob() {
            boolean v0 = this.hasMinSyncTime();
            if (v0 != 0) {
                this.syncOnFocusTime();
            }
        }

        protected void additionalFieldsToAddToOnFocusPayload(org.json.JSONObject p0) {
            return;
        }

        // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
        protected abstract java.util.List getInfluences();

        // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        protected abstract void saveInfluences(java.util.List p0);

        protected abstract void sendTime(com.onesignal.FocusTimeController$FocusEventType p0);

        protected void syncOnFocusTime() {
            boolean v0 = this.runningOnFocusTime.get();
            if (v0 != 0) {
                return;
            }
            synchronized (this.runningOnFocusTime) {
                try {
                    this.runningOnFocusTime.set(1);
                    boolean v1 = this.hasMinSyncTime();
                    if (v1 != 0) {
                        long v1 = this.getUnsentActiveTime();
                        this.sendOnFocus(v1, 1);
                    }
                    this.runningOnFocusTime.set(0);
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        protected void syncUnsentTimeOnBackgroundEvent() {
            boolean v0 = this.hasMinSyncTime();
            if (v0 == 0) {
                return;
            }
            OSSyncService v0 = OSSyncService.getInstance();
            v0.scheduleSyncTask(OneSignal.appContext);
        }

    }

    // === Inner / Anonymous Class: FocusTimeController$FocusTimeProcessorBase$1 ===
    // Source file: SourceFile
    class FocusTimeController$FocusTimeProcessorBase$1 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.FocusTimeController$FocusTimeProcessorBase this$0;

        FocusTimeController$FocusTimeProcessorBase$1(com.onesignal.FocusTimeController$FocusTimeProcessorBase p0) {
            this.this$0 = p0;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OneSignal.logHttpError("sending on_focus Failed", p0, p2, p1);
        }

        void onSuccess(String p0) {
            FocusTimeController$FocusTimeProcessorBase.access$500(this.this$0, 0, v1);
        }

    }

    // === Inner / Anonymous Class: FocusTimeController$FocusTimeProcessorUnattributed ===
    // Source file: SourceFile
    class FocusTimeController$FocusTimeProcessorUnattributed extends com.onesignal.FocusTimeController$FocusTimeProcessorBase {
        FocusTimeController$FocusTimeProcessorUnattributed() {
            super();
            this.MIN_ON_FOCUS_TIME_SEC = 60;
            this.PREF_KEY_FOR_UNSENT_TIME = "GT_UNSENT_ACTIVE_TIME";
        }

        // Signature: ()Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;
        protected java.util.List getInfluences() {
            ArrayList v0 = new ArrayList();
            return v0;
        }

        // Signature: (Ljava/util/List<Lcom/onesignal/influence/domain/OSInfluence;>;)V
        protected void saveInfluences(java.util.List p0) {
            return;
        }

        protected void sendTime(com.onesignal.FocusTimeController$FocusEventType p0) {
            StringBuilder v1 = new StringBuilder();
            Class v2 = this.getClass();
            String v2 = v2.getSimpleName();
            v1.append(v2);
            v1.append(" sendTime with: ");
            v1.append(p0);
            String v1 = v1.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
            boolean p0 = p0.equals(FocusTimeController$FocusEventType.END_SESSION);
            if (p0 != 0) {
                return;
            }
            this.syncUnsentTimeOnBackgroundEvent();
        }

    }
}
