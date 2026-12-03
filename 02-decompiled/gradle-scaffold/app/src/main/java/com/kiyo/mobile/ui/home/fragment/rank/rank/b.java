package com.kiyo.mobile.ui.home.fragment.rank.rank;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class b extends androidx.viewpager2.adapter.FragmentStateAdapter {
    private java.util.ArrayList i;

    public b(androidx.fragment.app.FragmentActivity p0, java.util.ArrayList p1) {
        t.f(p0, "fragment");
        t.f(p1, "fragments");
        super(p0);
        this.i = p1;
    }

    public androidx.fragment.app.Fragment g(int p0) {
        LazyRankItemFragment p0 = this.y(p0);
        return p0;
    }

    public int getItemCount() {
        int v0 = this.i.size();
        return v0;
    }

    public com.kiyo.mobile.ui.home.fragment.rank.base.LazyRankItemFragment y(int p0) {
        Object p0 = this.i.get(p0);
        t.e(p0, "get(...)");
        return ((LazyRankItemFragment) p0);
    }

}