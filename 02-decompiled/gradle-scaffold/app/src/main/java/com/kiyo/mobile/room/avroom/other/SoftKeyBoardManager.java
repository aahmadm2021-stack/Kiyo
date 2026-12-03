package com.kiyo.mobile.room.avroom.other;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.qiniu.android.utils.LogUtil;
import com.tongdaxing.erban.libcommon.ext.n;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class SoftKeyBoardManager {
    public static final com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager$a e;
    static final kotlin.reflect.j[] f;
    private android.view.View a;
    private int b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final kotlin.f d;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(SoftKeyBoardManager.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/other/SoftKeyBoardManagerDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        SoftKeyBoardManager.f = new j[][1];
        SoftKeyBoardManager$a v0 = new SoftKeyBoardManager$a(0);
        SoftKeyBoardManager.e = v0;
    }

    public SoftKeyBoardManager(androidx.fragment.app.FragmentActivity p0) {
        t.f(p0, "activity");
        super();
        n v0 = new n();
        this.c = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, SoftKeyBoardManager$_rect$2.INSTANCE);
        this.d = v0;
        Window p0 = p0.getWindow();
        View p0 = p0.getDecorView();
        t.e(p0, "getDecorView(...)");
        this.a = p0;
        ViewTreeObserver p0 = p0.getViewTreeObserver();
        if (p0 == 0) {
            LogUtil.d("", "viewTreeObserver == null.");
        } else {
            q v0 = new q(this);
            "".addOnGlobalLayoutListener(v0);
        }
    }

    public static void a(com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager p0) {
        SoftKeyBoardManager.b(p0);
    }

    private static final void b(com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager p0) {
        t.f(p0, "this$0");
        p0.g();
    }

    public static final void c(com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager p0, com.kiyo.mobile.room.avroom.other.r p1) {
        p0.h(p1);
    }

    public static final void d(androidx.fragment.app.FragmentActivity p0, com.kiyo.mobile.room.avroom.other.r p1) {
        SoftKeyBoardManager.e.a(p0, p1);
    }

    private final com.kiyo.mobile.room.avroom.other.r e() {
        Object v0 = this.c.a(this, SoftKeyBoardManager.f[0]);
        return ((r) v0);
    }

    private final android.graphics.Rect f() {
        Object v0 = this.d.getValue();
        return ((Rect) v0);
    }

    private final void g() {
        r v0 = this.e();
        if (v0 == 0) {
            return;
        }
        Rect v0 = this.f();
        v0.setEmpty();
        Rect v1 = this.f();
        this.a.getWindowVisibleDisplayFrame(v1);
        Rect v0 = this.f();
        int v0 = v0.height();
        if (this.b == 0) {
            this.b = v0;
            return;
        }
        if (this.b == v0) {
            return;
        }
        if ((this.b - v0) > 200) {
            r v1 = this.e();
            if (v1 != 0) {
                v1.T0((this.b - v0));
            }
            this.b = v0;
            return;
        }
        if ((v0 - v1) > 200) {
            r v2 = this.e();
            if (v2 != 0) {
                v2.q3((v0 - v1));
            }
            this.b = v0;
        }
    }

    private final void h(com.kiyo.mobile.room.avroom.other.r p0) {
        this.c.b(this, SoftKeyBoardManager.f[0], p0);
    }

    // === Inner / Anonymous Class: SoftKeyBoardManager$a ===
    // Source file: SourceFile
    public final class SoftKeyBoardManager$a {
        private SoftKeyBoardManager$a() {
            super();
        }

        public SoftKeyBoardManager$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(androidx.fragment.app.FragmentActivity p0, com.kiyo.mobile.room.avroom.other.r p1) {
            if (p0 != 0) {
                boolean v0 = p0.isFinishing();
                if (v0 == 0) {
                    boolean v0 = p0.isDestroyed();
                    if (v0 != 0) {
                    } else {
                        SoftKeyBoardManager v0 = new SoftKeyBoardManager(p0);
                        SoftKeyBoardManager.c(v0, p1);
                    }
                }
            }
        }

    }
}
