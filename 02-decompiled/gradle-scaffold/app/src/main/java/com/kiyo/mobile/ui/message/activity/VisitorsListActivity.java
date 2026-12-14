package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.MainMessageView;
import com.kiyo.mobile.ui.message.activity.VisitorsListActivity;
import com.kiyo.mobile.ui.message.fragment.VisitorsListFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityMyVisitorsListBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;
import zb.g;

@lf.b(MainMessagePresenter.class)
public final class VisitorsListActivity extends BaseMvpActivity<MainMessageView, MainMessagePresenter> implements MainMessageView {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_my_visitors_list, (l) null, 4, (k) null);
    private Integer b;
    private Integer c;
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(VisitorsListActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityMyVisitorsListBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, VisitorsListActivity.class));
        }

        private a() {
        }
    }

    public static final class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i) {
            VisitorsListActivity.this.s1(i);
        }
    }

    private final ActivityMyVisitorsListBinding m1() {
        return (ActivityMyVisitorsListBinding) this.a.i(this, e[0]);
    }

    public static final void n1(VisitorsListActivity visitorsListActivity, View view) {
        visitorsListActivity.w1(0);
    }

    public static final void r1(VisitorsListActivity visitorsListActivity, View view) {
        visitorsListActivity.w1(1);
    }

    public final void s1(int i) {
        w1(i);
    }

    private final void w1(int i) {
        if (i == 0) {
            m1().btnWhoVisits.setBackgroundResource(R.drawable.shape_visitors_btn);
            Integer num = this.b;
            if (num != null) {
                m1().btnWhoVisits.setTextColor(num.intValue());
            }
            m1().btnMyVisit.setBackground((Drawable) null);
            Integer num2 = this.c;
            if (num2 != null) {
                m1().btnMyVisit.setTextColor(num2.intValue());
            }
        } else {
            m1().btnWhoVisits.setBackground((Drawable) null);
            Integer num3 = this.c;
            if (num3 != null) {
                m1().btnWhoVisits.setTextColor(num3.intValue());
            }
            m1().btnMyVisit.setBackgroundResource(R.drawable.shape_visitors_btn);
            Integer num4 = this.b;
            if (num4 != null) {
                m1().btnMyVisit.setTextColor(num4.intValue());
            }
        }
        m1().viewPager.setCurrentItem(i, true);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(m1().toolbar);
        this.b = Integer.valueOf(getColor(R.color.color_FFFF7A00));
        this.c = Integer.valueOf(getColor(R.color.black));
        ArrayList arrayList = new ArrayList();
        VisitorsListFragment.a aVar = VisitorsListFragment.s;
        arrayList.add(aVar.a(1));
        arrayList.add(aVar.a(2));
        ViewPager2 viewPager2 = m1().viewPager;
        viewPager2.registerOnPageChangeCallback(new b());
        viewPager2.setAdapter(new g(this, arrayList));
        viewPager2.setOffscreenPageLimit(2);
        m1().btnWhoVisits.setOnClickListener(new View.OnClickListener() { // from class: zb.h
            public final void onClick(View view) {
                VisitorsListActivity.n1(this.a, view);
            }
        });
        m1().btnMyVisit.setOnClickListener(new View.OnClickListener() { // from class: zb.i
            public final void onClick(View view) {
                VisitorsListActivity.r1(this.a, view);
            }
        });
        w1(0);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}