package com.kiyo.mobile.ui.home.fragment.live;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.ui.home.activity.RankListActivity;
import com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment;
import com.kiyo.mobile.ui.widget.AdBannerViewPager;
import com.netease.nim.uikit.team.viewholder.TeamMemberHolder;
import com.tongdaxing.erban.databinding.FragmentHomePopularPagerBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.user.HomeTopInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import oc.c;
import sa.l;

@lf.b(HomePresenter.class)
public final class LiveSubPagerFragment extends BaseMvpFragment<IHomeView, HomePresenter> implements IHomeView, l {
    private final com.hi.dhl.binding.databind.b a = new com.hi.dhl.binding.databind.b(FragmentHomePopularPagerBinding.class, this, (vh.l) null, 4, (k) null);
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ua.l
        public final Object invoke() {
            return LiveSubPagerFragment.Y5();
        }
    });
    private rc.b c;
    private sa.k d;
    private int e;
    private boolean f;
    static final /* synthetic */ j[] h = {u.i(new PropertyReference1Impl(LiveSubPagerFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentHomePopularPagerBinding;", 0))};
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LiveSubPagerFragment a(int i) {
            LiveSubPagerFragment liveSubPagerFragment = new LiveSubPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TAG_ID", i);
            liveSubPagerFragment.setArguments(bundle);
            return liveSubPagerFragment;
        }

        private a() {
        }
    }

    public static final class b implements androidx.lifecycle.j {
        b() {
        }

        public void onStart(c0 c0Var) {
            r.h(c0Var, TeamMemberHolder.OWNER);
            super.onStart(c0Var);
            if (LiveSubPagerFragment.this.f) {
                return;
            }
            LiveSubPagerFragment.this.Q5();
            LiveSubPagerFragment.this.f = true;
        }
    }

    private final LivePagerSubRoomListFragment M5() {
        Object next;
        com.kiyo.mobile.ui.home.fragment.live.a adapter = O5().vpContent.getAdapter();
        com.kiyo.mobile.ui.home.fragment.live.a aVar = adapter instanceof com.kiyo.mobile.ui.home.fragment.live.a ? adapter : null;
        if (aVar == null) {
            return null;
        }
        int currentItem = O5().vpContent.getCurrentItem();
        int iY = aVar.y(currentItem);
        if (currentItem >= 0 && currentItem < aVar.getItemCount()) {
            try {
                List listV0 = getChildFragmentManager().v0();
                r.g(listV0, "getFragments(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : listV0) {
                    if (obj instanceof LivePagerSubRoomListFragment) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (((LivePagerSubRoomListFragment) next).j6() == iY) {
                        return (LivePagerSubRoomListFragment) next;
                    }
                }
                next = null;
                return (LivePagerSubRoomListFragment) next;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final ArrayList N5() {
        return (ArrayList) this.b.getValue();
    }

    private final FragmentHomePopularPagerBinding O5() {
        return (FragmentHomePopularPagerBinding) this.a.g(this, h[0]);
    }

    private final void P5() {
        List<VideoRoomTagInfo> homeSubRoomTagList = DemoCache.getHomeSubRoomTagList(this.e);
        r.g(homeSubRoomTagList, "getHomeSubRoomTagList(...)");
        N5().clear();
        for (VideoRoomTagInfo videoRoomTagInfo : homeSubRoomTagList) {
            N5().add(new TabInfo(videoRoomTagInfo.getId(), videoRoomTagInfo.getName()));
        }
        Context context = this.mContext;
        r.g(context, "mContext");
        sa.k kVar = new sa.k(context, N5());
        kVar.q(this);
        this.d = kVar;
        rc.b bVar = new rc.b(this.mContext);
        sa.k kVar2 = this.d;
        if (kVar2 == null) {
            r.z("homeMagicIndicatorAdapter");
            kVar2 = null;
        }
        bVar.setAdapter(kVar2);
        this.c = bVar;
        O5().miHomeIndicator.setNavigator(this.c);
        int size = N5().size();
        if (size == 0) {
            size = -1;
        }
        ViewPager2 viewPager2 = O5().vpContent;
        viewPager2.setAdapter(new com.kiyo.mobile.ui.home.fragment.live.a(this, N5()));
        viewPager2.setOffscreenPageLimit(size);
        c.b(O5().miHomeIndicator, O5().vpContent);
    }

    public final void Q5() {
        if (!isAdded() || getView() == null) {
            return;
        }
        Bundle arguments = getArguments();
        this.e = arguments != null ? arguments.getInt("TAG_ID") : 0;
        O5().appbarView.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: ua.h
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                LiveSubPagerFragment.U5(this.a, appBarLayout, i);
            }
        });
        O5().refreshView.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: ua.i
            public final void A1() {
                LiveSubPagerFragment.R5(this.a);
            }
        });
        O5().rttcWealth.setOnClickListener(new View.OnClickListener() { // from class: ua.j
            public final void onClick(View view) {
                LiveSubPagerFragment.S5(this.a, view);
            }
        });
        O5().rttcCharm.setOnClickListener(new View.OnClickListener() { // from class: ua.k
            public final void onClick(View view) {
                LiveSubPagerFragment.T5(this.a, view);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.l(O5().gLoadBanner);
        getMvpPresenter().getHomeTopInfo();
        P5();
    }

    public static final void R5(LiveSubPagerFragment liveSubPagerFragment) {
        liveSubPagerFragment.getMvpPresenter().getHomeTopInfo();
        LivePagerSubRoomListFragment livePagerSubRoomListFragmentM5 = liveSubPagerFragment.M5();
        if (livePagerSubRoomListFragmentM5 != null) {
            livePagerSubRoomListFragmentM5.A1();
        }
    }

    public static final void S5(LiveSubPagerFragment liveSubPagerFragment, View view) {
        RankListActivity.a aVar = RankListActivity.h;
        Context contextRequireContext = liveSubPagerFragment.requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        aVar.a(contextRequireContext, 2);
    }

    public static final void T5(LiveSubPagerFragment liveSubPagerFragment, View view) {
        RankListActivity.a aVar = RankListActivity.h;
        Context contextRequireContext = liveSubPagerFragment.requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        aVar.a(contextRequireContext, 1);
    }

    public static final void U5(LiveSubPagerFragment liveSubPagerFragment, AppBarLayout appBarLayout, int i) {
        if (i == 0) {
            liveSubPagerFragment.O5().refreshView.setEnabled(true);
        } else if (liveSubPagerFragment.O5().refreshView.isEnabled()) {
            liveSubPagerFragment.O5().refreshView.setEnabled(false);
        }
    }

    public static final void V5(AppBarLayout appBarLayout, int i) {
    }

    private final void W5(HomeTopInfo homeTopInfo) {
        if (homeTopInfo != null) {
            O5().rttcWealth.m(homeTopInfo.getWealthRankVoList());
            O5().rttcCharm.m(homeTopInfo.getCharmRankVoList());
        }
        X5(homeTopInfo != null ? homeTopInfo.getBannerList() : null);
    }

    private final void X5(List list) {
        com.tongdaxing.erban.libcommon.ext.f.g(O5().bannerViewLoading);
        com.tongdaxing.erban.libcommon.ext.b.h(O5().gLoadBanner);
        if (list == null || list.isEmpty()) {
            com.tongdaxing.erban.libcommon.ext.b.h(O5().bannerView);
            return;
        }
        AdBannerViewPager adBannerViewPager = O5().bannerView;
        com.tongdaxing.erban.libcommon.ext.b.l(adBannerViewPager);
        adBannerViewPager.R(com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 328.0f), com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 100.0f));
        Lifecycle lifecycle = getLifecycle();
        r.g(lifecycle, "<get-lifecycle>(...)");
        AdBannerViewPager.T(adBannerViewPager, lifecycle, list, false, 4, null);
    }

    public static final ArrayList Y5() {
        return new ArrayList(0);
    }

    @Override // sa.l
    public void e() {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_home_popular_pager;
    }

    @Override // sa.l
    public void i(int i) {
        O5().vpContent.setCurrentItem(i);
    }

    public void initiate() {
        super.initiate();
        Q5();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        super.onDestroyView();
        O5().appbarView.removeOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: ua.m
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                LiveSubPagerFragment.V5(appBarLayout, i);
            }
        });
        Lifecycle lifecycle = getLifecycle();
        AdBannerViewPager adBannerViewPager = O5().bannerView;
        r.g(adBannerViewPager, "bannerView");
        lifecycle.d(adBannerViewPager);
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetHomeTopInfoResult(HomeTopInfo homeTopInfo) {
        W5(homeTopInfo);
        List listV0 = getChildFragmentManager().v0();
        r.g(listV0, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV0) {
            if (obj instanceof LivePagerSubRoomListFragment) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LivePagerSubRoomListFragment) it.next()).o6(homeTopInfo != null ? homeTopInfo.getMiddleBannerList() : null);
        }
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onRefreshedPopularRoom() {
        O5().refreshView.setRefreshing(false);
    }

    public void onResume() {
        super.onResume();
        if (this.f) {
            return;
        }
        Q5();
        this.f = true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        getViewLifecycleOwner().getLifecycle().a(new b());
    }
}