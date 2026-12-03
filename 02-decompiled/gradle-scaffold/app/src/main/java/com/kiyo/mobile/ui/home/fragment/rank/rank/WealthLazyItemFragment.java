package com.kiyo.mobile.ui.home.fragment.rank.rank;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.ui.home.adpater.RankListItemAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import com.kiyo.mobile.ui.home.fragment.rank.base.f;
import com.kiyo.mobile.ui.home.widget.RankListWealthView;
import com.tongdaxing.erban.databinding.FragmentRankContributeListItemWealthBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/home/fragment/rank/base/LazyRankItemFragment<Lcom/kiyo/mobile/ui/home/adpater/RankListItemAdapter;>;
public final class WealthLazyItemFragment extends com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment {
    public static final com.kiyo.mobile.ui.home.fragment.rank.rank.WealthLazyItemFragment$a j;
    private com.tongdaxing.erban.databinding.FragmentRankContributeListItemWealthBinding i;

    static {
        WealthLazyItemFragment$a v0 = new WealthLazyItemFragment$a(0);
        WealthLazyItemFragment.j = v0;
    }

    public WealthLazyItemFragment() {
        super();
    }

    public void L2(long p0) {
        if (this.i == 0) {
            t.x("_binding");
        }
        f v1 = this.m4();
        int v1 = v1.a();
        0.rlView.k(p0, p1, v1);
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentRankContributeListItemWealthBinding p0 = FragmentRankContributeListItemWealthBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.i = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter c4() {
        RankListItemAdapter v0 = this.t4();
        return v0;
    }

    public androidx.recyclerview.widget.RecyclerView d4() {
        if (this.i == 0) {
            t.x("_binding");
        }
        t.e(0.rvBaseList, "rvBaseList");
        return 0.rvBaseList;
    }

    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout e4() {
        if (this.i == 0) {
            t.x("_binding");
        }
        t.e(0.srlBaseRefresh, "srlBaseRefresh");
        return 0.srlBaseRefresh;
    }

    public void f4(java.util.List p0) {
        if (p0 == 0) {
            BaseQuickAdapter v2 = this.k4();
            List v2 = ((RankListItemAdapter) v2).getData();
            int v2 = v2.size();
            if (v2 == 0) {
                if (this.i == 0) {
                    t.x("_binding");
                } else {
                }
                c.i(this.i.rvBaseList);
            } else {
                if (this.i == 0) {
                    t.x("_binding");
                } else {
                }
                c.n(this.i.rvBaseList);
            }
            BaseQuickAdapter v0 = this.k4();
            ((RankListItemAdapter) v0).setNewData(p0);
        }
    }

    public void g4(java.util.List p0, long p1, long p2) {
        if (this.i == 0) {
            t.x("_binding");
        }
        f v0 = this.m4();
        int v7 = v0.b();
        0.rlView.m(p0, p1, v4, p3, v6, v7);
    }

    public com.kiyo.mobile.ui.home.adpater.RankListItemAdapter t4() {
        f v1 = this.m4();
        int v1 = v1.b();
        RankListItemAdapter v0 = new RankListItemAdapter(v1, 0, 2, 0);
        return v0;
    }

    // === Inner / Anonymous Class: WealthLazyItemFragment$a ===
    // Source file: SourceFile
    public final class WealthLazyItemFragment$a {
        private WealthLazyItemFragment$a() {
            super();
        }

        public WealthLazyItemFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.rank.rank.WealthLazyItemFragment a(int p0, int p1) {
            WealthLazyItemFragment v0 = new WealthLazyItemFragment();
            Bundle v1 = new Bundle();
            v1.putInt("BUNDLE_RANK_TYPE", p0);
            v1.putInt("BUNDLE_DAY_TYPE", p1);
            v0.setArguments(v1);
            return v0;
        }

    }
}
