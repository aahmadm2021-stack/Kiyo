package com.onesignal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

// Source file: SourceFile
class OSTimeoutHandler extends android.os.HandlerThread {
    private static final Object SYNC_LOCK;
    private static final String TAG;
    private static com.onesignal.OSTimeoutHandler timeoutHandler;
    private final android.os.Handler mHandler;

    static {
        Object v0 = new Object();
        OSTimeoutHandler.SYNC_LOCK = v0;
    }

    private OSTimeoutHandler() {
        super(OSTimeoutHandler.TAG);
        this.start();
        Looper v1 = this.getLooper();
        Handler v0 = new Handler(v1);
        this.mHandler = v0;
    }

    static com.onesignal.OSTimeoutHandler getTimeoutHandler() {
        if (OSTimeoutHandler.timeoutHandler == 0) {
            synchronized (OSTimeoutHandler.SYNC_LOCK) {
                try {
                    if (OSTimeoutHandler.timeoutHandler == 0) {
                        OSTimeoutHandler v1 = new OSTimeoutHandler();
                        OSTimeoutHandler.timeoutHandler = v1;
                    }
                }
                catch (Throwable e) {
                }
            }
            throw e;
        }
        return OSTimeoutHandler.timeoutHandler;
    }

    void destroyTimeout(Runnable p0) {
        synchronized (OSTimeoutHandler.SYNC_LOCK) {
            try {
                StringBuilder v2 = new StringBuilder();
                v2.append("Running destroyTimeout with runnable: ");
                String v3 = p0.toString();
                v2.append(v3);
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
                this.mHandler.removeCallbacks(p0);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    void startTimeout(long p0, Runnable p1) {
        synchronized (OSTimeoutHandler.SYNC_LOCK) {
            try {
                this.destroyTimeout(p2);
                StringBuilder v2 = new StringBuilder();
                v2.append("Running startTimeout with timeout: ");
                v2.append(p0, p1);
                v2.append(" and runnable: ");
                String v3 = p2.toString();
                v2.append(v3);
                String v2 = v2.toString();
                OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v2);
                this.mHandler.postDelayed(p2, p0, p1);
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

}