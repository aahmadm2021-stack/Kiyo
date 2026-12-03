package com.kiyo.mobile.ui.home.activity;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rank.RankListPresenter;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.home.adpater.RankContributeAreaAdapter;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment;
import com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment;
import com.kiyo.mobile.ui.home.widget.CountdownTimerSupportHelper;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.TopCropImageView;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.ActivityRankContributeListBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import d8.b;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.b;
import n5.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rank/RankListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/ui/home/adpater/c$a;
@b("Lcom/kiyo/mobile/presenter/rank/RankListPresenter;")
public final class RankListActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.rankinglist.IRankingListView, com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.home.activity.RankListActivity$a h;
    private com.tongdaxing.erban.databinding.ActivityRankContributeListBinding a;
    private int b;
    private com.tongdaxing.xchat_core.bean.rank.RankRegionInfo c;
    private java.util.List d;
    private final kotlin.f e;
    private final kotlin.f f;
    private final kotlin.f g;

    static {
        RankListActivity$a v0 = new RankListActivity$a(0);
        RankListActivity.h = v0;
    }

    public RankListActivity() {
        super();
        RankListActivity$areasEasyPopup$2 v0 = new RankListActivity$areasEasyPopup$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
        RankListActivity$rankContributeAreaAdapter$2 v0 = new RankListActivity$rankContributeAreaAdapter$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
        RankListActivity$tabs$2 v0 = new RankListActivity$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.g = v0;
    }

    public static final void C1(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        p0.d2();
    }

    public static final void E1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p1) {
        p0.f2(p1);
    }

    public static final void F1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, int p1) {
        p0.b = p1;
    }

    private final void H1(boolean p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        new float[][2][0] = 1127481344;
        if (p0 != 0) {
        }
        new float[][2][1] = 1127481344;
        ObjectAnimator p0 = ObjectAnimator.ofFloat(0.ivFlip, "rotation", new float[][2]);
        p0.setDuration(200, new float[][2]);
        p0.start();
    }

    private final void I1() {
        if (Constants.rankAreaList != 0) {
            boolean v2 = ((Collection) Constants.rankAreaList).isEmpty();
            if ((v2 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                this.h2();
            }
        }
        if (v.a == 0) {
            i v0 = this.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((RankListPresenter) v0).getRankAreaList();
        }
    }

    private final ka.a K1() {
        Object v0 = this.e.getValue();
        return ((a) v0);
    }

    private final int L1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((RankListPresenter) v0).isGuildManager();
        if (this.a == 0) {
            t.x("_binding");
        }
        int v1 = 0.viewPager.getCurrentItem();
        if (v1 != 0) {
            if (v1 != 1) {
                if (v1 != 2) {
                    if (v1 != 3) {
                    } else {
                        if (v0 == 0) { /* -> :cond_28 */ }
                        if (v0 != 0) {
                            // loop back -> :goto_28
                        }
                        if (v0 == 0) { /* -> :cond_28 */ }
                        if (v0 != 0) {
                        }
                    }
                    return 4;
                }
            }
        }
    }

    private final java.util.List M1() {
        if (((Collection) this.d) != 0) {
            boolean v0 = ((Collection) this.d).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                AbstractMvpPresenter v2 = this.getMvpPresenter();
                boolean v2 = ((RankListPresenter) v2).isGuildManager();
                if (v2 != 0) {
                } else {
                }
                ArrayList v0 = new ArrayList(5);
                RankListFragment v3 = RankListFragment.g.a(2);
                v0.add(v3);
                RankListFragment v1 = RankListFragment.g.a(1);
                v0.add(v1);
                RankListFragment v1 = RankListFragment.g.a(12);
                v0.add(v1);
                GameListFragment v1 = GameListFragment.f.a();
                v0.add(v1);
                this.d = v0;
            }
            t.c(this.d);
            return this.d;
        }
    }

    private final com.kiyo.mobile.ui.home.adpater.RankContributeAreaAdapter N1() {
        Object v0 = this.f.getValue();
        return ((RankContributeAreaAdapter) v0);
    }

    private final java.util.List P1() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final void Q1() {
        try {
            Object v2 = b.a("last_click_rank_area", "");
            t.d(v2, "null cannot be cast to non-null type kotlin.String");
            Object v2 = JsonParser.fromJson(((String) v2), RankRegionInfo.class);
            this.c = ((RankRegionInfo) v2);
            if (((RankRegionInfo) v2) != 0) {
                if (this.a == 0) {
                    t.x("_binding");
                }
                String v2 = ((RankRegionInfo) v2).getName();
                0.tvAreaName.setText(v2);
            }
        }
        catch (Exception e) {
            if (this.c == 0) {
                String v3 = this.getString(R.string.global);
                RankRegionInfo v2 = new RankRegionInfo(-1, v3);
                this.c = v2;
            }
            if (this.a == 0) {
                t.x("_binding");
            }
            a v3 = new a(this);
            0.tvAreaName.setOnClickListener(v3);
            if (this.a == 0) {
                t.x("_binding");
            }
            b v3 = new b(this);
            0.ivFlip.setOnClickListener(v3);
            if (this.a == 0) {
                t.x("_binding");
            }
            c v3 = new c(this);
            0.ivReward.setOnClickListener(v3);
            if (this.a == 0) {
                t.x("_binding");
            }
            d v3 = new d(this);
            0.tvReward.setOnClickListener(v3);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivBg.setImageResource(R.mipmap.bg_rank_wealth);
            if (this.a == 0) {
                t.x("_binding");
            }
            e v3 = new e(this);
            0.imageBack.setOnClickListener(v3);
            List v3 = this.P1();
            c v2 = new c(v3);
            v2.p(this);
            v2.o(R.color.white_alpha_50);
            v2.s(Typeface.DEFAULT_BOLD);
            v2.j(R.color.white);
            v2.q(R.color.white);
            v2.k(1102053376);
            v2.n(1065353216);
            v2.m(1098907648);
            v2.l(1082130432);
            v2.r(16);
            b v3 = new b(this);
            v3.setAdapter(v2);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.magicIndicator.setNavigator(v3);
            if (this.a == 0) {
                t.x("_binding");
            } else {
            }
            RankListActivity$b v1 = new RankListActivity$b(this);
            this.a.viewPager.addOnPageChangeListener(v1);
            FragmentManager v2 = this.getSupportFragmentManager();
            List v3 = this.M1();
            b v1 = new b(v2, v3);
            this.a.viewPager.setAdapter(v1);
            List v1 = this.P1();
            int v1 = v1.size();
            this.a.viewPager.setOffscreenPageLimit(v1);
            Intent v1 = this.getIntent();
            int v1 = v1.getIntExtra("type", 0);
            if (v1 != 1) {
                if (v1 != 2) {
                    if (v1 != 5) {
                        if (v1 != 12) {
                        } else {
                        }
                        this.a.viewPager.setCurrentItem(2);
                        this.d2();
                    }
                }
            }
        }
    }

    private static final void U1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.I1();
    }

    private static final void V1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.I1();
    }

    private static final void W1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_reward");
        String v0 = BaseUrl.buildRankListRule();
        CommonWebViewActivity.x.b(p0, v0);
    }

    private static final void Y1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("click_reward");
        String v0 = BaseUrl.buildRankListRule();
        CommonWebViewActivity.x.b(p0, v0);
    }

    private static final void a2(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private final void d2() {
        int v0 = this.L1();
        if (v0 != 1) {
            if (v0 != 2) {
                if (v0 != 4) {
                    if (v0 != 5) {
                        if (v0 != 12) {
                        } else {
                        }
                        int v2 = "click_charm".length();
                        if (v2 == 0) {
                        } else {
                        }
                        if (0 != 0) {
                            return;
                        }
                        b.c("click_charm");
                    }
                }
            }
        }
    }

    private final void f2(com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p0) {
        if (this.c != 0) {
            int v3 = p0.getRankRegion();
            int v0 = this.c.getRankRegion();
            if (v3 == v0) {
            }
        }
        if (1 != 0) {
            return;
        }
        String v0 = JsonParser.toJson(p0);
        t.e(v0, "toJson(...)");
        b.b("last_click_rank_area", v0);
        this.c = p0;
        if (this.a == 0) {
            t.x("_binding");
        }
        String v3 = p0.getName();
        0.tvAreaName.setText(v3);
        if (this.d != 0) {
            boolean v3 = ((Collection) this.d).isEmpty();
            if ((1 ^ v3) != 0) {
            } else {
            }
            if (0 != 0) {
                Iterator v0 = 0.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    if ((((Fragment) v1) instanceof RankListFragment) != 0) {
                    } else {
                    }
                    if (0 == 0) { /* -> :cond_4e */ }
                    int v3 = this.L1();
                    0.e4(p0, v3);
                    // loop back -> :goto_4e
                }
            }
        }
    }

    private final void h2() {
        this.H1(1);
        a v1 = this.K1();
        if (this.a == 0) {
            t.x("_binding");
        }
        boolean v0 = f.a(this);
        if (v0 != 0) {
        } else {
        }
        boolean v0 = f.a(this);
        if (v0 != 0) {
        } else {
        }
        v1.K(0.tvAreaName, 2, 4, 40, 20);
    }

    public static void l1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        RankListActivity.a2(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        RankListActivity.U1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        RankListActivity.W1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        RankListActivity.V1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, android.view.View p1) {
        RankListActivity.Y1(p0, p1);
    }

    public static final void r1(com.kiyo.mobile.ui.home.activity.RankListActivity p0, boolean p1) {
        p0.H1(p1);
    }

    public static final ka.a s1(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        a p0 = p0.K1();
        return p0;
    }

    public static final int t1(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        return p0.b;
    }

    public static final com.kiyo.mobile.ui.home.adpater.RankContributeAreaAdapter u1(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        RankContributeAreaAdapter p0 = p0.N1();
        return p0;
    }

    public static final com.tongdaxing.erban.databinding.ActivityRankContributeListBinding w1(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
        return p0.a;
    }

    public final com.tongdaxing.xchat_core.bean.rank.RankRegionInfo O1() {
        return this.c;
    }

    public void a(int p0) {
        if (this.a == 0) {
            t.x("_binding");
        }
        0.viewPager.setCurrentItem(p0);
        this.d2();
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityRankContributeListBinding p0 = ActivityRankContributeListBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        CountdownTimerSupportHelper.a.c();
        this.Q1();
    }

    protected void onDestroy() {
        CountdownTimerSupportHelper.a.d();
        this.onDestroy();
    }

    public void onGetAudioRoomRankingListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetRankAreaListResult() {
        this.h2();
    }

    public void onGetVideoRankListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: RankListActivity$a ===
    // Source file: SourceFile
    public final class RankListActivity$a {
        private RankListActivity$a() {
            super();
        }

        public RankListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, int p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RankListActivity.class);
            v0.putExtra("type", p1);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: RankListActivity$b ===
    // Source file: SourceFile
    public final class RankListActivity$b implements androidx.viewpager.widget.ViewPager$j {
        final com.kiyo.mobile.ui.home.activity.RankListActivity a;

        RankListActivity$b(com.kiyo.mobile.ui.home.activity.RankListActivity p0) {
            this.a = p0;
            super();
        }

        public void onPageScrollStateChanged(int p0) {
            ActivityRankContributeListBinding v0 = RankListActivity.w1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.a(p0);
        }

        public void onPageScrolled(int p0, float p1, int p2) {
            ActivityRankContributeListBinding v0 = RankListActivity.w1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.b(p0, p1, p2);
        }

        public void onPageSelected(int p0) {
            RankListActivity.C1(this.a);
            ActivityRankContributeListBinding v0 = RankListActivity.w1(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.c(p0);
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 != 2) {
                        if (p0 != 3) {
                        } else {
                            ActivityRankContributeListBinding p0 = RankListActivity.w1(this.a);
                            if (p0 == 0) {
                                t.x("_binding");
                            } else {
                            }
                            p0.ivBg.setImageResource(R.mipmap.bg_rank_game);
                            ActivityRankContributeListBinding p0 = RankListActivity.w1(this.a);
                            if (p0 == 0) {
                                t.x("_binding");
                            } else {
                            }
                            p0.ivBg.setImageResource(R.mipmap.bg_rank_room);
                            ActivityRankContributeListBinding p0 = RankListActivity.w1(this.a);
                            if (p0 == 0) {
                                t.x("_binding");
                            } else {
                            }
                            p0.ivBg.setImageResource(R.mipmap.bg_rank_charm);
                            ActivityRankContributeListBinding p0 = RankListActivity.w1(this.a);
                            if (p0 == 0) {
                                t.x("_binding");
                            } else {
                            }
                            p0.ivBg.setImageResource(R.mipmap.bg_rank_wealth);
                        }
                    }
                }
            }
        }

    }
}
