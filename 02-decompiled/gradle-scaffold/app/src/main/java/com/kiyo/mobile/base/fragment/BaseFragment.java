package com.kiyo.mobile.base.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import com.juxiao.library_utils.log.LogUtil;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.callback.IActivityBase;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;
import java.util.Stack;
import vf.g;

public abstract class BaseFragment extends Fragment implements KeyEvent.Callback, mf.a, com.tongdaxing.erban.libcommon.permission.a.c, u.m, IActivityBase, View.OnClickListener, qf.b {
    protected io.reactivex.disposables.a a;
    protected View b;
    protected Context c;
    public Stack d = new Stack();
    g e = null;
    private PermissionActivity.a f;

    public /* synthetic */ void D5(View view) {
        onReloadData();
    }

    public void C5() {
    }

    public void addDisposable(io.reactivex.disposables.b bVar) {
        io.reactivex.disposables.a aVar = this.a;
        if (aVar == null || bVar == null) {
            return;
        }
        aVar.b(bVar);
    }

    protected boolean checkActivityValid() {
        return UIUtils.checkActivityValid(getActivity());
    }

    protected Fragment getFragmentInParent() {
        Fragment parentFragment = getParentFragment();
        List listV0 = (parentFragment != null ? parentFragment.getChildFragmentManager() : getFragmentManager()).v0();
        if (listV0 != null) {
            int iIndexOf = listV0.indexOf(this);
            if (parentFragment != null && (parentFragment instanceof BaseFragment)) {
                ((BaseFragment) parentFragment).d.push(Integer.valueOf(iIndexOf));
            }
        }
        return parentFragment;
    }

    public View.OnClickListener getLoadListener() {
        return new View.OnClickListener() { // from class: com.kiyo.mobile.base.fragment.a
            public final void onClick(View view) {
                this.a.D5(view);
            }
        };
    }

    public abstract int getRootLayoutId();

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        restoreState(bundle);
        initiate();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        while (!this.d.isEmpty()) {
            Integer num = (Integer) this.d.pop();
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
                LogUtil.e("BaseFragment", "嵌套fragment出现问题");
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        this.a = new io.reactivex.disposables.a();
        CoreManager.addClient(this);
    }

    public void onBackStackChanged() {
    }

    public void onClick(View view) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = getContext();
        onInitArguments(getArguments());
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.b = layoutInflater.inflate(getRootLayoutId(), viewGroup, false);
        C5();
        return this.b;
    }

    public void onDetach() {
        super.onDetach();
        io.reactivex.disposables.a aVar = this.a;
        if (aVar != null) {
            aVar.dispose();
            this.a = null;
        }
        CoreManager.removeClient(this);
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    protected void onInitArguments(Bundle bundle) {
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 82) {
            return false;
        }
        showOptionsMenu();
        return false;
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

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    public void onPermissionsAllGranted() {
        PermissionActivity.a aVar = this.f;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onPermissionsDenied(int i, List list) {
        com.tongdaxing.erban.libcommon.permission.a.d(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, (DialogInterface.OnCancelListener) null, list);
    }

    public void onPermissionsGranted(int i, List list) {
    }

    public void onReloadData() {
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        com.tongdaxing.erban.libcommon.permission.a.h(i, strArr, iArr, this);
    }

    public void onStart() {
        super.onStart();
        getFragmentManager().j(this);
    }

    public void onStop() {
        super.onStop();
        getFragmentManager().h1(this);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        onFindViews();
        onSetListener();
    }

    protected void restoreState(Bundle bundle) {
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
            super.startActivityForResult(intent, i);
        } else {
            fragmentInParent.startActivityForResult(intent, i);
        }
    }

    public void showLoading(View view, int i, int i2) {
        showLoading(view, i, i2, 0);
    }

    public void showNoData(View view, int i, CharSequence charSequence) {
        if (checkActivityValid()) {
            if (view == null) {
                LogUtil.d("BaseFragment", "xuwakao, showNoData view is NULL");
                return;
            }
            View viewFindViewById = view.findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d("BaseFragment", "xuwakao, had not set layout id ");
                return;
            }
            NoDataFragment noDataFragmentF5 = NoDataFragment.F5(i, charSequence);
            noDataFragmentF5.C5(getLoadListener());
            getChildFragmentManager().o().t(viewFindViewById.getId(), noDataFragmentF5, "STATUS_TAG").j();
        }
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
        getChildFragmentManager().o().t(viewFindViewById.getId(), loadingFragmentF5, "STATUS_TAG").j();
    }
}