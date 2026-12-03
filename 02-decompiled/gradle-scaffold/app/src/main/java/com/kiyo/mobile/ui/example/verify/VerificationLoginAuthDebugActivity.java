package com.kiyo.mobile.ui.example.verify;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity;
import com.kiyo.mobile.ui.login.activity.PasswordLoginActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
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
// Generic Signature: Lcom/kiyo/mobile/ui/example/verify/Hilt_VerificationLoginAuthDebugActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class VerificationLoginAuthDebugActivity extends com.kiyo.mobile.ui.example.verify.Hilt_VerificationLoginAuthDebugActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView {
    public static final com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity$a i;
    private String e;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo f;
    private com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding g;
    private final android.text.InputFilter h;

    static {
        VerificationLoginAuthDebugActivity$a v0 = new VerificationLoginAuthDebugActivity$a(0);
        VerificationLoginAuthDebugActivity.i = v0;
    }

    public VerificationLoginAuthDebugActivity() {
        super();
        this.e = "";
        VerificationLoginAuthDebugActivity$b v0 = new VerificationLoginAuthDebugActivity$b();
        this.h = v0;
    }

    public static void C1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.Q1(p0, p1);
    }

    public static void E1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.U1(p0, p1);
    }

    public static void F1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.N1(p0, p1);
    }

    public static void H1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.O1(p0, p1);
    }

    public static final void I1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0) {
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
        i v0 = this.getDialogManager();
        v0.y();
        if (this.g == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        CountryInfo v3 = this.M1();
        String v3 = v3.getCountryCode();
        ((IAuthCore) v1).phoneLoginByFirebaseDebugAuth(v0, this.e, v3);
    }

    private static final void N1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.L1();
    }

    private static final void O1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        double v0 = Math.random();
        String p1 = String.valueOf((((v0 * ((double) 9)) + ((double) 1)) * ((double) 100000)), v1);
        p0.e = p1;
        if (p0.g == 0) {
            t.x("_binding");
        }
        0.codeEdt.setText(p0.e);
    }

    private static final void P1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void Q1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void U1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        PasswordLoginActivity.g.a(p0);
    }

    private static final void V1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.a2();
    }

    private final void W1(String p0, String p1, String p2) {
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

    private final void a2() {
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

    public static void u1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.V1(p0, p1);
    }

    public static void w1(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0, android.view.View p1) {
        VerificationLoginAuthDebugActivity.P1(p0, p1);
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo M1() {
        if (this.f != 0) {
            return this.f;
        }
        t.x("countryInfo");
        return 0;
    }

    public final void Y1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.f = p0;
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
                        this.Y1(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                        String v1 = ((CountryInfo) v0).getCountryNameStr(this);
                        String v2 = ((CountryInfo) v0).getCountryIcon();
                        String v0 = ((CountryInfo) v0).getCountryCode();
                        this.W1(v1, v2, v0);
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
        new InputFilter[][1][0] = this.h;
        0.phoneEdt.setFilters(new InputFilter[][1]);
        t.c(0.phoneEdt);
        VerificationLoginAuthDebugActivity$d v2 = new VerificationLoginAuthDebugActivity$d(this);
        0.phoneEdt.addTextChangedListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        t.e(0.codeEdt, "codeEdt");
        VerificationLoginAuthDebugActivity$c v2 = new VerificationLoginAuthDebugActivity$c(this);
        0.codeEdt.addTextChangedListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.g == 0) {
            t.x("_binding");
        }
        a v2 = new a(this);
        0.nextBtn.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        b v2 = new b(this);
        0.codeGetTv.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        c v2 = new c(this);
        0.ivNationalFlag.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        d v2 = new d(this);
        0.tvPhoneCountyCode.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        }
        e v2 = new e(this);
        0.pwdTv.setOnClickListener(v2);
        if (this.g == 0) {
            t.x("_binding");
        } else {
        }
        f v0 = new f(this);
        this.g.contactUsTv.setOnClickListener(v0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.a(this, p0);
    }

    public void onGetCountryListResult(java.util.List p0) {
        b.b(this, p0);
    }

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.M1();
        String v0 = v0.getCountryNameStr(this);
        CountryInfo v1 = this.M1();
        String v1 = v1.getCountryIcon();
        CountryInfo v2 = this.M1();
        String v2 = v2.getCountryCode();
        this.W1(v0, v1, v2);
        this.showKeyboard(0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: VerificationLoginAuthDebugActivity$a ===
    // Source file: SourceFile
    public final class VerificationLoginAuthDebugActivity$a {
        private VerificationLoginAuthDebugActivity$a() {
            super();
        }

        public VerificationLoginAuthDebugActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: VerificationLoginAuthDebugActivity$b ===
    // Source file: SourceFile
    public final class VerificationLoginAuthDebugActivity$b implements android.text.InputFilter {
        VerificationLoginAuthDebugActivity$b() {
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

    // === Inner / Anonymous Class: VerificationLoginAuthDebugActivity$c ===
    // Source file: SourceFile
    public final class VerificationLoginAuthDebugActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity a;

        public VerificationLoginAuthDebugActivity$c(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            VerificationLoginAuthDebugActivity.I1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: VerificationLoginAuthDebugActivity$d ===
    // Source file: SourceFile
    public final class VerificationLoginAuthDebugActivity$d implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity a;

        public VerificationLoginAuthDebugActivity$d(com.kiyo.mobile.ui.example.verify.VerificationLoginAuthDebugActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            VerificationLoginAuthDebugActivity.I1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
