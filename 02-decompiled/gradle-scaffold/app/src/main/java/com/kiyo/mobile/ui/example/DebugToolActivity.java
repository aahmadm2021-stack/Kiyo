package com.kiyo.mobile.ui.example;

import android.view.View;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity;
import com.tongdaxing.erban.databinding.ActivityDebugToolBinding;
import kotlin.jvm.internal.k;

public final class DebugToolActivity extends Hilt_DebugToolActivity<ActivityDebugToolBinding> implements IHomeView {
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void m1(DebugToolActivity debugToolActivity, View view) {
        debugToolActivity.finish();
    }

    public static final void n1(DebugToolActivity debugToolActivity, View view) {
        DebugLazyFragmentActivity.e.a(debugToolActivity);
    }

    public Class getBindingClass() {
        return ActivityDebugToolBinding.class;
    }

    public void initiate() {
        getMBinding().toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.a
            public final void onClick(View view) {
                DebugToolActivity.m1(this.a, view);
            }
        });
        getMBinding().showLazyFragment.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.b
            public final void onClick(View view) {
                DebugToolActivity.n1(this.a, view);
            }
        });
    }
}