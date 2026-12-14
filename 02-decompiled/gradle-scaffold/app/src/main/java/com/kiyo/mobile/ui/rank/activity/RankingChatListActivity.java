package com.kiyo.mobile.ui.rank.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rankinglist.IRankingListView;
import com.kiyo.mobile.presenter.rankinglist.RankingListPresenter;
import com.kiyo.mobile.ui.rank.activity.RankingChatListActivity;
import com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment;
import com.tongdaxing.erban.databinding.ActivityRankingChatListBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;

@lf.b(RankingListPresenter.class)
public final class RankingChatListActivity extends BaseMvpActivity<IRankingListView, RankingListPresenter> implements IRankingListView {
    private final com.hi.dhl.binding.databind.a a = new com.hi.dhl.binding.databind.a(this, R.layout.activity_ranking_chat_list, (l) null, 4, (k) null);
    static final /* synthetic */ j[] c = {u.i(new PropertyReference1Impl(RankingChatListActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRankingChatListBinding;", 0))};
    public static final a b = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RankingChatListActivity.class));
        }

        private a() {
        }
    }

    public static final class b extends ViewPager.n {
        b() {
        }

        public void onPageSelected(int i) {
            RankingChatListActivity.this.s1(i);
        }
    }

    private final ActivityRankingChatListBinding m1() {
        return (ActivityRankingChatListBinding) this.a.i(this, c[0]);
    }

    public static final void n1(RankingChatListActivity rankingChatListActivity, View view) {
        rankingChatListActivity.w1(0);
    }

    public static final void r1(RankingChatListActivity rankingChatListActivity, View view) {
        rankingChatListActivity.w1(1);
    }

    public final void s1(int i) {
        w1(i);
    }

    private final void w1(int i) {
        if (i == 0) {
            m1().topRankingBt.setBackgroundResource(R.drawable.bg_ranking_chat_tab);
            m1().charmRankingBt.setBackground((Drawable) null);
        } else {
            m1().charmRankingBt.setBackgroundResource(R.drawable.bg_ranking_chat_tab);
            m1().topRankingBt.setBackground((Drawable) null);
        }
        m1().viewPager.setCurrentItem(i, true);
    }

    public static final void y1(Context context) {
        b.a(context);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        back(m1().toolbar);
        ArrayList arrayList = new ArrayList();
        RankingChatListFragment.a aVar = RankingChatListFragment.e;
        arrayList.add(aVar.a(2));
        arrayList.add(aVar.a(1));
        m1().viewPager.setAdapter(new v6.a(getSupportFragmentManager(), arrayList));
        m1().viewPager.setOffscreenPageLimit(2);
        m1().viewPager.addOnPageChangeListener(new b());
        m1().topRankingBt.setOnClickListener(new View.OnClickListener() { // from class: cc.a
            public final void onClick(View view) {
                RankingChatListActivity.n1(this.a, view);
            }
        });
        m1().charmRankingBt.setOnClickListener(new View.OnClickListener() { // from class: cc.b
            public final void onClick(View view) {
                RankingChatListActivity.r1(this.a, view);
            }
        });
        w1(0);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}