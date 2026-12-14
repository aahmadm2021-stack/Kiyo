package com.kiyo.mobile.base.fragment;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.u;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.luck.picture.lib.config.PictureMimeType;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;
import java.util.Stack;
import vf.g;

public abstract class BaseMvpDialogFragment<V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends AbstractMvpDialogFragment<V, P> implements KeyEvent.Callback, mf.a, IActivityBase, qf.b {
    protected Context d;
    protected io.reactivex.disposables.a e;
    private boolean g;
    private boolean h;
    private boolean f = true;
    private boolean i = true;
    public Stack j = new Stack();
    private g k = null;

    public /* synthetic */ void E5(View view) {
        onReloadData();
    }

    public void addDisposable(io.reactivex.disposables.b bVar) {
        io.reactivex.disposables.a aVar = this.e;
        if (aVar == null || bVar == null) {
            return;
        }
        aVar.b(bVar);
    }

    protected boolean checkActivityValid() {
        return UIUtils.checkActivityValid(getActivity());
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

    public BaseMvpActivity getBaseMvpActivity() {
        return getActivity();
    }

    protected g getDialogManager() {
        if (getActivity() instanceof BaseMvpActivity) {
            return getBaseMvpActivity().getDialogManager();
        }
        if (this.k == null) {
            g gVar = new g(getActivity());
            this.k = gVar;
            gVar.o(false);
        }
        return this.k;
    }

    protected Fragment getFragmentInParent() {
        BaseMvpFragment parentFragment = getParentFragment();
        List listV0 = (parentFragment != null ? parentFragment.getChildFragmentManager() : getFragmentManager()).v0();
        if (listV0 != null) {
            int iIndexOf = listV0.indexOf(this);
            if (parentFragment != null && (parentFragment instanceof BaseMvpFragment)) {
                parentFragment.activityForResult.push(Integer.valueOf(iIndexOf));
            }
        }
        return parentFragment;
    }

    public View.OnClickListener getLoadListener() {
        return new View.OnClickListener() { // from class: com.kiyo.mobile.base.fragment.b
            public final void onClick(View view) {
                this.a.E5(view);
            }
        };
    }

    public abstract int getRootLayoutId();

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onActivityCreated(bundle);
        initiate();
        this.g = true;
        if (getUserVisibleHint() && !this.h && this.i) {
            this.i = false;
            onLazyLoadData();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        while (!this.j.isEmpty()) {
            Integer num = (Integer) this.j.pop();
            u childFragmentManager = getChildFragmentManager();
            if (childFragmentManager == null) {
                childFragmentManager = getFragmentManager();
            }
            if (childFragmentManager != null) {
                List listV0 = childFragmentManager.v0();
                if (listV0 != null && listV0.size() > num.intValue()) {
                    ((Fragment) listV0.get(num.intValue())).onActivityResult(i, i2, intent);
                }
            } else {
                LogUtil.e(((AbstractMvpDialogFragment) this).a, "嵌套fragment出现问题");
            }
        }
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
    }

    public void onAttach(Context context) {
        super/*androidx.fragment.app.DialogFragment*/.onAttach(context);
        CoreManager.addClient(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = new io.reactivex.disposables.a();
        this.d = getContext();
        onInitArguments(getArguments());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window = getDialog().getWindow();
        View viewInflate = LayoutInflater.from(getActivity()).inflate(getRootLayoutId(), window.findViewById(R.id.content), false);
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            window.setLayout(-1, dimens.getScreenHeight());
        } else {
            window.setLayout(-1, -1);
        }
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            viewInflate.setPadding(0, 0, 0, dimens.getStatusBarHeight());
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        window.setGravity(80);
        return viewInflate;
    }

    public void onDestroyView() {
        io.reactivex.disposables.a aVar = this.e;
        if (aVar != null) {
            aVar.dispose();
            this.e = null;
        }
        g gVar = this.k;
        if (gVar != null) {
            gVar.n();
            this.k = null;
        }
        this.i = true;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onDetach() {
        super/*androidx.fragment.app.DialogFragment*/.onDetach();
        CoreManager.removeClient(this);
    }

    protected void onInitArguments(Bundle bundle) {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 82) {
            showOptionsMenu();
        }
        if (i == 25) {
            ((AudioManager) getContext().getSystemService(PictureMimeType.MIME_TYPE_PREFIX_AUDIO)).adjustStreamVolume(0, -1, 5);
            return true;
        }
        if (i != 24) {
            return false;
        }
        ((AudioManager) getContext().getSystemService(PictureMimeType.MIME_TYPE_PREFIX_AUDIO)).adjustStreamVolume(0, 1, 5);
        return true;
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    protected void onLazyLoadData() {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super/*androidx.fragment.app.Fragment*/.onOptionsItemSelected(menuItem);
    }

    public void onReloadData() {
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        onFindViews();
        onSetListener();
    }

    public void setUserVisibleHint(boolean z) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(z);
        if (!z) {
            this.h = false;
            return;
        }
        if (this.g && !this.h && this.i) {
            this.i = false;
            this.h = true;
            onLazyLoadData();
        }
    }

    public void showLoading(int i, int i2) {
        showLoading(getView(), i, i2);
    }

    public void showNoData(int i, CharSequence charSequence) {
        showNoData(getView(), 0, charSequence);
    }

    protected void showOptionsMenu() {
    }

    public void startActivityForResult(Intent intent, int i) {
        Fragment fragmentInParent = getFragmentInParent();
        if (fragmentInParent == null) {
            super/*androidx.fragment.app.Fragment*/.startActivityForResult(intent, i);
        } else {
            fragmentInParent.startActivityForResult(intent, i);
        }
    }

    public void toast(int i) {
        ToastUtils.r(i);
    }

    public void showLoading(View view, int i, int i2) {
        showLoading(view, i, i2, 0);
    }

    public void showNoData(View view, int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            if (view == null) {
                LogUtil.d(((AbstractMvpDialogFragment) this).a, "xuwakao, showNoData view is NULL");
                return;
            }
            View viewFindViewById = view.findViewById(com.netease.nim.uikit.R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d(((AbstractMvpDialogFragment) this).a, "xuwakao, had not set layout id ");
                return;
            }
            NoDataFragment noDataFragmentG5 = NoDataFragment.G5(i, charSequence, this.f);
            noDataFragmentG5.C5(getLoadListener());
            getChildFragmentManager().o().t(viewFindViewById.getId(), noDataFragmentG5, "STATUS_TAG").j();
        }
    }

    public void toast(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ToastUtils.s(str);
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