package com.onesignal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.BaseBundle;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class NotificationBundleProcessor {
    private static final String ANDROID_NOTIFICATION_ID;
    static final String DEFAULT_ACTION;
    static final String IAM_PREVIEW_KEY;
    public static final String PUSH_ADDITIONAL_DATA_KEY;
    public static final String PUSH_MINIFIED_BUTTONS_LIST;
    public static final String PUSH_MINIFIED_BUTTON_ICON;
    public static final String PUSH_MINIFIED_BUTTON_ID;
    public static final String PUSH_MINIFIED_BUTTON_TEXT;

    NotificationBundleProcessor() {
        super();
    }

    static org.json.JSONObject bundleAsJSONObject(android.os.Bundle p0) {
        JSONObject v0 = new JSONObject();
        Set v1 = p0.keySet();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            try {
                Object v3 = p0.get(((String) v2));
                v0.put(((String) v2), v3);
            }
            // loop back -> :goto_d
            catch (JSONException e) {
                StringBuilder v5 = new StringBuilder();
                v5.append("bundleAsJSONObject error for key: ");
                v5.append(((String) v2));
                String v2 = v5.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, v2, e);
                // loop back -> :goto_d
                return v0;
            }
        }
    }

    static org.json.JSONObject getCustomJSONObject(org.json.JSONObject p0) {
        String p0 = p0.optString("custom");
        JSONObject v0 = new JSONObject(p0);
        return v0;
    }

    static boolean hasRemoteResource(android.os.Bundle p0) {
        boolean v0 = NotificationBundleProcessor.isBuildKeyRemote(p0, "licon");
        if (v0 == 0) {
            boolean v0 = NotificationBundleProcessor.isBuildKeyRemote(p0, "bicon");
            if (v0 == 0) {
                String p0 = p0.getString("bg_img", 0);
                if (p0 != 0) {
                } else {
                } else {
                }
                return 1;
            }
        }
    }

    private static boolean isBuildKeyRemote(android.os.Bundle p0, String p1) {
        String p0 = p0.getString(p1, "");
        String p0 = p0.trim();
        boolean p1 = p0.startsWith("http://");
        if (p1 == 0) {
            boolean p0 = p0.startsWith("https://");
            if (p0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    static void markNotificationAsDismissed(com.onesignal.OSNotificationGenerationJob p0) {
        boolean v0 = p0.isNotificationToDisplay();
        if (v0 == 0) {
            return;
        }
        StringBuilder v1 = new StringBuilder();
        v1.append("Marking restored or disabled notifications as dismissed: ");
        String v2 = p0.toString();
        v1.append(v2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        StringBuilder v0 = new StringBuilder();
        v0.append("android_notification_id = ");
        Integer v1 = p0.getAndroidId();
        v0.append(v1);
        String v0 = v0.toString();
        Context v1 = p0.getContext();
        OneSignalDbHelper v1 = OneSignalDbHelper.getInstance(v1);
        ContentValues v2 = new ContentValues();
        Integer v3 = Integer.valueOf(1);
        v2.put("dismissed", v3);
        v1.update("notification", v2, v0, 0);
        Context p0 = p0.getContext();
        BadgeCountUpdater.update(v1, p0);
    }

    private static void maximizeButtonsFromBundle(android.os.Bundle p0) {
        boolean v6 = p0.containsKey("o");
        if (v6 == 0) {
            return;
        }
        try {
            String v7 = p0.getString("custom");
            JSONObject v6 = new JSONObject(v7);
            boolean v7 = v6.has("a");
            if (v7 != 0) {
                JSONObject v7 = v6.getJSONObject("a");
            } else {
                JSONObject v7 = new JSONObject();
            }
            String v9 = p0.getString("o");
            JSONArray v8 = new JSONArray(v9);
            p0.remove("o");
            int v9 = v8.length();
            if (0 < v9) {
                JSONObject v9 = v8.getJSONObject(0);
                String v10 = v9.getString("n");
                v9.remove("n");
                boolean v11 = v9.has("i");
                if (v11 != 0) {
                    String v11 = v9.getString("i");
                    v9.remove("i");
                } else {
                }
                v9.put("id", v10);
                v9.put("text", v10);
                boolean v10 = v9.has("p");
                if (v10 != 0) {
                    String v11 = v9.getString("p");
                    v9.put("icon", v11);
                    v9.remove("p");
                }
                // loop back -> :goto_39
            }
            v7.put("actionButtons", v8);
            v7.put("actionId", "__DEFAULT__");
            boolean v0 = v6.has("a");
            if (v0 == 0) {
                v6.put("a", v7);
            }
            String v0 = v6.toString();
            p0.putString("custom", v0);
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    static org.json.JSONArray newJsonArray(org.json.JSONObject p0) {
        JSONArray v0 = new JSONArray();
        JSONArray p0 = v0.put(p0);
        return p0;
    }

    static void processBundleFromReceiver(android.content.Context p0, android.os.Bundle p1, com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback p2) {
        NotificationBundleProcessor$ProcessedBundleResult v0 = new NotificationBundleProcessor$ProcessedBundleResult();
        boolean v1 = OSNotificationFormatHelper.isOneSignalBundle(p1);
        if (v1 == 0) {
            p2.onBundleProcessed(v0);
            return;
        }
        v0.setOneSignalPayload(1);
        NotificationBundleProcessor.maximizeButtonsFromBundle(p1);
        boolean v2 = OSInAppMessagePreviewHandler.notificationReceived(p0, p1);
        if (v2 != 0) {
            v0.setInAppPreviewShown(1);
            p2.onBundleProcessed(v0);
            return;
        }
        NotificationBundleProcessor$2 v1 = new NotificationBundleProcessor$2(v0, p2);
        NotificationBundleProcessor.startNotificationProcessing(p0, p1, v0, v1);
    }

    private static void processCollapseKey(com.onesignal.OSNotificationGenerationJob p0) {
        boolean v0 = p0.isRestoring();
        if (v0 != 0) {
            return;
        }
        JSONObject v0 = p0.getJsonPayload();
        boolean v0 = v0.has("collapse_key");
        if (v0 != 0) {
            JSONObject v0 = p0.getJsonPayload();
            String v0 = v0.optString("collapse_key");
            boolean v0 = "do_not_collapse".equals(v0);
            if (v0 != 0) {
            } else {
                JSONObject v0 = p0.getJsonPayload();
                String v0 = v0.optString("collapse_key");
                Context v1 = p0.getContext();
                OneSignalDbHelper v2 = OneSignalDbHelper.getInstance(v1);
                String[] v4 = new String[]{"android_notification_id"};
                String[] v6 = new String[]{v0};
                Cursor v0 = v2.query("notification", v4, "collapse_id = ? AND dismissed = 0 AND opened = 0 ", v6, 0, 0, 0);
                boolean v2 = v0.moveToFirst();
                if (v2 != 0) {
                    int v1 = v0.getColumnIndex("android_notification_id");
                    int v1 = v0.getInt(v1);
                    OSNotification p0 = p0.getNotification();
                    p0.setAndroidNotificationId(v1);
                }
                v0.close();
            }
        }
    }

    static void processFromFCMIntentService(android.content.Context p0, com.onesignal.BundleCompat p1) {
        OneSignal.initWithContext(p0);
        try {
            String v7 = p1.getString("json_payload");
            if (v7 == 0) {
                StringBuilder v0 = new StringBuilder();
                v0.append("json_payload key is nonexistent from mBundle passed to ProcessFromFCMIntentService: ");
                v0.append(p1);
                String p1 = v0.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p1);
                return;
            }
            JSONObject v1 = new JSONObject(v7);
            boolean v4 = p1.getBoolean("is_restoring", 0);
            Long v2 = p1.getLong("timestamp");
            long v8 = v2.longValue();
            boolean v2 = p1.containsKey(v0);
            if (v2 != 0) {
                Integer p1 = p1.getInt(v0);
                int p1 = p1.intValue();
            } else {
            }
            new NotificationBundleProcessor$1().<init>(v4, v1, OneSignal$LOG_LEVEL.ERROR, 0, v7, v8, v9);
            OneSignal.notValidOrDuplicated(OneSignal$LOG_LEVEL.ERROR, v1, new NotificationBundleProcessor$1());
        }
        catch (JSONException e) {
            e.printStackTrace();
        }
    }

    static int processJobForDisplay(com.onesignal.OSNotificationController p0, boolean p1) {
        int p0 = NotificationBundleProcessor.processJobForDisplay(p0, 0, p1);
        return p0;
    }

    private static int processJobForDisplay(com.onesignal.OSNotificationController p0, boolean p1, boolean p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Starting processJobForDisplay opened: ");
        v1.append(p1);
        v1.append(" fromBackgroundLogic: ");
        v1.append(p2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        OSNotificationGenerationJob v0 = p0.getNotificationJob();
        NotificationBundleProcessor.processCollapseKey(v0);
        Integer v1 = v0.getAndroidId();
        int v1 = v1.intValue();
        boolean v2 = NotificationBundleProcessor.shouldDisplayNotification(v0);
        if (v2 != 0) {
            v0.setIsNotificationToDisplay(1);
            if (p2 != 0) {
                boolean p2 = OneSignal.shouldFireForegroundHandlers(v0);
                if (p2 != 0) {
                    p0.setFromBackgroundLogic(0);
                    OneSignal.fireForegroundHandlers(p0);
                    return v1;
                }
            }
            boolean v3 = GenerateNotification.displayNotification(v0);
        }
        boolean p2 = v0.isRestoring();
        if (p2 == 0) {
            NotificationBundleProcessor.processNotification(v0, p1, v3);
            OSNotificationGenerationJob p0 = p0.getNotificationJob();
            JSONObject p0 = p0.getJsonPayload();
            String p0 = OSNotificationFormatHelper.getOSNotificationIdFromJson(p0);
            OSNotificationWorkManager.removeNotificationIdProcessed(p0);
            OneSignal.handleNotificationReceived(v0);
        }
        return v1;
    }

    static int processJobForDisplay(com.onesignal.OSNotificationGenerationJob p0, boolean p1) {
        boolean v1 = p0.isRestoring();
        OSNotificationController v0 = new OSNotificationController(p0, v1, 1);
        int p0 = NotificationBundleProcessor.processJobForDisplay(v0, 0, p1);
        return p0;
    }

    static void processNotification(com.onesignal.OSNotificationGenerationJob p0, boolean p1, boolean p2) {
        NotificationBundleProcessor.saveNotification(p0, p1);
        if (p2 == 0) {
            NotificationBundleProcessor.markNotificationAsDismissed(p0);
            return;
        }
        String p1 = p0.getApiNotificationId();
        Context p0 = p0.getContext();
        OSReceiveReceiptController p2 = OSReceiveReceiptController.getInstance();
        p2.beginEnqueueingWork(p0, p1);
        OSSessionManager p0 = OneSignal.getSessionManager();
        p0.onNotificationReceived(p1);
    }

    private static void saveNotification(com.onesignal.OSNotificationGenerationJob p0, boolean p1) {
        StringBuilder v3 = new StringBuilder();
        v3.append("Saving Notification job: ");
        String v4 = p0.toString();
        v3.append(v4);
        String v3 = v3.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v3);
        Context v3 = p0.getContext();
        JSONObject v4 = p0.getJsonPayload();
        try {
            JSONObject v5 = p0.getJsonPayload();
            JSONObject v5 = NotificationBundleProcessor.getCustomJSONObject(v5);
            Context v6 = p0.getContext();
            OneSignalDbHelper v6 = OneSignalDbHelper.getInstance(v6);
            boolean v7 = p0.isNotificationToDisplay();
        }
        if (v7 != 0) {
            try {
                StringBuilder v7 = new StringBuilder();
                v7.append("android_notification_id = ");
                Integer v11 = p0.getAndroidId();
                v7.append(v11);
                String v7 = v7.toString();
                ContentValues v11 = new ContentValues();
                Integer v13 = Integer.valueOf(1);
                v11.put("dismissed", v13);
                v6.update("notification", v11, v7, 0);
                BadgeCountUpdater.update(v6, v3);
            }
            ContentValues v7 = new ContentValues();
            String v5 = v5.optString("i");
            v7.put("notification_id", v5);
            boolean v5 = v4.has("grp");
            if (v5 != 0) {
                String v0 = v4.optString("grp");
                v7.put("group_id", v0);
            }
            boolean v0 = v4.has("collapse_key");
            if (v0 != 0) {
                String v5 = v4.optString("collapse_key");
                boolean v0 = "do_not_collapse".equals(v5);
                if (v0 == 0) {
                    String v1 = v4.optString("collapse_key");
                    v7.put("collapse_id", v1);
                }
            }
            if (p1 != 0) {
            } else {
            }
            Integer v1 = Integer.valueOf(0);
            v7.put("opened", v1);
            if (p1 == 0) {
                Integer v1 = p0.getAndroidId();
                v7.put("android_notification_id", v1);
            }
            CharSequence v0 = p0.getTitle();
            if (v0 != 0) {
                CharSequence v1 = p0.getTitle();
                String v1 = v1.toString();
                v7.put("title", v1);
            }
            CharSequence v0 = p0.getBody();
            if (v0 != 0) {
                CharSequence p0 = p0.getBody();
                String p0 = p0.toString();
                v7.put("message", p0);
            }
            OSTime v0 = OneSignal.getTime();
            long v0 = v0.getCurrentTimeMillis();
            long v0 = v4.optLong("google.sent_time", v0, v1);
            int p0 = v4.optInt("google.ttl", 259200);
            Long v0 = Long.valueOf(((v0 / 1000) + ((long) p0)), v1);
            v7.put("expire_time", v0);
            String v0 = v4.toString();
            v7.put("full_data", v0);
            v6.insertOrThrow("notification", 0, v7);
            StringBuilder p0 = new StringBuilder();
            p0.append("Notification saved values: ");
            String v0 = v7.toString();
            p0.append(v0);
            String p0 = p0.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
            if (p1 == 0) {
                BadgeCountUpdater.update(v6, v3);
            }
            catch (JSONException e) {
                catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static boolean shouldDisplayNotification(com.onesignal.OSNotificationGenerationJob p0) {
        boolean v0 = p0.hasExtender();
        if (v0 == 0) {
            JSONObject p0 = p0.getJsonPayload();
            String p0 = p0.optString("alert");
            boolean p0 = OSUtils.isStringNotEmpty(p0);
            if (p0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    private static void startNotificationProcessing(android.content.Context p0, android.os.Bundle p1, com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p2, com.onesignal.NotificationBundleProcessor$NotificationProcessingCallback p3) {
        JSONObject v10 = NotificationBundleProcessor.bundleAsJSONObject(p1);
        OSTime v0 = OneSignal.getTime();
        long v0 = v0.getCurrentTimeMillis();
        boolean v2 = p1.getBoolean("is_restoring", 0);
        String v0 = p1.getString("pri", "0");
        int v0 = Integer.parseInt(v0);
        if (v0 > 9) {
        } else {
        }
        new NotificationBundleProcessor$3().<init>(v2, p0, p1, p3, v10, (v0 / 1000), v7, 0, p2);
        OneSignal.notValidOrDuplicated(p0, v10, new NotificationBundleProcessor$3());
    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$1 ===
    // Source file: SourceFile
    class NotificationBundleProcessor$1 implements com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback {
        final android.content.Context val$context;
        final int val$finalAndroidNotificationId;
        final boolean val$isRestoring;
        final org.json.JSONObject val$jsonPayload;
        final String val$jsonStrPayload;
        final long val$shownTimeStamp;

        NotificationBundleProcessor$1(boolean p0, org.json.JSONObject p1, android.content.Context p2, int p3, String p4, long p5) {
            this.val$isRestoring = p0;
            this.val$jsonPayload = p1;
            this.val$context = p2;
            this.val$finalAndroidNotificationId = p3;
            this.val$jsonStrPayload = p4;
            this.val$shownTimeStamp = p5;
            super();
        }

        public void onResult(boolean p0) {
            if (this.val$isRestoring == 0) {
                if (p0 != 0) {
                    return;
                }
            }
            String v1 = OSNotificationFormatHelper.getOSNotificationIdFromJson(this.val$jsonPayload);
            OSNotificationWorkManager.beginEnqueueingWork(this.val$context, v1, this.val$finalAndroidNotificationId, this.val$jsonStrPayload, this.val$shownTimeStamp, v5, this.val$isRestoring, 0);
            if (this.val$isRestoring != 0) {
                OSUtils.sleep(100);
            }
        }

    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$2 ===
    // Source file: SourceFile
    class NotificationBundleProcessor$2 implements com.onesignal.NotificationBundleProcessor$NotificationProcessingCallback {
        final com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback val$bundleReceiverCallback;
        final com.onesignal.NotificationBundleProcessor$ProcessedBundleResult val$bundleResult;

        NotificationBundleProcessor$2(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0, com.onesignal.NotificationBundleProcessor$ProcessBundleReceiverCallback p1) {
            this.val$bundleResult = p0;
            this.val$bundleReceiverCallback = p1;
            super();
        }

        public void onResult(boolean p0) {
            if (p0 == 0) {
                this.val$bundleResult.setDup(1);
            }
            this.val$bundleReceiverCallback.onBundleProcessed(this.val$bundleResult);
        }

    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$3 ===
    // Source file: SourceFile
    class NotificationBundleProcessor$3 implements com.onesignal.OSNotificationDataController$InvalidOrDuplicateNotificationCallback {
        final android.os.Bundle val$bundle;
        final com.onesignal.NotificationBundleProcessor$ProcessedBundleResult val$bundleResult;
        final android.content.Context val$context;
        final boolean val$isHighPriority;
        final boolean val$isRestoring;
        final org.json.JSONObject val$jsonPayload;
        final com.onesignal.NotificationBundleProcessor$NotificationProcessingCallback val$notificationProcessingCallback;
        final long val$timestamp;

        NotificationBundleProcessor$3(boolean p0, android.content.Context p1, android.os.Bundle p2, com.onesignal.NotificationBundleProcessor$NotificationProcessingCallback p3, org.json.JSONObject p4, long p5, boolean p6, com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p7) {
            this.val$isRestoring = p0;
            this.val$context = p1;
            this.val$bundle = p2;
            this.val$notificationProcessingCallback = p3;
            this.val$jsonPayload = p4;
            this.val$timestamp = p5;
            this.val$isHighPriority = p7;
            this.val$bundleResult = p8;
            super();
        }

        public void onResult(boolean p0) {
            if (this.val$isRestoring == 0) {
                if (p0 != 0) {
                    StringBuilder v0 = new StringBuilder();
                    v0.append("startNotificationProcessing returning, with context: ");
                    v0.append(this.val$context);
                    v0.append(" and bundle: ");
                    v0.append(this.val$bundle);
                    String v0 = v0.toString();
                    OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v0);
                    this.val$notificationProcessingCallback.onResult(0);
                    return;
                }
            }
            String v3 = OSNotificationFormatHelper.getOSNotificationIdFromJson(this.val$jsonPayload);
            boolean p0 = this.val$bundle.containsKey("android_notif_id");
            if (p0 != 0) {
                int v1 = this.val$bundle.getInt("android_notif_id");
            }
            String v5 = this.val$jsonPayload.toString();
            OSNotificationWorkManager.beginEnqueueingWork(this.val$context, v3, v1, v5, this.val$timestamp, v7, this.val$isRestoring, this.val$isHighPriority);
            this.val$bundleResult.setWorkManagerProcessing(1);
            this.val$notificationProcessingCallback.onResult(1);
        }

    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$NotificationProcessingCallback ===
    // Source file: SourceFile
    abstract interface NotificationBundleProcessor$NotificationProcessingCallback {
        public abstract void onResult(boolean p0);

    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$ProcessBundleReceiverCallback ===
    // Source file: SourceFile
    abstract interface NotificationBundleProcessor$ProcessBundleReceiverCallback {
        public abstract void onBundleProcessed(com.onesignal.NotificationBundleProcessor$ProcessedBundleResult p0);

    }

    // === Inner / Anonymous Class: NotificationBundleProcessor$ProcessedBundleResult ===
    // Source file: SourceFile
    class NotificationBundleProcessor$ProcessedBundleResult {
        private boolean inAppPreviewShown;
        private boolean isDup;
        private boolean isOneSignalPayload;
        private boolean isWorkManagerProcessing;

        NotificationBundleProcessor$ProcessedBundleResult() {
            super();
        }

        boolean isDup() {
            return this.isDup;
        }

        public boolean isWorkManagerProcessing() {
            return this.isWorkManagerProcessing;
        }

        boolean processed() {
            if (this.isOneSignalPayload != 0) {
                if (this.isDup == 0) {
                    if (this.inAppPreviewShown == 0) {
                        if (this.isWorkManagerProcessing != 0) {
                        } else {
                        } else {
                        }
                        return 1;
                    }
                }
            }
        }

        void setDup(boolean p0) {
            this.isDup = p0;
        }

        public void setInAppPreviewShown(boolean p0) {
            this.inAppPreviewShown = p0;
        }

        void setOneSignalPayload(boolean p0) {
            this.isOneSignalPayload = p0;
        }

        public void setWorkManagerProcessing(boolean p0) {
            this.isWorkManagerProcessing = p0;
        }

    }
}
