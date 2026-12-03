package com.onesignal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;

// Source file: SourceFile
class ActivityLifecycleListener implements android.app.Application$ActivityLifecycleCallbacks {
    @SuppressLint({"StaticFieldLeak"})
    private static com.onesignal.ActivityLifecycleHandler activityLifecycleHandler;
    private static android.content.ComponentCallbacks configuration;
    private static com.onesignal.ActivityLifecycleListener instance;

    ActivityLifecycleListener() {
        super();
    }

    static com.onesignal.ActivityLifecycleHandler access$000() {
        return ActivityLifecycleListener.activityLifecycleHandler;
    }

    public static com.onesignal.ActivityLifecycleHandler getActivityLifecycleHandler() {
        return ActivityLifecycleListener.activityLifecycleHandler;
    }

    static void registerActivityLifecycleCallbacks(android.app.Application p0) {
        if (ActivityLifecycleListener.instance == 0) {
            ActivityLifecycleListener v0 = new ActivityLifecycleListener();
            ActivityLifecycleListener.instance = v0;
            p0.registerActivityLifecycleCallbacks(v0);
        }
        if (ActivityLifecycleListener.activityLifecycleHandler == 0) {
            OSFocusHandler v1 = new OSFocusHandler();
            ActivityLifecycleHandler v0 = new ActivityLifecycleHandler(v1);
            ActivityLifecycleListener.activityLifecycleHandler = v0;
        }
        if (ActivityLifecycleListener.configuration == 0) {
            ActivityLifecycleListener$1 v0 = new ActivityLifecycleListener$1();
            ActivityLifecycleListener.configuration = v0;
            p0.registerComponentCallbacks(v0);
        }
    }

    public void onActivityCreated(android.app.Activity p0, android.os.Bundle p1) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityCreated(p0);
        }
    }

    public void onActivityDestroyed(android.app.Activity p0) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityDestroyed(p0);
        }
    }

    public void onActivityPaused(android.app.Activity p0) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityPaused(p0);
        }
    }

    public void onActivityResumed(android.app.Activity p0) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityResumed(p0);
        }
    }

    public void onActivitySaveInstanceState(android.app.Activity p0, android.os.Bundle p1) {
        return;
    }

    public void onActivityStarted(android.app.Activity p0) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityStarted(p0);
        }
    }

    public void onActivityStopped(android.app.Activity p0) {
        if (ActivityLifecycleListener.activityLifecycleHandler != 0) {
            ActivityLifecycleListener.activityLifecycleHandler.onActivityStopped(p0);
        }
    }

    // === Inner / Anonymous Class: ActivityLifecycleListener$1 ===
    // Source file: SourceFile
    class ActivityLifecycleListener$1 implements android.content.ComponentCallbacks {
        ActivityLifecycleListener$1() {
            super();
        }

        public void onConfigurationChanged(android.content.res.Configuration p0) {
            ActivityLifecycleHandler v0 = ActivityLifecycleListener.access$000();
            ActivityLifecycleHandler v1 = ActivityLifecycleListener.access$000();
            Activity v1 = v1.getCurActivity();
            v0.onConfigurationChanged(p0, v1);
        }

        public void onLowMemory() {
            return;
        }

    }
}
