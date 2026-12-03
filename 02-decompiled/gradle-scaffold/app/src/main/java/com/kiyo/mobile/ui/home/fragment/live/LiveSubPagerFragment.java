package com.kiyo.mobile.ui.home.fragment.live;

import a8.c;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import com.google.android.material.appbar.AppBarLayout;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.home.activity.RankListActivity;
import com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter;
import com.kiyo.mobile.ui.home.widget.RankTopThreeCard;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.FragmentHomePopularPagerBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.VideoRoomTagInfo;
import com.tongdaxing.xchat_core.bean.home.BannerInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.HomeTopInfo;
import com.zhpan.bannerview.BannerViewPager;
import com.zhpan.bannerview.a;
import d8.b;
import e9.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import n5.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/ui/home/adpater/h;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LiveSubPagerFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.kiyo.mobile.ui.home.adpater.h {
    public static final com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment$a i;
    private com.tongdaxing.erban.databinding.FragmentHomePopularPagerBinding a;
    private final kotlin.f b;
    private final kotlin.f c;
    private d8.b d;
    private n5.b e;
    private com.kiyo.mobile.ui.home.adpater.HomeSubMagicIndicatorAdapter f;
    private final kotlin.f g;
    private int h;

    static {
        LiveSubPagerFragment$a v0 = new LiveSubPagerFragment$a(0);
        LiveSubPagerFragment.i = v0;
    }

    public LiveSubPagerFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LiveSubPagerFragment$tabs$2.INSTANCE);
        this.b = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, LiveSubPagerFragment$fragments$2.INSTANCE);
        this.c = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, LiveSubPagerFragment$bannerViewPagerAdapter$2.INSTANCE);
        this.g = v0;
    }

    public static void P3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, android.view.View p1) {
        LiveSubPagerFragment.c4(p0, p1);
    }

    public static void Q3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, java.util.List p1, android.view.View p2, int p3) {
        LiveSubPagerFragment.i4(p0, p1, p2, p3);
    }

    public static void R3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        LiveSubPagerFragment.a4(p0);
    }

    public static void S3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        LiveSubPagerFragment.f4(p0);
    }

    public static void T3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, com.google.android.material.appbar.AppBarLayout p1, int p2) {
        LiveSubPagerFragment.Z3(p0, p1, p2);
    }

    public static void U3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, android.view.View p1) {
        LiveSubPagerFragment.b4(p0, p1);
    }

    private final void V3(java.util.List p0, int p1) {
        if (p0 != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if ((v0 ^ 1) != 0) {
                if (p1 >= 0) {
                    int v0 = p0.size();
                    if (p1 < v0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        Object p0 = 0.get(p1);
                        if (((BannerInfo) p0) != 0) {
                            b.c("click_banner");
                            String p1 = ((BannerInfo) p0).getSkipUri();
                            if (p1 != 0) {
                                t.c(p1);
                                int v0 = p1.length();
                                if (v0 > 0) {
                                } else {
                                }
                                if (0 != 0) {
                                }
                                if (p1 != 0) {
                                int p0 = ((BannerInfo) p0).getSkipType();
                                if (p0 != 2) {
                                if (p0 == 3) { /* -> :cond_70 */ }
                                if (p0 == 5) { /* -> :cond_53 */ }
                                boolean p0 = TextUtils.isDigitsOnly(p1);
                                if (p0 == 0) { /* -> :cond_97 */ }
                                t.e(this.mContext, "mContext");
                                t.c(p1);
                                long v5 = Long.parseLong(p1);
                                p.n(this.mContext, v5, v6, 6, 0, 0, 0, 56, 0);
                                t.e(this.mContext, "mContext");
                                CommonWebViewActivity.x.b(this.mContext, p1);
                                } else {
                                boolean p0 = TextUtils.isDigitsOnly(p1);
                                if (p0 == 0) { /* -> :cond_97 */ }
                                t.e(this.mContext, "mContext");
                                t.c(p1);
                                long v5 = Long.parseLong(p1);
                                p.n(this.mContext, v5, v6, 3, 0, 0, 0, 56, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final com.zhpan.bannerview.a W3() {
        Object v0 = this.g.getValue();
        return ((a) v0);
    }

    private final java.util.ArrayList X3() {
        Object v0 = this.c.getValue();
        return ((ArrayList) v0);
    }

    private final java.util.ArrayList Y3() {
        Object v0 = this.b.getValue();
        return ((ArrayList) v0);
    }

    private static final void Z3(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, com.google.android.material.appbar.AppBarLayout p1, int p2) {
        t.f(p0, "this$0");
        if (p2 == 0) {
            if (p0.a == 0) {
                t.x("_binding");
            } else {
            }
            p0.a.refreshView.setEnabled(1);
        } else {
            if (p0.a.refreshView.a == 0) {
                t.x("_binding");
            }
            boolean p2 = 1.refreshView.isEnabled();
            if (p2 != 0) {
                if (p0.a.refreshView.a == 0) {
                    t.x("_binding");
                } else {
                }
                p0.a.refreshView.a.refreshView.setEnabled(0);
            }
        }
    }

    private static final void a4(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        ((HomePresenter) p0).getHomeTopInfo();
    }

    private static final void b4(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        Context p0 = p0.requireContext();
        t.e(p0, "requireContext(...)");
        RankListActivity.h.a(p0, 2);
    }

    private static final void c4(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        Context p0 = p0.requireContext();
        t.e(p0, "requireContext(...)");
        RankListActivity.h.a(p0, 1);
    }

    private final boolean d4(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                return 0;
            }
            ArrayList v0 = this.Y3();
            int v0 = v0.size();
            int v3 = p0.size();
            if (v0 != v3) {
                return 1;
            }
            int v0 = p0.size();
            if (0 < v0) {
                ArrayList v4 = this.Y3();
                Object v4 = v4.get(0);
                int v4 = ((TabInfo) v4).getId();
                Object v5 = p0.get(0);
                int v5 = ((VideoRoomTagInfo) v5).getId();
                if (v4 != v5) {
                    return 1;
                }
                ArrayList v4 = this.Y3();
                Object v4 = v4.get(0);
                String v4 = ((TabInfo) v4).getName();
                Object v5 = p0.get(0);
                String v5 = ((VideoRoomTagInfo) v5).getName();
                boolean v4 = t.a(v4, v5);
                if (v4 == 0) {
                    return 1;
                }
                // loop back -> :goto_28
            }
            return 0;
        }
    }

    private final void e4(java.util.List p0, java.util.List p1) {
        boolean v0 = this.d4(p0);
        if (v0 == 0) {
            ArrayList p0 = this.X3();
            Iterator p0 = p0.iterator();
            boolean v0 = p0.hasNext();
            if (v0 != 0) {
                Object v0 = p0.next();
                ((LivePagerSubRoomListFragment) v0).o4(p1);
                // loop back -> :goto_11
            }
            ArrayList p0 = this.X3();
            if (this.a == 0) {
                t.x("_binding");
            } else {
            }
            int p1 = this.a.vpContent.getCurrentItem();
            Object p0 = s.O(p0, p1);
            if (((LivePagerSubRoomListFragment) p0) != 0) {
                ((LivePagerSubRoomListFragment) p0).m2();
            }
            return;
        }
        ArrayList v0 = this.Y3();
        v0.clear();
        ArrayList v0 = this.X3();
        v0.clear();
        if (((LivePagerSubRoomListFragment) p0) != 0) {
            Iterator p0 = ((Iterable) ((LivePagerSubRoomListFragment) p0)).iterator();
            boolean v0 = p0.hasNext();
            if (v0 != 0) {
                Object v0 = p0.next();
                ArrayList v3 = this.Y3();
                int v5 = ((VideoRoomTagInfo) v0).getId();
                String v0 = ((VideoRoomTagInfo) v0).getName();
                TabInfo v4 = new TabInfo(v5, v0);
                v3.add(v4);
                // loop back -> :goto_56
            }
        }
        ArrayList p0 = this.Y3();
        Iterator p0 = p0.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            ArrayList v3 = this.X3();
            int v0 = ((TabInfo) v0).getId();
            LivePagerSubRoomListFragment v0 = LivePagerSubRoomListFragment.k.a(v0);
            b v4 = new b(this);
            v0.p4(v4);
            v0.o4(p1);
            v3.add(v0);
            // loop back -> :goto_7f
        }
        t.e(this.mContext, "mContext");
        ArrayList v0 = this.Y3();
        HomeSubMagicIndicatorAdapter p0 = new HomeSubMagicIndicatorAdapter(this.mContext, v0);
        p0.o(this);
        this.f = p0;
        b p0 = new b(this.mContext);
        if (this.f == 0) {
            t.x("homeMagicIndicatorAdapter");
        }
        p0.setAdapter(this.a);
        this.d = p0;
        if (this.a == 0) {
            t.x("_binding");
        }
        this.a.miHomeIndicator.setNavigator(this.d);
        if (this.e != 0) {
            this.e.notifyDataSetChanged();
        } else {
            FragmentManager p1 = this.getChildFragmentManager();
            ArrayList v0 = this.X3();
            b p0 = new b(p1, v0);
            this.e = p0;
            if (this.a == 0) {
                t.x("_binding");
            }
            this.a.vpContent.setAdapter(this.e);
        }
        if (this.a == 0) {
            t.x("_binding");
        }
        ArrayList p1 = this.Y3();
        int p1 = p1.size();
        this.a.vpContent.setOffscreenPageLimit(p1);
        if (this.a == 0) {
            t.x("_binding");
        }
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        c.a(this.a.miHomeIndicator, this.a.vpContent);
    }

    private static final void f4(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0) {
        t.f(p0, "this$0");
        if (p0.a == 0) {
            t.x("_binding");
        }
        0.refreshView.setRefreshing(0);
    }

    private final void g4(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        if (p0 != 0) {
            if (this.a == 0) {
                t.x("_binding");
            }
            List v3 = p0.getWealthRankVoList();
            0.rttcWealth.k(v3);
            if (this.a == 0) {
                t.x("_binding");
            }
            List v2 = p0.getCharmRankVoList();
            0.rttcCharm.k(v2);
        }
        if (p0 != 0) {
            List v0 = p0.getBannerList();
        }
        this.h4(v0);
    }

    private final void h4(java.util.List p0) {
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                if (this.a == 0) {
                    t.x("_binding");
                } else {
                }
                c.i(this.a.bannerView);
                return;
            }
            if (this.a == 0) {
                t.x("_binding");
            }
            c.n(this.a.bannerView);
            if (this.a == 0) {
                t.x("_binding");
            } else {
            }
            t.d(this.a.bannerView, "null cannot be cast to non-null type com.zhpan.bannerview.BannerViewPager<com.tongdaxing.xchat_core.bean.home.BannerInfo>");
            a v1 = this.W3();
            this.a.bannerView.D(v1);
            c v1 = new c(this, this.a.bannerView);
            this.a.bannerView.H(v1);
            Context v1 = this.requireContext();
            t.e(v1, "requireContext(...)");
            boolean v1 = f.a(v1);
            this.a.bannerView.I(v1);
            Lifecycle v1 = this.getLifecycle();
            this.a.bannerView.G(v1);
            this.a.bannerView.g(this.a.bannerView);
        }
    }

    private static final void i4(com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment p0, java.util.List p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        p0.V3(p1, p3);
    }

    public void c(int p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.vpContent.setCurrentItem(p0);
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentHomePopularPagerBinding p0 = FragmentHomePopularPagerBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void e() {
        return;
    }

    public int getRootLayoutId() {
        return R.layout.fragment_home_popular_pager;
    }

    public void initiate() {
        this.initiate();
        Bundle v0 = this.getArguments();
        if (v0 != 0) {
            int v0 = v0.getInt("TAG_ID");
        } else {
        }
        this.h = 0;
        if (this.a == 0) {
            t.x("_binding");
        }
        d v3 = new d(this);
        0.appbarView.addOnOffsetChangedListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        e v3 = new e(this);
        0.refreshView.setOnRefreshListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        f v3 = new f(this);
        0.rttcWealth.setOnClickListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        g v1 = new g(this);
        this.a.rttcCharm.setOnClickListener(v1);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((HomePresenter) v0).getHomeTopInfo();
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        this.g4(p0);
        List v0 = DemoCache.getHomeSubRoomTagList(this.h);
        if (p0 != 0) {
            List p0 = p0.getMiddleBannerList();
        } else {
        }
        this.e4(v0, 0);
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

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: LiveSubPagerFragment$a ===
    // Source file: SourceFile
    public final class LiveSubPagerFragment$a {
        private LiveSubPagerFragment$a() {
            super();
        }

        public LiveSubPagerFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LiveSubPagerFragment a(int p0) {
            LiveSubPagerFragment v0 = new LiveSubPagerFragment();
            Bundle v1 = new Bundle();
            v1.putInt("TAG_ID", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
