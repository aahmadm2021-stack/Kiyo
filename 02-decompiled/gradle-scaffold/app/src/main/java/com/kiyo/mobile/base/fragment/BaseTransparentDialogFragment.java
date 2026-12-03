package com.kiyo.mobile.base.fragment;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;

// Source file: SourceFile
public abstract class BaseTransparentDialogFragment extends com.kiyo.mobile.base.fragment.BaseDialogFragment {
    public BaseTransparentDialogFragment() {
        super();
    }

    protected abstract int Q3();

    protected int R3() {
        return 0;
    }

    protected int S3() {
        return 17;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        int p1 = this.Q3();
        Dialog p2 = this.getDialog();
        Window p2 = p2.getWindow();
        View p2 = p2.findViewById(16908290);
        View p0 = p0.inflate(p1, ((ViewGroup) p2), 0);
        return p0;
    }

    public void onStart() {
        this.onStart();
        Dialog v0 = this.getDialog();
        Window v0 = v0.getWindow();
        v0.setLayout(-1, -2);
        ColorDrawable v1 = new ColorDrawable(0);
        v0.setBackgroundDrawable(v1);
        int v1 = this.R3();
        v0.setWindowAnimations(v1);
        int v1 = this.S3();
        v0.setGravity(v1);
    }

}