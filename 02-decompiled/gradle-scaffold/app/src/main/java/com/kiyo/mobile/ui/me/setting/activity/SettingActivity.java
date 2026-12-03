package com.kiyo.mobile.ui.me.setting.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.d;
import com.hi.dhl.binding.databind.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.wallet.activity.BinderPhoneActivity;
import com.kiyo.mobile.utils.j;
import com.tongdaxing.erban.databinding.ActivitySettingsBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import fb.a;
import io.reactivex.disposables.b;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import mb.l;
import q7.b;
import wa.m;
import wa.r;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class SettingActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.c {
    static final kotlin.reflect.j[] c;
    private boolean a;
    private final com.hi.dhl.binding.databind.a b;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(SettingActivity.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/ActivitySettingsBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        SettingActivity.c = new j[][1];
    }

    public SettingActivity() {
        super();
        new a().<init>(this, R.layout.activity_settings, 0, 4, 0);
        this.b = new a();
    }

    private final void C1() {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).u();
    }

    private final void E1() {
        Context v0 = this.getApplicationContext();
        m v0 = m.n(v0);
        r v1 = a.b();
        m v0 = v0.x(v1);
        w v2 = new w(SettingActivity$clearCache$1.INSTANCE);
        b v0 = v0.s(v2);
        this.addDisposable(v0);
        String v0 = this.getString(R.string.setting_clears_success);
        this.toast(v0);
    }

    private static final void F1(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void H1() {
        IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
        AccountInfo v1 = ((IAuthCore) v1).getCurrentAccount();
        String v1 = v1.getAccess_token();
        boolean v2 = StringUtils.isNotEmpty(v1);
        if (v2 != 0) {
            i v2 = this.getDialogManager();
            String v3 = this.getString(R.string.setting_logout);
            v2.z(v3);
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            SettingActivity$exitAccount$1 v2 = new SettingActivity$exitAccount$1(this);
            ((IAuthCore) v0).accLogout(v1, v2);
        }
    }

    private final com.tongdaxing.erban.databinding.ActivitySettingsBinding I1() {
        ViewDataBinding v0 = this.b.h(this, SettingActivity.c[0]);
        return ((ActivitySettingsBinding) v0);
    }

    private final void K1() {
        ActivitySettingsBinding v0 = this.I1();
        p v1 = new p(this);
        v0.tvLanguage.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        q v1 = new q(this);
        v0.bindingLl.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        r v1 = new r(this);
        v0.clearCacheLl.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        s v1 = new s(this);
        v0.aboutMeLl.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        t v1 = new t(this);
        v0.userAgreementLl.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        u v1 = new u(this);
        v0.logoutTv.setOnClickListener(v1);
        ActivitySettingsBinding v0 = this.I1();
        v v1 = new v(this);
        v0.rlyPassword.setOnClickListener(v1);
    }

    private static final void L1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        LanguageActivity.i.a(p0);
    }

    private static final void M1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.Y1(1);
    }

    private static final void N1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.E1();
    }

    private static final void O1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        AboutActivity.b.a(p0);
    }

    private static final void P1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        j.e(p0);
    }

    private static final void Q1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.H1();
    }

    private static final void U1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.C1();
    }

    private static final void V1(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0, com.kiyo.mobile.ui.me.setting.activity.SettingActivity p1, android.content.DialogInterface p2, int p3) {
        t.f(p1, "this$0");
        String p0 = p0.getDownloadUrl();
        boolean p2 = TextUtils.isEmpty(p0);
        if (p2 != 0) {
        }
        Intent p2 = new Intent("android.intent.action.VIEW");
        Uri p0 = Uri.parse("https://www.baidu.com/");
        p2.setData(p0);
        p1.startActivity(p2);
    }

    private static final void W1(android.content.DialogInterface p0, int p1) {
        p0.dismiss();
    }

    private final void Y1(boolean p0) {
        this.a = p0;
        i p0 = this.getDialogManager();
        p0.y();
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((MinePresenter) p0).T();
    }

    private final void initViews() {
        ActivitySettingsBinding v0 = this.I1();
        this.back(v0.toolbar);
        IBaseCore v0 = CoreManager.getCore(VersionsCore.class);
        ((VersionsCore) v0).checkVersion();
        ActivitySettingsBinding v0 = this.I1();
        String v1 = d.c();
        StringBuilder v2 = new StringBuilder();
        v2.append("V");
        v2.append(v1);
        String v1 = v2.toString();
        v0.versionTv.setText(v1);
    }

    public static void l1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.Q1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.U1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.O1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.P1(p0, p1);
    }

    public static void q1(mb.l p0, Object p1) {
        SettingActivity.F1(p0, p1);
    }

    public static void r1(android.content.DialogInterface p0, int p1) {
        SettingActivity.W1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.L1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.M1(p0, p1);
    }

    public static void u1(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0, com.kiyo.mobile.ui.me.setting.activity.SettingActivity p1, android.content.DialogInterface p2, int p3) {
        SettingActivity.V1(p0, p1, p2, p3);
    }

    public static void w1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0, android.view.View p1) {
        SettingActivity.N1(p0, p1);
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

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        i v0 = this.getDialogManager();
        v0.e();
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                } else {
                    ResetPwdActivity$a.b(ResetPwdActivity.i, this, 0, 2, 0);
                    ResetBindPhoneActivity.g.a(this);
                }
            }
        }
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        ResetPwdActivity.i.a(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    public void T1() {
        if (this.a != 0) {
            i v0 = this.getDialogManager();
            v0.e();
            BinderPhoneActivity.k.a(this);
        } else {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((MinePresenter) v0).t();
        }
    }

    public void T2(String p0) {
        i v0 = this.getDialogManager();
        v0.e();
        this.toast(p0);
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

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/setting/ILanguageClient;")
    public final void languageModify() {
        this.finish();
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.initViews();
        this.K1();
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/VersionsCoreClient;")
    public final void onVersionUpdateDialog(com.tongdaxing.xchat_core.bean.user.CheckUpdataBean p0) {
        if (p0 == 0) {
            return;
        }
        ActivitySettingsBinding v0 = this.I1();
        String v1 = p0.getVersion();
        v0.versionTv.setText(v1);
        int v0 = p0.getStatus();
        if (v0 == 1) {
            String p0 = this.getString(R.string.setting_is_latest_version);
            this.toast(p0);
            return;
        }
        AlertDialog$Builder v0 = new AlertDialog$Builder(this, 5);
        String v2 = this.getString(R.string.app_update_remind);
        AlertDialog$Builder v0 = v0.setTitle(v2);
        String v2 = p0.getUpdateVersionDesc();
        boolean v2 = TextUtils.isEmpty(v2);
        if (v2 != 0) {
            String v2 = p0.getVersionDesc();
        } else {
            String v2 = p0.getUpdateVersionDesc();
        }
        AlertDialog$Builder v0 = v0.setMessage(v2);
        String v2 = this.getString(R.string.app_update_btn);
        n v3 = new n(p0, this);
        AlertDialog$Builder p0 = v0.setPositiveButton(v2, v3);
        String v0 = this.getString(R.string.cancel);
        o v2 = new o();
        AlertDialog$Builder p0 = p0.setNegativeButton(v0, v2);
        AlertDialog p0 = p0.create();
        p0.setCanceledOnTouchOutside(0);
        p0.setCancelable(1);
        p0.show();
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
        BinderPhoneActivity.k.b(this);
    }

    // === Inner / Anonymous Class: SettingActivity$exitAccount$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    public final class SettingActivity$exitAccount$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.ui.me.setting.activity.SettingActivity a;

        SettingActivity$exitAccount$1(com.kiyo.mobile.ui.me.setting.activity.SettingActivity p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
        }

        public void onFinish() {
            i v0 = this.a.getDialogManager();
            v0.e();
            IMNetEaseManager v0 = IMNetEaseManager.get();
            v0.exitRoom(0);
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            ((IAuthCore) v0).logout();
            ReUsedSocketFactory.destroy();
            BranchTrackManager.logout();
            this.a.finish();
        }

        public void onSuccess(String p0, Object p1) {
            t.f(p0, "message");
        }

    }
}
