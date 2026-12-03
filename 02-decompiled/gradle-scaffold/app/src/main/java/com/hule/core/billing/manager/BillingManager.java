package com.hule.core.billing.manager;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.a;
import com.android.billingclient.api.d;
import com.android.billingclient.api.g;
import com.android.billingclient.api.h;
import com.android.billingclient.api.i;
import com.android.billingclient.api.m;
import com.android.billingclient.api.q;
import com.android.billingclient.api.r;
import com.android.billingclient.api.s;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.s;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import p4.b;
import q4.a;
import r4.a;
import s4.a;
import s4.b;
import s4.c;
import s4.d;
import s4.e;
import s4.f;
import s4.g;
import s4.h;
import s4.i;
import s4.j;
import s4.k;
import s4.l;
import s4.m;
import s4.n;
import s4.o;
import s4.p;
import t4.d;

// Source file: SourceFile
public final class BillingManager implements androidx.lifecycle.f, com.android.billingclient.api.p {
    public static final com.hule.core.billing.manager.BillingManager$b k;
    static final kotlin.reflect.j[] l;
    private static final int m;
    private static final int n;
    private final java.lang.ref.WeakReference a;
    private final int b;
    private final q4.a c;
    private boolean d;
    private final q4.a e;
    private final java.util.List f;
    private final java.util.Set g;
    private boolean h;
    private boolean i;
    private com.hule.core.billing.manager.BillingManager$a j;

    static {
        MutablePropertyReference1Impl v2 = new MutablePropertyReference1Impl(BillingManager.class, "_billingClient", "get_billingClient()Lcom/android/billingclient/api/BillingClient;", 0);
        h v2 = w.e(v2);
        new j[][2][0] = v2;
        MutablePropertyReference1Impl v2 = new MutablePropertyReference1Impl(BillingManager.class, "_billingUpdatesListener", "get_billingUpdatesListener()Lcom/hule/core/billing/manager/BillingManagerDelegate;", 0);
        h v2 = w.e(v2);
        new j[][2][1] = v2;
        BillingManager.l = new j[][2];
        BillingManager$b v1 = new BillingManager$b(0);
        BillingManager.k = v1;
        BillingManager.m = 1;
        BillingManager.n = 2;
    }

    public BillingManager(java.lang.ref.WeakReference p0, androidx.lifecycle.Lifecycle p1, int p2, s4.o p3) {
        t.f(p0, "context");
        t.f(p1, "lifecycle");
        t.f(p3, "billingUpdatesListener");
        super();
        this.a = p0;
        this.b = p2;
        a p2 = new a();
        this.c = p2;
        a p2 = new a();
        this.e = p2;
        ArrayList p2 = new ArrayList(0);
        this.f = p2;
        HashSet p2 = new HashSet();
        this.g = p2;
        this.i = 1;
        BillingManager$a v0 = new BillingManager$a(this);
        this.j = v0;
        d v0 = a.a();
        d.d(v0, 0, "Creating Billing client.", 1, 0);
        BillingManager$defaultLifecycleObserver$1 v0 = new BillingManager$defaultLifecycleObserver$1(this);
        d v1 = a.a();
        d.b(v1, 0, "Register lifecycle observer.", 1, 0);
        p1.a(v0);
        d p1 = a.a();
        d.b(p1, 0, "Bind billing update listener.", 1, 0);
        this.c0(p3);
        d p1 = a.a();
        d.d(p1, 0, "Create billing client object.", 1, 0);
        Object p0 = p0.get();
        if (((FragmentActivity) p0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "init func, current activity is recycled.", 1, 0);
        } else {
            d p1 = a.a();
            d.d(p1, 0, "init billingClient.", 1, 0);
            d$a p0 = d.g(p0);
            d$a p0 = p0.c(this);
            d$a p0 = p0.b();
            d p0 = p0.a();
            this.b0(p0);
        }
        d p0 = a.a();
        d.d(p0, 0, "Starting setup.", 1, 0);
        d p0 = a.a();
        d.b(p0, 0, "Start Service Connection and query purchases.", 1, 0);
        this.d0();
    }

    public BillingManager(java.lang.ref.WeakReference p0, androidx.lifecycle.Lifecycle p1, int p2, s4.o p3, int p4, kotlin.jvm.internal.o p5) {
        if ((p4 & 4) != 0) {
        }
        super(p0, p1, BillingManager.m, p3);
    }

    private static final void B(com.android.billingclient.api.Purchase p0, com.hule.core.billing.manager.BillingManager p1) {
        t.f(p0, "$purchase");
        t.f(p1, "this$0");
        i v0 = new i(p1, p0);
        a$a v1 = a.b();
        String p0 = p0.d();
        a$a p0 = v1.b(p0);
        a p0 = p0.a();
        t.e(p0, "newBuilder().setPurchase…                 .build()");
        d p1 = p1.H();
        if (p1 == 0) {
        } else {
            p1.a(0, v0);
        }
        if (v.a == 0) {
            d p0 = a.a();
            d.i(p0, 0, "acknowledgePurchase --> _billingClient purchasesResult is null.", 1, 0);
        }
    }

    private static final void C(com.hule.core.billing.manager.BillingManager p0, com.android.billingclient.api.Purchase p1, com.android.billingclient.api.h p2) {
        t.f(p0, "this$0");
        t.f(p1, "$purchase");
        t.f(p2, "billingResult");
        o p0 = p0.I();
        if (p0 == 0) {
        } else {
            String v0 = p1.d();
            p0.f(v0, p2, p1);
        }
    }

    private static final void E(com.android.billingclient.api.Purchase p0, com.hule.core.billing.manager.BillingManager p1) {
        t.f(p0, "$purchase");
        t.f(p1, "this$0");
        k v0 = new k(p1, p0);
        i$a v1 = i.b();
        String p0 = p0.d();
        i$a p0 = v1.b(p0);
        i p0 = p0.a();
        t.e(p0, "newBuilder().setPurchase…se.purchaseToken).build()");
        d p1 = p1.H();
        if (p1 == 0) {
        } else {
            p1.b(0, v0);
        }
        if (v.a == 0) {
            d p0 = a.a();
            d.i(p0, 0, "consumeAsync --> _billingClient purchasesResult is null.", 1, 0);
        }
    }

    private static final void F(com.hule.core.billing.manager.BillingManager p0, com.android.billingclient.api.Purchase p1, com.android.billingclient.api.h p2, String p3) {
        t.f(p0, "this$0");
        t.f(p1, "$purchase");
        t.f(p2, "responseCode");
        t.f(p3, "purchaseToken");
        o p0 = p0.I();
        if (p0 == 0) {
        } else {
            p0.i(p3, p2, p1);
        }
    }

    private final String G() {
        if (this.b == BillingManager.m) {
        } else {
        }
        return "subs";
    }

    private final com.android.billingclient.api.d H() {
        Object v0 = this.c.a(this, BillingManager.l[0]);
        return ((d) v0);
    }

    private final s4.o I() {
        Object v0 = this.e.a(this, BillingManager.l[1]);
        return ((o) v0);
    }

    private final void J(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return;
            }
            this.f.addAll(((Collection) p0));
        }
    }

    private final void K(com.android.billingclient.api.m p0, String p1, s4.p p2) {
        d v0 = a.a();
        d.d(v0, 0, "initiate Purchase Flow.", 1, 0);
        d v0 = a.a();
        StringBuilder v2 = new StringBuilder();
        v2.append("Launching ");
        String v4 = p0.d();
        v2.append(v4);
        v2.append(" purchase flow.");
        String v2 = v2.toString();
        d.d(v0, 0, v2, 1, 0);
        d v0 = a.a();
        d.b(v0, 0, "launchBillingFlow.", 1, 0);
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "initiatePurchaseFlow --> current activity is recycled.", 1, 0);
            return;
        }
        g$b$a v1 = g$b.a();
        g$b$a v1 = v1.b(p0);
        g$b v1 = v1.a();
        List v1 = s.e(v1);
        g$a v2 = g.a();
        g$a v1 = v2.c(v1);
        g$a v1 = v1.b("initiatePurchaseFlow --> current activity is recycled.");
        g v7 = v1.a();
        t.e(v7, "newBuilder()\n           …\n                .build()");
        new e().<init>(this, ((FragmentActivity) v0), v7, p2, "initiatePurchaseFlow --> current activity is recycled.", p0);
        ((FragmentActivity) v0).runOnUiThread(new e());
    }

    private final void L(com.android.billingclient.api.SkuDetails p0, String p1, s4.p p2) {
        d v0 = a.a();
        d.d(v0, 0, "initiate Purchase Flow.", 1, 0);
        d v0 = a.a();
        StringBuilder v2 = new StringBuilder();
        v2.append("Launching ");
        String v4 = p0.g();
        v2.append(v4);
        v2.append(" purchase flow.");
        String v2 = v2.toString();
        d.d(v0, 0, v2, 1, 0);
        d v0 = a.a();
        d.b(v0, 0, "launchBillingFlow.", 1, 0);
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "initiatePurchaseFlow --> current activity is recycled.", 1, 0);
            return;
        }
        g$a v1 = g.a();
        g$a v1 = v1.d(p0);
        g$a v1 = v1.b("initiatePurchaseFlow --> current activity is recycled.");
        g v7 = v1.a();
        t.e(v7, "newBuilder()\n           …rId)\n            .build()");
        new d().<init>(this, ((FragmentActivity) v0), v7, p2, "initiatePurchaseFlow --> current activity is recycled.", p0);
        ((FragmentActivity) v0).runOnUiThread(new d());
    }

    private static final void M(com.hule.core.billing.manager.BillingManager p0, androidx.fragment.app.FragmentActivity p1, com.android.billingclient.api.g p2, s4.p p3, String p4, com.android.billingclient.api.SkuDetails p5) {
        t.f(p0, "this$0");
        t.f(p2, "$billingFlowParams");
        t.f(p3, "$launchBillingFlowListener");
        t.f(p4, "$orderId");
        t.f(p5, "$skuDetails");
        d p0 = p0.H();
        if (p0 == 0) {
        } else {
            h p0 = 0.f(p1, p2);
        }
        if (p0 == 0) {
            d p0 = a.a();
            d.i(p0, 0, "initiatePurchaseFlow --> _billingClient purchasesResult is null.", 1, 0);
            return;
        }
        d p2 = a.a();
        StringBuilder v1 = new StringBuilder();
        v1.append("billingResult response code is ");
        int v2 = p0.b();
        v1.append(v2);
        v1.append(" ; error message is ");
        String v2 = p0.a();
        v1.append(v2);
        v1.append(46);
        String v1 = v1.toString();
        d.d(p2, 0, v1, 1, 0);
        int p2 = p0.b();
        if (p2 != -2) {
            if (p2 != 0) {
                if (p2 != 1) {
                    if (p2 != 7) {
                        if (p2 != 8) {
                            int p1 = p0.b();
                            String p0 = p0.a();
                            p3.n0(p1, p0);
                        } else {
                            p3.a0();
                            p3.g0();
                            p$a.b(p3, 0, "User cancel current operator.", p1, 0);
                            b p0 = b.h.b(p5);
                            p3.n(p4, p0);
                            p3.c();
                        }
                    }
                }
            }
        }
    }

    private static final void N(com.hule.core.billing.manager.BillingManager p0, androidx.fragment.app.FragmentActivity p1, com.android.billingclient.api.g p2, s4.p p3, String p4, com.android.billingclient.api.m p5) {
        t.f(p0, "this$0");
        t.f(p2, "$billingFlowParams");
        t.f(p3, "$launchBillingFlowListener");
        t.f(p4, "$orderId");
        t.f(p5, "$productDetails");
        d p0 = p0.H();
        if (p0 == 0) {
        } else {
            h p0 = 0.f(p1, p2);
        }
        if (p0 == 0) {
            d p0 = a.a();
            d.i(p0, 0, "initiatePurchaseFlow --> _billingClient purchasesResult is null.", 1, 0);
            return;
        }
        d p2 = a.a();
        StringBuilder v1 = new StringBuilder();
        v1.append("billingResult response code is ");
        int v2 = p0.b();
        v1.append(v2);
        v1.append(" ; error message is ");
        String v2 = p0.a();
        v1.append(v2);
        v1.append(46);
        String v1 = v1.toString();
        d.d(p2, 0, v1, 1, 0);
        int p2 = p0.b();
        if (p2 != -2) {
            if (p2 != 0) {
                if (p2 != 1) {
                    if (p2 != 7) {
                        if (p2 != 8) {
                            int p1 = p0.b();
                            String p0 = p0.a();
                            p3.n0(p1, p0);
                        } else {
                            p3.a0();
                            p3.g0();
                            p$a.b(p3, 0, "User cancel current operator.", p1, 0);
                            b p0 = b.h.a(p5);
                            p3.n(p4, p0);
                            p3.c();
                        }
                    }
                }
            }
        }
    }

    private final void O(com.android.billingclient.api.h p0, java.util.List p1, boolean p2) {
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "onPurchasesUpdated --> current activity is recycled.", 1, 0);
            return;
        }
        d v3 = a.a();
        d.d(v3, 0, "onPurchasesUpdated --> runOnUiThread.", 1, 0);
        a v1 = new a(p0, this, "onPurchasesUpdated --> current activity is recycled.", p2);
        ((FragmentActivity) v0).runOnUiThread(v1);
    }

    private static final void P(com.android.billingclient.api.h p0, com.hule.core.billing.manager.BillingManager p1, java.util.List p2, boolean p3) {
        t.f(p0, "$billingResult");
        t.f(p1, "this$0");
        int v0 = p0.b();
        if (v0 != 0) {
            if (v0 != 1) {
                StringBuilder v0 = new StringBuilder();
                v0.append("onPurchasesUpdated() got unknown resultCode: ");
                int p0 = p0.b();
                v0.append(p0);
                v0.append(46);
                String p0 = v0.toString();
                d v0 = a.a();
                d.d(v0, 0, p0, 1, 0);
                o p1 = p1.I();
                if (p1 == 0) {
                } else {
                    p1.d0(p0);
                    d p0 = a.a();
                    d.d(p0, 0, "onPurchasesUpdated() - user cancelled the purchase flow - skipping", 1, 0);
                    o p0 = p1.I();
                    if (p0 == 0) {
                    } else {
                        p0.F();
                        p1.J(1);
                        o p0 = p1.I();
                        if (p0 == 0) {
                        } else {
                            p0.Y(p1.f, 0);
                        }
                    }
                }
            }
        }
    }

    private final void Q(com.android.billingclient.api.h p0, java.util.List p1, boolean p2) {
        int v0 = p0.b();
        if (v0 != 0) {
            d p1 = a.a();
            StringBuilder p2 = new StringBuilder();
            p2.append("Billing client was null or result code (");
            int p0 = p0.b();
            p2.append(p0);
            p2.append(") was bad - quitting");
            String p0 = p2.toString();
            d.i(p1, 0, p0, 1, 0);
            return;
        }
        d v0 = a.a();
        d.d(v0, 0, "Query inventory was successful.", 1, 0);
        this.f.clear();
        d v0 = a.a();
        d.b(v0, 0, "Updated purchases state.", 1, 0);
        this.O(p0, p1, p2);
    }

    private final void R() {
        d v0 = a.a();
        d.d(v0, 0, "Setup successful. Querying inventory.", 1, 0);
        String v0 = this.G();
        this.S(v0, 1);
    }

    private static final void T(com.hule.core.billing.manager.BillingManager p0, String p1, boolean p2) {
        t.f(p0, "this$0");
        t.f(p1, "$skuType");
        long v0 = System.currentTimeMillis();
        if (p0.h != 0) {
            d v2 = p0.H();
            if (v2 == 0) {
            } else {
                r$a v6 = r.a();
                r$a p1 = v6.b(p1);
                r p1 = p1.a();
                b v6 = new b(v0, v1, 0, p2);
                v2.i(p1, v6);
            }
            if (v.a == 0) {
                d p0 = a.a();
                d.i(p0, 0, "queryPurchases --> _billingClient purchasesResult is null.", 1, 0);
                d v2 = p0.H();
                if (v2 == 0) {
                } else {
                    c v6 = new c(v0, v1, 0, p2);
                    v2.j(p1, v6);
                }
                if (v.a == 0) {
                    d p0 = a.a();
                    d.i(p0, 0, "queryPurchases --> _billingClient purchasesResult is null.", 1, 0);
                }
            }
        }
    }

    private static final void U(long p0, com.hule.core.billing.manager.BillingManager p1, boolean p2, com.android.billingclient.api.h p3, java.util.List p4) {
        t.f(p2, "this$0");
        t.f(p4, "billingResult");
        t.f(p5, "purchases");
        d v0 = a.a();
        StringBuilder v1 = new StringBuilder();
        v1.append("Querying purchases elapsed time: ");
        long v2 = System.currentTimeMillis();
        v1.append((v2 - p0), v3);
        v1.append("ms");
        String p0 = v1.toString();
        d.b(v0, 0, p0, 1, 0);
        int p0 = p4.b();
        if (p0 == 0) {
            d p0 = a.a();
            d.d(p0, 0, "Skipped subscription purchases query since they are not supported", 1, 0);
        } else {
            d p0 = a.a();
            StringBuilder v0 = new StringBuilder();
            v0.append("queryPurchases() got an error response code: ");
            int v2 = p4.b();
            v0.append(v2);
            v0.append(46);
            String v0 = v0.toString();
            d.i(p0, 0, v0, 1, 0);
        }
        d p0 = a.a();
        d.d(p0, 0, "Start query purchases finished.", 1, 0);
        p2.Q(p4, p5, p3);
    }

    private static final void V(long p0, com.hule.core.billing.manager.BillingManager p1, boolean p2, com.android.billingclient.api.h p3, java.util.List p4) {
        t.f(p2, "this$0");
        t.f(p4, "billingResult");
        t.f(p5, "purchases");
        d v0 = a.a();
        StringBuilder v1 = new StringBuilder();
        v1.append("Querying purchases elapsed time: ");
        long v2 = System.currentTimeMillis();
        v1.append((v2 - p0), v3);
        v1.append("ms");
        String p0 = v1.toString();
        d.b(v0, 0, p0, 1, 0);
        int p0 = p4.b();
        if (p0 == 0) {
            d p0 = a.a();
            d.d(p0, 0, "Skipped subscription purchases query since they are not supported", 1, 0);
        } else {
            d p0 = a.a();
            StringBuilder v0 = new StringBuilder();
            v0.append("queryPurchases() got an error response code: ");
            int v2 = p4.b();
            v0.append(v2);
            v0.append(46);
            String v0 = v0.toString();
            d.i(p0, 0, v0, 1, 0);
        }
        d p0 = a.a();
        d.d(p0, 0, "Start query purchases finished.", 1, 0);
        p2.Q(p4, p5, p3);
    }

    private static final void X(com.hule.core.billing.manager.BillingManager p0, String p1, String p2, s4.p p3, String p4) {
        t.f(p0, "this$0");
        t.f(p1, "$productId");
        t.f(p2, "$skuType");
        t.f(p3, "$launchBillingFlowListener");
        t.f(p4, "$orderId");
        if (p0.h != 0) {
            q$b$a v0 = q$b.a();
            q$b$a p1 = v0.b(p1);
            q$b$a p1 = p1.c(p2);
            q$b p1 = p1.a();
            List p1 = s.e(p1);
            q$a p2 = q.a();
            q$a p1 = p2.b(p1);
            q p1 = p1.a();
            t.e(p1, "newBuilder().setProductList(productList).build()");
            d p2 = p0.H();
            if (p2 == 0) {
            } else {
                m v0 = new m(p3, p0, p4);
                p2.h(p1, v0);
                ArrayList v0 = new ArrayList(1);
                v0.add(p1);
                s$a p1 = s.c();
                s$a p1 = p1.b(v0);
                s$a p1 = p1.c(p2);
                s p1 = p1.a();
                t.e(p1, "newBuilder().setSkusList….setType(skuType).build()");
                d p2 = p0.H();
                if (p2 == 0) {
                } else {
                    n v2 = new n(p3, 0, p4);
                    p2.k(p1, v2);
                }
                if (v.a == 0) {
                    d p0 = a.a();
                    d.i(p0, 0, "querySkuDetailsAsyncAndLaunchBillingFlow --> _billingClient purchasesResult is null.", 1, 0);
                }
            }
        }
    }

    private static final void Y(s4.p p0, com.hule.core.billing.manager.BillingManager p1, String p2, com.android.billingclient.api.h p3, java.util.List p4) {
        t.f(p0, "$launchBillingFlowListener");
        t.f(p1, "this$0");
        t.f(p2, "$orderId");
        t.f(p3, "billingResult");
        t.f(p4, "productDetailsList");
        int v0 = p3.b();
        if (v0 != -2) {
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 7) {
                        if (v0 != 8) {
                            int p1 = p3.b();
                            String p2 = p3.a();
                            p0.n0(p1, p2);
                        } else {
                            p0.a0();
                            p0.g0();
                            p$a.b(p0, 0, "User cancel current operator.", p1, 0);
                            boolean v0 = ((Collection) p4).isEmpty();
                            if (v0 != 0) {
                                int p1 = 0.b();
                                p0.n0(p1, "SkuDetails list is null or empty.");
                            } else {
                                Object p3 = p4.get(0);
                                t.e(p3, "productDetailsList[0]");
                                p1.K(((m) p3), "SkuDetails list is null or empty.", p0);
                                p0.c();
                            }
                        }
                    }
                }
            }
        }
    }

    private static final void Z(s4.p p0, com.hule.core.billing.manager.BillingManager p1, String p2, com.android.billingclient.api.h p3, java.util.List p4) {
        t.f(p0, "$launchBillingFlowListener");
        t.f(p1, "this$0");
        t.f(p2, "$orderId");
        t.f(p3, "billingResult");
        int v0 = p3.b();
        if (v0 != -2) {
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 7) {
                        if (v0 != 8) {
                            int p1 = p3.b();
                            String p2 = p3.a();
                            p0.n0(p1, p2);
                        } else {
                            p0.a0();
                            p0.g0();
                            p$a.b(p0, 0, "User cancel current operator.", 1, 0);
                            if (((Collection) p4) != 0) {
                                boolean v0 = ((Collection) p4).isEmpty();
                                if (v0 != 0) {
                                } else {
                                }
                            }
                            if (0 != 0) {
                                int p1 = p3.b();
                                p0.n0(p1, "SkuDetails list is null or empty.");
                            } else {
                                Object p3 = p4.get(0);
                                t.e(p3, "skuDetailsList[0]");
                                p1.L(((SkuDetails) p3), "SkuDetails list is null or empty.", p0);
                                p0.c();
                            }
                        }
                    }
                }
            }
        }
    }

    private final void a0() {
        this.j.removeCallbacksAndMessages(0);
        d v0 = a.a();
        d.d(v0, 0, "Destroying the manager.", 1, 0);
        d v0 = this.H();
        if (v0 == 0) {
        } else {
            int v0 = v0.d();
            if (v0 != 2) { /* -> :cond_17 */ }
        }
        if (0 != 0) {
            d v0 = this.H();
            if (v0 == 0) {
            } else {
                v0.c();
            }
        }
    }

    private final void b0(com.android.billingclient.api.d p0) {
        this.c.b(this, BillingManager.l[0], p0);
    }

    public static void c(com.android.billingclient.api.h p0, com.hule.core.billing.manager.BillingManager p1, java.util.List p2, boolean p3) {
        BillingManager.P(p0, p1, p2, p3);
    }

    private final void c0(s4.o p0) {
        this.e.b(this, BillingManager.l[1], p0);
    }

    public static void d(com.hule.core.billing.manager.BillingManager p0) {
        BillingManager.e0(p0);
    }

    public static void e(com.android.billingclient.api.Purchase p0, com.hule.core.billing.manager.BillingManager p1) {
        BillingManager.E(p0, p1);
    }

    private static final void e0(com.hule.core.billing.manager.BillingManager p0) {
        t.f(p0, "this$0");
        d v0 = p0.H();
        if (v0 == 0) {
        } else {
            BillingManager$c v2 = new BillingManager$c(0);
            v0.l(v2);
        }
        if (v.a == 0) {
            d p0 = a.a();
            d.i(p0, 0, "startServiceConnection --> _billingClient purchasesResult is null.", 1, 0);
        }
    }

    public static void f(com.hule.core.billing.manager.BillingManager p0, androidx.fragment.app.FragmentActivity p1, com.android.billingclient.api.g p2, s4.p p3, String p4, com.android.billingclient.api.SkuDetails p5) {
        BillingManager.M(p0, p1, p2, p3, p4, p5);
    }

    public static void g(com.hule.core.billing.manager.BillingManager p0, com.android.billingclient.api.Purchase p1, com.android.billingclient.api.h p2) {
        BillingManager.C(p0, p1, p2);
    }

    public static void h(com.hule.core.billing.manager.BillingManager p0, String p1, String p2, s4.p p3, String p4) {
        BillingManager.X(p0, p1, p2, p3, p4);
    }

    public static void i(com.android.billingclient.api.Purchase p0, com.hule.core.billing.manager.BillingManager p1) {
        BillingManager.B(p0, p1);
    }

    public static void j(s4.p p0, com.hule.core.billing.manager.BillingManager p1, String p2, com.android.billingclient.api.h p3, java.util.List p4) {
        BillingManager.Z(p0, p1, p2, p3, p4);
    }

    public static void k(com.hule.core.billing.manager.BillingManager p0, com.android.billingclient.api.Purchase p1, com.android.billingclient.api.h p2, String p3) {
        BillingManager.F(p0, p1, p2, p3);
    }

    public static void l(com.hule.core.billing.manager.BillingManager p0, String p1, boolean p2) {
        BillingManager.T(p0, p1, p2);
    }

    public static void m(long p0, com.hule.core.billing.manager.BillingManager p1, boolean p2, com.android.billingclient.api.h p3, java.util.List p4) {
        BillingManager.V(p0, p1, p2, p3, p4, p5);
    }

    public static void n(long p0, com.hule.core.billing.manager.BillingManager p1, boolean p2, com.android.billingclient.api.h p3, java.util.List p4) {
        BillingManager.U(p0, p1, p2, p3, p4, p5);
    }

    public static void o(com.hule.core.billing.manager.BillingManager p0, androidx.fragment.app.FragmentActivity p1, com.android.billingclient.api.g p2, s4.p p3, String p4, com.android.billingclient.api.m p5) {
        BillingManager.N(p0, p1, p2, p3, p4, p5);
    }

    public static void p(s4.p p0, com.hule.core.billing.manager.BillingManager p1, String p2, com.android.billingclient.api.h p3, java.util.List p4) {
        BillingManager.Y(p0, p1, p2, p3, p4);
    }

    public static final boolean q(com.hule.core.billing.manager.BillingManager p0) {
        return p0.i;
    }

    public static final com.hule.core.billing.manager.BillingManager$a r(com.hule.core.billing.manager.BillingManager p0) {
        return p0.j;
    }

    public static final java.lang.ref.WeakReference s(com.hule.core.billing.manager.BillingManager p0) {
        return p0.a;
    }

    public static final boolean t(com.hule.core.billing.manager.BillingManager p0) {
        return p0.h;
    }

    public static final com.android.billingclient.api.d u(com.hule.core.billing.manager.BillingManager p0) {
        d p0 = p0.H();
        return p0;
    }

    public static final s4.o v(com.hule.core.billing.manager.BillingManager p0) {
        o p0 = p0.I();
        return p0;
    }

    public static final void w(com.hule.core.billing.manager.BillingManager p0) {
        p0.R();
    }

    public static final void x(com.hule.core.billing.manager.BillingManager p0) {
        p0.a0();
    }

    public static final void y(com.hule.core.billing.manager.BillingManager p0, boolean p1) {
        p0.h = p1;
    }

    public static final void z(com.hule.core.billing.manager.BillingManager p0, boolean p1) {
        p0.d = p1;
    }

    public final void A(com.android.billingclient.api.Purchase p0) {
        t.f(p0, "purchase");
        d v0 = a.a();
        d.d(v0, 0, "Acknowledge purchase.", 1, 0);
        String v2 = p0.d();
        boolean v0 = this.g.contains(v2);
        if (v0 != 0) {
            d p0 = a.a();
            d.d(p0, 0, "Token was already scheduled to be consumed - skipping...", 1, 0);
            return;
        }
        String v2 = p0.d();
        t.e(v2, "purchase.purchaseToken");
        this.g.add(v2);
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "acknowledgePurchase --> current activity is recycled.", 1, 0);
            return;
        }
        f v1 = new f(p0, this);
        "acknowledgePurchase --> current activity is recycled.".runOnUiThread(v1);
    }

    public final void D(com.android.billingclient.api.Purchase p0) {
        t.f(p0, "purchase");
        d v0 = a.a();
        d.d(v0, 0, "consume Async.", 1, 0);
        String v2 = p0.d();
        boolean v0 = this.g.contains(v2);
        if (v0 != 0) {
            d p0 = a.a();
            d.d(p0, 0, "Token was already scheduled to be consumed - skipping...", 1, 0);
            return;
        }
        String v2 = p0.d();
        t.e(v2, "purchase.purchaseToken");
        this.g.add(v2);
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "consumeAsync --> current activity is recycled.", 1, 0);
            return;
        }
        g v1 = new g(p0, this);
        "consumeAsync --> current activity is recycled.".runOnUiThread(v1);
    }

    public final void S(String p0, boolean p1) {
        t.f(p0, "skuType");
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "queryPurchases --> current activity is recycled.", 1, 0);
            return;
        }
        j v1 = new j(this, p0, "queryPurchases --> current activity is recycled.");
        1.runOnUiThread(v1);
    }

    public final void W(String p0, String p1, String p2, s4.p p3) {
        t.f(p0, "skuType");
        t.f(p1, "productId");
        t.f(p2, "orderId");
        t.f(p3, "launchBillingFlowListener");
        if (this.d == 0) {
            d p0 = a.a();
            d.i(p0, 0, "querySkuDetailsAsyncAndLaunchBillingFlow : Google service is not connected.", 1, 0);
            return;
        }
        d v0 = a.a();
        d.d(v0, 0, "Query skuDetails async and launch billing flow.", 1, 0);
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d p0 = a.a();
            d.i(p0, 0, "querySkuDetailsAsyncAndLaunchBillingFlow --> current activity is recycled.", 1, 0);
            return;
        }
        new l().<init>(this, "querySkuDetailsAsyncAndLaunchBillingFlow --> current activity is recycled.", p0, p3, p2);
        ((FragmentActivity) v0).runOnUiThread(new l());
    }

    public void b(com.android.billingclient.api.h p0, java.util.List p1) {
        t.f(p0, "billingResult");
        this.O(p0, p1, 1);
    }

    public final void d0() {
        Object v0 = this.a.get();
        if (((FragmentActivity) v0) == 0) {
            d v0 = a.a();
            d.i(v0, 0, "startServiceConnection --> current activity is recycled.", 1, 0);
            return;
        }
        h v1 = new h(this);
        v0.runOnUiThread(v1);
    }

    public void onCreate(androidx.lifecycle.t p0) {
        e.a(this, p0);
    }

    public void onDestroy(androidx.lifecycle.t p0) {
        e.b(this, p0);
    }

    public void onPause(androidx.lifecycle.t p0) {
        e.c(this, p0);
    }

    public void onResume(androidx.lifecycle.t p0) {
        e.d(this, p0);
    }

    public void onStart(androidx.lifecycle.t p0) {
        e.e(this, p0);
    }

    public void onStop(androidx.lifecycle.t p0) {
        e.f(this, p0);
    }

    // === Inner / Anonymous Class: BillingManager$a ===
    // Source file: SourceFile
    final class BillingManager$a extends android.os.Handler {
        public static final com.hule.core.billing.manager.BillingManager$a$a b;
        private java.lang.ref.WeakReference a;

        static {
            BillingManager$a$a v0 = new BillingManager$a$a(0);
            BillingManager$a.b = v0;
        }

        public BillingManager$a(com.hule.core.billing.manager.BillingManager p0) {
            t.f(p0, "manager");
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public final void a() {
            this.sendEmptyMessageDelayed(1, 3000, v2);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            this.handleMessage(p0);
            if (p0.what == 1) {
                if (this.a == 0) {
                } else {
                    Object p0 = this.a.get();
                    if (((BillingManager) p0) == 0) {
                    } else {
                        ((BillingManager) p0).d0();
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: BillingManager$a$a ===
    // Source file: SourceFile
    public final class BillingManager$a$a {
        private BillingManager$a$a() {
            super();
        }

        public BillingManager$a$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: BillingManager$b ===
    // Source file: SourceFile
    public final class BillingManager$b {
        private BillingManager$b() {
            super();
        }

        public BillingManager$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: BillingManager$c ===
    // Source file: SourceFile
    public final class BillingManager$c implements com.android.billingclient.api.f {
        final com.hule.core.billing.manager.BillingManager a;

        BillingManager$c(com.hule.core.billing.manager.BillingManager p0) {
            this.a = p0;
            super();
        }

        public void a(com.android.billingclient.api.h p0) {
            t.f(p0, "billingResult");
            int v0 = p0.b();
            d v1 = a.a();
            Integer v3 = Integer.valueOf(v0);
            String v2 = t.o("Setup finished. Response code: ", v3);
            d.d(v1, 0, v2, 1, 0);
            if (v0 == 0) {
                BillingManager.z(this.a, 1);
                boolean v0 = BillingManager.q(this.a);
                if (v0 != 0) {
                    d v1 = BillingManager.u(this.a);
                    if (v1 == 0) {
                    } else {
                        h v1 = v1.e("fff");
                        if (v1 == 0) {
                        } else {
                            int v1 = v1.b();
                            if (v1 == 0) {
                            }
                        }
                    }
                    BillingManager.y(this.a, 1);
                    d v0 = a.a();
                    boolean v1 = BillingManager.t(this.a);
                    Boolean v1 = Boolean.valueOf(v1);
                    String v1 = t.o("isFeatureSupported PRODUCT_DETAILS: ", v1);
                    d.d(v0, 0, v1, 1, 0);
                }
                BillingManager.w(this.a);
            }
            o v0 = BillingManager.v(this.a);
            if (v0 == 0) {
            } else {
                v0.i0(p0);
            }
        }

        public void b() {
            d v0 = a.a();
            d.d(v0, 0, "Setup service disconnected.", 1, 0);
            BillingManager.z(this.a, 0);
            d v0 = a.a();
            d.d(v0, 0, "reconnect google pay service.", 1, 0);
            BillingManager$a v0 = BillingManager.r(this.a);
            v0.a();
        }

    }

    // === Inner / Anonymous Class: BillingManager$defaultLifecycleObserver$1 ===
    // Source file: SourceFile
    public final class BillingManager$defaultLifecycleObserver$1 implements androidx.lifecycle.f {
        final com.hule.core.billing.manager.BillingManager a;

        BillingManager$defaultLifecycleObserver$1(com.hule.core.billing.manager.BillingManager p0) {
            this.a = p0;
            super();
        }

        public void onCreate(androidx.lifecycle.t p0) {
            e.a(this, p0);
        }

        public void onDestroy(androidx.lifecycle.t p0) {
            t.f(p0, "owner");
            BillingManager.x(this.a);
        }

        public void onPause(androidx.lifecycle.t p0) {
            t.f(p0, "owner");
            WeakReference p0 = BillingManager.s(this.a);
            Object p0 = p0.get();
            if (((FragmentActivity) p0) == 0) {
            } else {
                boolean p0 = 0.isDestroyed();
                if (p0 != 1) { /* -> :cond_15 */ }
            }
            if (1 == 0) {
                WeakReference p0 = BillingManager.s(this.a);
                Object p0 = p0.get();
                if (((FragmentActivity) p0) == 0) {
                } else {
                    boolean p0 = ((FragmentActivity) p0).isFinishing();
                    if (p0 == 1) {
                    }
                }
                if (1 != 0) {
                    BillingManager.x(this.a);
                }
            }
        }

        public void onResume(androidx.lifecycle.t p0) {
            e.d(this, p0);
        }

        public void onStart(androidx.lifecycle.t p0) {
            e.e(this, p0);
        }

        public void onStop(androidx.lifecycle.t p0) {
            e.f(this, p0);
        }

    }
}
