package com.onesignal;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.List;

// Source file: SourceFile
class OSSystemConditionController {
    private static final String TAG;
    private final com.onesignal.OSSystemConditionController$OSSystemConditionObserver systemConditionObserver;

    static {
        return;
    }

    OSSystemConditionController(com.onesignal.OSSystemConditionController$OSSystemConditionObserver p0) {
        super();
        this.systemConditionObserver = p0;
    }

    static com.onesignal.OSSystemConditionController$OSSystemConditionObserver access$000(com.onesignal.OSSystemConditionController p0) {
        return p0.systemConditionObserver;
    }

    boolean isDialogFragmentShowing(android.content.Context p0) {
        if ((p0 instanceof AppCompatActivity) != 0) {
            FragmentManager p0 = ((AppCompatActivity) p0).getSupportFragmentManager();
            OSSystemConditionController$1 v0 = new OSSystemConditionController$1(this, p0);
            p0.m1(v0, 1);
            List p0 = p0.x0();
            int v0 = p0.size();
            if (v0 > 0) {
                Object p0 = p0.get((v0 - 1));
                boolean v0 = ((Fragment) p0).isVisible();
                if (v0 != 0) {
                    if ((((Fragment) p0) instanceof DialogFragment) != 0) {
                    }
                }
            }
        }
        return 1;
    }

    boolean systemConditionsAvailable() {
        Activity v0 = OneSignal.getCurrentActivity();
        if (v0 == 0) {
            OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, "OSSystemConditionObserver curActivity null");
            return 0;
        }
        try {
            Activity v0 = OneSignal.getCurrentActivity();
            boolean v0 = this.isDialogFragmentShowing(v0);
            if (v0 != 0) {
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, "OSSystemConditionObserver dialog fragment detected");
            }
            return 0;
            catch (NoClassDefFoundError e) {
                StringBuilder v2 = new StringBuilder();
                v2.append("AppCompatActivity is not used in this app, skipping 'isDialogFragmentShowing' check: ");
                v2.append(e);
                String v0 = v2.toString();
                OneSignal.onesignalLog(OneSignal$LOG_LEVEL.INFO, v0);
                ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
                Activity v2 = OneSignal.getCurrentActivity();
                WeakReference v1 = new WeakReference(v2);
                boolean v1 = OSViewUtils.isKeyboardUp(v1);
                if (v1 != 0) {
                    if (v0 != 0) {
                        v0.addSystemConditionObserver(OSSystemConditionController.TAG, this.systemConditionObserver);
                        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.WARN, "OSSystemConditionObserver keyboard up detected");
                    }
                }
                return (v1 ^ 1);
            }
        }
    }

    // === Inner / Anonymous Class: OSSystemConditionController$1 ===
    // Source file: SourceFile
    class OSSystemConditionController$1 extends androidx.fragment.app.FragmentManager$k {
        final com.onesignal.OSSystemConditionController this$0;
        final androidx.fragment.app.FragmentManager val$manager;

        OSSystemConditionController$1(com.onesignal.OSSystemConditionController p0, androidx.fragment.app.FragmentManager p1) {
            this.this$0 = p0;
            this.val$manager = p1;
            super();
        }

        public void onFragmentDetached(androidx.fragment.app.FragmentManager p0, androidx.fragment.app.Fragment p1) {
            this.onFragmentDetached(p0, p1);
            if ((p1 instanceof DialogFragment) != 0) {
                this.val$manager.E1(this);
                OSSystemConditionController$OSSystemConditionObserver p0 = OSSystemConditionController.access$000(this.this$0);
                p0.systemConditionChanged();
            }
        }

    }

    // === Inner / Anonymous Class: OSSystemConditionController$OSSystemConditionHandler ===
    // Source file: SourceFile
    abstract interface OSSystemConditionController$OSSystemConditionHandler {
        public abstract void removeSystemConditionObserver(String p0, com.onesignal.ActivityLifecycleHandler$KeyboardListener p1);

    }

    // === Inner / Anonymous Class: OSSystemConditionController$OSSystemConditionObserver ===
    // Source file: SourceFile
    abstract interface OSSystemConditionController$OSSystemConditionObserver {
        public abstract void systemConditionChanged();

    }
}
