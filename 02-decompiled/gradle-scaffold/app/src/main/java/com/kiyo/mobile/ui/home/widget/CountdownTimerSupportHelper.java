package com.kiyo.mobile.ui.home.widget;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import ua.a;
import ua.b;

// Source file: SourceFile
public final class CountdownTimerSupportHelper implements ua.b {
    public static final com.kiyo.mobile.ui.home.widget.CountdownTimerSupportHelper a;
    private static final java.util.ArrayList b;
    private static ua.a c;
    private static final kotlin.f d;

    static {
        CountdownTimerSupportHelper v0 = new CountdownTimerSupportHelper();
        CountdownTimerSupportHelper.a = v0;
        ArrayList v0 = new ArrayList(0);
        CountdownTimerSupportHelper.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, CountdownTimerSupportHelper$_publishProcessor$2.INSTANCE);
        CountdownTimerSupportHelper.d = v0;
    }

    private CountdownTimerSupportHelper() {
        super();
    }

    private final void a() {
        CountdownTimerSupportHelper.b.clear();
    }

    public void L2(long p0) {
        Iterator v0 = CountdownTimerSupportHelper.b.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((b) v1).L2(p0, p1);
            // loop back -> :goto_6
        }
    }

    public final void b(ua.b p0) {
        t.f(p0, "onCountDownTimerListener");
        CountdownTimerSupportHelper.b.add(p0);
    }

    public final void c() {
        if (CountdownTimerSupportHelper.c != 0) {
            boolean v0 = CountdownTimerSupportHelper.c.i();
            if (v0 == 1) {
            }
        }
        if (1 != 0) {
            return;
        }
        if (CountdownTimerSupportHelper.c == 0) {
            a v0 = new a(432000000, 1, 1000, v4);
            v0.m(this);
            CountdownTimerSupportHelper.c = v0;
        }
        if (CountdownTimerSupportHelper.c != 0) {
            CountdownTimerSupportHelper.c.o();
            CountdownTimerSupportHelper.c.j();
            CountdownTimerSupportHelper.c.n();
        }
    }

    public final void d() {
        if (CountdownTimerSupportHelper.c != 0) {
            CountdownTimerSupportHelper.c.m(0);
            CountdownTimerSupportHelper.c.o();
        }
        CountdownTimerSupportHelper.c = 0;
        this.a();
    }

    public final void e(ua.b p0) {
        t.f(p0, "onCountDownTimerListener");
        CountdownTimerSupportHelper.b.remove(p0);
    }

    public void onCancel() {
        Iterator v0 = CountdownTimerSupportHelper.b.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((b) v1).onCancel();
            // loop back -> :goto_6
        }
    }

    public void u() {
        Iterator v0 = CountdownTimerSupportHelper.b.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            ((b) v1).u();
            // loop back -> :goto_6
        }
    }

}