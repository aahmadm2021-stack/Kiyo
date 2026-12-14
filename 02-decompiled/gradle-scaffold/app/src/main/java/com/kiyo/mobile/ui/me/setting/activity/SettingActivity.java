package com.kiyo.mobile.ui.me.setting.activity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.d;
import com.hi.dhl.binding.databind.a;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.login.activity.BinderAccountActivity;
import com.kiyo.mobile.ui.login.activity.ResetBindPhoneActivity;
import com.kiyo.mobile.ui.login.activity.ResetPwdActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.activity.SettingActivity;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.tongdaxing.erban.databinding.ActivitySettingsBinding;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.initial.UserClientConfigure;
import com.tongdaxing.xchat_core.bean.user.CheckUpdataBean;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_core.user.VersionsCore;
import com.tongdaxing.xchat_core.user.VersionsCoreClient;
import com.tongdaxing.xchat_core.utils.AppCacheUtils;
import com.tongdaxing.xchat_framework.UriConfig;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import eh.m;
import ih.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(MinePresenter.class)
public final class SettingActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b {
    static final /* synthetic */ j[] b = {u.i(new PropertyReference1Impl(SettingActivity.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/ActivitySettingsBinding;", 0))};
    private final a a = new a(this, R.layout.activity_settings, (l) null, 4, (k) null);

    public static final void A2(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    private final void J1() {
        getDialogManager().D();
        getMvpPresenter().w();
    }

    private final void O1() {
        m mVarY = m.o(getApplicationContext()).y(nh.a.b());
        final l lVar = new l() { // from class: hb.f
            public final Object invoke(Object obj) {
                return SettingActivity.Q1((Context) obj);
            }
        };
        addDisposable(mVarY.t(new g() { // from class: hb.g
            public final void accept(Object obj) {
                SettingActivity.Y1(lVar, obj);
            }
        }));
        toast(getString(R.string.setting_clears_success));
    }

    public static final q Q1(Context context) {
        AppCacheUtils.clearAppCache(context);
        return q.a;
    }

    public static final void Y1(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void b2() {
    }

    private final void c2() {
        String access_token = CoreManager.getCore(IAuthCore.class).getCurrentAccount().getAccess_token();
        if (StringUtils.isNotEmpty(access_token)) {
            getDialogManager().E(getString(R.string.setting_logout));
            CoreManager.getCore(IAuthCore.class).accLogout(access_token, new HttpRequestCallBack<Object>() { // from class: com.kiyo.mobile.ui.me.setting.activity.SettingActivity$exitAccount$1
                public void onFailure(int i, String str) {
                    r.h(str, "msg");
                }

                public void onFinish() {
                    this.a.getDialogManager().f();
                    IMNetEaseManager.get().exitRoom((qf.a) null);
                    CoreManager.getCore(IAuthCore.class).logout();
                    ReUsedSocketFactory.destroy();
                    DemoCache.releaseCurrentAccountInfo();
                    BranchTrackManager.logout();
                    this.a.finish();
                }

                public void onSuccess(String str, Object obj) {
                    r.h(str, DualStackEventExtension.KEY_MESSAGE);
                }
            });
        }
    }

    private final ActivitySettingsBinding d2() {
        return (ActivitySettingsBinding) this.a.i(this, b[0]);
    }

    private final void e2() {
        d2().tvLanguage.setOnClickListener(new View.OnClickListener() { // from class: hb.e
            public final void onClick(View view) {
                SettingActivity.h2(this.a, view);
            }
        });
        d2().bindingLl.setOnClickListener(new View.OnClickListener() { // from class: hb.h
            public final void onClick(View view) {
                SettingActivity.k2(this.a, view);
            }
        });
        d2().clearCacheLl.setOnClickListener(new View.OnClickListener() { // from class: hb.i
            public final void onClick(View view) {
                SettingActivity.l2(this.a, view);
            }
        });
        d2().aboutMeLl.setOnClickListener(new View.OnClickListener() { // from class: hb.j
            public final void onClick(View view) {
                SettingActivity.n2(this.a, view);
            }
        });
        d2().userAgreementLl.setOnClickListener(new View.OnClickListener() { // from class: hb.k
            public final void onClick(View view) {
                SettingActivity.r2(this.a, view);
            }
        });
        d2().logoutTv.setOnClickListener(new View.OnClickListener() { // from class: hb.l
            public final void onClick(View view) {
                SettingActivity.s2(this.a, view);
            }
        });
        d2().rlyPassword.setOnClickListener(new View.OnClickListener() { // from class: hb.m
            public final void onClick(View view) {
                SettingActivity.t2(this.a, view);
            }
        });
        d2().testDomain.setOnClickListener(new View.OnClickListener() { // from class: hb.n
            public final void onClick(View view) {
                SettingActivity.u2(this.a, view);
            }
        });
    }

    public static final void h2(SettingActivity settingActivity, View view) {
        LanguageActivity.i.a(settingActivity);
    }

    private final void initViews() {
        UserClientConfigure userClientConfigure;
        back(d2().toolbar);
        CoreManager.getCore(VersionsCore.class).checkVersion();
        d2().versionTv.setText("V" + d.c());
        if (UriConfig.isRelease && (userClientConfigure = DemoCache.readUserClientConfigure()) != null && userClientConfigure.isShowDomainPage()) {
            com.tongdaxing.erban.libcommon.ext.b.l(d2().testDomain);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.h(d2().testDomain);
        }
    }

    public static final void k2(SettingActivity settingActivity, View view) {
        BinderAccountActivity.d.a(settingActivity);
    }

    public static final void l2(SettingActivity settingActivity, View view) {
        settingActivity.O1();
    }

    public static final void n2(SettingActivity settingActivity, View view) {
        AboutActivity.b.a(settingActivity);
    }

    public static final void r2(SettingActivity settingActivity, View view) {
        h.e(settingActivity);
    }

    public static final void s2(SettingActivity settingActivity, View view) {
        settingActivity.c2();
    }

    public static final void t2(SettingActivity settingActivity, View view) {
        settingActivity.J1();
    }

    public static final void u2(SettingActivity settingActivity, View view) {
        TestDomainActivity.d.a(settingActivity);
    }

    public static final void w2(CheckUpdataBean checkUpdataBean, SettingActivity settingActivity, DialogInterface dialogInterface, int i) {
        String downloadUrl = checkUpdataBean.getDownloadUrl();
        if (TextUtils.isEmpty(downloadUrl)) {
            downloadUrl = "https://www.baidu.com/";
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(downloadUrl));
        settingActivity.startActivity(intent);
    }

    @Override // rb.b
    public void R4(String str) {
        getDialogManager().f();
        toast(str);
    }

    @Override // rb.b
    public void T1(int i) {
        getDialogManager().f();
        if (i == 1) {
            ResetBindPhoneActivity.h.a(this);
        } else if (i == 2 || i == 3) {
            ResetPwdActivity.a.b(ResetPwdActivity.j, this, false, 2, null);
        }
    }

    @Override // rb.b
    public void a3(boolean z) {
        ResetPwdActivity.j.a(this, z);
    }

    @CoreEvent(coreClientClass = ILanguageClient.class)
    public final void languageModify() {
        finish();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViews();
        e2();
        b2();
    }

    @CoreEvent(coreClientClass = VersionsCoreClient.class)
    public final void onVersionUpdateDialog(final CheckUpdataBean checkUpdataBean) {
        if (checkUpdataBean == null) {
            return;
        }
        d2().versionTv.setText(checkUpdataBean.getVersion());
        if (checkUpdataBean.getStatus() == 1) {
            toast(getString(R.string.setting_is_latest_version));
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, 5).setTitle(getString(R.string.app_update_remind)).setMessage(TextUtils.isEmpty(checkUpdataBean.getUpdateVersionDesc()) ? checkUpdataBean.getVersionDesc() : checkUpdataBean.getUpdateVersionDesc()).setPositiveButton(getString(R.string.app_update_btn), new DialogInterface.OnClickListener() { // from class: hb.o
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingActivity.w2(checkUpdataBean, this, dialogInterface, i);
            }
        }).setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: hb.p
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingActivity.A2(dialogInterface, i);
            }
        }).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}