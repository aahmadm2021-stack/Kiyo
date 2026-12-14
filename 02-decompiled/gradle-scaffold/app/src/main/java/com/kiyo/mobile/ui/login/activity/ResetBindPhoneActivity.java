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
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 */
public final class ResetBindPhoneActivity extends Hilt_ResetBindPhoneActivity<rb.b, MinePresenter> implements rb.b, zc.b {
    public static final a h = new a(null);
    public CountryInfo e;
    public zc.a f;
    private ActivityBinderPhoneNumberBinding g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            kotlin.jvm.internal.r.h(context, "context");
            context.startActivity(new Intent(context, ResetBindPhoneActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        public void afterTextChanged(Editable editable) {
            ResetBindPhoneActivity.this.C1();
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
            ResetBindPhoneActivity.this.C1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    public final void C1() {
        boolean z;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        AppCompatButton appCompatButton = activityBinderPhoneNumberBinding.btnBinderRequest;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.g;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding3 = null;
        }
        Editable text = activityBinderPhoneNumberBinding3.phoneEdt.getText();
        if (text == null || text.length() == 0) {
            z = false;
        } else {
            ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.g;
            if (activityBinderPhoneNumberBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding4;
            }
            Editable text2 = activityBinderPhoneNumberBinding2.codeEdt.getText();
            if (text2 == null || text2.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        appCompatButton.setEnabled(z);
    }

    private final void J1() {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        Editable text = activityBinderPhoneNumberBinding.phoneEdt.getText();
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.g;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        Editable text2 = activityBinderPhoneNumberBinding2.codeEdt.getText();
        if (text == null || text.length() == 0 || text2 == null || text2.length() == 0) {
            toast(getString(R.string.message_not_empty));
            return;
        }
        zc.a aVarQ1 = Q1();
        String countryCode = Y1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        aVarQ1.e(countryCode, text.toString(), text2.toString());
    }

    private final void O1() {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        Editable text = activityBinderPhoneNumberBinding.phoneEdt.getText();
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
            getMvpPresenter().filterSms(Y1().getCountryShort(), Y1().getCountryCode(), charSequenceC1.toString(), 4);
        }
    }

    public static final void b2(ResetBindPhoneActivity resetBindPhoneActivity, View view) {
        SelectCountryActivity.j.a(resetBindPhoneActivity);
    }

    public static final void c2(ResetBindPhoneActivity resetBindPhoneActivity, View view) {
        SelectCountryActivity.j.a(resetBindPhoneActivity);
    }

    public static final void d2(ResetBindPhoneActivity resetBindPhoneActivity, View view) {
        resetBindPhoneActivity.J1();
    }

    public static final void e2(ResetBindPhoneActivity resetBindPhoneActivity, View view) {
        resetBindPhoneActivity.O1();
    }

    private final void h2() {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        activityBinderPhoneNumberBinding.tvPhoneCountyCode.setText("+" + Y1().getCountryCode());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.g;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        of.h.t(activityBinderPhoneNumberBinding2.ivNationalFlag, Y1().getCountryIcon());
    }

    public void H1() {
        ResetPwdActivity.a.b(ResetPwdActivity.j, this, false, 2, null);
        finish();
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
        kotlin.jvm.internal.r.z("countryInfo");
        return null;
    }

    @Override // rb.b
    public void a2(String str) {
        kotlin.jvm.internal.r.h(str, "phone");
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.setPhone(str);
        }
        H1();
    }

    @Override // zc.b
    public void i0(String str, String str2, String str3) {
        kotlin.jvm.internal.r.h(str, "phone");
        kotlin.jvm.internal.r.h(str2, "smsCode");
        kotlin.jvm.internal.r.h(str3, "countryCode");
        getMvpPresenter().s(str, str2, str3);
    }

    public final void k2(CountryInfo countryInfo) {
        kotlin.jvm.internal.r.h(countryInfo, "<set-?>");
        this.e = countryInfo;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            h2();
            k2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetBindPhoneActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBindingInflate = ActivityBinderPhoneNumberBinding.inflate(getLayoutInflater());
        this.g = activityBinderPhoneNumberBindingInflate;
        setContentView(activityBinderPhoneNumberBindingInflate.getRoot());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        back(activityBinderPhoneNumberBinding.toolbar);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.g;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding3 = null;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding3.phoneEdt;
        kotlin.jvm.internal.r.e(appCompatEditText);
        com.tongdaxing.erban.libcommon.ext.g.b(appCompatEditText, 0, 1, (Object) null);
        appCompatEditText.addTextChangedListener(new b());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.g;
        if (activityBinderPhoneNumberBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding4 = null;
        }
        AppCompatEditText appCompatEditText2 = activityBinderPhoneNumberBinding4.codeEdt;
        kotlin.jvm.internal.r.e(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.g.d(appCompatEditText2, 0, 1, (Object) null);
        appCompatEditText2.addTextChangedListener(new c());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = this.g;
        if (activityBinderPhoneNumberBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding5 = null;
        }
        activityBinderPhoneNumberBinding5.ivNationalFlag.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.j0
            public final void onClick(View view) {
                ResetBindPhoneActivity.b2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = this.g;
        if (activityBinderPhoneNumberBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding6 = null;
        }
        activityBinderPhoneNumberBinding6.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.k0
            public final void onClick(View view) {
                ResetBindPhoneActivity.c2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = this.g;
        if (activityBinderPhoneNumberBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding7 = null;
        }
        activityBinderPhoneNumberBinding7.btnBinderRequest.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.l0
            public final void onClick(View view) {
                ResetBindPhoneActivity.d2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = this.g;
        if (activityBinderPhoneNumberBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding8;
        }
        activityBinderPhoneNumberBinding2.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.m0
            public final void onClick(View view) {
                ResetBindPhoneActivity.e2(this.a, view);
            }
        });
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetBindPhoneActivity
    protected void onDestroy() {
        Q1().a();
        super.onDestroy();
    }

    @Override // rb.b
    public void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        zc.a aVarQ1 = Q1();
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.g;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        aVarQ1.c(this, lifecycle, activityBinderPhoneNumberBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        zc.a aVarQ2 = Q1();
        String countryCode = Y1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.g;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        aVarQ2.d(this, countryCode, kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding2.phoneEdt.getText())).toString());
    }

    protected void onResume() {
        super.onResume();
        h2();
    }

    @Override // zc.b
    public void r(String str, String str2, PhoneAuthCredential phoneAuthCredential, String str3, String str4) {
        kotlin.jvm.internal.r.h(str, "areaCode");
        kotlin.jvm.internal.r.h(str2, "phoneNumber");
        kotlin.jvm.internal.r.h(phoneAuthCredential, "credential");
        kotlin.jvm.internal.r.h(str3, "authUid");
        kotlin.jvm.internal.r.h(str4, "token");
        getMvpPresenter().r(str2, phoneAuthCredential.getSmsCode(), str, str3, str4);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_ResetBindPhoneActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}