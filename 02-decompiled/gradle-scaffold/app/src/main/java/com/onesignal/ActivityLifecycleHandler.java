package com.onesignal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

// Source file: SourceFile
class ActivityLifecycleHandler implements com.onesignal.OSSystemConditionController$OSSystemConditionHandler {
    private static final String FOCUS_LOST_WORKER_TAG;
    private static final int SYNC_AFTER_BG_DELAY_MS;
    private static final java.util.Map sActivityAvailableListeners;
    private static final java.util.Map sKeyboardListeners;
    private static final java.util.Map sSystemConditionObservers;
    @SuppressLint({"StaticFieldLeak"})
    private android.app.Activity curActivity;
    private final com.onesignal.OSFocusHandler focusHandler;
    private boolean nextResumeIsFirstActivity;

    static {
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        ActivityLifecycleHandler.sActivityAvailableListeners = v0;
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        ActivityLifecycleHandler.sSystemConditionObservers = v0;
        ConcurrentHashMap v0 = new ConcurrentHashMap();
        ActivityLifecycleHandler.sKeyboardListeners = v0;
    }

    public ActivityLifecycleHandler(com.onesignal.OSFocusHandler p0) {
        super();
        this.curActivity = 0;
        this.nextResumeIsFirstActivity = 0;
        this.focusHandler = p0;
    }

    private void handleFocus() {
        StringBuilder v1 = new StringBuilder();
        v1.append("ActivityLifecycleHandler handleFocus, nextResumeIsFirstActivity: ");
        v1.append(this.nextResumeIsFirstActivity);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        boolean v1 = this.focusHandler.hasBackgrounded();
        if (v1 == 0) {
            if (this.nextResumeIsFirstActivity != 0) {
            } else {
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "ActivityLifecycleHandler cancel background lost focus worker");
                this.focusHandler.cancelOnLostFocusWorker("FOCUS_LOST_WORKER_TAG", OneSignal.appContext);
            } else {
                OneSignal.onesignalLog(this.focusHandler, "ActivityLifecycleHandler reset background state, call app focus");
                this.nextResumeIsFirstActivity = 0;
                this.focusHandler.startOnFocusWork();
            }
        }
    }

    private void handleLostFocus() {
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "ActivityLifecycleHandler Handling lost focus");
        if (this.focusHandler != 0) {
            boolean v0 = this.focusHandler.hasBackgrounded();
            if (v0 != 0) {
                boolean v0 = this.focusHandler.hasCompleted();
                if (v0 == 0) {
                } else {
                    FocusTimeController v0 = OneSignal.getFocusTimeController();
                    v0.appStopped();
                    this.focusHandler.startOnLostFocusWorker("FOCUS_LOST_WORKER_TAG", 2000, v2, OneSignal.appContext);
                }
            }
        }
    }

    private void logCurActivity() {
        StringBuilder v1 = new StringBuilder();
        v1.append("curActivity is NOW: ");
        if (this.curActivity != 0) {
            StringBuilder v2 = new StringBuilder();
            v2.append("");
            Class v3 = this.curActivity.getClass();
            String v3 = v3.getName();
            v2.append(v3);
            v2.append(":");
            v2.append(this.curActivity);
            String v2 = v2.toString();
        } else {
        }
        v1.append("null");
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
    }

    private void logOrientationChange(int p0, android.app.Activity p1) {
        if (p0 == 2) {
            StringBuilder v2 = new StringBuilder();
            v2.append("Configuration Orientation Change: LANDSCAPE (");
            v2.append(p0);
            v2.append(") on activity: ");
            v2.append(p1);
            String p0 = v2.toString();
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, p0);
        } else {
            if (p0 == 1) {
                StringBuilder v2 = new StringBuilder();
                v2.append("Configuration Orientation Change: PORTRAIT (");
                v2.append(p0);
                v2.append(") on activity: ");
                v2.append(p1);
                String p0 = v2.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, p0);
            }
        }
    }

    private void onOrientationChanged(android.app.Activity p0) {
        this.handleLostFocus();
        Set v0 = ActivityLifecycleHandler.sActivityAvailableListeners.entrySet();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Object v1 = ((Map$Entry) v1).getValue();
            ((ActivityLifecycleHandler$ActivityAvailableListener) v1).stopped(p0);
            // loop back -> :goto_d
        }
        Set p0 = ActivityLifecycleHandler.sActivityAvailableListeners.entrySet();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            Object v0 = ((Map$Entry) v0).getValue();
            ((ActivityLifecycleHandler$ActivityAvailableListener) v0).available(this.curActivity);
            // loop back -> :goto_2d
        }
        Window p0 = this.curActivity.getWindow();
        View p0 = p0.getDecorView();
        ViewTreeObserver p0 = p0.getViewTreeObserver();
        Set v0 = ActivityLifecycleHandler.sSystemConditionObservers.entrySet();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Object v3 = ((Map$Entry) v1).getValue();
            Object v4 = ((Map$Entry) v1).getKey();
            ActivityLifecycleHandler$KeyboardListener v2 = new ActivityLifecycleHandler$KeyboardListener(this, ((OSSystemConditionController$OSSystemConditionObserver) v3), ((String) v4), 0);
            p0.addOnGlobalLayoutListener(v2);
            Object v1 = ((Map$Entry) v1).getKey();
            ActivityLifecycleHandler.sKeyboardListeners.put(((String) v1), v2);
            // loop back -> :goto_5d
        }
        this.handleFocus();
    }

    void addActivityAvailableListener(String p0, com.onesignal.ActivityLifecycleHandler$ActivityAvailableListener p1) {
        ActivityLifecycleHandler.sActivityAvailableListeners.put(p0, p1);
        if (this.curActivity != 0) {
            p1.available(this.curActivity);
        }
    }

    void addSystemConditionObserver(String p0, com.onesignal.OSSystemConditionController$OSSystemConditionObserver p1) {
        if (this.curActivity != 0) {
            Window v0 = this.curActivity.getWindow();
            View v0 = v0.getDecorView();
            ViewTreeObserver v0 = v0.getViewTreeObserver();
            ActivityLifecycleHandler$KeyboardListener v1 = new ActivityLifecycleHandler$KeyboardListener(this, p1, p0, 0);
            v0.addOnGlobalLayoutListener(v1);
            ActivityLifecycleHandler.sKeyboardListeners.put(p0, v1);
        }
        ActivityLifecycleHandler.sSystemConditionObservers.put(p0, p1);
    }

    public android.app.Activity getCurActivity() {
        return this.curActivity;
    }

    void onActivityCreated(android.app.Activity p0) {
        return;
    }

    void onActivityDestroyed(android.app.Activity p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("onActivityDestroyed: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        ActivityLifecycleHandler.sKeyboardListeners.clear();
        if (p0 == this.curActivity) {
            this.curActivity = 0;
            this.handleLostFocus();
        }
        this.logCurActivity();
    }

    void onActivityPaused(android.app.Activity p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("onActivityPaused: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        if (p0 == this.curActivity) {
            this.curActivity = 0;
            this.handleLostFocus();
        }
        this.logCurActivity();
    }

    void onActivityResumed(android.app.Activity p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("onActivityResumed: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        this.setCurActivity(p0);
        this.logCurActivity();
        this.handleFocus();
    }

    void onActivityStarted(android.app.Activity p0) {
        this.focusHandler.startOnStartFocusWork();
    }

    void onActivityStopped(android.app.Activity p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("onActivityStopped: ");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        if (p0 == this.curActivity) {
            this.curActivity = 0;
            this.handleLostFocus();
        }
        Set v0 = ActivityLifecycleHandler.sActivityAvailableListeners.entrySet();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Object v1 = ((Map$Entry) v1).getValue();
            ((ActivityLifecycleHandler$ActivityAvailableListener) v1).stopped(p0);
            // loop back -> :goto_2a
        }
        this.logCurActivity();
        if (this.curActivity == 0) {
            this.focusHandler.startOnStopFocusWork();
        }
    }

    void onConfigurationChanged(android.content.res.Configuration p0, android.app.Activity p1) {
        if (this.curActivity != 0) {
            boolean v0 = OSUtils.hasConfigChangeFlag(this.curActivity, 128);
            if (v0 != 0) {
                this.logOrientationChange(p0.orientation, p1);
                this.onOrientationChanged(p1);
            }
        }
    }

    void removeActivityAvailableListener(String p0) {
        ActivityLifecycleHandler.sActivityAvailableListeners.remove(p0);
    }

    public void removeSystemConditionObserver(String p0, com.onesignal.ActivityLifecycleHandler$KeyboardListener p1) {
        if (this.curActivity != 0) {
            Window v0 = this.curActivity.getWindow();
            View v0 = v0.getDecorView();
            ViewTreeObserver v0 = v0.getViewTreeObserver();
            v0.removeOnGlobalLayoutListener(p1);
        }
        ActivityLifecycleHandler.sKeyboardListeners.remove(p0);
        ActivityLifecycleHandler.sSystemConditionObservers.remove(p0);
    }

    public void setCurActivity(android.app.Activity p0) {
        this.curActivity = p0;
        Set p0 = ActivityLifecycleHandler.sActivityAvailableListeners.entrySet();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            Object v0 = ((Map$Entry) v0).getValue();
            ((ActivityLifecycleHandler$ActivityAvailableListener) v0).available(this.curActivity);
            // loop back -> :goto_c
        }
        try {
            Window p0 = this.curActivity.getWindow();
            View p0 = p0.getDecorView();
            ViewTreeObserver p0 = p0.getViewTreeObserver();
            Set v0 = ActivityLifecycleHandler.sSystemConditionObservers.entrySet();
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                Object v3 = ((Map$Entry) v1).getValue();
                Object v4 = ((Map$Entry) v1).getKey();
                ActivityLifecycleHandler$KeyboardListener v2 = new ActivityLifecycleHandler$KeyboardListener(this, ((OSSystemConditionController$OSSystemConditionObserver) v3), ((String) v4), 0);
                p0.addOnGlobalLayoutListener(v2);
                Object v1 = ((Map$Entry) v1).getKey();
                ActivityLifecycleHandler.sKeyboardListeners.put(((String) v1), v2);
            }
            // loop back -> :goto_3c
            catch (RuntimeException e) {
                e.printStackTrace();
            }
        }
    }

    void setNextResumeIsFirstActivity(boolean p0) {
        this.nextResumeIsFirstActivity = p0;
    }

    // === Inner / Anonymous Class: ActivityLifecycleHandler$1 ===
    // Source file: SourceFile
    class ActivityLifecycleHandler$1 {
    }

    // === Inner / Anonymous Class: ActivityLifecycleHandler$ActivityAvailableListener ===
    // Source file: SourceFile
    abstract class ActivityLifecycleHandler$ActivityAvailableListener {
        ActivityLifecycleHandler$ActivityAvailableListener() {
            super();
        }

        void available(android.app.Activity p0) {
            return;
        }

        void lostFocus() {
            return;
        }

        void stopped(android.app.Activity p0) {
            return;
        }

    }

    // === Inner / Anonymous Class: ActivityLifecycleHandler$KeyboardListener ===
    // Source file: SourceFile
    class ActivityLifecycleHandler$KeyboardListener implements android.view.ViewTreeObserver$OnGlobalLayoutListener {
        private final String key;
        private final com.onesignal.OSSystemConditionController$OSSystemConditionObserver observer;
        private final com.onesignal.OSSystemConditionController$OSSystemConditionHandler systemConditionListener;

        private ActivityLifecycleHandler$KeyboardListener(com.onesignal.OSSystemConditionController$OSSystemConditionHandler p0, com.onesignal.OSSystemConditionController$OSSystemConditionObserver p1, String p2) {
            super();
            this.systemConditionListener = p0;
            this.observer = p1;
            this.key = p2;
        }

        ActivityLifecycleHandler$KeyboardListener(com.onesignal.OSSystemConditionController$OSSystemConditionHandler p0, com.onesignal.OSSystemConditionController$OSSystemConditionObserver p1, String p2, com.onesignal.ActivityLifecycleHandler$1 p3) {
            super(p0, p1, p2);
        }

        public void onGlobalLayout() {
            Activity v1 = OneSignal.getCurrentActivity();
            WeakReference v0 = new WeakReference(v1);
            boolean v0 = OSViewUtils.isKeyboardUp(v0);
            if (v0 == 0) {
                this.systemConditionListener.removeSystemConditionObserver(this.key, this);
                this.observer.systemConditionChanged();
            }
        }

    }
}
