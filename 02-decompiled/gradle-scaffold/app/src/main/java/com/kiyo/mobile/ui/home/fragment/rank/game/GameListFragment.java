package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog;
import com.kiyo.mobile.ui.home.dialog.d;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListBinding;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import n5.b;
import z4.b;

// Source file: SourceFile
public final class GameListFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment$a f;
    private int c;
    private com.tongdaxing.erban.databinding.FragmentRankContributeGameListBinding d;
    private final kotlin.f e;

    static {
        GameListFragment$a v0 = new GameListFragment$a(0);
        GameListFragment.f = v0;
    }

    public GameListFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, GameListFragment$fragments$2.INSTANCE);
        this.e = v0;
    }

    public static void Y3(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        GameListFragment.e4(p0, p1);
    }

    public static void Z3(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        GameListFragment.d4(p0, p1);
    }

    public static void a4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        GameListFragment.f4(p0, p1);
    }

    public static final void b4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, int p1) {
        p0.g4(p1);
    }

    private final java.util.ArrayList c4() {
        Object v0 = this.e.getValue();
        return ((ArrayList) v0);
    }

    private static final void d4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 0) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(5);
            p1.c4(v0);
            p0.showDialogFragment(p1);
        } else {
            p0.g4(0);
        }
    }

    private static final void e4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 1) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(6);
            p1.c4(v0);
            p0.showDialogFragment(p1);
        } else {
            p0.g4(v0);
        }
    }

    private static final void f4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 2) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(8);
            p1.c4(v0);
            p0.showDialogFragment(p1);
        } else {
            p0.g4(v0);
        }
    }

    private final void g4(int p0) {
        this.c = p0;
        if (this.d == 0) {
            t.x("_binding");
        }
        if (p0 == 0) {
        } else {
        }
        0.viewPoker.setSelected(0);
        if (this.d == 0) {
            t.x("_binding");
        }
        if (p0 == 1) {
        } else {
        }
        0.viewFruit.setSelected(0);
        if (this.d == 0) {
            t.x("_binding");
        }
        if (p0 == 2) {
        }
        0.viewRecord.setSelected(1);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        this.d.viewpager.setCurrentItem(p0, 1);
        if (p0 != 0) {
            if (p0 != 1) {
            } else {
            }
            b.c("click_game_Teen_Patti");
        }
    }

    static void h4(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0, int p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.g4(0);
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeGameListBinding p0 = FragmentRankContributeGameListBinding.inflate(p0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void X3() {
        GameListFragment.h4(this, 0, 1, 0);
        if (this.d == 0) {
            t.x("_binding");
        }
        a v3 = new a(this);
        0.viewPoker.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        b v3 = new b(this);
        0.viewFruit.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        c v3 = new c(this);
        0.viewRecord.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        FragmentManager v2 = this.getChildFragmentManager();
        ArrayList v3 = this.c4();
        b v1 = new b(v2, v3);
        this.d.viewpager.setAdapter(v1);
        GameListFragment$b v1 = new GameListFragment$b(this);
        this.d.viewpager.addOnPageChangeListener(v1);
        this.d.viewpager.setOffscreenPageLimit(3);
    }

    public void onDestroyView() {
        if (this.d == 0) {
            t.x("_binding");
        }
        View v0 = 0.getRoot();
        v0.setBackgroundResource(0);
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: GameListFragment$a ===
    // Source file: SourceFile
    public final class GameListFragment$a {
        private GameListFragment$a() {
            super();
        }

        public GameListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment a() {
            GameListFragment v0 = new GameListFragment();
            return v0;
        }

    }

    // === Inner / Anonymous Class: GameListFragment$b ===
    // Source file: SourceFile
    public final class GameListFragment$b extends androidx.viewpager.widget.ViewPager$m {
        final com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment a;

        GameListFragment$b(com.kiyo.mobile.ui.home.fragment.rank.game.GameListFragment p0) {
            this.a = p0;
            super();
        }

        public void onPageSelected(int p0) {
            GameListFragment.b4(this.a, p0);
        }

    }
}
