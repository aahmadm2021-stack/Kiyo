package com.kiyo.mobile.base.fragment;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.e0;
import androidx.fragment.app.u;
import com.blankj.utilcode.util.ToastUtils;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.xchat_core.constant.Dimens;
import vf.g;

public abstract class BaseStatusMvpDialogFragment<V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends AbstractMvpDialogFragment<V, P> {
    protected Context d;
    private g e;

    private void F5(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(L5());
        window.setGravity(I5());
        M5(window);
    }

    protected void D5(Bundle bundle) {
    }

    protected abstract void E5(View view, Bundle bundle);

    protected void G5() {
    }

    protected abstract int H5();

    protected int I5() {
        return 17;
    }

    protected abstract void J5();

    protected boolean K5() {
        return false;
    }

    protected int L5() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void M5(Window window) {
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() > 0) {
            window.setLayout(-1, -1);
        } else if (dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) {
            window.setLayout(-1, -1);
        } else {
            window.setLayout(-1, dimens.getScreenHeight());
        }
    }

    public void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialog() {
        getDialogManager().f();
    }

    public void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public g getDialogManager() {
        BaseMvpActivity activity = getActivity();
        if (activity instanceof BaseMvpActivity) {
            return activity.getDialogManager();
        }
        if (this.e == null) {
            g gVar = new g(activity);
            this.e = gVar;
            gVar.o(false);
        }
        return this.e;
    }

    public void onAttach(Context context) {
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        this.d = context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            D5(getArguments());
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = layoutInflater.inflate(H5(), window.findViewById(R.id.content), false);
        F5(window);
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
        }
        setCancelable(K5());
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        E5(view, bundle);
        J5();
        G5();
    }

    public void show(u uVar, String str) {
        e0 e0VarO = uVar.o();
        e0VarO.w(IRecyclerView.HEADER_VIEW);
        e0VarO.e(this, str);
        e0VarO.j();
    }

    public void toast(String str) {
        ToastUtils.s(str);
    }

    public void toast(int i) {
        ToastUtils.s(getString(i));
    }
}