package com.kiyo.mobile.room.gift.adapter;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.room.gift.constants.GiftType;
import com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class c extends androidx.viewpager2.adapter.FragmentStateAdapter {
    private final androidx.fragment.app.FragmentActivity i;
    private final java.util.List j;
    private final boolean k;
    private androidx.recyclerview.widget.RecyclerView$RecycledViewPool l;
    private java.util.ArrayList m;

    public c(androidx.fragment.app.FragmentActivity p0, java.util.List p1, boolean p2) {
        t.f(p0, "fragmentActivity");
        t.f(p1, "tabItems");
        super(p0);
        this.i = p0;
        this.j = p1;
        this.k = p2;
        ArrayList p0 = new ArrayList();
        this.m = p0;
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.Normal);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        p0.add(p2);
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.Lucky);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        this.m.add(p2);
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.Custom);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        this.m.add(p2);
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.CP);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        this.m.add(p2);
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.Country);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        this.m.add(p2);
        GiftRvPagerFragment p2 = GiftRvPagerFragment.i.a(GiftType.Vip);
        RecyclerView$RecycledViewPool v0 = this.z();
        p2.O3(v0);
        this.m.add(p2);
        GiftRvPagerFragment p1 = GiftRvPagerFragment.i.a(GiftType.Package);
        RecyclerView$RecycledViewPool p2 = this.z();
        p1.O3(p2);
        this.m.add(p1);
    }

    private final androidx.recyclerview.widget.RecyclerView$RecycledViewPool z() {
        if (this.l == 0) {
            RecyclerView$RecycledViewPool v0 = new RecyclerView$RecycledViewPool();
            this.l = v0;
        }
        return this.l;
    }

    public final boolean A() {
        boolean v0 = this.m.isEmpty();
        return (v0 ^ 1);
    }

    public final void B() {
        LogUtil.d("GiftFragmentStateAdapter", "onDetachFromWindow --> final clear.");
        if (this.l != 0) {
            this.l.clear();
        }
        this.l = 0;
    }

    public androidx.fragment.app.Fragment g(int p0) {
        Object p0 = this.m.get(p0);
        t.e(p0, "get(...)");
        return ((Fragment) p0);
    }

    public int getItemCount() {
        int v0 = this.j.size();
        return (v0 + 1);
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView p0) {
        t.f(p0, "recyclerView");
        this.onAttachedToRecyclerView(p0);
        int v0 = this.j.size();
        p0.setItemViewCacheSize((v0 + 1));
    }

    public final com.kiyo.mobile.room.gift.fragment.GiftRvPagerFragment y(int p0) {
        Object p0 = this.m.get(p0);
        if ((p0 instanceof GiftRvPagerFragment) != 0) {
        } else {
        }
        return 0;
    }

}