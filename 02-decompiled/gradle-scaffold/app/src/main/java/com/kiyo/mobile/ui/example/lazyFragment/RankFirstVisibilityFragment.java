package com.kiyo.mobile.ui.example.lazyFragment;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.t;
import n5.b;

// Source file: SourceFile
public final class RankFirstVisibilityFragment extends com.kiyo.mobile.ui.example.lazyFragment.BaseLazyVisibilityFragment {
    public static final com.kiyo.mobile.ui.example.lazyFragment.RankFirstVisibilityFragment$a e;
    public com.kiyo.mobile.ui.example.lazyFragment.c c;
    private com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding d;

    static {
        RankFirstVisibilityFragment$a v0 = new RankFirstVisibilityFragment$a(0);
        RankFirstVisibilityFragment.e = v0;
    }

    public RankFirstVisibilityFragment() {
        super();
    }

    public android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        FragmentDebugLazyItemBinding p0 = FragmentDebugLazyItemBinding.inflate(p0, p1, 0);
        t.c(p0);
        this.d = p0;
        View p0 = p0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public final com.kiyo.mobile.ui.example.lazyFragment.c X3() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_uiModel");
        return 0;
    }

    public final void Y3(com.kiyo.mobile.ui.example.lazyFragment.c p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    public void initiate() {
        if (this.d == 0) {
            t.x("_binding");
        }
        c v3 = this.X3();
        String v3 = v3.b();
        c v4 = this.X3();
        String v4 = v4.a();
        StringBuilder v5 = new StringBuilder();
        v5.append("parentId : ");
        v5.append(v3);
        v5.append(" ; content : ");
        v5.append(v4);
        String v3 = v5.toString();
        0.tvContentDetail.setText(v3);
        ArrayList v0 = new ArrayList(6);
        RankSecondVisibilityFragment v4 = RankSecondVisibilityFragment.e.a();
        d v6 = d.c.a("RankFirstVisibilityFragment", "1");
        v4.Y3(v6);
        v0.add(v4);
        RankSecondVisibilityFragment v4 = RankSecondVisibilityFragment.e.a();
        d v6 = d.c.a("RankFirstVisibilityFragment", "2");
        v4.Y3(v6);
        v0.add(v4);
        RankSecondVisibilityFragment v4 = RankSecondVisibilityFragment.e.a();
        d v6 = d.c.a("RankFirstVisibilityFragment", "3");
        v4.Y3(v6);
        v0.add(v4);
        RankSecondVisibilityFragment v4 = RankSecondVisibilityFragment.e.a();
        d v6 = d.c.a("RankFirstVisibilityFragment", "4");
        v4.Y3(v6);
        v0.add(v4);
        RankSecondVisibilityFragment v4 = RankSecondVisibilityFragment.e.a();
        d v6 = d.c.a("RankFirstVisibilityFragment", "5");
        v4.Y3(v6);
        v0.add(v4);
        RankSecondVisibilityFragment v3 = RankSecondVisibilityFragment.e.a();
        d v4 = d.c.a("RankFirstVisibilityFragment", "6");
        v3.Y3(v4);
        v0.add(v3);
        if (this.d == 0) {
            t.x("_binding");
        }
        FragmentManager v5 = this.getChildFragmentManager();
        b v4 = new b(v5, v0);
        0.viewPager.setAdapter(v4);
        if (this.d == 0) {
            t.x("_binding");
        } else {
        }
        int v0 = v0.size();
        this.d.viewPager.setOffscreenPageLimit(v0);
    }

    // === Inner / Anonymous Class: RankFirstVisibilityFragment$a ===
    // Source file: SourceFile
    public final class RankFirstVisibilityFragment$a {
        private RankFirstVisibilityFragment$a() {
            super();
        }

        public RankFirstVisibilityFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.example.lazyFragment.RankFirstVisibilityFragment a() {
            RankFirstVisibilityFragment v0 = new RankFirstVisibilityFragment();
            return v0;
        }

    }
}
