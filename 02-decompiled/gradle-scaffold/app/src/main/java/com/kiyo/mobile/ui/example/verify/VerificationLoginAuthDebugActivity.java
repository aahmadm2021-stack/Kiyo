package com.kiyo.mobile.ui.example.verify;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.ui.login.activity.PasswordLoginActivity;
import com.kiyo.mobile.ui.login.activity.SelectCountryActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;
import vf.g;

@lf.b(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthDebugActivity, verificationLoginAuthDebugActivity
 */
public final class VerificationLoginAuthDebugActivity extends Hilt_VerificationLoginAuthDebugActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {
    public static final a j = new a(null);
    public CountryInfo g;
    private ActivityVerifyLoginBinding h;
    private String f = "";
    private final InputFilter i = new b();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements InputFilter {
        b() {
        }

        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            if (r.c(charSequence, " ")) {
                return "";
            }
            return null;
        }
    }

    public static final class c implements TextWatcher {
        public c() {
        }

        public void afterTextChanged(Editable editable) {
            VerificationLoginAuthDebugActivity.this.b2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class d implements TextWatcher {
        public d() {
        }

        public void afterTextChanged(Editable editable) {
            VerificationLoginAuthDebugActivity.this.b2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public final void b2() {
        boolean z;
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        AppCompatTextView appCompatTextView = activityVerifyLoginBinding.nextBtn;
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            r.z("_binding");
            activityVerifyLoginBinding3 = null;
        }
        if (StringUtils.isNotEmpty(q.c1(String.valueOf(activityVerifyLoginBinding3.phoneEdt.getText())).toString())) {
            ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.h;
            if (activityVerifyLoginBinding4 == null) {
                r.z("_binding");
            } else {
                activityVerifyLoginBinding2 = activityVerifyLoginBinding4;
            }
            if (StringUtils.isNotEmpty(q.c1(String.valueOf(activityVerifyLoginBinding2.codeEdt.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        appCompatTextView.setEnabled(z);
    }

    private final void c2() {
        getDialogManager().D();
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        if (activityVerifyLoginBinding == null) {
            r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        CoreManager.getCore(IAuthCore.class).phoneLoginByFirebaseDebugAuth(q.c1(String.valueOf(activityVerifyLoginBinding.phoneEdt.getText())).toString(), this.f, d2().getCountryCode());
    }

    public static final void e2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        verificationLoginAuthDebugActivity.c2();
    }

    public static final void h2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        verificationLoginAuthDebugActivity.f = String.valueOf(((Math.random() * ((double) 9)) + ((double) 1)) * ((double) 100000));
        ActivityVerifyLoginBinding activityVerifyLoginBinding = verificationLoginAuthDebugActivity.h;
        if (activityVerifyLoginBinding == null) {
            r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        activityVerifyLoginBinding.codeEdt.setText(verificationLoginAuthDebugActivity.f);
    }

    public static final void k2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        SelectCountryActivity.j.a(verificationLoginAuthDebugActivity);
    }

    public static final void l2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        SelectCountryActivity.j.a(verificationLoginAuthDebugActivity);
    }

    public static final void n2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        PasswordLoginActivity.h.a(verificationLoginAuthDebugActivity);
    }

    public static final void r2(VerificationLoginAuthDebugActivity verificationLoginAuthDebugActivity, View view) {
        verificationLoginAuthDebugActivity.u2();
    }

    private final void s2(String str, String str2, String str3) {
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        activityVerifyLoginBinding.tvPhoneCountyCode.setText("+" + str3);
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityVerifyLoginBinding2.ivNationalFlag, str2);
    }

    private final void u2() {
        String customServiceAr;
        String customServiceEn;
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        StringBuilder sb2 = new StringBuilder(getString(R.string.contact_us_tip));
        sb2.append("\n");
        if (clientConfigure == null || (customServiceAr = clientConfigure.getCustomServiceAr()) == null || customServiceAr.length() <= 0) {
            customServiceAr = null;
        }
        sb2.append(getString(R.string.contact_us_content_ar));
        sb2.append(customServiceAr);
        sb2.append("\n");
        if (clientConfigure == null || (customServiceEn = clientConfigure.getCustomServiceEn()) == null || customServiceEn.length() <= 0) {
            customServiceEn = null;
        }
        sb2.append(getString(R.string.contact_us_content_en));
        sb2.append(customServiceEn);
        getDialogManager().u(getString(R.string.tip_tips), sb2.toString(), true, (g.d) null);
    }

    public final CountryInfo d2() {
        CountryInfo countryInfo = this.g;
        if (countryInfo != null) {
            return countryInfo;
        }
        r.z("countryInfo");
        return null;
    }

    protected int j1() {
        return 4;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            t2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            s2(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        super/*com.kiyo.mobile.base.activity.BaseMvpActivity*/.onActivityResult(i, i2, intent);
    }

    @Override // com.kiyo.mobile.ui.example.verify.Hilt_VerificationLoginAuthDebugActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVerifyLoginBinding activityVerifyLoginBindingInflate = ActivityVerifyLoginBinding.inflate(getLayoutInflater());
        this.h = activityVerifyLoginBindingInflate;
        setContentView(activityVerifyLoginBindingInflate.getRoot());
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        AppCompatEditText appCompatEditText = activityVerifyLoginBinding.phoneEdt;
        appCompatEditText.setFilters(new InputFilter[]{this.i});
        r.e(appCompatEditText);
        appCompatEditText.addTextChangedListener(new d());
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            r.z("_binding");
            activityVerifyLoginBinding3 = null;
        }
        AppCompatEditText appCompatEditText2 = activityVerifyLoginBinding3.codeEdt;
        r.g(appCompatEditText2, "codeEdt");
        appCompatEditText2.addTextChangedListener(new c());
        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.h;
        if (activityVerifyLoginBinding4 == null) {
            r.z("_binding");
            activityVerifyLoginBinding4 = null;
        }
        back(activityVerifyLoginBinding4.toolbar);
        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = this.h;
        if (activityVerifyLoginBinding5 == null) {
            r.z("_binding");
            activityVerifyLoginBinding5 = null;
        }
        activityVerifyLoginBinding5.nextBtn.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.a
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.e2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = this.h;
        if (activityVerifyLoginBinding6 == null) {
            r.z("_binding");
            activityVerifyLoginBinding6 = null;
        }
        activityVerifyLoginBinding6.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.b
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.h2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = this.h;
        if (activityVerifyLoginBinding7 == null) {
            r.z("_binding");
            activityVerifyLoginBinding7 = null;
        }
        activityVerifyLoginBinding7.ivNationalFlag.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.c
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.k2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = this.h;
        if (activityVerifyLoginBinding8 == null) {
            r.z("_binding");
            activityVerifyLoginBinding8 = null;
        }
        activityVerifyLoginBinding8.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.d
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.l2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding9 = this.h;
        if (activityVerifyLoginBinding9 == null) {
            r.z("_binding");
            activityVerifyLoginBinding9 = null;
        }
        activityVerifyLoginBinding9.pwdTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.e
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.n2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding10 = this.h;
        if (activityVerifyLoginBinding10 == null) {
            r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding10;
        }
        activityVerifyLoginBinding2.contactUsTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.verify.f
            public final void onClick(View view) {
                VerificationLoginAuthDebugActivity.r2(this.a, view);
            }
        });
    }

    protected void onResume() {
        super.onResume();
        s2(d2().getCountryNameStr(this), d2().getCountryIcon(), d2().getCountryCode());
        showKeyboard(false);
    }

    @Override // com.kiyo.mobile.ui.example.verify.Hilt_VerificationLoginAuthDebugActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public final void t2(CountryInfo countryInfo) {
        r.h(countryInfo, "<set-?>");
        this.g = countryInfo;
    }
}