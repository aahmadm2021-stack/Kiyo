package com.kiyo.mobile.base.fragment;

import android.R;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

public abstract class BaseTransparentDialogFragment extends BaseDialogFragment {
    protected abstract int I5();

    protected int J5() {
        return 0;
    }

    protected int K5() {
        return 17;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseDialogFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(I5(), getDialog().getWindow().findViewById(R.id.content), false);
    }

    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Window window = getDialog().getWindow();
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(J5());
        window.setGravity(K5());
    }
}