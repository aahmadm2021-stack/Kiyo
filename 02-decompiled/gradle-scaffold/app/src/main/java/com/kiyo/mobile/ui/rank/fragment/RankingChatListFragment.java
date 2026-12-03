package com.kiyo.mobile.ui.rank.fragment;

import a8.c;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.hi.dhl.binding.databind.b;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.rankinglist.a;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.FragmentRankingChatListBinding;
import d8.b;
import e9.b;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import n5.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;>;Lcom/kiyo/mobile/presenter/rankinglist/IRankingListView;Lcom/kiyo/mobile/ui/home/adpater/c$a;
@b("Lcom/kiyo/mobile/presenter/rankinglist/RankingListPresenter;")
public final class RankingChatListFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.presenter.rankinglist.IRankingListView, com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment$a e;
    static final kotlin.reflect.j[] f;
    private final com.hi.dhl.binding.databind.b a;
    private int b;
    private final kotlin.f c;
    private final kotlin.f d;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RankingChatListFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentRankingChatListBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RankingChatListFragment.f = new j[][1];
        RankingChatListFragment$a v0 = new RankingChatListFragment$a(0);
        RankingChatListFragment.e = v0;
    }

    public RankingChatListFragment() {
        super();
        new b().<init>(FragmentRankingChatListBinding.class, this, 0, 4, 0);
        this.a = new b();
        RankingChatListFragment$fragments$2 v1 = new RankingChatListFragment$fragments$2(this);
        f v1 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.c = v1;
        RankingChatListFragment$tabs$2 v1 = new RankingChatListFragment$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v1);
        this.d = v0;
    }

    public static final int P3(com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment p0) {
        return p0.b;
    }

    private final java.util.List Q3() {
        Object v0 = this.c.getValue();
        return ((List) v0);
    }

    private final java.util.List R3() {
        Object v0 = this.d.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.FragmentRankingChatListBinding S3() {
        ViewDataBinding v0 = this.a.f(this, RankingChatListFragment.f[0]);
        return ((FragmentRankingChatListBinding) v0);
    }

    public void a(int p0) {
        FragmentRankingChatListBinding v0 = this.S3();
        v0.viewpager.setCurrentItem(p0, 1);
    }

    public void getRankListResult(java.util.List p0, java.util.List p1, long p2, long p3) {
        a.a(this, p0, p1, p2, p3, p4, p5);
    }

    public int getRootLayoutId() {
        return R.layout.fragment_ranking_chat_list;
    }

    public void initiate() {
        FragmentRankingChatListBinding v0 = this.S3();
        b v1 = new b(this.mContext);
        List v3 = this.R3();
        c v2 = new c(v3);
        v2.p(this);
        v2.o(R.color.white_alpha_60);
        v2.j(R.color.white);
        v2.q(R.color.white);
        v1.setAdjustMode(1);
        v2.k(1101004800);
        v2.m(1095761920);
        v2.r(14);
        v1.setAdapter(v2);
        v0.magicIndicator.setNavigator(v1);
        FragmentRankingChatListBinding v0 = this.S3();
        FragmentManager v2 = this.getChildFragmentManager();
        List v3 = this.Q3();
        b v1 = new b(v2, v3);
        v0.viewpager.setAdapter(v1);
        List v1 = this.Q3();
        int v1 = v1.size();
        v0.viewpager.setOffscreenPageLimit(v1);
        FragmentRankingChatListBinding v0 = this.S3();
        FragmentRankingChatListBinding v1 = this.S3();
        c.a(v0.magicIndicator, v1.viewpager);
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

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            int v0 = p0.getInt("bundle_type", 0);
        }
        this.b = v0;
    }

    // === Inner / Anonymous Class: RankingChatListFragment$a ===
    // Source file: SourceFile
    public final class RankingChatListFragment$a {
        private RankingChatListFragment$a() {
            super();
        }

        public RankingChatListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.rank.fragment.RankingChatListFragment a(int p0) {
            RankingChatListFragment v0 = new RankingChatListFragment();
            Bundle v1 = new Bundle();
            v1.putInt("bundle_type", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
