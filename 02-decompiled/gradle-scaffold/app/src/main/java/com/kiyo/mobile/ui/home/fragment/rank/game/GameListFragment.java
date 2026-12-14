package com.kiyo.mobile.ui.home.fragment.rank.game;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment;
import com.kiyo.mobile.ui.widget.RtlViewPagerFixed;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListBinding;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import ta.r;

public final class GameListFragment extends BaseLazyFragment {
    public static final a f = new a(null);
    private int c;
    private FragmentRankContributeGameListBinding d;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: wa.a
        public final Object invoke() {
            return GameListFragment.R5();
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends ViewPager.n {
        b() {
        }

        public void onPageSelected(int i) {
            GameListFragment.this.W5(i);
        }
    }

    public static final ArrayList R5() {
        ArrayList arrayList = new ArrayList(3);
        GameListGroupFragment.a aVar = GameListGroupFragment.g;
        GameListGroupFragment gameListGroupFragmentA = aVar.a();
        com.kiyo.mobile.ui.home.fragment.rank.game.a.C٠٠١٨a r3 = com.kiyo.mobile.ui.home.fragment.rank.game.a.b;
        gameListGroupFragmentA.S5(r3.a(5));
        arrayList.add(gameListGroupFragmentA);
        GameListGroupFragment gameListGroupFragmentA2 = aVar.a();
        gameListGroupFragmentA2.S5(r3.a(6));
        arrayList.add(gameListGroupFragmentA2);
        GameListGroupFragment gameListGroupFragmentA3 = aVar.a();
        gameListGroupFragmentA3.S5(r3.a(8));
        arrayList.add(gameListGroupFragmentA3);
        return arrayList;
    }

    private final ArrayList S5() {
        return (ArrayList) this.e.getValue();
    }

    public static final void T5(GameListFragment gameListFragment, View view) {
        if (gameListFragment.c != 2) {
            gameListFragment.W5(2);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(8));
        gameListFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public static final void U5(GameListFragment gameListFragment, View view) {
        if (gameListFragment.c != 0) {
            gameListFragment.W5(0);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(5));
        gameListFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public static final void V5(GameListFragment gameListFragment, View view) {
        if (gameListFragment.c != 1) {
            gameListFragment.W5(1);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(6));
        gameListFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public final void W5(int i) {
        String str;
        this.c = i;
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding = null;
        if (i == 0) {
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding2 = this.d;
            if (fragmentRankContributeGameListBinding2 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding2 = null;
            }
            fragmentRankContributeGameListBinding2.viewPoker.setImageResource(R.mipmap.bg_rank_game_poker_1);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding3 = this.d;
            if (fragmentRankContributeGameListBinding3 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding3 = null;
            }
            fragmentRankContributeGameListBinding3.viewFruit.setImageResource(R.mipmap.bg_rank_game_fruit_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding4 = this.d;
            if (fragmentRankContributeGameListBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding4 = null;
            }
            fragmentRankContributeGameListBinding4.viewRoulette.setImageResource(R.mipmap.bg_rank_game_roulette_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding5 = this.d;
            if (fragmentRankContributeGameListBinding5 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding5 = null;
            }
            fragmentRankContributeGameListBinding5.tvPoker.setAlpha(1.0f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding6 = this.d;
            if (fragmentRankContributeGameListBinding6 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding6 = null;
            }
            fragmentRankContributeGameListBinding6.tvFruit.setAlpha(0.5f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding7 = this.d;
            if (fragmentRankContributeGameListBinding7 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding7 = null;
            }
            fragmentRankContributeGameListBinding7.tvRoulette.setAlpha(0.5f);
        } else if (i == 1) {
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding8 = this.d;
            if (fragmentRankContributeGameListBinding8 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding8 = null;
            }
            fragmentRankContributeGameListBinding8.viewPoker.setImageResource(R.mipmap.bg_rank_game_poker_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding9 = this.d;
            if (fragmentRankContributeGameListBinding9 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding9 = null;
            }
            fragmentRankContributeGameListBinding9.viewFruit.setImageResource(R.mipmap.bg_rank_game_fruit_1);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding10 = this.d;
            if (fragmentRankContributeGameListBinding10 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding10 = null;
            }
            fragmentRankContributeGameListBinding10.viewRoulette.setImageResource(R.mipmap.bg_rank_game_roulette_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding11 = this.d;
            if (fragmentRankContributeGameListBinding11 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding11 = null;
            }
            fragmentRankContributeGameListBinding11.tvPoker.setAlpha(0.5f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding12 = this.d;
            if (fragmentRankContributeGameListBinding12 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding12 = null;
            }
            fragmentRankContributeGameListBinding12.tvFruit.setAlpha(1.0f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding13 = this.d;
            if (fragmentRankContributeGameListBinding13 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding13 = null;
            }
            fragmentRankContributeGameListBinding13.tvRoulette.setAlpha(0.5f);
        } else if (i == 2) {
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding14 = this.d;
            if (fragmentRankContributeGameListBinding14 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding14 = null;
            }
            fragmentRankContributeGameListBinding14.viewPoker.setImageResource(R.mipmap.bg_rank_game_poker_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding15 = this.d;
            if (fragmentRankContributeGameListBinding15 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding15 = null;
            }
            fragmentRankContributeGameListBinding15.viewFruit.setImageResource(R.mipmap.bg_rank_game_fruit_2);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding16 = this.d;
            if (fragmentRankContributeGameListBinding16 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding16 = null;
            }
            fragmentRankContributeGameListBinding16.viewRoulette.setImageResource(R.mipmap.bg_rank_game_roulette_1);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding17 = this.d;
            if (fragmentRankContributeGameListBinding17 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding17 = null;
            }
            fragmentRankContributeGameListBinding17.tvPoker.setAlpha(0.5f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding18 = this.d;
            if (fragmentRankContributeGameListBinding18 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding18 = null;
            }
            fragmentRankContributeGameListBinding18.tvFruit.setAlpha(0.5f);
            FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding19 = this.d;
            if (fragmentRankContributeGameListBinding19 == null) {
                kotlin.jvm.internal.r.z("_binding");
                fragmentRankContributeGameListBinding19 = null;
            }
            fragmentRankContributeGameListBinding19.tvRoulette.setAlpha(1.0f);
        }
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding20 = this.d;
        if (fragmentRankContributeGameListBinding20 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            fragmentRankContributeGameListBinding = fragmentRankContributeGameListBinding20;
        }
        fragmentRankContributeGameListBinding.viewpager.setCurrentItem(i, true);
        if (i != 0) {
            str = i != 1 ? "click_game_Record" : "click_game_Fruit_Loops";
        } else {
            str = "click_game_Teen_Patti";
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    static /* synthetic */ void X5(GameListFragment gameListFragment, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        gameListFragment.W5(i);
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBindingInflate = FragmentRankContributeGameListBinding.inflate(layoutInflater);
        this.d = fragmentRankContributeGameListBindingInflate;
        View root = fragmentRankContributeGameListBindingInflate.getRoot();
        kotlin.jvm.internal.r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void L5() {
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding = null;
        X5(this, 0, 1, null);
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding2 = this.d;
        if (fragmentRankContributeGameListBinding2 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameListBinding2 = null;
        }
        fragmentRankContributeGameListBinding2.viewPoker.setOnClickListener(new View.OnClickListener() { // from class: wa.b
            public final void onClick(View view) {
                GameListFragment.U5(this.a, view);
            }
        });
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding3 = this.d;
        if (fragmentRankContributeGameListBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameListBinding3 = null;
        }
        fragmentRankContributeGameListBinding3.viewFruit.setOnClickListener(new View.OnClickListener() { // from class: wa.c
            public final void onClick(View view) {
                GameListFragment.V5(this.a, view);
            }
        });
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding4 = this.d;
        if (fragmentRankContributeGameListBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameListBinding4 = null;
        }
        fragmentRankContributeGameListBinding4.viewRoulette.setOnClickListener(new View.OnClickListener() { // from class: wa.d
            public final void onClick(View view) {
                GameListFragment.T5(this.a, view);
            }
        });
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding5 = this.d;
        if (fragmentRankContributeGameListBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            fragmentRankContributeGameListBinding = fragmentRankContributeGameListBinding5;
        }
        RtlViewPagerFixed rtlViewPagerFixed = fragmentRankContributeGameListBinding.viewpager;
        rtlViewPagerFixed.setAdapter(new v6.b(getChildFragmentManager(), S5()));
        rtlViewPagerFixed.addOnPageChangeListener(new b());
        rtlViewPagerFixed.setOffscreenPageLimit(3);
    }

    public void onDestroyView() {
        FragmentRankContributeGameListBinding fragmentRankContributeGameListBinding = this.d;
        if (fragmentRankContributeGameListBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameListBinding = null;
        }
        fragmentRankContributeGameListBinding.getRoot().setBackgroundResource(0);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }
}