package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.os.Bundle;
import android.util.ArrayMap;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.ui.home.activity.RankListActivity;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.rank.RankInfo;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import java.util.List;
import kotlin.jvm.internal.r;
import kotlin.q;
import za.b;
import za.c;

public abstract class LazyRankItemFragment<T extends BaseQuickAdapter<RankItemInfo, BaseViewHolder>> extends BaseLazyFragment implements c {
    public a c;
    private RankRegionInfo d;
    private boolean e;
    private final vh.a f = new vh.a() { // from class: va.e
        public final Object invoke() {
            return LazyRankItemFragment.O5(this.a);
        }
    };

    public static final q O5(LazyRankItemFragment lazyRankItemFragment) {
        lazyRankItemFragment.e = false;
        lazyRankItemFragment.U5();
        return q.a;
    }

    public final void S5(RankInfo rankInfo) {
        Q5().setRefreshing(false);
        if (rankInfo == null) {
            R5(null, 0L, 0L);
            return;
        }
        List rankVoList = rankInfo.getRankVoList();
        if (rankVoList == null || rankVoList.isEmpty()) {
            R5(null, rankInfo.getCountdown(), rankInfo.getNow());
        } else {
            R5(rankVoList, rankInfo.getCountdown(), rankInfo.getNow());
        }
    }

    static /* synthetic */ void T5(LazyRankItemFragment lazyRankItemFragment, RankInfo rankInfo, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doProcessRealResponse");
        }
        if ((i & 1) != 0) {
            rankInfo = null;
        }
        lazyRankItemFragment.S5(rankInfo);
    }

    private final void U5() {
        Q5().setRefreshing(true);
        ArrayMap defaultParam = CommonParamUtil.getDefaultParam();
        defaultParam.put("uid", String.valueOf(CoreManager.getCore(IAuthCore.class).getCurrentUid()));
        defaultParam.put("ticket", CoreManager.getCore(IAuthCore.class).getTicket());
        defaultParam.put("type", String.valueOf(V5().b()));
        defaultParam.put("datetype", String.valueOf(V5().a()));
        RankRegionInfo rankRegionInfo = this.d;
        defaultParam.put("rankRegion", String.valueOf(rankRegionInfo != null ? rankRegionInfo.getRankRegion() : -1));
        OkHttpManager.getInstance().getRequest(UriProvider.getRankList(), defaultParam, new HttpRequestCallBack<RankInfo>() { // from class: com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment$doRequestData$1
            public void onSuccess(String str, RankInfo rankInfo) {
                this.a.S5(rankInfo);
            }

            public void onFailure(int i, String str) throws UnsupportedOperationException {
                LazyRankItemFragment.T5(this.a, null, 1, null);
            }
        });
    }

    public static final void W5(vh.a aVar) {
        aVar.invoke();
    }

    public void G5() {
        super.G5();
        if (Q5().h()) {
            Q5().setRefreshing(false);
            this.e = true;
        }
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void I5() {
        if (this.e) {
            this.e = false;
            U5();
        }
    }

    @Override // za.c
    public void K4(long j) {
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void L5() {
        SwipeRefreshLayout swipeRefreshLayoutQ5 = Q5();
        swipeRefreshLayoutQ5.setColorSchemeResources(new int[]{R.color.black});
        final vh.a aVar = this.f;
        swipeRefreshLayoutQ5.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: va.f
            public final void A1() {
                LazyRankItemFragment.W5(aVar);
            }
        });
        this.e = false;
        U5();
    }

    @Override // za.c
    public void O0() {
    }

    public abstract SwipeRefreshLayout Q5();

    public abstract void R5(List list, long j, long j2);

    public final a V5() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        r.z("_listUIModel");
        return null;
    }

    public final void X5(RankRegionInfo rankRegionInfo, int i, int i2) {
        r.h(rankRegionInfo, "regionInfo");
        this.d = rankRegionInfo;
        if (V5().b() == i && V5().a() == i2) {
            U5();
        } else {
            this.e = true;
        }
    }

    public final void Y5(a aVar) {
        r.h(aVar, "<set-?>");
        this.c = aVar;
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onCreate(bundle);
        a.C٠٠١٧a r4 = a.c;
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("BUNDLE_RANK_TYPE") : 4;
        Bundle arguments2 = getArguments();
        Y5(r4.a(i, arguments2 != null ? arguments2.getInt("BUNDLE_DAY_TYPE") : 7));
        if (getActivity() instanceof RankListActivity) {
            RankListActivity activity = getActivity();
            r.f(activity, "null cannot be cast to non-null type com.kiyo.mobile.ui.home.activity.RankListActivity");
            this.d = activity.h2();
        }
    }

    public void onDestroyView() {
        SwipeRefreshLayout swipeRefreshLayoutQ5 = Q5();
        swipeRefreshLayoutQ5.setOnRefreshListener((SwipeRefreshLayout.j) null);
        swipeRefreshLayoutQ5.clearAnimation();
        b.a.h(this);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }
}