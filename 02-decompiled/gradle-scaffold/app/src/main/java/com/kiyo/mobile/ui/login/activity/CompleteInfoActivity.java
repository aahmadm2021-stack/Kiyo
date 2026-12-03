package com.kiyo.mobile.ui.login.activity;

import android.app.Activity;
import android.text.Editable;
import android.text.InputFilter;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.presenter.login.LoginPresenter;
import com.kiyo.mobile.presenter.login.a;
import com.kiyo.mobile.presenter.login.b;
import com.kiyo.mobile.ui.MainActivity;
import com.ruffian.library.widget.RTextView;
import com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.branch.BranchTrackManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/presenter/login/ILoginMvpView;Lcom/kiyo/mobile/presenter/login/LoginPresenter;>;Lcom/kiyo/mobile/presenter/login/ILoginMvpView;
@b("Lcom/kiyo/mobile/presenter/login/LoginPresenter;")
public final class CompleteInfoActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.presenter.login.ILoginMvpView {
    public static final com.kiyo.mobile.ui.login.activity.CompleteInfoActivity$a c;
    private int a;
    private final kotlin.f b;

    static {
        CompleteInfoActivity$a v0 = new CompleteInfoActivity$a(0);
        CompleteInfoActivity.c = v0;
    }

    public CompleteInfoActivity() {
        super();
        this.a = 1;
        CompleteInfoActivity$special$$inlined$binding$1 v0 = new CompleteInfoActivity$special$$inlined$binding$1(this);
        f v0 = g.b(v0);
        this.b = v0;
    }

    public static void l1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        CompleteInfoActivity.t1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        CompleteInfoActivity.r1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        CompleteInfoActivity.s1(p0, p1);
    }

    public static final com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding p1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0) {
        ActivityCompleteInfoBinding p0 = p0.q1();
        return p0;
    }

    private final com.tongdaxing.erban.databinding.ActivityCompleteInfoBinding q1() {
        Object v0 = this.b.getValue();
        return ((ActivityCompleteInfoBinding) v0);
    }

    private static final void r1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.a == 1) {
            return;
        }
        p0.u1(1);
    }

    private static final void s1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.a == 2) {
            return;
        }
        p0.u1(2);
    }

    private static final void t1(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        UserInfo p1 = new UserInfo();
        ActivityCompleteInfoBinding v0 = p0.q1();
        Editable v0 = v0.edInput.getText();
        String v0 = String.valueOf(v0);
        p1.setNick(v0);
        p1.setGender(p0.a);
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        long v0 = ((LoginPresenter) p0).getCurrentUserId();
        p1.setUid(v0, v1);
        p1.setNewRegister(1);
        IBaseCore p0 = CoreManager.getCore(IUserCore.class);
        ((IUserCore) p0).requestUpdateUserInfo(p1);
    }

    private final void u1(int p0) {
        this.a = p0;
        if (p0 == 1) {
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvMale.setSelected(1);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvMaleBg.setSelected(1);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvFemale.setSelected(0);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvFemaleBg.setSelected(0);
        } else {
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvFemale.setSelected(1);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvFemaleBg.setSelected(1);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvMale.setSelected(0);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.tvMaleBg.setSelected(0);
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        UserInfo p0 = ((LoginPresenter) p0).getCurrentUserInfo();
        if (p0 != 0) {
            String p0 = p0.getUserNick();
        } else {
        }
        if (0 != 0) {
            boolean p0 = k.t(0);
            if (p0 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                ActivityCompleteInfoBinding p0 = this.q1();
                AbstractMvpPresenter v3 = this.getMvpPresenter();
                UserInfo v3 = ((LoginPresenter) v3).getCurrentUserInfo();
                if (v3 != 0) {
                    String v0 = v3.getUserNick();
                }
                if (v0 == 0) {
                }
                p0.edInput.setText("");
            }
            this.u1(this.a);
            ActivityCompleteInfoBinding p0 = this.q1();
            p0.toolbar.setLeftImageVisibility(8);
            ActivityCompleteInfoBinding p0 = this.q1();
            a v0 = new a(this);
            p0.tvMaleBg.setOnClickListener(v0);
            ActivityCompleteInfoBinding p0 = this.q1();
            b v0 = new b(this);
            p0.tvFemaleBg.setOnClickListener(v0);
            ActivityCompleteInfoBinding p0 = this.q1();
            c v0 = new c(this);
            p0.dtvConfirm.setOnClickListener(v0);
            ActivityCompleteInfoBinding p0 = this.q1();
            InputFilter$LengthFilter v2 = new InputFilter$LengthFilter(30);
            new InputFilter$LengthFilter[][1][0] = v2;
            p0.edInput.setFilters(((InputFilter[]) new InputFilter$LengthFilter[][1]));
            ActivityCompleteInfoBinding p0 = this.q1();
            t.e(p0.edInput, "edInput");
            CompleteInfoActivity$b v0 = new CompleteInfoActivity$b(this);
            p0.edInput.addTextChangedListener(v0);
        }
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.a(this, p0);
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

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfoUpdate(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (this.a == 1) {
        } else {
        }
        b.c("choose_gender_female");
        BranchTrackManager.completeRegistration(this, p0);
        MainActivity.i.b(this);
        this.dismissDialog();
        this.finish();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfoUpdateError(String p0) {
        this.dismissDialog();
        this.toast(p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    // === Inner / Anonymous Class: CompleteInfoActivity$a ===
    // Source file: SourceFile
    public final class CompleteInfoActivity$a {
        private CompleteInfoActivity$a() {
            super();
        }

        public CompleteInfoActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: CompleteInfoActivity$b ===
    // Source file: SourceFile
    public final class CompleteInfoActivity$b implements android.text.TextWatcher {
        final com.kiyo.mobile.ui.login.activity.CompleteInfoActivity a;

        public CompleteInfoActivity$b(com.kiyo.mobile.ui.login.activity.CompleteInfoActivity p0) {
            this.a = p0;
            super();
        }

        public void afterTextChanged(android.text.Editable p0) {
            ActivityCompleteInfoBinding p0 = CompleteInfoActivity.p1(this.a);
            ActivityCompleteInfoBinding v0 = CompleteInfoActivity.p1(this.a);
            Editable v0 = v0.edInput.getText();
            String v0 = String.valueOf(v0);
            boolean v0 = k.t(v0);
            p0.dtvConfirm.setEnabled((v0 ^ 1));
        }

        public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

        public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
            return;
        }

    }
}
