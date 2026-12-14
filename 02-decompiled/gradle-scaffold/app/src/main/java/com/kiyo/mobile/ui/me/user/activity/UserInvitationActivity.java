package com.kiyo.mobile.ui.me.user.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.dialog.ShareDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityUserInvitationBinding;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.r;

@lf.b(InvitationPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class UserInvitationActivity extends BaseMvpActivity<rb.a, InvitationPresenter> implements rb.a, lc.n {
    public static final a d = new a(null);
    private qb.f a;
    private InvitationInfo b;
    private ActivityUserInvitationBinding c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void B1(final UserInvitationActivity userInvitationActivity, View view) {
        if (userInvitationActivity.a == null) {
            userInvitationActivity.a = new qb.f(userInvitationActivity, userInvitationActivity.getString(R.string.input_invitation_code_tip), userInvitationActivity.getString(R.string.ok), new qb.f.a() { // from class: com.kiyo.mobile.ui.me.user.activity.j2
                @Override // qb.f.a
                public final void a(String str) {
                    UserInvitationActivity.C1(this.a, str);
                }
            });
        }
        qb.f fVar = userInvitationActivity.a;
        if (fVar != null) {
            if (fVar.isShowing()) {
                fVar = null;
            }
            if (fVar != null) {
                fVar.show();
            }
        }
    }

    public static final void C1(UserInvitationActivity userInvitationActivity, String str) {
        r.e(str);
        userInvitationActivity.w1(str);
    }

    public static final void H1(UserInvitationActivity userInvitationActivity) {
        CommonWebViewActivity.C.b(userInvitationActivity, BaseUrl.getInvitationRuleUrl() + g6.a.a.a());
    }

    public static final void J1(UserInvitationActivity userInvitationActivity, View view) {
        InvitationInfo invitationInfo = userInvitationActivity.b;
        if (invitationInfo != null) {
            com.blankj.utilcode.util.f.a(invitationInfo.getCode());
            userInvitationActivity.toast(userInvitationActivity.getString(R.string.message_view_copy_success));
        }
    }

    public static final void O1(UserInvitationActivity userInvitationActivity, View view) {
        InvitationInfo invitationInfo = userInvitationActivity.b;
        if (invitationInfo != null) {
            FirebaseStatisticManager.onFirebaseEvent("invitation_share");
            ShareInfo shareInfo = new ShareInfo();
            shareInfo.text = userInvitationActivity.getString(R.string.invitation_share_title);
            String invitationContentUrl = BaseUrl.getInvitationContentUrl();
            String str = com.juxiao.androidx.international.utils.a.a(userInvitationActivity) ? "ar" : "en";
            shareInfo.linkUrl = invitationContentUrl + "?lang=" + str + "&uid=" + userInvitationActivity.getMvpPresenter().getCurrentUserId() + "&code=" + invitationInfo.getCode();
            ShareDialog shareDialog = new ShareDialog(true, shareInfo);
            shareDialog.X5(userInvitationActivity);
            userInvitationActivity.showDialogFragment(shareDialog);
        }
    }

    public static final void Q1(UserInvitationActivity userInvitationActivity, View view) {
        InvitationInfo invitationInfo = userInvitationActivity.b;
        if (invitationInfo != null) {
            InvitationPeopleActivity.l.a(userInvitationActivity, invitationInfo);
        }
    }

    public static final void Y1(UserInvitationActivity userInvitationActivity, View view) {
        InvitationInfo invitationInfo = userInvitationActivity.b;
        if (invitationInfo != null) {
            InvitationDivisionActivity.n.a(userInvitationActivity, invitationInfo);
        }
    }

    private final void w1(String str) {
        if (StringUtils.isNotEmpty(kotlin.text.q.c1(str).toString())) {
            getDialogManager().D();
            getMvpPresenter().d(str);
        } else {
            qb.f fVar = this.a;
            if (fVar != null) {
                fVar.dismiss();
            }
        }
    }

    private final void y1() {
        ActivityUserInvitationBinding activityUserInvitationBinding = this.c;
        ActivityUserInvitationBinding activityUserInvitationBinding2 = null;
        if (activityUserInvitationBinding == null) {
            r.z("_binding");
            activityUserInvitationBinding = null;
        }
        back(activityUserInvitationBinding.toolbar);
        findViewById(R.id.invitation_fr).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.d2
            public final void onClick(View view) {
                UserInvitationActivity.O1(this.a, view);
            }
        });
        findViewById(R.id.rl_invitation).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.e2
            public final void onClick(View view) {
                UserInvitationActivity.Q1(this.a, view);
            }
        });
        findViewById(R.id.rl_bonus).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.f2
            public final void onClick(View view) {
                UserInvitationActivity.Y1(this.a, view);
            }
        });
        findViewById(R.id.input_invitation_code).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.g2
            public final void onClick(View view) {
                UserInvitationActivity.B1(this.a, view);
            }
        });
        ActivityUserInvitationBinding activityUserInvitationBinding3 = this.c;
        if (activityUserInvitationBinding3 == null) {
            r.z("_binding");
            activityUserInvitationBinding3 = null;
        }
        activityUserInvitationBinding3.toolbar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: com.kiyo.mobile.ui.me.user.activity.h2
            public final void a() {
                UserInvitationActivity.H1(this.a);
            }
        });
        ActivityUserInvitationBinding activityUserInvitationBinding4 = this.c;
        if (activityUserInvitationBinding4 == null) {
            r.z("_binding");
        } else {
            activityUserInvitationBinding2 = activityUserInvitationBinding4;
        }
        activityUserInvitationBinding2.tvMyInvitationCode.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.i2
            public final void onClick(View view) {
                UserInvitationActivity.J1(this.a, view);
            }
        });
    }

    @Override // rb.a
    public void H3(InvitationInfo invitationInfo) {
        if (invitationInfo != null) {
            this.b = invitationInfo;
            ActivityUserInvitationBinding activityUserInvitationBinding = this.c;
            ActivityUserInvitationBinding activityUserInvitationBinding2 = null;
            if (activityUserInvitationBinding == null) {
                r.z("_binding");
                activityUserInvitationBinding = null;
            }
            activityUserInvitationBinding.invitationNum.setText(invitationInfo.getBonusTotal());
            ActivityUserInvitationBinding activityUserInvitationBinding3 = this.c;
            if (activityUserInvitationBinding3 == null) {
                r.z("_binding");
                activityUserInvitationBinding3 = null;
            }
            activityUserInvitationBinding3.tvMyInvitationCode.setText(invitationInfo.getCode());
            ActivityUserInvitationBinding activityUserInvitationBinding4 = this.c;
            if (activityUserInvitationBinding4 == null) {
                r.z("_binding");
                activityUserInvitationBinding4 = null;
            }
            activityUserInvitationBinding4.invitationP.setText(String.valueOf(invitationInfo.getNumberTotal()));
            ActivityUserInvitationBinding activityUserInvitationBinding5 = this.c;
            if (activityUserInvitationBinding5 == null) {
                r.z("_binding");
                activityUserInvitationBinding5 = null;
            }
            AppCompatTextView appCompatTextView = activityUserInvitationBinding5.todayInvitationNum;
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.x.a;
            String string = getString(R.string.divide_today);
            r.g(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{invitationInfo.getBonus()}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(str);
            ActivityUserInvitationBinding activityUserInvitationBinding6 = this.c;
            if (activityUserInvitationBinding6 == null) {
                r.z("_binding");
            } else {
                activityUserInvitationBinding2 = activityUserInvitationBinding6;
            }
            AppCompatTextView appCompatTextView2 = activityUserInvitationBinding2.todayInvitationP;
            String string2 = getString(R.string.invitation_persons_today);
            r.g(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(invitationInfo.getNumber())}, 1));
            r.g(str2, "format(...)");
            appCompatTextView2.setText(str2);
        }
    }

    @Override // rb.a
    public void O4(boolean z) {
        qb.f fVar = this.a;
        if (fVar != null) {
            if (z) {
                fVar.dismiss();
            } else {
                fVar.d();
            }
        }
    }

    @Override // lc.n
    public void T2(PlatformName platformName, ShareInfo shareInfo) {
        r.h(platformName, "platform");
        IShareCore core = CoreManager.getCore(IShareCore.class);
        if (core != null) {
            core.shareInfo(this, shareInfo, platformName);
        }
    }

    @Override // rb.a
    public void e0(List list, String str, String str2) {
        rb.a.C٠٠٧٧a.c(this, list, str, str2);
    }

    @Override // rb.a
    public void h3(InvitationPeopleResult invitationPeopleResult) {
        rb.a.C٠٠٧٧a.e(this, invitationPeopleResult);
    }

    @Override // rb.a
    public List m2() {
        return rb.a.C٠٠٧٧a.a(this);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityUserInvitationBinding activityUserInvitationBindingInflate = ActivityUserInvitationBinding.inflate(getLayoutInflater());
        this.c = activityUserInvitationBindingInflate;
        setContentView(activityUserInvitationBindingInflate.getRoot());
        y1();
        getDialogManager().D();
        getMvpPresenter().i();
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}