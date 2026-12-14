package com.tongdaxing.erban.libcommon.base;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.h0;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import lf.c;
import lf.d;

public abstract class AbstractMvpActivity<V extends a, P extends AbstractMvpPresenter<V>> extends AppCompatActivity {
    private static final String KEY_SAVE_PRESENTER = "key_save_presenter";
    private static final String TAG_LOG = "Super-mvp";
    protected final String TAG = getClass().getSimpleName();
    private final lf.a mMvpProxy = new lf.a(d.b(getClass()));
    private final String activityName = getClass().getName();

    private Configuration updateConfigurationIfSupported(Configuration configuration) {
        if (!configuration.getLocales().isEmpty()) {
            return configuration;
        }
        configuration.setLocale(LanguageUtils.e(this));
        Resources resources = h0.a().getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return configuration;
    }

    public void applyOverrideConfiguration(Configuration configuration) {
        super/*android.view.ContextThemeWrapper*/.applyOverrideConfiguration(updateConfigurationIfSupported(configuration));
    }

    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        applyOverrideConfiguration(new Configuration());
    }

    public P getMvpPresenter() {
        return (P) this.mMvpProxy.a();
    }

    public c getPresenterFactory() {
        Log.d(TAG_LOG, this.activityName + " V getPresenterFactory...");
        return this.mMvpProxy.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        Log.d(TAG_LOG, this.activityName + " V onCreate...");
        Log.d(TAG_LOG, this.activityName + " V onCreate... mProxy=" + this.mMvpProxy);
        Log.d(TAG_LOG, this.activityName + " V onCreate... this=" + hashCode());
        if (bundle != null) {
            this.mMvpProxy.g(bundle.getBundle(KEY_SAVE_PRESENTER));
        }
        this.mMvpProxy.c((a) this);
    }

    protected void onDestroy() {
        this.mMvpProxy.d();
        super.onDestroy();
        Log.d(TAG_LOG, this.activityName + " V 1onDestroy...");
    }

    protected void onPause() {
        this.mMvpProxy.f();
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        Log.d(TAG_LOG, this.activityName + " V onPause...");
    }

    protected void onResume() {
        try {
            super/*androidx.fragment.app.FragmentActivity*/.onResume();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Log.d(TAG_LOG, this.activityName + " V onResume...");
        this.mMvpProxy.h();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        Log.d(TAG_LOG, this.activityName + " V onSaveInstanceState...");
        bundle.putBundle(KEY_SAVE_PRESENTER, this.mMvpProxy.i());
    }

    protected void onStart() {
        super.onStart();
        Log.d(TAG_LOG, this.activityName + " V onStart...");
        this.mMvpProxy.j();
    }

    protected void onStop() {
        this.mMvpProxy.k();
        super.onStop();
        Log.d(TAG_LOG, this.activityName + " V onStop...");
    }

    public void setPresenterFactory(c cVar) throws IllegalArgumentException {
        Log.d(TAG_LOG, this.activityName + " V setPresenterFactory...");
        this.mMvpProxy.l(cVar);
    }
}