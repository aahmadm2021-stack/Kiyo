package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.home.activity.RankListActivity;
import com.kiyo.mobile.ui.home.widget.CountdownTimerSupportHelper;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import mb.a;
import wa.s;

// Source file: SourceFile
// Generic Signature: <T:Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;>Lcom/kiyo/mobile/ui/home/fragment/rank/base/BaseLazyFragment;Lua/b;
public abstract class LazyRankItemFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment implements ua.b {
    public com.kiyo.mobile.ui.home.fragment.rank.base.f c;
    private final kotlin.f d;
    private com.tongdaxing.xchat_core.bean.rank.RankRegionInfo e;
    private boolean f;
    protected com.chad.library.adapter.base.BaseQuickAdapter g;
    private final mb.a h;

    public LazyRankItemFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LazyRankItemFragment$_compositeDisposable$2.INSTANCE);
        this.d = v0;
        LazyRankItemFragment$_onRefreshListener$1 v0 = new LazyRankItemFragment$_onRefreshListener$1(this);
        this.h = v0;
    }

    public static void Y3(com.chad.library.adapter.base.BaseQuickAdapter p0, com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        LazyRankItemFragment.n4(p0, p1, p2, p3, p4);
    }

    public static void Z3(mb.a p0) {
        LazyRankItemFragment.o4(p0);
    }

    public static final void a4(com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p0, com.tongdaxing.xchat_core.bean.rank.RankInfo p1) {
        p0.h4(p1);
    }

    public static final void b4(com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p0) {
        p0.j4();
    }

    private final void h4(com.tongdaxing.xchat_core.bean.rank.RankInfo p0) {
        SwipeRefreshLayout v0 = this.e4();
        v0.setRefreshing(0);
        if (p0 == 0) {
            this.g4(0, 0, v5, 0, v7);
            this.f4(0);
        } else {
            List v9 = p0.getRankVoList();
            if (((Collection) v9) != 0) {
                boolean v2 = ((Collection) v9).isEmpty();
                if (v2 != 0) {
                }
                if (1 != 0) {
                    long v4 = p0.getCountdown();
                    long v6 = p0.getNow();
                    this.g4(0, v4, v5, v6, v7);
                    this.f4(0);
                } else {
                    int v1 = v9.size();
                    if (v1 > 3) {
                        t.c(v9);
                        List v4 = s.g0(((Iterable) v9), 3);
                        int v0 = v9.size();
                        List v0 = s.h0(v9, (v0 - 3));
                        long v5 = p0.getCountdown();
                        long v7 = p0.getNow();
                        this.g4(v4, v5, v6, v7, v8);
                        this.f4(v0);
                    } else {
                        long v10 = p0.getCountdown();
                        long v12 = p0.getNow();
                        this.g4(v9, v10, v11, v12, v13);
                        this.f4(v0);
                    }
                }
            }
        }
    }

    static void i4(com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p0, com.tongdaxing.xchat_core.bean.rank.RankInfo p1, int p2, Object p3) {
        if (p3 == 0) {
            if ((p2 & 1) != 0) {
            }
            p0.h4(0);
            return;
        }
        UnsupportedOperationException p0 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doProcessRealResponse");
        throw p0;
    }

    private final void j4() {
        SwipeRefreshLayout v0 = this.e4();
        v0.setRefreshing(1);
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        IBaseCore v3 = CoreManager.getCore(IAuthCore.class);
        long v3 = ((IAuthCore) v3).getCurrentUid();
        String v3 = String.valueOf(v3, v4);
        v0.put("uid", v3);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        String v2 = ((IAuthCore) v2).getTicket();
        v0.put("ticket", v2);
        f v2 = this.m4();
        int v2 = v2.b();
        String v2 = String.valueOf(v2);
        v0.put("type", v2);
        f v2 = this.m4();
        int v2 = v2.a();
        String v2 = String.valueOf(v2);
        v0.put("datetype", v2);
        if (this.e != 0) {
            int v2 = this.e.getRankRegion();
        } else {
        }
        String v2 = String.valueOf(-1);
        v0.put("rankRegion", v2);
        RxNetHelper v2 = RxNetHelper.Companion.get();
        Object v2 = v2.create(ServerApi.class);
        t.c(v0);
        s v0 = ((ServerApi) v2).requestRankList(v0);
        s v4 = RxUtilsKt.m(v0, 0, 1, 0);
        LazyRankItemFragment$doRequestData$1 v5 = new LazyRankItemFragment$doRequestData$1(this);
        LazyRankItemFragment$doRequestData$2 v6 = new LazyRankItemFragment$doRequestData$2(this);
        b v0 = RxUtilsKt.h(v4, v5, v6, 0, 0, 12, 0);
        a v1 = this.l4();
        RxUtilsKt.e(v0, v1);
    }

    private static final void n4(com.chad.library.adapter.base.BaseQuickAdapter p0, com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        t.f(p0, "$this_apply");
        t.f(p1, "this$0");
        List p2 = p0.getData();
        boolean p2 = p2.isEmpty();
        if (p2 != 0) {
            return;
        }
        if (p4 >= 0) {
            List p2 = p0.getData();
            int p2 = p2.size();
            if (p4 >= p2) {
            } else {
                List p0 = p0.getData();
                Object p0 = p0.get(p4);
                if (((RankItemInfo) p0) == 0) {
                    return;
                }
                boolean p2 = ((RankItemInfo) p0).isRoomOpenFlag();
                if (p2 != 0) {
                    Context v0 = p1.requireContext();
                    t.e(v0, "requireContext(...)");
                    long v1 = ((RankItemInfo) p0).getUid();
                    int v3 = ((RankItemInfo) p0).getLivingRoomType();
                    String v4 = ((RankItemInfo) p0).getAvatar();
                    p.n(v0, v1, v2, v3, v4, 0, 0, 48, 0);
                } else {
                    Context p1 = p1.requireContext();
                    t.e(p1, "requireContext(...)");
                    long p3 = ((RankItemInfo) p0).getUid();
                    UserInfoActivity.l.a(p1, p3, p4);
                }
            }
        }
    }

    private static final void o4(mb.a p0) {
        t.f(p0, "$tmp0");
        p0.invoke();
    }

    public void L2(long p0) {
        return;
    }

    public void U3() {
        if (this.f != 0) {
            this.f = 0;
            this.j4();
        }
    }

    public void X3() {
        CountdownTimerSupportHelper.a.b(this);
        BaseQuickAdapter v0 = this.c4();
        v0.setHasStableIds(1);
        d v2 = new d(v0, this);
        v0.setOnItemClickListener(v2);
        this.r4(v0);
        RecyclerView v0 = this.d4();
        v0.setHasFixedSize(1);
        RecyclerView$ItemAnimator v2 = v0.getItemAnimator();
        if ((v2 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        Context v5 = this.requireContext();
        t.e(v5, "requireContext(...)");
        new NoBugLinearLayoutManager().<init>(v5, 0, 0, 6, 0);
        new NoBugLinearLayoutManager().setRecycleChildrenOnDetach(1);
        v0.setLayoutManager(new NoBugLinearLayoutManager());
        BaseQuickAdapter v1 = this.k4();
        v0.setAdapter(v1);
        SwipeRefreshLayout v0 = this.e4();
        int[] v1 = new int[]{R.color.black};
        v0.setColorSchemeResources(v1);
        e v2 = new e(this.h);
        v0.setOnRefreshListener(v2);
        this.f = 0;
        this.j4();
    }

    public abstract com.chad.library.adapter.base.BaseQuickAdapter c4();

    public abstract androidx.recyclerview.widget.RecyclerView d4();

    public abstract androidx.swiperefreshlayout.widget.SwipeRefreshLayout e4();

    public abstract void f4(java.util.List p0);

    public abstract void g4(java.util.List p0, long p1, long p2);

    protected final com.chad.library.adapter.base.BaseQuickAdapter k4() {
        if (this.g != 0) {
            return this.g;
        }
        t.x("_adapter");
        return 0;
    }

    protected final io.reactivex.disposables.a l4() {
        Object v0 = this.d.getValue();
        return ((a) v0);
    }

    public final com.kiyo.mobile.ui.home.fragment.rank.base.f m4() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_listUIModel");
        return 0;
    }

    public void onCancel() {
        return;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle v0 = this.getArguments();
        if (v0 != 0) {
            int v0 = v0.getInt("BUNDLE_RANK_TYPE");
        } else {
        }
        Bundle v1 = this.getArguments();
        if (v1 != 0) {
            int v1 = v1.getInt("BUNDLE_DAY_TYPE");
        } else {
        }
        f p0 = f.c.a(4, 7);
        this.s4(p0);
        FragmentActivity p0 = this.getActivity();
        if ((p0 instanceof RankListActivity) != 0) {
            FragmentActivity p0 = this.getActivity();
            t.d(p0, "null cannot be cast to non-null type com.kiyo.mobile.ui.home.activity.RankListActivity");
            RankRegionInfo p0 = ((RankListActivity) p0).O1();
            this.e = p0;
        }
    }

    public void onDestroyView() {
        SwipeRefreshLayout v0 = this.e4();
        v0.setOnRefreshListener(0);
        v0.clearAnimation();
        if (this.g != 0) {
            BaseQuickAdapter v0 = this.k4();
            v0.setOnItemClickListener(0);
        }
        RecyclerView v0 = this.d4();
        v0.setAdapter(0);
        v0.setLayoutManager(0);
        CountdownTimerSupportHelper.a.e(this);
        a v0 = this.l4();
        boolean v2 = v0.isDisposed();
        if (v2 == 0) {
        }
        if (v0 != 0) {
            v0.d();
        }
        this.onDestroyView();
    }

    public final void p4(com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p0, int p1, int p2) {
        t.f(p0, "regionInfo");
        this.e = p0;
        f p0 = this.m4();
        int p0 = p0.b();
        if (p0 == p1) {
            f p0 = this.m4();
            int p0 = p0.a();
            if (p0 == p2) {
                this.j4();
            } else {
                this.f = 1;
            }
        }
    }

    protected final void q4(boolean p0) {
        this.f = p0;
    }

    protected final void r4(com.chad.library.adapter.base.BaseQuickAdapter p0) {
        t.f(p0, "<set-?>");
        this.g = p0;
    }

    public final void s4(com.kiyo.mobile.ui.home.fragment.rank.base.f p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    public void u() {
        return;
    }

}