package com.kiyo.mobile.ui.me.setting.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.auth.PhoneAuthCredential;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.wrapper.a;
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.g;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import e9.b;
import f9.a;
import h9.h;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/setting/activity/Hilt_ResetBindPhoneActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/kiyo/mobile/ui/wrapper/b;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class ResetBindPhoneActivity extends com.kiyo.mobile.ui.me.setting.activity.Hilt_ResetBindPhoneActivity implements q7.c, com.kiyo.mobile.ui.wrapper.b {
    public static final com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity$a g;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo d;
    public com.kiyo.mobile.ui.wrapper.a e;
    private com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding f;

    static {
        ResetBindPhoneActivity$a v0 = new ResetBindPhoneActivity$a(0);
        ResetBindPhoneActivity.g = v0;
    }

    public ResetBindPhoneActivity() {
        super();
    }

    private final void C1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.f.codeEdt.getText();
        if (v0 != 0) {
            int v4 = v0.length();
            if (v4 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (v1 != 0) {
                    int v4 = v1.length();
                    if (v4 == 0) {
                    }
                    if (1 != 0) {
                    } else {
                        a v2 = this.F1();
                        CountryInfo v3 = this.H1();
                        String v3 = v3.getCountryCode();
                        t.e(v3, "getCountryCode(...)");
                        String v0 = v0.toString();
                        String v1 = v1.toString();
                        v2.e(v3, v0, v1);
                        return;
                    }
                    String v0 = this.getString(R.string.message_not_empty);
                    this.toast(v0);
                }
            }
        }
    }

    private final void E1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        if (v0 != 0) {
            CharSequence v1 = k.I0(v0);
        }
        if (v1 != 0) {
            int v0 = v1.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.toast(R.string.phone_is_not_empty);
                return;
            }
            a v0 = this.F1();
            SmsFilterInfo v0 = v0.f();
            if (v0 == 0) {
                i v0 = this.getDialogManager();
                v0.y();
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                CountryInfo v2 = this.H1();
                String v2 = v2.getCountryShort();
                CountryInfo v3 = this.H1();
                String v3 = v3.getCountryCode();
                String v1 = v1.toString();
                ((MinePresenter) v0).filterSms(v2, v3, v1, 4);
            } else {
                this.onFilterSmsSuccess(((MinePresenter) v0));
            }
        }
    }

    private static final void I1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void K1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void L1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C1();
    }

    private static final void M1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.E1();
    }

    private final void N1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        CountryInfo v3 = this.H1();
        String v3 = v3.getCountryCode();
        StringBuilder v4 = new StringBuilder();
        v4.append("+");
        v4.append(v3);
        String v3 = v4.toString();
        0.tvPhoneCountyCode.setText(v3);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        CountryInfo v1 = this.H1();
        String v1 = v1.getCountryIcon();
        h.n(this.f.ivNationalFlag, v1);
    }

    public static void q1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        ResetBindPhoneActivity.K1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        ResetBindPhoneActivity.L1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        ResetBindPhoneActivity.I1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0, android.view.View p1) {
        ResetBindPhoneActivity.M1(p0, p1);
    }

    public static final void u1(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0) {
        p0.w1();
    }

    private final void w1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.phoneEdt.getText();
        if (v3 != 0) {
            int v3 = v3.length();
            if (v3 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (this.f == 0) {
                    t.x("_binding");
                } else {
                }
                Editable v1 = this.f.codeEdt.getText();
                if (v1 != 0) {
                    int v1 = v1.length();
                    if (v1 == 0) {
                    } else {
                    } else {
                    }
                    if (1 == 0) {
                    }
                    0.btnBinderRequest.setEnabled(1);
                }
            }
        }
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

    public final com.kiyo.mobile.ui.wrapper.a F1() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("authCodeWrapperFactory");
        return 0;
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

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo H1() {
        if (this.d != 0) {
            return this.d;
        }
        t.x("countryInfo");
        return 0;
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O(String p0, String p1, com.google.firebase.auth.PhoneAuthCredential p2, String p3, String p4) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        t.f(p2, "credential");
        t.f(p3, "authUid");
        t.f(p4, "token");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        String v3 = p2.getSmsCode();
        ((MinePresenter) v0).o(p1, v3, p0, p3, p4);
    }

    public final void O1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.d = p0;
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

    public void T(String p0, String p1, String p2) {
        t.f(p0, "phone");
        t.f(p1, "smsCode");
        t.f(p2, "countryCode");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).p(p0, p1, p2);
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

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10001) {
            if (p1 == -1) {
                if (p2 != 0) {
                    Parcelable v0 = p2.getParcelableExtra("selectedCountry");
                    if (((CountryInfo) v0) != 0) {
                        this.N1();
                        this.O1(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                    }
                }
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityBinderPhoneNumberBinding p0 = ActivityBinderPhoneNumberBinding.inflate(p0);
        t.c(p0);
        this.f = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.f == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.c(0.phoneEdt);
        g.b(0.phoneEdt, 0, 1, 0);
        ResetBindPhoneActivity$b v4 = new ResetBindPhoneActivity$b(this);
        0.phoneEdt.addTextChangedListener(v4);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.c(0.codeEdt);
        g.d(0.codeEdt, 0, 1, 0);
        ResetBindPhoneActivity$c v2 = new ResetBindPhoneActivity$c(this);
        0.codeEdt.addTextChangedListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        d v2 = new d(this);
        0.ivNationalFlag.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        e v2 = new e(this);
        0.tvPhoneCountyCode.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        f v2 = new f(this);
        0.btnBinderRequest.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        g v0 = new g(this);
        this.f.codeGetTv.setOnClickListener(v0);
    }

    protected void onDestroy() {
        a v0 = this.F1();
        v0.a();
        this.onDestroy();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        a v0 = this.F1();
        Lifecycle v2 = this.getLifecycle();
        t.e(v2, "<get-lifecycle>(...)");
        if (this.f == 0) {
            t.x("_binding");
        }
        i v4 = this.getDialogManager();
        v0.c(this, v2, 0.codeGetTv, v4, p0);
        a p0 = this.F1();
        CountryInfo v0 = this.H1();
        String v0 = v0.getCountryCode();
        t.e(v0, "getCountryCode(...)");
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.f.phoneEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        p0.d(this, v0, v1);
    }

    protected void onResume() {
        this.onResume();
        this.N1();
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

    // === Inner / Anonymous Class: ResetBindPhoneActivity$a ===
    // Source file: SourceFile
    public final class ResetBindPhoneActivity$a {
        private ResetBindPhoneActivity$a() {
            super();
        }

        public ResetBindPhoneActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, ResetBindPhoneActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: ResetBindPhoneActivity$b ===
    // Source file: SourceFile
    public final class ResetBindPhoneActivity$b implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity a;

        public ResetBindPhoneActivity$b(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetBindPhoneActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ResetBindPhoneActivity$c ===
    // Source file: SourceFile
    public final class ResetBindPhoneActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity a;

        public ResetBindPhoneActivity$c(com.kiyo.mobile.ui.me.setting.activity.ResetBindPhoneActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetBindPhoneActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
