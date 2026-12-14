package com.kiyo.mobile.ui.login.activity;

import android.content.Intent;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.BaseCertMvpPresenter;
import com.kiyo.mobile.presenter.login.IBaseCertMvpView;
import com.kiyo.mobile.ui.MainActivity;
import com.netease.nim.uikit.NimUIKit;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.xchat_core.auth.AccountInfo;
import com.tongdaxing.xchat_core.auth.IAuthClient;
import com.tongdaxing.xchat_core.bean.BlockInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IAppInfoCore;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import ja.d;
import kotlin.jvm.internal.r;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Authenticated / Verified / Phone-Bound vs Guest
 * Domain Role Signals: BaseCertMvpPresenter, BaseCertMvpActivity
 */

public abstract class BaseCertMvpActivity<V extends IBaseCertMvpView, P extends BaseCertMvpPresenter<V>> extends BaseMvpActivity<V, P> implements IBaseCertMvpView {
    private boolean a;

    private final void k1(Class cls) {
        startActivity(new Intent(this, cls));
    }

    private final void l1(AccountInfo accountInfo) {
        String newRegisterTip;
        String loginType = accountInfo.getLoginType();
        r.g(loginType, "getLoginType(...)");
        FirebaseStatisticManager.onFirebaseEvent(loginType);
        if (accountInfo.getPageType() == 4 && (newRegisterTip = accountInfo.getNewRegisterTip()) != null && newRegisterTip.length() != 0) {
            toast(accountInfo.getNewRegisterTip());
        }
        getMvpPresenter().checkUserInfoValid(accountInfo);
    }

    private final void m1(AccountInfo accountInfo) {
        if (accountInfo != null) {
            d dVar = new d(this);
            BlockInfo blockInfo = new BlockInfo();
            blockInfo.setBlockId(accountInfo.getBlockId());
            blockInfo.setReason(accountInfo.getReasonCode());
            blockInfo.setErrmsg(accountInfo.getErrmsg());
            blockInfo.setType(accountInfo.getType());
            blockInfo.setDetails(accountInfo.getDetails());
            blockInfo.setDate(accountInfo.getDate());
            blockInfo.setEndDate(accountInfo.getEndDate());
            dVar.f(blockInfo);
            dVar.show();
        }
    }

    protected abstract int j1();

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onBan(AccountInfo accountInfo) {
        if (this.a) {
            if (j1() == 1) {
                k1(LoginActivity.class);
            } else {
                dismissDialog();
            }
            m1(accountInfo);
        }
    }

    @Override // com.kiyo.mobile.presenter.login.IBaseCertMvpView
    public void onInitCheckUserInfoFail(String str) {
        dismissDialog();
        if (j1() == 1) {
            k1(LoginActivity.class);
        } else {
            toast(str);
        }
    }

    public void onInitCheckUserInfoSuccess(boolean z2) {
        dismissDialog();
        if (z2) {
            k1(CompleteInfoActivity.class);
        } else {
            k1(MainActivity.class);
            if (j1() == 2) {
                finish();
            }
        }
        if (j1() != 2) {
            finish();
        }
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLogin(AccountInfo accountInfo) {
        long uid = accountInfo != null ? accountInfo.getUid() : 0L;
        CoreManager.getCore(IAppInfoCore.class).checkBanned(true);
        BranchTrackManager.setIdentity(uid);
        CrashReport.setUserId(this, String.valueOf(uid));
        FirebaseStatisticManager.setUserId(String.valueOf(uid));
        NimUIKit.setAccount(String.valueOf(uid));
        if (accountInfo != null && accountInfo.getPageType() == j1()) {
            l1(accountInfo);
        } else if (accountInfo != null && accountInfo.getPageType() == 1) {
            getDialogManager().f();
        } else {
            getDialogManager().f();
            finish();
        }
    }

    @CoreEvent(coreClientClass = IAuthClient.class)
    public final void onLoginFail(String str) {
        if (j1() == 1) {
            k1(LoginActivity.class);
        } else {
            dismissDialog();
            toast(str);
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onPause() {
        super.onPause();
        this.a = false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    protected void onResume() {
        super.onResume();
        this.a = true;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super.showLoading(view);
    }
}