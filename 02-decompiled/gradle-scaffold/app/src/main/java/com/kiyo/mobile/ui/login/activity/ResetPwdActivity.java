package com.kiyo.mobile.ui.login.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.auth.PhoneAuthCredential;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityResetPwdBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.List;
import kotlin.LazyThreadSafetyMode;

@lf.b(MinePresenter.class)
public final class ResetPwdActivity extends Hilt_ResetPwdActivity<rb.b, MinePresenter> implements rb.b, zc.b {
    public static final a j = new a(null);
    public CountryInfo e;
    public zc.a f;
    private ActivityResetPwdBinding g;
    private final kotlin.f h;
    private final kotlin.f i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            aVar.a(context, z);
        }

        public final void a(Context context, boolean z) {
            kotlin.jvm.internal.r.h(context, "context");
            Intent intent = new Intent(context, ResetPwdActivity.class);
            intent.putExtra("IS_SET_PASSWORD", z);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            ResetPwdActivity.this.H1();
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
            ResetPwdActivity.this.H1();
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
            ResetPwdActivity.this.H1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class e implements TextWatcher {
        public e() {
        }

        public void afterTextChanged(Editable editable) {
            ResetPwdActivity.this.H1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public ResetPwdActivity() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.ui.login.activity.r0
            public final Object invoke() {
                return Boolean.valueOf(ResetPwdActivity.d2(this.a));
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.i = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.ui.login.activity.s0
            public final Object invoke() {
                return ResetPwdActivity.B1();
            }
        });
    }

    public static final UserInfo B1() {
        return CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    public final void H1() {
        boolean z;
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        ActivityResetPwdBinding activityResetPwdBinding2 = null;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        AppCompatButton appCompatButton = activityResetPwdBinding.commitBtn;
        ActivityResetPwdBinding activityResetPwdBinding3 = this.g;
        if (activityResetPwdBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding3 = null;
        }
        Editable text = activityResetPwdBinding3.phoneEdt.getText();
        if (text == null || text.length() == 0) {
            z = false;
        } else {
            ActivityResetPwdBinding activityResetPwdBinding4 = this.g;
            if (activityResetPwdBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityResetPwdBinding4 = null;
            }
            Editable text2 = activityResetPwdBinding4.codeEdt.getText();
            if (text2 == null || text2.length() == 0) {
                z = false;
            } else {
                ActivityResetPwdBinding activityResetPwdBinding5 = this.g;
                if (activityResetPwdBinding5 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityResetPwdBinding5 = null;
                }
                Editable text3 = activityResetPwdBinding5.inputNewPwdEdt.getText();
                if (text3 == null || text3.length() == 0) {
                    z = false;
                } else {
                    ActivityResetPwdBinding activityResetPwdBinding6 = this.g;
                    if (activityResetPwdBinding6 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        activityResetPwdBinding2 = activityResetPwdBinding6;
                    }
                    Editable text4 = activityResetPwdBinding2.inputPwdEnsureEdt.getText();
                    if (text4 == null || text4.length() == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        }
        appCompatButton.setEnabled(z);
    }

    private final void J1() {
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        Editable text = activityResetPwdBinding.phoneEdt.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        if (charSequenceC1 == null || charSequenceC1.length() == 0) {
            toast(R.string.phone_is_not_empty);
            return;
        }
        ActivityResetPwdBinding activityResetPwdBinding2 = this.g;
        if (activityResetPwdBinding2 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding2 = null;
        }
        Editable text2 = activityResetPwdBinding2.codeEdt.getText();
        CharSequence charSequenceC2 = text2 != null ? kotlin.text.q.c1(text2) : null;
        if (charSequenceC2 == null || charSequenceC2.length() == 0) {
            toast(R.string.input_verify_code);
            return;
        }
        ActivityResetPwdBinding activityResetPwdBinding3 = this.g;
        if (activityResetPwdBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding3 = null;
        }
        Editable text3 = activityResetPwdBinding3.inputNewPwdEdt.getText();
        CharSequence charSequenceC3 = text3 != null ? kotlin.text.q.c1(text3) : null;
        ActivityResetPwdBinding activityResetPwdBinding4 = this.g;
        if (activityResetPwdBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding4 = null;
        }
        Editable text4 = activityResetPwdBinding4.inputPwdEnsureEdt.getText();
        CharSequence charSequenceC4 = text4 != null ? kotlin.text.q.c1(text4) : null;
        if (charSequenceC3 == null || charSequenceC3.length() == 0 || charSequenceC4 == null || charSequenceC4.length() == 0 || !kotlin.jvm.internal.r.c(charSequenceC3.toString(), charSequenceC4.toString())) {
            toast(R.string.two_passwords_are_different);
            return;
        }
        zc.a aVarQ1 = Q1();
        String countryCode = Y1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        aVarQ1.e(countryCode, charSequenceC1.toString(), charSequenceC2.toString());
    }

    private final void O1() {
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        Editable text = activityResetPwdBinding.phoneEdt.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        if (charSequenceC1 == null || charSequenceC1.length() == 0) {
            toast(R.string.phone_is_not_empty);
            return;
        }
        SmsFilterInfo smsFilterInfoF = Q1().f();
        if (smsFilterInfoF != null) {
            onFilterSmsSuccess(smsFilterInfoF);
        } else {
            getDialogManager().D();
            getMvpPresenter().filterSms(Y1().getCountryShort(), Y1().getCountryCode(), charSequenceC1.toString(), 5);
        }
    }

    private final UserInfo b2() {
        return (UserInfo) this.i.getValue();
    }

    private final boolean c2() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    public static final boolean d2(ResetPwdActivity resetPwdActivity) {
        return resetPwdActivity.getIntent().getBooleanExtra("IS_SET_PASSWORD", false);
    }

    public static final void e2(ResetPwdActivity resetPwdActivity, View view) {
        resetPwdActivity.J1();
    }

    public static final void h2(ResetPwdActivity resetPwdActivity, View view) {
        resetPwdActivity.O1();
    }

    private final void k2(CountryInfo countryInfo) {
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        ActivityResetPwdBinding activityResetPwdBinding2 = null;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        activityResetPwdBinding.tvPhoneCountyCode.setText("+" + countryInfo.getCountryCode());
        ActivityResetPwdBinding activityResetPwdBinding3 = this.g;
        if (activityResetPwdBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityResetPwdBinding2 = activityResetPwdBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityResetPwdBinding2.ivNationalFlag, countryInfo.getCountryIcon());
    }

    @Override // rb.b
    public void D3(CountryInfo countryInfo) {
        if (countryInfo != null) {
            l2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            k2(countryInfo);
        }
    }

    public final zc.a Q1() {
        zc.a aVar = this.f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.r.z("authCodeWrapperFactory");
        return null;
    }

    public final CountryInfo Y1() {
        CountryInfo countryInfo = this.e;
        if (countryInfo != null) {
            return countryInfo;
        }
        kotlin.jvm.internal.r.z("_countryInfo");
        return null;
    }

    @Override // zc.b
    public void i0(String str, String str2, String str3) {
        kotlin.jvm.internal.r.h(str, "phone");
        kotlin.jvm.internal.r.h(str2, "smsCode");
        kotlin.jvm.internal.r.h(str3, "countryCode");
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        Editable text = activityResetPwdBinding.inputNewPwdEdt.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        ActivityResetPwdBinding activityResetPwdBinding2 = this.g;
        if (activityResetPwdBinding2 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding2 = null;
        }
        Editable text2 = activityResetPwdBinding2.inputPwdEnsureEdt.getText();
        CharSequence charSequenceC2 = text2 != null ? kotlin.text.q.c1(text2) : null;
        if (charSequenceC1 == null || charSequenceC1.length() == 0 || charSequenceC2 == null || charSequenceC2.length() == 0 || !kotlin.jvm.internal.r.c(charSequenceC1.toString(), charSequenceC2.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            getMvpPresenter().o0(str, str3, charSequenceC1.toString(), charSequenceC2.toString(), str2);
        }
    }

    public final void l2(CountryInfo countryInfo) {
        kotlin.jvm.internal.r.h(countryInfo, "<set-?>");
        this.e = countryInfo;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1) {
            if (intent == null || (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) == null) {
                return;
            }
            l2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            k2(countryInfo);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetPwdActivity
    protected void onCreate(Bundle bundle) {
        String phone;
        super.onCreate(bundle);
        ActivityResetPwdBinding activityResetPwdBindingInflate = ActivityResetPwdBinding.inflate(getLayoutInflater());
        this.g = activityResetPwdBindingInflate;
        setContentView(activityResetPwdBindingInflate.getRoot());
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        ActivityResetPwdBinding activityResetPwdBinding2 = null;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        back(activityResetPwdBinding.toolbar);
        ActivityResetPwdBinding activityResetPwdBinding3 = this.g;
        if (activityResetPwdBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding3 = null;
        }
        activityResetPwdBinding3.toolbar.setTitle(getString(c2() ? R.string.new_pwd_tip : R.string.reset_login_password));
        UserInfo userInfoB2 = b2();
        if (userInfoB2 == null || (phone = userInfoB2.getPhone()) == null) {
            phone = "";
        }
        String str = phone;
        if (kotlin.text.q.W(str, "-", false, 2, (Object) null)) {
            List listO0 = kotlin.text.q.O0(str, new String[]{"-"}, false, 0, 6, (Object) null);
            String str2 = (String) listO0.get(0);
            String str3 = (String) listO0.get(1);
            getMvpPresenter().H(str2);
            str = str3;
        }
        ActivityResetPwdBinding activityResetPwdBinding4 = this.g;
        if (activityResetPwdBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding4 = null;
        }
        AppCompatEditText appCompatEditText = activityResetPwdBinding4.phoneEdt;
        appCompatEditText.setText(str);
        appCompatEditText.setFocusable(false);
        appCompatEditText.setFocusableInTouchMode(false);
        kotlin.jvm.internal.r.e(appCompatEditText);
        com.tongdaxing.erban.libcommon.ext.g.b(appCompatEditText, 0, 1, (Object) null);
        appCompatEditText.addTextChangedListener(new d());
        ActivityResetPwdBinding activityResetPwdBinding5 = this.g;
        if (activityResetPwdBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding5 = null;
        }
        AppCompatEditText appCompatEditText2 = activityResetPwdBinding5.codeEdt;
        kotlin.jvm.internal.r.e(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.g.d(appCompatEditText2, 0, 1, (Object) null);
        appCompatEditText2.addTextChangedListener(new e());
        ActivityResetPwdBinding activityResetPwdBinding6 = this.g;
        if (activityResetPwdBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding6 = null;
        }
        activityResetPwdBinding6.codeGetTv.setClickable(true);
        ActivityResetPwdBinding activityResetPwdBinding7 = this.g;
        if (activityResetPwdBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding7 = null;
        }
        AppCompatEditText appCompatEditText3 = activityResetPwdBinding7.inputNewPwdEdt;
        kotlin.jvm.internal.r.g(appCompatEditText3, "inputNewPwdEdt");
        appCompatEditText3.addTextChangedListener(new b());
        ActivityResetPwdBinding activityResetPwdBinding8 = this.g;
        if (activityResetPwdBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding8 = null;
        }
        AppCompatEditText appCompatEditText4 = activityResetPwdBinding8.inputPwdEnsureEdt;
        kotlin.jvm.internal.r.g(appCompatEditText4, "inputPwdEnsureEdt");
        appCompatEditText4.addTextChangedListener(new c());
        ActivityResetPwdBinding activityResetPwdBinding9 = this.g;
        if (activityResetPwdBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding9 = null;
        }
        activityResetPwdBinding9.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.p0
            public final void onClick(View view) {
                ResetPwdActivity.h2(this.a, view);
            }
        });
        ActivityResetPwdBinding activityResetPwdBinding10 = this.g;
        if (activityResetPwdBinding10 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityResetPwdBinding2 = activityResetPwdBinding10;
        }
        activityResetPwdBinding2.commitBtn.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.q0
            public final void onClick(View view) {
                ResetPwdActivity.e2(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetPwdActivity
    protected void onDestroy() {
        Q1().a();
        super.onDestroy();
    }

    @Override // rb.b
    public void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        zc.a aVarQ1 = Q1();
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        ActivityResetPwdBinding activityResetPwdBinding2 = null;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        aVarQ1.c(this, lifecycle, activityResetPwdBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        zc.a aVarQ2 = Q1();
        String countryCode = Y1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        ActivityResetPwdBinding activityResetPwdBinding3 = this.g;
        if (activityResetPwdBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityResetPwdBinding2 = activityResetPwdBinding3;
        }
        aVarQ2.d(this, countryCode, kotlin.text.q.c1(String.valueOf(activityResetPwdBinding2.phoneEdt.getText())).toString());
    }

    protected void onResume() {
        super.onResume();
        k2(Y1());
        showKeyboard(false);
    }

    @Override // zc.b
    public void r(String str, String str2, PhoneAuthCredential phoneAuthCredential, String str3, String str4) {
        kotlin.jvm.internal.r.h(str, "areaCode");
        kotlin.jvm.internal.r.h(str2, "phoneNumber");
        kotlin.jvm.internal.r.h(phoneAuthCredential, "credential");
        kotlin.jvm.internal.r.h(str3, "authUid");
        kotlin.jvm.internal.r.h(str4, "token");
        ActivityResetPwdBinding activityResetPwdBinding = this.g;
        if (activityResetPwdBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding = null;
        }
        Editable text = activityResetPwdBinding.inputNewPwdEdt.getText();
        CharSequence charSequenceC1 = text != null ? kotlin.text.q.c1(text) : null;
        ActivityResetPwdBinding activityResetPwdBinding2 = this.g;
        if (activityResetPwdBinding2 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityResetPwdBinding2 = null;
        }
        Editable text2 = activityResetPwdBinding2.inputPwdEnsureEdt.getText();
        CharSequence charSequenceC2 = text2 != null ? kotlin.text.q.c1(text2) : null;
        if (charSequenceC1 == null || charSequenceC1.length() == 0 || charSequenceC2 == null || charSequenceC2.length() == 0 || !kotlin.jvm.internal.r.c(charSequenceC1.toString(), charSequenceC2.toString())) {
            toast(R.string.two_passwords_are_different);
        } else {
            getMvpPresenter().n0(str2, Y1().getCountryCode(), charSequenceC1.toString(), charSequenceC2.toString(), phoneAuthCredential.getSmsCode(), str3, str4);
        }
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetPwdActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}