package com.kiyo.mobile.ui.home.fragment.live;

import a4.m;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.j;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.viewholder.TeamMemberHolder;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(HomePresenter.class)
public final class LivePagerNationStreamFragment extends BaseMvpListFragment<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    public static final a i = new a(null);
    private String g = "";
    private boolean h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LivePagerNationStreamFragment a(String str) {
            r.h(str, "countryShort");
            LivePagerNationStreamFragment livePagerNationStreamFragment = new LivePagerNationStreamFragment();
            Bundle bundle = new Bundle();
            bundle.putString("NATION_COUNTRY_SHORT", str);
            livePagerNationStreamFragment.setArguments(bundle);
            return livePagerNationStreamFragment;
        }

        private a() {
        }
    }

    public static final class b implements j {
        b() {
        }

        public void onStart(c0 c0Var) {
            r.h(c0Var, TeamMemberHolder.OWNER);
            super.onStart(c0Var);
            if (LivePagerNationStreamFragment.this.h) {
                return;
            }
            LivePagerNationStreamFragment.this.onLazyLoadData();
            LivePagerNationStreamFragment.this.h = true;
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        this.b.addOnScrollListener(new h3.b(of.b.c(this), this.c, new m(), 20));
        ((LiveStreamByTagAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = f.a(this.mContext, 7.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        V5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getCountryVideoRoom(K5(), this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public LiveStreamByTagAdapter N5() {
        return new LiveStreamByTagAdapter();
    }

    public final void d6(String str) {
        r.h(str, "countryShort");
        if (isDetached() || isRemoving() || !isAdded()) {
            return;
        }
        this.g = str;
        Bundle bundle = new Bundle();
        bundle.putString("NATION_COUNTRY_SHORT", str);
        setArguments(bundle);
        X5(1);
        SwipeRefreshLayout swipeRefreshLayout = this.a;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setRefreshing(true);
        V5();
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetCountryVideoRoomListResult(List list) {
        hideStatus();
        if (!tf.a.b(list)) {
            if (K5() != L5()) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                    ((LiveStreamByTagAdapter) this.c).loadMoreEnd(true);
                    return;
                } else {
                    X5(K5() - 1);
                    ((LiveStreamByTagAdapter) this.c).loadMoreFail();
                    return;
                }
            }
            ((LiveStreamByTagAdapter) this.c).setNewData((List) null);
            this.a.setRefreshing(false);
            this.b.smoothScrollToPosition(0);
            if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
                showNoData(R.drawable.content_empty, getString(R.string.no_user_living));
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (K5() == L5()) {
            this.a.setRefreshing(false);
            ((LiveStreamByTagAdapter) this.c).setNewData(list);
            ((LiveStreamByTagAdapter) this.c).disableLoadMoreIfNotFullPage(this.b);
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HomeRoom homeRoom = (HomeRoom) it.next();
                List data = ((LiveStreamByTagAdapter) this.c).getData();
                r.g(data, "getData(...)");
                if (data == null || !data.isEmpty()) {
                    Iterator it2 = data.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (((HomeRoom) it2.next()).getRoomId() != homeRoom.getRoomId());
                }
                arrayList.add(homeRoom);
            }
            ((LiveStreamByTagAdapter) this.c).addData(arrayList);
        }
        ((LiveStreamByTagAdapter) this.c).loadMoreComplete();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        String string;
        String str = "";
        if (bundle != null && (string = bundle.getString("NATION_COUNTRY_SHORT", "")) != null) {
            str = string;
        }
        this.g = str;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HomeRoom homeRoom;
        if (S5() || (homeRoom = (HomeRoom) ((LiveStreamByTagAdapter) this.c).getData().get(i2)) == null) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent("click_nation_access_room");
        Context context = this.mContext;
        r.g(context, "mContext");
        o.m(context, homeRoom.getUid(), homeRoom.getType(), "", homeRoom.getGameType(), false, 32, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        V5();
    }

    public void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        onLazyLoadData();
        this.h = true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        getViewLifecycleOwner().getLifecycle().a(new b());
    }
}