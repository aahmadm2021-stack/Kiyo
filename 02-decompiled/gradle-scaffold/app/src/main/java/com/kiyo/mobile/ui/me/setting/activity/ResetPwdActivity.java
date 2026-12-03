package com.kiyo.mobile.ui.me.setting.activity;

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
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.wrapper.a;
import com.tongdaxing.erban.databinding.ActivityResetPwdBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.g;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.SmsFilterInfo;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/setting/activity/Hilt_ResetPwdActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;Lcom/kiyo/mobile/ui/wrapper/b;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class ResetPwdActivity extends com.kiyo.mobile.ui.me.setting.activity.Hilt_ResetPwdActivity implements q7.c, com.kiyo.mobile.ui.wrapper.b {
    public static final com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity$a i;
    public com.tongdaxing.xchat_core.bean.home.CountryInfo d;
    public com.kiyo.mobile.ui.wrapper.a e;
    private com.tongdaxing.erban.databinding.ActivityResetPwdBinding f;
    private final kotlin.f g;
    private final kotlin.f h;

    static {
        ResetPwdActivity$a v0 = new ResetPwdActivity$a(0);
        ResetPwdActivity.i = v0;
    }

    public ResetPwdActivity() {
        super();
        ResetPwdActivity$isSetPwd$2 v0 = new ResetPwdActivity$isSetPwd$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.g = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, ResetPwdActivity$_userInfo$2.INSTANCE);
        this.h = v0;
    }

    private final com.tongdaxing.xchat_core.bean.user.UserInfo F1() {
        Object v0 = this.h.getValue();
        return ((UserInfo) v0);
    }

    private final boolean H1() {
        Object v0 = this.g.getValue();
        boolean v0 = ((Boolean) v0).booleanValue();
        return v0;
    }

    private static final void I1(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.w1();
    }

    private static final void K1(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.u1();
    }

    private final void L1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        if (this.f == 0) {
            t.x("_binding");
        }
        String v3 = p0.getCountryCode();
        StringBuilder v4 = new StringBuilder();
        v4.append("+");
        v4.append(v3);
        String v3 = v4.toString();
        0.tvPhoneCountyCode.setText(v3);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        String p0 = p0.getCountryIcon();
        f.e(this.f.ivNationalFlag, p0);
    }

    public static void q1(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0, android.view.View p1) {
        ResetPwdActivity.I1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0, android.view.View p1) {
        ResetPwdActivity.K1(p0, p1);
    }

    public static final void s1(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
        p0.t1();
    }

    private final void t1() {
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
                        Editable v3 = 0.inputNewPwdEdt.getText();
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
                                Editable v1 = this.f.inputPwdEnsureEdt.getText();
                                if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                } else {
                                } else {
                                }
                                if (1 == 0) {
                                }
                                0.commitBtn.setEnabled(1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void u1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
        if (v0 != 0) {
            CharSequence v0 = k.I0(v0);
        } else {
        }
        if (0 != 0) {
            int v5 = 0.length();
            if (v5 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.toast(R.string.phone_is_not_empty);
                return;
            }
            if (this.f == 0) {
                t.x("_binding");
            }
            Editable v5 = 0.codeEdt.getText();
            if (v5 != 0) {
                CharSequence v5 = k.I0(v5);
            } else {
            }
            if (0 != 0) {
                int v6 = 0.length();
                if (v6 == 0) {
                } else {
                } else {
                }
                if (1 != 0) {
                    this.toast(R.string.input_verify_code);
                    return;
                }
                if (this.f == 0) {
                    t.x("_binding");
                }
                Editable v6 = 0.inputNewPwdEdt.getText();
                if (v6 != 0) {
                    CharSequence v6 = k.I0(v6);
                } else {
                }
                if (this.f == 0) {
                    t.x("_binding");
                }
                Editable v1 = 0.inputPwdEnsureEdt.getText();
                if (v1 != 0) {
                    CharSequence v2 = k.I0(v1);
                }
                if (0 != 0) {
                    int v1 = 0.length();
                    if (v1 == 0) {
                    } else {
                    } else {
                    }
                    if (1 == 0) {
                        if (v2 != 0) {
                            int v1 = v2.length();
                            if (v1 == 0) {
                            }
                            if (1 == 0) {
                                String v1 = 0.toString();
                                String v2 = v2.toString();
                                boolean v1 = t.a(v1, v2);
                                if (v1 == 0) {
                                } else {
                                a v1 = this.C1();
                                CountryInfo v2 = this.E1();
                                String v2 = v2.getCountryCode();
                                t.e(v2, "getCountryCode(...)");
                                String v0 = R.string.input_verify_code.toString();
                                String v3 = 0.toString();
                                v1.e(v2, v0, v3);
                                return;
                                }
                            }
                            this.toast(R.string.two_passwords_are_different);
                        }
                    }
                }
            }
        }
    }

    private final void w1() {
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.phoneEdt.getText();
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
                this.toast(R.string.phone_is_not_empty);
                return;
            }
            a v0 = this.C1();
            SmsFilterInfo v0 = v0.f();
            if (v0 == 0) {
                i v0 = this.getDialogManager();
                v0.y();
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                CountryInfo v2 = this.E1();
                String v2 = v2.getCountryShort();
                CountryInfo v3 = this.E1();
                String v3 = v3.getCountryCode();
                String v1 = v1.toString();
                ((MinePresenter) v0).filterSms(v2, v3, v1, 5);
            } else {
                this.onFilterSmsSuccess(((MinePresenter) v0));
            }
        }
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public final com.kiyo.mobile.ui.wrapper.a C1() {
        if (this.e != 0) {
            return this.e;
        }
        t.x("authCodeWrapperFactory");
        return 0;
    }

    public final com.tongdaxing.xchat_core.bean.home.CountryInfo E1() {
        if (this.d != 0) {
            return this.d;
        }
        t.x("_countryInfo");
        return 0;
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public final void M1(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "<set-?>");
        this.d = p0;
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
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
        Editable p0 = 0.inputNewPwdEdt.getText();
        if (p0 != 0) {
            CharSequence p0 = k.I0(p0);
        } else {
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.inputPwdEnsureEdt.getText();
        if (v0 != 0) {
            CharSequence v1 = k.I0(v0);
        }
        if (0 != 0) {
            int v3 = 0.length();
            if (v3 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (v1 != 0) {
                    int v3 = v1.length();
                    if (v3 == 0) {
                    }
                    if (1 == 0) {
                        String v0 = 0.toString();
                        String v2 = v1.toString();
                        boolean v0 = t.a(v0, v2);
                        if (v0 == 0) {
                        } else {
                            AbstractMvpPresenter v0 = this.getMvpPresenter();
                            CountryInfo v0 = this.E1();
                            String v4 = v0.getCountryCode();
                            String v5 = 0.toString();
                            String v6 = v1.toString();
                            String v7 = p2.getSmsCode();
                            ((MinePresenter) v0).b0(p1, v4, v5, v6, v7, p3, p4);
                            return;
                        }
                    }
                    this.toast(R.string.two_passwords_are_different);
                }
            }
        }
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        if (p0 != 0) {
            this.M1(p0);
            DemoCache.saveSelectCountryInfo(p0);
            this.L1(p0);
        }
    }

    public void T(String p0, String p1, String p2) {
        t.f(p0, "phone");
        t.f(p1, "smsCode");
        t.f(p2, "countryCode");
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v0 = 0.inputNewPwdEdt.getText();
        if (v0 != 0) {
            CharSequence v0 = k.I0(v0);
        } else {
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        Editable v1 = 0.inputPwdEnsureEdt.getText();
        if (v1 != 0) {
            CharSequence v2 = k.I0(v1);
        }
        if (0 != 0) {
            int v4 = 0.length();
            if (v4 == 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                if (v2 != 0) {
                    int v4 = v2.length();
                    if (v4 == 0) {
                    }
                    if (1 == 0) {
                        String v1 = 0.toString();
                        String v3 = v2.toString();
                        boolean v1 = t.a(v1, v3);
                        if (v1 == 0) {
                        } else {
                            AbstractMvpPresenter v1 = this.getMvpPresenter();
                            String v6 = 0.toString();
                            String v7 = v2.toString();
                            ((MinePresenter) v1).c0(p0, p2, v6, v7, p1);
                            return;
                        }
                    }
                    this.toast(R.string.two_passwords_are_different);
                }
            }
        }
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 10001) {
            if (p1 == -1) {
                if (p2 != 0) {
                    Parcelable v0 = p2.getParcelableExtra("selectedCountry");
                } else {
                }
                if (0 == 0) {
                    return;
                }
                this.M1(0);
                DemoCache.saveSelectCountryInfo(0);
                this.L1(0);
            }
        }
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityResetPwdBinding p0 = ActivityResetPwdBinding.inflate(p0);
        t.c(p0);
        this.f = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        if (this.f == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.f == 0) {
            t.x("_binding");
        }
        boolean v2 = this.H1();
        if (v2 != 0) {
        } else {
        }
        String v2 = this.getString(R.string.reset_login_password);
        0.toolbar.setTitle(v2);
        UserInfo p0 = this.F1();
        if (p0 != 0) {
            String p0 = p0.getPhone();
        } else {
        }
        if (0 == 0) {
        }
        boolean p0 = k.I("", "-", 0, 2, 0);
        if (p0 != 0) {
            String[] v3 = new String[]{"-"};
            List p0 = k.s0("", v3, 0, 0, 6, 0);
            Object v2 = p0.get(0);
            Object p0 = p0.get(1);
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            ((MinePresenter) v3).C(((String) v2));
        }
        if (this.f == 0) {
            t.x("_binding");
        }
        0.phoneEdt.setText(((String) p0));
        0.phoneEdt.setFocusable(0);
        0.phoneEdt.setFocusableInTouchMode(0);
        t.c(0.phoneEdt);
        g.b(0.phoneEdt, 0, 1, 0);
        ResetPwdActivity$d v2 = new ResetPwdActivity$d(this);
        0.phoneEdt.addTextChangedListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.c(0.codeEdt);
        g.d(0.codeEdt, 0, 1, 0);
        ResetPwdActivity$e v2 = new ResetPwdActivity$e(this);
        0.codeEdt.addTextChangedListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        0.codeGetTv.setClickable(1);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.e(0.inputNewPwdEdt, "inputNewPwdEdt");
        ResetPwdActivity$b v2 = new ResetPwdActivity$b(this);
        0.inputNewPwdEdt.addTextChangedListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        t.e(0.inputPwdEnsureEdt, "inputPwdEnsureEdt");
        ResetPwdActivity$c v2 = new ResetPwdActivity$c(this);
        0.inputPwdEnsureEdt.addTextChangedListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        }
        j v2 = new j(this);
        0.codeGetTv.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("_binding");
        } else {
        }
        k v0 = new k(this);
        this.f.commitBtn.setOnClickListener(v0);
    }

    protected void onDestroy() {
        a v0 = this.C1();
        v0.a();
        this.onDestroy();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        a v0 = this.C1();
        Lifecycle v2 = this.getLifecycle();
        t.e(v2, "<get-lifecycle>(...)");
        if (this.f == 0) {
            t.x("_binding");
        }
        i v4 = this.getDialogManager();
        v0.c(this, v2, 0.codeGetTv, v4, p0);
        a p0 = this.C1();
        CountryInfo v0 = this.E1();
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

    protected void onResume() {
        this.onResume();
        CountryInfo v0 = this.E1();
        this.L1(v0);
        this.showKeyboard(0);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: ResetPwdActivity$a ===
    // Source file: SourceFile
    public final class ResetPwdActivity$a {
        private ResetPwdActivity$a() {
            super();
        }

        public ResetPwdActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public static void b(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity$a p0, android.content.Context p1, boolean p2, int p3, Object p4) {
            if ((p3 & 2) != 0) {
            }
            p0.a(p1, 0);
        }

        public final void a(android.content.Context p0, boolean p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, ResetPwdActivity.class);
            v0.putExtra("IS_SET_PASSWORD", p1);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: ResetPwdActivity$b ===
    // Source file: SourceFile
    public final class ResetPwdActivity$b implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity a;

        public ResetPwdActivity$b(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetPwdActivity.s1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ResetPwdActivity$c ===
    // Source file: SourceFile
    public final class ResetPwdActivity$c implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity a;

        public ResetPwdActivity$c(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetPwdActivity.s1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ResetPwdActivity$d ===
    // Source file: SourceFile
    public final class ResetPwdActivity$d implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity a;

        public ResetPwdActivity$d(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetPwdActivity.s1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }

    // === Inner / Anonymous Class: ResetPwdActivity$e ===
    // Source file: SourceFile
    public final class ResetPwdActivity$e implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity a;

        public ResetPwdActivity$e(com.kiyo.mobile.ui.me.setting.activity.ResetPwdActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ResetPwdActivity.s1(this.a);
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
