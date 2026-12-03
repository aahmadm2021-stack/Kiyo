package com.kiyo.mobile.ui.example;

import android.app.Activity;
import android.view.View;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity;
import com.tongdaxing.erban.databinding.ActivityDebugToolBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import kotlin.jvm.internal.t;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/example/Hilt_DebugToolActivity<Lcom/tongdaxing/erban/databinding/ActivityDebugToolBinding;>;Lcom/kiyo/mobile/presenter/home/IHomeView;
public final class DebugToolActivity extends com.kiyo.mobile.ui.example.Hilt_DebugToolActivity implements com.kiyo.mobile.presenter.home.IHomeView {
    public static final com.kiyo.mobile.ui.example.DebugToolActivity$a d;

    static {
        DebugToolActivity$a v0 = new DebugToolActivity$a(0);
        DebugToolActivity.d = v0;
    }

    public DebugToolActivity() {
        super();
    }

    public static void o1(com.kiyo.mobile.ui.example.DebugToolActivity p0, android.view.View p1) {
        DebugToolActivity.q1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.example.DebugToolActivity p0, android.view.View p1) {
        DebugToolActivity.r1(p0, p1);
    }

    private static final void q1(com.kiyo.mobile.ui.example.DebugToolActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private static final void r1(com.kiyo.mobile.ui.example.DebugToolActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        DebugLazyFragmentActivity.d.a(p0);
    }

    public Class getBindingClass() {
        return ActivityDebugToolBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        a v1 = new a(this);
        ((ActivityDebugToolBinding) v0).toolbar.setOnBackBtnListener(v1);
        a v0 = this.getMBinding();
        b v1 = new b(this);
        ((ActivityDebugToolBinding) v0).showLazyFragment.setOnClickListener(v1);
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        a.c(this, p0);
    }

    public void onGetTagVideoRoomListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: DebugToolActivity$a ===
    // Source file: SourceFile
    public final class DebugToolActivity$a {
        private DebugToolActivity$a() {
            super();
        }

        public DebugToolActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
