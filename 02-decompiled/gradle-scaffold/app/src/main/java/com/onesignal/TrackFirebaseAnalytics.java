package com.onesignal;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;

// Source file: SourceFile
class TrackFirebaseAnalytics {
    private static final String EVENT_NOTIFICATION_INFLUENCE_OPEN;
    private static final String EVENT_NOTIFICATION_OPENED;
    private static final String EVENT_NOTIFICATION_RECEIVED;
    private static Class FirebaseAnalyticsClass;
    private static java.util.concurrent.atomic.AtomicLong lastOpenedTime;
    private static com.onesignal.OSNotification lastReceivedNotification;
    private static java.util.concurrent.atomic.AtomicLong lastReceivedTime;
    private android.content.Context appContext;
    private Object mFirebaseAnalyticsInstance;

    TrackFirebaseAnalytics(android.content.Context p0) {
        super();
        this.appContext = p0;
    }

    static boolean CanTrack() {
        try {
            TrackFirebaseAnalytics.FirebaseAnalyticsClass = FirebaseAnalytics.class;
        }
        return 1;
        catch (ClassNotFoundException e) {
            return 0;
        }
    }

    private String getCampaignNameFromNotification(com.onesignal.OSNotification p0) {
        String v0 = p0.getTemplateName();
        boolean v0 = v0.isEmpty();
        if (v0 == 0) {
            String v0 = p0.getTemplateId();
            boolean v0 = v0.isEmpty();
            if (v0 == 0) {
                StringBuilder v0 = new StringBuilder();
                String v1 = p0.getTemplateName();
                v0.append(v1);
                v0.append(" - ");
                String p0 = p0.getTemplateId();
                v0.append(p0);
                String p0 = v0.toString();
                return p0;
            }
        }
        String v0 = p0.getTitle();
        if (v0 != 0) {
            String v0 = p0.getTitle();
            String p0 = p0.getTitle();
            int p0 = p0.length();
            int p0 = Math.min(10, p0);
            String p0 = v0.substring(0, p0);
            return p0;
        }
        return "";
    }

    private Object getFirebaseAnalyticsInstance(android.content.Context p0) {
        if (this.mFirebaseAnalyticsInstance == 0) {
            Method v0 = TrackFirebaseAnalytics.getInstanceMethod(TrackFirebaseAnalytics.FirebaseAnalyticsClass);
            try {
                new Object[][1][0] = p0;
                Object p0 = v0.invoke(0, new Object[][1]);
                this.mFirebaseAnalyticsInstance = p0;
            }
            catch (Throwable e) {
                e.printStackTrace();
                return 0;
                return this.mFirebaseAnalyticsInstance;
            }
        }
    }

    private static java.lang.reflect.Method getInstanceMethod(Class p0) {
        try {
            new Class[][1][0] = Context.class;
            Method p0 = p0.getMethod("getInstance", new Class[][1]);
        }
        return p0;
        catch (NoSuchMethodException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static java.lang.reflect.Method getTrackMethod(Class p0) {
        try {
            new Class[][2][0] = String.class;
            new Class[][2][1] = Bundle.class;
            Method p0 = p0.getMethod("logEvent", new Class[][2]);
        }
        return p0;
        catch (NoSuchMethodException e) {
            e.printStackTrace();
            return 0;
        }
    }

    void trackInfluenceOpenEvent() {
        if (TrackFirebaseAnalytics.lastReceivedTime != 0) {
            if (TrackFirebaseAnalytics.lastReceivedNotification == 0) {
            } else {
                OSTime v0 = OneSignal.getTime();
                long v0 = v0.getCurrentTimeMillis();
                long v2 = TrackFirebaseAnalytics.lastReceivedTime.get();
                if (Double.compare((v0 - v2), 120000) > 0) {
                    return;
                }
                if (TrackFirebaseAnalytics.lastOpenedTime != 0) {
                    long v2 = TrackFirebaseAnalytics.lastOpenedTime.get();
                    if (Double.compare((v0 - v2), 30000) < 0) {
                        return;
                    }
                }
                try {
                    Object v0 = this.getFirebaseAnalyticsInstance(this.appContext);
                    Method v1 = TrackFirebaseAnalytics.getTrackMethod(TrackFirebaseAnalytics.FirebaseAnalyticsClass);
                    Bundle v3 = new Bundle();
                    v3.putString("source", "OneSignal");
                    v3.putString("medium", "notification");
                    String v5 = TrackFirebaseAnalytics.lastReceivedNotification.getNotificationId();
                    v3.putString("notification_id", v5);
                    String v5 = this.getCampaignNameFromNotification(TrackFirebaseAnalytics.lastReceivedNotification);
                    v3.putString("campaign", v5);
                    new Object[][2][0] = "os_notification_influence_open";
                    new Object[][2][1] = v3;
                    v1.invoke(v0, new Object[][2]);
                }
                catch (Throwable e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void trackOpenedEvent(com.onesignal.OSNotificationOpenedResult p0) {
        if (TrackFirebaseAnalytics.lastOpenedTime == 0) {
            AtomicLong v0 = new AtomicLong();
            TrackFirebaseAnalytics.lastOpenedTime = v0;
        }
        OSTime v1 = OneSignal.getTime();
        long v1 = v1.getCurrentTimeMillis();
        TrackFirebaseAnalytics.lastOpenedTime.set(v1, v2);
        try {
            Object v0 = this.getFirebaseAnalyticsInstance(this.appContext);
            Method v1 = TrackFirebaseAnalytics.getTrackMethod(TrackFirebaseAnalytics.FirebaseAnalyticsClass);
            Bundle v2 = new Bundle();
            v2.putString("source", "OneSignal");
            v2.putString("medium", "notification");
            OSNotification v4 = p0.getNotification();
            String v4 = v4.getNotificationId();
            v2.putString("notification_id", v4);
            OSNotification p0 = p0.getNotification();
            String p0 = this.getCampaignNameFromNotification(p0);
            v2.putString("campaign", p0);
            new Object[][2][0] = "os_notification_opened";
            new Object[][2][1] = v2;
            v1.invoke(v0, new Object[][2]);
        }
        catch (Throwable e) {
            e.printStackTrace();
        }
    }

    void trackReceivedEvent(com.onesignal.OSNotificationOpenedResult p0) {
        try {
            Object v0 = this.getFirebaseAnalyticsInstance(this.appContext);
            Method v1 = TrackFirebaseAnalytics.getTrackMethod(TrackFirebaseAnalytics.FirebaseAnalyticsClass);
            Bundle v2 = new Bundle();
            v2.putString("source", "OneSignal");
            v2.putString("medium", "notification");
            OSNotification v4 = p0.getNotification();
            String v4 = v4.getNotificationId();
            v2.putString("notification_id", v4);
            OSNotification v4 = p0.getNotification();
            String v4 = this.getCampaignNameFromNotification(v4);
            v2.putString("campaign", v4);
            new Object[][2][0] = "os_notification_received";
            new Object[][2][1] = v2;
            v1.invoke(v0, new Object[][2]);
            if (TrackFirebaseAnalytics.lastReceivedTime == 0) {
                AtomicLong v0 = new AtomicLong();
                TrackFirebaseAnalytics.lastReceivedTime = v0;
            }
            OSTime v1 = OneSignal.getTime();
            long v1 = v1.getCurrentTimeMillis();
            TrackFirebaseAnalytics.lastReceivedTime.set(v1, v2);
            OSNotification p0 = p0.getNotification();
            TrackFirebaseAnalytics.lastReceivedNotification = p0;
        }
        catch (Throwable e) {
            e.printStackTrace();
        }
    }

}