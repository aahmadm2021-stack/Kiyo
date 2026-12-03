package com.onesignal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import java.lang.ref.Reference;

// Source file: SourceFile
class OSViewUtils {
    private static final int MARGIN_ERROR_PX_SIZE;

    static {
        int v0 = OSViewUtils.dpToPx(24);
        OSViewUtils.MARGIN_ERROR_PX_SIZE = v0;
    }

    OSViewUtils() {
        super();
    }

    static void decorViewReady(android.app.Activity p0, Runnable p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("decorViewReady:");
        v0.append(p1);
        String v0 = v0.toString();
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        OSViewUtils$1 v1 = new OSViewUtils$1(v0, p1);
        p0.post(v1);
    }

    static int dpToPx(int p0) {
        Resources v0 = Resources.getSystem();
        DisplayMetrics v0 = v0.getDisplayMetrics();
        return ((int) (((float) p0) * v0.density));
    }

    static int[] getCutoutAndStatusBarInsets(android.app.Activity p0) {
        Rect v0 = OSViewUtils.getWindowVisibleDisplayFrame(p0);
        Window v1 = p0.getWindow();
        View v1 = v1.findViewById(16908290);
        int v3 = v1.getTop();
        Resources v3 = Resources.getSystem();
        DisplayMetrics v3 = v3.getDisplayMetrics();
        int v1 = v1.getBottom();
        Resources v1 = Resources.getSystem();
        DisplayMetrics v1 = v1.getDisplayMetrics();
        if (Build$VERSION.SDK_INT == 29) {
            WindowManager p0 = p0.getWindowManager();
            Display p0 = p0.getDefaultDisplay();
            DisplayCutout p0 = m.a(p0);
            if (p0 != 0) {
                int v1 = n.a(p0);
                Resources v3 = Resources.getSystem();
                DisplayMetrics v3 = v3.getDisplayMetrics();
                int p0 = o.a(p0);
                Resources v3 = Resources.getSystem();
                DisplayMetrics v3 = v3.getDisplayMetrics();
            } else {
            }
            int v2 = Math.round((((float) (v0.top - v3)) / v3.density));
            int v0 = Math.round((((float) (v1 - v0.bottom)) / v1.density));
            int v1 = Math.round(0);
            int p0 = Math.round(0);
            int[] p0 = new int[]{v2, v0, v1, p0};
            return p0;
        }
    }

    private static int getDisplaySizeY(android.app.Activity p0) {
        Point v0 = new Point();
        WindowManager p0 = p0.getWindowManager();
        Display p0 = p0.getDefaultDisplay();
        p0.getSize(v0);
        return v0.y;
    }

    static int getFullbleedWindowWidth(android.app.Activity p0) {
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        int p0 = p0.getWidth();
        return p0;
    }

    static int getWindowHeight(android.app.Activity p0) {
        int p0 = OSViewUtils.getWindowHeightAPI23Plus(p0);
        return p0;
    }

    @TargetApi(23)
    private static int getWindowHeightAPI23Plus(android.app.Activity p0) {
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        WindowInsets v0 = p0.getRootWindowInsets();
        if (v0 == 0) {
            int p0 = p0.getHeight();
            return p0;
        }
        int p0 = p0.getHeight();
        int v1 = v0.getStableInsetBottom();
        int v0 = v0.getStableInsetTop();
        return ((p0 - v1) - v0);
    }

    private static int getWindowHeightLollipop(android.app.Activity p0) {
        Resources v0 = p0.getResources();
        Configuration v0 = v0.getConfiguration();
        if (v0.orientation == 2) {
            Rect p0 = OSViewUtils.getWindowVisibleDisplayFrame(p0);
            int p0 = p0.height();
            return p0;
        }
        int p0 = OSViewUtils.getDisplaySizeY(p0);
        return p0;
    }

    private static android.graphics.Rect getWindowVisibleDisplayFrame(android.app.Activity p0) {
        Rect v0 = new Rect();
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        p0.getWindowVisibleDisplayFrame(v0);
        return v0;
    }

    static int getWindowWidth(android.app.Activity p0) {
        Rect p0 = OSViewUtils.getWindowVisibleDisplayFrame(p0);
        int p0 = p0.width();
        return p0;
    }

    static boolean isActivityFullyReady(android.app.Activity p0) {
        Window v0 = p0.getWindow();
        View v0 = v0.getDecorView();
        IBinder v0 = v0.getApplicationWindowToken();
        if (v0 != 0) {
        } else {
        }
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        WindowInsets p0 = p0.getRootWindowInsets();
        if (p0 != 0) {
        } else {
        }
        if (0 != 0) {
            if (0 != 0) {
            } else {
            }
            return 0;
        }
    }

    // Signature: (Ljava/lang/ref/WeakReference<Landroid/app/Activity;>;)Z
    static boolean isKeyboardUp(java.lang.ref.WeakReference p0) {
        DisplayMetrics v0 = new DisplayMetrics();
        Rect v1 = new Rect();
        Object v2 = p0.get();
        if (v2 != 0) {
            Object p0 = p0.get();
            Window p0 = ((Activity) p0).getWindow();
            View v2 = p0.getDecorView();
            v2.getWindowVisibleDisplayFrame(v1);
            WindowManager p0 = p0.getWindowManager();
            Display p0 = p0.getDefaultDisplay();
            p0.getMetrics(v0);
        } else {
        }
        if (0 != 0) {
            if ((v0.heightPixels - v1.bottom) > OSViewUtils.MARGIN_ERROR_PX_SIZE) {
            }
        }
        return 1;
    }

    // === Inner / Anonymous Class: OSViewUtils$1 ===
    // Source file: SourceFile
    class OSViewUtils$1 implements Runnable {
        final String val$listenerKey;
        final Runnable val$runnable;

        OSViewUtils$1(String p0, Runnable p1) {
            this.val$listenerKey = p0;
            this.val$runnable = p1;
            super();
        }

        public void run() {
            ActivityLifecycleHandler v0 = ActivityLifecycleListener.getActivityLifecycleHandler();
            if (v0 != 0) {
                OSViewUtils$1$1 v2 = new OSViewUtils$1$1(this, v0);
                v0.addActivityAvailableListener(this.val$listenerKey, v2);
            }
        }

    }

    // === Inner / Anonymous Class: OSViewUtils$1$1 ===
    // Source file: SourceFile
    class OSViewUtils$1$1 extends com.onesignal.ActivityLifecycleHandler$ActivityAvailableListener {
        final com.onesignal.OSViewUtils$1 this$0;
        final com.onesignal.ActivityLifecycleHandler val$activityLifecycleHandler;

        OSViewUtils$1$1(com.onesignal.OSViewUtils$1 p0, com.onesignal.ActivityLifecycleHandler p1) {
            this.this$0 = p0;
            this.val$activityLifecycleHandler = p1;
            super();
        }

        void available(android.app.Activity p0) {
            this.val$activityLifecycleHandler.removeActivityAvailableListener(this.this$0.val$listenerKey);
            boolean v0 = OSViewUtils.isActivityFullyReady(p0);
            if (v0 != 0) {
                this.this$0.val$runnable.run();
            } else {
                OSViewUtils.decorViewReady(this.this$0.val$runnable, this.this$0.val$runnable);
            }
        }

    }
}
