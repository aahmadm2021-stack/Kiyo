package com.kiyo.mobile.ui.home.activity;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rank.RankListPresenter;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.ui.home.activity.RankListActivity;
import com.kiyo.mobile.ui.home.adpater.RankContributeAreaAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityRankContributeListBinding;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.rank.RankRegionInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Constants;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.u;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import sa.c;

@lf.b(RankListPresenter.class)
public final class RankListActivity extends BaseMvpActivity<IRankingListView, RankListPresenter> implements IRankingListView, c.a {
    public static final a h = new a(null);
    private ActivityRankContributeListBinding a;
    private int b;
    private RankRegionInfo c;
    private List d;
    private final f e;
    private final f f;
    private final f g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, int i) {
            r.h(context, "context");
            Intent intent = new Intent(context, RankListActivity.class);
            intent.putExtra("type", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements ViewPager.j {
        b() {
        }

        public void onPageScrollStateChanged(int i) {
            ActivityRankContributeListBinding activityRankContributeListBinding = RankListActivity.this.a;
            if (activityRankContributeListBinding == null) {
                r.z("_binding");
                activityRankContributeListBinding = null;
            }
            activityRankContributeListBinding.magicIndicator.a(i);
        }

        public void onPageScrolled(int i, float f, int i2) {
            ActivityRankContributeListBinding activityRankContributeListBinding = RankListActivity.this.a;
            if (activityRankContributeListBinding == null) {
                r.z("_binding");
                activityRankContributeListBinding = null;
            }
            activityRankContributeListBinding.magicIndicator.b(i, f, i2);
        }

        public void onPageSelected(int i) {
            RankListActivity.this.w2();
            ActivityRankContributeListBinding activityRankContributeListBinding = RankListActivity.this.a;
            ActivityRankContributeListBinding activityRankContributeListBinding2 = null;
            if (activityRankContributeListBinding == null) {
                r.z("_binding");
                activityRankContributeListBinding = null;
            }
            activityRankContributeListBinding.magicIndicator.c(i);
            if (i == 0) {
                ActivityRankContributeListBinding activityRankContributeListBinding3 = RankListActivity.this.a;
                if (activityRankContributeListBinding3 == null) {
                    r.z("_binding");
                } else {
                    activityRankContributeListBinding2 = activityRankContributeListBinding3;
                }
                activityRankContributeListBinding2.ivBg.setImageResource(R.mipmap.bg_rank_wealth);
                return;
            }
            if (i == 1) {
                ActivityRankContributeListBinding activityRankContributeListBinding4 = RankListActivity.this.a;
                if (activityRankContributeListBinding4 == null) {
                    r.z("_binding");
                } else {
                    activityRankContributeListBinding2 = activityRankContributeListBinding4;
                }
                activityRankContributeListBinding2.ivBg.setImageResource(R.mipmap.bg_rank_charm);
                return;
            }
            if (i == 2) {
                ActivityRankContributeListBinding activityRankContributeListBinding5 = RankListActivity.this.a;
                if (activityRankContributeListBinding5 == null) {
                    r.z("_binding");
                } else {
                    activityRankContributeListBinding2 = activityRankContributeListBinding5;
                }
                activityRankContributeListBinding2.ivBg.setImageResource(R.mipmap.bg_rank_room);
                return;
            }
            if (i != 3) {
                return;
            }
            ActivityRankContributeListBinding activityRankContributeListBinding6 = RankListActivity.this.a;
            if (activityRankContributeListBinding6 == null) {
                r.z("_binding");
            } else {
                activityRankContributeListBinding2 = activityRankContributeListBinding6;
            }
            activityRankContributeListBinding2.ivBg.setImageResource(R.mipmap.bg_rank_game);
        }
    }

    public RankListActivity() {
        vh.a aVar = new vh.a() { // from class: ra.a
            public final Object invoke() {
                return RankListActivity.J1(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = g.a(lazyThreadSafetyMode, aVar);
        this.f = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ra.b
            public final Object invoke() {
                return RankListActivity.B2(this.a);
            }
        });
        this.g = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ra.c
            public final Object invoke() {
                return RankListActivity.M2(this.a);
            }
        });
    }

    private final void A2(RankRegionInfo rankRegionInfo) {
        RankRegionInfo rankRegionInfo2 = this.c;
        if (rankRegionInfo2 == null || rankRegionInfo.getRankRegion() != rankRegionInfo2.getRankRegion()) {
            String json = JsonParser.toJson(rankRegionInfo);
            r.g(json, "toJson(...)");
            tf.b.b("last_click_rank_area", json);
            this.c = rankRegionInfo;
            ActivityRankContributeListBinding activityRankContributeListBinding = this.a;
            if (activityRankContributeListBinding == null) {
                r.z("_binding");
                activityRankContributeListBinding = null;
            }
            activityRankContributeListBinding.tvAreaName.setText(rankRegionInfo.getName());
            List<RankListFragment> list = this.d;
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    for (RankListFragment rankListFragment : list) {
                        RankListFragment rankListFragment2 = rankListFragment instanceof RankListFragment ? rankListFragment : null;
                        if (rankListFragment2 != null) {
                            rankListFragment2.T5(rankRegionInfo, c2());
                        }
                    }
                }
            }
        }
    }

    public static final RankContributeAreaAdapter B2(final RankListActivity rankListActivity) {
        List list = Constants.rankAreaList;
        if (list != null) {
            ArrayList arrayList = new ArrayList(u.y(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    u.x();
                }
                RankRegionInfo rankRegionInfo = (RankRegionInfo) obj;
                RankRegionInfo rankRegionInfo2 = rankListActivity.c;
                if (rankRegionInfo2 != null && rankRegionInfo.getRankRegion() == rankRegionInfo2.getRankRegion()) {
                    rankListActivity.b = i;
                }
                arrayList.add(q.a);
                i = i2;
            }
        }
        List list2 = Constants.rankAreaList;
        r.g(list2, "rankAreaList");
        RankContributeAreaAdapter rankContributeAreaAdapter = new RankContributeAreaAdapter(list2, rankListActivity.b);
        rankContributeAreaAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: ra.i
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                RankListActivity.J2(this.a, baseQuickAdapter, view, i3);
            }
        });
        return rankContributeAreaAdapter;
    }

    public static final qg.a J1(final RankListActivity rankListActivity) {
        qg.a aVar = new qg.a(rankListActivity);
        aVar.E(R.layout.dialog_layout_rank_contribute_area);
        aVar.G(true);
        aVar.s();
        RecyclerView recyclerViewW = aVar.w(R.id.rv_list);
        recyclerViewW.setLayoutManager(new LinearLayoutManager(rankListActivity));
        DefaultItemAnimator itemAnimator = recyclerViewW.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerViewW.setAdapter(rankListActivity.e2());
        recyclerViewW.setHasFixedSize(true);
        aVar.I(new PopupWindow.OnDismissListener() { // from class: ra.j
            public final void onDismiss() {
                RankListActivity.O1(this.a);
            }
        });
        return aVar;
    }

    public static final void J2(RankListActivity rankListActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankRegionInfo rankRegionInfo;
        List data = rankListActivity.e2().getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data != null && (rankRegionInfo = (RankRegionInfo) data.get(i)) != null) {
            rankListActivity.e2().h(rankRegionInfo);
            rankListActivity.A2(rankRegionInfo);
        }
        rankListActivity.b2().t();
    }

    private final void L2() {
        Q1(true);
        qg.a aVarB2 = b2();
        ActivityRankContributeListBinding activityRankContributeListBinding = this.a;
        if (activityRankContributeListBinding == null) {
            r.z("_binding");
            activityRankContributeListBinding = null;
        }
        aVarB2.K(activityRankContributeListBinding.tvAreaName, 2, com.juxiao.androidx.international.utils.a.a(this) ? 3 : 4, com.juxiao.androidx.international.utils.a.a(this) ? -40 : 40, 20);
    }

    public static final ArrayList M2(RankListActivity rankListActivity) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new TabInfo(1, rankListActivity.getString(R.string.wealth)));
        arrayList.add(new TabInfo(2, rankListActivity.getString(R.string.charm)));
        arrayList.add(new TabInfo(3, rankListActivity.getString(R.string.room)));
        return arrayList;
    }

    public static final void O1(RankListActivity rankListActivity) {
        rankListActivity.Q1(false);
    }

    private final void Q1(boolean z) {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.a;
        if (activityRankContributeListBinding == null) {
            r.z("_binding");
            activityRankContributeListBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityRankContributeListBinding.ivFlip, "rotation", new float[]{z ? 0.0f : 180.0f, z ? 180.0f : 0.0f});
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    private final void Y1() {
        List list = Constants.rankAreaList;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                L2();
                return;
            }
        }
        getDialogManager().D();
        getMvpPresenter().getRankAreaList();
    }

    private final qg.a b2() {
        return (qg.a) this.e.getValue();
    }

    private final int c2() {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.a;
        if (activityRankContributeListBinding == null) {
            r.z("_binding");
            activityRankContributeListBinding = null;
        }
        int currentItem = activityRankContributeListBinding.viewPager.getCurrentItem();
        if (currentItem == 0) {
            return 2;
        }
        if (currentItem != 1) {
            return currentItem != 2 ? 5 : 12;
        }
        return 1;
    }

    private final List d2() {
        List list = this.d;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList(3);
            RankListFragment.a aVar = RankListFragment.g;
            arrayList.add(aVar.a(2));
            arrayList.add(aVar.a(1));
            arrayList.add(aVar.a(12));
            this.d = arrayList;
        }
        List list2 = this.d;
        r.e(list2);
        return list2;
    }

    private final RankContributeAreaAdapter e2() {
        return (RankContributeAreaAdapter) this.f.getValue();
    }

    private final List k2() {
        return (List) this.g.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0143 A[PHI: r2
      0x0143: PHI (r2v27 int) = (r2v26 int), (r2v28 int) binds: [B:38:0x0136, B:44:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    private final void l2() {
        ActivityRankContributeListBinding activityRankContributeListBinding = null;
        try {
            Object objA = tf.b.a("last_click_rank_area", "");
            r.f(objA, "null cannot be cast to non-null type kotlin.String");
            RankRegionInfo rankRegionInfo = (RankRegionInfo) JsonParser.fromJson((String) objA, RankRegionInfo.class);
            this.c = rankRegionInfo;
            if (rankRegionInfo != null) {
                ActivityRankContributeListBinding activityRankContributeListBinding2 = this.a;
                if (activityRankContributeListBinding2 == null) {
                    r.z("_binding");
                    activityRankContributeListBinding2 = null;
                }
                activityRankContributeListBinding2.tvAreaName.setText(rankRegionInfo.getName());
            }
        } catch (Exception unused) {
        }
        if (this.c == null) {
            this.c = new RankRegionInfo(-1, getString(R.string.global));
        }
        ActivityRankContributeListBinding activityRankContributeListBinding3 = this.a;
        if (activityRankContributeListBinding3 == null) {
            r.z("_binding");
            activityRankContributeListBinding3 = null;
        }
        activityRankContributeListBinding3.tvAreaName.setOnClickListener(new View.OnClickListener() { // from class: ra.d
            public final void onClick(View view) {
                RankListActivity.n2(this.a, view);
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding4 = this.a;
        if (activityRankContributeListBinding4 == null) {
            r.z("_binding");
            activityRankContributeListBinding4 = null;
        }
        activityRankContributeListBinding4.ivFlip.setOnClickListener(new View.OnClickListener() { // from class: ra.e
            public final void onClick(View view) {
                RankListActivity.r2(this.a, view);
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding5 = this.a;
        if (activityRankContributeListBinding5 == null) {
            r.z("_binding");
            activityRankContributeListBinding5 = null;
        }
        activityRankContributeListBinding5.ivReward.setOnClickListener(new View.OnClickListener() { // from class: ra.f
            public final void onClick(View view) {
                RankListActivity.s2(this.a, view);
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding6 = this.a;
        if (activityRankContributeListBinding6 == null) {
            r.z("_binding");
            activityRankContributeListBinding6 = null;
        }
        activityRankContributeListBinding6.tvReward.setOnClickListener(new View.OnClickListener() { // from class: ra.g
            public final void onClick(View view) {
                RankListActivity.t2(this.a, view);
            }
        });
        ActivityRankContributeListBinding activityRankContributeListBinding7 = this.a;
        if (activityRankContributeListBinding7 == null) {
            r.z("_binding");
            activityRankContributeListBinding7 = null;
        }
        activityRankContributeListBinding7.ivBg.setImageResource(R.mipmap.bg_rank_wealth);
        ActivityRankContributeListBinding activityRankContributeListBinding8 = this.a;
        if (activityRankContributeListBinding8 == null) {
            r.z("_binding");
            activityRankContributeListBinding8 = null;
        }
        activityRankContributeListBinding8.imageBack.setOnClickListener(new View.OnClickListener() { // from class: ra.h
            public final void onClick(View view) {
                RankListActivity.u2(this.a, view);
            }
        });
        c cVar = new c(k2(), 20);
        cVar.p(this);
        cVar.o(R.color.white_alpha_50);
        cVar.s(Typeface.DEFAULT_BOLD);
        cVar.j(R.color.white);
        cVar.q(R.color.white);
        cVar.k(22.0f);
        cVar.n(1.0f);
        cVar.m(16.0f);
        cVar.l(2.0f);
        cVar.r(16);
        rc.b bVar = new rc.b(this);
        bVar.setAdapter(cVar);
        ActivityRankContributeListBinding activityRankContributeListBinding9 = this.a;
        if (activityRankContributeListBinding9 == null) {
            r.z("_binding");
            activityRankContributeListBinding9 = null;
        }
        activityRankContributeListBinding9.magicIndicator.setNavigator(bVar);
        ActivityRankContributeListBinding activityRankContributeListBinding10 = this.a;
        if (activityRankContributeListBinding10 == null) {
            r.z("_binding");
        } else {
            activityRankContributeListBinding = activityRankContributeListBinding10;
        }
        RtlViewPagerFixed rtlViewPagerFixed = activityRankContributeListBinding.viewPager;
        rtlViewPagerFixed.addOnPageChangeListener(new b());
        rtlViewPagerFixed.setAdapter(new v6.b(getSupportFragmentManager(), d2()));
        rtlViewPagerFixed.setOffscreenPageLimit(k2().size());
        int i = 0;
        int intExtra = getIntent().getIntExtra("type", 0);
        int i2 = 1;
        if (intExtra != 1) {
            i2 = 2;
            if (intExtra != 2) {
                if (intExtra == 5) {
                    i = 3;
                } else if (intExtra == 12) {
                    i = i2;
                }
            }
        } else {
            i = i2;
        }
        rtlViewPagerFixed.setCurrentItem(i);
        w2();
    }

    public static final void n2(RankListActivity rankListActivity, View view) {
        rankListActivity.Y1();
    }

    public static final void r2(RankListActivity rankListActivity, View view) {
        rankListActivity.Y1();
    }

    public static final void s2(RankListActivity rankListActivity, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_reward");
        CommonWebViewActivity.C.b(rankListActivity, BaseUrl.getRankListRuleUrl());
    }

    public static final void t2(RankListActivity rankListActivity, View view) {
        FirebaseStatisticManager.onFirebaseEvent("click_reward");
        CommonWebViewActivity.C.b(rankListActivity, BaseUrl.getRankListRuleUrl());
    }

    public static final void u2(RankListActivity rankListActivity, View view) {
        rankListActivity.finish();
    }

    public final void w2() {
        String str;
        int iC2 = c2();
        if (iC2 == 1) {
            str = "click_charm";
        } else if (iC2 == 2) {
            str = "click_wealth";
        } else if (iC2 == 4) {
            str = "click_agency";
        } else if (iC2 != 5) {
            str = iC2 != 12 ? "" : "click_room";
        } else {
            str = "click_game";
        }
        if (str.length() == 0) {
            return;
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    @Override // sa.c.a
    public void a(int i) {
        ActivityRankContributeListBinding activityRankContributeListBinding = this.a;
        if (activityRankContributeListBinding == null) {
            r.z("_binding");
            activityRankContributeListBinding = null;
        }
        activityRankContributeListBinding.viewPager.setCurrentItem(i);
        w2();
    }

    public boolean blackStatusBar() {
        return false;
    }

    public final RankRegionInfo h2() {
        return this.c;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityRankContributeListBinding activityRankContributeListBindingInflate = ActivityRankContributeListBinding.inflate(getLayoutInflater());
        this.a = activityRankContributeListBindingInflate;
        setContentView(activityRankContributeListBindingInflate.getRoot());
        za.b.a.f();
        l2();
    }

    protected void onDestroy() {
        za.b.a.g();
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.presenter.rankinglist.IRankingListView
    public void onGetRankAreaListResult() {
        L2();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}