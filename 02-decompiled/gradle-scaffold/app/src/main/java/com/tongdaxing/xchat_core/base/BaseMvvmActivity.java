package com.tongdaxing.xchat_core.base;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.p;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.h0;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.libcommon.ext.s;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity$a;
import com.tongdaxing.xchat_core.R;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import g2.a;
import io.reactivex.exceptions.CompositeException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.r;
import qf.b;
import tf.c;
import vf.g;

public abstract class BaseMvvmActivity<VB extends a> extends AppCompatActivity implements com.tongdaxing.erban.libcommon.permission.a.c, b {
    private VB _binding;
    private p commonBackPressedCallback;
    private g loadingDialog;
    private io.reactivex.disposables.a mCompositeDisposable;
    private PermissionActivity$a mListener;
    private View mRootView;

    public static final void back$lambda$7(BaseMvvmActivity baseMvvmActivity) {
        baseMvvmActivity.getOnBackPressedDispatcher().l();
    }

    private final void fixOrientation() throws NullPointerException {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            r.f(obj, "null cannot be cast to non-null type android.content.pm.ActivityInfo");
            ((ActivityInfo) obj).screenOrientation = -1;
            declaredField.setAccessible(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final boolean isTranslucentOrFloating() throws NullPointerException {
        boolean zBooleanValue;
        Exception e2;
        try {
            Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null);
            r.f(obj, "null cannot be cast to non-null type kotlin.IntArray");
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) obj);
            r.g(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[]{TypedArray.class});
            method.setAccessible(true);
            Object objInvoke = method.invoke((Object) null, new Object[]{typedArrayObtainStyledAttributes});
            r.f(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
            try {
                method.setAccessible(false);
                return zBooleanValue;
            } catch (Exception e6) {
                e2 = e6;
                e2.printStackTrace();
                return zBooleanValue;
            }
        } catch (Exception e7) {
            zBooleanValue = false;
            e2 = e7;
        }
    }

    public static final void onCreate$lambda$1(BaseMvvmActivity baseMvvmActivity, RoomEvent roomEvent) {
        if (roomEvent == null || roomEvent.getEvent() == 0) {
            return;
        }
        baseMvvmActivity.onReceiveChatRoomEvent(roomEvent);
    }

    private final void setupOnBackPressedDispatcher() {
        setupOnBackPressedDispatcher.1 r3 = new setupOnBackPressedDispatcher.1(this);
        getOnBackPressedDispatcher().i(this, r3);
        this.commonBackPressedCallback = r3;
    }

    public static /* synthetic */ void showLoading$default(BaseMvvmActivity baseMvvmActivity, String str, int i, Object obj) throws UnsupportedOperationException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        baseMvvmActivity.showLoading(str);
    }

    private final Configuration updateConfigurationIfSupported(Configuration configuration) {
        if (!configuration.getLocales().isEmpty()) {
            return configuration;
        }
        Locale localeE = LanguageUtils.e(this);
        configuration.setLocale(localeE);
        configuration.setLocale(localeE);
        Resources resources = h0.a().getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return configuration;
    }

    @Override // qf.b
    public void addDisposable(io.reactivex.disposables.b bVar) {
        if (bVar == null) {
            return;
        }
        if (this.mCompositeDisposable == null) {
            this.mCompositeDisposable = new io.reactivex.disposables.a();
        }
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.b(bVar);
        }
    }

    public void applyOverrideConfiguration(Configuration overrideConfiguration) throws NullPointerException {
        r.h(overrideConfiguration, "overrideConfiguration");
        super/*android.view.ContextThemeWrapper*/.applyOverrideConfiguration(updateConfigurationIfSupported(overrideConfiguration));
    }

    protected void attachBaseContext(Context context) throws NullPointerException {
        super.attachBaseContext(context);
        applyOverrideConfiguration(new Configuration());
    }

    protected final void back(AppToolBar appToolBar) throws NullPointerException {
        r.h(appToolBar, "appToolBar");
        appToolBar.setOnLeftImgBtnClickListener(new a(this));
    }

    public boolean blackStatusBar() {
        return true;
    }

    public void checkPermission(PermissionActivity$a listener, int i, String... mPerms) throws IllegalArgumentException, NullPointerException {
        r.h(listener, "listener");
        r.h(mPerms, "mPerms");
        this.mListener = listener;
        if (!com.tongdaxing.erban.libcommon.permission.a.g(this, (String[]) Arrays.copyOf(mPerms, mPerms.length))) {
            com.tongdaxing.erban.libcommon.permission.a.j(this, getString(i), 123, (String[]) Arrays.copyOf(mPerms, mPerms.length));
            return;
        }
        PermissionActivity$a permissionActivity$a = this.mListener;
        if (permissionActivity$a != null) {
            permissionActivity$a.a();
        }
    }

    public VB createRootView() {
        return null;
    }

    public final void dismissDialog() {
        g gVar = this.loadingDialog;
        if (gVar == null || !gVar.j()) {
            return;
        }
        gVar.f();
    }

    protected final void dispatchBackPressedToNextHandler() {
        p pVar = this.commonBackPressedCallback;
        if (pVar == null) {
            return;
        }
        pVar.setEnabled(false);
        try {
            getOnBackPressedDispatcher().l();
        } catch (Exception e2) {
            LogUtil.d("BaseMvvmActivity", e2);
        } finally {
            pVar.setEnabled(true);
        }
    }

    public abstract Class<VB> getBindingClass();

    protected final VB getMBinding() throws UninitializedPropertyAccessException {
        VB vb = this._binding;
        if (vb != null) {
            return vb;
        }
        r.z("_binding");
        return null;
    }

    public abstract void initiate();

    protected boolean isPortraitOrientation() {
        return true;
    }

    protected boolean needSteepStateBar() {
        return true;
    }

    protected boolean onBackPressedHandled() {
        return false;
    }

    protected void onCreate(Bundle bundle) throws NullPointerException {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            fixOrientation();
        } else if (isPortraitOrientation()) {
            setRequestedOrientation(1);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        setupOnBackPressedDispatcher();
        setContentView(R.layout.layout_base);
        VB vb = (VB) createRootView();
        if (vb == null) {
            vb = (VB) s.a(this, getBindingClass());
        }
        this._binding = vb;
        this.mRootView = vb.getRoot();
        findViewById(R.id.baseContentView).addView(this.mRootView);
        if (needSteepStateBar()) {
            setStatusBar();
        }
        CoreManager.addClient(this);
        IMNetEaseManager.get().subscribeChatRoomEventObservable(new b(this), this);
        initiate();
    }

    protected void onDestroy() throws CompositeException, RuntimeException {
        io.reactivex.disposables.a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            if (aVar.isDisposed()) {
                aVar = null;
            }
            if (aVar != null) {
                aVar.dispose();
                aVar.d();
            }
        }
        g gVar = this.loadingDialog;
        if (gVar != null) {
            gVar.n();
        }
        this.loadingDialog = null;
        CoreManager.removeClient(this);
        LogUtil.i(getClass().getName(), "onDestroy");
        super.onDestroy();
    }

    protected void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        of.b.d(this).q();
    }

    @Override // com.tongdaxing.erban.libcommon.permission.a.c
    public void onPermissionsAllGranted() {
        PermissionActivity$a permissionActivity$a = this.mListener;
        if (permissionActivity$a != null) {
            permissionActivity$a.a();
        }
    }

    @Override // com.tongdaxing.erban.libcommon.permission.a.c
    public void onPermissionsDenied(int i, List<String> list) {
        com.tongdaxing.erban.libcommon.permission.a.d(this, getString(R.string.perm_tip), R.string.setting, R.string.cancel, null, null, list);
    }

    @Override // com.tongdaxing.erban.libcommon.permission.a.c
    public void onPermissionsGranted(int i, List<String> list) {
    }

    protected void onReceiveChatRoomEvent(RoomEvent roomEvent) {
    }

    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) throws IllegalArgumentException, NullPointerException {
        r.h(permissions, "permissions");
        r.h(grantResults, "grantResults");
        com.tongdaxing.erban.libcommon.permission.a.h(i, permissions, grantResults, this);
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, permissions, grantResults);
    }

    protected void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        of.b.d(this).r();
    }

    protected void onStart() {
        super.onStart();
        c.i(this, blackStatusBar());
    }

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            return;
        }
        super/*android.app.Activity*/.setRequestedOrientation(i);
    }

    protected void setStatusBar() {
        c.f(this, 0, null);
    }

    public final void showLoading(String str) {
        if (isFinishing()) {
            return;
        }
        g gVar = this.loadingDialog;
        if (gVar == null) {
            gVar = new g(this);
            gVar.o(false);
            this.loadingDialog = gVar;
        }
        gVar.E(str);
    }

    public void toast(int i) {
        ToastUtils.r(i);
    }

    public void toast(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ToastUtils.t(str, new Object[0]);
    }
}