package com.kiyo.mobile.ui.login.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.auth.PhoneAuthCredential;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityVerifyLoginBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;

@lf.b(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthActivity, verificationLoginAuthActivity
 */
public final class VerificationLoginAuthActivity extends Hilt_VerificationLoginAuthActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, zc.b {
    public static final a i = new a(null);
    public CountryInfo f;
    public zc.a g;
    private ActivityVerifyLoginBinding h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            kotlin.jvm.internal.r.h(context, "context");
            context.startActivity(new Intent(context, VerificationLoginAuthActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            VerificationLoginAuthActivity.this.b2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class c implements TextWatcher {
        public c() {
        }

        public void afterTextChanged(Editable editable) {
            VerificationLoginAuthActivity.this.b2();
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
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        AppCompatTextView appCompatTextView = activityVerifyLoginBinding.nextBtn;
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding3 = null;
        }
        if (StringUtils.isNotEmpty(kotlin.text.q.c1(String.valueOf(activityVerifyLoginBinding3.phoneEdt.getText())).toString())) {
            ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.h;
            if (activityVerifyLoginBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityVerifyLoginBinding2 = activityVerifyLoginBinding4;
            }
            if (StringUtils.isNotEmpty(kotlin.text.q.c1(String.valueOf(activityVerifyLoginBinding2.codeEdt.getText())).toString())) {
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
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        String string = kotlin.text.q.c1(String.valueOf(activityVerifyLoginBinding.phoneEdt.getText())).toString();
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding3;
        }
        String string2 = kotlin.text.q.c1(String.valueOf(activityVerifyLoginBinding2.codeEdt.getText())).toString();
        zc.a aVarD2 = d2();
        String countryCode = e2().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        aVarD2.e(countryCode, string, string2);
    }

    public static final void h2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        verificationLoginAuthActivity.w2();
    }

    public static final void k2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        verificationLoginAuthActivity.c2();
    }

    public static final void l2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        ActivityVerifyLoginBinding activityVerifyLoginBinding = verificationLoginAuthActivity.h;
        if (activityVerifyLoginBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        Editable text = activityVerifyLoginBinding.phoneEdt.getText();
        String string = text != null ? text.toString() : null;
        if (string == null || string.length() == 0) {
            verificationLoginAuthActivity.toast(verificationLoginAuthActivity.getString(R.string.input_correct_phone));
            return;
        }
        if (kotlin.text.q.W(string, " ", false, 2, (Object) null)) {
            verificationLoginAuthActivity.toast(verificationLoginAuthActivity.getString(R.string.input_correct_phone));
            return;
        }
        SmsFilterInfo smsFilterInfoF = verificationLoginAuthActivity.d2().f();
        if (smsFilterInfoF != null) {
            verificationLoginAuthActivity.onFilterSmsSuccess(smsFilterInfoF);
        } else {
            verificationLoginAuthActivity.getDialogManager().D();
            verificationLoginAuthActivity.getMvpPresenter().filterSms(verificationLoginAuthActivity.e2().getCountryShort(), verificationLoginAuthActivity.e2().getCountryCode(), string, 1);
        }
    }

    public static final void n2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        SelectCountryActivity.j.a(verificationLoginAuthActivity);
    }

    public static final void r2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        SelectCountryActivity.j.a(verificationLoginAuthActivity);
    }

    public static final void s2(VerificationLoginAuthActivity verificationLoginAuthActivity, View view) {
        PasswordLoginActivity.h.a(verificationLoginAuthActivity);
    }

    private final void t2(String str, String str2, String str3) {
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        activityVerifyLoginBinding.tvPhoneCountyCode.setText("+" + str3);
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityVerifyLoginBinding2.ivNationalFlag, str2);
    }

    private final void w2() {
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
        getDialogManager().u(getString(R.string.tip_tips), sb2.toString(), true, (vf.g.d) null);
    }

    public final zc.a d2() {
        zc.a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.r.z("authCodeWrapperFactory");
        return null;
    }

    public final CountryInfo e2() {
        CountryInfo countryInfo = this.f;
        if (countryInfo != null) {
            return countryInfo;
        }
        kotlin.jvm.internal.r.z("countryInfo");
        return null;
    }

    @Override // zc.b
    public void i0(String str, String str2, String str3) {
        kotlin.jvm.internal.r.h(str, "phone");
        kotlin.jvm.internal.r.h(str2, "smsCode");
        kotlin.jvm.internal.r.h(str3, "countryCode");
        CoreManager.getCore(IAuthCore.class).phoneLoginByNetEaseAuth(str, str2, str3);
    }

    protected int j1() {
        return 4;
    }

    protected void onActivityResult(int i2, int i3, Intent intent) {
        CountryInfo countryInfo;
        if (i2 == 10001 && i3 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            u2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            t2(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        super/*com.kiyo.mobile.base.activity.BaseMvpActivity*/.onActivityResult(i2, i3, intent);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVerifyLoginBinding activityVerifyLoginBindingInflate = ActivityVerifyLoginBinding.inflate(getLayoutInflater());
        this.h = activityVerifyLoginBindingInflate;
        setContentView(activityVerifyLoginBindingInflate.getRoot());
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        AppCompatEditText appCompatEditText = activityVerifyLoginBinding.phoneEdt;
        kotlin.jvm.internal.r.e(appCompatEditText);
        com.tongdaxing.erban.libcommon.ext.g.b(appCompatEditText, 0, 1, (Object) null);
        appCompatEditText.addTextChangedListener(new b());
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding3 = null;
        }
        AppCompatEditText appCompatEditText2 = activityVerifyLoginBinding3.codeEdt;
        kotlin.jvm.internal.r.e(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.g.d(appCompatEditText2, 0, 1, (Object) null);
        appCompatEditText2.addTextChangedListener(new c());
        ActivityVerifyLoginBinding activityVerifyLoginBinding4 = this.h;
        if (activityVerifyLoginBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding4 = null;
        }
        back(activityVerifyLoginBinding4.toolbar);
        ActivityVerifyLoginBinding activityVerifyLoginBinding5 = this.h;
        if (activityVerifyLoginBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding5 = null;
        }
        activityVerifyLoginBinding5.nextBtn.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.x0
            public final void onClick(View view) {
                VerificationLoginAuthActivity.k2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding6 = this.h;
        if (activityVerifyLoginBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding6 = null;
        }
        activityVerifyLoginBinding6.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.y0
            public final void onClick(View view) {
                VerificationLoginAuthActivity.l2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding7 = this.h;
        if (activityVerifyLoginBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding7 = null;
        }
        activityVerifyLoginBinding7.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.z0
            public final void onClick(View view) {
                VerificationLoginAuthActivity.n2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding8 = this.h;
        if (activityVerifyLoginBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding8 = null;
        }
        activityVerifyLoginBinding8.ivNationalFlag.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.a1
            public final void onClick(View view) {
                VerificationLoginAuthActivity.r2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding9 = this.h;
        if (activityVerifyLoginBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding9 = null;
        }
        activityVerifyLoginBinding9.pwdTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.b1
            public final void onClick(View view) {
                VerificationLoginAuthActivity.s2(this.a, view);
            }
        });
        ActivityVerifyLoginBinding activityVerifyLoginBinding10 = this.h;
        if (activityVerifyLoginBinding10 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding10;
        }
        activityVerifyLoginBinding2.contactUsTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.c1
            public final void onClick(View view) {
                VerificationLoginAuthActivity.h2(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    protected void onDestroy() {
        d2().a();
        super.onDestroy();
    }

    public void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        zc.a aVarD2 = d2();
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        ActivityVerifyLoginBinding activityVerifyLoginBinding = this.h;
        ActivityVerifyLoginBinding activityVerifyLoginBinding2 = null;
        if (activityVerifyLoginBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityVerifyLoginBinding = null;
        }
        aVarD2.c(this, lifecycle, activityVerifyLoginBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        zc.a aVarD3 = d2();
        String countryCode = e2().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        ActivityVerifyLoginBinding activityVerifyLoginBinding3 = this.h;
        if (activityVerifyLoginBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityVerifyLoginBinding2 = activityVerifyLoginBinding3;
        }
        aVarD3.d(this, countryCode, kotlin.text.q.c1(String.valueOf(activityVerifyLoginBinding2.phoneEdt.getText())).toString());
    }

    protected void onResume() {
        super.onResume();
        t2(e2().getCountryNameStr(this), e2().getCountryIcon(), e2().getCountryCode());
        showKeyboard(false);
    }

    @Override // zc.b
    public void r(String str, String str2, PhoneAuthCredential phoneAuthCredential, String str3, String str4) {
        kotlin.jvm.internal.r.h(str, "areaCode");
        kotlin.jvm.internal.r.h(str2, "phoneNumber");
        kotlin.jvm.internal.r.h(phoneAuthCredential, "credential");
        kotlin.jvm.internal.r.h(str3, "authUid");
        kotlin.jvm.internal.r.h(str4, "token");
        CoreManager.getCore(IAuthCore.class).phoneLoginByFirebaseAuth(str2, phoneAuthCredential.getSmsCode(), str, str3, str4);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_VerificationLoginAuthActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public final void u2(CountryInfo countryInfo) {
        kotlin.jvm.internal.r.h(countryInfo, "<set-?>");
        this.f = countryInfo;
    }
}