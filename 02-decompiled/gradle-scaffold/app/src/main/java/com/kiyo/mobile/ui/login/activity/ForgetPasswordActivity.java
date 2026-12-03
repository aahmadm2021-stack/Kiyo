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
import com.kiyo.mobile.presenter.login.a;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.wrapper.a;
import com.tongdaxing.erban.databinding.ActivityForgetPswBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.g;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/login/activity/Hilt_ForgetPasswordActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/ui/wrapper/b;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class ForgetPasswordActivity extends com.kiyo.mobile.ui.login.activity.Hilt_ForgetPasswordActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView, com.kiyo.mobile.ui.wrapper.b {
    public static final com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity$a g;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo d;
    public com.kiyo.mobile.ui.wrapper.a e;
    private com.tongdaxing.erban.databinding.ActivityForgetPswBinding f;

    static {
        ForgetPasswordActivity$a v0 = new ForgetPasswordActivity$a(0);
        ForgetPasswordActivity.g = v0;
    }

    public ForgetPasswordActivity() {
        super();
    }

    private final void C1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.etPassword.getText();
        String v3 = String.valueOf(v3);
        CharSequence v3 = k.I0(v3);
        String v3 = v3.toString();
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v4 = 0.etPasswordAgain.getText();
        String v4 = String.valueOf(v4);
        CharSequence v4 = k.I0(v4);
        String v4 = v4.toString();
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.f.codeEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        boolean v2 = StringUtils.isNotEmpty(v1);
        if (v2 != 0) {
            String v2 = this.H1(v0, v3, v4);
            int v3 = v2.length();
            if (v3 == 0) {
            } else {
            }
            if (0 != 0) {
                a v2 = this.E1();
                CountryInfo v3 = this.F1();
                String v3 = v3.getCountryCode();
                t.e(v3, "getCountryCode(...)");
                v2.e(v3, v0, v1);
            } else {
                this.toast(v2);
                String v0 = this.getString(R.string.register_code_empty);
                this.toast(v0);
            }
        }
    }

    private final String H1(String p0, String p1, String p2) {
        boolean v0 = StringUtils.isEmpty(p1);
        if (v0 == 0) {
            int v0 = p1.length();
            if (v0 < 6) {
            } else {
                boolean p1 = t.a(p1, p2);
                if (p1 == 0) {
                    String p0 = this.getString(R.string.two_passwords_are_different);
                    t.e(p0, "getString(...)");
                    return p0;
                }
                boolean p0 = StringUtils.isEmpty(p0);
                if (p0 != 0) {
                    String p0 = this.getString(R.string.register_fill_phone);
                    t.e(p0, "getString(...)");
                    return p0;
                }
                return "";
            }
        }
        String p0 = this.getString(R.string.register_check_password);
        t.e(p0, "getString(...)");
        return p0;
    }

    private final void I1(String p0, String p1, String p2) {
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

    private final void L1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        t.c(0.codeEdt);
        g.d(0.codeEdt, 0, 1, 0);
        ForgetPasswordActivity$c v5 = new ForgetPasswordActivity$c(this);
        0.codeEdt.addTextChangedListener(v5);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.c(0.phoneEdt);
        g.b(0.phoneEdt, 0, 1, 0);
        ForgetPasswordActivity$d v3 = new ForgetPasswordActivity$d(this);
        0.phoneEdt.addTextChangedListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.e(0.etPassword, "etPassword");
        ForgetPasswordActivity$b v3 = new ForgetPasswordActivity$b(this);
        0.etPassword.addTextChangedListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        d v3 = new d(this);
        0.codeGetTv.setOnClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        e v3 = new e(this);
        0.tvPhoneCountyCode.setOnClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        f v3 = new f(this);
        0.ivNationalFlag.setOnClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        }
        g v3 = new g(this);
        0.btnModify.setOnClickListener(v3);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        this.back(this.f.toolbar);
    }

    private static final void M1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    private static final void N1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C1();
    }

    private static final void O1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.f == 0) {
            t.x("_binding");
        }
        Editable p1 = 0.phoneEdt.getText();
        String p1 = String.valueOf(p1);
        CharSequence p1 = k.I0(p1);
        String p1 = p1.toString();
        int v1 = p1.length();
        if (v1 > 0) {
        } else {
        }
        if (0 != 0) {
        } else {
        }
        if (0 != 0) {
            a v0 = p0.E1();
            SmsFilterInfo v0 = v0.f();
            if (v0 == 0) {
                i v0 = p0.getDialogManager();
                v0.y();
                AbstractMvpPresenter v0 = p0.getMvpPresenter();
                CountryInfo v1 = p0.F1();
                String v1 = v1.getCountryShort();
                CountryInfo v2 = p0.F1();
                String v2 = v2.getCountryCode();
                ((LoginPresenter) v0).filterSms(v1, v2, 0, 2);
            } else {
                p0.onFilterSmsSuccess(((LoginPresenter) v0));
            }
        }
        if (v.a == 0) {
            String p1 = p0.getString(R.string.input_correct_phone);
            p0.toast(p1);
        }
    }

    private static final void P1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        SelectCountryActivity.j.a(p0);
    }

    public static void q1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        ForgetPasswordActivity.O1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        ForgetPasswordActivity.N1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        ForgetPasswordActivity.M1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0, android.view.View p1) {
        ForgetPasswordActivity.P1(p0, p1);
    }

    public static final void u1(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
        p0.w1();
    }

    private final void w1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v3 = 0.phoneEdt.getText();
        if (v3 != 0) {
            int v3 = v3.length();
            if (v3 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (this.f == 0) {
                    t.x("_binding");
                }
                Editable v3 = 0.codeEdt.getText();
                if (v3 != 0) {
                    int v3 = v3.length();
                    if (v3 == 0) {
                    } else {
                    } else {
                    }
                    if (1 == 0) {
                        if (this.f == 0) {
                            t.x("_binding");
                        }
                        Editable v3 = 0.etPassword.getText();
                        if (v3 != 0) {
                            int v3 = v3.length();
                            if (v3 == 0) {
                            } else {
                            } else {
                            }
                            if (1 == 0) {
                                if (this.f == 0) {
                                t.x("_binding");
                                } else {
                                }
                                Editable v1 = this.f.etPasswordAgain.getText();
                                if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                } else {
                                } else {
                                }
                                if (1 == 0) {
                                }
                                0.btnModify.setEnabled(1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final com.kiyo.mobile.ui.wrapper.a E1() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("authCodeWrapperFactory");
        return 0;
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo F1() {
        if (this.d != 0) {
            return this.d;
        }
        t.x("countryInfo");
        return 0;
    }

    public final void K1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.d = p0;
    }

    public void O(String p0, String p1, com.google.firebase.auth.PhoneAuthCredential p2, String p3, String p4) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        t.f(p2, "credential");
        t.f(p3, "authUid");
        t.f(p4, "token");
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.etPassword.getText();
        if (v0 != 0) {
            CharSequence v1 = k.I0(v0);
        }
        if (v1 != 0) {
            int v0 = v1.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.toast(R.string.register_check_password);
                this.dismissDialog();
                return;
            }
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            String v4 = p2.getSmsCode();
            String v5 = v1.toString();
            ((LoginPresenter) v0).requestResetPwdByFirebaseAuth(p1, v4, v5, R.string.register_check_password, p3, p4);
        }
    }

    public void T(String p0, String p1, String p2) {
        t.f(p0, "phone");
        t.f(p1, "smsCode");
        t.f(p2, "countryCode");
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.etPassword.getText();
        if (v0 != 0) {
            CharSequence v1 = k.I0(v0);
        }
        if (v1 != 0) {
            int v0 = v1.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.toast(R.string.register_check_password);
                this.dismissDialog();
                return;
            }
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            String v1 = v1.toString();
            ((LoginPresenter) v0).requestResetPwdByNetEaseAuth(R.string.register_check_password, p1, v1, p2);
        }
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10001) {
            if (p1 == -1) {
                if (p2 != 0) {
                    Parcelable v0 = p2.getParcelableExtra("selectedCountry");
                    if (((CountryInfo) v0) != 0) {
                        this.K1(((CountryInfo) v0));
                        DemoCache.saveSelectCountryInfo(((CountryInfo) v0));
                        String v1 = ((CountryInfo) v0).getCountryNameStr(this);
                        String v2 = ((CountryInfo) v0).getCountryIcon();
                        String v0 = ((CountryInfo) v0).getCountryCode();
                        this.I1(v1, v2, v0);
                    }
                }
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityForgetPswBinding p0 = ActivityForgetPswBinding.inflate(p0);
        t.c(p0);
        this.f = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.L1();
    }

    protected void onDestroy() {
        a v0 = this.E1();
        v0.a();
        this.onDestroy();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        a v0 = this.E1();
        Lifecycle v2 = this.getLifecycle();
        t.e(v2, "<get-lifecycle>(...)");
        if (this.f == 0) {
            t.x("_binding");
        }
        i v4 = this.getDialogManager();
        v0.c(this, v2, 0.codeGetTv, v4, p0);
        a p0 = this.E1();
        CountryInfo v0 = this.F1();
        String v0 = v0.getCountryCode();
        t.e(v0, "getCountryCode(...)");
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        Editable v1 = this.f.phoneEdt.getText();
        String v1 = String.valueOf(v1);
        CharSequence v1 = k.I0(v1);
        String v1 = v1.toString();
        p0.d(this, v0, v1);
    }

    public void onGetCountryListResult(java.util.List p0) {
        b.b(this, p0);
    }

    public void onInitCheckUserInfoFail(String p0) {
        a.a(this, p0);
    }

    public void onInitCheckUserInfoSuccess(boolean p0) {
        a.b(this, p0);
    }

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.F1();
        String v0 = v0.getCountryNameStr(this);
        CountryInfo v1 = this.F1();
        String v1 = v1.getCountryIcon();
        CountryInfo v2 = this.F1();
        String v2 = v2.getCountryCode();
        this.I1(v0, v1, v2);
        this.showKeyboard(0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: ForgetPasswordActivity$a ===
    // Source file: SourceFile
    public final class ForgetPasswordActivity$a {
        private ForgetPasswordActivity$a() {
            super();
        }

        public ForgetPasswordActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: ForgetPasswordActivity$b ===
    // Source file: SourceFile
    public final class ForgetPasswordActivity$b implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity a;

        public ForgetPasswordActivity$b(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ForgetPasswordActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ForgetPasswordActivity$c ===
    // Source file: SourceFile
    public final class ForgetPasswordActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity a;

        public ForgetPasswordActivity$c(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ForgetPasswordActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ForgetPasswordActivity$d ===
    // Source file: SourceFile
    public final class ForgetPasswordActivity$d implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity a;

        public ForgetPasswordActivity$d(com.kiyo.mobile.ui.login.activity.ForgetPasswordActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ForgetPasswordActivity.u1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
