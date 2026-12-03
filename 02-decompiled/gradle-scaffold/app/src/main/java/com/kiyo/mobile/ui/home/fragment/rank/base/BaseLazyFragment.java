package com.kiyo.mobile.ui.home.fragment.rank.base;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import cc.taylorzhang.fragmentvisibility.VisibilityFragment;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class BaseLazyFragment extends cc.taylorzhang.fragmentvisibility.VisibilityFragment {
    public BaseLazyFragment() {
        super(0, 1, 0);
    }

    public void T3() {
        this.T3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisible : ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public void U3() {
        this.U3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisibleExceptFirst : ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public void V3() {
        this.V3();
        this.X3();
        Class v0 = this.getClass();
        String v0 = v0.getSimpleName();
        StringBuilder v1 = new StringBuilder();
        v1.append("onVisibleFirst : ");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("BaseLazyFragment", v0);
    }

    public abstract android.view.View W3(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2);

    public abstract void X3();

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        View p0 = this.W3(p0, p1, p2);
        return p0;
    }

    public final void showDialogFragment(androidx.fragment.app.DialogFragment p0) {
        t.f(p0, "dialogFragment");
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        if (v0 != 0) {
            FragmentManager v0 = this.getChildFragmentManager();
            Class v1 = p0.getClass();
            String v1 = v1.getSimpleName();
            p0.show(v0, v1);
        }
    }

}