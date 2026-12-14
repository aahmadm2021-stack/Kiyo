package com.kiyo.mobile.ui.find.fragment;

import com.kiyo.mobile.R;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.h0;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.find.activity.FindExerciseActivity;
import com.kiyo.mobile.ui.find.activity.GiftBroadcastListActivity;
import com.kiyo.mobile.ui.find.fragment.FindInfomationFragment;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.kiyo.mobile.ui.widget.AdBannerViewPager;
import com.kiyo.mobile.ui.widget.theme.ThemeView;
import com.tongdaxing.erban.databinding.FragmentFindInfomationBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.find.GiftBroadcastInfo;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.im.broadcast.bean.GiftBroadcastMessage;
import com.tongdaxing.xchat_core.bean.im.broadcast.core.IGiftBroadcastCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.zhpan.bannerview.BannerViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import na.g;

@b(FindInfomationPresenter.class)
public final class FindInfomationFragment extends BaseMvpFragment<qa.a, FindInfomationPresenter> implements qa.a, g {
    public static final a g = new a(null);
    private FragmentFindInfomationBinding a;
    private long c;
    private boolean d;
    private boolean e;
    private List b = new ArrayList();
    private AtomicBoolean f = new AtomicBoolean(false);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ FindInfomationFragment b(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return aVar.a(z);
        }

        public final FindInfomationFragment a(boolean z) {
            FindInfomationFragment findInfomationFragment = new FindInfomationFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            findInfomationFragment.setArguments(bundle);
            return findInfomationFragment;
        }

        private a() {
        }
    }

    public static final void I5(View view) {
    }

    public static final void J5(FindInfomationFragment findInfomationFragment, View view) {
        FirebaseStatisticManager.onFirebaseEvent("view_activity_center_list");
        if (UIUtils.checkActivityValid(findInfomationFragment.requireActivity())) {
            FindExerciseActivity.a aVar = FindExerciseActivity.d;
            FragmentActivity fragmentActivityRequireActivity = findInfomationFragment.requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            aVar.a(fragmentActivityRequireActivity);
        }
    }

    public static final void K5(FindInfomationFragment findInfomationFragment, View view, int i) {
        FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
        if (UIUtils.checkActivityValid(findInfomationFragment.requireActivity())) {
            GiftBroadcastListActivity.a aVar = GiftBroadcastListActivity.c;
            FragmentActivity fragmentActivityRequireActivity = findInfomationFragment.requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            GiftBroadcastListActivity.a.b(aVar, fragmentActivityRequireActivity, 0, 2, null);
        }
    }

    public static final void L5(FindInfomationFragment findInfomationFragment, View view, int i) {
        FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_list");
        if (UIUtils.checkActivityValid(findInfomationFragment.requireActivity())) {
            GiftBroadcastListActivity.a aVar = GiftBroadcastListActivity.c;
            FragmentActivity fragmentActivityRequireActivity = findInfomationFragment.requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            GiftBroadcastListActivity.a.b(aVar, fragmentActivityRequireActivity, 0, 2, null);
        }
    }

    @Override // qa.a
    public void C0(List list) {
        qa.a.C٠٠٧٦a.d(this, list);
    }

    @Override // qa.a
    public void F(BannerMergeInfo bannerMergeInfo) {
        if (this.f.get()) {
            return;
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.a;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = null;
        f.g(fragmentFindInfomationBinding != null ? fragmentFindInfomationBinding.icExerciseLoading : null);
        FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.a;
        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding3 != null ? fragmentFindInfomationBinding3.gLoadExercise : null);
        if (bannerMergeInfo != null) {
            List tempActivityBanner = bannerMergeInfo.getTempActivityBanner();
            r.g(tempActivityBanner, "getTempActivityBanner(...)");
            if (tempActivityBanner.isEmpty()) {
                List longTermActivityBanner = bannerMergeInfo.getLongTermActivityBanner();
                r.g(longTermActivityBanner, "getLongTermActivityBanner(...)");
                if (longTermActivityBanner.isEmpty()) {
                    bannerMergeInfo = null;
                }
            }
            if (bannerMergeInfo != null) {
                FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.a;
                if (fragmentFindInfomationBinding4 != null) {
                    com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.nExercise);
                    List tempActivityBanner2 = bannerMergeInfo.getTempActivityBanner();
                    r.g(tempActivityBanner2, "getTempActivityBanner(...)");
                    if (tempActivityBanner2.isEmpty()) {
                        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.tvExerciseStatus1);
                        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.bExercise1);
                    } else {
                        com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding4.tvExerciseStatus1);
                        AdBannerViewPager adBannerViewPager = fragmentFindInfomationBinding4.bExercise1;
                        com.tongdaxing.erban.libcommon.ext.b.l(adBannerViewPager);
                        adBannerViewPager.R(com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 328.0f), com.juxiao.androidx.widget.f.a(adBannerViewPager.getContext(), 100.0f));
                        Lifecycle lifecycle = getLifecycle();
                        r.g(lifecycle, "<get-lifecycle>(...)");
                        adBannerViewPager.S(lifecycle, bannerMergeInfo.getTempActivityBanner(), this.d);
                        r.e(adBannerViewPager);
                    }
                    List longTermActivityBanner2 = bannerMergeInfo.getLongTermActivityBanner();
                    r.g(longTermActivityBanner2, "getLongTermActivityBanner(...)");
                    if (longTermActivityBanner2.isEmpty()) {
                        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.tvExerciseStatus2);
                        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.bExercise2);
                    } else {
                        com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding4.tvExerciseStatus2);
                        AdBannerViewPager adBannerViewPager2 = fragmentFindInfomationBinding4.bExercise2;
                        com.tongdaxing.erban.libcommon.ext.b.l(adBannerViewPager2);
                        adBannerViewPager2.R(com.juxiao.androidx.widget.f.a(adBannerViewPager2.getContext(), 328.0f), com.juxiao.androidx.widget.f.a(adBannerViewPager2.getContext(), 100.0f));
                        Lifecycle lifecycle2 = getLifecycle();
                        r.g(lifecycle2, "<get-lifecycle>(...)");
                        adBannerViewPager2.S(lifecycle2, bannerMergeInfo.getLongTermActivityBanner(), this.d);
                    }
                    fragmentFindInfomationBinding2 = fragmentFindInfomationBinding4;
                }
                if (fragmentFindInfomationBinding2 != null) {
                    return;
                }
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding5 = this.a;
        if (fragmentFindInfomationBinding5 != null) {
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.tvExerciseStatus1);
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.tvExerciseStatus2);
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.bExercise1);
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.bExercise2);
            com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding5.nExercise);
        }
    }

    public final void H5(List list) {
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.a;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = null;
        f.g(fragmentFindInfomationBinding != null ? fragmentFindInfomationBinding.icDiscoveriesLoading : null);
        FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.a;
        com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding3 != null ? fragmentFindInfomationBinding3.gLoadDiscoveries : null);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                if (!this.b.isEmpty()) {
                    for (GiftBroadcastInfo giftBroadcastInfo : list) {
                        Iterator it = this.b.iterator();
                        do {
                            if (!it.hasNext()) {
                                arrayList.add(giftBroadcastInfo);
                                break;
                            }
                        } while (!giftBroadcastInfo.equals((GiftBroadcastInfo) it.next()));
                    }
                } else {
                    arrayList.addAll(list);
                }
            }
        }
        arrayList.addAll(this.b);
        List listSubList = arrayList.subList(0, Math.min(arrayList.size(), 20));
        r.g(listSubList, "subList(...)");
        this.b = listSubList;
        if (listSubList.isEmpty()) {
            listSubList = null;
        }
        if (listSubList != null) {
            FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.a;
            if (fragmentFindInfomationBinding4 != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.nDiscoveries);
                com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding4.bDiscoveries1);
                if (listSubList.size() > 1) {
                    com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding4.bDiscoveries2);
                } else {
                    com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding4.bDiscoveries2);
                }
                int size = (listSubList.size() / 2) + (listSubList.size() % 2);
                fragmentFindInfomationBinding4.bDiscoveries1.h(listSubList.subList(0, size));
                fragmentFindInfomationBinding4.bDiscoveries2.h(listSubList.subList(size, listSubList.size()));
                fragmentFindInfomationBinding2 = fragmentFindInfomationBinding4;
            }
            if (fragmentFindInfomationBinding2 != null) {
                return;
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding5 = this.a;
        if (fragmentFindInfomationBinding5 != null) {
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.bDiscoveries1);
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentFindInfomationBinding5.bDiscoveries2);
            com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding5.nDiscoveries);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentFindInfomationBinding fragmentFindInfomationBindingInflate = FragmentFindInfomationBinding.inflate(layoutInflater, viewGroup, false);
        this.a = fragmentFindInfomationBindingInflate;
        View root = fragmentFindInfomationBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_find_infomation;
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    public void initiate() {
        View view;
        BannerViewPager bannerViewPager;
        BannerViewPager bannerViewPager2;
        FragmentFindInfomationBinding fragmentFindInfomationBinding;
        AppCompatTextView appCompatTextView;
        View view2;
        View view3;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = this.a;
        ConstraintLayout.b bVar = (ConstraintLayout.b) ((fragmentFindInfomationBinding2 == null || (appCompatTextView3 = fragmentFindInfomationBinding2.tvDiscoveries) == null) ? null : appCompatTextView3.getLayoutParams());
        if (bVar != null) {
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = com.juxiao.androidx.widget.f.f(h0.a());
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.a;
        if (fragmentFindInfomationBinding3 != null && (appCompatTextView2 = fragmentFindInfomationBinding3.tvDiscoveries) != null) {
            appCompatTextView2.setLayoutParams(bVar);
        }
        if (this.d) {
            FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.a;
            if (fragmentFindInfomationBinding4 != null && (view3 = fragmentFindInfomationBinding4.blank) != null) {
                com.tongdaxing.erban.libcommon.ext.b.l(view3);
            }
            FragmentFindInfomationBinding fragmentFindInfomationBinding5 = this.a;
            if (fragmentFindInfomationBinding5 != null && (view2 = fragmentFindInfomationBinding5.blank) != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: oa.a
                    public final void onClick(View view4) {
                        FindInfomationFragment.I5(view4);
                    }
                });
            }
        } else {
            FragmentFindInfomationBinding fragmentFindInfomationBinding6 = this.a;
            if (fragmentFindInfomationBinding6 != null && (view = fragmentFindInfomationBinding6.blank) != null) {
                com.tongdaxing.erban.libcommon.ext.b.h(view);
            }
        }
        if (!this.d && (fragmentFindInfomationBinding = this.a) != null && (appCompatTextView = fragmentFindInfomationBinding.tvExerciseMore) != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: oa.b
                public final void onClick(View view4) {
                    FindInfomationFragment.J5(this.a, view4);
                }
            });
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding7 = this.a;
        if (fragmentFindInfomationBinding7 != null && (bannerViewPager2 = fragmentFindInfomationBinding7.bDiscoveries1) != null) {
            Application applicationA = h0.a();
            r.g(applicationA, "getApp(...)");
            bannerViewPager2.K(com.juxiao.androidx.international.utils.a.a(applicationA));
            na.f fVar = new na.f();
            if (!this.d) {
                fVar.q(this);
            }
            bannerViewPager2.E(fVar);
            bannerViewPager2.H(getLifecycle());
            bannerViewPager2.O(true);
            if (!this.d) {
                bannerViewPager2.I(new BannerViewPager.b() { // from class: oa.c
                    public final void a(View view4, int i) {
                        FindInfomationFragment.K5(this.a, view4, i);
                    }
                });
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding8 = this.a;
        if (fragmentFindInfomationBinding8 != null && (bannerViewPager = fragmentFindInfomationBinding8.bDiscoveries2) != null) {
            Application applicationA2 = h0.a();
            r.g(applicationA2, "getApp(...)");
            bannerViewPager.K(com.juxiao.androidx.international.utils.a.a(applicationA2));
            na.f fVar2 = new na.f();
            if (!this.d) {
                fVar2.q(this);
            }
            bannerViewPager.E(fVar2);
            bannerViewPager.H(getLifecycle());
            bannerViewPager.O(true);
            if (!this.d) {
                bannerViewPager.I(new BannerViewPager.b() { // from class: oa.d
                    public final void a(View view4, int i) {
                        FindInfomationFragment.L5(this.a, view4, i);
                    }
                });
            }
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding9 = this.a;
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding9 != null ? fragmentFindInfomationBinding9.gLoadDiscoveries : null);
        FragmentFindInfomationBinding fragmentFindInfomationBinding10 = this.a;
        com.tongdaxing.erban.libcommon.ext.b.l(fragmentFindInfomationBinding10 != null ? fragmentFindInfomationBinding10.gLoadExercise : null);
    }

    @Override // na.g
    public void k5(long j, int i) {
        if (UIUtils.checkActivityValid(requireActivity())) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            r.g(fragmentActivityRequireActivity, "requireActivity(...)");
            o.m(fragmentActivityRequireActivity, j, i, null, 0, false, 56, null);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.a = null;
    }

    public void onFindViews() {
        ThemeView themeView;
        super.onFindViews();
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.a;
        if (fragmentFindInfomationBinding == null || (themeView = fragmentFindInfomationBinding.themeHead) == null) {
            return;
        }
        themeView.setPreview(this.d);
    }

    @CoreEvent(coreClientClass = IGiftBroadcastCoreClient.class)
    public final void onGetGiftBroadcastMessage(GiftBroadcastMessage giftBroadcastMessage) {
        List giftBroadcastInfos;
        if (this.d || this.f.get() || giftBroadcastMessage == null || (giftBroadcastInfos = giftBroadcastMessage.getGiftBroadcastInfos()) == null) {
            return;
        }
        if (giftBroadcastInfos.isEmpty()) {
            giftBroadcastInfos = null;
        }
        if (giftBroadcastInfos != null) {
            H5(giftBroadcastInfos);
        }
    }

    public void onHiddenChanged(boolean z) {
        BannerViewPager bannerViewPager;
        BannerViewPager bannerViewPager2;
        Log.d("测试内存过大", "FindInfomationFragment -> onHiddenChanged hidden:" + z);
        if (!z) {
            getMvpPresenter().d(0, this.c, 20);
            return;
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.a;
        if (fragmentFindInfomationBinding != null && (bannerViewPager2 = fragmentFindInfomationBinding.bDiscoveries1) != null) {
            bannerViewPager2.N();
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = this.a;
        if (fragmentFindInfomationBinding2 == null || (bannerViewPager = fragmentFindInfomationBinding2.bDiscoveries2) == null) {
            return;
        }
        bannerViewPager.N();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.d = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().d(0, this.c, 20);
        getMvpPresenter().c();
    }

    public void onResume() {
        super.onResume();
        Log.d("测试内存过大", "FindInfomationFragment -> onHiddenChanged onResume");
        if (this.d && isVisible() && !this.e) {
            this.e = true;
            getMvpPresenter().d(0, this.c, 20);
        } else if (isVisible() && this.f.get()) {
            this.f.set(false);
            getMvpPresenter().d(0, this.c, 20);
        }
    }

    public void onStop() {
        AdBannerViewPager adBannerViewPager;
        AdBannerViewPager adBannerViewPager2;
        BannerViewPager bannerViewPager;
        BannerViewPager bannerViewPager2;
        Log.d("测试内存过大", "FindInfomationFragment -> onHiddenChanged onStop");
        super.onStop();
        FragmentFindInfomationBinding fragmentFindInfomationBinding = this.a;
        if (fragmentFindInfomationBinding != null && (bannerViewPager2 = fragmentFindInfomationBinding.bDiscoveries1) != null) {
            bannerViewPager2.N();
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding2 = this.a;
        if (fragmentFindInfomationBinding2 != null && (bannerViewPager = fragmentFindInfomationBinding2.bDiscoveries2) != null) {
            bannerViewPager.N();
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding3 = this.a;
        if (fragmentFindInfomationBinding3 != null && (adBannerViewPager2 = fragmentFindInfomationBinding3.bExercise1) != null) {
            adBannerViewPager2.N();
        }
        FragmentFindInfomationBinding fragmentFindInfomationBinding4 = this.a;
        if (fragmentFindInfomationBinding4 != null && (adBannerViewPager = fragmentFindInfomationBinding4.bExercise2) != null) {
            adBannerViewPager.N();
        }
        this.f.set(true);
    }

    @Override // qa.a
    public void x1(List list) {
        H5(list);
    }
}