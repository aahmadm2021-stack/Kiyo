package com.kiyo.mobile.base.fragment;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;

// Source file: SourceFile
public class BaseDialogFragment extends androidx.appcompat.app.AppCompatDialogFragment {
    protected boolean a;

    public BaseDialogFragment() {
        super();
        this.a = 0;
    }

    public boolean P3() {
        return this.a;
    }

    public void dismiss() {
        try {
            this.a = 0;
            this.dismissAllowingStateLoss();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onCancel(android.content.DialogInterface p0) {
        this.onCancel(p0);
        this.a = 0;
    }

    public void onDestroy() {
        this.a = 0;
        this.onDestroy();
    }

    public void onHiddenChanged(boolean p0) {
        this.onHiddenChanged(p0);
        this.a = (p0 ^ 1);
    }

    public void onPause() {
        this.onPause();
        this.a = 0;
    }

    public void onResume() {
        this.onResume();
        this.a = 1;
    }

    public void show(androidx.fragment.app.FragmentManager p0, String p1) {
        z p0 = p0.q();
        p0.w(4097);
        z p1 = p0.e(this, p1);
        p1.g(0);
        p0.j();
    }

}