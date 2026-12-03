package com.juxiao.library_utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

// Source file: SourceFile
public class DisplayUtils {
    public static float density;
    public static int densityDPI;
    private static android.view.Display display;
    public static float screenHightDip;
    public static float screenWidthDip;
    public static int screenWidthPx;
    public static int screenhightPx;

    public DisplayUtils() {
        super();
    }

    public static int dip2px(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 * p0.density) + 1056964608));
    }

    public static int dp2px(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 * p0.density) + 1056964608));
    }

    public static float getFontHeight(android.graphics.Paint p0) {
        Paint$FontMetrics p0 = p0.getFontMetrics();
        double v0 = Math.ceil(((double) (p0.descent - p0.ascent)), v1);
        return ((float) v0);
    }

    public static int getInnerLineWidth(int p0, int p1, int p2) {
        return ((int) (((float) (p0 * p2)) / ((float) p1)));
    }

    private static String getNavBarOverride() {
        try {
            Class v1 = Class.forName("android.os.SystemProperties");
            new Class[][1][0] = String.class;
            Method v1 = v1.getDeclaredMethod("get", new Class[][1]);
            v1.setAccessible(1);
            new Object[][1][0] = "qemu.hw.mainkeys";
            Object v1 = v1.invoke(0, new Object[][1]);
        }
        catch (Throwable e) {
            return ((String) v1);
        }
    }

    public static int getNavigationBarHeight(android.content.Context p0) {
        boolean v0 = DisplayUtils.hasNavBar(p0);
        if (v0 != 0) {
            Resources p0 = p0.getResources();
            int v0 = p0.getIdentifier("navigation_bar_height", "dimen", "android");
            if (v0 > 0) {
                int p0 = p0.getDimensionPixelSize(v0);
            } else {
            }
            return 0;
        }
    }

    public static int getRealHeightByRealWidth(int p0, int p1, int p2) {
        return ((int) (((float) (p2 * p1)) / ((float) p0)));
    }

    public static int getRealHeightByScreenWidth(android.app.Activity p0, int p1, int p2) {
        int p0 = DisplayUtils.getScreenWidth(p0);
        return ((int) (((float) (p0 * p2)) / ((float) p1)));
    }

    public static int getRealWidthByScreenWidth(android.app.Activity p0, int p1, int p2) {
        int p0 = DisplayUtils.getScreenWidth(p0);
        return ((int) (((float) (p0 * p2)) / ((float) p1)));
    }

    public static int getScreenHeight(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return p0.heightPixels;
    }

    public static int getScreenWidth(android.content.Context p0) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return p0.widthPixels;
    }

    public static int getStatusBarH(android.content.Context p0) {
        Resources v0 = p0.getResources();
        int v0 = v0.getIdentifier("status_bar_height", "dimen", "android");
        if (v0 > 0) {
            Resources p0 = p0.getResources();
            int p0 = p0.getDimensionPixelSize(v0);
        } else {
        }
        return 0;
    }

    public static int getStatusBarHeight(android.content.Context p0) {
        try {
            Class v0 = Class.forName("com.android.internal.R$dimen");
            Object v1 = v0.newInstance();
            Field v0 = v0.getField("status_bar_height");
            Object v0 = v0.get(v1);
            String v0 = v0.toString();
            int v0 = Integer.parseInt(v0);
            Resources v1 = p0.getResources();
            int v0 = v1.getDimensionPixelSize(v0);
        }
        catch (Exception e) {
            e.printStackTrace();
            if (0 == 0) {
                int v0 = DisplayUtils.getStatusBarH(p0);
            }
            return v0;
        }
    }

    @TargetApi(14)
    public static boolean hasNavBar(android.content.Context p0) {
        Resources v0 = p0.getResources();
        int v1 = v0.getIdentifier("config_showNavigationBar", "bool", "android");
        if (v1 != 0) {
            boolean p0 = v0.getBoolean(v1);
            String v0 = DisplayUtils.getNavBarOverride();
            boolean v1 = "1".equals(v0);
            if (v1 != 0) {
            } else {
                boolean v0 = "0".equals(v0);
                if (v0 != 0) {
                } else {
                }
            }
            return p0;
        }
        ViewConfiguration p0 = ViewConfiguration.get(p0);
        boolean p0 = p0.hasPermanentMenuKey();
        return (p0 ^ p0);
    }

    public static void initDisplay(android.content.Context p0) {
        if (DisplayUtils.display == 0) {
            if (p0 != 0) {
                Object p0 = p0.getSystemService("window");
                Display p0 = ((WindowManager) p0).getDefaultDisplay();
                DisplayUtils.display = p0;
            }
        }
    }

    public static void initDisplayOpinion(android.content.Context p0) {
        Resources v0 = p0.getResources();
        DisplayMetrics v0 = v0.getDisplayMetrics();
        DisplayUtils.density = v0.density;
        DisplayUtils.densityDPI = v0.densityDpi;
        DisplayUtils.screenWidthPx = v0.widthPixels;
        DisplayUtils.screenhightPx = v0.heightPixels;
        int v1 = DisplayUtils.px2dp(p0, ((float) v0.widthPixels));
        DisplayUtils.screenWidthDip = ((float) v1);
        int p0 = DisplayUtils.px2dp(p0, ((float) v0.heightPixels));
        DisplayUtils.screenHightDip = ((float) p0);
    }

    public static int px2dip(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 / p0.density) + 1056964608));
    }

    public static int px2dp(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 / p0.density) + 1056964608));
    }

    public static int px2sp(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 / p0.scaledDensity) + 1056964608));
    }

    public static void showSoftInputFromWindow(android.app.Activity p0, android.widget.EditText p1) {
        p1.setFocusable(1);
        p1.setFocusableInTouchMode(1);
        p1.requestFocus();
        Window p0 = p0.getWindow();
        p0.setSoftInputMode(5);
    }

    public static int sp2px(android.content.Context p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        Resources p0 = 0.getResources();
        DisplayMetrics p0 = p0.getDisplayMetrics();
        return ((int) ((p1 * p0.scaledDensity) + 1056964608));
    }

}