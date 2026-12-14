package com.kiyo.mobile.base.fragment;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.e0;
import androidx.fragment.app.u;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;

public abstract class BaseCustomDialogFragment extends AppCompatDialogFragment {
    protected Context a;

    private void F5(Window window) {
        window.setWindowAnimations(N5());
        window.setBackgroundDrawable(new ColorDrawable(I5()));
        window.setGravity(K5());
        O5(window);
    }

    public boolean D5() {
        return (getDialog() == null || isAdded() || getDialog().isShowing()) ? false : true;
    }

    protected void E5(Bundle bundle) {
    }

    protected void G5(View view) {
    }

    public boolean H5() {
        return (getDialog() == null || !getDialog().isShowing() || isRemoving()) ? false : true;
    }

    protected int I5() {
        return 0;
    }

    protected int J5() {
        return 0;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
    }

    protected boolean M5() {
        return false;
    }

    protected int N5() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void O5(Window window) {
        if (K5() != 80) {
            window.setLayout(-1, -1);
            return;
        }
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() > 0) {
            window.setLayout(-1, -1);
        } else if (dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) {
            window.setLayout(-1, -1);
        } else {
            window.setLayout(-1, dimens.getScreenHeight());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.a = context;
        CoreManager.addClient(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            E5(getArguments());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(J5(), window.findViewById(R.id.content), false);
        setCancelable(M5());
        F5(window);
        if (K5() == 80) {
            Dimens dimens = Dimens.INSTANCE;
            if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
                viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
            }
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        CoreManager.removeClient(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        G5(view);
        L5();
        initiate();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(u uVar, String str) {
        e0 e0VarO = uVar.o();
        e0VarO.w(4097);
        e0VarO.e(this, str);
        e0VarO.j();
    }
}