package com.kiyo.mobile.ui.home.fragment.live;

import a8.c;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import com.blankj.utilcode.util.d0;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter;
import com.kiyo.mobile.ui.home.dialog.RoomContinentsListDialog;
import com.kiyo.mobile.ui.search.SearchActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.FragmentHomeLivePagerBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import d8.b;
import e9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import n5.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/ui/home/adpater/f;Lcom/kiyo/mobile/ui/home/fragment/live/a;Lcom/kiyo/mobile/ui/home/dialog/f;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LivePagerFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.kiyo.mobile.ui.home.adpater.f, com.kiyo.mobile.ui.home.fragment.live.a, com.kiyo.mobile.ui.home.dialog.f {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment$a i;
    private com.tongdaxing.erban.databinding.FragmentHomeLivePagerBinding a;
    private d8.b b;
    private int c;
    private final kotlin.f d;
    private final kotlin.f e;
    private n5.b f;
    private com.kiyo.mobile.ui.home.adpater.HomeMagicIndicatorAdapter g;
    private com.tongdaxing.xchat_core.bean.home.CountryInfo h;

    static {
        LivePagerFragment$a v0 = new LivePagerFragment$a(0);
        LivePagerFragment.i = v0;
    }

    public LivePagerFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LivePagerFragment$fragments$2.INSTANCE);
        this.d = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, LivePagerFragment$tabs$2.INSTANCE);
        this.e = v0;
    }

    public static final android.content.Context P3(com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment p0) {
        return p0.mContext;
    }

    private final void Q3(java.util.List p0) {
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            boolean v1 = k.s("google", "huawei", 1);
            if (v1 != 0) {
                int v1 = ((VideoRoomTagInfo) v0).getId();
                if (v1 == 20) {
                    // loop back -> :goto_4
                }
            }
            int v1 = ((VideoRoomTagInfo) v0).getId();
            if (v1 == 24) {
                return;
            }
            int v2 = ((VideoRoomTagInfo) v0).getId();
            String v0 = ((VideoRoomTagInfo) v0).getName();
            TabInfo v1 = new TabInfo(v2, v0);
            ArrayList v0 = this.S3();
            v0.add(v1);
            // loop back -> :goto_4
        }
    }

    private final java.util.ArrayList R3() {
        Object v0 = this.d.getValue();
        return ((ArrayList) v0);
    }

    private final java.util.ArrayList S3() {
        Object v0 = this.e.getValue();
        return ((ArrayList) v0);
    }

    private final void T3(java.util.List p0) {
        ArrayList v0 = this.S3();
        v0.clear();
        ArrayList v0 = this.R3();
        v0.clear();
        if (this.h == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            CountryInfo v0 = ((HomePresenter) v0).getUserCountryInfo();
        }
        ArrayList v1 = this.S3();
        String v3 = this.getString(R.string.attention);
        TabInfo v2 = new TabInfo(0, v3);
        v1.add(v2);
        String v3 = this.getString(R.string.hot_room);
        TabInfo v2 = new TabInfo(24, v3);
        v1.add(v2);
        Context v3 = this.requireContext();
        String v3 = v0.getCountryNameStr(v3);
        TabInfo v2 = new TabInfo(-1, v3);
        v1.add(v2);
        if (((Collection) p0) != 0) {
            boolean v2 = ((Collection) p0).isEmpty();
            if (v2 != 0) {
            }
            if (1 != 0) {
                String v2 = this.getString(R.string.chat_room);
                TabInfo p0 = new TabInfo(15, v2);
                v1.add(p0);
            } else {
                this.Q3(p0);
            }
            ArrayList p0 = this.S3();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                int v2 = ((TabInfo) v1).getId();
                if (v2 != -1) {
                    if (v2 != 0) {
                        if (v2 != 24) {
                            ArrayList v2 = this.R3();
                            int v1 = ((TabInfo) v1).getId();
                            LivePagerTagStreamFragment v1 = LivePagerTagStreamFragment.h.a(v1);
                            v2.add(v1);
                            // loop back -> :goto_7e
                        }
                        ArrayList v2 = this.R3();
                        int v1 = v1.getId();
                        LiveSubPagerFragment v1 = LiveSubPagerFragment.i.a(v1);
                        v2.add(v1);
                        // loop back -> :goto_7e
                    }
                    ArrayList v1 = this.R3();
                    LivePagerAttentionStreamFragment v2 = LivePagerAttentionStreamFragment.g.a();
                    v1.add(v2);
                    // loop back -> :goto_7e
                }
                ArrayList v1 = this.R3();
                LivePagerNationStreamFragment v2 = LivePagerNationStreamFragment.h.a(v0);
                v1.add(v2);
                // loop back -> :goto_7e
            }
            t.e(this.mContext, "mContext");
            ArrayList v1 = this.S3();
            HomeMagicIndicatorAdapter p0 = new HomeMagicIndicatorAdapter(this.mContext, v1);
            p0.r(this);
            this.g = p0;
            b p0 = new b(this.mContext);
            if (this.g == 0) {
                t.x("homeMagicIndicatorAdapter");
            }
            p0.setAdapter(0);
            this.b = p0;
            if (this.a == 0) {
                t.x("_binding");
            }
            0.miHomeIndicator.setNavigator(this.b);
            if (this.f != 0) {
                this.f.notifyDataSetChanged();
            } else {
                FragmentManager v2 = this.getChildFragmentManager();
                ArrayList v4 = this.R3();
                b p0 = new b(v2, v4);
                this.f = p0;
                if (this.a == 0) {
                    t.x("_binding");
                }
                0.vpHomeContent.setAdapter(this.f);
            }
            if (this.a == 0) {
                t.x("_binding");
            }
            ArrayList v2 = this.S3();
            int v2 = v2.size();
            0.vpHomeContent.setOffscreenPageLimit(v2);
            if (this.a == 0) {
                t.x("_binding");
            }
            if (this.a == 0) {
                t.x("_binding");
            }
            c.a(0.miHomeIndicator, 0.vpHomeContent);
            if (this.a == 0) {
                t.x("_binding");
            } else {
            }
            this.a.vpHomeContent.setCurrentItem(1, 1);
            this.c = 1;
        }
    }

    static void U3(com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment p0, java.util.List p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.T3(0);
    }

    public void B2() {
        InitModel v0 = InitModel.n();
        v0.q();
    }

    public void X0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "countryInfo");
        if (this.g == 0) {
            return;
        }
        Bundle v0 = new Bundle();
        v0.putParcelable("NATION_COUNTRY", p0);
        this.setArguments(v0);
        if (this.g == 0) {
            t.x("homeMagicIndicatorAdapter");
        }
        Context v1 = this.getContext();
        0.p(v1, p0);
        ArrayList v0 = this.R3();
        if (v0 != 0) {
            boolean v0 = v0.isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                ArrayList v0 = this.R3();
                int v0 = v0.size();
                if (v0 < 3) {
                } else {
                    ArrayList v0 = this.R3();
                    Object v0 = v0.get(2);
                    if (((Fragment) v0) == 0) {
                        return;
                    }
                    if ((((Fragment) v0) instanceof LivePagerNationStreamFragment) != 0) {
                        ((LivePagerNationStreamFragment) ((Fragment) v0)).m4(p0);
                    }
                }
            }
        }
    }

    public void c(int p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.vpHomeContent.setCurrentItem(p0);
        this.c = p0;
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentHomeLivePagerBinding p0 = FragmentHomeLivePagerBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void e() {
        RoomContinentsListDialog v0 = RoomContinentsListDialog.j.a();
        v0.i4(this);
        this.showDialogFragment(v0);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_home_live_pager;
    }

    public void initiate() {
        if (this.a == 0) {
            t.x("_binding");
        }
        Application v1 = d0.a();
        int v1 = DisplayUtils.getStatusBarH(v1);
        0.glBar.setGuidelineBegin(v1);
        t.e(this.mContext, "mContext");
        BranchTrackManager.createViewItemsEvent(this.mContext);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onCurrentUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 == 0) {
            return;
        }
        if (this.b != 0) {
            this.b.onPageSelected(this.c);
        }
        if (this.a == 0) {
            t.x("_binding");
        }
        0.vpHomeContent.setCurrentItem(this.c);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        CountryInfo p0 = p0.getCountryInfo();
        CountryInfo p0 = ((HomePresenter) v0).comparisonCountryInfo(p0);
        if (p0 == 0) {
            return;
        }
        this.X0(p0);
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        ArrayList v0 = this.S3();
        boolean v0 = v0.isEmpty();
        if (v0 != 0) {
            this.T3(p0);
        } else {
            if (((Collection) p0) != 0) {
                boolean v0 = ((Collection) p0).isEmpty();
                if (v0 != 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    LivePagerFragment.U3(this, 0, 1, 0);
                } else {
                    ArrayList v0 = this.S3();
                    int v0 = v0.size();
                    int v1 = 0.size();
                    if ((v0 + -3) == v1) {
                        return;
                    }
                    this.T3(0);
                }
            }
        }
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        a.c(this, p0);
    }

    public void onGetTagVideoRoomListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        this.onInitArguments(p0);
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelable("NATION_COUNTRY");
        } else {
        }
        this.h = 0;
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/bean/initial/InitCoreClient;")
    public final void onInitHomeTabsResult() {
        List v0 = DemoCache.getHomeRoomTagList();
        this.onGetHomeRoomTagListResult(v0);
    }

    protected void onLazyLoadData() {
        InitModel v0 = InitModel.n();
        int v0 = v0.r();
        if (v0 == 0) {
            List v0 = DemoCache.getHomeRoomTagList();
            this.onGetHomeRoomTagListResult(v0);
        } else {
            List v0 = DemoCache.getHomeRoomTagList();
            this.onGetHomeRoomTagListResult(v0);
        }
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    public void onSetListener() {
        if (this.a == 0) {
            t.x("_binding");
        }
        if (0.userScanIv != 0) {
            LivePagerFragment$b v5 = new LivePagerFragment$b(0.userScanIv, 500, v4, this);
            0.userScanIv.setOnClickListener(v5);
        }
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        if (this.a.ivStartLive != 0) {
            LivePagerFragment$c v1 = new LivePagerFragment$c(this.a.ivStartLive, 500, v4, this);
            this.a.ivStartLive.setOnClickListener(v1);
        }
    }

    // === Inner / Anonymous Class: LivePagerFragment$a ===
    // Source file: SourceFile
    public final class LivePagerFragment$a {
        private LivePagerFragment$a() {
            super();
        }

        public LivePagerFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment a() {
            LivePagerFragment v0 = new LivePagerFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: LivePagerFragment$b ===
    // Source file: SourceFile
    public final class LivePagerFragment$b implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment c;

        public LivePagerFragment$b(android.view.View p0, long p1, com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            Context v0 = LivePagerFragment.P3(this.c);
            t.e(v0, "access$getMContext$p$s1662738823(...)");
            SearchActivity.f.a(v0);
            LivePagerFragment$b$a v2 = new LivePagerFragment$b$a(this.a);
            this.a.postDelayed(v2, this.b, "access$getMContext$p$s1662738823(...)");
        }

    }

    // === Inner / Anonymous Class: LivePagerFragment$b$a ===
    // Source file: SourceFile
    public final class LivePagerFragment$b$a implements Runnable {
        final android.view.View a;

        public LivePagerFragment$b$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: LivePagerFragment$c ===
    // Source file: SourceFile
    public final class LivePagerFragment$c implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment c;

        public LivePagerFragment$c(android.view.View p0, long p1, com.kiyo.mobile.ui.home.fragment.live.LivePagerFragment p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            FragmentActivity p0 = this.c.getActivity();
            if ((p0 instanceof MainActivity) != 0) {
            } else {
            }
            if (0 != 0) {
                0.w1();
            }
            LivePagerFragment$c$a v2 = new LivePagerFragment$c$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: LivePagerFragment$c$a ===
    // Source file: SourceFile
    public final class LivePagerFragment$c$a implements Runnable {
        final android.view.View a;

        public LivePagerFragment$c$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }
}
