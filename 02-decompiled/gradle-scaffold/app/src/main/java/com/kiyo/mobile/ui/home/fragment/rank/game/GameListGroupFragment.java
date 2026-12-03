package com.kiyo.mobile.ui.home.fragment.rank.game;

import a8.c;
import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import b5.a;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupBinding;
import d8.b;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class GameListGroupFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment implements com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.home.fragment.rank.game.GameListGroupFragment$a g;
    public com.kiyo.mobile.ui.home.fragment.rank.game.d c;
    private com.tongdaxing.erban.databinding.FragmentRankContributeGameListGroupBinding d;
    private final kotlin.f e;
    private final kotlin.f f;

    static {
        GameListGroupFragment$a v0 = new GameListGroupFragment$a(0);
        GameListGroupFragment.g = v0;
    }

    public GameListGroupFragment() {
        super();
        GameListGroupFragment$tabs$2 v0 = new GameListGroupFragment$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
        GameListGroupFragment$fragments$2 v0 = new GameListGroupFragment$fragments$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
    }

    private final java.util.ArrayList Y3() {
        Object v0 = this.f.getValue();
        return ((ArrayList) v0);
    }

    private final java.util.ArrayList Z3() {
        Object v0 = this.e.getValue();
        return ((ArrayList) v0);
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeGameListGroupBinding p0 = FragmentRankContributeGameListGroupBinding.inflate(p0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public void X3() {
        if (this.d == 0) {
            t.x("_binding");
        }
        Context v4 = this.requireContext();
        b v3 = new b(v4);
        ArrayList v5 = this.Z3();
        c v4 = new c(v5);
        Context v5 = this.requireContext();
        int v5 = DisplayUtils.dip2px(v5, 1065353216);
        v4.l(((float) v5));
        Context v5 = this.requireContext();
        int v5 = DisplayUtils.dip2px(v5, 1077936128);
        v4.m(((float) v5));
        v4.p(this);
        v4.o(R.color.white_alpha_60);
        v4.j(R.color.white);
        v4.q(R.color.white);
        v4.r(14);
        v3.setAdapter(v4);
        0.magicIndicator.setNavigator(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        FragmentActivity v4 = this.requireActivity();
        t.e(v4, "requireActivity(...)");
        ArrayList v5 = this.Y3();
        a v3 = new a(v4, v5);
        0.viewpager.setAdapter(v3);
        ArrayList v3 = this.Z3();
        int v3 = v3.size();
        0.viewpager.setOffscreenPageLimit(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        c.b(0.magicIndicator, this.d.viewpager);
    }

    public void a(int p0) {
        if (this.d == 0) {
            t.x("_binding");
        }
        0.viewpager.setCurrentItem(p0);
    }

    public final com.kiyo.mobile.ui.home.fragment.rank.game.d a4() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_uiModel");
        return 0;
    }

    public final void b4(com.kiyo.mobile.ui.home.fragment.rank.game.d p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    // === Inner / Anonymous Class: GameListGroupFragment$a ===
    // Source file: SourceFile
    public final class GameListGroupFragment$a {
        private GameListGroupFragment$a() {
            super();
        }

        public GameListGroupFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.game.GameListGroupFragment a() {
            GameListGroupFragment v0 = new GameListGroupFragment();
            return v0;
        }

    }
}
