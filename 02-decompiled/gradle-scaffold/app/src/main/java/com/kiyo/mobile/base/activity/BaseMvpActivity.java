package com.kiyo.mobile.base.activity;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.k;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.common.fragment.AbsStatusFragment;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.a;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import f9.a;
import h9.b;
import h9.g;
import io.reactivex.disposables.a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import m9.c;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/erban/libcommon/base/AbstractMvpPresenter<TV;>;>Lcom/tongdaxing/erban/libcommon/base/AbstractMvpActivity<TV;TP;>;Lf9/b;Lcom/tongdaxing/erban/libcommon/permission/a$c;Lj9/b;Landroid/view/View$OnClickListener;
public abstract class BaseMvpActivity extends com.tongdaxing.erban.libcommon.base.AbstractMvpActivity implements f9.b, com.tongdaxing.erban.libcommon.permission.a$c, j9.b, android.view.View$OnClickListener {
    protected static final int RC_PERM;
    private static final String STATUS_TAG;
    protected io.reactivex.disposables.a mCompositeDisposable;
    private com.tongdaxing.erban.libcommon.widget.dialog.i mDialogManager;
    private com.tongdaxing.erban.libcommon.permission.PermissionActivity$a mListener;

    public BaseMvpActivity() {
        super();
    }

    private void fixOrientation() {
        try {
            Field v0 = Activity.class.getDeclaredField("mActivityInfo");
            v0.setAccessible(1);
            Object v1 = v0.get(this);
            ((ActivityInfo) v1).screenOrientation = -1;
            v0.setAccessible(0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void g1(com.kiyo.mobile.base.activity.BaseMvpActivity p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.k1(p1);
    }

    public static void h1(com.kiyo.mobile.base.activity.BaseMvpActivity p0, android.view.View p1) {
        p0.i1(p1);
    }

    private void i1(android.view.View p0) {
        this.onReloadData();
    }

    private boolean isTranslucentOrFloating() {
        try {
            Class v1 = Class.forName("com.android.internal.R$styleable");
            Field v1 = v1.getField("Window");
            Object v1 = v1.get(0);
            TypedArray v1 = this.obtainStyledAttributes(((int[]) v1));
            new Class[][1][0] = TypedArray.class;
            Method v3 = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[][1]);
            v3.setAccessible(1);
            new Object[][1][0] = v1;
            Object v1 = v3.invoke(0, new Object[][1]);
            boolean v1 = ((Boolean) v1).booleanValue();
        }
        try {
            v3.setAccessible(0);
        }
        catch (Exception e) {
            catch (Exception e) {
                e.printStackTrace();
                return e;
            }
        }
    }

    private void k1(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 0) {
            } else {
                this.onReceiveChatRoomEvent(p0);
            }
        }
    }

    public void addDisposable(io.reactivex.disposables.b p0) {
        if (this.mCompositeDisposable != 0) {
            if (p0 != 0) {
                this.mCompositeDisposable.b(p0);
            }
        }
    }

    protected void back(android.view.View p0) {
        this.finish();
    }

    protected void back(com.juxiao.androidx.widget.AppToolBar p0) {
        a v0 = new a(this);
        p0.setOnBackBtnListener(v0);
    }

    public boolean blackStatusBar() {
        return 1;
    }

    protected boolean checkActivityValid() {
        boolean v0 = UIUtils.checkActivityValid(this);
        return v0;
    }

    public void checkPermission(com.tongdaxing.erban.libcommon.permission.PermissionActivity$a p0, int p1, String[] p2) {
        this.mListener = p0;
        boolean p0 = a.g(this, p2);
        if (p0 != 0) {
            if (this.mListener != 0) {
                this.mListener.a();
                String p0 = this.getString(p1);
                a.j(this, p0, 123, p2);
            }
        }
    }

    protected void clearCompositeDisposable() {
        if (this.mCompositeDisposable != 0) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = 0;
        }
    }

    public void dismissDialog() {
        i v0 = this.getDialogManager();
        v0.e();
    }

    public com.tongdaxing.erban.libcommon.widget.dialog.i getDialogManager() {
        if (this.mDialogManager == 0) {
            i v0 = new i(this);
            this.mDialogManager = v0;
            v0.m(0);
        }
        return this.mDialogManager;
    }

    public android.view.View$OnClickListener getLoadListener() {
        c v0 = new c(this);
        return v0;
    }

    public androidx.fragment.app.Fragment getTopFragment() {
        FragmentManager v0 = this.getSupportFragmentManager();
        List v0 = v0.x0();
        if (v0 != 0) {
            Iterator v0 = v0.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                if (((Fragment) v1) == 0) { /* -> :cond_e */ }
                boolean v2 = ((Fragment) v1).isVisible();
                if (v2 == 0) { /* -> :cond_e */ }
                return ((Fragment) v1);
            }
        }
        return 0;
    }

    public void hideIME() {
        View v0 = this.getCurrentFocus();
        if (v0 != 0) {
            this.hideIME(v0);
        }
    }

    public void hideIME(android.view.View p0) {
        Object v0 = this.getSystemService("input_method");
        IBinder p0 = p0.getWindowToken();
        ((InputMethodManager) v0).hideSoftInputFromWindow(p0, 0);
    }

    public void hideStatus() {
        FragmentManager v0 = this.getSupportFragmentManager();
        Fragment v0 = v0.k0("STATUS_TAG");
        if (v0 != 0) {
            FragmentManager v1 = this.getSupportFragmentManager();
            z v1 = v1.q();
            z v0 = v1.r(v0);
            v0.j();
        }
    }

    protected boolean isPortraitOrientation() {
        return 1;
    }

    protected boolean needSteepStateBar() {
        return 1;
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        Fragment v0 = this.getTopFragment();
        if (v0 != 0) {
            if ((v0 instanceof BaseFragment) == 0) {
                if ((v0 instanceof BaseMvpFragment) != 0) {
                    v0.onActivityResult(p0, p1, p2);
                }
                this.onActivityResult(p0, p1, p2);
            }
        }
    }

    public void onBackPressed() {
        this.hideIME();
        try {
            this.onBackPressed();
        }
        catch (Exception e) {
            LogUtil.d(this.TAG, e);
        }
    }

    public void onClick(android.view.View p0) {
        return;
    }

    protected void onCreate(android.os.Bundle p0) {
        if (Build$VERSION.SDK_INT == 26) {
            boolean v0 = this.isTranslucentOrFloating();
            if (v0 != 0) {
                this.fixOrientation();
            } else {
                boolean v0 = this.isPortraitOrientation();
                if (v0 != 0) {
                    this.setRequestedOrientation(1);
                }
            }
            this.onCreate(p0);
            a p0 = new a();
            this.mCompositeDisposable = p0;
            boolean p0 = this.needSteepStateBar();
            if (p0 != 0) {
                this.setStatusBar();
            }
            CoreManager.addClient(this);
            IMNetEaseManager p0 = IMNetEaseManager.get();
            b v0 = new b(this);
            p0.subscribeChatRoomEventObservable(v0, this);
        }
    }

    protected void onDestroy() {
        this.clearCompositeDisposable();
        if (this.mDialogManager != 0) {
            this.mDialogManager.l();
            this.mDialogManager = 0;
        }
        this.onDestroy();
        Class v0 = this.getClass();
        String v0 = v0.getName();
        LogUtil.i(v0, "onDestroy");
        CoreManager.removeClient(this);
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        Fragment v0 = this.getTopFragment();
        if (v0 != 0) {
            if ((v0 instanceof BaseFragment) != 0) {
                boolean v0 = ((BaseFragment) v0).onKeyDown(p0, p1);
                if (v0 != 0) {
                    return 1;
                }
            }
        }
        boolean p0 = this.onKeyDown(1, p1);
        return p0;
    }

    public boolean onMenuOpened(int p0, android.view.Menu p1) {
        if (p0 == 8) {
            if (p1 != 0) {
                Class v0 = p1.getClass();
                String v0 = v0.getSimpleName();
                boolean v0 = v0.equals("MenuBuilder");
                if (v0 != 0) {
                    try {
                        Class v0 = p1.getClass();
                        new Class[][1][0] = Boolean.TYPE;
                        Method v0 = v0.getDeclaredMethod("setOptionalIconsVisible", new Class[][1]);
                        v0.setAccessible(1);
                        new Object[][1][0] = Boolean.TRUE;
                        v0.invoke(p1, new Object[][1]);
                    }
                }
            }
        }
        catch (Exception e) {
            boolean p0 = this.onMenuOpened(p0, p1);
            return p0;
        }
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p0) {
        int v0 = p0.getItemId();
        if (v0 == 16908332) {
            Fragment v0 = this.getTopFragment();
            if (v0 != 0) {
                if ((v0 instanceof BaseFragment) != 0) {
                    boolean p0 = v0.onOptionsItemSelected(p0);
                    if (p0 != 0) {
                        return 1;
                    }
                }
            }
            this.onBackPressed();
            return 1;
        }
        boolean p0 = this.onOptionsItemSelected(p0);
        return p0;
    }

    protected void onPause() {
        this.onPause();
        g v0 = b.d(this);
        v0.x();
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

    protected void onReceiveChatRoomEvent(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        return;
    }

    public void onReloadData() {
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        this.onRequestPermissionsResult(p0, p1, p2);
        a.h(p0, p1, p2, this);
    }

    protected void onResume() {
        this.onResume();
        g v0 = b.d(this);
        v0.y();
    }

    protected void onStart() {
        this.onStart();
        boolean v0 = this.blackStatusBar();
        c.i(this, v0);
    }

    public void setRequestedOrientation(int p0) {
        if (Build$VERSION.SDK_INT == 26) {
            boolean v0 = this.isTranslucentOrFloating();
            if (v0 != 0) {
                return;
            }
        }
        this.setRequestedOrientation(p0);
    }

    protected void setStatusBar() {
        c.f(this, 0, 0);
    }

    public void showDialogFragment(androidx.fragment.app.DialogFragment p0) {
        boolean v0 = UIUtils.checkActivityValid(this);
        if (v0 != 0) {
            if (p0 != 0) {
                FragmentManager v0 = this.getSupportFragmentManager();
                Class v1 = p0.getClass();
                String v1 = v1.getSimpleName();
                p0.show(v0, v1);
            }
        }
    }

    protected void showKeyboard(boolean p0) {
        Object v0 = this.getSystemService("input_method");
        if (p0 != 0) {
            View p0 = this.getCurrentFocus();
            if (p0 == 0) {
                ((InputMethodManager) v0).toggleSoftInput(2, 0);
            } else {
                View p0 = this.getCurrentFocus();
                ((InputMethodManager) v0).showSoftInput(p0, 0);
                View p0 = this.getCurrentFocus();
                if (p0 != 0) {
                    View p0 = this.getCurrentFocus();
                    IBinder p0 = p0.getWindowToken();
                    ((InputMethodManager) v0).hideSoftInputFromWindow(p0, 2);
                }
            }
        }
    }

    public void showLoading() {
        a.a(this);
    }

    public void showLoading(int p0, int p1) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        View v0 = this.findViewById(R.id.status_layout);
        if (v0 != 0) {
            int v1 = v0.getId();
            if (v1 == -1) {
            } else {
                LoadingFragment p0 = LoadingFragment.Q3(p0, p1);
                FragmentManager p1 = this.getSupportFragmentManager();
                z p1 = p1.q();
                int v0 = v0.getId();
                z p0 = p1.t(v0, p0, "STATUS_TAG");
                p0.j();
                return;
            }
        }
        LogUtil.d(this.TAG, "xuwakao, had not set layout id ");
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void showNetworkErr() {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        View v0 = this.findViewById(R.id.status_layout);
        if (v0 != 0) {
            int v1 = v0.getId();
            if (v1 == -1) {
            } else {
                NetworkErrorFragment v1 = new NetworkErrorFragment();
                View$OnClickListener v2 = this.getLoadListener();
                v1.O3(v2);
                FragmentManager v2 = this.getSupportFragmentManager();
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
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        View v0 = this.findViewById(R.id.status_layout);
        if (v0 != 0) {
            int v1 = v0.getId();
            if (v1 == -1) {
            } else {
                NoDataFragment p0 = NoDataFragment.R3(p0, p1);
                View$OnClickListener p1 = this.getLoadListener();
                p0.O3(p1);
                FragmentManager p1 = this.getSupportFragmentManager();
                z p1 = p1.q();
                int v0 = v0.getId();
                z p0 = p1.t(v0, p0, "STATUS_TAG");
                p0.j();
                return;
            }
        }
        LogUtil.d(this.TAG, "xuwakao, had not set layout id ");
    }

    public void showNoData(CharSequence p0) {
        this.showNoData(0, p0);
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