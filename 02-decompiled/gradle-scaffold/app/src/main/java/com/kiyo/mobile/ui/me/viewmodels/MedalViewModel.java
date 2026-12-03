package com.kiyo.mobile.ui.me.viewmodels;

import android.util.SparseArray;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.z;
import com.blankj.utilcode.util.b0;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.bean.user.MedalPit;
import com.tongdaxing.xchat_core.mvi.base.BaseViewModel;
import com.tongdaxing.xchat_core.state.UiState;
import hb.a;
import j8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.v;
import l7.b;

// Source file: SourceFile
public final class MedalViewModel extends com.tongdaxing.xchat_core.mvi.base.BaseViewModel {
    private l7.b a;
    public com.tongdaxing.xchat_core.state.UiState b;
    private final j8.b c;
    private final androidx.lifecycle.LiveData d;
    private final androidx.lifecycle.z e;
    private final androidx.lifecycle.LiveData f;
    private final androidx.lifecycle.z g;
    private final androidx.lifecycle.LiveData h;
    private final android.util.SparseArray i;
    private final androidx.lifecycle.z j;
    private final androidx.lifecycle.LiveData k;
    private int l;

    public MedalViewModel(l7.b p0) {
        t.f(p0, "_medalRepository");
        super();
        this.a = p0;
        b p0 = new b();
        this.c = p0;
        this.d = p0;
        z p0 = new z();
        this.e = p0;
        this.f = p0;
        z v0 = new z();
        this.g = v0;
        this.h = v0;
        SparseArray v1 = new SparseArray();
        this.i = v1;
        z v1 = new z();
        this.j = v1;
        this.k = v1;
        this.l = 2;
        v1.n(Boolean.FALSE);
        ArrayList v1 = new ArrayList();
        p0.n(v1);
        MedalPit v3 = new MedalPit(0, 1, "medalOne", 0);
        new MedalPit[][10][0] = v3;
        MedalPit v3 = new MedalPit(0, 2, "medalTwo", 0);
        new MedalPit[][10][1] = v3;
        MedalPit v3 = new MedalPit(1, 3, "medalThree", 0);
        new MedalPit[][10][2] = v3;
        MedalPit v2 = new MedalPit(1, 4, "four", 0);
        new MedalPit[][10][3] = v2;
        MedalPit v2 = new MedalPit(1, 5, "five", 0);
        new MedalPit[][10][4] = v2;
        MedalPit v2 = new MedalPit(1, 6, "six", R.mipmap.ic_medal_pid_vip10);
        new MedalPit[][10][5] = v2;
        MedalPit v2 = new MedalPit(1, 7, "seven", R.mipmap.ic_medal_pid_vip20);
        new MedalPit[][10][6] = v2;
        MedalPit v2 = new MedalPit(1, 8, "eight", R.mipmap.ic_medal_pid_vip30);
        new MedalPit[][10][7] = v2;
        MedalPit v2 = new MedalPit(1, 9, "nine", R.mipmap.ic_medal_pid_vip40);
        new MedalPit[][10][8] = v2;
        MedalPit v2 = new MedalPit(1, 10, "ten", R.mipmap.ic_medal_pid_vip50);
        new MedalPit[][10][9] = v2;
        ArrayList v1 = s.f(new MedalPit[][10]);
        v0.n(v1);
        int p0 = s.t(v1, 10);
        ArrayList v0 = new ArrayList(p0);
        Iterator p0 = v1.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            int v3 = ((MedalPit) v1).getPit();
            this.i.put(v3, ((MedalPit) v1));
            v0.add(v.a);
            // loop back -> :goto_d1
        }
        this.l();
    }

    public static final androidx.lifecycle.z b(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
        return p0.j;
    }

    public static final androidx.lifecycle.z c(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
        return p0.g;
    }

    public static final j8.b d(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
        return p0.c;
    }

    public static final androidx.lifecycle.z e(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
        return p0.e;
    }

    public static final void f(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
        p0.o();
    }

    public static final void g(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0, int p1) {
        p0.l = p1;
    }

    private final void l() {
        long v1 = this.getCurrentUserId();
        MedalViewModel$getWearMedalList$1 v3 = new MedalViewModel$getWearMedalList$1(this);
        this.a.t(0, v1, v2, v3);
    }

    private final void o() {
        Object v1 = this.e.f();
        this.e.n(v1);
    }

    private final void q() {
        UiState v1 = this.k();
        UiState v1 = v1.showLoading();
        this.c.n(v1);
        HashMap v0 = new HashMap();
        Object v1 = this.e.f();
        if (((List) v1) != 0) {
            int v3 = s.t(((Iterable) ((List) v1)), 10);
            ArrayList v2 = new ArrayList(v3);
            Iterator v1 = ((Iterable) ((List) v1)).iterator();
            boolean v4 = v1.hasNext();
            if (v4 != 0) {
                Object v4 = v1.next();
                if (0 < 0) {
                    s.s();
                }
                Object v6 = this.g.f();
                t.c(v6);
                Object v3 = ((List) v6).get(0);
                String v3 = ((MedalPit) v3).getPitName();
                int v4 = ((MedalInfo) v4).getId();
                Integer v4 = Integer.valueOf(v4);
                v0.put(v3, v4);
                v2.add(v.a);
                // loop back -> :goto_2e
            }
        }
        MedalViewModel$saveWearMedals$2 v2 = new MedalViewModel$saveWearMedals$2(this);
        this.a.E(v0, v2);
    }

    public final androidx.lifecycle.LiveData h() {
        return this.h;
    }

    public final android.util.SparseArray i() {
        return this.i;
    }

    public final androidx.lifecycle.LiveData j() {
        return this.d;
    }

    public final com.tongdaxing.xchat_core.state.UiState k() {
        if (this.b != 0) {
            return this.b;
        }
        t.x("uiStateValue");
        return 0;
    }

    public final androidx.lifecycle.LiveData m() {
        return this.f;
    }

    public final androidx.lifecycle.LiveData n() {
        return this.k;
    }

    public final void p(com.tongdaxing.xchat_core.bean.user.MedalInfo p0) {
        if (p0 == 0) {
            return;
        }
        boolean v0 = p0.isHave();
        if (v0 == 0) {
            UiState v0 = this.k();
            UiState v0 = v0.toast(R.string.wear_medal_have_error);
            this.c.n(v0);
            return;
        }
        Object v0 = this.e.f();
        if (((List) v0) != 0) {
            Iterator v0 = ((Iterable) ((List) v0)).iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                int v4 = ((MedalInfo) v1).getId();
                int v5 = this.c.getId();
                if (v4 == v5) {
                } else {
                }
                if (0 == 0) { /* -> :cond_2a */ }
            } else {
            }
            if (((MedalInfo) 0) != 0) {
                Object p0 = this.e.f();
                if (((List) p0) != 0) {
                    ((List) p0).remove(((MedalInfo) 0));
                }
                this.o();
                return;
            }
            Object v0 = this.e.f();
            if (((List) v0) != 0) {
                int v0 = ((List) v0).size();
                if (v0 == this.l) {
                } else {
                }
                if (0 != 0) {
                    UiState v0 = this.k();
                    UiState v0 = v0.toast(R.string.wear_medal_error);
                    this.c.n(v0);
                    return;
                }
                Object v0 = this.e.f();
                if (((List) v0) != 0) {
                    ((List) v0).add(this.c);
                }
                this.o();
            }
        }
    }

    public final void r() {
        Object v0 = this.j.f();
        boolean v0 = t.a(v0, Boolean.TRUE);
        if (v0 != 0) {
            this.q();
            return;
        }
        this.j.n(Boolean.TRUE);
    }

    // === Inner / Anonymous Class: MedalViewModel$getWearMedalList$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;>;
    public final class MedalViewModel$getWearMedalList$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.viewmodels.MedalViewModel a;

        MedalViewModel$getWearMedalList$1(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            b p0 = MedalViewModel.d(this.a);
            UiState v0 = this.a.k();
            UiState p1 = v0.toast(p1);
            p0.n(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            t.f(p0, "message");
            if (p1 == 0) {
                return;
            }
            z p0 = MedalViewModel.e(this.a);
            Object p0 = p0.f();
            if (((List) p0) != 0) {
                ((List) p0).clear();
            }
            int v1 = s.t(((Iterable) p1), 10);
            ArrayList v0 = new ArrayList(v1);
            Iterator p1 = ((Iterable) p1).iterator();
            boolean v1 = p1.hasNext();
            if (v1 != 0) {
                Object v1 = p1.next();
                String v4 = ((MedalInfo) v1).getUrl();
                if (v4 != 0) {
                    int v4 = v4.length();
                    if (v4 == 0) {
                    } else {
                    }
                }
                if (0 == 0) {
                    z v3 = MedalViewModel.e(this.a);
                    Object v3 = v3.f();
                    if (((List) v3) != 0) {
                        ((List) v3).add(((MedalInfo) v1));
                    }
                }
                SparseArray v3 = this.a.i();
                int v1 = ((MedalInfo) v1).getPit();
                Object v1 = v3.get(v1);
                ((MedalPit) v1).setLock(0);
                v0.add(v.a);
                // loop back -> :goto_2c
            }
            MedalViewModel.f(this.a);
            z p0 = MedalViewModel.c(this.a);
            Object p0 = p0.f();
            if (((List) p0) != 0) {
                int p1 = ((List) p0).size();
                if (p1 > v3) {
                    MedalViewModel$getWearMedalList$1$a p1 = new MedalViewModel$getWearMedalList$1$a();
                    s.v(((List) p0), p1);
                }
            }
            z p0 = MedalViewModel.c(this.a);
            Object p0 = p0.f();
            if (((List) p0) != 0) {
                int p1 = ((List) p0).size();
                if (p1 > v3) {
                    MedalViewModel$getWearMedalList$1$b p1 = new MedalViewModel$getWearMedalList$1$b();
                    s.v(((List) p0), p1);
                }
            }
            z p1 = MedalViewModel.c(this.a);
            Object p1 = p1.f();
            if (((List) p1) != 0) {
                if ((((Iterable) ((List) p1)) instanceof Collection) != 0) {
                    boolean v0 = ((Collection) ((Iterable) ((List) p1))).isEmpty();
                    if (v0 != 0) {
                    } else {
                        Iterator p1 = ((Iterable) ((List) p1)).iterator();
                        boolean v0 = p1.hasNext();
                        if (v0 != 0) {
                            Object v0 = p1.next();
                            boolean v0 = ((MedalPit) v0).getLock();
                            if ((v0 ^ v3) == 0) { /* -> :cond_cf */ }
                            if ((0 + 1) >= 0) { /* -> :cond_cf */ }
                            s.r();
                            // loop back -> :goto_cf
                        }
                    }
                    MedalViewModel.g(this.a, 2);
                    z p0 = MedalViewModel.c(this.a);
                    z p1 = MedalViewModel.c(this.a);
                    Object p1 = p1.f();
                    p0.n(p1);
                }
            }
        }

    }

    // === Inner / Anonymous Class: MedalViewModel$getWearMedalList$1$a ===
    // Source file: SourceFile
    public final class MedalViewModel$getWearMedalList$1$a implements java.util.Comparator {
        public MedalViewModel$getWearMedalList$1$a() {
            super();
        }

        public final int compare(Object p0, Object p1) {
            int p0 = ((MedalPit) p0).getPit();
            Integer p0 = Integer.valueOf(p0);
            int p1 = ((MedalPit) p1).getPit();
            Integer p1 = Integer.valueOf(p1);
            int p0 = a.a(p0, p1);
            return p0;
        }

    }

    // === Inner / Anonymous Class: MedalViewModel$getWearMedalList$1$b ===
    // Source file: SourceFile
    public final class MedalViewModel$getWearMedalList$1$b implements java.util.Comparator {
        public MedalViewModel$getWearMedalList$1$b() {
            super();
        }

        public final int compare(Object p0, Object p1) {
            boolean p0 = ((MedalPit) p0).getLock();
            Boolean p0 = Boolean.valueOf(p0);
            boolean p1 = ((MedalPit) p1).getLock();
            Boolean p1 = Boolean.valueOf(p1);
            int p0 = a.a(p0, p1);
            return p0;
        }

    }

    // === Inner / Anonymous Class: MedalViewModel$saveWearMedals$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/util/List<+Lcom/tongdaxing/xchat_core/bean/user/MedalInfo;>;>;
    public final class MedalViewModel$saveWearMedals$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.viewmodels.MedalViewModel a;

        MedalViewModel$saveWearMedals$2(com.kiyo.mobile.ui.me.viewmodels.MedalViewModel p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            b p0 = MedalViewModel.d(this.a);
            UiState v0 = this.a.k();
            UiState p1 = v0.dismissLoading(p1);
            p0.n(p1);
        }

        public void onSuccess(String p0, Object p1) {
            this.onSuccess(p0, ((List) p1));
        }

        public void onSuccess(String p0, java.util.List p1) {
            t.f(p0, "message");
            b p0 = MedalViewModel.d(this.a);
            UiState p1 = this.a.k();
            String v0 = b0.b(R.string.save_success);
            t.e(v0, "getString(...)");
            UiState p1 = p1.dismissLoading(v0);
            p0.n(p1);
            z p0 = MedalViewModel.b(this.a);
            p0.n(Boolean.FALSE);
        }

    }
}
