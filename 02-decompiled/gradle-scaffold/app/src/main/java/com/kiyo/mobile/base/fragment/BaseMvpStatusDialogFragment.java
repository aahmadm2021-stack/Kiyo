package com.kiyo.mobile.base.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import f9.a;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/tongdaxing/erban/libcommon/base/AbstractMvpDialogFragment<TV;TP;>;Lf9/b;
public abstract class BaseMvpStatusDialogFragment extends com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment implements f9.b {
    protected android.content.Context d;
    private com.tongdaxing.erban.libcommon.widget.dialog.i e;

    public BaseMvpStatusDialogFragment() {
        super();
    }

    public static void P3(com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment p0, android.view.View p1) {
        p0.U3(p1);
    }

    private void T3(android.view.Window p0) {
        ColorDrawable v0 = new ColorDrawable(0);
        p0.setBackgroundDrawable(v0);
        int v0 = this.a4();
        p0.setWindowAnimations(v0);
        int v0 = this.X3();
        p0.setGravity(v0);
        this.b4(p0);
    }

    private void U3(android.view.View p0) {
        this.onReloadData();
    }

    public void Q3(android.view.View p0) {
        Object v0 = this.d.getSystemService("input_method");
        IBinder p0 = p0.getWindowToken();
        ((InputMethodManager) v0).hideSoftInputFromWindow(p0, 0);
    }

    protected void R3(android.os.Bundle p0) {
        return;
    }

    protected abstract void S3(android.view.View p0, android.os.Bundle p1);

    protected void V3() {
        return;
    }

    protected abstract int W3();

    protected int X3() {
        return 17;
    }

    protected void Y3() {
        return;
    }

    protected boolean Z3() {
        return 0;
    }

    protected int a4() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void b4(android.view.Window p0) {
        int v0 = DisplayUtils.getScreenHeight(this.d);
        p0.setLayout(-1, v0);
    }

    public boolean checkActivityValid() {
        try {
            FragmentActivity v1 = this.getActivity();
            if (v1 == 0) {
                return 0;
            }
            boolean v3 = v1.isFinishing();
            if (v3 != 0) {
                LogUtil.w("BaseStatusDialogFragment", "activity is finishing");
                return 0;
            }
            boolean v1 = "activity is finishing".isDestroyed();
            if (v1 != 0) {
                LogUtil.w("BaseStatusDialogFragment", "activity is isDestroyed");
            }
            return 0;
            catch (Exception e) {
                LogUtil.w("BaseStatusDialogFragment", e);
                return 1;
            }
        }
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

    public android.view.View$OnClickListener getLoadListener() {
        d v0 = new d(this);
        return v0;
    }

    public void hideStatus() {
        try {
            FragmentManager v0 = this.getChildFragmentManager();
            Fragment v0 = v0.k0("STATUS_TAG");
            if (v0 != 0) {
                FragmentManager v1 = this.getChildFragmentManager();
                z v1 = v1.q();
                z v0 = v1.r(v0);
                v0.j();
            } else {
                LogUtil.d("BaseStatusDialogFragment", "xuwakao, status fragment is NULL");
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void onAttach(android.content.Context p0) {
        this.onAttach(p0);
        CoreManager.addClient(this);
        this.d = p0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            Bundle p0 = this.getArguments();
            this.R3(p0);
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p0 = this.getDialog();
        Window p0 = p0.getWindow();
        FragmentActivity p1 = this.getActivity();
        LayoutInflater p1 = LayoutInflater.from(p1);
        int p2 = this.W3();
        View v0 = p0.findViewById(16908290);
        View p1 = p1.inflate(p2, ((ViewGroup) v0), 0);
        this.T3(p0);
        boolean p0 = this.Z3();
        this.setCancelable(p0);
        return p1;
    }

    public void onDestroyView() {
        if (this.e != 0) {
            this.e.l();
            this.e = 0;
        }
        CoreManager.removeClient(this);
        this.onDestroyView();
    }

    protected void onReloadData() {
        return;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.S3(p0, p1);
        this.Y3();
        this.V3();
    }

    public void show(androidx.fragment.app.FragmentManager p0, String p1) {
        z p0 = p0.q();
        p0.w(4097);
        p0.e(this, p1);
        p0.j();
    }

    public void showLoading() {
        View v0 = this.getView();
        this.showLoading(v0, 0, 0);
    }

    public void showLoading(int p0, int p1) {
        a.b(this, p0, p1);
    }

    public void showLoading(android.view.View p0, int p1, int p2) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            return;
        }
        View p0 = p0.findViewById(R.id.status_layout);
        if (p0 == 0) {
            return;
        }
        if (p2 == 0) {
            LoadingFragment p1 = LoadingFragment.P3();
        } else {
            LoadingFragment p1 = LoadingFragment.Q3(p1, p2);
        }
        FragmentManager p2 = this.getChildFragmentManager();
        z p2 = p2.q();
        int p0 = p0.getId();
        z p0 = p2.t(p0, p1, "STATUS_TAG");
        p0.j();
    }

    public void showNetworkErr() {
        a.e(this);
    }

    public void showNoData(int p0, CharSequence p1) {
        View v0 = this.getView();
        this.showNoData(v0, p0, p1);
    }

    public void showNoData(android.view.View p0, int p1, CharSequence p2) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            LogUtil.e(this.a, "xuwakao, showNoData view is NULL");
            return;
        }
        View p0 = this.a.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                NoDataFragment p1 = NoDataFragment.R3("xuwakao, showNoData view is NULL", p2);
                View$OnClickListener p2 = this.getLoadListener();
                p1.O3(p2);
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
                return;
            }
        }
        LogUtil.e(this.a, "xuwakao, had not set layout id ");
    }

    public void showNoData(CharSequence p0) {
        this.showNoData(0, p0);
    }

    public void toast(int p0) {
        String p0 = this.getString(p0);
        ToastUtils.s(p0);
    }

    public void toast(String p0) {
        ToastUtils.s(p0);
    }

}