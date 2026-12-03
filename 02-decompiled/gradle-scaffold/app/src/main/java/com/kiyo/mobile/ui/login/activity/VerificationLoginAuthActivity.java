package com.kiyo.mobile.ui.login.activity;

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
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.wrapper.a;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.g;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;
import kotlin.text.k;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/login/activity/Hilt_VerificationLoginAuthActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/ui/wrapper/b;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class VerificationLoginAuthActivity extends com.kiyo.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView, com.kiyo.mobile.ui.wrapper.b {
    public static final com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity$a h;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo e;
    public com.kiyo.mobile.ui.wrapper.a f;
    private com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding g;

    static {
        VerificationLoginAuthActivity$a v0 = new VerificationLoginAuthActivity$a(0);
        VerificationLoginAuthActivity.h = v0;
    }

    public VerificationLoginAuthActivity() {
        super();
    }

    public static void C1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.U1(p0, p1);
    }

    public static void E1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.V1(p0, p1);
    }

    public static void F1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.Q1(p0, p1);
    }

    public static void H1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.P1(p0, p1);
    }

    public static final void I1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0) {
        p0.K1();
    }

    private final void K1() {
        if (this.g == 0) {
            t.x("_binding");
        }
        if (this.g == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.phoneEdt.getText();
        String v3 = String.valueOf(v3);
        CharSequence v3 = k.I0(v3);
        String v3 = v3.toString();
        boolean v3 = StringUtils.isNotEmpty(v3);
        if (v3 != 0) {
            if (this.g == 0) {
                t.x("_binding");
            } else {
            }
            Editable v1 = this.g.codeEdt.getText();
            String v1 = String.valueOf(v1);
            CharSequence v1 = k.I0(v1);
            String v1 = v1.toString();
            boolean v1 = StringUtils.isNotEmpty(v1);
            if (v1 != 0) {
            } else {
            }
            0.nextBtn.setEnabled(0);
        }
    }

    private final void L1() {
        if (this.g == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        if (this.g == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.g.codeEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        a v2 = this.M1();
        CountryInfo v3 = this.N1();
        String v3 = v3.getCountryCode();
        t.e(v3, "getCountryCode(...)");
        v2.e(v3, v0, v1);
    }

    private static final void O1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.d2();
    }

    private static final void P1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.L1();
    }

    private static final void Q1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.g == 0) {
            t.x("_binding");
        }
        Editable p1 = 0.phoneEdt.getText();
        if (p1 != 0) {
            String p1 = p1.toString();
        } else {
        }
        if (0 != 0) {
            int v3 = 0.length();
            if (v3 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                String p1 = p0.getString(R.string.input_correct_phone);
                p0.toast(p1);
            } else {
                boolean v0 = k.I(p1, " ", 0, 2, 0);
                if (v0 != 0) {
                    String p1 = p0.getString(R.string.input_correct_phone);
                    p0.toast(p1);
                } else {
                    a v0 = p0.M1();
                    SmsFilterInfo v0 = v0.f();
                    if (v0 == 0) {
                        i v0 = p0.getDialogManager();
                        v0.y();
                        AbstractMvpPresenter v0 = p0.getMvpPresenter();
                        CountryInfo v1 = p0.N1();
                        String v1 = v1.getCountryShort();
                        CountryInfo p0 = p0.N1();
                        String p0 = p0.getCountryCode();
                        ((LoginPresenter) v0).filterSms(v1, p0, p1, 1);
                    } else {
                        p0.onFilterSmsSuccess(((LoginPresenter) v0));
                    }
                }
            }
        }
    }

    private static final void U1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void V1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void W1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        PasswordLoginActivity.g.a(p0);
    }

    private final void Y1(String p0, String p1, String p2) {
        if (this.g == 0) {
            t.x("_binding");
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("+");
        v2.append(p2);
        String p2 = v2.toString();
        0.tvPhoneCountyCode.setText(p2);
        if (this.g == 0) {
            t.x("_binding");
        } else {
        }
        f.e(this.g.ivNationalFlag, p1);
    }

    private final void d2() {
        ClientConfigure v0 = DemoCache.readClientConfigure();
        String v2 = this.getString(R.string.contact_us_tip);
        StringBuilder v1 = new StringBuilder(v2);
        v1.append("\n");
        if (v0 != 0) {
            String v6 = v0.getCustomServiceAr();
            if (v6 != 0) {
                int v7 = v6.length();
                if (v7 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                String v7 = this.getString(R.string.contact_us_content_ar);
                v1.append(v7);
                v1.append(0);
                v1.append("\n");
                if (v0 != 0) {
                    String v0 = v0.getCustomServiceEn();
                    if (v0 != 0) {
                        int v2 = v0.length();
                        if (v2 > 0) {
                        }
                        if (1 != 0) {
                        } else {
                        }
                        String v2 = this.getString(R.string.contact_us_content_en);
                        v1.append(v2);
                        v1.append(0);
                        i v0 = this.getDialogManager();
                        String v2 = this.getString(R.string.tip_tips);
                        String v1 = v1.toString();
                        v0.s(v2, v1, 1, 0);
                    }
                }
            }
        }
    }

    public static void u1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.O1(p0, p1);
    }

    public static void w1(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0, android.view.View p1) {
        VerificationLoginAuthActivity.W1(p0, p1);
    }

    public final com.kiyo.mobile.ui.wrapper.a M1() {
        if (this.f != 0) {
            return this.f;
        }
        t.x("authCodeWrapperFactory");
        return 0;
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo N1() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("countryInfo");
        return 0;
    }

    public void O(String p0, String p1, com.google.firebase.auth.PhoneAuthCredential p2, String p3, String p4) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        t.f(p2, "credential");
        t.f(p3, "authUid");
        t.f(p4, "token");
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        String v3 = p2.getSmsCode();
        ((IAuthCore) v0).phoneLoginByFirebaseAuth(p1, v3, p0, p3, p4);
    }

    public void T(String p0, String p1, String p2) {
        t.f(p0, "phone");
        t.f(p1, "smsCode");
        t.f(p2, "countryCode");
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        ((IAuthCore) v0).phoneLoginByNetEaseAuth(p0, p1, p2);
    }

    public final void a2(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.e = p0;
    }

    protected int l1() {
        return 4;
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10001) {
            if (p1 == -1) {
                if (p2 != 0) {
                    Parcelable v0 = p2.getParcelableExtra("selectedCountry");
                    if (((CountryInfo) v0) != 0) {
                        this.a2(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                        String v1 = ((CountryInfo) v0).getCountryNameStr(this);
                        String v2 = ((CountryInfo) v0).getCountryIcon();
                        String v0 = ((CountryInfo) v0).getCountryCode();
                        this.Y1(v1, v2, v0);
                    }
                }
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityVerifyLoginBinding p0 = ActivityVerifyLoginBinding.inflate(p0);
        t.c(p0);
        this.g = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.g == 0) {
            t.x("_binding");
        }
        t.c(0.phoneEdt);
        g.b(0.phoneEdt, 0, 1, 0);
        VerificationLoginAuthActivity$b v4 = new VerificationLoginAuthActivity$b(this);
        0.phoneEdt.addTextChangedListener(v4);
        if (this.g == 0) {
            t.x("_binding");
        }
        t.c(0.codeEdt);
        g.d(0.codeEdt, 0, 1, 0);
        VerificationLoginAuthActivity$c v2 = new VerificationLoginAuthActivity$c(this);
        0.codeEdt.addTextChangedListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.g == 0) {
            t.x("_binding");
        }
        y v2 = new y(this);
        0.nextBtn.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        z v2 = new z(this);
        0.codeGetTv.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        a0 v2 = new a0(this);
        0.tvPhoneCountyCode.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        b0 v2 = new b0(this);
        0.ivNationalFlag.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        c0 v2 = new c0(this);
        0.pwdTv.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        } else {
        }
        d0 v0 = new d0(this);
        this.g.contactUsTv.setOnClickListener(v0);
    }

    protected void onDestroy() {
        a v0 = this.M1();
        v0.a();
        this.onDestroy();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        a v0 = this.M1();
        Lifecycle v2 = this.getLifecycle();
        t.e(v2, "<get-lifecycle>(...)");
        if (this.g == 0) {
            t.x("_binding");
        }
        i v4 = this.getDialogManager();
        v0.c(this, v2, 0.codeGetTv, v4, p0);
        a p0 = this.M1();
        CountryInfo v0 = this.N1();
        String v0 = v0.getCountryCode();
        t.e(v0, "getCountryCode(...)");
        if (this.g == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.g.phoneEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        p0.d(this, v0, v1);
    }

    public void onGetCountryListResult(java.util.List p0) {
        b.b(this, p0);
    }

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.N1();
        String v0 = v0.getCountryNameStr(this);
        CountryInfo v1 = this.N1();
        String v1 = v1.getCountryIcon();
        CountryInfo v2 = this.N1();
        String v2 = v2.getCountryCode();
        this.Y1(v0, v1, v2);
        this.showKeyboard(0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: VerificationLoginAuthActivity$a ===
    // Source file: SourceFile
    public final class VerificationLoginAuthActivity$a {
        private VerificationLoginAuthActivity$a() {
            super();
        }

        public VerificationLoginAuthActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, VerificationLoginAuthActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: VerificationLoginAuthActivity$b ===
    // Source file: SourceFile
    public final class VerificationLoginAuthActivity$b implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity a;

        public VerificationLoginAuthActivity$b(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            VerificationLoginAuthActivity.I1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: VerificationLoginAuthActivity$c ===
    // Source file: SourceFile
    public final class VerificationLoginAuthActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity a;

        public VerificationLoginAuthActivity$c(com.kiyo.mobile.ui.login.activity.VerificationLoginAuthActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            VerificationLoginAuthActivity.I1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
