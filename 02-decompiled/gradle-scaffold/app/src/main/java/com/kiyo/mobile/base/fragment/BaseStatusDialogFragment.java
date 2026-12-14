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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.e0;
import androidx.fragment.app.u;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.xchat_core.constant.Dimens;
import vf.g;

public abstract class BaseStatusDialogFragment extends AppCompatDialogFragment implements mf.a {
    protected Context a;
    private g b;

    private void F5(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(K5());
        window.setGravity(H5());
        L5(window);
    }

    protected void D5(Bundle bundle) {
    }

    protected abstract void E5(View view, Bundle bundle);

    protected abstract int G5();

    protected int H5() {
        return 17;
    }

    protected void I5() {
    }

    protected boolean J5() {
        return false;
    }

    protected int K5() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void L5(Window window) {
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() > 0) {
            window.setLayout(-1, -1);
        } else if (dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) {
            window.setLayout(-1, -1);
        } else {
            window.setLayout(-1, dimens.getScreenHeight());
        }
    }

    public boolean checkActivityValid() {
        try {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return false;
            }
            if (activity.isFinishing()) {
                LogUtil.w("BaseStatusDialogFragment", "activity is finishing");
                return false;
            }
            if (!activity.isDestroyed()) {
                return true;
            }
            LogUtil.w("BaseStatusDialogFragment", "activity is isDestroyed");
            return false;
        } catch (Exception e) {
            LogUtil.w("BaseStatusDialogFragment", e);
            return true;
        }
    }

    public void dismiss() {
        try {
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hideStatus() {
        try {
            Fragment fragmentI0 = getChildFragmentManager().i0("STATUS_TAG");
            if (fragmentI0 != null) {
                getChildFragmentManager().o().r(fragmentI0).j();
            } else {
                LogUtil.d("BaseStatusDialogFragment", "xuwakao, status fragment is NULL");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onAttach(Context context) {
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        this.a = context;
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (getArguments() != null) {
            D5(getArguments());
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = layoutInflater.inflate(G5(), window.findViewById(R.id.content), false);
        F5(window);
        getDialog().setCanceledOnTouchOutside(J5());
        return viewInflate;
    }

    public void onDestroyView() {
        g gVar = this.b;
        if (gVar != null) {
            gVar.n();
            this.b = null;
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onViewCreated(View view, Bundle bundle) {
        E5(view, bundle);
        I5();
    }

    public void show(u uVar, String str) {
        e0 e0VarO = uVar.o();
        e0VarO.w(IRecyclerView.HEADER_VIEW);
        e0VarO.e(this, str);
        e0VarO.j();
    }

    public void showLoading() {
        showLoading(getView(), 0, 0);
    }

    public void showLoading(View view, int i, int i2) {
        showLoading(view, i, i2, 0);
    }

    protected void showLoading(View view, int i, int i2, int i3) {
        View viewFindViewById;
        LoadingFragment loadingFragmentF5;
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(com.netease.nim.uikit.R.id.status_layout)) == null || viewFindViewById.getId() == -1) {
            return;
        }
        if (i3 == 0) {
            loadingFragmentF5 = LoadingFragment.E5(i, i2);
        } else {
            loadingFragmentF5 = LoadingFragment.F5(i, i2, i3);
        }
        getChildFragmentManager().o().t(viewFindViewById.getId(), loadingFragmentF5, "STATUS_TAG").j();
    }
}