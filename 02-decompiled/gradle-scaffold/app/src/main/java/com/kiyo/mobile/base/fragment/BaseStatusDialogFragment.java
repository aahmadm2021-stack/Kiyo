package com.kiyo.mobile.base.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import f9.a;

// Source file: SourceFile
public abstract class BaseStatusDialogFragment extends androidx.appcompat.app.AppCompatDialogFragment implements f9.b {
    protected android.content.Context a;

    public BaseStatusDialogFragment() {
        super();
    }

    private void R3(android.view.Window p0) {
        ColorDrawable v0 = new ColorDrawable(0);
        p0.setBackgroundDrawable(v0);
        int v0 = this.W3();
        p0.setWindowAnimations(v0);
        int v0 = this.T3();
        p0.setGravity(v0);
        this.X3(p0);
    }

    protected void P3(android.os.Bundle p0) {
        return;
    }

    protected abstract void Q3(android.view.View p0, android.os.Bundle p1);

    protected abstract int S3();

    protected int T3() {
        return 17;
    }

    protected void U3() {
        return;
    }

    protected boolean V3() {
        return 0;
    }

    protected int W3() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void X3(android.view.Window p0) {
        int v0 = DisplayUtils.getScreenHeight(this.a);
        p0.setLayout(-2, v0);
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
        this.a = p0;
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
        int p2 = this.S3();
        View v0 = p1.findViewById(16908290);
        View p0 = p0.inflate(p2, ((ViewGroup) v0), 0);
        this.R3(p1);
        Dialog p1 = this.getDialog();
        boolean p2 = this.V3();
        p1.setCanceledOnTouchOutside(p2);
        return p0;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.Q3(p0, p1);
        this.U3();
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
        this.showLoading(p0, p1, p2, 0);
    }

    protected void showLoading(android.view.View p0, int p1, int p2, int p3) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            return;
        }
        View p0 = p0.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                if (p3 == 0) {
                    LoadingFragment p1 = LoadingFragment.Q3(p1, p2);
                } else {
                    LoadingFragment p1 = LoadingFragment.R3(p1, p2, p3);
                }
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
            }
        }
    }

    public void showNoData(int p0, CharSequence p1) {
        a.g(this, p0, p1);
    }

}