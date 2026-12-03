package com.arasthel.spannedgridlayoutmanager;

import android.graphics.Rect;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class a {
    public static final boolean a(android.graphics.Rect p0, android.graphics.Rect p1) {
        t.g(p0, "receiver$0");
        t.g(p1, "rect");
        boolean p0 = p0.intersects(p1.left, p1.top, p1.right, p1.bottom);
        return p0;
    }

    public static final boolean b(android.graphics.Rect p0, android.graphics.Rect p1) {
        t.g(p0, "receiver$0");
        t.g(p1, "rect");
        if (p0.right != p1.left) {
            if (p0.top != p1.bottom) {
                if (p0.left != p1.right) {
                    if (p0.bottom == p1.top) {
                    } else {
                    } else {
                    }
                    return 1;
                }
            }
        }
    }

}