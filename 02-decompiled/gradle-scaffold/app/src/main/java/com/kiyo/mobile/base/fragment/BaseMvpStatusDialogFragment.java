package com.kiyo.mobile.base.fragment;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.e0;
import androidx.fragment.app.u;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.netease.nim.uikit.common.ui.recyclerview.adapter.IRecyclerView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import vf.g;

public abstract class BaseMvpStatusDialogFragment<V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends AbstractMvpDialogFragment<V, P> implements mf.a, qf.b {
    protected Context d;
    private g e;
    protected io.reactivex.disposables.a f;

    public /* synthetic */ void J5(View view) {
        onReloadData();
    }

    public void E5(View view) {
        ((InputMethodManager) this.d.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    protected void F5(Bundle bundle) {
    }

    protected abstract void G5(View view, Bundle bundle);

    public void H5(Window window) {
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(P5());
        window.setGravity(M5());
        Q5(window);
    }

    public boolean I5() {
        return (getDialog() == null || !getDialog().isShowing() || isRemoving()) ? false : true;
    }

    protected void K5() {
    }

    protected abstract int L5();

    protected int M5() {
        return 17;
    }

    protected void N5() {
    }

    protected boolean O5() {
        return false;
    }

    protected int P5() {
        return R.style.WindowScaleAnimationStyle;
    }

    protected void Q5(Window window) {
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() > 0) {
            window.setLayout(-1, -1);
        } else if (dimens.getDecorViewPaddingBottom() > 0 || dimens.getNewInsetsBottom() <= 0) {
            window.setLayout(-1, -1);
        } else {
            window.setLayout(-1, dimens.getScreenHeight());
        }
    }

    public void addDisposable(io.reactivex.disposables.b bVar) {
        io.reactivex.disposables.a aVar = this.f;
        if (aVar == null || bVar == null) {
            return;
        }
        aVar.b(bVar);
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

    public void dismissDialog() {
        getDialogManager().f();
    }

    public void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public g getDialogManager() {
        BaseMvpActivity activity = getActivity();
        if (activity instanceof BaseMvpActivity) {
            return activity.getDialogManager();
        }
        if (this.e == null) {
            g gVar = new g(activity);
            this.e = gVar;
            gVar.o(false);
        }
        return this.e;
    }

    public View.OnClickListener getLoadListener() {
        return new View.OnClickListener() { // from class: com.kiyo.mobile.base.fragment.d
            public final void onClick(View view) {
                this.a.J5(view);
            }
        };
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
        CoreManager.addClient(this);
        this.d = context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f = new io.reactivex.disposables.a();
        if (getArguments() != null) {
            F5(getArguments());
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(L5(), window.findViewById(R.id.content), false);
        H5(window);
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
        }
        setCancelable(O5());
        return viewInflate;
    }

    public void onDestroyView() {
        io.reactivex.disposables.a aVar = this.f;
        if (aVar != null) {
            aVar.dispose();
            this.f = null;
        }
        g gVar = this.e;
        if (gVar != null) {
            gVar.n();
            this.e = null;
        }
        CoreManager.removeClient(this);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    protected void onReloadData() {
    }

    public void onViewCreated(View view, Bundle bundle) {
        G5(view, bundle);
        N5();
        K5();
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

    public void showNoData(CharSequence charSequence) {
        showNoData(0, charSequence);
    }

    public void toast(String str) {
        ToastUtils.s(str);
    }

    public void showLoading(View view, int i, int i2) {
        View viewFindViewById;
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(com.netease.nim.uikit.R.id.status_layout)) == null) {
            return;
        }
        getChildFragmentManager().o().t(viewFindViewById.getId(), i2 == 0 ? LoadingFragment.D5() : LoadingFragment.E5(i, i2), "STATUS_TAG").j();
    }

    public void showNoData(int i, CharSequence charSequence) {
        showNoData(getView(), i, charSequence);
    }

    public void toast(int i) {
        ToastUtils.s(getString(i));
    }

    public void showNoData(View view, int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            if (view == null) {
                LogUtil.e(((AbstractMvpDialogFragment) this).a, "xuwakao, showNoData view is NULL");
                return;
            }
            View viewFindViewById = view.findViewById(com.netease.nim.uikit.R.id.status_layout);
            if (viewFindViewById != null && viewFindViewById.getId() != -1) {
                NoDataFragment noDataFragmentF5 = NoDataFragment.F5(i, charSequence);
                noDataFragmentF5.C5(getLoadListener());
                getChildFragmentManager().o().t(viewFindViewById.getId(), noDataFragmentF5, "STATUS_TAG").j();
                return;
            }
            LogUtil.e(((AbstractMvpDialogFragment) this).a, "xuwakao, had not set layout id ");
        }
    }
}