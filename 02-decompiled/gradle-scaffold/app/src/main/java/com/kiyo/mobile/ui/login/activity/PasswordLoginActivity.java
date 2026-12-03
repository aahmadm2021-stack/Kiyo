package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.erban.databinding.ActivityPwdLoginBinding;
import com.tongdaxing.erban.libcommon.ext.c;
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
// Generic Signature: Lcom/kiyo/mobile/ui/login/activity/Hilt_PasswordLoginActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class PasswordLoginActivity extends com.kiyo.mobile.ui.login.activity.Hilt_PasswordLoginActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView {
    public static final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity$a g;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo e;
    private com.tongdaxing.erban.databinding.ActivityPwdLoginBinding f;

    static {
        PasswordLoginActivity$a v0 = new PasswordLoginActivity$a(0);
        PasswordLoginActivity.g = v0;
    }

    public PasswordLoginActivity() {
        super();
    }

    public static void C1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
        PasswordLoginActivity.L1(p0);
    }

    public static final void E1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
        p0.F1();
    }

    private final void F1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.phoneEdt.getText();
        String v3 = String.valueOf(v3);
        CharSequence v3 = k.I0(v3);
        String v3 = v3.toString();
        boolean v3 = StringUtils.isNotEmpty(v3);
        if (v3 != 0) {
            if (this.f == 0) {
                t.x("_binding");
            } else {
            }
            Editable v1 = this.f.pwdEdt.getText();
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

    private static final void I1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.f == 0) {
            t.x("_binding");
        }
        Editable p1 = 0.phoneEdt.getText();
        String p1 = String.valueOf(p1);
        CharSequence p1 = k.I0(p1);
        String p1 = p1.toString();
        if (p0.f == 0) {
            t.x("_binding");
        } else {
        }
        Editable v0 = p0.f.pwdEdt.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        int v1 = p1.length();
        if (v1 > 12) {
            String p1 = p0.getString(R.string.account_number_must_than_12_byte);
            p0.toast(p1);
            return;
        }
        int v1 = v0.length();
        if (v1 < 6) {
            String p1 = p0.getString(R.string.pwd_number_must_than_6_byte);
            p0.toast(p1);
            return;
        }
        i v1 = p0.getDialogManager();
        String v2 = p0.getString(R.string.logging_in);
        v1.z(v2);
        DemoCache.saveLoginPhone(p1);
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        CountryInfo v2 = p0.H1();
        String v2 = v2.getCountryCode();
        int p0 = p0.l1();
        ((IAuthCore) v1).login(p1, v0, v2, p0);
    }

    private static final void K1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        VerificationLoginAuthActivity.h.a(p0);
    }

    private static final void L1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
        t.f(p0, "this$0");
        VerificationLoginAuthActivity.h.a(p0);
    }

    private final void M1(String p0, String p1, String p2) {
        if (this.f == 0) {
            t.x("_binding");
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("+");
        v2.append(p2);
        String p2 = v2.toString();
        0.tvPhoneCountyCode.setText(p2);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        f.e(this.f.ivNationalFlag, p1);
    }

    private final void initiate() {
        if (this.f == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.f == 0) {
            t.x("_binding");
        }
        r v3 = new r(this);
        0.tvRegister.setOnClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        s v3 = new s(this);
        0.toolbar.setOnRightTitleClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        String v3 = DemoCache.readLoginPhone();
        0.phoneEdt.setText(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.e(0.phoneEdt, "phoneEdt");
        PasswordLoginActivity$f v3 = new PasswordLoginActivity$f(this);
        0.phoneEdt.addTextChangedListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.e(0.pwdEdt, "pwdEdt");
        PasswordLoginActivity$g v3 = new PasswordLoginActivity$g(this);
        0.pwdEdt.addTextChangedListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        if (0.forgetPwdTv != 0) {
            PasswordLoginActivity$b v5 = new PasswordLoginActivity$b(0.forgetPwdTv, 500, v4, this);
            0.forgetPwdTv.setOnClickListener(v5);
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        if (0.contactUsTv != 0) {
            PasswordLoginActivity$c v5 = new PasswordLoginActivity$c(0.contactUsTv, 500, v4, this);
            0.contactUsTv.setOnClickListener(v5);
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        if (0.tvPhoneCountyCode != 0) {
            PasswordLoginActivity$d v5 = new PasswordLoginActivity$d(0.tvPhoneCountyCode, 500, v4, this);
            0.tvPhoneCountyCode.setOnClickListener(v5);
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        if (0.ivNationalFlag != 0) {
            PasswordLoginActivity$e v5 = new PasswordLoginActivity$e(0.ivNationalFlag, 500, v4, this);
            0.ivNationalFlag.setOnClickListener(v5);
        }
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        t v1 = new t(this);
        this.f.nextBtn.setOnClickListener(v1);
    }

    public static void u1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0, android.view.View p1) {
        PasswordLoginActivity.I1(p0, p1);
    }

    public static void w1(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0, android.view.View p1) {
        PasswordLoginActivity.K1(p0, p1);
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo H1() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("countryInfo");
        return 0;
    }

    public final void N1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.e = p0;
    }

    protected int l1() {
        return 3;
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10001) {
            if (p1 == -1) {
                if (p2 != 0) {
                    Parcelable v0 = p2.getParcelableExtra("selectedCountry");
                    if (((CountryInfo) v0) != 0) {
                        this.N1(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                        String v1 = ((CountryInfo) v0).getCountryNameStr(this);
                        String v2 = ((CountryInfo) v0).getCountryIcon();
                        String v0 = ((CountryInfo) v0).getCountryCode();
                        this.M1(v1, v2, v0);
                    }
                }
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityPwdLoginBinding p0 = ActivityPwdLoginBinding.inflate(p0);
        t.c(p0);
        this.f = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.initiate();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.a(this, p0);
    }

    public void onGetCountryListResult(java.util.List p0) {
        b.b(this, p0);
    }

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.H1();
        String v0 = v0.getCountryNameStr(this);
        CountryInfo v1 = this.H1();
        String v1 = v1.getCountryIcon();
        CountryInfo v2 = this.H1();
        String v2 = v2.getCountryCode();
        this.M1(v0, v1, v2);
        this.showKeyboard(0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: PasswordLoginActivity$a ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$a {
        private PasswordLoginActivity$a() {
            super();
        }

        public PasswordLoginActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, PasswordLoginActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$b ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$b implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity c;

        public PasswordLoginActivity$b(android.view.View p0, long p1, com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            j.a(this.c);
            PasswordLoginActivity$b$a v2 = new PasswordLoginActivity$b$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$b$a ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$b$a implements Runnable {
        final android.view.View a;

        public PasswordLoginActivity$b$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$c ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$c implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity c;

        public PasswordLoginActivity$c(android.view.View p0, long p1, com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            ClientConfigure p0 = DemoCache.readClientConfigure();
            String v1 = this.c.getString(R.string.contact_us_tip);
            StringBuilder v0 = new StringBuilder(v1);
            v0.append("\n");
            if (p0 != 0) {
                String v5 = p0.getCustomServiceAr();
                if (v5 != 0) {
                    t.c(v5);
                    int v6 = v5.length();
                    if (v6 > 0) {
                    } else {
                    }
                    if (0 != 0) {
                    } else {
                    }
                    String v6 = this.c.getString(R.string.contact_us_content_ar);
                    v0.append(v6);
                    v0.append(0);
                    v0.append("\n");
                    if (p0 != 0) {
                        String p0 = p0.getCustomServiceEn();
                        if (p0 != 0) {
                            t.c(p0);
                            int v1 = p0.length();
                            if (v1 > 0) {
                            }
                            if (1 != 0) {
                            } else {
                            }
                            String v1 = this.c.getString(R.string.contact_us_content_en);
                            v0.append(v1);
                            v0.append(0);
                            i p0 = this.c.getDialogManager();
                            String v1 = this.c.getString(R.string.tip_tips);
                            String v0 = v0.toString();
                            p0.s(v1, v0, 1, 0);
                            PasswordLoginActivity$c$a v2 = new PasswordLoginActivity$c$a(this.a);
                            this.a.postDelayed(v2, this.b, v1);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$c$a ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$c$a implements Runnable {
        final android.view.View a;

        public PasswordLoginActivity$c$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$d ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$d implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity c;

        public PasswordLoginActivity$d(android.view.View p0, long p1, com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            SelectCountryActivity.j.a(this.c);
            PasswordLoginActivity$d$a v2 = new PasswordLoginActivity$d$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$d$a ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$d$a implements Runnable {
        final android.view.View a;

        public PasswordLoginActivity$d$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$e ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$e implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity c;

        public PasswordLoginActivity$e(android.view.View p0, long p1, com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            SelectCountryActivity.j.a(this.c);
            PasswordLoginActivity$e$a v2 = new PasswordLoginActivity$e$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$e$a ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$e$a implements Runnable {
        final android.view.View a;

        public PasswordLoginActivity$e$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$f ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$f implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity a;

        public PasswordLoginActivity$f(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            PasswordLoginActivity.E1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: PasswordLoginActivity$g ===
    // Source file: SourceFile
    public final class PasswordLoginActivity$g implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.PasswordLoginActivity a;

        public PasswordLoginActivity$g(com.kiyo.mobile.ui.login.activity.PasswordLoginActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            PasswordLoginActivity.E1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
