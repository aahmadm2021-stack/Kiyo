package com.kiyo.mobile.ui.example.lazyFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import v6.b;

public final class RankFirstVisibilityFragment extends BaseLazyVisibilityFragment {
    public static final a e = new a(null);
    public c c;
    private FragmentDebugLazyItemBinding d;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankFirstVisibilityFragment a() {
            return new RankFirstVisibilityFragment();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.ui.example.lazyFragment.BaseLazyVisibilityFragment
    public View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBindingInflate = FragmentDebugLazyItemBinding.inflate(layoutInflater, viewGroup, false);
        this.d = fragmentDebugLazyItemBindingInflate;
        View root = fragmentDebugLazyItemBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    public final c L5() {
        c cVar = this.c;
        if (cVar != null) {
            return cVar;
        }
        r.z("_uiModel");
        return null;
    }

    public final void M5(c cVar) {
        r.h(cVar, "<set-?>");
        this.c = cVar;
    }

    @Override // com.kiyo.mobile.ui.example.lazyFragment.BaseLazyVisibilityFragment
    public void initiate() {
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBinding = this.d;
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBinding2 = null;
        if (fragmentDebugLazyItemBinding == null) {
            r.z("_binding");
            fragmentDebugLazyItemBinding = null;
        }
        fragmentDebugLazyItemBinding.tvContentDetail.setText("parentId : " + L5().b() + " ; content : " + L5().a());
        ArrayList arrayList = new ArrayList(6);
        RankSecondVisibilityFragment.a aVar = RankSecondVisibilityFragment.e;
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA = aVar.a();
        d.a aVar2 = d.c;
        rankSecondVisibilityFragmentA.M5(aVar2.a("RankFirstVisibilityFragment", "1"));
        arrayList.add(rankSecondVisibilityFragmentA);
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA2 = aVar.a();
        rankSecondVisibilityFragmentA2.M5(aVar2.a("RankFirstVisibilityFragment", "2"));
        arrayList.add(rankSecondVisibilityFragmentA2);
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA3 = aVar.a();
        rankSecondVisibilityFragmentA3.M5(aVar2.a("RankFirstVisibilityFragment", "3"));
        arrayList.add(rankSecondVisibilityFragmentA3);
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA4 = aVar.a();
        rankSecondVisibilityFragmentA4.M5(aVar2.a("RankFirstVisibilityFragment", "4"));
        arrayList.add(rankSecondVisibilityFragmentA4);
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA5 = aVar.a();
        rankSecondVisibilityFragmentA5.M5(aVar2.a("RankFirstVisibilityFragment", "5"));
        arrayList.add(rankSecondVisibilityFragmentA5);
        RankSecondVisibilityFragment rankSecondVisibilityFragmentA6 = aVar.a();
        rankSecondVisibilityFragmentA6.M5(aVar2.a("RankFirstVisibilityFragment", "6"));
        arrayList.add(rankSecondVisibilityFragmentA6);
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBinding3 = this.d;
        if (fragmentDebugLazyItemBinding3 == null) {
            r.z("_binding");
            fragmentDebugLazyItemBinding3 = null;
        }
        fragmentDebugLazyItemBinding3.viewPager.setAdapter(new b(getChildFragmentManager(), arrayList));
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBinding4 = this.d;
        if (fragmentDebugLazyItemBinding4 == null) {
            r.z("_binding");
        } else {
            fragmentDebugLazyItemBinding2 = fragmentDebugLazyItemBinding4;
        }
        fragmentDebugLazyItemBinding2.viewPager.setOffscreenPageLimit(arrayList.size());
    }
}