package com.onesignal;

import android.content.ContentValues;
import android.database.Cursor;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
class OSInAppMessageRepository {
    static final long IAM_CACHE_DATA_LIFETIME;
    static final String IAM_DATA_RESPONSE_RETRY_KEY;
    private final com.onesignal.OneSignalDbHelper dbHelper;
    private int htmlNetworkRequestAttemptCount;
    private final com.onesignal.OSLogger logger;
    private final com.onesignal.OSSharedPreferences sharedPreferences;

    OSInAppMessageRepository(com.onesignal.OneSignalDbHelper p0, com.onesignal.OSLogger p1, com.onesignal.OSSharedPreferences p2) {
        super();
        this.htmlNetworkRequestAttemptCount = 0;
        this.dbHelper = p0;
        this.logger = p1;
        this.sharedPreferences = p2;
    }

    static void access$000(com.onesignal.OSInAppMessageRepository p0, String p1, String p2) {
        p0.printHttpSuccessForInAppMessageRequest(p1, p2);
    }

    static void access$100(com.onesignal.OSInAppMessageRepository p0, java.util.Set p1) {
        p0.saveClickedMessagesId(p1);
    }

    static void access$200(com.onesignal.OSInAppMessageRepository p0, String p1, int p2, String p3) {
        p0.printHttpErrorForInAppMessageRequest(p1, p2, p3);
    }

    static void access$300(com.onesignal.OSInAppMessageRepository p0, java.util.Set p1) {
        p0.saveImpressionedMessages(p1);
    }

    static int access$400(com.onesignal.OSInAppMessageRepository p0) {
        return p0.htmlNetworkRequestAttemptCount;
    }

    static int access$402(com.onesignal.OSInAppMessageRepository p0, int p1) {
        p0.htmlNetworkRequestAttemptCount = p1;
        return p1;
    }

    static int access$408(com.onesignal.OSInAppMessageRepository p0) {
        p0.htmlNetworkRequestAttemptCount = (p0.htmlNetworkRequestAttemptCount + 1);
        return p0.htmlNetworkRequestAttemptCount;
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    private void cleanInAppMessageClickedClickIds(java.util.Set p0) {
        if (p0 != 0) {
            int v0 = p0.size();
            if (v0 > 0) {
                Set v1 = OneSignalPrefs.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", 0);
                if (v1 != 0) {
                    int v3 = v1.size();
                    if (v3 > 0) {
                        v1.removeAll(p0);
                        OneSignalPrefs.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", v1);
                    }
                }
            }
        }
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    private void cleanInAppMessageIds(java.util.Set p0) {
        if (p0 != 0) {
            int v0 = p0.size();
            if (v0 > 0) {
                Set v3 = OneSignalPrefs.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISPLAYED_IAMS", 0);
                Set v2 = OneSignalPrefs.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_IMPRESSIONED_IAMS", 0);
                if (v3 != 0) {
                    int v5 = v3.size();
                    if (v5 > 0) {
                        v3.removeAll(p0);
                        OneSignalPrefs.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISPLAYED_IAMS", v3);
                    }
                }
                if (v2 != 0) {
                    int v1 = v2.size();
                    if (v1 > 0) {
                        v2.removeAll(p0);
                        OneSignalPrefs.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_IMPRESSIONED_IAMS", v2);
                    }
                }
            }
        }
    }

    private String htmlPathForMessage(String p0, String p1, String p2) {
        if (p1 == 0) {
            StringBuilder p2 = new StringBuilder();
            p2.append("Unable to find a variant for in-app message ");
            p2.append(p0);
            String p0 = p2.toString();
            this.logger.error(p0);
            return 0;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("in_app_messages/");
        v0.append(0);
        v0.append("/variants/");
        v0.append(this.logger);
        v0.append("/html?app_id=");
        v0.append(p2);
        String p0 = v0.toString();
        return p0;
    }

    private void printHttpErrorForInAppMessageRequest(String p0, int p1, String p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Encountered a ");
        v1.append(p1);
        v1.append(" error while attempting in-app message ");
        v1.append(p0);
        v1.append(" request: ");
        v1.append(p2);
        String p0 = v1.toString();
        this.logger.error(p0);
    }

    private void printHttpSuccessForInAppMessageRequest(String p0, String p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("Successful post for in-app message ");
        v1.append(p0);
        v1.append(" request: ");
        v1.append(p1);
        String p0 = v1.toString();
        this.logger.debug(p0);
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    private void saveClickedMessagesId(java.util.Set p0) {
        this.sharedPreferences.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", p0);
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    private void saveImpressionedMessages(java.util.Set p0) {
        this.sharedPreferences.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_IMPRESSIONED_IAMS", p0);
    }

    void cleanCachedInAppMessages() {
        synchronized (this) {
            try {
                new String[][2][0] = "message_id";
                new String[][2][1] = "click_ids";
                long v1 = System.currentTimeMillis();
                String v1 = String.valueOf(((v1 / 1000) - 15552000), v2);
                String[] v9 = new String[]{v1};
                Set v10 = OSUtils.newConcurrentSet();
                Set v11 = OSUtils.newConcurrentSet();
            }
            try {
                Cursor v12 = this.dbHelper.query("in_app_message", new String[][2], "last_display < ?", v9, 0, 0, 0);
                if (v12 != 0) {
                    int v1 = v12.getCount();
                    if (v1 == 0) {
                    } else {
                        boolean v1 = v12.moveToFirst();
                        if (v1 != 0) {
                            int v1 = v12.getColumnIndex("message_id");
                            String v1 = v12.getString(v1);
                            int v2 = v12.getColumnIndex("click_ids");
                            String v2 = v12.getString(v2);
                            v10.add(v1);
                            JSONArray v1 = new JSONArray(v2);
                            Set v1 = OSUtils.newStringSetFromJSONArray(v1);
                            v11.addAll(v1);
                            boolean v1 = v12.moveToNext();
                        }
                        if (v1 != 0) { /* -> :cond_48 */ }
                    }
                    try {
                        boolean v1 = v12.isClosed();
                        if (v1 == 0) {
                            v12.close();
                        }
                        try {
                            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "Attempted to clean 6 month old IAM data, but none exists!");
                        }
                        if (v12 != 0) {
                            try {
                                boolean v0 = v12.isClosed();
                                if (v0 == 0) {
                                v12.close();
                                }
                            }
                        }
                        return;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                catch (JSONException e) {
                                catch (JSONException e) {
                                try {
                                e.printStackTrace();
                                }
                                if (v12 == 0) { /* -> :cond_9e */ }
                                try {
                                boolean v1 = v12.isClosed();
                                if (v1 != 0) { /* -> :cond_9e */ }
                                // loop back -> :goto_77
                                this.dbHelper.delete("in_app_message", e, v9);
                                this.cleanInAppMessageIds(v10);
                                this.cleanInAppMessageClickedClickIds(v11);
                                }
                                }
                                return;
                                if (v12 == 0) { /* -> :cond_b8 */ }
                                try {
                                boolean v1 = v12.isClosed();
                                if (v1 != 0) { /* -> :cond_b8 */ }
                                v12.close();
                                throw e;
                                }
                                catch (Throwable e) {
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
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Signature: ()Ljava/util/List<Lcom/onesignal/OSInAppMessageInternal;>;
    java.util.List getCachedInAppMessages() {
        synchronized (this) {
            try {
                ArrayList v0 = new ArrayList();
            }
            try {
                Cursor v1 = this.dbHelper.query("in_app_message", 0, 0, 0, 0, 0, 0);
                boolean v2 = v1.moveToFirst();
                if (v2 != 0) {
                    int v2 = v1.getColumnIndex("message_id");
                    String v2 = v1.getString(v2);
                    int v3 = v1.getColumnIndex("click_ids");
                    String v3 = v1.getString(v3);
                    int v4 = v1.getColumnIndex("display_quantity");
                    int v4 = v1.getInt(v4);
                    int v5 = v1.getColumnIndex("last_display");
                    long v5 = v1.getLong(v5);
                    int v7 = v1.getColumnIndex("displayed_in_session");
                    int v7 = v1.getInt(v7);
                    if (v7 == 1) {
                    } else {
                    }
                    JSONArray v7 = new JSONArray(v3);
                    Set v3 = OSUtils.newStringSetFromJSONArray(v7);
                    OSInAppMessageRedisplayStats v9 = new OSInAppMessageRedisplayStats(v4, v5, 0);
                    OSInAppMessageInternal v7 = new OSInAppMessageInternal(v2, v3, 0, v9);
                    v0.add(v7);
                    boolean v2 = v1.moveToNext();
                }
                if (v2 != 0) { /* -> :cond_1b */ }
            }
            try {
                boolean v2 = v1.isClosed();
                if (v2 == 0) {
                    v1.close();
                }
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (JSONException e) {
                            try {
                                OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, "Generating JSONArray from iam click ids:JSON Failed.", e);
                            }
                            if (v1 != 0) {
                                try {
                                boolean v2 = v1.isClosed();
                                }
                                if (v2 == 0) {
                                // loop back -> :goto_74
                                }
                            }
                        }
                        return e;
                        if (v1 != 0) {
                            try {
                                boolean v2 = v1.isClosed();
                                if (v2 == 0) {
                                v1.close();
                                }
                            }
                            throw e;
                        }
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
                }
            }
        }
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    java.util.Set getClickedMessagesId() {
        Set v0 = this.sharedPreferences.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CLICKED_CLICK_IDS_IAMS", 0);
        return v0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    java.util.Set getDismissedMessagesId() {
        Set v0 = this.sharedPreferences.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISPLAYED_IAMS", 0);
        return v0;
    }

    void getIAMData(String p0, String p1, String p2, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p3) {
        String p0 = this.htmlPathForMessage(p1, p2, p0);
        OSInAppMessageRepository$8 p1 = new OSInAppMessageRepository$8(this, p3);
        OneSignalRestClient.get(p0, p1, 0);
    }

    void getIAMPreviewData(String p0, String p1, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p2) {
        StringBuilder v0 = new StringBuilder();
        v0.append("in_app_messages/device_preview?preview_id=");
        v0.append(p1);
        v0.append("&app_id=");
        v0.append(p0);
        String p0 = v0.toString();
        OSInAppMessageRepository$7 p1 = new OSInAppMessageRepository$7(this, p2);
        OneSignalRestClient.get(p0, p1, 0);
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    java.util.Set getImpressionesMessagesId() {
        Set v0 = this.sharedPreferences.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_IMPRESSIONED_IAMS", 0);
        return v0;
    }

    java.util.Date getLastTimeInAppDismissed() {
        String v0 = this.sharedPreferences.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_LAST_TIME_IAM_DISMISSED", 0);
        if (v0 == 0) {
            return 0;
        }
        SimpleDateFormat v1 = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        try {
            Date v0 = v1.parse(v0);
        }
        return v0;
        catch (ParseException e) {
            String v0 = e.getLocalizedMessage();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.ERROR, v0);
            return 0;
        }
    }

    String getSavedIAMs() {
        String v0 = this.sharedPreferences.getString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CACHED_IAMS", 0);
        return v0;
    }

    // Signature: ()Ljava/util/Set<Ljava/lang/String;>;
    java.util.Set getViewPageImpressionedIds() {
        Set v0 = this.sharedPreferences.getStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", 0);
        return v0;
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    void saveDismissedMessagesId(java.util.Set p0) {
        this.sharedPreferences.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_DISPLAYED_IAMS", p0);
    }

    void saveIAMs(String p0) {
        this.sharedPreferences.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_CACHED_IAMS", p0);
    }

    void saveInAppMessage(com.onesignal.OSInAppMessageInternal p0) {
        synchronized (this) {
            try {
                ContentValues v0 = new ContentValues();
                v0.put("message_id", p0.messageId);
                OSInAppMessageRedisplayStats v2 = p0.getRedisplayStats();
                int v2 = v2.getDisplayQuantity();
                Integer v2 = Integer.valueOf(v2);
                v0.put("display_quantity", v2);
                OSInAppMessageRedisplayStats v2 = p0.getRedisplayStats();
                long v2 = v2.getLastDisplayTime();
                Long v2 = Long.valueOf(v2, v3);
                v0.put("last_display", v2);
                Set v2 = p0.getClickedClickIds();
                String v2 = v2.toString();
                v0.put("click_ids", v2);
                boolean v2 = p0.isDisplayedInSession();
                Boolean v2 = Boolean.valueOf(v2);
                v0.put("displayed_in_session", v2);
                new String[][1][0] = p0.messageId;
                int p0 = this.dbHelper.update("in_app_message", v0, "message_id = ?", new String[][1]);
                if (p0 == 0) {
                    this.dbHelper.insert("in_app_message", 0, v0);
                }
            }
        }
        return;
        catch (Throwable e) {
        }
        throw e;
    }

    void saveLastTimeInAppDismissed(java.util.Date p0) {
        if (p0 != 0) {
            String p0 = p0.toString();
        } else {
        }
        this.sharedPreferences.saveString(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_LAST_TIME_IAM_DISMISSED", 0);
    }

    // Signature: (Ljava/util/Set<Ljava/lang/String;>;)V
    void saveViewPageImpressionedIds(java.util.Set p0) {
        this.sharedPreferences.saveStringSet(OneSignalPrefs.PREFS_ONESIGNAL, "PREFS_OS_PAGE_IMPRESSIONED_IAMS", p0);
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/util/Set<Ljava/lang/String;>;Lcom/onesignal/OSInAppMessageRepository$OSInAppMessageRequestResponse;)V
    void sendIAMClick(String p0, String p1, String p2, int p3, String p4, String p5, boolean p6, java.util.Set p7, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p8) {
        try {
            new OSInAppMessageRepository$1().<init>(this, p0, p3, p1, p5, p2, p6);
            StringBuilder v1 = new StringBuilder();
            v1.append("in_app_messages/");
            v1.append(p4);
            v1.append("/click");
            String v1 = v1.toString();
            OSInAppMessageRepository$2 v2 = new OSInAppMessageRepository$2(this, p7, p8);
            OneSignalRestClient.post(v1, new OSInAppMessageRepository$1(), v2);
        }
        catch (JSONException e) {
            e.printStackTrace();
            this.logger.error("Unable to execute in-app message action HTTP request due to invalid JSON");
        }
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/Set<Ljava/lang/String;>;Lcom/onesignal/OSInAppMessageRepository$OSInAppMessageRequestResponse;)V
    void sendIAMImpression(String p0, String p1, String p2, int p3, String p4, java.util.Set p5, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p6) {
        try {
            new OSInAppMessageRepository$5().<init>(this, p0, p1, p2, p3);
            StringBuilder p0 = new StringBuilder();
            p0.append("in_app_messages/");
            p0.append(p4);
            p0.append("/impression");
            String p0 = p0.toString();
            OSInAppMessageRepository$6 p1 = new OSInAppMessageRepository$6(this, p5, p6);
            OneSignalRestClient.post(p0, new OSInAppMessageRepository$5(), p1);
        }
        catch (JSONException e) {
            e.printStackTrace();
            this.logger.error("Unable to execute in-app message impression HTTP request due to invalid JSON");
        }
    }

    // Signature: (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/Set<Ljava/lang/String;>;Lcom/onesignal/OSInAppMessageRepository$OSInAppMessageRequestResponse;)V
    void sendIAMPageImpression(String p0, String p1, String p2, int p3, String p4, String p5, java.util.Set p6, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p7) {
        try {
            new OSInAppMessageRepository$3().<init>(this, p0, p1, p2, p3, p5);
            StringBuilder v1 = new StringBuilder();
            v1.append("in_app_messages/");
            v1.append(p4);
            v1.append("/pageImpression");
            String v1 = v1.toString();
            OSInAppMessageRepository$4 v2 = new OSInAppMessageRepository$4(this, p6, p7);
            OneSignalRestClient.post(v1, new OSInAppMessageRepository$3(), v2);
        }
        catch (JSONException e) {
            e.printStackTrace();
            this.logger.error("Unable to execute in-app message impression HTTP request due to invalid JSON");
        }
    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$1 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$1 extends org.json.JSONObject {
        final com.onesignal.OSInAppMessageRepository this$0;
        final String val$appId;
        final String val$clickId;
        final int val$deviceType;
        final boolean val$isFirstClick;
        final String val$userId;
        final String val$variantId;

        OSInAppMessageRepository$1(com.onesignal.OSInAppMessageRepository p0, String p1, int p2, String p3, String p4, String p5, boolean p6) {
            this.this$0 = p0;
            this.val$appId = p1;
            this.val$deviceType = p2;
            this.val$userId = p3;
            this.val$clickId = p4;
            this.val$variantId = p5;
            this.val$isFirstClick = p6;
            super();
            this.put("app_id", p1);
            this.put("device_type", p2);
            this.put("player_id", p3);
            this.put("click_id", p4);
            this.put("variant_id", p5);
            if (p6 != 0) {
                this.put("first_click", 1);
            }
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$2 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$2 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSInAppMessageRepository this$0;
        final java.util.Set val$clickedMessagesId;
        final com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse val$requestResponse;

        OSInAppMessageRepository$2(com.onesignal.OSInAppMessageRepository p0, java.util.Set p1, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p2) {
            this.this$0 = p0;
            this.val$clickedMessagesId = p1;
            this.val$requestResponse = p2;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OSInAppMessageRepository.access$200(this.this$0, "engagement", p0, p1);
            this.val$requestResponse.onFailure(p1);
        }

        void onSuccess(String p0) {
            OSInAppMessageRepository.access$000(this.this$0, "engagement", p0);
            OSInAppMessageRepository.access$100(this.this$0, this.val$clickedMessagesId);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$3 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$3 extends org.json.JSONObject {
        final com.onesignal.OSInAppMessageRepository this$0;
        final String val$appId;
        final int val$deviceType;
        final String val$pageId;
        final String val$userId;
        final String val$variantId;

        OSInAppMessageRepository$3(com.onesignal.OSInAppMessageRepository p0, String p1, String p2, String p3, int p4, String p5) {
            this.this$0 = p0;
            this.val$appId = p1;
            this.val$userId = p2;
            this.val$variantId = p3;
            this.val$deviceType = p4;
            this.val$pageId = p5;
            super();
            this.put("app_id", p1);
            this.put("player_id", p2);
            this.put("variant_id", p3);
            this.put("device_type", p4);
            this.put("page_id", p5);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$4 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$4 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSInAppMessageRepository this$0;
        final com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse val$requestResponse;
        final java.util.Set val$viewedPageIds;

        OSInAppMessageRepository$4(com.onesignal.OSInAppMessageRepository p0, java.util.Set p1, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p2) {
            this.this$0 = p0;
            this.val$viewedPageIds = p1;
            this.val$requestResponse = p2;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OSInAppMessageRepository.access$200(this.this$0, "page impression", p0, p1);
            this.val$requestResponse.onFailure(p1);
        }

        void onSuccess(String p0) {
            OSInAppMessageRepository.access$000(this.this$0, "page impression", p0);
            this.this$0.saveViewPageImpressionedIds(this.val$viewedPageIds);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$5 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$5 extends org.json.JSONObject {
        final com.onesignal.OSInAppMessageRepository this$0;
        final String val$appId;
        final int val$deviceType;
        final String val$userId;
        final String val$variantId;

        OSInAppMessageRepository$5(com.onesignal.OSInAppMessageRepository p0, String p1, String p2, String p3, int p4) {
            this.this$0 = p0;
            this.val$appId = p1;
            this.val$userId = p2;
            this.val$variantId = p3;
            this.val$deviceType = p4;
            super();
            this.put("app_id", p1);
            this.put("player_id", p2);
            this.put("variant_id", p3);
            this.put("device_type", p4);
            this.put("first_impression", 1);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$6 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$6 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSInAppMessageRepository this$0;
        final java.util.Set val$impressionedMessages;
        final com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse val$requestResponse;

        OSInAppMessageRepository$6(com.onesignal.OSInAppMessageRepository p0, java.util.Set p1, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p2) {
            this.this$0 = p0;
            this.val$impressionedMessages = p1;
            this.val$requestResponse = p2;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OSInAppMessageRepository.access$200(this.this$0, "impression", p0, p1);
            this.val$requestResponse.onFailure(p1);
        }

        void onSuccess(String p0) {
            OSInAppMessageRepository.access$000(this.this$0, "impression", p0);
            OSInAppMessageRepository.access$300(this.this$0, this.val$impressionedMessages);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$7 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$7 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSInAppMessageRepository this$0;
        final com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse val$requestResponse;

        OSInAppMessageRepository$7(com.onesignal.OSInAppMessageRepository p0, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p1) {
            this.this$0 = p0;
            this.val$requestResponse = p1;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OSInAppMessageRepository.access$200(this.this$0, "html", p0, p1);
            this.val$requestResponse.onFailure(p1);
        }

        void onSuccess(String p0) {
            this.val$requestResponse.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$8 ===
    // Source file: SourceFile
    class OSInAppMessageRepository$8 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final com.onesignal.OSInAppMessageRepository this$0;
        final com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse val$requestResponse;

        OSInAppMessageRepository$8(com.onesignal.OSInAppMessageRepository p0, com.onesignal.OSInAppMessageRepository$OSInAppMessageRequestResponse p1) {
            this.this$0 = p0;
            this.val$requestResponse = p1;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            OSInAppMessageRepository.access$200(this.this$0, "html", p0, p1);
            JSONObject p1 = new JSONObject();
            boolean p0 = OSUtils.shouldRetryNetworkRequest(p0);
            if (p0 != 0) {
                int p0 = OSInAppMessageRepository.access$400(this.this$0);
                if (p0 >= OSUtils.MAX_NETWORK_REQUEST_ATTEMPT_COUNT) {
                } else {
                    OSInAppMessageRepository.access$408(this.this$0);
                    try {
                        p1.put("retry", 1);
                    }
                    catch (JSONException e) {
                        e.printStackTrace();
                        OSInAppMessageRepository.access$402(this.this$0, 0);
                        try {
                            p1.put("retry", 0);
                        }
                        catch (JSONException e) {
                            e.printStackTrace();
                            String p1 = p1.toString();
                            this.val$requestResponse.onFailure(p1);
                        }
                    }
                }
            }
        }

        void onSuccess(String p0) {
            OSInAppMessageRepository.access$402(this.this$0, 0);
            this.val$requestResponse.onSuccess(p0);
        }

    }

    // === Inner / Anonymous Class: OSInAppMessageRepository$OSInAppMessageRequestResponse ===
    // Source file: SourceFile
    abstract interface OSInAppMessageRepository$OSInAppMessageRequestResponse {
        public abstract void onFailure(String p0);

        public abstract void onSuccess(String p0);

    }
}
