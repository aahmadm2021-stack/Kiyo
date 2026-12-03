package com.hi.dhl.binding;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g0;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class c {
    public static final void a(androidx.lifecycle.Lifecycle p0, mb.a p1) {
        t.f(p0, "<this>");
        t.f(p1, "create");
        new LifecycleObserver().<init>(p0, 0, p1, 2, 0);
        p0.a(new LifecycleObserver());
    }

    public static final void b(android.app.Activity p0, mb.a p1) {
        t.f(p0, "<this>");
        t.f(p1, "destroyed");
        if (Build$VERSION.SDK_INT >= 29) {
            b v0 = new b(p1);
            g0.a(p0, v0);
        }
    }

    public static final void c(androidx.lifecycle.Lifecycle p0, mb.a p1) {
        t.f(p0, "<this>");
        t.f(p1, "destroyed");
        new LifecycleObserver().<init>(p0, p1, 0, 4, 0);
        p0.a(new LifecycleObserver());
    }

}