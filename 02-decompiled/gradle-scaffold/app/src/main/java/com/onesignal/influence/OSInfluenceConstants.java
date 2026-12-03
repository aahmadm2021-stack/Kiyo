package com.onesignal.influence;

import com.onesignal.influence.data.OSInAppMessageTracker;
import com.onesignal.influence.data.OSNotificationTracker;

// Source file: SourceFile
public final class OSInfluenceConstants {
    public static final String DIRECT_TAG;
    public static final String IAM_ID_TAG;
    private static final String IAM_TAG;
    public static final String INFLUENCE_CHANNEL;
    public static final String INFLUENCE_IDS;
    public static final String INFLUENCE_TYPE;
    public static final com.onesignal.influence.OSInfluenceConstants INSTANCE;
    public static final String NOTIFICATIONS_IDS;
    public static final String NOTIFICATION_ID_TAG;
    private static final String NOTIFICATION_TAG;
    public static final String PREFS_OS_DIRECT_ENABLED;
    public static final String PREFS_OS_IAM_INDIRECT_ATTRIBUTION_WINDOW;
    public static final String PREFS_OS_IAM_LIMIT;
    public static final String PREFS_OS_INDIRECT_ENABLED;
    public static final String PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN;
    public static final String PREFS_OS_LAST_IAMS_RECEIVED;
    public static final String PREFS_OS_LAST_NOTIFICATIONS_RECEIVED;
    public static final String PREFS_OS_NOTIFICATION_INDIRECT_ATTRIBUTION_WINDOW;
    public static final String PREFS_OS_NOTIFICATION_LIMIT;
    public static final String PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE;
    public static final String PREFS_OS_OUTCOMES_CURRENT_NOTIFICATION_INFLUENCE;
    public static final String PREFS_OS_UNATTRIBUTED_ENABLED;
    public static final String TIME;

    static {
        OSInfluenceConstants v0 = new OSInfluenceConstants();
        OSInfluenceConstants.INSTANCE = v0;
        String v0 = OSInAppMessageTracker.class.getCanonicalName();
        if (v0 != 0) {
            OSInfluenceConstants.IAM_TAG = v0;
            String v0 = OSNotificationTracker.class.getCanonicalName();
            if (v0 != 0) {
                OSInfluenceConstants.NOTIFICATION_TAG = v0;
                return;
            }
            NullPointerException v0 = new NullPointerException("null cannot be cast to non-null type kotlin.String");
            throw v0;
        }
        NullPointerException v0 = new NullPointerException("null cannot be cast to non-null type kotlin.String");
        throw v0;
    }

    private OSInfluenceConstants() {
        super();
    }

    public final String getIAM_TAG() {
        return OSInfluenceConstants.IAM_TAG;
    }

    public final String getNOTIFICATION_TAG() {
        return OSInfluenceConstants.NOTIFICATION_TAG;
    }

}