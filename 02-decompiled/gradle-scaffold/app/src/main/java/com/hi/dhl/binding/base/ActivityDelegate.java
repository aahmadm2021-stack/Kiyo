package com.hi.dhl.binding.base;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.hi.dhl.binding.c;
import com.hi.dhl.binding.d;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class ActivityDelegate {
    private p0.a a;
    private final String b;

    public ActivityDelegate(android.app.Activity p0) {
        t.f(p0, "activity");
        super();
        this.b = "com.hi.dhl.binding.lifecycle_fragment";
        if ((p0 instanceof ComponentActivity) != 0) {
            Lifecycle p0 = ((ComponentActivity) p0).getLifecycle();
            t.e(p0, "activity.lifecycle");
            ActivityDelegate$1 v0 = new ActivityDelegate$1(this);
            c.c(p0, v0);
        } else {
            if (Build$VERSION.SDK_INT >= 29) {
                ActivityDelegate$2 v0 = new ActivityDelegate$2(this);
                c.b(p0, v0);
            }
        }
    }

    public static final void a(com.hi.dhl.binding.base.ActivityDelegate p0) {
        p0.c();
    }

    private final void c() {
        this.a = 0;
    }

    public final void b(android.app.Activity p0) {
        t.f(p0, "activity");
        if ((p0 instanceof FragmentActivity) == 0) {
            if ((p0 instanceof AppCompatActivity) != 0) {
            } else {
                if (Build$VERSION.SDK_INT >= 29) {
                } else {
                    FragmentManager p0 = p0.getFragmentManager();
                    Fragment v1 = p0.findFragmentByTag("com.hi.dhl.binding.lifecycle_fragment");
                    if (v1 == 0) {
                        FragmentTransaction v1 = p0.beginTransaction();
                        ActivityDelegate$addLifecycleFragment$$inlined$registerLifecycleBelowQ$1 v3 = new ActivityDelegate$addLifecycleFragment$$inlined$registerLifecycleBelowQ$1(this);
                        d v2 = new d(v3);
                        FragmentTransaction v0 = v1.add(v2, "com.hi.dhl.binding.lifecycle_fragment");
                        v0.commit();
                        p0.executePendingTransactions();
                    }
                }
            }
        }
    }

    protected final p0.a d() {
        return this.a;
    }

    protected final void e(p0.a p0) {
        this.a = p0;
    }

}