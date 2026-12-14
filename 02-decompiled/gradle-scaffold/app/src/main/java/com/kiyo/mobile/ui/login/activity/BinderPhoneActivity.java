package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.Lifecycle;
import com.google.firebase.auth.PhoneAuthCredential;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityBinderPhoneNumberBinding;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.List;

@lf.b(MinePresenter.class)
public final class BinderPhoneActivity extends Hilt_BinderPhoneActivity<rb.b, MinePresenter> implements rb.b, zc.b {
    public static final a l = new a(null);
    public CountryInfo e;
    public zc.a f;
    private boolean g;
    private int h;
    private boolean i;
    private ActivityBinderPhoneNumberBinding j;
    private final InputFilter k = new b();

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            aVar.a(context, i);
        }

        public final void a(Context context, int i) {
            kotlin.jvm.internal.r.h(context, "context");
            Intent intent = new Intent(context, BinderPhoneActivity.class);
            intent.putExtra("hasBand", i);
            context.startActivity(intent);
        }

        public final void c(Activity activity, int i, int i2) {
            kotlin.jvm.internal.r.h(activity, "context");
            Intent intent = new Intent(activity, BinderPhoneActivity.class);
            intent.putExtra("hasBand", i);
            activity.startActivityForResult(intent, i2);
        }

        private a() {
        }
    }

    public static final class b implements InputFilter {
        b() {
        }

        public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            if (kotlin.jvm.internal.r.c(charSequence, " ")) {
                return "";
            }
            return null;
        }
    }

    public static final class c implements TextWatcher {
        public c() {
        }

        public void afterTextChanged(Editable editable) {
            BinderPhoneActivity.this.C1();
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
            BinderPhoneActivity.this.C1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public final void C1() {
        boolean z;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        AppCompatButton appCompatButton = activityBinderPhoneNumberBinding.btnBinderRequest;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding3 = null;
        }
        if (StringUtils.isNotEmpty(kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding3.phoneEdt.getText())).toString())) {
            ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.j;
            if (activityBinderPhoneNumberBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding4;
            }
            if (StringUtils.isNotEmpty(kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding2.codeEdt.getText())).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        appCompatButton.setEnabled(z);
    }

    private final void H1(String str) {
        SmsFilterInfo smsFilterInfoF = O1().f();
        if (smsFilterInfoF != null) {
            onFilterSmsSuccess(smsFilterInfoF);
        } else {
            getDialogManager().D();
            getMvpPresenter().filterSms(Q1().getCountryShort(), Q1().getCountryCode(), str, 3);
        }
    }

    private final void J1() {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        String string = kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding.phoneEdt.getText())).toString();
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        String string2 = kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding2.codeEdt.getText())).toString();
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
            toast(getString(R.string.message_not_empty));
            return;
        }
        LogUtil.d("BinderPhoneActivity", "doVerifyInputValid -- phone : " + string + " ; smsCode : " + string2);
        zc.a aVarO1 = O1();
        String countryCode = Q1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        aVarO1.e(countryCode, string, string2);
    }

    private final void Y1() {
        dismissDialog();
        this.g = false;
        l2(false);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        activityBinderPhoneNumberBinding.codeEdt.setText("");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding2.phoneEdt;
        appCompatEditText.setText("");
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        O1().b();
    }

    private final void b2(String str, String str2, String str3) {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        activityBinderPhoneNumberBinding.tvPhoneCountyCode.setText("+" + str3);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityBinderPhoneNumberBinding2.ivNationalFlag, str2);
    }

    private final void c2() {
        l2(this.g);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = null;
        try {
            UserInfo currentUserInfo = getMvpPresenter().getCurrentUserInfo();
            if (currentUserInfo != null) {
                String phone = currentUserInfo.getPhone();
                String phone2 = currentUserInfo.getPhone();
                kotlin.jvm.internal.r.g(phone2, "getPhone(...)");
                if (kotlin.text.q.W(phone2, "-", false, 2, (Object) null)) {
                    String phone3 = currentUserInfo.getPhone();
                    kotlin.jvm.internal.r.g(phone3, "getPhone(...)");
                    List listO0 = kotlin.text.q.O0(phone3, new String[]{"-"}, false, 0, 6, (Object) null);
                    String str = (String) listO0.get(0);
                    phone = (String) listO0.get(1);
                    getMvpPresenter().H(str);
                }
                ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = this.j;
                if (activityBinderPhoneNumberBinding2 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityBinderPhoneNumberBinding2 = null;
                }
                activityBinderPhoneNumberBinding2.phoneEdt.setText(phone);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding3 = null;
        }
        AppCompatEditText appCompatEditText = activityBinderPhoneNumberBinding3.phoneEdt;
        appCompatEditText.setFilters(new InputFilter[]{this.k});
        appCompatEditText.setFocusable(!this.g);
        appCompatEditText.setFocusableInTouchMode(!this.g);
        kotlin.jvm.internal.r.e(appCompatEditText);
        com.tongdaxing.erban.libcommon.ext.g.b(appCompatEditText, 0, 1, (Object) null);
        appCompatEditText.addTextChangedListener(new c());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding4 = this.j;
        if (activityBinderPhoneNumberBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding4 = null;
        }
        AppCompatEditText appCompatEditText2 = activityBinderPhoneNumberBinding4.codeEdt;
        kotlin.jvm.internal.r.e(appCompatEditText2);
        com.tongdaxing.erban.libcommon.ext.g.d(appCompatEditText2, 0, 1, (Object) null);
        appCompatEditText2.addTextChangedListener(new d());
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding5 = this.j;
        if (activityBinderPhoneNumberBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding5 = null;
        }
        activityBinderPhoneNumberBinding5.codeGetTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.h
            public final void onClick(View view) {
                BinderPhoneActivity.h2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding6 = this.j;
        if (activityBinderPhoneNumberBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding6 = null;
        }
        activityBinderPhoneNumberBinding6.btnBinderRequest.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.i
            public final void onClick(View view) {
                BinderPhoneActivity.k2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding7 = this.j;
        if (activityBinderPhoneNumberBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding7 = null;
        }
        activityBinderPhoneNumberBinding7.ivNationalFlag.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.j
            public final void onClick(View view) {
                BinderPhoneActivity.d2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding8 = this.j;
        if (activityBinderPhoneNumberBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding8 = null;
        }
        activityBinderPhoneNumberBinding8.tvPhoneCountyCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.k
            public final void onClick(View view) {
                BinderPhoneActivity.e2(this.a, view);
            }
        });
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding9 = this.j;
        if (activityBinderPhoneNumberBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding = activityBinderPhoneNumberBinding9;
        }
        back(activityBinderPhoneNumberBinding.toolbar);
    }

    public static final void d2(BinderPhoneActivity binderPhoneActivity, View view) {
        if (binderPhoneActivity.g) {
            return;
        }
        SelectCountryActivity.j.a(binderPhoneActivity);
    }

    public static final void e2(BinderPhoneActivity binderPhoneActivity, View view) {
        if (binderPhoneActivity.g) {
            return;
        }
        SelectCountryActivity.j.a(binderPhoneActivity);
    }

    public static final void h2(BinderPhoneActivity binderPhoneActivity, View view) {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = binderPhoneActivity.j;
        String str = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        String string = kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding.phoneEdt.getText())).toString();
        if (string.length() > 0 && TextUtils.isDigitsOnly(string)) {
            str = string;
        }
        if (str != null) {
            binderPhoneActivity.H1(str);
        } else {
            binderPhoneActivity.toast(binderPhoneActivity.getString(R.string.input_correct_phone));
        }
    }

    public static final void k2(BinderPhoneActivity binderPhoneActivity, View view) {
        binderPhoneActivity.J1();
    }

    private final void l2(boolean z) {
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        activityBinderPhoneNumberBinding.toolbar.setTitle(getString(z ? R.string.change_bind_phone : R.string.bind_phone));
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        activityBinderPhoneNumberBinding2.btnBinderRequest.setText(getString(z ? R.string.ensure_change : R.string.ensure_bind));
    }

    @Override // rb.b
    public void D3(CountryInfo countryInfo) {
        if (countryInfo != null) {
            n2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            b2(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
    }

    public final zc.a O1() {
        zc.a aVar = this.f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.r.z("authCodeWrapperFactory");
        return null;
    }

    public final CountryInfo Q1() {
        CountryInfo countryInfo = this.e;
        if (countryInfo != null) {
            return countryInfo;
        }
        kotlin.jvm.internal.r.z("_countryInfo");
        return null;
    }

    @Override // rb.b
    public void a2(String str) {
        kotlin.jvm.internal.r.h(str, "phone");
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            cacheLoginUserInfo.setPhone(str);
        }
        setResult(-1);
        finish();
    }

    @Override // rb.b
    public void d0() {
        if (this.h == 1 && this.g) {
            Y1();
        }
    }

    @Override // zc.b
    public void i0(String str, String str2, String str3) {
        kotlin.jvm.internal.r.h(str, "phone");
        kotlin.jvm.internal.r.h(str2, "smsCode");
        kotlin.jvm.internal.r.h(str3, "countryCode");
        if (this.h == 1 && this.g) {
            getMvpPresenter().D(str3, str, str2);
        } else {
            getMvpPresenter().s(str, str2, str3);
        }
    }

    public final void n2(CountryInfo countryInfo) {
        kotlin.jvm.internal.r.h(countryInfo, "<set-?>");
        this.e = countryInfo;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        CountryInfo countryInfo;
        if (i == 10001 && i2 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            n2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            b2(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_BinderPhoneActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBindingInflate = ActivityBinderPhoneNumberBinding.inflate(getLayoutInflater());
        this.j = activityBinderPhoneNumberBindingInflate;
        setContentView(activityBinderPhoneNumberBindingInflate.getRoot());
        this.h = getIntent().getIntExtra("hasBand", 0);
        this.i = getIntent().getBooleanExtra("isSetPassword", false);
        if (this.h == 1) {
            this.g = true;
        }
        c2();
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_BinderPhoneActivity
    protected void onDestroy() {
        O1().a();
        super.onDestroy();
    }

    @Override // rb.b
    public void onFilterSmsSuccess(SmsFilterInfo smsFilterInfo) {
        zc.a aVarO1 = O1();
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding = this.j;
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding2 = null;
        if (activityBinderPhoneNumberBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityBinderPhoneNumberBinding = null;
        }
        aVarO1.c(this, lifecycle, activityBinderPhoneNumberBinding.codeGetTv, getDialogManager(), smsFilterInfo);
        zc.a aVarO2 = O1();
        String countryCode = Q1().getCountryCode();
        kotlin.jvm.internal.r.g(countryCode, "getCountryCode(...)");
        ActivityBinderPhoneNumberBinding activityBinderPhoneNumberBinding3 = this.j;
        if (activityBinderPhoneNumberBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityBinderPhoneNumberBinding2 = activityBinderPhoneNumberBinding3;
        }
        aVarO2.d(this, countryCode, kotlin.text.q.c1(String.valueOf(activityBinderPhoneNumberBinding2.phoneEdt.getText())).toString());
    }

    protected void onResume() {
        super.onResume();
        b2(Q1().getCountryNameStr(this), Q1().getCountryIcon(), Q1().getCountryCode());
        showKeyboard(false);
    }

    @Override // zc.b
    public void r(String str, String str2, PhoneAuthCredential phoneAuthCredential, String str3, String str4) {
        kotlin.jvm.internal.r.h(str, "areaCode");
        kotlin.jvm.internal.r.h(str2, "phoneNumber");
        kotlin.jvm.internal.r.h(phoneAuthCredential, "credential");
        kotlin.jvm.internal.r.h(str3, "authUid");
        kotlin.jvm.internal.r.h(str4, "token");
        if (this.h == 1 && this.g) {
            Y1();
        } else {
            getMvpPresenter().r(str2, phoneAuthCredential.getSmsCode(), str, str3, str4);
        }
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_BinderPhoneActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}