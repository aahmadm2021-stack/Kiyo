package com.kiyo.mobile.ui.find.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.AppToolBar$b;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.find.activity.GiftBroadcastListActivity;
import com.kiyo.mobile.ui.find.fragment.GiftBroadcastListFragment;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityGiftBroadcastListBinding;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import sa.c;

@b(FindInfomationPresenter.class)
public final class GiftBroadcastListActivity extends BaseMvpActivity<qa.a, FindInfomationPresenter> implements qa.a, c.a {
    public static final a c = new a(null);
    private ActivityGiftBroadcastListBinding a;
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ma.d
        public final Object invoke() {
            return Integer.valueOf(GiftBroadcastListActivity.l1(this.a));
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            aVar.a(context, i);
        }

        public final void a(Context context, int i) {
            r.h(context, "context");
            Intent intent = new Intent(context, GiftBroadcastListActivity.class);
            intent.putExtra("DEFAULT_POSITION", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final int l1(GiftBroadcastListActivity giftBroadcastListActivity) {
        return giftBroadcastListActivity.getIntent().getIntExtra("DEFAULT_POSITION", 0);
    }

    private final int m1() {
        return ((Number) this.b.getValue()).intValue();
    }

    public static final void n1(GiftBroadcastListActivity giftBroadcastListActivity) {
        FirebaseStatisticManager.onFirebaseEvent("view_gift_broadcast_record_list");
        GiftBroadcastRecordListActivity.a.b(GiftBroadcastRecordListActivity.c, giftBroadcastListActivity, 0, 2, null);
    }

    @Override // qa.a
    public void C0(List list) {
        qa.a.C٠٠٧٦a.d(this, list);
    }

    @Override // qa.a
    public void F(BannerMergeInfo bannerMergeInfo) {
        qa.a.C٠٠٧٦a.b(this, bannerMergeInfo);
    }

    @Override // sa.c.a
    public void a(int i) {
        RtlViewPagerFixed rtlViewPagerFixed;
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding = this.a;
        if (activityGiftBroadcastListBinding == null || (rtlViewPagerFixed = activityGiftBroadcastListBinding.vpGiftBroadcast) == null) {
            return;
        }
        rtlViewPagerFixed.setCurrentItem(i);
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    protected void onCreate(Bundle bundle) {
        RtlViewPagerFixed rtlViewPagerFixed;
        RtlViewPagerFixed rtlViewPagerFixed2;
        RtlViewPagerFixed rtlViewPagerFixed3;
        MagicIndicator magicIndicator;
        AppToolBar appToolBar;
        super.onCreate(bundle);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBindingInflate = ActivityGiftBroadcastListBinding.inflate(getLayoutInflater());
        this.a = activityGiftBroadcastListBindingInflate;
        setContentView(activityGiftBroadcastListBindingInflate.getRoot());
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding = this.a;
        if (activityGiftBroadcastListBinding != null && (appToolBar = activityGiftBroadcastListBinding.toolbar) != null) {
            back(appToolBar);
            appToolBar.setOnRightImgBtnClickListener(new AppToolBar$b() { // from class: ma.c
                @Override // com.juxiao.androidx.widget.AppToolBar$b
                public final void a() {
                    GiftBroadcastListActivity.n1(this.a);
                }
            });
        }
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new TabInfo(0, getString(R.string.find_title_discoveries_type_all)));
        arrayList.add(new TabInfo(1, getString(R.string.find_title_discoveries_type_send_gift)));
        arrayList.add(new TabInfo(3, getString(R.string.find_title_discoveries_type_lucky_gift)));
        arrayList.add(new TabInfo(4, getString(R.string.find_title_discoveries_type_gorgeous_gift)));
        arrayList.add(new TabInfo(5, getString(R.string.find_title_discoveries_type_plant_bean)));
        arrayList.add(new TabInfo(6, getString(R.string.find_title_discoveries_type_lucky_pound)));
        arrayList.add(new TabInfo(7, getString(R.string.find_title_discoveries_type_game)));
        arrayList.add(new TabInfo(8, getString(R.string.find_title_discoveries_type_lucky_bag)));
        ArrayList arrayList2 = new ArrayList(8);
        GiftBroadcastListFragment.a aVar = GiftBroadcastListFragment.i;
        arrayList2.add(aVar.a(0));
        arrayList2.add(aVar.a(1));
        arrayList2.add(aVar.a(3));
        arrayList2.add(aVar.a(4));
        arrayList2.add(aVar.a(5));
        arrayList2.add(aVar.a(6));
        arrayList2.add(aVar.a(7));
        arrayList2.add(aVar.a(8));
        c cVar = new c(arrayList);
        cVar.p(this);
        cVar.q(R.color.color_1A1A1A);
        cVar.o(R.color.color_666666);
        cVar.r(16);
        rc.b bVar = new rc.b(this);
        bVar.setAdapter(cVar);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding2 = this.a;
        if (activityGiftBroadcastListBinding2 != null && (magicIndicator = activityGiftBroadcastListBinding2.indicator) != null) {
            magicIndicator.setNavigator(bVar);
        }
        bVar.getTitleContainer().setShowDividers(2);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding3 = this.a;
        if (activityGiftBroadcastListBinding3 != null && (rtlViewPagerFixed3 = activityGiftBroadcastListBinding3.vpGiftBroadcast) != null) {
            rtlViewPagerFixed3.setAdapter(new v6.a(getSupportFragmentManager(), arrayList2));
        }
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding4 = this.a;
        if (activityGiftBroadcastListBinding4 != null && (rtlViewPagerFixed2 = activityGiftBroadcastListBinding4.vpGiftBroadcast) != null) {
            rtlViewPagerFixed2.setOffscreenPageLimit(arrayList.size());
        }
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding5 = this.a;
        oc.c.a(activityGiftBroadcastListBinding5 != null ? activityGiftBroadcastListBinding5.indicator : null, activityGiftBroadcastListBinding5 != null ? activityGiftBroadcastListBinding5.vpGiftBroadcast : null);
        ActivityGiftBroadcastListBinding activityGiftBroadcastListBinding6 = this.a;
        if (activityGiftBroadcastListBinding6 == null || (rtlViewPagerFixed = activityGiftBroadcastListBinding6.vpGiftBroadcast) == null) {
            return;
        }
        rtlViewPagerFixed.setCurrentItem(m1());
    }

    protected void onDestroy() {
        super.onDestroy();
        this.a = null;
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // qa.a
    public void x1(List list) {
        qa.a.C٠٠٧٦a.c(this, list);
    }
}