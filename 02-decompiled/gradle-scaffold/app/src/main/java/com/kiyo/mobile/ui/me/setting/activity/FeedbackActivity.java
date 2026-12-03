package com.kiyo.mobile.ui.me.setting.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.tongdaxing.erban.databinding.ActivityFeedbackBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import e9.b;
import f9.a;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class FeedbackActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c {
    public static final com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity$a b;
    static final kotlin.reflect.j[] c;
    private final com.hi.dhl.binding.databind.a a;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(FeedbackActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityFeedbackBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        FeedbackActivity.c = new j[][1];
        FeedbackActivity$a v0 = new FeedbackActivity$a(0);
        FeedbackActivity.b = v0;
    }

    public FeedbackActivity() {
        super();
        new a().<init>(this, R.layout.activity_feedback, 0, 4, 0);
        this.a = new a();
    }

    public static void l1(com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity p0, android.view.View p1) {
        FeedbackActivity.r1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity p0, android.view.View p1) {
        FeedbackActivity.q1(p0, p1);
    }

    private final void o1() {
        ActivityFeedbackBinding v0 = this.p1();
        Editable v0 = v0.edtContent.getText();
        String v0 = String.valueOf(v0);
        int v1 = v0.length();
        if (0 <= (v1 - 1)) {
            if (0 == 0) {
            } else {
            }
            char v6 = v0.charAt((v1 - 1));
            int v6 = t.h(v6, 32);
            if (v6 <= 0) {
            } else {
            }
            if (0 == 0) {
                if (0 == 0) {
                    // loop back -> :goto_17
                }
                // loop back -> :goto_17
            }
            if (0 == 0) {
            } else {
                // loop back -> :goto_17
            }
        }
        CharSequence v0 = v0.subSequence((0 + 1), (((v1 - 1) + -1) + 1));
        String v0 = v0.toString();
        int v1 = v0.length();
        if (v1 == 0) {
        } else {
        }
        if (0 != 0) {
            this.toast(R.string.feedback_content_desc);
            return;
        }
        this.hideIME();
        i v1 = this.getDialogManager();
        v1.y();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        ((MinePresenter) v1).x(R.string.feedback_content_desc);
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).a0();
    }

    private final com.tongdaxing.erban.databinding.ActivityFeedbackBinding p1() {
        ViewDataBinding v0 = this.a.h(this, FeedbackActivity.c[0]);
        return ((ActivityFeedbackBinding) v0);
    }

    private static final void q1(com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.hideIME();
        p0.finish();
    }

    private static final void r1(com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.o1();
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        this.toast(p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        ActivityFeedbackBinding p0 = this.p1();
        a v0 = new a(this);
        p0.toolbar.setOnBackBtnListener(v0);
        ActivityFeedbackBinding p0 = this.p1();
        b v0 = new b(this);
        p0.btnCommit.setOnClickListener(v0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: FeedbackActivity$a ===
    // Source file: SourceFile
    public final class FeedbackActivity$a {
        private FeedbackActivity$a() {
            super();
        }

        public FeedbackActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, FeedbackActivity.class);
            p0.startActivity(v0);
        }

    }
}
