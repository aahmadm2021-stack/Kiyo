package com.kiyo.mobile.ui.rank.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment;
import com.tongdaxing.erban.databinding.ActivityRankingChatListBinding;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import n5.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;
@b("Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;")
public final class RankingChatListActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.rankinglist.IRankingListView {
    public static final com.kiyo.mobile.ui.rank.activity.RankingChatListActivity$a b;
    static final kotlin.reflect.j[] c;
    private final com.hi.dhl.binding.databind.a a;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RankingChatListActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRankingChatListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RankingChatListActivity.c = new j[][1];
        RankingChatListActivity$a v0 = new RankingChatListActivity$a(0);
        RankingChatListActivity.b = v0;
    }

    public RankingChatListActivity() {
        super();
        new a().<init>(this, R.layout.activity_ranking_chat_list, 0, 4, 0);
        this.a = new a();
    }

    public static void l1(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0, android.view.View p1) {
        RankingChatListActivity.r1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0, android.view.View p1) {
        RankingChatListActivity.q1(p0, p1);
    }

    public static final void o1(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0, int p1) {
        p0.s1(p1);
    }

    private final com.tongdaxing.erban.databinding.ActivityRankingChatListBinding p1() {
        ViewDataBinding v0 = this.a.h(this, RankingChatListActivity.c[0]);
        return ((ActivityRankingChatListBinding) v0);
    }

    private static final void q1(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t1(0);
    }

    private static final void r1(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t1(1);
    }

    private final void s1(int p0) {
        this.t1(p0);
    }

    private final void t1(int p0) {
        if (p0 == 0) {
        } else {
        }
        if (0 != 0) {
            ActivityRankingChatListBinding v1 = this.p1();
            v1.topRankingBt.setBackgroundResource(R.drawable.icon_ranking_chat_select);
            ActivityRankingChatListBinding v1 = this.p1();
            v1.charmRankingBt.setBackground(0);
        } else {
            ActivityRankingChatListBinding v1 = this.p1();
            v1.charmRankingBt.setBackgroundResource(R.drawable.icon_ranking_chat_select);
            ActivityRankingChatListBinding v1 = this.p1();
            v1.topRankingBt.setBackground(0);
        }
        ActivityRankingChatListBinding v1 = this.p1();
        v1.viewPager.setCurrentItem(p0, 1);
    }

    public static final void u1(android.content.Context p0) {
        RankingChatListActivity.b.a(p0);
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        ActivityRankingChatListBinding p0 = this.p1();
        this.back(p0.toolbar);
        ArrayList p0 = new ArrayList();
        RankingChatListFragment v2 = RankingChatListFragment.e.a(2);
        p0.add(v2);
        RankingChatListFragment v0 = RankingChatListFragment.e.a(1);
        p0.add(v0);
        FragmentManager v2 = this.getSupportFragmentManager();
        a v0 = new a(v2, p0);
        ActivityRankingChatListBinding p0 = this.p1();
        p0.viewPager.setAdapter(v0);
        ActivityRankingChatListBinding p0 = this.p1();
        p0.viewPager.setOffscreenPageLimit(2);
        ActivityRankingChatListBinding p0 = this.p1();
        RankingChatListActivity$b v0 = new RankingChatListActivity$b(this);
        p0.viewPager.addOnPageChangeListener(v0);
        ActivityRankingChatListBinding p0 = this.p1();
        a v0 = new a(this);
        p0.topRankingBt.setOnClickListener(v0);
        ActivityRankingChatListBinding p0 = this.p1();
        b v0 = new b(this);
        p0.charmRankingBt.setOnClickListener(v0);
        this.t1(0);
    }

    protected void onDestroy() {
        ActivityRankingChatListBinding v0 = this.p1();
        v0.viewPager.clearOnPageChangeListeners();
        this.onDestroy();
    }

    public void onGetAudioRoomRankingListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetRankAreaListResult() {
        a.c(this);
    }

    public void onGetVideoRankListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: RankingChatListActivity$a ===
    // Source file: SourceFile
    public final class RankingChatListActivity$a {
        private RankingChatListActivity$a() {
            super();
        }

        public RankingChatListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RankingChatListActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: RankingChatListActivity$b ===
    // Source file: SourceFile
    public final class RankingChatListActivity$b extends androidx.viewpager.widget.ViewPager$m {
        final com.kiyo.mobile.ui.rank.activity.RankingChatListActivity a;

        RankingChatListActivity$b(com.kiyo.mobile.ui.rank.activity.RankingChatListActivity p0) {
            this.a = p0;
            super();
        }

        public void onPageSelected(int p0) {
            RankingChatListActivity.o1(this.a, p0);
        }

    }
}
