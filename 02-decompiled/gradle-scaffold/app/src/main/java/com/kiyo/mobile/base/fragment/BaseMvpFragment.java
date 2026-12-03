package com.kiyo.mobile.base.fragment;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.a;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import f9.a;
import io.reactivex.disposables.a;
import java.util.AbstractCollection;
import java.util.List;
import java.util.Stack;
import q9.a;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/tongdaxing/erban/libcommon/base/AbstractMvpFragment<TV;TP;>;Landroid/view/KeyEvent$Callback;Lf9/b;Lcom/tongdaxing/xchat_core/callback/IActivityBase;Lj9/b;Lcom/tongdaxing/erban/libcommon/permission/a$c;
public abstract class BaseMvpFragment extends com.tongdaxing.erban.libcommon.base.AbstractMvpFragment implements android.view.KeyEvent$Callback, f9.b, com.tongdaxing.xchat_core.callback.IActivityBase, j9.b, com.tongdaxing.erban.libcommon.permission.a$c {
    protected static final int RC_PERM;
    private static final String STATUS_TAG;
    public java.util.Stack activityForResult;
    private boolean isClickReload;
    protected boolean isLazyLoaded;
    protected io.reactivex.disposables.a mCompositeDisposable;
    protected android.content.Context mContext;
    private com.tongdaxing.erban.libcommon.widget.dialog.i mDialogManager;
    private boolean mIsDestroyView;
    private boolean mIsInitView;
    private boolean mIsLoaded;
    private com.tongdaxing.erban.libcommon.permission.PermissionActivity$a mListener;
    protected android.view.View mView;

    public BaseMvpFragment() {
        super();
        this.isLazyLoaded = 0;
        this.isClickReload = 1;
        this.mIsDestroyView = 1;
        Stack v0 = new Stack();
        this.activityForResult = v0;
        this.mDialogManager = 0;
    }

    public static void N3(com.kiyo.mobile.base.fragment.BaseMvpFragment p0, android.view.View p1) {
        p0.O3(p1);
    }

    private void O3(android.view.View p0) {
        this.onReloadData();
    }

    public void addDisposable(io.reactivex.disposables.b p0) {
        if (this.mCompositeDisposable != 0) {
            if (p0 != 0) {
                this.mCompositeDisposable.b(p0);
            }
        }
    }

    protected boolean checkActivityValid() {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        return v0;
    }

    public void checkPermission(com.tongdaxing.erban.libcommon.permission.PermissionActivity$a p0, int p1, String[] p2) {
        this.mListener = p0;
        Context p0 = this.getContext();
        boolean p0 = a.g(p0, p2);
        if (p0 != 0) {
            if (this.mListener != 0) {
                this.mListener.a();
                String p0 = this.getString(p1);
                a.j(this, p0, 123, p2);
            }
        }
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        return 0;
    }

    public void dismissDialog() {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        v0.e();
    }

    public void finish() {
        FragmentActivity v0 = this.getActivity();
        if (v0 != 0) {
            v0.finish();
        }
    }

    public com.kiyo.mobile.base.activity.BaseMvpActivity getBaseMvpActivity() {
        FragmentActivity v0 = this.getActivity();
        return ((BaseMvpActivity) v0);
    }

    public com.tongdaxing.erban.libcommon.widget.dialog.i getDialogManager() {
        FragmentActivity v0 = this.getActivity();
        if ((v0 instanceof BaseMvpActivity) != 0) {
            BaseMvpActivity v0 = this.getBaseMvpActivity();
            i v0 = v0.getDialogManager();
            return v0;
        }
        if (this.mDialogManager == 0) {
            FragmentActivity v1 = this.getActivity();
            i v0 = new i(v1);
            this.mDialogManager = v0;
            v0.m(0);
        }
        return this.mDialogManager;
    }

    protected androidx.fragment.app.Fragment getFragmentInParent() {
        Fragment v0 = this.getParentFragment();
        if (v0 != 0) {
            FragmentManager v1 = v0.getChildFragmentManager();
        } else {
            FragmentManager v1 = this.getFragmentManager();
        }
        List v1 = v1.x0();
        if (v1 != 0) {
            int v1 = v1.indexOf(this);
            if (v0 != 0) {
                if ((v0 instanceof BaseMvpFragment) != 0) {
                    Integer v1 = Integer.valueOf(v1);
                    ((BaseMvpFragment) v0).activityForResult.push(v1);
                }
            }
        }
        return v0;
    }

    public android.view.View$OnClickListener getLoadListener() {
        c v0 = new c(this);
        return v0;
    }

    public abstract int getRootLayoutId();

    public void hideStatus() {
        FragmentManager v0 = this.getChildFragmentManager();
        Fragment v0 = v0.k0("STATUS_TAG");
        if (v0 != 0) {
            FragmentManager v1 = this.getChildFragmentManager();
            z v1 = v1.q();
            z v0 = v1.r(v0);
            v0.j();
        } else {
            LogUtil.d(this.TAG, "xuwakao, status fragment is NULL");
        }
    }

    public void initiate() {
        a.a(this);
    }

    public void onActivityCreated(android.os.Bundle p0) {
        this.onActivityCreated(p0);
        this.restoreState(p0);
        this.initiate();
        this.mIsInitView = 1;
        boolean p0 = this.getUserVisibleHint();
        if (p0 != 0) {
            if (this.mIsLoaded == 0) {
                if (this.mIsDestroyView != 0) {
                    this.mIsDestroyView = 0;
                    this.onLazyLoadData();
                }
            }
        }
    }

    public void onActivityResult(int p0, int p1, android.content.Intent p2) {
        boolean v0 = this.activityForResult.isEmpty();
        if (v0 == 0) {
            Object v0 = this.activityForResult.pop();
            FragmentManager v1 = this.getChildFragmentManager();
            if (v1 == 0) {
                FragmentManager v1 = this.getFragmentManager();
            }
            if (v1 != 0) {
                List v1 = v1.x0();
                if (v1 == 0) { /* -> :cond_0 */ }
                int v2 = v1.size();
                int v3 = ((Integer) v0).intValue();
                if (v2 <= v3) { /* -> :cond_0 */ }
                int v0 = ((Integer) v0).intValue();
                Object v0 = v1.get(v0);
                ((Fragment) v0).onActivityResult(p0, p1, p2);
                // loop back -> :goto_0
            }
            LogUtil.d(this.TAG, "嵌套fragment出现问题");
            // loop back -> :goto_0
        }
        this.onActivityResult(p0, p1, p2);
    }

    public void onAttach(android.content.Context p0) {
        this.onAttach(p0);
        CoreManager.addClient(this);
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        a p0 = new a();
        this.mCompositeDisposable = p0;
        Context p0 = this.getContext();
        this.mContext = p0;
        Bundle p0 = this.getArguments();
        this.onInitArguments(p0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        View p2 = this.createRootView(p0, p1);
        if (p2 == 0) {
            int p2 = this.getRootLayoutId();
            View p0 = p0.inflate(p2, p1, 0);
            this.mView = p0;
        } else {
            this.mView = p2;
        }
        this.onFindViews();
        return this.mView;
    }

    public void onDestroyView() {
        if (this.mCompositeDisposable != 0) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = 0;
        }
        if (this.mDialogManager != 0) {
            this.mDialogManager.l();
            this.mDialogManager = 0;
        }
        this.mIsDestroyView = 1;
        this.onDestroyView();
    }

    public void onDetach() {
        this.onDetach();
        CoreManager.removeClient(this);
    }

    public void onFindViews() {
        a.b(this);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        return;
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 82) {
            this.showOptionsMenu();
        }
        if (p0 == 25) {
            Context p0 = this.getContext();
            Object p0 = p0.getSystemService("audio");
            ((AudioManager) p0).adjustStreamVolume(0, -1, 5);
            return 1;
        }
        if (((AudioManager) p0) == 24) {
            Context p0 = this.getContext();
            Object p0 = p0.getSystemService("audio");
            ((AudioManager) p0).adjustStreamVolume(0, 1, 5);
            return 1;
        }
        return 0;
    }

    public boolean onKeyLongPress(int p0, android.view.KeyEvent p1) {
        return 0;
    }

    public boolean onKeyMultiple(int p0, int p1, android.view.KeyEvent p2) {
        return 0;
    }

    public boolean onKeyUp(int p0, android.view.KeyEvent p1) {
        return 0;
    }

    protected void onLazyLoadData() {
        this.isLazyLoaded = 1;
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p0) {
        boolean p0 = this.onOptionsItemSelected(p0);
        return p0;
    }

    public void onPermissionsAllGranted() {
        if (this.mListener != 0) {
            this.mListener.a();
        }
    }

    // Signature: (ILjava/util/List<Ljava/lang/String;>;)V
    public void onPermissionsDenied(int p0, java.util.List p1) {
        String v1 = this.getString(R.string.perm_tip);
        a.d(this, v1, R.string.setting, R.string.cancel, 0, 0, p1);
    }

    // Signature: (ILjava/util/List<Ljava/lang/String;>;)V
    public void onPermissionsGranted(int p0, java.util.List p1) {
        return;
    }

    public void onReloadData() {
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        this.onRequestPermissionsResult(p0, p1, p2);
        a.h(p0, p1, p2, this);
    }

    public void onSetListener() {
        a.c(this);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.onSetListener();
    }

    protected void restoreState(android.os.Bundle p0) {
        return;
    }

    public void setClickReload(boolean p0) {
        this.isClickReload = p0;
    }

    public void setUserVisibleHint(boolean p0) {
        this.setUserVisibleHint(p0);
        if (p0 != 0) {
            if (this.mIsInitView != 0) {
                if (this.mIsLoaded == 0) {
                    if (this.mIsDestroyView != 0) {
                        this.mIsDestroyView = 0;
                        this.mIsLoaded = 1;
                        this.onLazyLoadData();
                        this.mIsLoaded = 0;
                    }
                }
            }
        }
    }

    public void showDialog(com.kiyo.mobile.base.fragment.BaseDialogFragment p0) {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        if (v0 != 0) {
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                Class v1 = this.getClass();
                String v1 = v1.getSimpleName();
                p0.show(v0, v1);
            }
        }
    }

    public void showDialogFragment(androidx.fragment.app.DialogFragment p0) {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        if (v0 != 0) {
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                Class v1 = p0.getClass();
                String v1 = v1.getSimpleName();
                p0.show(v0, v1);
            }
        }
    }

    public void showDialogFragment(com.kiyo.mobile.base.fragment.BaseStatusDialogFragment p0) {
        FragmentActivity v0 = this.getActivity();
        boolean v0 = UIUtils.checkActivityValid(v0);
        if (v0 != 0) {
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                Class v1 = p0.getClass();
                String v1 = v1.getSimpleName();
                p0.show(v0, v1);
            }
        }
    }

    public void showLoading() {
        a.a(this);
    }

    public void showLoading(int p0, int p1) {
        View v0 = this.getView();
        this.showLoading(v0, p0, p1);
    }

    public void showLoading(android.view.View p0) {
        this.showLoading(p0, 0, 0);
    }

    public void showLoading(android.view.View p0, int p1, int p2) {
        this.showLoading(p0, p1, p2, 0);
    }

    protected void showLoading(android.view.View p0, int p1, int p2, int p3) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            return;
        }
        View p0 = p0.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                if (p3 == 0) {
                    LoadingFragment p1 = LoadingFragment.Q3(p1, p2);
                } else {
                    LoadingFragment p1 = LoadingFragment.R3(p1, p2, p3);
                }
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
            }
        }
    }

    public void showNetworkErr() {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        View v0 = this.getView();
        if (v0 == 0) {
            LogUtil.d(this.TAG, "xuwakao, showNetworkErr view is NULL");
            return;
        }
        View v0 = this.getView();
        View v0 = v0.findViewById(R.id.status_layout);
        if (v0 != 0) {
            int v1 = v0.getId();
            if (v1 == -1) {
            } else {
                NetworkErrorFragment v1 = NetworkErrorFragment.R3(this.isClickReload);
                View$OnClickListener v2 = this.getLoadListener();
                v1.O3(v2);
                FragmentManager v2 = this.getChildFragmentManager();
                z v2 = v2.q();
                int v0 = v0.getId();
                z v0 = v2.t(v0, v1, "STATUS_TAG");
                v0.j();
                return;
            }
        }
        LogUtil.d(this.TAG, "xuwakao, had not set layout id ");
    }

    public void showNoData() {
        this.showNoData(0, "");
    }

    public void showNoData(int p0, CharSequence p1) {
        View v0 = this.getView();
        this.showNoData(v0, p0, p1);
    }

    public void showNoData(android.view.View p0, int p1, CharSequence p2) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (p0 == 0) {
            LogUtil.d(this.TAG, "xuwakao, showNoData view is NULL");
            return;
        }
        View p0 = this.TAG.findViewById(R.id.status_layout);
        if (p0 != 0) {
            int v0 = p0.getId();
            if (v0 == -1) {
            } else {
                NoDataFragment p1 = NoDataFragment.S3("xuwakao, showNoData view is NULL", p2, this.isClickReload);
                View$OnClickListener p2 = this.getLoadListener();
                p1.O3(p2);
                FragmentManager p2 = this.getChildFragmentManager();
                z p2 = p2.q();
                int p0 = p0.getId();
                z p0 = p2.t(p0, p1, "STATUS_TAG");
                p0.j();
                return;
            }
        }
        LogUtil.d(this.TAG, "xuwakao, had not set layout id ");
    }

    public void showNoData(CharSequence p0) {
        this.showNoData(0, p0);
    }

    protected void showOptionsMenu() {
        return;
    }

    public void startActivityForResult(android.content.Intent p0, int p1) {
        Fragment v0 = this.getFragmentInParent();
        if (v0 == 0) {
            this.startActivityForResult(p0, p1);
        } else {
            v0.startActivityForResult(p0, p1);
        }
    }

    public void toast(int p0) {
        ToastUtils.u(p0);
    }

    public void toast(String p0) {
        boolean v0 = TextUtils.isEmpty(p0);
        if (v0 != 0) {
            return;
        }
        ToastUtils.v(p0);
    }

}