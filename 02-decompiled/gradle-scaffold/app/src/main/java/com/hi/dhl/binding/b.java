package com.hi.dhl.binding;

import kotlin.jvm.internal.t;
import mb.a;

// Source file: SourceFile
public final class b implements android.app.Application$ActivityLifecycleCallbacks {
    private mb.a a;

    public b(mb.a p0) {
        super();
        this.a = p0;
    }

    public void onActivityCreated(android.app.Activity p0, android.os.Bundle p1) {
        t.f(p0, "activity");
    }

    public void onActivityDestroyed(android.app.Activity p0) {
        t.f(p0, "activity");
        if (this.a == 0) {
        } else {
            this.a.invoke();
        }
        if (Build$VERSION.SDK_INT >= 29) {
            a.a(p0, this);
        }
        this.a = 0;
    }

    public void onActivityPaused(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    public void onActivityResumed(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    public void onActivitySaveInstanceState(android.app.Activity p0, android.os.Bundle p1) {
        t.f(p0, "activity");
        t.f(p1, "outState");
    }

    public void onActivityStarted(android.app.Activity p0) {
        t.f(p0, "activity");
    }

    public void onActivityStopped(android.app.Activity p0) {
        t.f(p0, "activity");
    }

}