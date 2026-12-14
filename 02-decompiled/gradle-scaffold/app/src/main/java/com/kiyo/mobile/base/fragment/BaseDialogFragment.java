package com.kiyo.mobile.base.fragment;

import android.R;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.e0;
import androidx.fragment.app.u;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.tongdaxing.xchat_core.constant.Dimens;

public class BaseDialogFragment extends AppCompatDialogFragment {
    protected boolean a = false;

    private void D5(Window window) {
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(F5());
        H5(window);
    }

    protected int E5() {
        return 0;
    }

    protected int F5() {
        return 17;
    }

    protected boolean G5() {
        return false;
    }

    protected void H5(Window window) {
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
            this.a = false;
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
        super/*androidx.fragment.app.DialogFragment*/.onCancel(dialogInterface);
        this.a = false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(E5(), window.findViewById(R.id.content), false);
        setCancelable(G5());
        D5(window);
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
        }
        return viewInflate;
    }

    public void onDestroy() {
        this.a = false;
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onHiddenChanged(boolean z) {
        super/*androidx.fragment.app.Fragment*/.onHiddenChanged(z);
        this.a = !z;
    }

    public void onPause() {
        super/*androidx.fragment.app.Fragment*/.onPause();
        this.a = false;
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        this.a = true;
    }

    public void show(u uVar, String str) {
        e0 e0VarO = uVar.o();
        e0VarO.w(IRecyclerView.HEADER_VIEW);
        e0VarO.e(this, str).g((String) null);
        e0VarO.j();
    }
}