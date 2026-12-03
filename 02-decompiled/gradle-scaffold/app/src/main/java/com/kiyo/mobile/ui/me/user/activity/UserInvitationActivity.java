package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.k;
import androidx.databinding.ViewDataBinding;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.me.user.dialog.c;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.dialog.j;
import com.kiyo.mobile.ui.widget.dialog.k;
import com.tongdaxing.erban.databinding.ActivityUserInvitationBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import kotlin.text.k;
import w4.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lq7/a;Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;>;Lq7/a;Lcom/kiyo/mobile/ui/widget/dialog/l;
@b("Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;")
public final class UserInvitationActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements q7.a, com.kiyo.mobile.ui.widget.dialog.l {
    public static final com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity$a d;
    private com.kiyo.mobile.ui.me.user.dialog.c a;
    private com.tongdaxing.xchat_core.bean.invitation.InvitationInfo b;
    private com.tongdaxing.erban.databinding.ActivityUserInvitationBinding c;

    static {
        UserInvitationActivity$a v0 = new UserInvitationActivity$a(0);
        UserInvitationActivity.d = v0;
    }

    public UserInvitationActivity() {
        super();
    }

    private static final void C1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            String p1 = p0.b.getCode();
            f.a(p1);
            String p1 = p0.getString(R.string.message_view_copy_success);
            p0.toast(p1);
        }
    }

    private static final void E1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            InvitationPeopleActivity.l.a(p0, p0.b);
        }
    }

    private static final void F1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            InvitationDivisionActivity.n.a(p0, p0.b);
        }
    }

    private static final void H1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.a == 0) {
            String v0 = p0.getString(R.string.input_invitation_code_tip);
            String v1 = p0.getString(R.string.ok);
            e1 v2 = new e1(p0);
            c p1 = new c(p0, v0, v1, v2);
            p0.a = p1;
        }
        if (p0.a != 0) {
            boolean p1 = p0.a.isShowing();
            if (p1 == 0) {
            } else {
            }
            if (0 != 0) {
                0.show();
            }
        }
    }

    private static final void I1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, String p1) {
        t.f(p0, "this$0");
        t.c(p1);
        p0.t1(p1);
    }

    private static final void K1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0) {
        t.f(p0, "this$0");
        String v2 = a.a.a();
        StringBuilder v3 = new StringBuilder();
        v3.append(BaseUrl.INVITATION_RULE);
        v3.append(v2);
        String v1 = v3.toString();
        CommonWebViewActivity.x.b(p0, v1);
    }

    public static void l1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        UserInvitationActivity.w1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        UserInvitationActivity.H1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        UserInvitationActivity.F1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        UserInvitationActivity.E1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, String p1) {
        UserInvitationActivity.I1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0) {
        UserInvitationActivity.K1(p0);
    }

    public static void s1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        UserInvitationActivity.C1(p0, p1);
    }

    private final void t1(String p0) {
        CharSequence v0 = k.I0(p0);
        String v0 = v0.toString();
        boolean v0 = StringUtils.isNotEmpty(v0);
        if (v0 != 0) {
            i v0 = this.getDialogManager();
            v0.y();
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            ((InvitationPresenter) v0).c(p0);
        } else {
            if (this.a != 0) {
                this.a.dismiss();
            }
        }
    }

    private final void u1() {
        if (this.c == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        View v0 = this.findViewById(R.id.invitation_fr);
        y0 v3 = new y0(this);
        ((DrawableTextView) v0).setOnClickListener(v3);
        View v0 = this.findViewById(R.id.rl_invitation);
        z0 v3 = new z0(this);
        ((RelativeLayout) v0).setOnClickListener(v3);
        View v0 = this.findViewById(R.id.rl_bonus);
        a1 v3 = new a1(this);
        ((RelativeLayout) v0).setOnClickListener(v3);
        View v0 = this.findViewById(R.id.input_invitation_code);
        b1 v3 = new b1(this);
        ((DrawableTextView) v0).setOnClickListener(v3);
        if (this.c == 0) {
            t.x("_binding");
        }
        c1 v3 = new c1(this);
        0.toolbar.setOnRightTitleClickListener(v3);
        if (this.c == 0) {
            t.x("_binding");
        } else {
        }
        d1 v1 = new d1(this);
        this.c.tvMyInvitationCode.setOnClickListener(v1);
    }

    private static final void w1(com.kiyo.mobile.ui.me.user.activity.UserInvitationActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("invitation_share");
        j p1 = new j(p0, 0, 2, 0);
        p1.i(p0);
        p1.show();
    }

    public void C2() {
        if (this.b != 0) {
            ToastUtils.u(R.string.message_view_copy_success);
            String v2 = a.a.a();
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            long v3 = ((InvitationPresenter) v3).getCurrentUserId();
            String v0 = this.b.getCode();
            StringBuilder v5 = new StringBuilder();
            v5.append(BaseUrl.INVITATION_CONTENT);
            v5.append("?lang=");
            v5.append(v2);
            v5.append("&uid=");
            v5.append(v3, v4);
            v5.append("&code=");
            v5.append(v0);
            String v0 = v5.toString();
            String v1 = this.getString(R.string.invitation_share_title);
            StringBuilder v2 = new StringBuilder();
            v2.append(v1);
            v2.append("\n");
            v2.append(v0);
            String v0 = v2.toString();
            f.a(v0);
        }
    }

    public void J() {
        k.b(this);
    }

    public void N2(boolean p0) {
        if (this.a != 0) {
            if (p0 != 0) {
                this.a.dismiss();
            } else {
                this.a.b();
            }
        }
    }

    public void W0(com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p0) {
        if (p0 != 0) {
            this.b = p0;
            if (this.c == 0) {
                t.x("_binding");
            }
            String v3 = p0.getBonusTotal();
            0.invitationNum.setText(v3);
            if (this.c == 0) {
                t.x("_binding");
            }
            String v3 = p0.getCode();
            0.tvMyInvitationCode.setText(v3);
            if (this.c == 0) {
                t.x("_binding");
            }
            int v3 = p0.getNumberTotal();
            String v3 = String.valueOf(v3);
            0.invitationP.setText(v3);
            if (this.c == 0) {
                t.x("_binding");
            }
            String v3 = this.getString(R.string.divide_today);
            t.e(v3, "getString(...)");
            String v7 = p0.getBonus();
            new Object[][1][0] = v7;
            Object[] v6 = Arrays.copyOf(new Object[][1], 1);
            String v3 = String.format(v3, v6);
            t.e(v3, "format(format, *args)");
            0.todayInvitationNum.setText(v3);
            if (this.c == 0) {
                t.x("_binding");
            } else {
            }
            String v1 = this.getString(R.string.invitation_persons_today);
            t.e(v1, "getString(...)");
            int p0 = p0.getNumber();
            String p0 = String.valueOf(p0);
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format(v1, p0);
            t.e(p0, "format(format, *args)");
            this.c.todayInvitationP.setText(p0);
        }
    }

    public void c0(com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult p0) {
        a$a.e(this, p0);
    }

    public void e0(java.util.List p0, String p1, String p2) {
        a$a.c(this, p0, p1, p2);
    }

    public void i2() {
        k.c(this);
    }

    public void n3(com.tongdaxing.xchat_core.share.PlatformName p0) {
        t.f(p0, "platform");
        if (this.b != 0) {
            String v2 = a.a.a();
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            long v3 = ((InvitationPresenter) v3).getCurrentUserId();
            String v0 = this.b.getCode();
            StringBuilder v5 = new StringBuilder();
            v5.append(BaseUrl.INVITATION_CONTENT);
            v5.append("?lang=");
            v5.append(v2);
            v5.append("&uid=");
            v5.append(v3, v4);
            v5.append("&code=");
            v5.append(v0);
            String v0 = v5.toString();
            IBaseCore v1 = CoreManager.getCore(IShareCore.class);
            if (((IShareCore) v1) != 0) {
                String v2 = this.getString(R.string.invitation_share_title);
                ((IShareCore) v1).shareInvitationH5(this, p0, v2, v0);
            }
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityUserInvitationBinding p0 = ActivityUserInvitationBinding.inflate(p0);
        t.c(p0);
        this.c = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.u1();
        i p0 = this.getDialogManager();
        p0.y();
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        ((InvitationPresenter) p0).g();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public java.util.List u3() {
        List v0 = a$a.a(this);
        return v0;
    }

    // === Inner / Anonymous Class: UserInvitationActivity$a ===
    // Source file: SourceFile
    public final class UserInvitationActivity$a {
        private UserInvitationActivity$a() {
            super();
        }

        public UserInvitationActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
