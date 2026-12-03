package com.kiyo.mobile.ui.home.fragment.rank.rank;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.FragmentRankContributeListBinding;
import d8.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RankListFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.BaseLazyFragment implements com.kiyo.mobile.ui.home.adpater.c$a {
    public static final com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment$a g;
    public com.kiyo.mobile.ui.home.fragment.rank.rank.a c;
    private com.tongdaxing.erban.databinding.FragmentRankContributeListBinding d;
    private final kotlin.f e;
    private java.util.ArrayList f;

    static {
        RankListFragment$a v0 = new RankListFragment$a(0);
        RankListFragment.g = v0;
    }

    public RankListFragment() {
        super();
        RankListFragment$_fragmentTabs$2 v0 = new RankListFragment$_fragmentTabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
    }

    public static final com.tongdaxing.erban.databinding.FragmentRankContributeListBinding Y3(com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment p0) {
        return p0.d;
    }

    private final int Z3() {
        if (this.d == 0) {
            t.x("_binding");
        }
        int v0 = 0.viewpager.getCurrentItem();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 2) {
                } else {
                }
                return 2;
            }
        }
    }

    private final int a4() {
        if (this.d == 0) {
            t.x("_binding");
        }
        int v0 = 0.viewpager.getCurrentItem();
        if (v0 != 0) {
            if (v0 != 1) {
                if (v0 != 2) {
                    if (v0 != 3) {
                    } else {
                    }
                    return 3;
                }
            }
        }
    }

    private final java.util.ArrayList b4() {
        if (this.f != 0) {
            boolean v0 = this.f.isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                ArrayList v0 = new ArrayList();
                a v2 = this.d4();
                int v2 = v2.a();
                if (v2 != 2) {
                    if (v2 != 4) {
                        if (v2 != 12) {
                            a v5 = this.d4();
                            int v5 = v5.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v5, 1);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v1, 2);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v1, 3);
                            v0.add(v1);
                        } else {
                            a v5 = this.d4();
                            int v5 = v5.a();
                            RoomLazyItemFragment v1 = RoomLazyItemFragment.j.a(v5, v1);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            RoomLazyItemFragment v1 = RoomLazyItemFragment.j.a(v1, 2);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            RoomLazyItemFragment v1 = RoomLazyItemFragment.j.a(v1, 3);
                            v0.add(v1);
                            a v5 = this.d4();
                            int v5 = v5.a();
                            AgentLazyItemFragment v1 = AgentLazyItemFragment.j.a(v5, v1);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            AgentLazyItemFragment v1 = AgentLazyItemFragment.j.a(v1, 2);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            AgentLazyItemFragment v1 = AgentLazyItemFragment.j.a(v1, 3);
                            v0.add(v1);
                            a v5 = this.d4();
                            int v5 = v5.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v5, v1);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v1, 2);
                            v0.add(v1);
                            a v1 = this.d4();
                            int v1 = v1.a();
                            WealthLazyItemFragment v1 = WealthLazyItemFragment.j.a(v1, 3);
                            v0.add(v1);
                        }
                        this.f = v0;
                        t.c(this.f);
                        return this.f;
                    }
                }
            }
        }
    }

    private final java.util.ArrayList c4() {
        Object v0 = this.e.getValue();
        return ((ArrayList) v0);
    }

    public void U3() {
        this.U3();
        ArrayList v0 = this.b4();
        if (this.d == 0) {
            t.x("_binding");
        }
        int v1 = 0.viewpager.getCurrentItem();
        Object v0 = v0.get(v1);
        ((LazyRankItemFragment) v0).U3();
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeListBinding p0 = FragmentRankContributeListBinding.inflate(p0, p1, 0);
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
        v3.setAdjustMode(1);
        ArrayList v5 = this.c4();
        c v4 = new c(v5);
        v4.l(1105199104);
        ArrayList v5 = this.c4();
        int v5 = v5.size();
        v4.m((1133117440 / ((float) v5)));
        v4.p(this);
        v4.o(R.color.white);
        v4.j(R.color.white);
        v4.q(R.color.color_333333);
        v4.r(12);
        v3.setAdapter(v4);
        0.magicIndicator.setNavigator(v3);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        RankListFragment$b v1 = new RankListFragment$b(this);
        this.d.viewpager.registerOnPageChangeCallback(v1);
        FragmentActivity v2 = this.requireActivity();
        t.e(v2, "requireActivity(...)");
        ArrayList v3 = this.b4();
        b v1 = new b(v2, v3);
        this.d.viewpager.setAdapter(v1);
        if (this.f != 0) {
            int v1 = this.f.size();
        } else {
        }
        this.d.viewpager.setOffscreenPageLimit(0);
    }

    public void a(int p0) {
        if (this.d == 0) {
            t.x("_binding");
        }
        0.viewpager.setCurrentItem(p0);
    }

    public final com.kiyo.mobile.ui.home.fragment.rank.rank.a d4() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_uiModel");
        return 0;
    }

    public final void e4(com.tongdaxing.xchat_core.bean.rank.RankRegionInfo p0, int p1) {
        t.f(p0, "regionInfo");
        if (this.f != 0) {
            boolean v1 = this.f.isEmpty();
            if ((v1 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                Iterator v0 = 0.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    if ((((LazyRankItemFragment) v1) instanceof AgentLazyItemFragment) != 0) {
                        int v2 = this.Z3();
                        ((LazyRankItemFragment) v1).p4(p0, p1, v2);
                        // loop back -> :goto_19
                    }
                    if ((((LazyRankItemFragment) v1) instanceof WealthLazyItemFragment) != 0) {
                        if (p1 == 2) {
                            int v2 = this.Z3();
                        } else {
                            int v2 = this.a4();
                        }
                        ((LazyRankItemFragment) v1).p4(p0, p1, v2);
                        // loop back -> :goto_19
                    }
                    if ((((LazyRankItemFragment) v1) instanceof RoomLazyItemFragment) == 0) { /* -> :cond_19 */ }
                    if (p1 == 12) {
                        int v2 = this.Z3();
                    } else {
                        int v2 = this.a4();
                    }
                    ((LazyRankItemFragment) v1).p4(p0, p1, v2);
                    // loop back -> :goto_19
                }
            }
        }
    }

    public final void f4(com.kiyo.mobile.ui.home.fragment.rank.rank.a p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            int v0 = p0.getInt("BUNDLE_RANK_TYPE", 7);
        }
        a p0 = new a(v0);
        this.f4(p0);
    }

    public void onDestroyView() {
        if (this.d == 0) {
            t.x("_binding");
        }
        View v0 = 0.getRoot();
        v0.setBackgroundResource(0);
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: RankListFragment$a ===
    // Source file: SourceFile
    public final class RankListFragment$a {
        private RankListFragment$a() {
            super();
        }

        public RankListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment a(int p0) {
            RankListFragment v0 = new RankListFragment();
            Bundle v1 = new Bundle();
            v1.putInt("BUNDLE_RANK_TYPE", p0);
            v0.setArguments(v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: RankListFragment$b ===
    // Source file: SourceFile
    public final class RankListFragment$b extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
        final com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment a;

        RankListFragment$b(com.kiyo.mobile.ui.home.fragment.rank.rank.RankListFragment p0) {
            this.a = p0;
            super();
        }

        public void onPageScrollStateChanged(int p0) {
            FragmentRankContributeListBinding v0 = RankListFragment.Y3(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.a(p0);
        }

        public void onPageScrolled(int p0, float p1, int p2) {
            FragmentRankContributeListBinding v0 = RankListFragment.Y3(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.b(p0, p1, p2);
        }

        public void onPageSelected(int p0) {
            FragmentRankContributeListBinding v0 = RankListFragment.Y3(this.a);
            if (v0 == 0) {
                t.x("_binding");
            }
            0.magicIndicator.c(p0);
        }

    }
}
