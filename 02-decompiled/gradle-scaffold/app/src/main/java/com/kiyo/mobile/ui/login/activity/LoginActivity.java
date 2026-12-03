package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.facebook.AccessToken;
import com.facebook.login.s;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.tasks.Task;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.international.widget.video.FixedTextureView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.ActivityLoginMainBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import java.util.ArrayList;
import java.util.Arrays;
import k7.a;
import k7.c;
import kotlin.collections.s;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import kotlin.text.k;
import m9.c;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/login/activity/BaseCertMvpActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/ui/home/dialog/c;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class LoginActivity extends com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView, com.kiyo.mobile.ui.home.dialog.c {
    public static final com.kiyo.mobile.ui.login.activity.LoginActivity$a c;
    static final kotlin.reflect.j[] d;
    private final com.hi.dhl.binding.databind.a b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(LoginActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityLoginMainBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        LoginActivity.d = new j[][1];
        LoginActivity$a v0 = new LoginActivity$a(0);
        LoginActivity.c = v0;
    }

    public LoginActivity() {
        super();
        new a().<init>(this, R.layout.activity_login_main, 0, 4, 0);
        this.b = new a();
    }

    public static void C1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        LoginActivity.N1(p0, p1);
    }

    public static final void E1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, String p1, String p2, String p3) {
        p0.a2(p1, p2, p3);
    }

    private final void F1() {
        IBaseCore v0 = CoreManager.getCore(VersionsCore.class);
        ((VersionsCore) v0).checkVersion();
    }

    private final com.tongdaxing.erban.databinding.ActivityLoginMainBinding H1() {
        ViewDataBinding v0 = this.b.h(this, LoginActivity.d[0]);
        return ((ActivityLoginMainBinding) v0);
    }

    private final void I1() {
        a v0 = a.c();
        LoginActivity$b v1 = new LoginActivity$b(this);
        v0.e(v1);
        c v0 = c.b();
        LoginActivity$c v1 = new LoginActivity$c(this);
        v0.d(v1);
    }

    private final void K1(android.view.View p0) {
        boolean v0 = this.isFinishing();
        if (v0 != 0) {
            return;
        }
        int p0 = p0.getId();
        if (p0 == R.id.iv_login_google) {
            c p0 = c.b();
            p0.a(this);
        } else {
            a p0 = a.c();
            p0.b(this);
        }
    }

    private static final void L1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.c(p1);
        p0.K1(p1);
    }

    private static final void M1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        t.c(p1);
        p0.K1(p1);
    }

    private static final void N1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        PasswordLoginActivity.g.a(p0);
    }

    private static final void O1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.Y1();
    }

    private static final void P1() {
        return;
    }

    private final void Q1() {
        String v0 = this.getString(R.string.teams_of_service);
        t.e(v0, "getString(...)");
        String v9 = this.getString(R.string.privacy_policy);
        t.e(v9, "getString(...)");
        String v1 = this.getString(R.string.agreement_start_tips);
        String v2 = this.getString(R.string.agreement_and_tips);
        StringBuilder v3 = new StringBuilder();
        v3.append(v1);
        v3.append(" ");
        v3.append(v0);
        v3.append(" ");
        v3.append(v2);
        v3.append(" ");
        v3.append(v9);
        String v7 = v3.toString();
        SpannableString v10 = new SpannableString(v7);
        int v1 = k.T(v7, v0, 0, 0, 6, 0);
        int v2 = k.T(v7, v9, 0, 0, 6, 0);
        LoginActivity$d v3 = new LoginActivity$d(this);
        LoginActivity$e v4 = new LoginActivity$e(this);
        int v0 = v0.length();
        v10.setSpan(v3, v1, (v0 + v1), 33);
        int v0 = v9.length();
        v10.setSpan(v4, v2, (v0 + v2), 33);
        ActivityLoginMainBinding v0 = this.H1();
        MovementMethod v1 = LinkMovementMethod.getInstance();
        v0.tvAgreementStart.setMovementMethod(v1);
        ActivityLoginMainBinding v0 = this.H1();
        v0.tvAgreementStart.setText(v10);
        ActivityLoginMainBinding v0 = this.H1();
        int v1 = this.getColor(R.color.transparent);
        v0.tvAgreementStart.setHighlightColor(v1);
    }

    private final void U1() {
        ActivityLoginMainBinding v0 = this.H1();
        o v1 = new o(v0.videoView, this);
        v0.videoView.post(v1);
        String v1 = this.getPackageName();
        StringBuilder v2 = new StringBuilder();
        v2.append("android.resource://");
        v2.append(v1);
        v2.append("/2131755011");
        String v1 = v2.toString();
        Uri v1 = Uri.parse(v1);
        v0.videoView.setVideoURI(v1);
        v0.videoView.start();
        p v1 = new p();
        v0.videoView.setOnPreparedListener(v1);
    }

    private static final void V1(com.juxiao.androidx.international.widget.video.FixedTextureView p0, com.kiyo.mobile.ui.login.activity.LoginActivity p1) {
        t.f(p0, "$this_with");
        t.f(p1, "this$0");
        ActivityLoginMainBinding v0 = p1.H1();
        int v0 = v0.videoView.getWidth();
        ActivityLoginMainBinding p1 = p1.H1();
        int p1 = p1.videoView.getHeight();
        p0.F(v0, p1);
        p0.invalidate();
    }

    private static final void W1(android.media.MediaPlayer p0) {
        p0.start();
        p0.setLooping(1);
    }

    private final void Y1() {
        ClientConfigure v0 = DemoCache.readClientConfigure();
        String v2 = this.getString(R.string.contact_us_tip);
        StringBuilder v1 = new StringBuilder(v2);
        v1.append("\n");
        if (v0 != 0) {
            String v6 = v0.getCustomServiceAr();
            if (v6 != 0) {
                int v7 = v6.length();
                if (v7 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                String v7 = this.getString(R.string.contact_us_content_ar);
                v1.append(v7);
                v1.append(0);
                v1.append("\n");
                if (v0 != 0) {
                    String v0 = v0.getCustomServiceEn();
                    if (v0 != 0) {
                        int v2 = v0.length();
                        if (v2 > 0) {
                        }
                        if (1 != 0) {
                        } else {
                        }
                        String v2 = this.getString(R.string.contact_us_content_en);
                        v1.append(v2);
                        v1.append(0);
                        i v0 = this.getDialogManager();
                        String v2 = this.getString(R.string.tip_tips);
                        String v1 = v1.toString();
                        v0.s(v2, v1, 1, 0);
                    }
                }
            }
        }
    }

    private final void a2(String p0, String p1, String p2) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.logging_in);
        v0.z(v1);
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        ((IAuthCore) v0).thirdLogin(p0, p1, p2, 2);
    }

    public static void q1(android.media.MediaPlayer p0) {
        LoginActivity.W1(p0);
    }

    public static void r1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        LoginActivity.O1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        LoginActivity.L1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.login.activity.LoginActivity p0, android.view.View p1) {
        LoginActivity.M1(p0, p1);
    }

    public static void u1(com.juxiao.androidx.international.widget.video.FixedTextureView p0, com.kiyo.mobile.ui.login.activity.LoginActivity p1) {
        LoginActivity.V1(p0, p1);
    }

    public static void w1() {
        LoginActivity.P1();
    }

    public void A(String p0) {
        t.f(p0, "downloadUrl");
        Intent v0 = new Intent("android.intent.action.VIEW");
        Uri p0 = Uri.parse(p0);
        v0.setData(p0);
        this.startActivity(v0);
        this.finish();
    }

    protected int l1() {
        return 2;
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        this.onActivityResult(p0, p1, p2);
        a v0 = a.c();
        v0.d(p0, p1, p2);
        c v0 = c.b();
        v0.c(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        b.c("access_login_page");
        ActivityLoginMainBinding p0 = this.H1();
        j v1 = new j(this);
        p0.ivLoginFacebook.setOnClickListener(v1);
        k v1 = new k(this);
        p0.ivLoginGoogle.setOnClickListener(v1);
        l v1 = new l(this);
        p0.ivLoginPhone.setOnClickListener(v1);
        m v0 = new m(this);
        p0.tvContactUs.setOnClickListener(v0);
        this.U1();
        this.Q1();
        this.I1();
        String[] p0 = q.a();
        Object[] p0 = Arrays.copyOf(p0, p0.length);
        ArrayList p0 = s.f(p0);
        if (Build$VERSION.SDK_INT >= 31) {
            p0.add("android.permission.BLUETOOTH_SCAN");
            p0.add("android.permission.BLUETOOTH_ADVERTISE");
            p0.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (Build$VERSION.SDK_INT >= 33) {
            p0.add("android.permission.POST_NOTIFICATIONS");
        }
        if (Build$VERSION.SDK_INT < 33) {
            p0.add("android.permission.READ_EXTERNAL_STORAGE");
            p0.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        n v0 = new n();
        Object[] p0 = p0.toArray(new String[][0]);
        Object[] p0 = Arrays.copyOf(((String[]) p0), ((String[]) p0).length);
        this.checkPermission(v0, R.string.ask_again, ((String[]) p0));
        this.F1();
    }

    protected void onDestroy() {
        a v0 = a.c();
        v0.f();
        c v0 = c.b();
        v0.e();
        ActivityLoginMainBinding v0 = this.H1();
        v0.videoView.H();
        this.onDestroy();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.a(this, p0);
    }

    public void onGetCountryListResult(java.util.List p0) {
        b.b(this, p0);
    }

    public boolean onKeyDown(int p0, android.view.KeyEvent p1) {
        if (p0 == 4) {
            this.moveTaskToBack(1);
            return 1;
        }
        boolean p0 = this.onKeyDown(1, p1);
        return p0;
    }

    protected void onResume() {
        this.onResume();
        ActivityLoginMainBinding v0 = this.H1();
        boolean v0 = v0.videoView.isPlaying();
        if (v0 == 0) {
            ActivityLoginMainBinding v0 = this.H1();
            v0.videoView.E();
        }
    }

    protected void onStop() {
        this.onStop();
        ActivityLoginMainBinding v0 = this.H1();
        boolean v0 = v0.videoView.isPlaying();
        if (v0 != 0) {
            ActivityLoginMainBinding v0 = this.H1();
            v0.videoView.pause();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/VersionsCoreClient;")
    public final void onVersionUpdateDialog(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0) {
        AppUpdateDetailDialog p0 = AppUpdateDetailDialog.e.a(p0);
        if (p0 != 0) {
            p0.g4(this);
            this.showDialogFragment(p0);
        }
    }

    protected void setStatusBar() {
        c.d(this);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void u() {
        this.finish();
    }

    // === Inner / Anonymous Class: LoginActivity$a ===
    // Source file: SourceFile
    public final class LoginActivity$a {
        private LoginActivity$a() {
            super();
        }

        public LoginActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, LoginActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: LoginActivity$b ===
    // Source file: SourceFile
    public final class LoginActivity$b implements k7.b {
        final com.kiyo.mobile.ui.login.activity.LoginActivity a;

        LoginActivity$b(com.kiyo.mobile.ui.login.activity.LoginActivity p0) {
            this.a = p0;
            super();
        }

        public void a(com.facebook.login.s p0) {
            i v0 = this.a.getDialogManager();
            v0.e();
            if (p0 != 0) {
                AccessToken v0 = p0.a();
            } else {
            }
            if (0 == 0) {
                return;
            }
            AccessToken p0 = p0.a();
            String v1 = p0.getToken();
            String p0 = p0.getUserId();
            LoginActivity.E1(this.a, v1, p0, "2");
        }

        public void onCancel() {
            i v0 = this.a.getDialogManager();
            v0.e();
        }

        public void onError(com.facebook.FacebookException p0) {
            if (p0 == 0) {
            } else {
                String v0 = p0.getMessage();
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("facebook login error, error msg : ");
            v1.append(v0);
            String v0 = v1.toString();
            LogUtil.i("third_login", v0);
            if (p0 != 0) {
                p0.printStackTrace();
            }
            i p0 = this.a.getDialogManager();
            p0.e();
            String v0 = this.a.getString(R.string.third_login_fail);
            StringBuilder v1 = new StringBuilder();
            v1.append("facebook  ");
            v1.append(v0);
            String v0 = v1.toString();
            this.a.toast(v0);
        }

    }

    // === Inner / Anonymous Class: LoginActivity$c ===
    // Source file: SourceFile
    public final class LoginActivity$c implements k7.d {
        final com.kiyo.mobile.ui.login.activity.LoginActivity a;

        LoginActivity$c(com.kiyo.mobile.ui.login.activity.LoginActivity p0) {
            this.a = p0;
            super();
        }

        public void a(com.google.android.gms.tasks.Task p0) {
            i v0 = this.a.getDialogManager();
            v0.e();
            if (p0 != 0) {
                Object v0 = p0.getResult();
                if (v0 == 0) {
                } else {
                    Object p0 = p0.getResult();
                    String v1 = ((GoogleSignInAccount) p0).getIdToken();
                    String p0 = ((GoogleSignInAccount) p0).getId();
                    LoginActivity.E1(this.a, v1, p0, "1");
                }
            }
        }

        public void onError(Exception p0) {
            if (p0 == 0) {
            } else {
                String v0 = p0.getMessage();
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("google login error, error msg : ");
            v1.append(v0);
            String v0 = v1.toString();
            LogUtil.i("third_login", v0);
            if (p0 != 0) {
                p0.printStackTrace();
            }
            i p0 = this.a.getDialogManager();
            p0.e();
            String v0 = this.a.getString(R.string.third_login_fail);
            StringBuilder v1 = new StringBuilder();
            v1.append("google  ");
            v1.append(v0);
            String v0 = v1.toString();
            this.a.toast(v0);
        }

    }

    // === Inner / Anonymous Class: LoginActivity$d ===
    // Source file: SourceFile
    public final class LoginActivity$d extends android.text.style.ClickableSpan {
        final com.kiyo.mobile.ui.login.activity.LoginActivity a;

        LoginActivity$d(com.kiyo.mobile.ui.login.activity.LoginActivity p0) {
            this.a = p0;
            super();
        }

        public void onClick(android.view.View p0) {
            t.f(p0, "textView");
            CommonWebViewActivity.x.b(this.a, BaseUrl.USER_AGREEMENT);
        }

        public void updateDrawState(android.text.TextPaint p0) {
            t.f(p0, "ds");
            this.updateDrawState(p0);
            p0.setColor(-1);
        }

    }

    // === Inner / Anonymous Class: LoginActivity$e ===
    // Source file: SourceFile
    public final class LoginActivity$e extends android.text.style.ClickableSpan {
        final com.kiyo.mobile.ui.login.activity.LoginActivity a;

        LoginActivity$e(com.kiyo.mobile.ui.login.activity.LoginActivity p0) {
            this.a = p0;
            super();
        }

        public void onClick(android.view.View p0) {
            t.f(p0, "textView");
            CommonWebViewActivity.x.b(this.a, BaseUrl.USER_AGREEMENT);
        }

        public void updateDrawState(android.text.TextPaint p0) {
            t.f(p0, "ds");
            this.updateDrawState(p0);
            p0.setColor(-1);
        }

    }
}
