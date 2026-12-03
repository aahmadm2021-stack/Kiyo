package com.onesignal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

// Source file: SourceFile
class OneSignalPrefs {
    static final String PREFS_EXISTING_PURCHASES;
    public static final String PREFS_GT_APP_ID;
    public static final String PREFS_GT_DO_NOT_SHOW_MISSING_GPS;
    public static final String PREFS_GT_FIREBASE_TRACKING_ENABLED;
    public static final String PREFS_GT_PLAYER_ID;
    public static final String PREFS_GT_REGISTRATION_ID;
    public static final String PREFS_GT_SOUND_ENABLED;
    public static final String PREFS_GT_UNSENT_ACTIVE_TIME;
    public static final String PREFS_GT_VIBRATE_ENABLED;
    public static final String PREFS_ONESIGNAL;
    public static final String PREFS_ONESIGNAL_ACCEPTED_NOTIFICATION_LAST;
    public static final String PREFS_ONESIGNAL_EMAIL_ADDRESS_LAST;
    public static final String PREFS_ONESIGNAL_EMAIL_ID_LAST;
    public static final String PREFS_ONESIGNAL_PERMISSION_ACCEPTED_LAST;
    public static final String PREFS_ONESIGNAL_PLAYER_ID_LAST;
    public static final String PREFS_ONESIGNAL_PUSH_TOKEN_LAST;
    public static final String PREFS_ONESIGNAL_SUBSCRIPTION;
    public static final String PREFS_ONESIGNAL_SUBSCRIPTION_LAST;
    public static final String PREFS_ONESIGNAL_SYNCED_SUBSCRIPTION;
    public static final String PREFS_ONESIGNAL_USERSTATE_DEPENDVALYES_;
    public static final String PREFS_ONESIGNAL_USERSTATE_SYNCVALYES_;
    public static final String PREFS_ONESIGNAL_USER_PROVIDED_CONSENT;
    public static final String PREFS_OS_ATTRIBUTED_INFLUENCES;
    public static final String PREFS_OS_CACHED_IAMS;
    public static final String PREFS_OS_CLEAR_GROUP_SUMMARY_CLICK;
    public static final String PREFS_OS_CLICKED_CLICK_IDS_IAMS;
    public static final String PREFS_OS_DISABLE_GMS_MISSING_PROMPT;
    public static final String PREFS_OS_DISMISSED_IAMS;
    public static final String PREFS_OS_EMAIL_ID;
    public static final String PREFS_OS_ETAG_PREFIX;
    public static final String PREFS_OS_FILTER_OTHER_GCM_RECEIVERS;
    public static final String PREFS_OS_HTTP_CACHE_PREFIX;
    public static final String PREFS_OS_IMPRESSIONED_IAMS;
    public static final String PREFS_OS_LAST_LOCATION_TIME;
    public static final String PREFS_OS_LAST_SESSION_TIME;
    public static final String PREFS_OS_LAST_TIME_IAM_DISMISSED;
    public static final String PREFS_OS_LOCATION_SHARED;
    static final String PREFS_OS_OUTCOMES_V2;
    public static final String PREFS_OS_PAGE_IMPRESSIONED_IAMS;
    public static final String PREFS_OS_RECEIVE_RECEIPTS_ENABLED;
    public static final String PREFS_OS_REQUIRES_USER_PRIVACY_CONSENT;
    public static final String PREFS_OS_RESTORE_TTL_FILTER;
    public static final String PREFS_OS_SMS_ID;
    public static final String PREFS_OS_SMS_ID_LAST;
    public static final String PREFS_OS_SMS_NUMBER_LAST;
    public static final String PREFS_OS_UNSENT_ATTRIBUTED_ACTIVE_TIME;
    public static final String PREFS_OS_UNSUBSCRIBE_WHEN_NOTIFICATIONS_DISABLED;
    public static final String PREFS_PLAYER_PURCHASES;
    static final String PREFS_PURCHASE_TOKENS;
    public static final String PREFS_TRIGGERS;
    public static com.onesignal.OneSignalPrefs$WritePrefHandlerThread prefsHandler;
    static java.util.HashMap prefsToApply;

    static {
        String v0 = OneSignal.class.getSimpleName();
        OneSignalPrefs.PREFS_ONESIGNAL = v0;
        OneSignalPrefs.initializePool();
    }

    OneSignalPrefs() {
        super();
    }

    private static Object get(String p0, String p1, Class p2, Object p3) {
        Object v0 = OneSignalPrefs.prefsToApply.get(p0);
        synchronized (((HashMap) v0)) {
            try {
                boolean v1 = p2.equals(Object.class);
                if (v1 != 0) {
                    boolean v1 = ((HashMap) v0).containsKey(p1);
                    if (v1 != 0) {
                        return Boolean.TRUE;
                    }
                }
                Object v1 = ((HashMap) v0).get(p1);
                if (v1 == 0) {
                    boolean v2 = ((HashMap) v0).containsKey(p1);
                    if (v2 != 0) {
                    } else {
                    }
                    SharedPreferences p0 = OneSignalPrefs.getSharedPrefsByName(Boolean.TRUE);
                    if (p0 != 0) {
                        boolean v0 = p2.equals(String.class);
                        if (v0 != 0) {
                            String p0 = p0.getString(p1, ((String) p3));
                            return p0;
                        }
                        boolean v0 = p2.equals(Boolean.class);
                        if (v0 != 0) {
                            boolean p2 = ((Boolean) ((String) p3)).booleanValue();
                            boolean p0 = p0.getBoolean(p1, p2);
                            Boolean p0 = Boolean.valueOf(p0);
                            return p0;
                        }
                        boolean v0 = p2.equals(Integer.class);
                        if (v0 != 0) {
                            int p2 = ((Integer) ((Boolean) ((String) p3))).intValue();
                            int p0 = p0.getInt(p1, p2);
                            Integer p0 = Integer.valueOf(p0);
                            return p0;
                        }
                        boolean v0 = p2.equals(Long.class);
                        if (v0 != 0) {
                            long p2 = ((Long) ((Integer) ((Boolean) ((String) p3)))).longValue();
                            long p0 = p0.getLong(p1, p2, ((Long) ((Integer) ((Boolean) ((String) p3)))));
                            Long p0 = Long.valueOf(p0, p1);
                            return p0;
                        }
                        boolean v0 = p2.equals(Set.class);
                        if (v0 != 0) {
                            Set p0 = p0.getStringSet(p1, ((Set) ((Long) ((Integer) ((Boolean) ((String) p3))))));
                            return p0;
                        }
                        boolean p2 = p2.equals(Object.class);
                        if (p2 != 0) {
                            boolean p0 = p0.contains(p1);
                            Boolean p0 = Boolean.valueOf(p0);
                            return p0;
                        }
                        return 0;
                    }
                    return Object.class;
                }
            }
            try {
            }
            return v1;
            catch (Throwable e) {
                catch (Throwable e) {
                }
            }
            throw e;
        }
    }

    static boolean getBool(String p0, String p1, boolean p2) {
        Boolean p2 = Boolean.valueOf(p2);
        Object p0 = OneSignalPrefs.get(p0, p1, Boolean.class, p2);
        boolean p0 = ((Boolean) p0).booleanValue();
        return p0;
    }

    static int getInt(String p0, String p1, int p2) {
        Integer p2 = Integer.valueOf(p2);
        Object p0 = OneSignalPrefs.get(p0, p1, Integer.class, p2);
        int p0 = ((Integer) p0).intValue();
        return p0;
    }

    static long getLong(String p0, String p1, long p2) {
        Long p2 = Long.valueOf(p2, p3);
        Object p0 = OneSignalPrefs.get(p0, p1, Long.class, p2);
        long p0 = ((Long) p0).longValue();
        return p0;
    }

    static Object getObject(String p0, String p1, Object p2) {
        Object p0 = OneSignalPrefs.get(p0, p1, Object.class, p2);
        return p0;
    }

    static android.content.SharedPreferences getSharedPrefsByName(String p0) {
        synchronized (OneSignalPrefs.class) {
            try {
                if (OneSignal.appContext == 0) {
                    StringBuilder v1 = new StringBuilder();
                    v1.append("OneSignal.appContext null, could not read ");
                    v1.append(p0);
                    v1.append(" from getSharedPreferences.");
                    String p0 = v1.toString();
                    Throwable v2 = new Throwable();
                    OneSignal.Log(OneSignal$LOG_LEVEL.WARN, p0, v2);
                }
                return 0;
            }
            try {
                SharedPreferences p0 = OneSignal$LOG_LEVEL.WARN.getSharedPreferences(0, 0);
            }
        }
        return p0;
        catch (Throwable e) {
            catch (Throwable e) {
            }
            throw e;
        }
    }

    static String getString(String p0, String p1, String p2) {
        Object p0 = OneSignalPrefs.get(p0, p1, String.class, p2);
        return ((String) p0);
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)Ljava/util/Set<Ljava/lang/String;>;
    public static java.util.Set getStringSet(String p0, String p1, java.util.Set p2) {
        Object p0 = OneSignalPrefs.get(p0, p1, Set.class, p2);
        return ((Set) p0);
    }

    public static void initializePool() {
        HashMap v0 = new HashMap();
        OneSignalPrefs.prefsToApply = v0;
        HashMap v2 = new HashMap();
        v0.put(OneSignalPrefs.PREFS_ONESIGNAL, v2);
        HashMap v1 = new HashMap();
        OneSignalPrefs.prefsToApply.put("GTPlayerPurchases", v1);
        HashMap v1 = new HashMap();
        OneSignalPrefs.prefsToApply.put("OneSignalTriggers", v1);
        OneSignalPrefs$WritePrefHandlerThread v0 = new OneSignalPrefs$WritePrefHandlerThread("OSH_WritePrefs");
        OneSignalPrefs.prefsHandler = v0;
    }

    private static void save(String p0, String p1, Object p2) {
        Object p0 = OneSignalPrefs.prefsToApply.get(p0);
        synchronized (((HashMap) p0)) {
            try {
                ((HashMap) p0).put(p1, p2);
            }
        }
        OneSignalPrefs.startDelayedWrite();
        return;
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                }
            }
            throw e;
        }
    }

    public static void saveBool(String p0, String p1, boolean p2) {
        Boolean p2 = Boolean.valueOf(p2);
        OneSignalPrefs.save(p0, p1, p2);
    }

    public static void saveInt(String p0, String p1, int p2) {
        Integer p2 = Integer.valueOf(p2);
        OneSignalPrefs.save(p0, p1, p2);
    }

    public static void saveLong(String p0, String p1, long p2) {
        Long p2 = Long.valueOf(p2, p3);
        OneSignalPrefs.save(p0, p1, p2);
    }

    public static void saveObject(String p0, String p1, Object p2) {
        OneSignalPrefs.save(p0, p1, p2);
    }

    public static void saveString(String p0, String p1, String p2) {
        OneSignalPrefs.save(p0, p1, p2);
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;)V
    public static void saveStringSet(String p0, String p1, java.util.Set p2) {
        OneSignalPrefs.save(p0, p1, p2);
    }

    public static void startDelayedWrite() {
        OneSignalPrefs$WritePrefHandlerThread.access$100(OneSignalPrefs.prefsHandler);
    }

    // === Inner / Anonymous Class: OneSignalPrefs$WritePrefHandlerThread ===
    // Source file: SourceFile
    public class OneSignalPrefs$WritePrefHandlerThread extends android.os.HandlerThread {
        private static final int WRITE_CALL_DELAY_TO_BUFFER_MS;
        private long lastSyncTime;
        private android.os.Handler mHandler;
        private boolean threadStartCalled;

        OneSignalPrefs$WritePrefHandlerThread(String p0) {
            super(p0);
            this.lastSyncTime = 0;
        }

        static void access$000(com.onesignal.OneSignalPrefs$WritePrefHandlerThread p0) {
            p0.flushBufferToDisk();
        }

        static void access$100(com.onesignal.OneSignalPrefs$WritePrefHandlerThread p0) {
            p0.startDelayedWrite();
        }

        private void flushBufferToDisk() {
            Set v0 = OneSignalPrefs.prefsToApply.keySet();
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                SharedPreferences v2 = OneSignalPrefs.getSharedPrefsByName(((String) v1));
                SharedPreferences$Editor v2 = v2.edit();
                Object v1 = OneSignalPrefs.prefsToApply.get(((String) v1));
                synchronized (((HashMap) v1)) {
                    try {
                        Set v3 = ((HashMap) v1).keySet();
                        Iterator v3 = v3.iterator();
                        boolean v4 = v3.hasNext();
                        if (v4 != 0) {
                            Object v4 = v3.next();
                            Object v5 = ((HashMap) v1).get(((String) v4));
                            if ((v5 instanceof String) != 0) {
                                v2.putString(((String) v4), ((String) v5));
                                // loop back -> :goto_2f
                            }
                            if ((((String) v5) instanceof Boolean) != 0) {
                                boolean v5 = ((Boolean) ((String) v5)).booleanValue();
                                v2.putBoolean(((String) v4), v5);
                                // loop back -> :goto_2f
                            }
                            if ((v5 instanceof Integer) != 0) {
                                int v5 = ((Integer) v5).intValue();
                                v2.putInt(((String) v4), v5);
                                // loop back -> :goto_2f
                            }
                            if ((v5 instanceof Long) != 0) {
                                long v5 = ((Long) v5).longValue();
                                v2.putLong(((String) v4), v5, (v5 instanceof Long));
                                // loop back -> :goto_2f
                            }
                            if ((v5 instanceof Set) != 0) {
                                v2.putStringSet(((String) v4), ((Set) v5));
                                // loop back -> :goto_2f
                            }
                            if (((Set) v5) != 0) { /* -> :cond_2f */ }
                            v2.remove(((String) v4));
                            // loop back -> :goto_2f
                        }
                        ((HashMap) v1).clear();
                    }
                }
                v2.apply();
                // loop back -> :goto_a
                catch (Throwable e) {
                    catch (Throwable e) {
                        try {
                        }
                    }
                    throw e;
                    OSTime v0 = OneSignal.getTime();
                    long v0 = v0.getCurrentTimeMillis();
                    this.lastSyncTime = v0;
                }
            }
        }

        private void scheduleFlushToDisk() {
            synchronized (this) {
                try {
                }
                if (this.mHandler == 0) {
                    return;
                }
                try {
                    this.mHandler.removeCallbacksAndMessages(0);
                    if (Double.compare(this.lastSyncTime, 0) == 0) {
                        OSTime v0 = OneSignal.getTime();
                        long v0 = v0.getCurrentTimeMillis();
                        this.lastSyncTime = v0;
                    }
                    OSTime v2 = OneSignal.getTime();
                    long v2 = v2.getCurrentTimeMillis();
                    OneSignalPrefs$WritePrefHandlerThread$1 v2 = new OneSignalPrefs$WritePrefHandlerThread$1(this);
                    this.mHandler.postDelayed(v2, ((this.lastSyncTime - v2) + 200), 0);
                }
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                }
                throw e;
            }
        }

        private void startDelayedWrite() {
            synchronized (this) {
                try {
                }
                if (OneSignal.appContext == 0) {
                    return;
                }
                try {
                    this.startThread();
                    this.scheduleFlushToDisk();
                }
            }
            return;
            catch (Throwable e) {
                catch (Throwable e) {
                }
                throw e;
            }
        }

        private void startThread() {
            if (this.threadStartCalled != 0) {
                return;
            }
            this.start();
            this.threadStartCalled = 1;
        }

        protected void onLooperPrepared() {
            this.onLooperPrepared();
            Looper v1 = this.getLooper();
            Handler v0 = new Handler(v1);
            this.mHandler = v0;
            this.scheduleFlushToDisk();
        }

    }

    // === Inner / Anonymous Class: OneSignalPrefs$WritePrefHandlerThread$1 ===
    // Source file: SourceFile
    class OneSignalPrefs$WritePrefHandlerThread$1 implements Runnable {
        final com.onesignal.OneSignalPrefs$WritePrefHandlerThread this$0;

        OneSignalPrefs$WritePrefHandlerThread$1(com.onesignal.OneSignalPrefs$WritePrefHandlerThread p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            OneSignalPrefs$WritePrefHandlerThread.access$000(this.this$0);
        }

    }
}
