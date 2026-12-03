package com.hi.dhl.binding.base;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.hi.dhl.binding.c;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class FragmentDelegate {
    private p0.a a;

    public FragmentDelegate(androidx.fragment.app.Fragment p0) {
        t.f(p0, "fragment");
        super();
        Lifecycle v0 = p0.getLifecycle();
        t.e(v0, "fragment.lifecycle");
        FragmentDelegate$1 v1 = new FragmentDelegate$1(p0, this);
        c.a(v0, v1);
    }

    public static final void a(com.hi.dhl.binding.base.FragmentDelegate p0) {
        p0.b();
    }

    private final void b() {
        this.a = 0;
    }

    protected final p0.a c() {
        return this.a;
    }

    protected final void d(p0.a p0) {
        this.a = p0;
    }

    // === Inner / Anonymous Class: FragmentDelegate$1$a ===
    // Source file: SourceFile
    public final class FragmentDelegate$1$a extends androidx.fragment.app.FragmentManager$k {
        final androidx.fragment.app.Fragment a;
        final com.hi.dhl.binding.base.FragmentDelegate b;
        final androidx.fragment.app.FragmentManager c;

        FragmentDelegate$1$a(androidx.fragment.app.Fragment p0, com.hi.dhl.binding.base.FragmentDelegate p1, androidx.fragment.app.FragmentManager p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void onFragmentViewDestroyed(androidx.fragment.app.FragmentManager p0, androidx.fragment.app.Fragment p1) {
            t.f(p0, "fm");
            t.f(p1, "f");
            this.onFragmentViewDestroyed(p0, p1);
            boolean p0 = t.a(p1, this.a);
            if (p0 != 0) {
                FragmentDelegate.a(this.b);
                this.c.E1(this);
            }
        }

    }
}
