package com.kiyo.mobile.ui.home.fragment.rank.game;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameRecordBinding;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import ta.r;
import va.d;

public final class GameRecordFragment extends BaseLazyFragment {
    public static final a f = new a(null);
    private int c;
    private FragmentRankContributeGameRecordBinding d;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: wa.g
        public final Object invoke() {
            return GameRecordFragment.Q5();
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i) {
            GameRecordFragment.this.W5(i);
        }
    }

    public static final ArrayList Q5() {
        ArrayList arrayList = new ArrayList(3);
        GameRecordItemFragment.a aVar = GameRecordItemFragment.g;
        GameRecordItemFragment gameRecordItemFragmentA = aVar.a();
        d.a aVar2 = d.c;
        gameRecordItemFragmentA.b6(aVar2.a(9, 3));
        arrayList.add(gameRecordItemFragmentA);
        GameRecordItemFragment gameRecordItemFragmentA2 = aVar.a();
        gameRecordItemFragmentA2.b6(aVar2.a(10, 3));
        arrayList.add(gameRecordItemFragmentA2);
        GameRecordItemFragment gameRecordItemFragmentA3 = aVar.a();
        gameRecordItemFragmentA3.b6(aVar2.a(11, 3));
        arrayList.add(gameRecordItemFragmentA3);
        return arrayList;
    }

    private final ArrayList S5() {
        return (ArrayList) this.e.getValue();
    }

    public static final void T5(GameRecordFragment gameRecordFragment, View view) {
        if (gameRecordFragment.c != 2) {
            gameRecordFragment.W5(2);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(11));
        gameRecordFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public static final void U5(GameRecordFragment gameRecordFragment, View view) {
        if (gameRecordFragment.c != 0) {
            gameRecordFragment.W5(0);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(9));
        gameRecordFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public static final void V5(GameRecordFragment gameRecordFragment, View view) {
        if (gameRecordFragment.c != 1) {
            gameRecordFragment.W5(1);
            return;
        }
        RankGameListRuleDialog rankGameListRuleDialogA = RankGameListRuleDialog.d.a();
        rankGameListRuleDialogA.R5(r.b.a(10));
        gameRecordFragment.showDialogFragment(rankGameListRuleDialogA);
    }

    public final void W5(int i) {
        String str;
        this.c = i;
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding = this.d;
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding2 = null;
        if (fragmentRankContributeGameRecordBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding = null;
        }
        fragmentRankContributeGameRecordBinding.tvPoker.setSelected(i == 0);
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding3 = this.d;
        if (fragmentRankContributeGameRecordBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding3 = null;
        }
        fragmentRankContributeGameRecordBinding3.tvFruit.setSelected(i == 1);
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding4 = this.d;
        if (fragmentRankContributeGameRecordBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding4 = null;
        }
        fragmentRankContributeGameRecordBinding4.tvRecord.setSelected(i == 2);
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding5 = this.d;
        if (fragmentRankContributeGameRecordBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            fragmentRankContributeGameRecordBinding2 = fragmentRankContributeGameRecordBinding5;
        }
        fragmentRankContributeGameRecordBinding2.viewpager.setCurrentItem(i, true);
        if (i != 0) {
            str = i != 1 ? "click_game_Record" : "click_game_Fruit_Loops";
        } else {
            str = "click_game_Teen_Patti";
        }
        FirebaseStatisticManager.onFirebaseEvent(str);
    }

    static /* synthetic */ void X5(GameRecordFragment gameRecordFragment, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        gameRecordFragment.W5(i);
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.r.h(layoutInflater, "inflater");
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBindingInflate = FragmentRankContributeGameRecordBinding.inflate(layoutInflater, viewGroup, false);
        this.d = fragmentRankContributeGameRecordBindingInflate;
        View root = fragmentRankContributeGameRecordBindingInflate.getRoot();
        kotlin.jvm.internal.r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment
    public void L5() {
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding = null;
        X5(this, 0, 1, null);
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding2 = this.d;
        if (fragmentRankContributeGameRecordBinding2 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding2 = null;
        }
        fragmentRankContributeGameRecordBinding2.tvPoker.setOnClickListener(new View.OnClickListener() { // from class: wa.h
            public final void onClick(View view) {
                GameRecordFragment.U5(this.a, view);
            }
        });
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding3 = this.d;
        if (fragmentRankContributeGameRecordBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding3 = null;
        }
        fragmentRankContributeGameRecordBinding3.tvFruit.setOnClickListener(new View.OnClickListener() { // from class: wa.i
            public final void onClick(View view) {
                GameRecordFragment.V5(this.a, view);
            }
        });
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding4 = this.d;
        if (fragmentRankContributeGameRecordBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding4 = null;
        }
        fragmentRankContributeGameRecordBinding4.tvRecord.setOnClickListener(new View.OnClickListener() { // from class: wa.j
            public final void onClick(View view) {
                GameRecordFragment.T5(this.a, view);
            }
        });
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding5 = this.d;
        if (fragmentRankContributeGameRecordBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            fragmentRankContributeGameRecordBinding = fragmentRankContributeGameRecordBinding5;
        }
        ViewPager2 viewPager2 = fragmentRankContributeGameRecordBinding.viewpager;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.r.g(fragmentActivityRequireActivity, "requireActivity(...)");
        viewPager2.setAdapter(new l6.a(fragmentActivityRequireActivity, S5()));
        viewPager2.registerOnPageChangeCallback(new b());
        viewPager2.setOffscreenPageLimit(3);
    }

    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        FragmentRankContributeGameRecordBinding fragmentRankContributeGameRecordBinding = this.d;
        if (fragmentRankContributeGameRecordBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            fragmentRankContributeGameRecordBinding = null;
        }
        fragmentRankContributeGameRecordBinding.getRoot().setBackgroundResource(R.mipmap.ic_rank_contribute_game_record);
    }
}