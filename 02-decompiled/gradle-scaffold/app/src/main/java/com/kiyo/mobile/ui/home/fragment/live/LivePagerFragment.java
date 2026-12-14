package com.kiyo.mobile.ui.home.fragment.live;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.h0;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.home.dialog.AdBannerDialog;
import com.kiyo.mobile.ui.home.dialog.LetterDialog;
import com.kiyo.mobile.ui.home.dialog.RoomContinentsListDialog;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment;
import com.kiyo.mobile.ui.search.SearchActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentHomeLivePagerBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.BannerInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.LetterInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import sa.h;
import ta.x;

@lf.b(HomePresenter.class)
public final class LivePagerFragment extends BaseMvpFragment<IHomeView, HomePresenter> implements IHomeView, h, ua.a, x {
    public static final a l = new a(null);
    private FragmentHomeLivePagerBinding a;
    private rc.b b;
    private int c;
    private final ArrayList d = new ArrayList(0);
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ua.c
        public final Object invoke() {
            return LivePagerFragment.L5();
        }
    });
    private v6.b f;
    private sa.g g;
    private CountryInfo h;
    private List i;
    private List j;
    private boolean k;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LivePagerFragment a() {
            return new LivePagerFragment();
        }

        public final LivePagerFragment b(boolean z) {
            LivePagerFragment livePagerFragment = new LivePagerFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_PREVIEW", z);
            livePagerFragment.setArguments(bundle);
            return livePagerFragment;
        }

        private a() {
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ LivePagerFragment c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public b(View view, long j, LivePagerFragment livePagerFragment) {
            this.a = view;
            this.b = j;
            this.c = livePagerFragment;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            SearchActivity.a aVar = SearchActivity.f;
            Context context = ((BaseMvpFragment) this.c).mContext;
            r.g(context, "access$getMContext$p$s1662738823(...)");
            aVar.a(context);
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ LivePagerFragment c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public c(View view, long j, LivePagerFragment livePagerFragment) {
            this.a = view;
            this.b = j;
            this.c = livePagerFragment;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            MainActivity activity = this.c.getActivity();
            MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
            if (mainActivity != null) {
                mainActivity.C1();
            }
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    private final void G5(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VideoRoomTagInfo videoRoomTagInfo = (VideoRoomTagInfo) it.next();
            if (!q.E("google", "huawei", true) || videoRoomTagInfo.getId() != 20) {
                if (videoRoomTagInfo.getId() == 24) {
                    return;
                }
                H5().add(new TabInfo(videoRoomTagInfo.getId(), videoRoomTagInfo.getName()));
            }
        }
    }

    private final ArrayList H5() {
        return (ArrayList) this.e.getValue();
    }

    private final void I5(List list) {
        H5().clear();
        this.d.clear();
        CountryInfo userCountryInfo = this.h;
        if (userCountryInfo == null) {
            userCountryInfo = getMvpPresenter().getUserCountryInfo();
        }
        ArrayList arrayListH5 = H5();
        arrayListH5.add(new TabInfo(0, getString(R.string.attention)));
        arrayListH5.add(new TabInfo(24, getString(R.string.hot_room)));
        arrayListH5.add(new TabInfo(-1, userCountryInfo.getCountryNameStr(requireContext())));
        if (list == null || list.isEmpty()) {
            arrayListH5.add(new TabInfo(15, getString(R.string.chat_room)));
        } else {
            G5(list);
        }
        Iterator it = H5().iterator();
        r.g(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            r.g(next, "next(...)");
            TabInfo tabInfo = (TabInfo) next;
            int id2 = tabInfo.getId();
            if (id2 == -1) {
                ArrayList arrayList = this.d;
                LivePagerNationStreamFragment.a aVar = LivePagerNationStreamFragment.i;
                String countryShort = userCountryInfo.getCountryShort();
                if (countryShort == null) {
                    countryShort = "";
                }
                arrayList.add(aVar.a(countryShort));
            } else if (id2 == 0) {
                this.d.add(LivePagerAttentionStreamFragment.i.a());
            } else if (id2 != 24) {
                this.d.add(LivePagerTagStreamFragment.i.a(tabInfo.getId()));
            } else {
                this.d.add(LiveSubPagerFragment.g.a(tabInfo.getId()));
            }
        }
        Context context = this.mContext;
        r.g(context, "mContext");
        sa.g gVar = new sa.g(context, H5());
        gVar.s(this);
        this.g = gVar;
        rc.b bVar = new rc.b(this.mContext);
        sa.g gVar2 = this.g;
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = null;
        if (gVar2 == null) {
            r.z("homeMagicIndicatorAdapter");
            gVar2 = null;
        }
        bVar.setAdapter(gVar2);
        this.b = bVar;
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.a;
        if (fragmentHomeLivePagerBinding2 == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding2 = null;
        }
        fragmentHomeLivePagerBinding2.miHomeIndicator.setNavigator(this.b);
        v6.b bVar2 = this.f;
        if (bVar2 != null) {
            bVar2.notifyDataSetChanged();
        } else {
            this.f = new v6.b(getChildFragmentManager(), this.d);
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding3 = this.a;
            if (fragmentHomeLivePagerBinding3 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding3 = null;
            }
            fragmentHomeLivePagerBinding3.vpHomeContent.setAdapter(this.f);
        }
        if (this.k) {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding4 = this.a;
            if (fragmentHomeLivePagerBinding4 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding4 = null;
            }
            fragmentHomeLivePagerBinding4.vpHomeContent.setOffscreenPageLimit(1);
        } else {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding5 = this.a;
            if (fragmentHomeLivePagerBinding5 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding5 = null;
            }
            fragmentHomeLivePagerBinding5.vpHomeContent.setOffscreenPageLimit(H5().size());
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding6 = this.a;
        if (fragmentHomeLivePagerBinding6 == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding6 = null;
        }
        MagicIndicator magicIndicator = fragmentHomeLivePagerBinding6.miHomeIndicator;
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding7 = this.a;
        if (fragmentHomeLivePagerBinding7 == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding7 = null;
        }
        oc.c.a(magicIndicator, fragmentHomeLivePagerBinding7.vpHomeContent);
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding8 = this.a;
        if (fragmentHomeLivePagerBinding8 == null) {
            r.z("_binding");
        } else {
            fragmentHomeLivePagerBinding = fragmentHomeLivePagerBinding8;
        }
        fragmentHomeLivePagerBinding.vpHomeContent.setCurrentItem(1, true);
        this.c = 1;
    }

    static /* synthetic */ void J5(LivePagerFragment livePagerFragment, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        livePagerFragment.I5(list);
    }

    public static final void K5(View view) {
    }

    public static final ArrayList L5() {
        return new ArrayList(0);
    }

    @Override // ua.a
    public void G4() {
        InitModel.n().r();
    }

    @Override // ta.x
    public void I3(CountryInfo countryInfo) {
        LivePagerNationStreamFragment livePagerNationStreamFragment;
        r.h(countryInfo, "countryInfo");
        if (this.g == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("NATION_COUNTRY", countryInfo);
        setArguments(bundle);
        sa.g gVar = this.g;
        if (gVar == null) {
            r.z("homeMagicIndicatorAdapter");
            gVar = null;
        }
        gVar.q(getContext(), countryInfo);
        ArrayList arrayList = this.d;
        if (arrayList == null || arrayList.isEmpty() || this.d.size() < 3 || (livePagerNationStreamFragment = (Fragment) this.d.get(2)) == null || !(livePagerNationStreamFragment instanceof LivePagerNationStreamFragment)) {
            return;
        }
        LivePagerNationStreamFragment livePagerNationStreamFragment2 = livePagerNationStreamFragment;
        String countryShort = countryInfo.getCountryShort();
        if (countryShort == null) {
            countryShort = "";
        }
        livePagerNationStreamFragment2.d6(countryShort);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBindingInflate = FragmentHomeLivePagerBinding.inflate(layoutInflater, viewGroup, false);
        this.a = fragmentHomeLivePagerBindingInflate;
        View root = fragmentHomeLivePagerBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // sa.h
    public void e() {
        RoomContinentsListDialog roomContinentsListDialogA = RoomContinentsListDialog.k.a();
        roomContinentsListDialogA.c6(this);
        showDialogFragment((DialogFragment) roomContinentsListDialogA);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_home_live_pager;
    }

    @Override // sa.h
    public void i(int i) {
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.a;
        if (fragmentHomeLivePagerBinding == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding = null;
        }
        fragmentHomeLivePagerBinding.vpHomeContent.setCurrentItem(i);
        this.c = i;
    }

    public void initiate() {
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = null;
        if (this.k) {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = this.a;
            if (fragmentHomeLivePagerBinding2 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding2 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(fragmentHomeLivePagerBinding2.blank);
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding3 = this.a;
            if (fragmentHomeLivePagerBinding3 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding3 = null;
            }
            fragmentHomeLivePagerBinding3.blank.setOnClickListener(new View.OnClickListener() { // from class: ua.b
                public final void onClick(View view) {
                    LivePagerFragment.K5(view);
                }
            });
        } else {
            FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding4 = this.a;
            if (fragmentHomeLivePagerBinding4 == null) {
                r.z("_binding");
                fragmentHomeLivePagerBinding4 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(fragmentHomeLivePagerBinding4.blank);
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding5 = this.a;
        if (fragmentHomeLivePagerBinding5 == null) {
            r.z("_binding");
        } else {
            fragmentHomeLivePagerBinding = fragmentHomeLivePagerBinding5;
        }
        fragmentHomeLivePagerBinding.glBar.setGuidelineBegin(com.juxiao.androidx.widget.f.f(h0.a()));
        BranchTrackManager.createViewItemsEvent();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo == null) {
            return;
        }
        rc.b bVar = this.b;
        if (bVar != null) {
            bVar.onPageSelected(this.c);
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.a;
        if (fragmentHomeLivePagerBinding == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding = null;
        }
        fragmentHomeLivePagerBinding.vpHomeContent.setCurrentItem(this.c);
        CountryInfo countryInfoComparisonCountryInfo = getMvpPresenter().comparisonCountryInfo(userInfo.getCountryInfo());
        if (countryInfoComparisonCountryInfo == null) {
            return;
        }
        I3(countryInfoComparisonCountryInfo);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        this.f = null;
        super.onDestroyView();
    }

    public void onFindViews() {
        super.onFindViews();
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.a;
        if (fragmentHomeLivePagerBinding == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding = null;
        }
        fragmentHomeLivePagerBinding.themeHead.setPreview(this.k);
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetHomeRoomTagListResult(List list) {
        if (H5().isEmpty()) {
            I5(list);
            return;
        }
        if (list == null || list.isEmpty()) {
            J5(this, null, 1, null);
        } else {
            if (H5().size() - 3 == list.size()) {
                return;
            }
            I5(list);
        }
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onGetLetterList(List<LetterInfo> list) {
        if (this.k) {
            this.j = null;
            return;
        }
        if (!getUserVisibleHint()) {
            this.j = list;
            return;
        }
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                LetterDialog.a aVar = LetterDialog.l;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                kotlin.q qVar = kotlin.q.a;
                showDialogFragment((DialogFragment) aVar.a(arrayList));
            }
        }
        this.j = null;
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onGetPopUpBanner(List<BannerInfo> list) {
        if (this.k) {
            this.i = null;
            return;
        }
        if (!getUserVisibleHint()) {
            this.i = list;
            return;
        }
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                AdBannerDialog.a aVar = AdBannerDialog.g;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                kotlin.q qVar = kotlin.q.a;
                showDialogFragment((DialogFragment) aVar.a(arrayList));
            }
        }
        this.i = null;
    }

    public void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        Collection collection = this.i;
        if (collection != null) {
            if (collection.isEmpty()) {
                collection = null;
            }
            if (collection != null) {
                AdBannerDialog.a aVar = AdBannerDialog.g;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(collection);
                kotlin.q qVar = kotlin.q.a;
                showDialogFragment((DialogFragment) aVar.a(arrayList));
                this.i = null;
            }
        }
        Collection collection2 = this.j;
        if (collection2 != null) {
            if (collection2.isEmpty()) {
                collection2 = null;
            }
            if (collection2 != null) {
                LetterDialog.a aVar2 = LetterDialog.l;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(collection2);
                kotlin.q qVar2 = kotlin.q.a;
                showDialogFragment((DialogFragment) aVar2.a(arrayList2));
                this.j = null;
            }
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        this.h = bundle != null ? (CountryInfo) bundle.getParcelable("NATION_COUNTRY") : null;
        this.k = bundle != null ? bundle.getBoolean("IS_PREVIEW", false) : false;
    }

    @CoreEvent(coreClientClass = InitCoreClient.class)
    public final void onInitHomeTabsResult() {
        onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        if (InitModel.n().s() == 0) {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        } else {
            onGetHomeRoomTagListResult(DemoCache.getHomeRoomTagList());
        }
    }

    public void onSetListener() {
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding = this.a;
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding2 = null;
        if (fragmentHomeLivePagerBinding == null) {
            r.z("_binding");
            fragmentHomeLivePagerBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentHomeLivePagerBinding.userScanIv;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new b(appCompatImageView, 500L, this));
        }
        FragmentHomeLivePagerBinding fragmentHomeLivePagerBinding3 = this.a;
        if (fragmentHomeLivePagerBinding3 == null) {
            r.z("_binding");
        } else {
            fragmentHomeLivePagerBinding2 = fragmentHomeLivePagerBinding3;
        }
        AppCompatImageView appCompatImageView2 = fragmentHomeLivePagerBinding2.ivStartLive;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new c(appCompatImageView2, 500L, this));
        }
    }
}