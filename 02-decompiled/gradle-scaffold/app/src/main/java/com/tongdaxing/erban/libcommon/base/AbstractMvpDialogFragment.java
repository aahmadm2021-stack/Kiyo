package com.tongdaxing.erban.libcommon.base;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.base.a;
import lf.d;

public class AbstractMvpDialogFragment<V extends a, P extends AbstractMvpPresenter<V>> extends AppCompatDialogFragment {
    protected final String a = getClass().getSimpleName();
    private lf.a b = new lf.a(d.b(getClass()));
    private String c = getClass().getName();

    public AbstractMvpPresenter getMvpPresenter() {
        return this.b.a();
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null) {
            this.b.g(bundle.getBundle("key_save_presenter"));
        }
        this.b.c((a) this);
    }

    public void onDestroy() {
        this.b.d();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        Log.d("Super-mvp", this.c + " V 2onDestroy...");
    }

    public void onPause() {
        this.b.f();
        super/*androidx.fragment.app.Fragment*/.onPause();
        Log.d("Super-mvp", this.c + " V onPause...");
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        Log.d("Super-mvp", this.c + " V onResume...");
        this.b.h();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onSaveInstanceState(bundle);
        Log.d("Super-mvp", this.c + " V onSaveInstanceState...");
        bundle.putBundle("key_save_presenter", this.b.i());
    }

    public void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Log.d("Super-mvp", this.c + " V onStart...");
        this.b.j();
    }

    public void onStop() {
        this.b.k();
        super/*androidx.fragment.app.DialogFragment*/.onStop();
        Log.e("Super-mvp", this.c + " V onStop...");
    }
}