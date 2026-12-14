package com.tongdaxing.erban.libcommon.common.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ToastUtils;
import kf.g;

public abstract class AbsStatusFragment extends Fragment {
    protected View.OnClickListener a;

    public void B5() {
        ToastUtils.r(g.N);
    }

    public void C5(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }
}