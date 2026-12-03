package com.hi.dhl.binding.databind;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.t;
import com.hi.dhl.binding.base.FragmentDelegate;
import com.hi.dhl.binding.e;
import java.lang.reflect.Method;
import kotlin.jvm.internal.t;
import mb.l;
import p0.a;

// Source file: SourceFile
public final class b extends com.hi.dhl.binding.base.FragmentDelegate {
    private final androidx.fragment.app.Fragment b;
    private mb.l c;
    private final java.lang.reflect.Method d;

    public b(Class p0, androidx.fragment.app.Fragment p1, mb.l p2) {
        t.f(p0, "classes");
        t.f(p1, "fragment");
        super(p1);
        this.b = p1;
        this.c = p2;
        Method p0 = e.a(p0);
        this.d = p0;
    }

    public b(Class p0, androidx.fragment.app.Fragment p1, mb.l p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 4) != 0) {
        }
        super(p0, p1, 0);
    }

    public final androidx.fragment.app.Fragment e() {
        return this.b;
    }

    public androidx.databinding.ViewDataBinding f(androidx.fragment.app.Fragment p0, kotlin.reflect.j p1) {
        t.f(p0, "thisRef");
        t.f(p1, "property");
        a p1 = this.c();
        if (((ViewDataBinding) p1) == 0) {
            try {
                t p1 = p0.getViewLifecycleOwner();
                Lifecycle p1 = p1.getLifecycle();
                Lifecycle$State p1 = p1.b();
                boolean p1 = p1.isAtLeast(Lifecycle$State.INITIALIZED);
                if (p1 != 0) {
                } else {
                    String p1 = "cannot use binding in before onCreateView() or after onDestroyView() from 1.1.4. about [issue](https://github.com/hi-dhl/Binding/issues/31#issuecomment-1109733307)".toString();
                    IllegalStateException v0 = new IllegalStateException(p1);
                    throw v0;
                }
                catch (Exception e) {
                    e.printStackTrace();
                    View p1 = p0.getView();
                    if (p1 == 0) {
                        LayoutInflater p0 = p0.getLayoutInflater();
                        new Object[][1][0] = p0;
                        Object p0 = this.d.invoke(0, new Object[][1]);
                        if (p0 != 0) {
                        } else {
                            NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type T of com.hi.dhl.binding.databind.FragmentDataBinding.getValue$lambda-3");
                            throw p0;
                            View p0 = p0.getView();
                            t.c(p0);
                            ViewDataBinding p0 = g.a(p0);
                            t.c(p0);
                            t.e(p0, "bind(thisRef.view!!)!!");
                        }
                        this.d(p0);
                        Fragment p1 = this.e();
                        t p1 = p1.getViewLifecycleOwner();
                        p0.setLifecycleOwner(p1);
                        if (this.c == 0) {
                        } else {
                            this.c.invoke(p0);
                        }
                        this.c = 0;
                        return p0;
                        return this.c;
                    }
                }
            }
        }
    }

}