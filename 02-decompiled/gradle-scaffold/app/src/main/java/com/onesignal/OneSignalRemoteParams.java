package com.onesignal;

import org.json.JSONArray;
import org.json.JSONObject;

// Source file: SourceFile
public class OneSignalRemoteParams {
    public static final int DEFAULT_INDIRECT_ATTRIBUTION_WINDOW;
    public static final int DEFAULT_NOTIFICATION_LIMIT;
    private static final String DIRECT_PARAM;
    private static final String DISABLE_GMS_MISSING_PROMPT;
    private static final String ENABLED_PARAM;
    private static final String FCM_API_KEY;
    private static final String FCM_APP_ID;
    private static final String FCM_PARENT_PARAM;
    private static final String FCM_PROJECT_ID;
    private static final String IAM_ATTRIBUTION_PARAM;
    private static final int INCREASE_BETWEEN_RETRIES;
    private static final String INDIRECT_PARAM;
    private static final String LOCATION_SHARED;
    private static final int MAX_WAIT_BETWEEN_RETRIES;
    private static final int MIN_WAIT_BETWEEN_RETRIES;
    private static final String NOTIFICATION_ATTRIBUTION_PARAM;
    private static final String OUTCOMES_V2_SERVICE_PARAM;
    private static final String OUTCOME_PARAM;
    private static final String REQUIRES_USER_PRIVACY_CONSENT;
    private static final String UNATTRIBUTED_PARAM;
    private static final String UNSUBSCRIBE_ON_NOTIFICATION_DISABLE;
    private static int androidParamsRetries;

    static {
        return;
    }

    public OneSignalRemoteParams() {
        super();
    }

    static int access$000() {
        return OneSignalRemoteParams.androidParamsRetries;
    }

    static int access$008() {
        OneSignalRemoteParams.androidParamsRetries = (OneSignalRemoteParams.androidParamsRetries + 1);
        return OneSignalRemoteParams.androidParamsRetries;
    }

    static void access$100(String p0, com.onesignal.OneSignalRemoteParams$Callback p1) {
        OneSignalRemoteParams.processJson(p0, p1);
    }

    static void access$200(org.json.JSONObject p0, com.onesignal.OneSignalRemoteParams$InfluenceParams p1) {
        OneSignalRemoteParams.processOutcomeJson(p0, p1);
    }

    static void makeAndroidParamsRequest(String p0, String p1, com.onesignal.OneSignalRemoteParams$Callback p2) {
        OneSignalRemoteParams$1 v0 = new OneSignalRemoteParams$1(p0, p1, p2);
        StringBuilder p2 = new StringBuilder();
        p2.append("apps/");
        p2.append(p0);
        p2.append("/android_params.js");
        String p0 = p2.toString();
        if (p1 != 0) {
            StringBuilder p2 = new StringBuilder();
            p2.append(p0);
            p2.append("?player_id=");
            p2.append(p1);
            String p0 = p2.toString();
        }
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, "Starting request to get Android parameters.");
        OneSignalRestClient.get(p0, v0, "CACHE_KEY_REMOTE_PARAMS");
    }

    private static void processJson(String p0, com.onesignal.OneSignalRemoteParams$Callback p1) {
        try {
            JSONObject v0 = new JSONObject(p0);
        }
        OneSignalRemoteParams$2 p0 = new OneSignalRemoteParams$2(v0);
        p1.complete(p0);
        return;
        catch (JSONException e) {
            catch (NullPointerException e) {
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "Error parsing android_params!: ", e);
                StringBuilder p1 = new StringBuilder();
                p1.append("Response that errored from android_params!: ");
                p1.append(p0);
                String p0 = p1.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, p0);
            }
        }
    }

    private static void processOutcomeJson(org.json.JSONObject p0, com.onesignal.OneSignalRemoteParams$InfluenceParams p1) {
        boolean v1 = p0.has("v2_enabled");
        if (v1 != 0) {
            boolean v0 = p0.optBoolean("v2_enabled");
            p1.outcomesV2ServiceEnabled = v0;
        }
        boolean v1 = p0.has("direct");
        if (v1 != 0) {
            JSONObject v0 = p0.optJSONObject("direct");
            boolean v0 = v0.optBoolean("enabled");
            p1.directEnabled = v0;
        }
        boolean v1 = p0.has("indirect");
        if (v1 != 0) {
            JSONObject v0 = p0.optJSONObject("indirect");
            boolean v1 = v0.optBoolean("enabled");
            p1.indirectEnabled = v1;
            boolean v3 = v0.has("notification_attribution");
            if (v3 != 0) {
                JSONObject v1 = v0.optJSONObject("notification_attribution");
                int v3 = v1.optInt("minutes_since_displayed", 1440);
                p1.indirectNotificationAttributionWindow = v3;
                int v1 = v1.optInt("limit", 10);
                p1.notificationLimit = v1;
            }
            boolean v3 = v0.has("in_app_message_attribution");
            if (v3 != 0) {
                JSONObject v0 = v0.optJSONObject("in_app_message_attribution");
                int v1 = v0.optInt("minutes_since_displayed", 1440);
                p1.indirectIAMAttributionWindow = v1;
                int v0 = v0.optInt("limit", 10);
                p1.iamLimit = v0;
            }
        }
        boolean v1 = p0.has("unattributed");
        if (v1 != 0) {
            JSONObject p0 = p0.optJSONObject("unattributed");
            boolean p0 = p0.optBoolean("enabled");
            p1.unattributedEnabled = p0;
        }
    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$1 ===
    // Source file: SourceFile
    class OneSignalRemoteParams$1 extends com.onesignal.OneSignalRestClient$ResponseHandler {
        final String val$appId;
        final com.onesignal.OneSignalRemoteParams$Callback val$callback;
        final String val$userId;

        OneSignalRemoteParams$1(String p0, String p1, com.onesignal.OneSignalRemoteParams$Callback p2) {
            this.val$appId = p0;
            this.val$userId = p1;
            this.val$callback = p2;
            super();
        }

        void onFailure(int p0, String p1, Throwable p2) {
            if (p0 == 403) {
                OneSignal.Log(OneSignal$LOG_LEVEL.FATAL, "403 error getting OneSignal params, omitting further retries!");
                return;
            }
            OneSignalRemoteParams$1$1 p1 = new OneSignalRemoteParams$1$1(this);
            Thread p0 = new Thread(p1, "OS_PARAMS_REQUEST");
            p0.start();
        }

        void onSuccess(String p0) {
            OneSignalRemoteParams.access$100(p0, this.val$callback);
        }

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$1$1 ===
    // Source file: SourceFile
    class OneSignalRemoteParams$1$1 implements Runnable {
        final com.onesignal.OneSignalRemoteParams$1 this$0;

        OneSignalRemoteParams$1$1(com.onesignal.OneSignalRemoteParams$1 p0) {
            this.this$0 = p0;
            super();
        }

        public void run() {
            int v0 = OneSignalRemoteParams.access$000();
            if (((v0 * 10000) + 30000) > 90000) {
            }
            StringBuilder v2 = new StringBuilder();
            v2.append("Failed to get Android parameters, trying again in ");
            v2.append((90000 / 1000));
            v2.append(" seconds.");
            String v2 = v2.toString();
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, v2);
            try {
                Thread.sleep(((long) 90000), OneSignal$LOG_LEVEL.INFO);
                OneSignalRemoteParams.access$008();
                OneSignalRemoteParams.makeAndroidParamsRequest(this.this$0.val$appId, this.this$0.val$userId, this.this$0.val$callback);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$2 ===
    // Source file: SourceFile
    class OneSignalRemoteParams$2 extends com.onesignal.OneSignalRemoteParams$Params {
        final org.json.JSONObject val$responseJson;

        OneSignalRemoteParams$2(org.json.JSONObject p0) {
            this.val$responseJson = p0;
            super();
            boolean v0 = p0.optBoolean("enterp", 0);
            this.enterprise = v0;
            boolean v0 = p0.optBoolean("require_email_auth", 0);
            this.useEmailAuth = v0;
            boolean v0 = p0.optBoolean("require_user_id_auth", 0);
            this.useUserIdAuth = v0;
            JSONArray v0 = p0.optJSONArray("chnl_lst");
            this.notificationChannels = v0;
            boolean v0 = p0.optBoolean("fba", 0);
            this.firebaseAnalytics = v0;
            boolean v0 = p0.optBoolean("restore_ttl_filter", 1);
            this.restoreTTLFilter = v0;
            String v0 = p0.optString("android_sender_id", 0);
            this.googleProjectNumber = v0;
            boolean v0 = p0.optBoolean("clear_group_on_summary_click", 1);
            this.clearGroupOnSummaryClick = v0;
            boolean v0 = p0.optBoolean("receive_receipts_enable", 0);
            this.receiveReceiptEnabled = v0;
            boolean v4 = p0.has("disable_gms_missing_prompt");
            if (v4 == 0) {
            } else {
                boolean v0 = p0.optBoolean(0, 0);
                Boolean v0 = Boolean.valueOf(v0);
            }
            this.disableGMSMissingPrompt = v0;
            boolean v4 = p0.has("unsubscribe_on_notifications_disabled");
            if (v4 == 0) {
            } else {
                boolean v0 = p0.optBoolean(0, 1);
                Boolean v0 = Boolean.valueOf(v0);
            }
            this.unsubscribeWhenNotificationsDisabled = v0;
            boolean v4 = p0.has("location_shared");
            if (v4 == 0) {
            } else {
                boolean v0 = p0.optBoolean(0, 1);
                Boolean v0 = Boolean.valueOf(v0);
            }
            this.locationShared = v0;
            boolean v2 = p0.has("requires_user_privacy_consent");
            if (v2 == 0) {
            } else {
                boolean v0 = p0.optBoolean(0, 0);
                Boolean v0 = Boolean.valueOf(v0);
            }
            this.requiresUserPrivacyConsent = v0;
            OneSignalRemoteParams$InfluenceParams v0 = new OneSignalRemoteParams$InfluenceParams();
            this.influenceParams = v0;
            boolean v1 = p0.has("outcomes");
            if (v1 != 0) {
                JSONObject v0 = p0.optJSONObject("outcomes");
                OneSignalRemoteParams.access$200(v0, this.influenceParams);
            }
            OneSignalRemoteParams$FCMParams v0 = new OneSignalRemoteParams$FCMParams();
            this.fcmParams = v0;
            boolean v1 = p0.has("fcm");
            if (v1 != 0) {
                JSONObject p0 = p0.optJSONObject("fcm");
                String v1 = p0.optString("api_key", 0);
                this.fcmParams.apiKey = v1;
                String v1 = p0.optString("app_id", 0);
                this.fcmParams.appId = v1;
                String p0 = p0.optString("project_id", 0);
                this.fcmParams.projectId = p0;
            }
        }

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$Callback ===
    // Source file: SourceFile
    abstract interface OneSignalRemoteParams$Callback {
        public abstract void complete(com.onesignal.OneSignalRemoteParams$Params p0);

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$FCMParams ===
    // Source file: SourceFile
    class OneSignalRemoteParams$FCMParams {
        String apiKey;
        String appId;
        String projectId;

        OneSignalRemoteParams$FCMParams() {
            super();
        }

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$InfluenceParams ===
    // Source file: SourceFile
    public class OneSignalRemoteParams$InfluenceParams {
        boolean directEnabled;
        int iamLimit;
        boolean indirectEnabled;
        int indirectIAMAttributionWindow;
        int indirectNotificationAttributionWindow;
        int notificationLimit;
        boolean outcomesV2ServiceEnabled;
        boolean unattributedEnabled;

        public OneSignalRemoteParams$InfluenceParams() {
            super();
            this.indirectNotificationAttributionWindow = 1440;
            this.notificationLimit = 10;
            this.indirectIAMAttributionWindow = 1440;
            this.iamLimit = 10;
            this.directEnabled = 0;
            this.indirectEnabled = 0;
            this.unattributedEnabled = 0;
            this.outcomesV2ServiceEnabled = 0;
        }

        public int getIamLimit() {
            return this.iamLimit;
        }

        public int getIndirectIAMAttributionWindow() {
            return this.indirectIAMAttributionWindow;
        }

        public int getIndirectNotificationAttributionWindow() {
            return this.indirectNotificationAttributionWindow;
        }

        public int getNotificationLimit() {
            return this.notificationLimit;
        }

        public boolean isDirectEnabled() {
            return this.directEnabled;
        }

        public boolean isIndirectEnabled() {
            return this.indirectEnabled;
        }

        public boolean isUnattributedEnabled() {
            return this.unattributedEnabled;
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            v0.append("InfluenceParams{indirectNotificationAttributionWindow=");
            v0.append(this.indirectNotificationAttributionWindow);
            v0.append(", notificationLimit=");
            v0.append(this.notificationLimit);
            v0.append(", indirectIAMAttributionWindow=");
            v0.append(this.indirectIAMAttributionWindow);
            v0.append(", iamLimit=");
            v0.append(this.iamLimit);
            v0.append(", directEnabled=");
            v0.append(this.directEnabled);
            v0.append(", indirectEnabled=");
            v0.append(this.indirectEnabled);
            v0.append(", unattributedEnabled=");
            v0.append(this.unattributedEnabled);
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: OneSignalRemoteParams$Params ===
    // Source file: SourceFile
    class OneSignalRemoteParams$Params {
        boolean clearGroupOnSummaryClick;
        Boolean disableGMSMissingPrompt;
        boolean enterprise;
        com.onesignal.OneSignalRemoteParams$FCMParams fcmParams;
        boolean firebaseAnalytics;
        String googleProjectNumber;
        com.onesignal.OneSignalRemoteParams$InfluenceParams influenceParams;
        Boolean locationShared;
        org.json.JSONArray notificationChannels;
        boolean receiveReceiptEnabled;
        Boolean requiresUserPrivacyConsent;
        boolean restoreTTLFilter;
        Boolean unsubscribeWhenNotificationsDisabled;
        boolean useEmailAuth;
        boolean useSMSAuth;
        boolean useUserIdAuth;

        OneSignalRemoteParams$Params() {
            super();
        }

    }
}
