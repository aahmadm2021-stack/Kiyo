package com.kiyo.mobile.ui.login.activity;

import com.kiyo.mobile.R;

import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.FacebookException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.tasks.Task;
import com.juxiao.androidx.international.widget.video.FixedTextureView;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.presenter.login.ILoginMvpView;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.ui.home.dialog.AppUpdateDetailDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.databinding.ActivityLoginMainBinding;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.ClientConfigure;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.ConfigUitls;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.avd.InstallUtil;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.reflect.j;
import kotlin.text.q;
import vf.g;

@lf.b(LoginPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpActivity
 */
public final class LoginActivity extends BaseCertMvpActivity<ILoginMvpView, LoginPresenter> implements ILoginMvpView, ta.e {

    private final com.hi.dhl.binding.databind.a f٤٧٤٨b = new com.hi.dhl.binding.databind.a(this, R.layout.activity_login_main, null, 4, null);

    private final String f٤٧٤٩c = "third_login";
    static final /* synthetic */ j[] e = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(LoginActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityLoginMainBinding;", 0))};

    public static final a f٤٧٤٧d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, LoginActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements db.b {
        b() {
        }

        @Override // db.b
        public void a(com.facebook.login.z zVar) {
            LogUtil.d(LoginActivity.this.O1(), "FacebookLoginCallback --> onSuccess");
            LoginActivity.this.getDialogManager().f();
            if ((zVar != null ? zVar.a() : null) == null) {
                return;
            }
            com.facebook.a aVarA = zVar.a();
            LoginActivity.this.u2(aVarA.getToken(), aVarA.getUserId(), "2");
        }

        @Override // db.b
        public void onCancel() {
            LogUtil.d(LoginActivity.this.O1(), "FacebookLoginCallback --> onCancel");
            LoginActivity.this.getDialogManager().f();
        }

        @Override // db.b
        public void onError(FacebookException facebookException) {
            LogUtil.d(LoginActivity.this.O1(), "FacebookLoginCallback --> onError");
            LogUtil.i(LoginActivity.this.O1(), "facebook login error, error msg : " + (facebookException == null ? " e == null" : facebookException.getMessage()));
            if (facebookException != null) {
                facebookException.printStackTrace();
            }
            LoginActivity.this.getDialogManager().f();
            LoginActivity loginActivity = LoginActivity.this;
            loginActivity.toast("facebook  " + loginActivity.getString(R.string.third_login_fail));
        }
    }

    public static final class c implements db.d {
        c() {
        }

        @Override // db.d
        public void a(Task task) {
            LoginActivity.this.getDialogManager().f();
            if (task == null || task.getResult() == null) {
                return;
            }
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) task.getResult();
            LoginActivity.this.u2(googleSignInAccount.getIdToken(), googleSignInAccount.getId(), "1");
        }

        @Override // db.d
        public void onError(Exception exc) {
            LogUtil.i(LoginActivity.this.O1(), "google login error, error msg : " + (exc == null ? " e == null" : exc.getMessage()));
            if (exc != null) {
                exc.printStackTrace();
            }
            LoginActivity.this.getDialogManager().f();
            LoginActivity loginActivity = LoginActivity.this;
            loginActivity.toast("google  " + loginActivity.getString(R.string.third_login_fail));
        }
    }

    public static final class d extends ClickableSpan {
        d() {
        }

        public void onClick(View view) {
            r.h(view, "textView");
            CommonWebViewActivity.C.b(LoginActivity.this, BaseUrl.getUserAgreementUrl());
        }

        public void updateDrawState(TextPaint textPaint) {
            r.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(-1);
        }
    }

    public static final class e extends ClickableSpan {
        e() {
        }

        public void onClick(View view) {
            r.h(view, "textView");
            CommonWebViewActivity.C.b(LoginActivity.this, BaseUrl.getUserAgreementUrl());
        }

        public void updateDrawState(TextPaint textPaint) {
            r.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(-1);
        }
    }

    private final void J1() {
        CoreManager.getCore(VersionsCore.class).checkVersion();
    }

    private final ActivityLoginMainBinding Q1() {
        return this.f٤٧٤٨b.a(this, e[0]);
    }

    private final void Y1() {
        db.a.d().f(new b());
        db.c.b().d(new c());
    }

    private final void b2(View view) {
        if (isFinishing()) {
            return;
        }
        if (view.getId() == R.id.iv_login_google) {
            db.c.b().a(this);
        } else if (InstallUtil.isAppInstalled(this, "com.facebook.katana")) {
            db.a.d().c(this);
        } else {
            getDialogManager().f();
            toast(R.string.login_no_facebook);
        }
    }

    public static final void c2(LoginActivity loginActivity, View view) {
        r.e(view);
        loginActivity.b2(view);
    }

    public static final void d2(LoginActivity loginActivity, View view) {
        r.e(view);
        loginActivity.b2(view);
    }

    public static final void e2(LoginActivity loginActivity, View view) {
        PasswordLoginActivity.f٤٧٥٠h.a(loginActivity);
    }

    public static final void h2(LoginActivity loginActivity, View view) {
        loginActivity.t2();
    }

    public static final void k2() {
    }

    private final void l2() {
        String string = getString(R.string.teams_of_service);
        r.g(string, "getString(...)");
        String string2 = getString(R.string.privacy_policy);
        r.g(string2, "getString(...)");
        String str = getString(R.string.agreement_start_tips) + " " + string + " " + getString(R.string.agreement_and_tips) + " " + string2;
        SpannableString spannableString = new SpannableString(str);
        int iI0 = q.i0(str, string, 0, false, 6, (Object) null);
        int iI1 = q.i0(str, string2, 0, false, 6, (Object) null);
        d dVar = new d();
        e eVar = new e();
        spannableString.setSpan(dVar, iI0, string.length() + iI0, 33);
        spannableString.setSpan(eVar, iI1, string2.length() + iI1, 33);
        Q1().tvAgreementStart.setMovementMethod(LinkMovementMethod.getInstance());
        Q1().tvAgreementStart.setText(spannableString);
        Q1().tvAgreementStart.setHighlightColor(getColor(R.color.transparent));
    }

    private final void n2() {
        final FixedTextureView fixedTextureView = Q1().videoView;
        fixedTextureView.post(new Runnable() { // from class: com.kiyo.mobile.ui.login.activity.b0
            public final void run() {
                LoginActivity.r2(fixedTextureView, this);
            }
        });
        fixedTextureView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/2131755013"));
        fixedTextureView.start();
        fixedTextureView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.kiyo.mobile.ui.login.activity.c0
            public final void onPrepared(MediaPlayer mediaPlayer) {
                LoginActivity.s2(mediaPlayer);
            }
        });
    }

    public static final void r2(FixedTextureView fixedTextureView, LoginActivity loginActivity) {
        fixedTextureView.F(loginActivity.Q1().videoView.getWidth(), loginActivity.Q1().videoView.getHeight());
        fixedTextureView.invalidate();
    }

    public static final void s2(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
    }

    private final void t2() {
        String customServiceAr;
        String customServiceEn;
        ClientConfigure clientConfigure = DemoCache.readClientConfigure();
        StringBuilder sb = new StringBuilder(getString(R.string.contact_us_tip));
        sb.append("\n");
        if (clientConfigure == null || (customServiceAr = clientConfigure.getCustomServiceAr()) == null || customServiceAr.length() <= 0) {
            customServiceAr = null;
        }
        sb.append(getString(R.string.contact_us_content_ar));
        sb.append(customServiceAr);
        sb.append("\n");
        if (clientConfigure == null || (customServiceEn = clientConfigure.getCustomServiceEn()) == null || customServiceEn.length() <= 0) {
            customServiceEn = null;
        }
        sb.append(getString(R.string.contact_us_content_en));
        sb.append(customServiceEn);
        getDialogManager().u(getString(R.string.tip_tips), sb.toString(), true, (g.d) null);
    }

    public final void u2(String str, String str2, String str3) {
        getDialogManager().E(getString(R.string.logging_in));
        CoreManager.getCore(IAuthCore.class).thirdLogin(str, str2, str3, 2);
    }

    public final String O1() {
        return this.f٤٧٤٩c;
    }

    @Override // ta.e
    public void V() {
        finish();
    }

    @Override // ta.e
    public void j(String str) {
        r.h(str, "downloadUrl");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
        finish();
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity
    protected int j1() {
        return 2;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onActivityResult(int i2, int i4, Intent intent) {
        super.onActivityResult(i2, i4, intent);
        db.a.d().e(i2, i4, intent);
        db.c.b().c(i2, i4, intent);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FirebaseStatisticManager.onFirebaseEvent("access_login_page");
        ActivityLoginMainBinding activityLoginMainBindingQ1 = Q1();
        activityLoginMainBindingQ1.ivLoginFacebook.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.w
            public final void onClick(View view) {
                LoginActivity.c2(this.a, view);
            }
        });
        activityLoginMainBindingQ1.ivLoginGoogle.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.x
            public final void onClick(View view) {
                LoginActivity.d2(this.a, view);
            }
        });
        activityLoginMainBindingQ1.ivLoginPhone.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.y
            public final void onClick(View view) {
                LoginActivity.e2(this.a, view);
            }
        });
        activityLoginMainBindingQ1.tvContactUs.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.login.activity.z
            public final void onClick(View view) {
                LoginActivity.h2(this.a, view);
            }
        });
        n2();
        l2();
        Y1();
        String[] strArr = d0.a;
        ArrayList arrayListH = kotlin.collections.u.h(Arrays.copyOf(strArr, strArr.length));
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            arrayListH.add("android.permission.BLUETOOTH_SCAN");
            arrayListH.add("android.permission.BLUETOOTH_ADVERTISE");
            arrayListH.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (i2 >= 33) {
            arrayListH.add("android.permission.POST_NOTIFICATIONS");
        }
        if (i2 < 33) {
            arrayListH.add("android.permission.READ_EXTERNAL_STORAGE");
            arrayListH.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        PermissionActivity.a aVar = new PermissionActivity.a() { // from class: com.kiyo.mobile.ui.login.activity.a0
            public final void a() {
                LoginActivity.k2();
            }
        };
        String[] strArr2 = (String[]) arrayListH.toArray(new String[0]);
        checkPermission(aVar, R.string.ask_again, (String[]) Arrays.copyOf(strArr2, strArr2.length));
        J1();
        ConfigUitls.refreshTuringShield();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onDestroy() {
        db.a.d().g();
        db.c.b().f();
        Q1().videoView.H();
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        moveTaskToBack(true);
        return true;
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onResume() {
        super.onResume();
        if (Q1().videoView.isPlaying()) {
            return;
        }
        Q1().videoView.E();
    }

    protected void onStop() {
        super.onStop();
        if (Q1().videoView.isPlaying()) {
            Q1().videoView.pause();
        }
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(CheckUpdataBean checkUpdataBean) throws IllegalStateException {
        AppUpdateDetailDialog appUpdateDetailDialogA = AppUpdateDetailDialog.e.a(checkUpdataBean);
        if (appUpdateDetailDialogA != null) {
            appUpdateDetailDialogA.V5(this);
            showDialogFragment(appUpdateDetailDialogA);
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void setStatusBar() {
        tf.c.d(this);
    }

    @Override // com.kiyo.mobile.ui.login.activity.BaseCertMvpActivity, com.kiyo.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super.showLoading(view);
    }
}