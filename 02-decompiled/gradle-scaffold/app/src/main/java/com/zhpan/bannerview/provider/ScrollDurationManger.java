package com.zhpan.bannerview.provider;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import ea.a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

// Source file: SourceFile
public class ScrollDurationManger extends androidx.recyclerview.widget.LinearLayoutManager {
    private final androidx.recyclerview.widget.LinearLayoutManager a;
    private final int b;

    public ScrollDurationManger(androidx.viewpager2.widget.ViewPager2 p0, int p1, androidx.recyclerview.widget.LinearLayoutManager p2) {
        Context p0 = p0.getContext();
        int v0 = p2.getOrientation();
        super(p0, v0, 0);
        this.b = p1;
        this.a = p2;
    }

    static int a(com.zhpan.bannerview.provider.ScrollDurationManger p0) {
        return p0.b;
    }

    protected void calculateExtraLayoutSpace(androidx.recyclerview.widget.RecyclerView$State p0, int[] p1) {
        try {
            Class v0 = this.a.getClass();
            Class v4 = p0.getClass();
            new Class[][2][0] = v4;
            Class v4 = p1.getClass();
            new Class[][2][1] = v4;
            Method v0 = v0.getDeclaredMethod("calculateExtraLayoutSpace", new Class[][2]);
            v0.setAccessible(1);
            new Object[][2][0] = p0;
            new Object[][2][1] = p1;
            v0.invoke(this.a, new Object[][2]);
        }
        catch (InvocationTargetException e) {
            catch (IllegalAccessException e) {
                catch (NoSuchMethodException e) {
                    e.printStackTrace();
                    String p0 = e.getMessage();
                    a.e(p0);
                }
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, androidx.core.view.accessibility.u p2) {
        this.a.onInitializeAccessibilityNodeInfo(p0, p1, p2);
    }

    public boolean performAccessibilityAction(androidx.recyclerview.widget.RecyclerView$Recycler p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2, android.os.Bundle p3) {
        boolean p0 = this.a.performAccessibilityAction(p0, p1, p2, p3);
        return p0;
    }

    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView p0, android.view.View p1, android.graphics.Rect p2, boolean p3, boolean p4) {
        return 0;
    }

    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView p0, androidx.recyclerview.widget.RecyclerView$State p1, int p2) {
        Context p0 = p0.getContext();
        ScrollDurationManger$a p1 = new ScrollDurationManger$a(this, p0);
        p1.setTargetPosition(p2);
        this.startSmoothScroll(p1);
    }

    // === Inner / Anonymous Class: ScrollDurationManger$a ===
    // Source file: SourceFile
    class ScrollDurationManger$a extends androidx.recyclerview.widget.LinearSmoothScroller {
        final com.zhpan.bannerview.provider.ScrollDurationManger a;

        ScrollDurationManger$a(com.zhpan.bannerview.provider.ScrollDurationManger p0, android.content.Context p1) {
            this.a = p0;
            super(p1);
        }

        protected int calculateTimeForDeceleration(int p0) {
            int p0 = ScrollDurationManger.a(this.a);
            return p0;
        }

    }
}
