package com.hi.dhl.binding.databind;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.lifecycle.t;
import com.hi.dhl.binding.base.ActivityDelegate;
import kotlin.jvm.internal.t;
import mb.l;
import p0.a;

// Source file: SourceFile
public final class a extends com.hi.dhl.binding.base.ActivityDelegate {
    private final android.app.Activity c;
    private final int d;
    private mb.l e;

    public a(android.app.Activity p0, int p1, mb.l p2) {
        t.f(p0, "activity");
        super(p0);
        this.c = p0;
        this.d = p1;
        this.e = p2;
    }

    public a(android.app.Activity p0, int p1, mb.l p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 4) != 0) {
        }
        super(p0, p1, 0);
    }

    public final android.app.Activity f() {
        return this.c;
    }

    public final int g() {
        return this.d;
    }

    public androidx.databinding.ViewDataBinding h(android.app.Activity p0, kotlin.reflect.j p1) {
        t.f(p0, "thisRef");
        t.f(p1, "property");
        a p1 = this.d();
        if (((ViewDataBinding) p1) == 0) {
        }
        if (0 == 0) {
            Activity p1 = this.f();
            this.b(p1);
            int p1 = this.g();
            ViewDataBinding p0 = g.j(p0, p1);
            t.e(p0, "setContentView(thisRef, resId)");
            Activity p1 = this.f();
            if ((p1 instanceof ComponentActivity) != 0) {
                Activity p1 = this.f();
                p0.setLifecycleOwner(((t) p1));
            }
            this.e(p0);
            if (this.e == 0) {
            } else {
                this.e.invoke(p0);
            }
            this.e = 0;
            return p0;
        }
        return this.e;
    }

}