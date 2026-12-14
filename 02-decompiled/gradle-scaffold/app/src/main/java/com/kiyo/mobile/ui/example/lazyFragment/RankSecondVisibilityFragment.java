package com.kiyo.mobile.ui.example.lazyFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tongdaxing.erban.databinding.FragmentDebugLazyItemBinding;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class RankSecondVisibilityFragment extends BaseLazyVisibilityFragment {
    public static final a e = new a(null);
    public d c;
    private FragmentDebugLazyItemBinding d;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankSecondVisibilityFragment a() {
            return new RankSecondVisibilityFragment();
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

    public final d L5() {
        d dVar = this.c;
        if (dVar != null) {
            return dVar;
        }
        r.z("_secondUIModel");
        return null;
    }

    public final void M5(d dVar) {
        r.h(dVar, "<set-?>");
        this.c = dVar;
    }

    @Override // com.kiyo.mobile.ui.example.lazyFragment.BaseLazyVisibilityFragment
    public void initiate() {
        FragmentDebugLazyItemBinding fragmentDebugLazyItemBinding = this.d;
        if (fragmentDebugLazyItemBinding == null) {
            r.z("_binding");
            fragmentDebugLazyItemBinding = null;
        }
        fragmentDebugLazyItemBinding.tvContentDetail.setText("parentId : " + L5().b() + " ; content : " + L5().a());
    }
}