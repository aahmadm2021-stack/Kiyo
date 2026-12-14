package com.tongdaxing.erban.libcommon.base;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import lf.c;
import lf.d;

public class AbstractMvpFragment<V extends a, P extends AbstractMvpPresenter<V>> extends Fragment {
    private static final String KEY_SAVE_PRESENTER = "key_save_presenter";
    private static final String TAG_LOG = "Super-mvp";
    protected final String TAG = getClass().getSimpleName();
    private final lf.a mMvpProxy = new lf.a(d.b(getClass()));
    private final String mFragmentName = getClass().getName();

    public P getMvpPresenter() {
        return (P) this.mMvpProxy.a();
    }

    public c getPresenterFactory() {
        Log.d(TAG_LOG, this.mFragmentName + " V getPresenterFactory...");
        return this.mMvpProxy.b();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d(TAG_LOG, this.mFragmentName + " V onCreate... mProxy=" + this.mMvpProxy + " this = " + hashCode());
        if (bundle != null) {
            this.mMvpProxy.g(bundle.getBundle(KEY_SAVE_PRESENTER));
        }
        this.mMvpProxy.c((a) this);
    }

    public void onDestroy() {
        Log.d(TAG_LOG, this.mFragmentName + " V start 3onDestroy...");
        this.mMvpProxy.d();
        super.onDestroy();
        Log.d(TAG_LOG, this.mFragmentName + " V 3onDestroy...");
    }

    public void onPause() {
        this.mMvpProxy.f();
        super.onPause();
        Log.d(TAG_LOG, this.mFragmentName + " V onPause...");
    }

    public void onResume() {
        super.onResume();
        Log.d(TAG_LOG, this.mFragmentName + " V onResume...");
        this.mMvpProxy.h();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Log.d(TAG_LOG, this.mFragmentName + " V onSaveInstanceState...");
        bundle.putBundle(KEY_SAVE_PRESENTER, this.mMvpProxy.i());
    }

    public void onStart() {
        super.onStart();
        Log.d(TAG_LOG, this.mFragmentName + " V onStart...");
        this.mMvpProxy.j();
    }

    public void onStop() {
        this.mMvpProxy.k();
        super.onStop();
        Log.d(TAG_LOG, this.mFragmentName + " V onStop...");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.d(TAG_LOG, this.mFragmentName + " V onViewCreated... mProxy=" + this.mMvpProxy + " this = " + hashCode());
    }

    public void setPresenterFactory(c cVar) {
        Log.d(TAG_LOG, this.mFragmentName + " V setPresenterFactory...");
        this.mMvpProxy.l(cVar);
    }
}