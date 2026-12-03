package com.kiyo.mobile.base.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.widget.dialog.i;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/tongdaxing/erban/libcommon/base/AbstractMvpDialogFragment<TV;TP;>;
public abstract class BaseStatusMvpDialogFragment extends com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment {
    protected android.content.Context d;
    private com.tongdaxing.erban.libcommon.widget.dialog.i e;

    public BaseStatusMvpDialogFragment() {
        super();
    }

    private void R3(android.view.Window p0) {
        ColorDrawable v0 = new ColorDrawable(0);
        p0.setBackgroundDrawable(v0);
        int v0 = this.X3();
        p0.setWindowAnimations(v0);
        int v0 = this.U3();
        p0.setGravity(v0);
        this.Y3(p0);
    }

    protected void P3(android.os.Bundle p0) {
        return;
    }

    protected abstract void Q3(android.view.View p0, android.os.Bundle p1);

    protected void S3() {
        return;
    }

    protected abstract int T3();

    protected int U3() {
        return 17;
    }

    protected abstract void V3();

    protected boolean W3() {
        return 0;
    }

    protected int X3() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void Y3(android.view.Window p0) {
        int v0 = DisplayUtils.getScreenHeight(this.d);
        p0.setLayout(-1, v0);
    }

    public void dismiss() {
        try {
            this.dismissAllowingStateLoss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialog() {
        i v0 = this.getDialogManager();
        v0.e();
    }

    public void finish() {
        FragmentActivity v0 = this.getActivity();
        if (v0 != 0) {
            v0.finish();
        }
    }

    public com.tongdaxing.erban.libcommon.widget.dialog.i getDialogManager() {
        FragmentActivity v0 = this.getActivity();
        if ((v0 instanceof BaseMvpActivity) != 0) {
            i v0 = ((BaseMvpActivity) v0).getDialogManager();
            return v0;
        }
        if (this.e == 0) {
            i v1 = new i(v0);
            this.e = v1;
            v1.m(0);
        }
        return this.e;
    }

    public void onAttach(android.content.Context p0) {
        this.onAttach(p0);
        this.d = p0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            Bundle p0 = this.getArguments();
            this.P3(p0);
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p1 = this.getDialog();
        Window p1 = p1.getWindow();
        int p2 = this.T3();
        View v0 = p1.findViewById(16908290);
        View p0 = p0.inflate(p2, ((ViewGroup) v0), 0);
        this.R3(p1);
        boolean p1 = this.W3();
        this.setCancelable(p1);
        return p0;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.Q3(p0, p1);
        this.V3();
        this.S3();
    }

    public void show(androidx.fragment.app.FragmentManager p0, String p1) {
        z p0 = p0.q();
        p0.w(4097);
        p0.e(this, p1);
        p0.j();
    }

    public void toast(int p0) {
        String p0 = this.getString(p0);
        ToastUtils.s(p0);
    }

    public void toast(String p0) {
        ToastUtils.s(p0);
    }

}