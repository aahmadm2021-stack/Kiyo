package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.room.layoutmanager.NoBugLinearLayoutManager;
import com.kiyo.mobile.ui.home.dialog.RankSecretRuleDialog;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import kotlin.jvm.internal.r;
import kotlin.q;
import va.d;
import za.b;
import za.c;

public abstract class LazyGameItemFragment<T extends BaseQuickAdapter<RankItemInfo, BaseViewHolder>> extends BaseLazyFragment implements c {
    public d c;
    protected BaseQuickAdapter d;
    private final vh.a e = new vh.a() { // from class: va.a
        public final Object invoke() {
            return LazyGameItemFragment.P5(this.a);
        }
    };

    public static final q P5(LazyGameItemFragment lazyGameItemFragment) {
        lazyGameItemFragment.V5();
        return q.a;
    }

    public static /* synthetic */ void U5(LazyGameItemFragment lazyGameItemFragment, RankInfo rankInfo, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doProcessRealResponse");
        }
        if ((i & 1) != 0) {
            rankInfo = null;
        }
        lazyGameItemFragment.T5(rankInfo);
    }

    private final void V5() {
        if (this.c != null) {
            S5().setRefreshing(true);
            ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
            defaultParam.put("uid", String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()));
            defaultParam.put("ticket", CoreManager.getCore(IAuthCore.class).getTicket());
            defaultParam.put("type", String.valueOf(X5().b()));
            defaultParam.put("datetype", String.valueOf(X5().a()));
            defaultParam.put("rankRegion", "-1");
            OkHttpManager.getInstance().getRequest(UriProvider.getRankList(), defaultParam, new HttpRequestCallBack<RankInfo>() { // from class: com.kiyo.mobile.ui.home.fragment.rank.base.LazyGameItemFragment$doRequestData$1
                public void onSuccess(String str, RankInfo rankInfo) {
                    this.a.T5(rankInfo);
                }

                public void onFailure(int i, String str) throws UnsupportedOperationException {
                    LazyGameItemFragment.U5(this.a, null, 1, null);
                }
            });
        }
    }

    public static final void Y5(BaseQuickAdapter baseQuickAdapter, LazyGameItemFragment lazyGameItemFragment, BaseQuickAdapter baseQuickAdapter2, View view, int i) {
        RankItemInfo rankItemInfo;
        if (!baseQuickAdapter.getData().isEmpty() && i >= 0 && i < baseQuickAdapter.getData().size() && (rankItemInfo = (RankItemInfo) baseQuickAdapter.getData().get(i)) != null) {
            if (rankItemInfo.isHideNo()) {
                lazyGameItemFragment.showDialogFragment(RankSecretRuleDialog.c.a());
            } else {
                h.c(lazyGameItemFragment.requireContext(), rankItemInfo.getUid());
            }
        }
    }

    public static final void Z5(vh.a aVar) {
        aVar.invoke();
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void I5() {
    }

    @Override // za.c
    public void K4(long j) {
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void L5() {
        b.a.e(this);
        final BaseQuickAdapter baseQuickAdapterQ5 = Q5();
        baseQuickAdapterQ5.setHasStableIds(true);
        baseQuickAdapterQ5.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: va.b
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LazyGameItemFragment.Y5(baseQuickAdapterQ5, this, baseQuickAdapter, view, i);
            }
        });
        a6(baseQuickAdapterQ5);
        RecyclerView recyclerViewR5 = R5();
        recyclerViewR5.setHasFixedSize(true);
        DefaultItemAnimator itemAnimator = recyclerViewR5.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        NoBugLinearLayoutManager noBugLinearLayoutManager = new NoBugLinearLayoutManager(contextRequireContext, 0, false, 6, null);
        noBugLinearLayoutManager.setRecycleChildrenOnDetach(true);
        recyclerViewR5.setLayoutManager(noBugLinearLayoutManager);
        recyclerViewR5.setAdapter(W5());
        SwipeRefreshLayout swipeRefreshLayoutS5 = S5();
        swipeRefreshLayoutS5.setColorSchemeResources(new int[]{R.color.black});
        final vh.a aVar = this.e;
        swipeRefreshLayoutS5.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: va.c
            public final void A1() {
                LazyGameItemFragment.Z5(aVar);
            }
        });
        V5();
    }

    @Override // za.c
    public void O0() {
    }

    public abstract BaseQuickAdapter Q5();

    public abstract RecyclerView R5();

    public abstract SwipeRefreshLayout S5();

    public void T5(RankInfo rankInfo) {
        S5().setRefreshing(false);
    }

    protected final BaseQuickAdapter W5() {
        BaseQuickAdapter baseQuickAdapter = this.d;
        if (baseQuickAdapter != null) {
            return baseQuickAdapter;
        }
        r.z("_adapter");
        return null;
    }

    public final d X5() {
        d dVar = this.c;
        if (dVar != null) {
            return dVar;
        }
        r.z("_listUIModel");
        return null;
    }

    protected final void a6(BaseQuickAdapter baseQuickAdapter) {
        r.h(baseQuickAdapter, "<set-?>");
        this.d = baseQuickAdapter;
    }

    public final void b6(d dVar) {
        r.h(dVar, "<set-?>");
        this.c = dVar;
    }

    public void onDestroyView() {
        SwipeRefreshLayout swipeRefreshLayoutS5 = S5();
        swipeRefreshLayoutS5.setOnRefreshListener((SwipeRefreshLayout.j) null);
        swipeRefreshLayoutS5.clearAnimation();
        if (this.d != null) {
            W5().setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        }
        RecyclerView recyclerViewR5 = R5();
        recyclerViewR5.setAdapter((RecyclerView.Adapter) null);
        recyclerViewR5.setLayoutManager((RecyclerView.LayoutManager) null);
        b.a.h(this);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }
}