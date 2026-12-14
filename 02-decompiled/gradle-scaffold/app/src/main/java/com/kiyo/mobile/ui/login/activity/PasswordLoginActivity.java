package com.kiyo.mobile.ui.login.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.utils.h;
import com.tongdaxing.erban.databinding.ActivityPwdLoginBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.text.q;

@lf.b(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: VerificationLoginAuthActivity, BaseCertMvpActivity
 */
public final class PasswordLoginActivity extends Hilt_PasswordLoginActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView {

    public static final a f٤٧٥٠h = new a(null);

    public CountryInfo f٤٧٥١f;
    private ActivityPwdLoginBinding g;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, PasswordLoginActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;

        final /* synthetic */ long f٤٧٥٢b;

        final /* synthetic */ PasswordLoginActivity f٤٧٥٣c;

        public b(View view, long j, PasswordLoginActivity passwordLoginActivity) {
            this.a = view;
            this.f٤٧٥٢b = j;
            this.f٤٧٥٣c = passwordLoginActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            h.a(this.f٤٧٥٣c);
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.f٤٧٥٢b);
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;

        final /* synthetic */ long f٤٧٥٤b;

        final /* synthetic */ PasswordLoginActivity f٤٧٥٥c;

        public c(View view, long j, PasswordLoginActivity passwordLoginActivity) {
            this.a = view;
            this.f٤٧٥٤b = j;
            this.f٤٧٥٥c = passwordLoginActivity;
        }

        public final void onClick(View view) {
            String customServiceAr;
            String customServiceEn;
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            ClientConfigure clientConfigure = DemoCache.readClientConfigure();
            StringBuilder sb = new StringBuilder(this.f٤٧٥٥c.getString(R.string.contact_us_tip));
            sb.append("\n");
            if (clientConfigure == null || (customServiceAr = clientConfigure.getCustomServiceAr()) == null || customServiceAr.length() <= 0) {
                customServiceAr = null;
            }
            sb.append(this.f٤٧٥٥c.getString(R.string.contact_us_content_ar));
            sb.append(customServiceAr);
            sb.append("\n");
            if (clientConfigure == null || (customServiceEn = clientConfigure.getCustomServiceEn()) == null || customServiceEn.length() <= 0) {
                customServiceEn = null;
            }
            sb.append(this.f٤٧٥٥c.getString(R.string.contact_us_content_en));
            sb.append(customServiceEn);
            this.f٤٧٥٥c.getDialogManager().u(this.f٤٧٥٥c.getString(R.string.tip_tips), sb.toString(), true, (vf.g.d) null);
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.f٤٧٥٤b);
        }
    }

    public static final class d implements View.OnClickListener {
        final /* synthetic */ View a;

        final /* synthetic */ long f٤٧٥٦b;

        final /* synthetic */ PasswordLoginActivity f٤٧٥٧c;

        public d(View view, long j, PasswordLoginActivity passwordLoginActivity) {
            this.a = view;
            this.f٤٧٥٦b = j;
            this.f٤٧٥٧c = passwordLoginActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            SelectCountryActivity.j.a(this.f٤٧٥٧c);
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.f٤٧٥٦b);
        }
    }

    public static final class e implements View.OnClickListener {
        final /* synthetic */ View a;

        final /* synthetic */ long f٤٧٥٨b;

        final /* synthetic */ PasswordLoginActivity f٤٧٥٩c;

        public e(View view, long j, PasswordLoginActivity passwordLoginActivity) {
            this.a = view;
            this.f٤٧٥٨b = j;
            this.f٤٧٥٩c = passwordLoginActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            SelectCountryActivity.j.a(this.f٤٧٥٩c);
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.f٤٧٥٨b);
        }
    }

    public static final class f implements TextWatcher {
        public f() {
        }

        public void afterTextChanged(Editable editable) {
            PasswordLoginActivity.this.O1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }

        public void onTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }
    }

    public static final class g implements TextWatcher {
        public g() {
        }

        public void afterTextChanged(Editable editable) {
            PasswordLoginActivity.this.O1();
        }

        public void beforeTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }

        public void onTextChanged(CharSequence charSequence, int i2, int i4, int i5) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public final void O1() {
        boolean z2;
        ActivityPwdLoginBinding activityPwdLoginBinding = this.g;
        ActivityPwdLoginBinding activityPwdLoginBinding2 = null;
        if (activityPwdLoginBinding == null) {
            r.z("_binding");
            activityPwdLoginBinding = null;
        }
        AppCompatTextView appCompatTextView = activityPwdLoginBinding.nextBtn;
        ActivityPwdLoginBinding activityPwdLoginBinding3 = this.g;
        if (activityPwdLoginBinding3 == null) {
            r.z("_binding");
            activityPwdLoginBinding3 = null;
        }
        if (StringUtils.isNotEmpty(q.c1(String.valueOf(activityPwdLoginBinding3.phoneEdt.m٥getText())).toString())) {
            ActivityPwdLoginBinding activityPwdLoginBinding4 = this.g;
            if (activityPwdLoginBinding4 == null) {
                r.z("_binding");
            } else {
                activityPwdLoginBinding2 = activityPwdLoginBinding4;
            }
            if (StringUtils.isNotEmpty(q.c1(String.valueOf(activityPwdLoginBinding2.pwdEdt.m٥getText())).toString())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        appCompatTextView.setEnabled(z2);
    }

    public static final void Y1(PasswordLoginActivity passwordLoginActivity, View view) {
        ActivityPwdLoginBinding activityPwdLoginBinding = passwordLoginActivity.g;
        ActivityPwdLoginBinding activityPwdLoginBinding2 = null;
        if (activityPwdLoginBinding == null) {
            r.z("_binding");
            activityPwdLoginBinding = null;
        }
        String string = q.c1(String.valueOf(activityPwdLoginBinding.phoneEdt.m٥getText())).toString();
        ActivityPwdLoginBinding activityPwdLoginBinding3 = passwordLoginActivity.g;
        if (activityPwdLoginBinding3 == null) {
            r.z("_binding");
        } else {
            activityPwdLoginBinding2 = activityPwdLoginBinding3;
        }
        String string2 = q.c1(String.valueOf(activityPwdLoginBinding2.pwdEdt.m٥getText())).toString();
        if (string.length() > 12) {
            passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.account_number_must_than_12_byte));
        } else {
            if (string2.length() < 6) {
                passwordLoginActivity.toast(passwordLoginActivity.getString(R.string.pwd_number_must_than_6_byte));
                return;
            }
            passwordLoginActivity.getDialogManager().E(passwordLoginActivity.getString(R.string.logging_in));
            DemoCache.saveLoginPhone(string);
            CoreManager.getCore(IAuthCore.class).login(string, string2, passwordLoginActivity.Q1().getCountryCode(), passwordLoginActivity.j1());
        }
    }

    public static final void b2(PasswordLoginActivity passwordLoginActivity, View view) {
        VerificationLoginAuthActivity.i.a(passwordLoginActivity);
    }

    public static final void c2(PasswordLoginActivity passwordLoginActivity) {
        VerificationLoginAuthActivity.i.a(passwordLoginActivity);
    }

    private final void d2(String str, String str2, String str3) {
        ActivityPwdLoginBinding activityPwdLoginBinding = this.g;
        ActivityPwdLoginBinding activityPwdLoginBinding2 = null;
        if (activityPwdLoginBinding == null) {
            r.z("_binding");
            activityPwdLoginBinding = null;
        }
        activityPwdLoginBinding.tvPhoneCountyCode.setText("+" + str3);
        ActivityPwdLoginBinding activityPwdLoginBinding3 = this.g;
        if (activityPwdLoginBinding3 == null) {
            r.z("_binding");
        } else {
            activityPwdLoginBinding2 = activityPwdLoginBinding3;
        }
        com.tongdaxing.erban.libcommon.ext.f.f(activityPwdLoginBinding2.ivNationalFlag, str2);
    }

    private final void initiate() {
        ActivityPwdLoginBinding activityPwdLoginBinding = this.g;
        ActivityPwdLoginBinding activityPwdLoginBinding2 = null;
        if (activityPwdLoginBinding == null) {
            r.z("_binding");
            activityPwdLoginBinding = null;
        }
        back(activityPwdLoginBinding.toolbar);
        ActivityPwdLoginBinding activityPwdLoginBinding3 = this.g;
        if (activityPwdLoginBinding3 == null) {
            r.z("_binding");
            activityPwdLoginBinding3 = null;
        }
        activityPwdLoginBinding3.tvRegister.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.e0
            public final void onClick(View view) {
                PasswordLoginActivity.b2(this.a, view);
            }
        });
        ActivityPwdLoginBinding activityPwdLoginBinding4 = this.g;
        if (activityPwdLoginBinding4 == null) {
            r.z("_binding");
            activityPwdLoginBinding4 = null;
        }
        activityPwdLoginBinding4.toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: com.kiyo.mobile.ui.login.activity.f0
            @Override // com.juxiao.androidx.widget.AppToolBar.d
            public final void a() {
                PasswordLoginActivity.c2(this.a);
            }
        });
        ActivityPwdLoginBinding activityPwdLoginBinding5 = this.g;
        if (activityPwdLoginBinding5 == null) {
            r.z("_binding");
            activityPwdLoginBinding5 = null;
        }
        activityPwdLoginBinding5.phoneEdt.setText(DemoCache.readLoginPhone());
        ActivityPwdLoginBinding activityPwdLoginBinding6 = this.g;
        if (activityPwdLoginBinding6 == null) {
            r.z("_binding");
            activityPwdLoginBinding6 = null;
        }
        AppCompatEditText appCompatEditText = activityPwdLoginBinding6.phoneEdt;
        r.g(appCompatEditText, "phoneEdt");
        appCompatEditText.addTextChangedListener(new f());
        ActivityPwdLoginBinding activityPwdLoginBinding7 = this.g;
        if (activityPwdLoginBinding7 == null) {
            r.z("_binding");
            activityPwdLoginBinding7 = null;
        }
        AppCompatEditText appCompatEditText2 = activityPwdLoginBinding7.pwdEdt;
        r.g(appCompatEditText2, "pwdEdt");
        appCompatEditText2.addTextChangedListener(new g());
        ActivityPwdLoginBinding activityPwdLoginBinding8 = this.g;
        if (activityPwdLoginBinding8 == null) {
            r.z("_binding");
            activityPwdLoginBinding8 = null;
        }
        AppCompatTextView appCompatTextView = activityPwdLoginBinding8.forgetPwdTv;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new b(appCompatTextView, 500L, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding9 = this.g;
        if (activityPwdLoginBinding9 == null) {
            r.z("_binding");
            activityPwdLoginBinding9 = null;
        }
        AppCompatTextView appCompatTextView2 = activityPwdLoginBinding9.contactUsTv;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new c(appCompatTextView2, 500L, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding10 = this.g;
        if (activityPwdLoginBinding10 == null) {
            r.z("_binding");
            activityPwdLoginBinding10 = null;
        }
        AppCompatTextView appCompatTextView3 = activityPwdLoginBinding10.tvPhoneCountyCode;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setOnClickListener(new d(appCompatTextView3, 500L, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding11 = this.g;
        if (activityPwdLoginBinding11 == null) {
            r.z("_binding");
            activityPwdLoginBinding11 = null;
        }
        RecycledImageView recycledImageView = activityPwdLoginBinding11.ivNationalFlag;
        if (recycledImageView != null) {
            recycledImageView.setOnClickListener(new e(recycledImageView, 500L, this));
        }
        ActivityPwdLoginBinding activityPwdLoginBinding12 = this.g;
        if (activityPwdLoginBinding12 == null) {
            r.z("_binding");
        } else {
            activityPwdLoginBinding2 = activityPwdLoginBinding12;
        }
        activityPwdLoginBinding2.nextBtn.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.g0
            public final void onClick(View view) {
                PasswordLoginActivity.Y1(this.a, view);
            }
        });
    }

    public final CountryInfo Q1() {
        CountryInfo countryInfo = this.f٤٧٥١f;
        if (countryInfo != null) {
            return countryInfo;
        }
        r.z("countryInfo");
        return null;
    }

    public final void e2(CountryInfo countryInfo) {
        r.h(countryInfo, "<set-?>");
        this.f٤٧٥١f = countryInfo;
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity
    protected int j1() {
        return 3;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onActivityResult(int i2, int i4, Intent intent) {
        CountryInfo countryInfo;
        if (i2 == 10001 && i4 == -1 && intent != null && (countryInfo = (CountryInfo) intent.getParcelableExtra("selectedCountry")) != null) {
            e2(countryInfo);
            DemoCache.saveSelectCountryInfo(countryInfo);
            d2(countryInfo.getCountryNameStr(this), countryInfo.getCountryIcon(), countryInfo.getCountryCode());
        }
        super.onActivityResult(i2, i4, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kiyo.mobile.ui.login.activity.Hilt_PasswordLoginActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityPwdLoginBinding activityPwdLoginBindingInflate = ActivityPwdLoginBinding.inflate(getLayoutInflater());
        this.g = activityPwdLoginBindingInflate;
        setContentView(activityPwdLoginBindingInflate.getRoot());
        initiate();
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onResume() {
        super.onResume();
        d2(Q1().getCountryNameStr(this), Q1().getCountryIcon(), Q1().getCountryCode());
        showKeyboard(false);
    }

    @Override // com.kiyo.mobile.ui.login.activity.Hilt_PasswordLoginActivity, com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super.showLoading(view);
    }
}