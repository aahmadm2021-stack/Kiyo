package com.kiyo.mobile.ui.me.setting.activity;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.d;
import com.hi.dhl.binding.databind.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.databinding.ActivityAboutBinding;
import e9.b;
import f9.a;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.j;
import kotlin.reflect.l;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class AboutActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c {
    public static final com.kiyo.mobile.ui.me.setting.activity.AboutActivity$a b;
    static final kotlin.reflect.j[] c;
    private final com.hi.dhl.binding.databind.a a;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(AboutActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityAboutBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        AboutActivity.c = new j[][1];
        AboutActivity$a v0 = new AboutActivity$a(0);
        AboutActivity.b = v0;
    }

    public AboutActivity() {
        super();
        new a().<init>(this, R.layout.activity_about, 0, 4, 0);
        this.a = new a();
    }

    private final com.tongdaxing.erban.databinding.ActivityAboutBinding l1() {
        ViewDataBinding v0 = this.a.h(this, AboutActivity.c[0]);
        return ((ActivityAboutBinding) v0);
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
        b.d(this, p0);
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
        ActivityAboutBinding p0 = this.l1();
        this.back(p0.toolbar);
        String p0 = d.c();
        t.e(p0, "getAppVersionName(...)");
        ActivityAboutBinding v0 = this.l1();
        Locale v1 = Locale.getDefault();
        String v2 = this.getString(R.string.about_version_name);
        t.e(v2, "getString(...)");
        new Object[][1][0] = p0;
        Object[] p0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(v1, v2, p0);
        t.e(p0, "format(locale, format, *args)");
        v0.versions.setText(p0);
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

    // === Inner / Anonymous Class: AboutActivity$a ===
    // Source file: SourceFile
    public final class AboutActivity$a {
        private AboutActivity$a() {
            super();
        }

        public AboutActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, AboutActivity.class);
            p0.startActivity(v0);
        }

    }
}
