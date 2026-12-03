package com.kiyo.mobile.ui.home.fragment.rank.game;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import b5.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog;
import com.kiyo.mobile.ui.home.dialog.d;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameRecordBinding;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import z4.b;

// Source file: SourceFile
public final class GameRecordFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment$a f;
    private int c;
    private com.tongdaxing.erban.databinding.FragmentRankContributeGameRecordBinding d;
    private final kotlin.f e;

    static {
        GameRecordFragment$a v0 = new GameRecordFragment$a(0);
        GameRecordFragment.f = v0;
    }

    public GameRecordFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, GameRecordFragment$_fragments$2.INSTANCE);
        this.e = v0;
    }

    public static void Y3(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        GameRecordFragment.e4(p0, p1);
    }

    public static void Z3(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        GameRecordFragment.d4(p0, p1);
    }

    public static void a4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        GameRecordFragment.f4(p0, p1);
    }

    public static final void b4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, int p1) {
        p0.g4(p1);
    }

    private final java.util.ArrayList c4() {
        Object v0 = this.e.getValue();
        return ((ArrayList) v0);
    }

    private static final void d4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 0) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(9);
            p1.c4(v0);
            p0.showDialogFragment(p1);
        } else {
            p0.g4(0);
        }
    }

    private static final void e4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 1) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(10);
            p1.c4(v0);
            p0.showDialogFragment(p1);
        } else {
            p0.g4(v0);
        }
    }

    private static final void f4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.c == 2) {
            RankGameListRuleDialog p1 = RankGameListRuleDialog.d.a();
            d v0 = d.b.a(11);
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

    static void h4(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0, int p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.g4(0);
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeGameRecordBinding p0 = FragmentRankContributeGameRecordBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void X3() {
        GameRecordFragment.h4(this, 0, 1, 0);
        if (this.d == 0) {
            t.x("_binding");
        }
        e v3 = new e(this);
        0.viewPoker.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        f v3 = new f(this);
        0.viewFruit.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        g v3 = new g(this);
        0.viewRecord.setOnClickListener(v3);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        FragmentActivity v2 = this.requireActivity();
        t.e(v2, "requireActivity(...)");
        ArrayList v3 = this.c4();
        a v1 = new a(v2, v3);
        this.d.viewpager.setAdapter(v1);
        GameRecordFragment$b v1 = new GameRecordFragment$b(this);
        this.d.viewpager.registerOnPageChangeCallback(v1);
        this.d.viewpager.setOffscreenPageLimit(3);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        if (this.d == 0) {
            t.x("_binding");
        }
        View p0 = 0.getRoot();
        p0.setBackgroundResource(R.mipmap.ic_rank_contribute_game_record);
    }

    // === Inner / Anonymous Class: GameRecordFragment$a ===
    // Source file: SourceFile
    public final class GameRecordFragment$a {
        private GameRecordFragment$a() {
            super();
        }

        public GameRecordFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: GameRecordFragment$b ===
    // Source file: SourceFile
    public final class GameRecordFragment$b extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
        final com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment a;

        GameRecordFragment$b(com.kiyo.mobile.ui.home.fragment.rank.game.GameRecordFragment p0) {
            this.a = p0;
            super();
        }

        public void onPageSelected(int p0) {
            GameRecordFragment.b4(this.a, p0);
        }

    }
}
