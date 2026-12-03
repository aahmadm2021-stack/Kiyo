package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.home.widget.CountdownTimerSupportHelper;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.ext.RxUtilsKt;
import com.tongdaxing.erban.libcommon.net.rxnet.client.RxNetHelper;
import com.tongdaxing.xchat_core.api.ServerApi;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import mb.a;
import wa.s;

// Source file: SourceFile
// Generic Signature: <T:Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/rank/RankItemInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;>Lcom/kiyo/mobile/ui/home/fragment/rank/base/BaseLazyFragment;Lua/b;
public abstract class LazyGameItemFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment implements ua.b {
    public com.kiyo.mobile.ui.home.fragment.rank.base.c c;
    private final kotlin.f d;
    protected com.chad.library.adapter.base.BaseQuickAdapter e;
    private final mb.a f;

    public LazyGameItemFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LazyGameItemFragment$_compositeDisposable$2.INSTANCE);
        this.d = v0;
        LazyGameItemFragment$_onRefreshListener$1 v0 = new LazyGameItemFragment$_onRefreshListener$1(this);
        this.f = v0;
    }

    public static void Y3(com.chad.library.adapter.base.BaseQuickAdapter p0, com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
        LazyGameItemFragment.k4(p0, p1, p2, p3, p4);
    }

    public static void Z3(mb.a p0) {
        LazyGameItemFragment.l4(p0);
    }

    public static final void a4(com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment p0) {
        p0.g4();
    }

    public static void f4(com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment p0, com.tongdaxing.xchat_core.bean.rank.RankInfo p1, int p2, Object p3) {
        if (p3 == 0) {
            if ((p2 & 1) != 0) {
            }
            p0.e4(0);
            return;
        }
        UnsupportedOperationException p0 = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doProcessRealResponse");
        throw p0;
    }

    private final void g4() {
        SwipeRefreshLayout v0 = this.d4();
        v0.setRefreshing(1);
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        IBaseCore v3 = CoreManager.getCore(IAuthCore.class);
        long v3 = ((IAuthCore) v3).getCurrentUid();
        String v3 = String.valueOf(v3, v4);
        v0.put("uid", v3);
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        String v2 = ((IAuthCore) v2).getTicket();
        v0.put("ticket", v2);
        c v2 = this.j4();
        int v2 = v2.b();
        String v2 = String.valueOf(v2);
        v0.put("type", v2);
        c v2 = this.j4();
        int v2 = v2.a();
        String v2 = String.valueOf(v2);
        v0.put("datetype", v2);
        v0.put("rankRegion", "-1");
        RxNetHelper v2 = RxNetHelper.Companion.get();
        Object v2 = v2.create(ServerApi.class);
        t.c(v0);
        s v0 = ((ServerApi) v2).requestRankList(v0);
        s v4 = RxUtilsKt.m(v0, 0, 1, 0);
        LazyGameItemFragment$doRequestData$1 v5 = new LazyGameItemFragment$doRequestData$1(this);
        LazyGameItemFragment$doRequestData$2 v6 = new LazyGameItemFragment$doRequestData$2(this);
        b v0 = RxUtilsKt.h(v4, v5, v6, 0, 0, 12, 0);
        a v1 = this.i4();
        RxUtilsKt.e(v0, v1);
    }

    private static final void k4(com.chad.library.adapter.base.BaseQuickAdapter p0, com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4) {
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
                Context p1 = p1.requireContext();
                t.e(p1, "requireContext(...)");
                long p3 = ((RankItemInfo) p0).getUid();
                UserInfoActivity.l.a(p1, p3, p4);
            }
        }
    }

    private static final void l4(mb.a p0) {
        t.f(p0, "$tmp0");
        p0.invoke();
    }

    public void L2(long p0) {
        return;
    }

    public void U3() {
        return;
    }

    public void X3() {
        CountdownTimerSupportHelper.a.b(this);
        BaseQuickAdapter v0 = this.b4();
        v0.setHasStableIds(1);
        a v2 = new a(v0, this);
        v0.setOnItemClickListener(v2);
        this.m4(v0);
        RecyclerView v0 = this.c4();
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
        BaseQuickAdapter v1 = this.h4();
        v0.setAdapter(v1);
        SwipeRefreshLayout v0 = this.d4();
        int[] v1 = new int[]{R.color.black};
        v0.setColorSchemeResources(v1);
        b v2 = new b(this.f);
        v0.setOnRefreshListener(v2);
        this.g4();
    }

    public abstract com.chad.library.adapter.base.BaseQuickAdapter b4();

    public abstract androidx.recyclerview.widget.RecyclerView c4();

    public abstract androidx.swiperefreshlayout.widget.SwipeRefreshLayout d4();

    public void e4(com.tongdaxing.xchat_core.bean.rank.RankInfo p0) {
        SwipeRefreshLayout p0 = this.d4();
        p0.setRefreshing(0);
    }

    protected final com.chad.library.adapter.base.BaseQuickAdapter h4() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("_adapter");
        return 0;
    }

    protected final io.reactivex.disposables.a i4() {
        Object v0 = this.d.getValue();
        return ((a) v0);
    }

    public final com.kiyo.mobile.ui.home.fragment.rank.base.c j4() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_listUIModel");
        return 0;
    }

    protected final void m4(com.chad.library.adapter.base.BaseQuickAdapter p0) {
        t.f(p0, "<set-?>");
        this.e = p0;
    }

    public final void n4(com.kiyo.mobile.ui.home.fragment.rank.base.c p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    public void onCancel() {
        return;
    }

    public void onDestroyView() {
        SwipeRefreshLayout v0 = this.d4();
        v0.setOnRefreshListener(0);
        v0.clearAnimation();
        if (this.e != 0) {
            BaseQuickAdapter v0 = this.h4();
            v0.setOnItemClickListener(0);
        }
        RecyclerView v0 = this.c4();
        v0.setAdapter(0);
        v0.setLayoutManager(0);
        CountdownTimerSupportHelper.a.e(this);
        a v0 = this.i4();
        boolean v2 = v0.isDisposed();
        if (v2 == 0) {
        }
        if (v0 != 0) {
            v0.d();
        }
        this.onDestroyView();
    }

    public void u() {
        return;
    }

}