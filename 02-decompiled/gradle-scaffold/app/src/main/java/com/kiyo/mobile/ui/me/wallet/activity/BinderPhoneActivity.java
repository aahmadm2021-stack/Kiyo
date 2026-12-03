package com.kiyo.mobile.ui.me.wallet.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.auth.PhoneAuthCredential;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.wrapper.a;
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.g;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/wallet/activity/Hilt_BinderPhoneActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/kiyo/mobile/ui/wrapper/b;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class BinderPhoneActivity extends com.kiyo.mobile.ui.me.wallet.activity.Hilt_BinderPhoneActivity implements q7.c, com.kiyo.mobile.ui.wrapper.b {
    public static final com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity$a k;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo d;
    public com.kiyo.mobile.ui.wrapper.a e;
    private boolean f;
    private int g;
    private boolean h;
    private com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding i;
    private final android.text.InputFilter j;

    static {
        BinderPhoneActivity$a v0 = new BinderPhoneActivity$a(0);
        BinderPhoneActivity.k = v0;
    }

    public BinderPhoneActivity() {
        super();
        BinderPhoneActivity$b v0 = new BinderPhoneActivity$b();
        this.j = v0;
    }

    private final void C1(String p0) {
        a v0 = this.F1();
        SmsFilterInfo v0 = v0.f();
        if (v0 == 0) {
            i v0 = this.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            CountryInfo v1 = this.H1();
            String v1 = v1.getCountryShort();
            CountryInfo v2 = this.H1();
            String v2 = v2.getCountryCode();
            ((MinePresenter) v0).filterSms(v1, v2, p0, 3);
        } else {
            this.onFilterSmsSuccess(((MinePresenter) v0));
        }
    }

    private final void E1() {
        if (this.i == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        if (this.i == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.i.codeEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        StringBuilder v2 = new StringBuilder();
        v2.append("doVerifyInputValid -- phone : ");
        v2.append(v0);
        v2.append(" ; smsCode : ");
        v2.append(v1);
        String v2 = v2.toString();
        LogUtil.d("BinderPhoneActivity", v2);
        a v2 = this.F1();
        CountryInfo v3 = this.H1();
        String v3 = v3.getCountryCode();
        t.e(v3, "getCountryCode(...)");
        v2.e(v3, v0, v1);
    }

    private final void I1() {
        this.dismissDialog();
        this.f = 0;
        this.Q1(0);
        if (this.i == 0) {
            t.x("_binding");
        }
        0.codeEdt.setText("");
        if (this.i == 0) {
            t.x("_binding");
        } else {
        }
        this.i.phoneEdt.setText("");
        this.i.phoneEdt.setFocusable(1);
        this.i.phoneEdt.setFocusableInTouchMode(1);
        a v0 = this.F1();
        v0.b();
    }

    private final void K1(String p0, String p1, String p2) {
        if (this.i == 0) {
            t.x("_binding");
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("+");
        v2.append(p2);
        String p2 = v2.toString();
        0.tvPhoneCountyCode.setText(p2);
        if (this.i == 0) {
            t.x("_binding");
        } else {
        }
        f.e(this.i.ivNationalFlag, p1);
    }

    private final void L1() {
        this.Q1(this.f);
        try {
            AbstractMvpPresenter v6 = this.getMvpPresenter();
            UserInfo v6 = ((MinePresenter) v6).getCurrentUserInfo();
            if (v6 != 0) {
                String v7 = v6.getPhone();
                String v8 = v6.getPhone();
                t.e(v8, "getPhone(...)");
                boolean v8 = k.I(v8, "-", 0, 2, 0);
                if (v8 != 0) {
                    String v9 = v6.getPhone();
                    t.e(v9, "getPhone(...)");
                    new String[][1][0] = "-";
                    List v0 = k.s0(v9, new String[][1], 0, 0, 6, 0);
                    Object v1 = v0.get(0);
                    Object v0 = v0.get(1);
                    AbstractMvpPresenter v0 = this.getMvpPresenter();
                    ((MinePresenter) v0).C(((String) v1));
                }
                if (this.i == 0) {
                    t.x("_binding");
                }
                0.phoneEdt.setText(((String) v0));
            }
            catch (Exception e) {
                e.printStackTrace();
                if (this.i == 0) {
                    t.x("_binding");
                }
                new InputFilter[][1][0] = this.j;
                0.phoneEdt.setFilters(new InputFilter[][1]);
                0.phoneEdt.setFocusable((this.f ^ 1));
                0.phoneEdt.setFocusableInTouchMode((this.f ^ 1));
                t.c(0.phoneEdt);
                g.b(0.phoneEdt, 0, 1, 0);
                BinderPhoneActivity$c v1 = new BinderPhoneActivity$c(this);
                0.phoneEdt.addTextChangedListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                }
                t.c(0.codeEdt);
                g.d(0.codeEdt, 0, 1, 0);
                BinderPhoneActivity$d v1 = new BinderPhoneActivity$d(this);
                0.codeEdt.addTextChangedListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                }
                a v1 = new a(this);
                0.codeGetTv.setOnClickListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                }
                b v1 = new b(this);
                0.btnBinderRequest.setOnClickListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                }
                c v1 = new c(this);
                0.ivNationalFlag.setOnClickListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                }
                d v1 = new d(this);
                0.tvPhoneCountyCode.setOnClickListener(v1);
                if (this.i == 0) {
                    t.x("_binding");
                } else {
                }
                this.back(this.i.toolbar);
            }
        }
    }

    private static final void M1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.f == 0) {
            SelectCountryActivity.j.a(p0);
        }
    }

    private static final void N1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.f == 0) {
            SelectCountryActivity.j.a(p0);
        }
    }

    private static final void O1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.i == 0) {
            t.x("_binding");
        }
        Editable p1 = 0.phoneEdt.getText();
        String p1 = String.valueOf(p1);
        CharSequence p1 = k.I0(p1);
        String p1 = p1.toString();
        int v1 = p1.length();
        if (v1 > 0) {
        } else {
        }
        if (0 != 0) {
            boolean v1 = TextUtils.isDigitsOnly(p1);
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                p0.C1(0);
            }
            if (v.a == 0) {
                String p1 = p0.getString(R.string.input_correct_phone);
                p0.toast(p1);
            }
        }
    }

    private static final void P1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.E1();
    }

    private final void Q1(boolean p0) {
        if (this.i == 0) {
            t.x("_binding");
        }
        if (p0 != 0) {
        } else {
        }
        String v3 = this.getString(R.string.bind_phone);
        0.toolbar.setTitle(v3);
        if (this.i == 0) {
            t.x("_binding");
        } else {
        }
        if (p0 != 0) {
        } else {
        }
        String p0 = this.getString(R.string.ensure_bind);
        this.i.btnBinderRequest.setText(p0);
    }

    public static void q1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        BinderPhoneActivity.N1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        BinderPhoneActivity.P1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        BinderPhoneActivity.O1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0, android.view.View p1) {
        BinderPhoneActivity.M1(p0, p1);
    }

    public static final void u1(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0) {
        p0.w1();
    }

    private final void w1() {
        if (this.i == 0) {
            t.x("_binding");
        }
        if (this.i == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.phoneEdt.getText();
        String v3 = String.valueOf(v3);
        CharSequence v3 = k.I0(v3);
        String v3 = v3.toString();
        boolean v3 = StringUtils.isNotEmpty(v3);
        if (v3 != 0) {
            if (this.i == 0) {
                t.x("_binding");
            } else {
            }
            Editable v1 = this.i.codeEdt.getText();
            String v1 = String.valueOf(v1);
            CharSequence v1 = k.I0(v1);
            String v1 = v1.toString();
            boolean v1 = StringUtils.isNotEmpty(v1);
            if (v1 != 0) {
            } else {
            }
            0.btnBinderRequest.setEnabled(0);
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
        t.x("_countryInfo");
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
        if (this.g == 1) {
            if (this.f != 0) {
                this.I1();
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                String v3 = p2.getSmsCode();
                ((MinePresenter) v0).o(p1, v3, p0, p3, p4);
            }
        }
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
        if (p0 != 0) {
            this.U1(p0);
            DemoCache.saveSelectCountryInfo(p0);
            String v0 = p0.getCountryNameStr(this);
            String v1 = p0.getCountryIcon();
            String p0 = p0.getCountryCode();
            this.K1(v0, v1, p0);
        }
    }

    public void T(String p0, String p1, String p2) {
        t.f(p0, "phone");
        t.f(p1, "smsCode");
        t.f(p2, "countryCode");
        if (this.g == 1) {
            if (this.f != 0) {
                this.I1();
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((MinePresenter) v0).p(p0, p1, p2);
            }
        }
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

    public final void U1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.d = p0;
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
        t.f(p0, "phone");
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
        if (v0 == 0) {
        } else {
            v0.setPhone(p0);
        }
        String p0 = this.getString(R.string.un_bind_phone_success);
        this.toast(p0);
        this.finish();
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
                        this.U1(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                        String v1 = ((CountryInfo) v0).getCountryNameStr(this);
                        String v2 = ((CountryInfo) v0).getCountryIcon();
                        String v0 = ((CountryInfo) v0).getCountryCode();
                        this.K1(v1, v2, v0);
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
        this.i = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        Intent p0 = this.getIntent();
        int p0 = p0.getIntExtra("hasBand", 0);
        this.g = p0;
        Intent p0 = this.getIntent();
        boolean p0 = p0.getBooleanExtra("isSetPassword", 0);
        this.h = p0;
        if (this.g == 1) {
            this.f = 1;
        }
        this.L1();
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
        if (this.i == 0) {
            t.x("_binding");
        }
        i v4 = this.getDialogManager();
        v0.c(this, v2, 0.codeGetTv, v4, p0);
        a p0 = this.F1();
        CountryInfo v0 = this.H1();
        String v0 = v0.getCountryCode();
        t.e(v0, "getCountryCode(...)");
        if (this.i == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.i.phoneEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        p0.d(this, v0, v1);
    }

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.H1();
        String v0 = v0.getCountryNameStr(this);
        CountryInfo v1 = this.H1();
        String v1 = v1.getCountryIcon();
        CountryInfo v2 = this.H1();
        String v2 = v2.getCountryCode();
        this.K1(v0, v1, v2);
        this.showKeyboard(0);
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

    // === Inner / Anonymous Class: BinderPhoneActivity$a ===
    // Source file: SourceFile
    public final class BinderPhoneActivity$a {
        private BinderPhoneActivity$a() {
            super();
        }

        public BinderPhoneActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, BinderPhoneActivity.class);
            v0.putExtra("hasBand", 1);
            p0.startActivity(v0);
        }

        public final void b(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, BinderPhoneActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: BinderPhoneActivity$b ===
    // Source file: SourceFile
    public final class BinderPhoneActivity$b implements android.text.InputFilter {
        BinderPhoneActivity$b() {
            super();
        }

        public CharSequence filter(CharSequence p0, int p1, int p2, android.text.Spanned p3, int p4, int p5) {
            boolean p0 = t.a(p0, " ");
            if (p0 != 0) {
                return "";
            }
            return 0;
        }

    }

    // === Inner / Anonymous Class: BinderPhoneActivity$c ===
    // Source file: SourceFile
    public final class BinderPhoneActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity a;

        public BinderPhoneActivity$c(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            BinderPhoneActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: BinderPhoneActivity$d ===
    // Source file: SourceFile
    public final class BinderPhoneActivity$d implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity a;

        public BinderPhoneActivity$d(com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            BinderPhoneActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
