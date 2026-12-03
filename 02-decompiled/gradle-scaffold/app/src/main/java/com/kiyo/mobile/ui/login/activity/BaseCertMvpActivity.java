package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.BaseCertMvpPresenter;
import com.kiyo.mobile.ui.MainActivity;
import com.kiyo.mobile.utils.g;
import com.netease.nim.uikit.NimUIKit;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import f9.a;
import i6.b;
import kotlin.jvm.internal.t;
import z4.b;

// Source file: SourceFile
// Generic Signature: <V::Lcom/kiyo/mobile/presenter/login/IBaseCertMvpView;P:Lcom/kiyo/mobile/presenter/login/BaseCertMvpPresenter<TV;>;>Lcom/kiyo/mobile/base/activity/BaseMvpActivity<TV;TP;>;Lcom/kiyo/mobile/presenter/login/IBaseCertMvpView;
public abstract class BaseCertMvpActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.login.IBaseCertMvpView {
    private boolean a;

    public BaseCertMvpActivity() {
        super();
    }

    private final void n1(Class p0) {
        Intent v0 = new Intent(this, p0);
        this.startActivity(v0);
    }

    private final void o1(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        String v0 = p0.getLoginType();
        t.e(v0, "getLoginType(...)");
        b.c(v0);
        int v0 = p0.getPageType();
        if (v0 == 4) {
            String v0 = p0.getNewRegisterTip();
            if (v0 != 0) {
                int v0 = v0.length();
                if (v0 == 0) {
                } else {
                } else {
                }
                if (1 == 0) {
                    String v0 = p0.getNewRegisterTip();
                    this.toast(v0);
                }
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((BaseCertMvpPresenter) v0).checkUserInfoValid(p0);
            }
        }
    }

    private final void p1(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        if (p0 != 0) {
            b v0 = new b(this);
            v0.d(p0);
            v0.show();
        }
    }

    protected abstract int l1();

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onBan(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        if (this.a == 0) {
            return;
        }
        int v0 = this.l1();
        if (v0 == 1) {
            this.n1(LoginActivity.class);
        } else {
            this.dismissDialog();
        }
        this.p1(p0);
    }

    public void onInitCheckUserInfoFail(String p0) {
        this.dismissDialog();
        int v0 = this.l1();
        if (v0 == 1) {
            this.n1(LoginActivity.class);
        } else {
            this.toast(LoginActivity.class);
        }
    }

    public void onInitCheckUserInfoSuccess(boolean p0) {
        this.dismissDialog();
        if (p0 != 0) {
            this.n1(CompleteInfoActivity.class);
        } else {
            this.n1(MainActivity.class);
            int p0 = this.l1();
            if (p0 == 2) {
                this.finish();
            }
        }
        int p0 = this.l1();
        if (p0 != 2) {
            this.finish();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLogin(com.tongdaxing.xchat_core.auth.AccountInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
        } else {
        }
        IBaseCore v2 = CoreManager.getCore(IAppInfoCore.class);
        ((IAppInfoCore) v2).checkBanned(1);
        g.a.p(0, v1);
        BranchTrackManager.setIdentity(0, v1);
        String v2 = String.valueOf(0, v1);
        CrashReport.setUserId(this, v2);
        String v2 = String.valueOf(0, v1);
        b.d(v2);
        String v0 = String.valueOf(0, v1);
        NimUIKit.setAccount(v0);
        if (p0 != 0) {
            int v1 = p0.getPageType();
            int v2 = this.l1();
            if (v1 == v2) {
            } else {
            }
            if (0 != 0) {
                this.o1(p0);
            } else {
                if (p0 != 0) {
                    int p0 = p0.getPageType();
                    if (p0 == 1) {
                    } else {
                    }
                    if (0 != 0) {
                        i p0 = this.getDialogManager();
                        p0.e();
                    } else {
                        i p0 = this.getDialogManager();
                        p0.e();
                        this.finish();
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/auth/IAuthClient;")
    public final void onLoginFail(String p0) {
        int v0 = this.l1();
        if (v0 == 1) {
            this.n1(LoginActivity.class);
        } else {
            this.dismissDialog();
            this.toast(LoginActivity.class);
        }
    }

    protected void onPause() {
        this.onPause();
        this.a = 0;
    }

    protected void onResume() {
        this.onResume();
        this.a = 1;
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

}