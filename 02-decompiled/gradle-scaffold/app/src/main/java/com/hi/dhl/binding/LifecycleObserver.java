package com.hi.dhl.binding;

import androidx.lifecycle.BindingLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.t;
import mb.a;

// Source file: SourceFile
public final class LifecycleObserver extends androidx.lifecycle.BindingLifecycleObserver {
    private androidx.lifecycle.Lifecycle a;
    private mb.a b;
    private mb.a c;

    public LifecycleObserver(androidx.lifecycle.Lifecycle p0, mb.a p1, mb.a p2) {
        super();
        this.a = p0;
        this.b = p1;
        this.c = p2;
    }

    public LifecycleObserver(androidx.lifecycle.Lifecycle p0, mb.a p1, mb.a p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public final void b(androidx.lifecycle.Lifecycle p0) {
        this.a = p0;
    }

    public void onCreate(androidx.lifecycle.t p0) {
        t.f(p0, "owner");
        if (this.c == 0) {
        } else {
            this.c.invoke();
        }
    }

    public void onDestroy(androidx.lifecycle.t p0) {
        t.f(p0, "owner");
        if (this.b == 0) {
        } else {
            this.b.invoke();
        }
        if (this.a == 0) {
        } else {
            this.a.d(this);
            this.b(0);
        }
        this.c = 0;
        this.b = 0;
    }

}