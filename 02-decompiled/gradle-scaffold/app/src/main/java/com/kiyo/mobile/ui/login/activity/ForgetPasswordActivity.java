package com.kiyo.mobile.ui.login.activity;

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
import com.tongdaxing.erban.databinding.ActivityForgetPswBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;

@lf.b(LoginPresenter.class)
public final class ForgetPasswordActivity extends Hilt_ForgetPasswordActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, zc.b {
    public static final a h = new a(null);
    public CountryInfo e;
    public zc.a f;
    private ActivityForgetPswBinding g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            ForgetPasswordActivity.this.C1();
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
            ForgetPasswordActivity.this.C1();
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
            ForgetPasswordActivity.this.C1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    public final void C1() {
        boolean z;
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        ActivityForgetPswBinding activityForgetPswBinding2 = null;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        AppCompatTextView appCompatTextView = activityForgetPswBinding.btnModify;
        ActivityForgetPswBinding activityForgetPswBinding3 = this.g;
        if (activityForgetPswBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding3 = null;
        }
        Editable text = activityForgetPswBinding3.phoneEdt.getText();
        if (text == null || text.length() == 0) {
            z = false;
        } else {
            ActivityForgetPswBinding activityForgetPswBinding4 = this.g;
            if (activityForgetPswBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityForgetPswBinding4 = null;
            }
            Editable text2 = activityForgetPswBinding4.codeEdt.getText();
            if (text2 == null || text2.length() == 0) {
                z = false;
            } else {
                ActivityForgetPswBinding activityForgetPswBinding5 = this.g;
                if (activityForgetPswBinding5 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityForgetPswBinding5 = null;
                }
                Editable text3 = activityForgetPswBinding5.etPassword.getText();
                if (text3 == null || text3.length() == 0) {
                    z = false;
                } else {
                    ActivityForgetPswBinding activityForgetPswBinding6 = this.g;
                    if (activityForgetPswBinding6 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        activityForgetPswBinding2 = activityForgetPswBinding6;
                    }
                    Editable text4 = activityForgetPswBinding2.etPasswordAgain.getText();
                    if (text4 == null || text4.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        }
        appCompatTextView.setEnabled(z);
    }

    private final void H1() {
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        ActivityForgetPswBinding activityForgetPswBinding2 = null;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        String string = kotlin.text.q.c1(String.valueOf(activityForgetPswBinding.phoneEdt.getText())).toString();
        ActivityForgetPswBinding activityForgetPswBinding3 = this.g;
        if (activityForgetPswBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding3 = null;
        }
        String string2 = kotlin.text.q.c1(String.valueOf(activityForgetPswBinding3.etPassword.getText())).toString();
        ActivityForgetPswBinding activityForgetPswBinding4 = this.g;
        if (activityForgetPswBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding4 = null;
        }
        String string3 = kotlin.text.q.c1(String.valueOf(activityForgetPswBinding4.etPasswordAgain.getText())).toString();
        ActivityForgetPswBinding activityForgetPswBinding5 = this.g;
        if (activityForgetPswBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityForgetPswBinding2 = activityForgetPswBinding5;
        }
        String string4 = kotlin.text.q.c1(String.valueOf(activityForgetPswBinding2.codeEdt.getText())).toString();
        if (!StringUtils.isNotEmpty(string4)) {
            toast(getString(R.string.register_code_empty));
            return;
        }
        String strQ1 = Q1(string, string2, string3);
        if (strQ1.length() != 0) {
            toast(strQ1);
            return;
        }
        zc.a aVarJ1 = J1();
        String countryCode = O1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        aVarJ1.e(countryCode, string, string4);
    }

    private final String Q1(String str, String str2, String str3) {
        if (StringUtils.isEmpty(str2) || str2.length() < 6) {
            String string = getString(R.string.register_check_password);
            kotlin.jvm.internal.r.g(string, "getString(...)");
            return string;
        }
        if (!kotlin.jvm.internal.r.c(str2, str3)) {
            String string2 = getString(R.string.two_passwords_are_different);
            kotlin.jvm.internal.r.g(string2, "getString(...)");
            return string2;
        }
        if (!StringUtils.isEmpty(str)) {
            return "";
        }
        String string3 = getString(R.string.register_fill_phone);
        kotlin.jvm.internal.r.g(string3, "getString(...)");
        return string3;
    }

    private final void Y1(String str, String str2, String str3) {
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        ActivityForgetPswBinding activityForgetPswBinding2 = null;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        activityForgetPswBinding.tvPhoneCountyCode.setText("+" + str3);
        ActivityForgetPswBinding activityForgetPswBinding3 = this.g;
        if (activityForgetPswBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityForgetPswBinding2 = activityForgetPswBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityForgetPswBinding2.ivNationalFlag, str2);
    }

    private final void c2() {
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        ActivityForgetPswBinding activityForgetPswBinding2 = null;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        AppCompatEditText appCompatEditText = activityForgetPswBinding.codeEdt;
        kotlin.jvm.internal.r.e(appCompatEditText);
        com.tongdaxing.erban.libcommon.ext.g.d(appCompatEditText, 0, 1, (Object) null);
        appCompatEditText.addTextChangedListener(new c());
        ActivityForgetPswBinding activityForgetPswBinding3 = this.g;
        if (activityForgetPswBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding3 = null;
        }
        AppCompatEditText appCompatEditText2 = activityForgetPswBinding3.phoneEdt;
        kotlin.jvm.internal.r.e(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.g.b(appCompatEditText2, 0, 1, (Object) null);
        appCompatEditText2.addTextChangedListener(new d());
        ActivityForgetPswBinding activityForgetPswBinding4 = this.g;
        if (activityForgetPswBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding4 = null;
        }
        AppCompatEditText appCompatEditText3 = activityForgetPswBinding4.etPassword;
        kotlin.jvm.internal.r.g(appCompatEditText3, "etPassword");
        appCompatEditText3.addTextChangedListener(new b());
        ActivityForgetPswBinding activityForgetPswBinding5 = this.g;
        if (activityForgetPswBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding5 = null;
        }
        activityForgetPswBinding5.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.q
            public final void onClick(View view) {
                ForgetPasswordActivity.h2(this.a, view);
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding6 = this.g;
        if (activityForgetPswBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding6 = null;
        }
        activityForgetPswBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.r
            public final void onClick(View view) {
                ForgetPasswordActivity.k2(this.a, view);
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding7 = this.g;
        if (activityForgetPswBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding7 = null;
        }
        activityForgetPswBinding7.ivNationalFlag.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.s
            public final void onClick(View view) {
                ForgetPasswordActivity.d2(this.a, view);
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding8 = this.g;
        if (activityForgetPswBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding8 = null;
        }
        activityForgetPswBinding8.btnModify.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.t
            public final void onClick(View view) {
                ForgetPasswordActivity.e2(this.a, view);
            }
        });
        ActivityForgetPswBinding activityForgetPswBinding9 = this.g;
        if (activityForgetPswBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityForgetPswBinding2 = activityForgetPswBinding9;
        }
        back(activityForgetPswBinding2.toolbar);
    }

    public static final void d2(ForgetPasswordActivity forgetPasswordActivity, View view) {
        SelectCountryActivity.j.a(forgetPasswordActivity);
    }

    public static final void e2(ForgetPasswordActivity forgetPasswordActivity, View view) {
        forgetPasswordActivity.H1();
    }

    public static final void h2(ForgetPasswordActivity forgetPasswordActivity, View view) {
        ActivityForgetPswBinding activityForgetPswBinding = forgetPasswordActivity.g;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        String string = kotlin.text.q.c1(String.valueOf(activityForgetPswBinding.phoneEdt.getText())).toString();
        String str = string.length() > 0 ? string : null;
        if (str == null) {
            forgetPasswordActivity.toast(forgetPasswordActivity.getString(R.string.input_correct_phone));
            return;
        }
        SmsFilterInfo smsFilterInfoF = forgetPasswordActivity.J1().f();
        if (smsFilterInfoF != null) {
            forgetPasswordActivity.onFilterSmsSuccess(smsFilterInfoF);
        } else {
            forgetPasswordActivity.getDialogManager().D();
            forgetPasswordActivity.getMvpPresenter().filterSms(forgetPasswordActivity.O1().getCountryShort(), forgetPasswordActivity.O1().getCountryCode(), str, 2);
        }
    }

    public static final void k2(ForgetPasswordActivity forgetPasswordActivity, View view) {
        SelectCountryActivity.j.a(forgetPasswordActivity);
    }

    public final zc.a J1() {
        zc.a aVar = this.f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.r.z("authCodeWrapperFactory");
        return null;
    }

    public final CountryInfo O1() {
        CountryInfo countryInfo = this.e;
        if (countryInfo != null) {
            return countryInfo;
        }
        kotlin.jvm.internal.r.z("countryInfo");
        return null;
    }

    public final void b2(CountryInfo countryInfo) {
        kotlin.jvm.internal.r.h(countryInfo, "<set-?>");
        this.e = countryInfo;
    }

    @Override // zc.b
    public void i0(String str, String str2, String str3) {
        kotlin.jvm.internal.r.h(str, "phone");
        kotlin.jvm.internal.r.h(str2, "smsCode");
        kotlin.jvm.internal.r.h(str3, "countryCode");
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        Editable text = activityForgetPswBinding.etPassword.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        if (charSequenceC1 != null && charSequenceC1.length() != 0) {
            getMvpPresenter().requestResetPwdByNetEaseAuth(str, str2, charSequenceC1.toString(), str3);
        } else {
            toast(R.string.register_check_password);
            dismissDialog();
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            b2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            Y1(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityForgetPswBinding activityForgetPswBindingInflate = ActivityForgetPswBinding.inflate(getLayoutInflater());
        this.g = activityForgetPswBindingInflate;
        setContentView(activityForgetPswBindingInflate.getRoot());
        c2();
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    protected void onDestroy() {
        J1().a();
        super.onDestroy();
    }

    public void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        zc.a aVarJ1 = J1();
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        ActivityForgetPswBinding activityForgetPswBinding2 = null;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        aVarJ1.c(this, lifecycle, activityForgetPswBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        zc.a aVarJ2 = J1();
        String countryCode = O1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        ActivityForgetPswBinding activityForgetPswBinding3 = this.g;
        if (activityForgetPswBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityForgetPswBinding2 = activityForgetPswBinding3;
        }
        aVarJ2.d(this, countryCode, kotlin.text.q.c1(String.valueOf(activityForgetPswBinding2.phoneEdt.getText())).toString());
    }

    protected void onResume() {
        super.onResume();
        Y1(O1().getCountryNameStr(this), O1().getCountryIcon(), O1().getCountryCode());
        showKeyboard(false);
    }

    @Override // zc.b
    public void r(String str, String str2, PhoneAuthCredential phoneAuthCredential, String str3, String str4) {
        kotlin.jvm.internal.r.h(str, "areaCode");
        kotlin.jvm.internal.r.h(str2, "phoneNumber");
        kotlin.jvm.internal.r.h(phoneAuthCredential, "credential");
        kotlin.jvm.internal.r.h(str3, "authUid");
        kotlin.jvm.internal.r.h(str4, "token");
        ActivityForgetPswBinding activityForgetPswBinding = this.g;
        if (activityForgetPswBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityForgetPswBinding = null;
        }
        Editable text = activityForgetPswBinding.etPassword.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        if (charSequenceC1 != null && charSequenceC1.length() != 0) {
            getMvpPresenter().requestResetPwdByFirebaseAuth(str2, phoneAuthCredential.getSmsCode(), charSequenceC1.toString(), str, str3, str4);
        } else {
            toast(R.string.register_check_password);
            dismissDialog();
        }
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ForgetPasswordActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}