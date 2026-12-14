package com.kiyo.mobile.ui.find.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.find.activity.GiftBroadcastRecordListActivity;
import com.kiyo.mobile.ui.find.fragment.GiftBroadcastRecordListFragment;
import com.kiyo.mobile.ui.find.presenter.FindInfomationPresenter;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityGiftBroadcastRecordListBinding;
import com.tongdaxing.xchat_core.bean.home.BannerMergeInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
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
public final class GiftBroadcastRecordListActivity extends BaseMvpActivity<qa.a, FindInfomationPresenter> implements qa.a, c.a {
    public static final a c = new a(null);
    private ActivityGiftBroadcastRecordListBinding a;
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: ma.e
        public final Object invoke() {
            return Integer.valueOf(GiftBroadcastRecordListActivity.k1(this.a));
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
            Intent intent = new Intent(context, GiftBroadcastRecordListActivity.class);
            intent.putExtra("DEFAULT_POSITION", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final int k1(GiftBroadcastRecordListActivity giftBroadcastRecordListActivity) {
        return giftBroadcastRecordListActivity.getIntent().getIntExtra("DEFAULT_POSITION", 0);
    }

    private final int l1() {
        return ((Number) this.b.getValue()).intValue();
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
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding = this.a;
        if (activityGiftBroadcastRecordListBinding == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding = null;
        }
        activityGiftBroadcastRecordListBinding.vpGiftBroadcast.setCurrentItem(i);
    }

    @Override // qa.a
    public void h4(List list) {
        qa.a.C٠٠٧٦a.a(this, list);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBindingInflate = ActivityGiftBroadcastRecordListBinding.inflate(getLayoutInflater());
        this.a = activityGiftBroadcastRecordListBindingInflate;
        setContentView(activityGiftBroadcastRecordListBindingInflate.getRoot());
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding = this.a;
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding2 = null;
        if (activityGiftBroadcastRecordListBinding == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding = null;
        }
        back(activityGiftBroadcastRecordListBinding.toolbar);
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
        GiftBroadcastRecordListFragment.a aVar = GiftBroadcastRecordListFragment.i;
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
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding3 = this.a;
        if (activityGiftBroadcastRecordListBinding3 == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding3 = null;
        }
        activityGiftBroadcastRecordListBinding3.indicator.setNavigator(bVar);
        bVar.getTitleContainer().setShowDividers(2);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding4 = this.a;
        if (activityGiftBroadcastRecordListBinding4 == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding4 = null;
        }
        activityGiftBroadcastRecordListBinding4.vpGiftBroadcast.setAdapter(new v6.a(getSupportFragmentManager(), arrayList2));
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding5 = this.a;
        if (activityGiftBroadcastRecordListBinding5 == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding5 = null;
        }
        activityGiftBroadcastRecordListBinding5.vpGiftBroadcast.setOffscreenPageLimit(arrayList.size());
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding6 = this.a;
        if (activityGiftBroadcastRecordListBinding6 == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding6 = null;
        }
        MagicIndicator magicIndicator = activityGiftBroadcastRecordListBinding6.indicator;
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding7 = this.a;
        if (activityGiftBroadcastRecordListBinding7 == null) {
            r.z("_binding");
            activityGiftBroadcastRecordListBinding7 = null;
        }
        oc.c.a(magicIndicator, activityGiftBroadcastRecordListBinding7.vpGiftBroadcast);
        ActivityGiftBroadcastRecordListBinding activityGiftBroadcastRecordListBinding8 = this.a;
        if (activityGiftBroadcastRecordListBinding8 == null) {
            r.z("_binding");
        } else {
            activityGiftBroadcastRecordListBinding2 = activityGiftBroadcastRecordListBinding8;
        }
        activityGiftBroadcastRecordListBinding2.vpGiftBroadcast.setCurrentItem(l1());
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // qa.a
    public void x1(List list) {
        qa.a.C٠٠٧٦a.c(this, list);
    }
}