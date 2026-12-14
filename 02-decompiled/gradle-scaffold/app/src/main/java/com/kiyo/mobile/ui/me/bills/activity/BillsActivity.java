package com.kiyo.mobile.ui.me.bills.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.bills.activity.BillsActivity;
import com.kiyo.mobile.ui.me.bills.fragment.BillBaseMvpFragment;
import com.kiyo.mobile.ui.me.wallet.presenter.ChargePresenter;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityBillBinding;
import com.tongdaxing.xchat_core.bean.bills.BillMenu;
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

@b(ChargePresenter.class)
public final class BillsActivity extends BaseMvpActivity<yb.a, ChargePresenter> implements yb.a, c.a {
    public static final a c = new a(null);
    private ActivityBillBinding a;
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: eb.a
        public final Object invoke() {
            return Integer.valueOf(BillsActivity.k1(this.a));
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
            Intent intent = new Intent(context, BillsActivity.class);
            intent.putExtra("DEFAULT_POSITION", i);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final int k1(BillsActivity billsActivity) {
        return billsActivity.getIntent().getIntExtra("DEFAULT_POSITION", 0);
    }

    private final int l1() {
        return ((Number) this.b.getValue()).intValue();
    }

    @Override // sa.c.a
    public void a(int i) {
        ActivityBillBinding activityBillBinding = this.a;
        if (activityBillBinding == null) {
            r.z("_binding");
            activityBillBinding = null;
        }
        activityBillBinding.vpBill.setCurrentItem(i);
    }

    @Override // yb.a
    public void n0(List list) {
        if (list != null) {
            ActivityBillBinding activityBillBinding = null;
            List list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList(list2.size());
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size = list2.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    arrayList2.add(new TabInfo(i2, ((BillMenu) list.get(i)).getName()));
                    BillBaseMvpFragment.a aVar = BillBaseMvpFragment.s;
                    int type = ((BillMenu) list.get(i)).getType();
                    List subMenu = ((BillMenu) list.get(i)).getSubMenu();
                    r.g(subMenu, "getSubMenu(...)");
                    arrayList.add(aVar.a(type, subMenu));
                    i = i2;
                }
                c cVar = new c(arrayList2);
                cVar.p(this);
                cVar.q(R.color.mm_theme);
                cVar.r(16);
                rc.b bVar = new rc.b(this);
                bVar.setAdapter(cVar);
                ActivityBillBinding activityBillBinding2 = this.a;
                if (activityBillBinding2 == null) {
                    r.z("_binding");
                    activityBillBinding2 = null;
                }
                activityBillBinding2.miBillIndicator.setNavigator(bVar);
                bVar.getTitleContainer().setShowDividers(2);
                ActivityBillBinding activityBillBinding3 = this.a;
                if (activityBillBinding3 == null) {
                    r.z("_binding");
                    activityBillBinding3 = null;
                }
                activityBillBinding3.vpBill.setAdapter(new v6.a(getSupportFragmentManager(), arrayList));
                ActivityBillBinding activityBillBinding4 = this.a;
                if (activityBillBinding4 == null) {
                    r.z("_binding");
                    activityBillBinding4 = null;
                }
                activityBillBinding4.vpBill.setOffscreenPageLimit(arrayList2.size());
                ActivityBillBinding activityBillBinding5 = this.a;
                if (activityBillBinding5 == null) {
                    r.z("_binding");
                    activityBillBinding5 = null;
                }
                MagicIndicator magicIndicator = activityBillBinding5.miBillIndicator;
                ActivityBillBinding activityBillBinding6 = this.a;
                if (activityBillBinding6 == null) {
                    r.z("_binding");
                    activityBillBinding6 = null;
                }
                oc.c.a(magicIndicator, activityBillBinding6.vpBill);
                ActivityBillBinding activityBillBinding7 = this.a;
                if (activityBillBinding7 == null) {
                    r.z("_binding");
                } else {
                    activityBillBinding = activityBillBinding7;
                }
                activityBillBinding.vpBill.setCurrentItem(l1());
                return;
            }
        }
        finish();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBillBinding activityBillBindingInflate = ActivityBillBinding.inflate(getLayoutInflater());
        this.a = activityBillBindingInflate;
        setContentView(activityBillBindingInflate.getRoot());
        getMvpPresenter().j();
        ActivityBillBinding activityBillBinding = this.a;
        if (activityBillBinding == null) {
            r.z("_binding");
            activityBillBinding = null;
        }
        back(activityBillBinding.toolbar);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}