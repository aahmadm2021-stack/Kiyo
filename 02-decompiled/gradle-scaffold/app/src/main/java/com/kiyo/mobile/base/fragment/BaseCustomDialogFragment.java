package com.kiyo.mobile.base.fragment;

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
import com.kiyo.mobile.R;

// Source file: SourceFile
public abstract class BaseCustomDialogFragment extends androidx.appcompat.app.AppCompatDialogFragment {
    protected android.content.Context a;

    public BaseCustomDialogFragment() {
        super();
    }

    private void Q3(android.view.Window p0) {
        int v0 = this.Y3();
        p0.setWindowAnimations(v0);
        int v1 = this.T3();
        ColorDrawable v0 = new ColorDrawable(v1);
        p0.setBackgroundDrawable(v0);
        int v0 = this.V3();
        p0.setGravity(v0);
        this.Z3(p0);
    }

    protected void P3(android.os.Bundle p0) {
        return;
    }

    protected void R3(android.view.View p0) {
        return;
    }

    public boolean S3() {
        Dialog v0 = this.getDialog();
        if (v0 != 0) {
            Dialog v0 = this.getDialog();
            boolean v0 = v0.isShowing();
            if (v0 != 0) {
                boolean v0 = this.isRemoving();
                if (v0 == 0) {
                } else {
                }
                return 0;
            }
        }
    }

    protected int T3() {
        return 0;
    }

    protected int U3() {
        return 0;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        return;
    }

    protected boolean X3() {
        return 0;
    }

    protected int Y3() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void Z3(android.view.Window p0) {
        p0.setLayout(-2, -2);
    }

    public void dismiss() {
        try {
            this.dismissAllowingStateLoss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
        return;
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
        Dialog p0 = this.getDialog();
        Window p0 = p0.getWindow();
        FragmentActivity p1 = this.getActivity();
        LayoutInflater p1 = LayoutInflater.from(p1);
        int p2 = this.U3();
        View v0 = p0.findViewById(16908290);
        View p1 = p1.inflate(p2, ((ViewGroup) v0), 0);
        boolean p2 = this.X3();
        this.setCancelable(p2);
        this.Q3(p0);
        return p1;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.R3(p0);
        this.W3();
        this.initiate();
    }

    public void show(androidx.fragment.app.FragmentManager p0, String p1) {
        z p0 = p0.q();
        p0.w(4097);
        p0.e(this, p1);
        p0.j();
    }

}