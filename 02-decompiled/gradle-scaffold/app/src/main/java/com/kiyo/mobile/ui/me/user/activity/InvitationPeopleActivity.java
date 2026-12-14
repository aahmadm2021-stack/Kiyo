package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.me.user.adapter.InvitationPeopleAdapter;
import com.kiyo.mobile.ui.widget.dialog.ShareDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.share.PlatformName;
import com.tongdaxing.xchat_core.share.ShareInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.jvm.internal.r;

@lf.b(InvitationPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: getCurrentUserId
 */
public final class InvitationPeopleActivity extends BaseMvpListActivity<InvitationPeopleAdapter, rb.a, InvitationPresenter> implements rb.a, lc.n {
    public static final a l = new a(null);
    private InvitationInfo h;
    private TextView i;
    private TextView j;
    private DrawableTextView k;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context, InvitationInfo invitationInfo) {
            r.h(context, "context");
            r.h(invitationInfo, "invitationInfo");
            Intent intent = new Intent(context, InvitationPeopleActivity.class);
            intent.putExtra("INVITATION_INFO", invitationInfo);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final void A2(InvitationPeopleActivity invitationPeopleActivity, View view) {
        InvitationInfo invitationInfo = invitationPeopleActivity.h;
        if (invitationInfo != null) {
            FirebaseStatisticManager.onFirebaseEvent("invitation_share");
            ShareInfo shareInfo = new ShareInfo();
            shareInfo.text = invitationPeopleActivity.getString(R.string.invitation_share_title);
            String invitationContentUrl = BaseUrl.getInvitationContentUrl();
            String str = com.juxiao.androidx.international.utils.a.a(invitationPeopleActivity) ? "ar" : "en";
            shareInfo.linkUrl = invitationContentUrl + "?lang=" + str + "&uid=" + invitationPeopleActivity.getMvpPresenter().getCurrentUserId() + "&code=" + invitationInfo.getCode();
            ShareDialog shareDialog = new ShareDialog(true, shareInfo);
            shareDialog.X5(invitationPeopleActivity);
            invitationPeopleActivity.showDialogFragment(shareDialog);
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_invitation_people;
    }

    @Override // rb.a
    public void H3(InvitationInfo invitationInfo) {
        rb.a.C٠٠٧٧a.d(this, invitationInfo);
    }

    @Override // rb.a
    public void O4(boolean z) {
        rb.a.C٠٠٧٧a.b(this, z);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((InvitationPeopleAdapter) this.a).setOnItemClickListener(this);
        DrawableTextView drawableTextView = this.k;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.i
                public final void onClick(View view) {
                    InvitationPeopleActivity.A2(this.a, view);
                }
            });
        }
    }

    @Override // lc.n
    public void T2(PlatformName platformName, ShareInfo shareInfo) {
        IShareCore core;
        r.h(platformName, "platform");
        if (shareInfo == null || (core = CoreManager.getCore(IShareCore.class)) == null) {
            return;
        }
        core.shareInfo(this, shareInfo, platformName);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        this.i = findViewById(R.id.invite_num);
        this.k = findViewById(R.id.invitation_fr);
        this.j = findViewById(R.id.invite_num_total);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void d2(Intent intent) {
        this.h = intent != null ? (InvitationInfo) intent.getParcelableExtra("INVITATION_INFO") : null;
    }

    @Override // rb.a
    public void e0(List list, String str, String str2) {
        rb.a.C٠٠٧٧a.c(this, list, str, str2);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().h(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().h(B1());
    }

    @Override // rb.a
    public void h3(InvitationPeopleResult invitationPeopleResult) {
        if (invitationPeopleResult == null) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText("0");
            }
            TextView textView2 = this.j;
            if (textView2 != null) {
                textView2.setText("0");
            }
            r1(null, getString(R.string.invitation_no_data));
            return;
        }
        r1(invitationPeopleResult.getRecordList(), getString(R.string.invitation_no_data));
        TextView textView3 = this.i;
        if (textView3 != null) {
            textView3.setText(String.valueOf(invitationPeopleResult.getInvitationNew()));
        }
        TextView textView4 = this.j;
        if (textView4 != null) {
            textView4.setText(String.valueOf(invitationPeopleResult.getInvitationTotal()));
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.invitation_title);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // rb.a
    public List m2() {
        return rb.a.C٠٠٧٧a.a(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        InvitationPeopleInfo invitationPeopleInfo;
        if (m1() || (invitationPeopleInfo = (InvitationPeopleInfo) ((InvitationPeopleAdapter) this.a).getData().get(i)) == null) {
            return;
        }
        com.kiyo.mobile.utils.h.c(this, invitationPeopleInfo.getUid());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public InvitationPeopleAdapter J1() {
        return new InvitationPeopleAdapter();
    }
}