package com.kiyo.mobile.ui.example.lazyFragment;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class RankSecondVisibilityFragment extends com.kiyo.mobile.ui.example.lazyFragment.BaseLazyVisibilityFragment {
    public static final com.kiyo.mobile.ui.example.lazyFragment.RankSecondVisibilityFragment$a e;
    public com.kiyo.mobile.ui.example.lazyFragment.d c;
    private com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding d;

    static {
        RankSecondVisibilityFragment$a v0 = new RankSecondVisibilityFragment$a(0);
        RankSecondVisibilityFragment.e = v0;
    }

    public RankSecondVisibilityFragment() {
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

    public final com.kiyo.mobile.ui.example.lazyFragment.d X3() {
        if (this.c != 0) {
            return this.c;
        }
        t.x("_secondUIModel");
        return 0;
    }

    public final void Y3(com.kiyo.mobile.ui.example.lazyFragment.d p0) {
        t.f(p0, "<set-?>");
        this.c = p0;
    }

    public void initiate() {
        if (this.d == 0) {
            t.x("_binding");
        }
        d v1 = this.X3();
        String v1 = v1.b();
        d v2 = this.X3();
        String v2 = v2.a();
        StringBuilder v3 = new StringBuilder();
        v3.append("parentId : ");
        v3.append(v1);
        v3.append(" ; content : ");
        v3.append(v2);
        String v1 = v3.toString();
        0.tvContentDetail.setText(v1);
    }

    // === Inner / Anonymous Class: RankSecondVisibilityFragment$a ===
    // Source file: SourceFile
    public final class RankSecondVisibilityFragment$a {
        private RankSecondVisibilityFragment$a() {
            super();
        }

        public RankSecondVisibilityFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.example.lazyFragment.RankSecondVisibilityFragment a() {
            RankSecondVisibilityFragment v0 = new RankSecondVisibilityFragment();
            return v0;
        }

    }
}
