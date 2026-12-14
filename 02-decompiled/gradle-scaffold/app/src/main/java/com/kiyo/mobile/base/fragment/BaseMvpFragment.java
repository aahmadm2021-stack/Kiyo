package com.kiyo.mobile.base.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.u;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.luck.picture.lib.config.PictureMimeType;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;
import java.util.Stack;
import vf.g;

public abstract class BaseMvpFragment<V extends com.tongdaxing.erban.libcommon.base.a, P extends AbstractMvpPresenter<V>> extends AbstractMvpFragment<V, P> implements KeyEvent.Callback, mf.a, IActivityBase, qf.b, com.tongdaxing.erban.libcommon.permission.a.c {
    protected static final int RC_PERM = 123;
    private static final String STATUS_TAG = "STATUS_TAG";
    protected io.reactivex.disposables.a mCompositeDisposable;
    protected Context mContext;
    private boolean mIsInitView;
    private boolean mIsLoaded;
    private PermissionActivity.a mListener;
    protected View mView;
    protected boolean isLazyLoaded = false;
    private boolean isClickReload = true;
    private boolean mIsDestroyView = true;
    public Stack<Integer> activityForResult = new Stack<>();
    private g mDialogManager = null;

    public /* synthetic */ void C5(View view) {
        onReloadData();
    }

    public void addDisposable(io.reactivex.disposables.b bVar) {
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar == null || bVar == null) {
            return;
        }
        aVar.b(bVar);
    }

    protected boolean checkActivityValid() {
        return UIUtils.checkActivityValid(getActivity());
    }

    public void checkPermission(PermissionActivity.a aVar, int i, String... strArr) {
        this.mListener = aVar;
        if (!com.tongdaxing.erban.libcommon.permission.a.g(getContext(), strArr)) {
            com.tongdaxing.erban.libcommon.permission.a.j(this, getString(i), 123, strArr);
            return;
        }
        PermissionActivity.a aVar2 = this.mListener;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void dismissDialog() {
        if (UIUtils.checkActivityValid(getActivity())) {
            getDialogManager().f();
        }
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

    public g getDialogManager() {
        if (getActivity() instanceof BaseMvpActivity) {
            return getBaseMvpActivity().getDialogManager();
        }
        if (this.mDialogManager == null) {
            g gVar = new g(getActivity());
            this.mDialogManager = gVar;
            gVar.o(false);
        }
        return this.mDialogManager;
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
        return new View.OnClickListener() { // from class: com.kiyo.mobile.base.fragment.c
            public final void onClick(View view) {
                this.a.C5(view);
            }
        };
    }

    public abstract int getRootLayoutId();

    public void hideStatus() {
        Fragment fragmentI0 = getChildFragmentManager().i0(STATUS_TAG);
        if (fragmentI0 != null) {
            getChildFragmentManager().o().r(fragmentI0).j();
        } else {
            LogUtil.d(((AbstractMvpFragment) this).TAG, "xuwakao, status fragment is NULL");
        }
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        while (!this.activityForResult.isEmpty()) {
            Integer num = (Integer) this.activityForResult.pop();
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
                LogUtil.d(((AbstractMvpFragment) this).TAG, "嵌套fragment出现问题");
            }
        }
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
    }

    public void onAttach(Context context) {
        super/*androidx.fragment.app.Fragment*/.onAttach(context);
        CoreManager.addClient(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mCompositeDisposable = new io.reactivex.disposables.a();
        this.mContext = getContext();
        onInitArguments(getArguments());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCreateRootView = createRootView(layoutInflater, viewGroup);
        if (viewCreateRootView == null) {
            this.mView = layoutInflater.inflate(getRootLayoutId(), viewGroup, false);
        } else {
            this.mView = viewCreateRootView;
        }
        onFindViews();
        return this.mView;
    }

    public void onDestroyView() {
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.dispose();
            this.mCompositeDisposable = null;
        }
        g gVar = this.mDialogManager;
        if (gVar != null) {
            gVar.n();
            this.mDialogManager = null;
        }
        this.mIsDestroyView = true;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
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
        this.isLazyLoaded = true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super/*androidx.fragment.app.Fragment*/.onOptionsItemSelected(menuItem);
    }

    public void onPermissionsAllGranted() {
        PermissionActivity.a aVar = this.mListener;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onPermissionsDenied(int i, List<String> list) {
        com.tongdaxing.erban.libcommon.permission.a.d(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, (DialogInterface.OnCancelListener) null, list);
    }

    public void onPermissionsGranted(int i, List<String> list) {
    }

    public void onReloadData() {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        com.tongdaxing.erban.libcommon.permission.a.h(i, strArr, iArr, this);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        onSetListener();
        if (this.mIsInitView) {
            return;
        }
        this.mIsInitView = true;
        initiate();
        restoreState(bundle);
        if (getUserVisibleHint() && !this.mIsLoaded && this.mIsDestroyView) {
            this.mIsDestroyView = false;
            this.mIsLoaded = true;
            onLazyLoadData();
        }
    }

    protected void restoreState(Bundle bundle) {
    }

    public void setClickReload(boolean z) {
        this.isClickReload = z;
    }

    public void setUserVisibleHint(boolean z) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(z);
        if (!z) {
            this.mIsLoaded = false;
            return;
        }
        if (this.mIsInitView && !this.mIsLoaded && this.mIsDestroyView) {
            this.mIsDestroyView = false;
            this.mIsLoaded = true;
            onLazyLoadData();
        }
    }

    public void showDialog(BaseDialogFragment baseDialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || baseDialogFragment == null) {
            return;
        }
        baseDialogFragment.show(getChildFragmentManager(), getClass().getSimpleName());
    }

    public void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getChildFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    public void showLoading(View view) {
        showLoading(view, 0, 0);
    }

    public void showNetworkErr() {
        if (checkActivityValid()) {
            if (getView() == null) {
                LogUtil.d(((AbstractMvpFragment) this).TAG, "xuwakao, showNetworkErr view is NULL");
                return;
            }
            View viewFindViewById = getView().findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d(((AbstractMvpFragment) this).TAG, "xuwakao, had not set layout id ");
                return;
            }
            NetworkErrorFragment networkErrorFragmentF5 = NetworkErrorFragment.F5(this.isClickReload);
            networkErrorFragmentF5.C5(getLoadListener());
            getChildFragmentManager().o().t(viewFindViewById.getId(), networkErrorFragmentF5, STATUS_TAG).j();
        }
    }

    public void showNoData() {
        showNoData(0, "");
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

    public void showLoading(int i, int i2) {
        showLoading(getView(), i, i2);
    }

    public void showNoData(CharSequence charSequence) {
        showNoData(0, charSequence);
    }

    public void toast(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ToastUtils.s(str);
    }

    public void showDialogFragment(BaseStatusDialogFragment baseStatusDialogFragment) {
        if (!UIUtils.checkActivityValid(getActivity()) || baseStatusDialogFragment == null) {
            return;
        }
        baseStatusDialogFragment.show(getChildFragmentManager(), baseStatusDialogFragment.getClass().getSimpleName());
    }

    public void showLoading(View view, int i, int i2) {
        showLoading(view, i, i2, 0);
    }

    public void showNoData(int i, CharSequence charSequence) {
        showNoData(getView(), i, charSequence);
    }

    protected void showLoading(View view, int i, int i2, int i3) {
        View viewFindViewById;
        LoadingFragment loadingFragmentF5;
        if (!checkActivityValid() || view == null || (viewFindViewById = view.findViewById(R.id.status_layout)) == null || viewFindViewById.getId() == -1) {
            return;
        }
        if (i3 == 0) {
            loadingFragmentF5 = LoadingFragment.E5(i, i2);
        } else {
            loadingFragmentF5 = LoadingFragment.F5(i, i2, i3);
        }
        getChildFragmentManager().o().t(viewFindViewById.getId(), loadingFragmentF5, STATUS_TAG).j();
    }

    public void showNoData(View view, int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            if (view == null) {
                LogUtil.d(((AbstractMvpFragment) this).TAG, "xuwakao, showNoData view is NULL");
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById != null && viewFindViewById.getId() != -1) {
                NoDataFragment noDataFragmentG5 = NoDataFragment.G5(i, charSequence, this.isClickReload);
                noDataFragmentG5.C5(getLoadListener());
                getChildFragmentManager().o().t(viewFindViewById.getId(), noDataFragmentG5, STATUS_TAG).j();
                return;
            }
            LogUtil.d(((AbstractMvpFragment) this).TAG, "xuwakao, had not set layout id ");
        }
    }
}