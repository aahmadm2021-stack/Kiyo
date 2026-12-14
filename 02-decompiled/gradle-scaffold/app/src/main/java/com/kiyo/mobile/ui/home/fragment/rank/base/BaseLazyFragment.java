package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public abstract class BaseLazyFragment extends VisibilityFragment {
    public BaseLazyFragment() {
        super(0, 1, (k) null);
    }

    public void H5() {
        super.H5();
        LogUtil.d("BaseLazyFragment", "onVisible : " + getClass().getSimpleName());
    }

    public void I5() {
        super.I5();
        LogUtil.d("BaseLazyFragment", "onVisibleExceptFirst : " + getClass().getSimpleName());
    }

    public void J5() {
        super.J5();
        L5();
        LogUtil.d("BaseLazyFragment", "onVisibleFirst : " + getClass().getSimpleName());
    }

    public abstract View K5(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public abstract void L5();

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        return K5(layoutInflater, viewGroup, bundle);
    }

    public final void showDialogFragment(DialogFragment dialogFragment) {
        r.h(dialogFragment, "dialogFragment");
        if (UIUtils.checkActivityValid(getActivity())) {
            dialogFragment.show(getChildFragmentManager(), dialogFragment.getClass().getSimpleName());
        }
    }
}