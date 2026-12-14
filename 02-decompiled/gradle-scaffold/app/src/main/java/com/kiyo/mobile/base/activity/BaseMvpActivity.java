package com.kiyo.mobile.base.activity;

import com.kiyo.mobile.R;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.p;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.fragment.BaseFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import com.tongdaxing.erban.libcommon.common.fragment.LoadingFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NetworkErrorFragment;
import com.tongdaxing.erban.libcommon.common.fragment.NoDataFragment;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import tf.c;
import vf.g;

public abstract class BaseMvpActivity<V extends a, P extends AbstractMvpPresenter<V>> extends AbstractMvpActivity<V, P> implements mf.a, com.tongdaxing.erban.libcommon.permission.a.c, qf.b, View.OnClickListener {
    protected static final int RC_PERM = 123;
    private static final String STATUS_TAG = "STATUS_TAG";
    private p mCommonBackPressedCallback;
    protected io.reactivex.disposables.a mCompositeDisposable;
    private g mDialogManager;
    private PermissionActivity.a mListener;

    public /* synthetic */ void f1() {
        getDialogManager().f();
    }

    private void fixOrientation() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
            declaredField.setAccessible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public /* synthetic */ void g1(View view) {
        onReloadData();
    }

    public /* synthetic */ void i1(RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0) {
            return;
        }
        onReceiveChatRoomEvent(roomEvent);
    }

    private boolean isTranslucentOrFloating() {
        boolean zBooleanValue;
        Exception e;
        try {
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null));
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[]{TypedArray.class});
            method.setAccessible(true);
            zBooleanValue = ((Boolean) method.invoke((Object) null, new Object[]{typedArrayObtainStyledAttributes})).booleanValue();
            try {
                method.setAccessible(false);
                return zBooleanValue;
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                return zBooleanValue;
            }
        } catch (Exception e8) {
            zBooleanValue = false;
            e = e8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupOnBackPressedDispatcher() {
        this.mCommonBackPressedCallback = new a(this, true);
        getOnBackPressedDispatcher().i(this, this.mCommonBackPressedCallback);
    }

    public void addDisposable(io.reactivex.disposables.b bVar) {
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar == null || bVar == null) {
            return;
        }
        aVar.b(bVar);
    }

    protected void back(AppToolBar appToolBar) {
        appToolBar.setOnBackBtnListener(new View.OnClickListener() { // from class: com.kiyo.mobile.base.activity.b
            public final void onClick(View view) {
                this.a.back(view);
            }
        });
    }

    public boolean blackStatusBar() {
        return true;
    }

    protected boolean checkActivityValid() {
        return UIUtils.checkActivityValid(this);
    }

    public void checkPermission(PermissionActivity.a aVar, int i2, String... strArr) {
        this.mListener = aVar;
        if (!com.tongdaxing.erban.libcommon.permission.a.g(this, strArr)) {
            com.tongdaxing.erban.libcommon.permission.a.j(this, getString(i2), RC_PERM, strArr);
            return;
        }
        PermissionActivity.a aVar2 = this.mListener;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    protected void clearCompositeDisposable() {
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.dispose();
            this.mCompositeDisposable = null;
        }
    }

    public void dismissDialog() {
        runOnUiThread(new c(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void dispatchBackPressedToNextHandler() {
        p pVar = this.mCommonBackPressedCallback;
        if (pVar == null) {
            return;
        }
        pVar.setEnabled(false);
        try {
            getOnBackPressedDispatcher().l();
        } catch (Exception e) {
            LogUtil.d(((AbstractMvpActivity) this).TAG, e);
        } finally {
            this.mCommonBackPressedCallback.setEnabled(true);
        }
    }

    public g getDialogManager() {
        if (this.mDialogManager == null) {
            g gVar = new g(this);
            this.mDialogManager = gVar;
            gVar.o(false);
        }
        return this.mDialogManager;
    }

    public View.OnClickListener getLoadListener() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Fragment getTopFragment() {
        List<Fragment> listV0 = getSupportFragmentManager().v0();
        if (listV0 == null) {
            return null;
        }
        for (Fragment fragment : listV0) {
            if (fragment != null && fragment.isVisible()) {
                return fragment;
            }
        }
        return null;
    }

    public void hideIME() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            hideIME(currentFocus);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void hideStatus() {
        Fragment fragmentI0 = getSupportFragmentManager().i0(STATUS_TAG);
        if (fragmentI0 != null) {
            getSupportFragmentManager().o().r(fragmentI0).j();
        }
    }

    protected boolean isPortraitOrientation() {
        return true;
    }

    protected boolean needSteepStateBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i2, int i4, Intent intent) {
        Fragment topFragment = getTopFragment();
        if (topFragment != null && ((topFragment instanceof BaseFragment) || (topFragment instanceof BaseMvpFragment))) {
            topFragment.onActivityResult(i2, i4, intent);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i2, i4, intent);
    }

    protected boolean onBackPressedHandled() {
        return false;
    }

    public void onClick(View view) {
    }

    protected void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            fixOrientation();
        } else if (isPortraitOrientation()) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
        setupOnBackPressedDispatcher();
        this.mCompositeDisposable = new io.reactivex.disposables.a();
        if (needSteepStateBar()) {
            setStatusBar();
        }
        CoreManager.addClient(this);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new ih.g() { // from class: com.kiyo.mobile.base.activity.d
            public final void accept(Object obj) {
                this.a.i1((RoomEvent) obj);
            }
        }, this);
    }

    protected void onDestroy() {
        clearCompositeDisposable();
        g gVar = this.mDialogManager;
        if (gVar != null) {
            gVar.n();
            this.mDialogManager = null;
        }
        super.onDestroy();
        LogUtil.i(getClass().getName(), "onDestroy");
        CoreManager.removeClient(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        BaseFragment topFragment = getTopFragment();
        if (topFragment != null && (topFragment instanceof BaseFragment) && topFragment.onKeyDown(i2, keyEvent)) {
            return true;
        }
        return super/*androidx.appcompat.app.AppCompatActivity*/.onKeyDown(i2, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onMenuOpened(int i2, Menu menu) {
        if (i2 == 8 && menu != null && menu.getClass().getSimpleName().equals("MenuBuilder")) {
            try {
                Method declaredMethod = menu.getClass().getDeclaredMethod("setOptionalIconsVisible", new Class[]{Boolean.TYPE});
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(menu, new Object[]{Boolean.TRUE});
            } catch (Exception unused) {
            }
        }
        return super/*androidx.appcompat.app.AppCompatActivity*/.onMenuOpened(i2, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super/*android.app.Activity*/.onOptionsItemSelected(menuItem);
        }
        Fragment topFragment = getTopFragment();
        if (topFragment != null && (topFragment instanceof BaseFragment) && topFragment.onOptionsItemSelected(menuItem)) {
            return true;
        }
        getOnBackPressedDispatcher().l();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        super.onPause();
        of.b.d(this).q();
    }

    public void onPermissionsAllGranted() {
        PermissionActivity.a aVar = this.mListener;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onPermissionsDenied(int i2, List<String> list) {
        com.tongdaxing.erban.libcommon.permission.a.d(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, (DialogInterface.OnClickListener) null, (DialogInterface.OnCancelListener) null, list);
    }

    public void onPermissionsGranted(int i2, List<String> list) {
    }

    protected void onReceiveChatRoomEvent(RoomEvent roomEvent) {
    }

    public void onReloadData() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i2, strArr, iArr);
        com.tongdaxing.erban.libcommon.permission.a.h(i2, strArr, iArr, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super.onResume();
        of.b.d(this).r();
    }

    protected void onStart() {
        super.onStart();
        c.i(this, blackStatusBar());
    }

    public void setRequestedOrientation(int i2) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            return;
        }
        super/*android.app.Activity*/.setRequestedOrientation(i2);
    }

    protected void setStatusBar() {
        c.f(this, 0, (View) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showDialogFragment(DialogFragment dialogFragment) {
        if (!UIUtils.checkActivityValid(this) || dialogFragment == null) {
            return;
        }
        dialogFragment.show(getSupportFragmentManager(), dialogFragment.getClass().getSimpleName());
    }

    protected void showKeyboard(boolean z2) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (!z2) {
            if (getCurrentFocus() != null) {
                inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 2);
            }
        } else if (getCurrentFocus() == null) {
            inputMethodManager.toggleSoftInput(2, 0);
        } else {
            inputMethodManager.showSoftInput(getCurrentFocus(), 0);
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super.showLoading(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showNetworkErr() {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d(((AbstractMvpActivity) this).TAG, "xuwakao, had not set layout id ");
                return;
            }
            Fragment networkErrorFragment = new NetworkErrorFragment();
            networkErrorFragment.C5(getLoadListener());
            getSupportFragmentManager().o().t(viewFindViewById.getId(), networkErrorFragment, STATUS_TAG).j();
        }
    }

    public void showNoData() {
        showNoData(0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public void toast(int i2) {
        ToastUtils.r(i2);
    }

    protected void back(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showLoading(int i2, int i4) {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById == null || viewFindViewById.getId() == -1) {
                LogUtil.d(((AbstractMvpActivity) this).TAG, "xuwakao, had not set layout id ");
            } else {
                getSupportFragmentManager().o().t(viewFindViewById.getId(), LoadingFragment.E5(i2, i4), STATUS_TAG).j();
            }
        }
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

    public void hideIME(View view) {
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showNoData(int i2, CharSequence charSequence) {
        if (checkActivityValid()) {
            View viewFindViewById = findViewById(R.id.status_layout);
            if (viewFindViewById != null && viewFindViewById.getId() != -1) {
                Fragment fragmentF5 = NoDataFragment.F5(i2, charSequence);
                fragmentF5.C5(getLoadListener());
                getSupportFragmentManager().o().t(viewFindViewById.getId(), fragmentF5, STATUS_TAG).j();
                return;
            }
            LogUtil.d(((AbstractMvpActivity) this).TAG, "xuwakao, had not set layout id ");
        }
    }
}