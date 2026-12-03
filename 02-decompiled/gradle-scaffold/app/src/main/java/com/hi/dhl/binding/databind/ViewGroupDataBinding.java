package com.hi.dhl.binding.databind;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.hi.dhl.binding.c;
import com.hi.dhl.binding.d;
import kotlin.jvm.internal.t;
import mb.l;

// Source file: SourceFile
public final class ViewGroupDataBinding {
    private final int a;
    private final android.view.LayoutInflater b;
    private final android.view.ViewGroup c;
    private mb.l d;
    private p0.a e;

    public ViewGroupDataBinding(Class p0, int p1, android.view.LayoutInflater p2, android.view.ViewGroup p3, mb.l p4) {
        t.f(p0, "classes");
        t.f(p2, "inflater");
        super();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        if (p3 == 0) {
        } else {
            Context p0 = p3.getContext();
            if ((p0 instanceof ComponentActivity) != 0) {
                Context p0 = p3.getContext();
                if (p0 != 0) {
                    Lifecycle p0 = ((ComponentActivity) p0).getLifecycle();
                    t.e(p0, "context as ComponentActivity).lifecycle");
                    ViewGroupDataBinding$1$1 p1 = new ViewGroupDataBinding$1$1(this);
                    c.c(p0, p1);
                } else {
                    NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type androidx.activity.ComponentActivity");
                    throw p0;
                    if ((p0 instanceof Activity) != 0) {
                        Context p0 = p3.getContext();
                        if (p0 != 0) {
                            if (Build$VERSION.SDK_INT >= 29) {
                                ViewGroupDataBinding$1$2 p1 = new ViewGroupDataBinding$1$2(this);
                                c.b(((Activity) p0), p1);
                            } else {
                                if ((((Activity) p0) instanceof FragmentActivity) == 0) {
                                if ((((Activity) p0) instanceof AppCompatActivity) != 0) {
                                } else {
                                if (p1 < 29) { /* -> :cond_6a */ }
                                FragmentManager p0 = ((Activity) p0).getFragmentManager();
                                Fragment p2 = p0.findFragmentByTag("com.hi.dhl.binding.lifecycle_fragment");
                                if (p2 != 0) { /* -> :cond_97 */ }
                                FragmentTransaction p2 = p0.beginTransaction();
                                ViewGroupDataBinding$_init_$lambda-1$$inlined$registerLifecycleBelowQ$1 p4 = new ViewGroupDataBinding$_init_$lambda-1$$inlined$registerLifecycleBelowQ$1(this);
                                d p3 = new d(p4);
                                FragmentTransaction p1 = p2.add(p3, "com.hi.dhl.binding.lifecycle_fragment");
                                p1.commit();
                                p0.executePendingTransactions();
                                NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                                throw p0;
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public ViewGroupDataBinding(Class p0, int p1, android.view.LayoutInflater p2, android.view.ViewGroup p3, mb.l p4, int p5, kotlin.jvm.internal.o p6) {
        if ((p5 & 8) != 0) {
        } else {
        }
        if ((p5 & 16) != 0) {
        } else {
        }
        this.<init>(p0, p1, p2, p3, p4);
    }

    public static final void a(com.hi.dhl.binding.databind.ViewGroupDataBinding p0) {
        p0.b();
    }

    private final void b() {
        this.e = 0;
    }

    public final android.view.LayoutInflater c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public p0.a e(android.view.ViewGroup p0, kotlin.reflect.j p1) {
        t.f(p0, "thisRef");
        t.f(p1, "property");
        if (this.e == 0) {
        }
        if (0 == 0) {
            LayoutInflater p1 = this.c();
            int v1 = this.d();
            ViewDataBinding p1 = g.h(p1, v1, p0, 1);
            if (p1 != 0) {
                this.e = p1;
                if (this.d == 0) {
                } else {
                    this.d.invoke(p1);
                }
                this.d = 0;
            } else {
                NullPointerException p0 = new NullPointerException("null cannot be cast to non-null type T of com.hi.dhl.binding.databind.ViewGroupDataBinding.getValue$lambda-4");
                throw p0;
            }
        }
        return "null cannot be cast to non-null type T of com.hi.dhl.binding.databind.ViewGroupDataBinding.getValue$lambda-4";
    }

}