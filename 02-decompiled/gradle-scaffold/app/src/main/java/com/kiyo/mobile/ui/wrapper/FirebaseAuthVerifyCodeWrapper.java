package com.kiyo.mobile.ui.wrapper;

import android.util.ArrayMap;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.BindingLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.net.rxnet.client.OkHttpManager;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.UriProvider;
import com.tongdaxing.xchat_core.auth.FirebaseAuthManager;
import com.tongdaxing.xchat_framework.http_image.util.CommonParamUtil;
import java.util.Map;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import z4.b;

// Source file: SourceFile
public final class FirebaseAuthVerifyCodeWrapper extends com.kiyo.mobile.ui.wrapper.BaseAuthVerifyCodeWrapper {
    static final kotlin.reflect.j[] m;
    private androidx.appcompat.widget.AppCompatTextView e;
    private com.tongdaxing.erban.libcommon.widget.dialog.i f;
    private final com.tongdaxing.erban.libcommon.ext.n g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private int i;
    private int j;
    private int k;
    private int l;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(FirebaseAuthVerifyCodeWrapper.class, "_stateChangedCallbacks", "get_stateChangedCallbacks()Lcom/tongdaxing/xchat_core/auth/FirebaseAuthManager$OnGetVerificationCodeStateCallBack;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(FirebaseAuthVerifyCodeWrapper.class, "_verifyCodeResultListener", "get_verifyCodeResultListener()Lcom/tongdaxing/xchat_core/auth/FirebaseAuthManager$OnVerifyPhoneResultListener;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        FirebaseAuthVerifyCodeWrapper.m = new j[][2];
    }

    public FirebaseAuthVerifyCodeWrapper(androidx.lifecycle.Lifecycle p0, androidx.appcompat.widget.AppCompatTextView p1, com.tongdaxing.erban.libcommon.widget.dialog.i p2) {
        t.f(p0, "lifecycle");
        super(p0);
        this.e = p1;
        this.f = p2;
        n p1 = new n();
        this.g = p1;
        n p1 = new n();
        this.h = p1;
        this.i = 1;
        this.j = 2;
        this.k = 3;
        this.l = 4;
        FirebaseAuthVerifyCodeWrapper$observer$1 p1 = new FirebaseAuthVerifyCodeWrapper$observer$1(this);
        p0.a(p1);
    }

    public static final int j(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0) {
        return p0.i;
    }

    public static final int k(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0) {
        return p0.l;
    }

    public static final int l(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0) {
        return p0.j;
    }

    public static final void m(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0, long p1, String p2, int p3) {
        p0.v(p1, p2, p3, p4);
    }

    private final com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnVerifyPhoneResultListener n() {
        FirebaseAuthManager$OnVerifyPhoneResultListener v0 = this.s();
        if (v0 == 0) {
            FirebaseAuthVerifyCodeWrapper$a v0 = new FirebaseAuthVerifyCodeWrapper$a(this);
            this.u(v0);
        }
        FirebaseAuthManager$OnVerifyPhoneResultListener v0 = this.s();
        return v0;
    }

    private final com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnGetVerificationCodeStateCallBack o(String p0) {
        FirebaseAuthManager$OnGetVerificationCodeStateCallBack v0 = this.r();
        if (v0 == 0) {
            FirebaseAuthVerifyCodeWrapper$b v0 = new FirebaseAuthVerifyCodeWrapper$b(this, p0);
            this.t(v0);
        }
        FirebaseAuthManager$OnGetVerificationCodeStateCallBack p0 = this.r();
        return p0;
    }

    private final com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnGetVerificationCodeStateCallBack r() {
        Object v0 = this.g.a(this, FirebaseAuthVerifyCodeWrapper.m[0]);
        return ((FirebaseAuthManager$OnGetVerificationCodeStateCallBack) v0);
    }

    private final com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnVerifyPhoneResultListener s() {
        Object v0 = this.h.a(this, FirebaseAuthVerifyCodeWrapper.m[1]);
        return ((FirebaseAuthManager$OnVerifyPhoneResultListener) v0);
    }

    private final void t(com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnGetVerificationCodeStateCallBack p0) {
        this.g.b(this, FirebaseAuthVerifyCodeWrapper.m[0], p0);
    }

    private final void u(com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnVerifyPhoneResultListener p0) {
        this.h.b(this, FirebaseAuthVerifyCodeWrapper.m[1], p0);
    }

    private final void v(long p0, String p1, int p2) {
        ArrayMap v0 = CommonParamUtil.getDefaultParam();
        t.e(v0, "getDefaultParam(...)");
        if (Double.compare(p0, -1) > 0) {
            String p0 = String.valueOf(p0, p1);
            v0.put("uid", p0);
        }
        v0.put("phone", p2);
        String p1 = String.valueOf(p3);
        v0.put("smsState", p1);
        OkHttpManager p0 = OkHttpManager.getInstance();
        String p1 = UriProvider.userSmsStateUpload();
        p0.doPostRequest(p1, v0, 0);
    }

    public void b(androidx.appcompat.app.AppCompatActivity p0, String p1, String p2) {
        t.f(p0, "activity");
        t.f(p1, "areaCode");
        t.f(p2, "phoneNumber");
        if (this.f != 0) {
            boolean v0 = this.f.i();
            if (v0 == 1) {
            }
        }
        if (1 == 0) {
            if (this.f != 0) {
                this.f.y();
            }
        }
        b.c("click_sms");
        StringBuilder v0 = new StringBuilder();
        v0.append(p1);
        v0.append("-");
        v0.append(p2);
        String v0 = v0.toString();
        FirebaseAuthManager$OnGetVerificationCodeStateCallBack v0 = this.o(v0);
        FirebaseAuthManager.doRequestSmsCode(p0, p1, p2, v0);
    }

    public void c(String p0, String p1, String p2) {
        t.f(p0, "areaCode");
        t.f(p1, "phoneNumber");
        if (p2 != 0) {
            int v0 = p2.length();
            if (v0 == 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                ToastUtils.r(R.string.register_code_empty);
            } else {
                if (this.f != 0) {
                    this.f.y();
                }
                FirebaseAuthManager$OnVerifyPhoneResultListener v0 = this.n();
                FirebaseAuthManager.doVerifyPhoneCodeValid(R.string.register_code_empty, p1, p2, v0);
            }
        }
    }

    public void f() {
        LogUtil.d("FirebaseAuthVerifyCodeWrapper", "release");
        if (this.f != 0) {
            this.f.e();
        }
        if (this.f != 0) {
            this.f.l();
        }
        this.f = 0;
        this.e = 0;
        this.f();
    }

    public final androidx.appcompat.widget.AppCompatTextView p() {
        return this.e;
    }

    public final com.tongdaxing.erban.libcommon.widget.dialog.i q() {
        return this.f;
    }

    // === Inner / Anonymous Class: FirebaseAuthVerifyCodeWrapper$a ===
    // Source file: SourceFile
    public final class FirebaseAuthVerifyCodeWrapper$a implements com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnVerifyPhoneResultListener {
        final com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper a;

        FirebaseAuthVerifyCodeWrapper$a(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0) {
            this.a = p0;
            super();
        }

        public void doVerifyPhoneValidFail(String p0, int p1) {
            i v0 = this.a.q();
            if (v0 != 0) {
                v0.e();
            }
            ToastUtils.t(p0, new Object[][0]);
            StringBuilder v0 = new StringBuilder();
            v0.append("doLoginError -- errorMsg : ");
            v0.append(p0);
            v0.append(" ; errorCode : ");
            v0.append(p1);
            String p0 = v0.toString();
            LogUtil.i("FirebaseAuthVerifyCodeWrapper", p0);
        }

        public void doVerifyPhoneValidSuccess(String p0, String p1, com.google.firebase.auth.PhoneAuthCredential p2, com.google.firebase.auth.FirebaseUser p3, String p4) {
            t.f(p0, "areaCode");
            t.f(p1, "phoneNumber");
            t.f(p2, "credential");
            t.f(p3, "firebaseUser");
            t.f(p4, "token");
            String v0 = p2.getSmsCode();
            String v1 = p3.getUid();
            StringBuilder v2 = new StringBuilder();
            v2.append("onPhoneLoginResultListener -- doLoginSuccess : ");
            v2.append(v0);
            v2.append(" ; firebaseUser : ");
            v2.append(v1);
            v2.append(" ; token : ");
            v2.append(p4);
            String v0 = v2.toString();
            LogUtil.d("FirebaseAuthVerifyCodeWrapper", v0);
            b v1 = this.a.e();
            if (v1 != 0) {
                String v5 = p3.getUid();
                t.e(v5, "getUid(...)");
                v1.O(p0, p1, p2, v5, p4);
            }
        }

    }

    // === Inner / Anonymous Class: FirebaseAuthVerifyCodeWrapper$b ===
    // Source file: SourceFile
    public final class FirebaseAuthVerifyCodeWrapper$b implements com.tongdaxing.xchat_core.auth.FirebaseAuthManager$OnGetVerificationCodeStateCallBack {
        final com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper a;
        final String b;

        FirebaseAuthVerifyCodeWrapper$b(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0, String p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onCodeAutoRetrievalTimeOut(String p0) {
            t.f(p0, "verificationId");
            i p0 = this.a.q();
            if (p0 != 0) {
                p0.e();
            }
            AppCompatTextView p0 = this.a.p();
            if (p0 == 0) {
            } else {
                p0.setClickable(1);
            }
            AppCompatTextView p0 = this.a.p();
            if (p0 == 0) {
            } else {
                String v0 = this.a.d();
                p0.setText(v0);
            }
            int v1 = FirebaseAuthVerifyCodeWrapper.k(this.a);
            FirebaseAuthVerifyCodeWrapper.m(this.a, -1, v3, this.b, v1);
        }

        public void onCodeSent(String p0, com.google.firebase.auth.PhoneAuthProvider$ForceResendingToken p1) {
            t.f(p0, "verificationId");
            t.f(p1, "token");
            i p0 = this.a.q();
            if (p0 != 0) {
                p0.e();
            }
            ToastUtils.r(R.string.send_success_msg);
            AppCompatTextView v1 = this.a.p();
            BaseAuthVerifyCodeWrapper.i(this.a, v1, 0, v3, 0, v5, 6, 0);
            int v0 = FirebaseAuthVerifyCodeWrapper.l(this.a);
            FirebaseAuthVerifyCodeWrapper.m(this.a, -1, 0, this.b, v0);
        }

        public void onCodeUnexpired(long p0, long p1) {
            i v0 = this.a.q();
            if (v0 != 0) {
                v0.e();
            }
            ToastUtils.r(R.string.verification_code_not_expired);
            AppCompatTextView v2 = this.a.p();
            this.a.h(v2, p0, v4, p2, v6);
        }

        public void onVerificationCompleted(com.google.firebase.auth.PhoneAuthCredential p0) {
            FirebaseAuthManager$OnGetVerificationCodeStateCallBack$DefaultImpls.onVerificationCompleted(this, p0);
        }

        public void onVerificationFailed(com.google.firebase.FirebaseException p0) {
            t.f(p0, "exception");
            if ((p0 instanceof FirebaseTooManyRequestsException) != 0) {
            } else {
            }
            ToastUtils.r(R.string.phone_format_error);
            p0.printStackTrace();
            i p0 = this.a.q();
            if (p0 != 0) {
                p0.e();
            }
            int v1 = FirebaseAuthVerifyCodeWrapper.j(this.a);
            FirebaseAuthVerifyCodeWrapper.m(this.a, -1, v3, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: FirebaseAuthVerifyCodeWrapper$observer$1 ===
    // Source file: SourceFile
    public final class FirebaseAuthVerifyCodeWrapper$observer$1 extends androidx.lifecycle.BindingLifecycleObserver {
        final com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper a;

        FirebaseAuthVerifyCodeWrapper$observer$1(com.kiyo.mobile.ui.wrapper.FirebaseAuthVerifyCodeWrapper p0) {
            this.a = p0;
            super();
        }

        public void onDestroy(androidx.lifecycle.t p0) {
            t.f(p0, "owner");
            this.a.f();
        }

    }
}
