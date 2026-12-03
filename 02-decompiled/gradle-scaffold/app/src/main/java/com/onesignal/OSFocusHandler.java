package com.onesignal;

import android.app.Activity;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.Worker;
import androidx.work.b;
import androidx.work.k;
import androidx.work.l;
import androidx.work.q;
import androidx.work.r;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class OSFocusHandler {
    public static final com.onesignal.OSFocusHandler$Companion Companion;
    private static boolean backgrounded;
    private static boolean completed;
    private static final long stopDelay;
    private static boolean stopped;
    private Runnable stopRunnable;

    static {
        OSFocusHandler$Companion v0 = new OSFocusHandler$Companion(0);
        OSFocusHandler.Companion = v0;
    }

    public OSFocusHandler() {
        super();
    }

    public static final boolean access$getBackgrounded$cp() {
        return OSFocusHandler.backgrounded;
    }

    public static final boolean access$getCompleted$cp() {
        return OSFocusHandler.completed;
    }

    public static final boolean access$getStopped$cp() {
        return OSFocusHandler.stopped;
    }

    public static final void access$setBackgrounded$cp(boolean p0) {
        OSFocusHandler.backgrounded = p0;
    }

    public static final void access$setCompleted$cp(boolean p0) {
        OSFocusHandler.completed = p0;
    }

    public static final void access$setStopped$cp(boolean p0) {
        OSFocusHandler.stopped = p0;
    }

    private final androidx.work.b buildConstraints() {
        b$a v0 = new b$a();
        b$a v0 = v0.b(NetworkType.CONNECTED);
        b v0 = v0.a();
        t.e(v0, "Constraints.Builder()\n  …TED)\n            .build()");
        return v0;
    }

    private final void resetBackgroundState() {
        this.resetStopState();
        OSFocusHandler.backgrounded = 0;
    }

    private final void resetStopState() {
        OSFocusHandler.stopped = 0;
        if (this.stopRunnable != 0) {
            OSTimeoutHandler v1 = OSTimeoutHandler.getTimeoutHandler();
            v1.destroyTimeout(this.stopRunnable);
        }
    }

    public final void cancelOnLostFocusWorker(String p0, android.content.Context p1) {
        t.f(p0, "tag");
        t.f(p1, "context");
        q p1 = q.f(p1);
        p1.a(p0);
    }

    public final boolean hasBackgrounded() {
        return OSFocusHandler.backgrounded;
    }

    public final boolean hasCompleted() {
        return OSFocusHandler.completed;
    }

    public final void startOnFocusWork() {
        this.resetBackgroundState();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSFocusHandler running onAppFocus");
        OneSignal.onAppFocus();
    }

    public final void startOnLostFocusWorker(String p0, long p1, android.content.Context p2) {
        t.f(p0, "tag");
        t.f(p3, "context");
        b v0 = this.buildConstraints();
        k$a v1 = new k$a(OSFocusHandler$OnLostFocusWorker.class);
        r$a v0 = v1.e(v0);
        r$a p1 = ((k$a) v0).f(p1, p2, TimeUnit.MILLISECONDS);
        r$a p1 = ((k$a) p1).a(p0);
        r p1 = ((k$a) p1).b();
        t.e(p1, "OneTimeWorkRequest.Build…tag)\n            .build()");
        q p2 = q.f(p3);
        p2.d(p0, ExistingWorkPolicy.KEEP, ((k) p1));
    }

    public final void startOnStartFocusWork() {
        if (OSFocusHandler.stopped != 0) {
            OSFocusHandler.stopped = 0;
            this.stopRunnable = 0;
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSFocusHandler running onAppStartFocusLogic");
            OneSignal.onAppStartFocusLogic();
        } else {
            this.resetStopState();
        }
    }

    public final void startOnStopFocusWork() {
        OSTimeoutHandler v1 = OSTimeoutHandler.getTimeoutHandler();
        v1.startTimeout(1500, v3, OSFocusHandler$startOnStopFocusWork$1.INSTANCE);
        this.stopRunnable = OSFocusHandler$startOnStopFocusWork$1.INSTANCE;
    }

    // === Inner / Anonymous Class: OSFocusHandler$Companion ===
    // Source file: SourceFile
    public final class OSFocusHandler$Companion {
        private OSFocusHandler$Companion() {
            super();
        }

        public OSFocusHandler$Companion(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void onLostFocusDoWork() {
            ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
            if (v0 != 0) {
                Activity v0 = v0.getCurActivity();
                if (v0 == 0) {
                    OneSignal.setInForeground(0);
                }
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSFocusHandler running onAppLostFocus");
                OSFocusHandler.access$setBackgrounded$cp(1);
                OneSignal.onAppLostFocus();
                OSFocusHandler.access$setCompleted$cp(1);
            }
        }

    }

    // === Inner / Anonymous Class: OSFocusHandler$OnLostFocusWorker ===
    // Source file: SourceFile
    public final class OSFocusHandler$OnLostFocusWorker extends androidx.work.Worker {
        public OSFocusHandler$OnLostFocusWorker(android.content.Context p0, androidx.work.WorkerParameters p1) {
            t.f(p0, "context");
            t.f(p1, "workerParams");
            super(p0, p1);
        }

        public androidx.work.ListenableWorker$a doWork() {
            OSFocusHandler.Companion.onLostFocusDoWork();
            ListenableWorker$a v0 = ListenableWorker$a.c();
            t.e(v0, "Result.success()");
            return v0;
        }

    }

    // === Inner / Anonymous Class: OSFocusHandler$startOnStopFocusWork$1 ===
    // Source file: SourceFile
    final class OSFocusHandler$startOnStopFocusWork$1 implements Runnable {
        public static final com.onesignal.OSFocusHandler$startOnStopFocusWork$1 INSTANCE;

        static {
            OSFocusHandler$startOnStopFocusWork$1 v0 = new OSFocusHandler$startOnStopFocusWork$1();
            OSFocusHandler$startOnStopFocusWork$1.INSTANCE = v0;
        }

        OSFocusHandler$startOnStopFocusWork$1() {
            super();
        }

        public final void run() {
            OSFocusHandler.access$setStopped$cp(1);
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, "OSFocusHandler setting stop state: true");
        }

    }
}
