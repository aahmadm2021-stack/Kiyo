package com.kiyo.mobile.ui.example.lazyFragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import com.juxiao.library_utils.log.LogUtil;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public abstract class BaseLazyVisibilityFragment extends VisibilityFragment {
    public BaseLazyVisibilityFragment() {
        super(0, 1, (k) null);
    }

    public void G5() {
        super.G5();
        LogUtil.d("BaseLazyFragment", "onInvisible " + getClass().getSimpleName());
    }

    public void H5() {
        super.H5();
        LogUtil.d("BaseLazyFragment", "onVisible " + getClass().getSimpleName());
    }

    public void I5() {
        super.I5();
        LogUtil.d("BaseLazyFragment", "onVisibleExceptFirst " + getClass().getSimpleName());
    }

    public void J5() {
        super.J5();
        LogUtil.d("BaseLazyFragment", "onVisibleFirst " + getClass().getSimpleName());
    }

    public abstract View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public abstract void initiate();

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        return K5(layoutInflater, viewGroup, bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        initiate();
    }
}