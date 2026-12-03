package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.me.user.adapter.InvitationPeopleAdapter;
import com.kiyo.mobile.ui.widget.dialog.j;
import com.kiyo.mobile.ui.widget.dialog.k;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.jvm.internal.t;
import kotlin.v;
import w4.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/me/user/adapter/InvitationPeopleAdapter;Lq7/a;Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;>;Lq7/a;Lcom/kiyo/mobile/ui/widget/dialog/l;
@b("Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;")
public final class InvitationPeopleActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements q7.a, com.kiyo.mobile.ui.widget.dialog.l {
    public static final com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity$a l;
    private com.tongdaxing.xchat_core.bean.invitation.InvitationInfo h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private com.juxiao.androidx.widget.DrawableTextView k;

    static {
        InvitationPeopleActivity$a v0 = new InvitationPeopleActivity$a(0);
        InvitationPeopleActivity.l = v0;
    }

    public InvitationPeopleActivity() {
        super();
    }

    public static void d2(com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity p0, android.view.View p1) {
        InvitationPeopleActivity.h2(p0, p1);
    }

    private static final void h2(com.kiyo.mobile.ui.me.user.activity.InvitationPeopleActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        b.c("invitation_share");
        j p1 = new j(p0, 0, 2, 0);
        p1.i(p0);
        p1.show();
    }

    protected int C1() {
        return R.layout.activity_invitation_people;
    }

    public void C2() {
        if (this.h != 0) {
            ToastUtils.u(R.string.message_view_copy_success);
            String v2 = a.a.a();
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            long v3 = ((InvitationPresenter) v3).getCurrentUserId();
            String v0 = this.h.getCode();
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

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        InvitationPeopleAdapter v0 = this.f2();
        return v0;
    }

    protected void H1() {
        ((InvitationPeopleAdapter) this.a).setOnItemClickListener(this);
        if (this.k != 0) {
            e v1 = new e(this);
            this.k.setOnClickListener(v1);
        }
    }

    protected void I1() {
        View v0 = this.findViewById(R.id.invite_num);
        this.i = ((TextView) v0);
        View v0 = this.findViewById(R.id.invitation_fr);
        this.k = ((DrawableTextView) v0);
        View v0 = this.findViewById(R.id.invite_num_total);
        this.j = ((TextView) v0);
    }

    public void J() {
        k.b(this);
    }

    protected void M1(android.content.Intent p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelableExtra("INVITATION_INFO");
        } else {
        }
        this.h = 0;
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((InvitationPresenter) v0).f(v1);
    }

    public void N2(boolean p0) {
        a$a.b(this, p0);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((InvitationPresenter) v0).f(v1);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.invitation_title);
        t.e(v0, "getString(...)");
        return v0;
    }

    public void W0(com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p0) {
        a$a.d(this, p0);
    }

    public void c0(com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult p0) {
        if (p0 != 0) {
            List v2 = p0.getRecordList();
            String v3 = this.getString(R.string.invitation_no_data);
            this.r1(v2, v3);
            if (this.i == 0) {
            } else {
                int v3 = p0.getInvitationNew();
                String v3 = String.valueOf(v3);
                this.i.setText(v3);
            }
            if (this.j == 0) {
            } else {
                int p0 = p0.getInvitationTotal();
                String p0 = String.valueOf(p0);
                this.j.setText(p0);
            }
        } else {
        }
        if (0 == 0) {
            if (this.i == 0) {
            } else {
                this.i.setText("0");
            }
            if (this.j == 0) {
            } else {
                this.j.setText("0");
            }
            String p0 = this.getString(R.string.invitation_no_data);
            this.r1(0, p0);
        }
    }

    public void e0(java.util.List p0, String p1, String p2) {
        a$a.c(this, p0, p1, p2);
    }

    protected com.kiyo.mobile.ui.me.user.adapter.InvitationPeopleAdapter f2() {
        InvitationPeopleAdapter v0 = new InvitationPeopleAdapter();
        return v0;
    }

    public void i2() {
        k.c(this);
    }

    public void n3(com.tongdaxing.xchat_core.share.PlatformName p0) {
        t.f(p0, "platform");
        if (this.h != 0) {
            boolean v2 = f.a(this);
            if (v2 != 0) {
            } else {
            }
            AbstractMvpPresenter v3 = this.getMvpPresenter();
            long v3 = ((InvitationPresenter) v3).getCurrentUserId();
            String v0 = this.h.getCode();
            StringBuilder v5 = new StringBuilder();
            v5.append(BaseUrl.INVITATION_CONTENT);
            v5.append("?lang=");
            v5.append("en");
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

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((InvitationPeopleAdapter) this.a).getData();
        Object p0 = p0.get(p2);
        if (((InvitationPeopleInfo) p0) != 0) {
            long v0 = ((InvitationPeopleInfo) p0).getUid();
            UserInfoActivity.l.a(this, v0, v1);
        }
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public java.util.List u3() {
        List v0 = a$a.a(this);
        return v0;
    }

    // === Inner / Anonymous Class: InvitationPeopleActivity$a ===
    // Source file: SourceFile
    public final class InvitationPeopleActivity$a {
        private InvitationPeopleActivity$a() {
            super();
        }

        public InvitationPeopleActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p1) {
            t.f(p0, "context");
            t.f(p1, "invitationInfo");
            Intent v0 = new Intent(p0, InvitationPeopleActivity.class);
            v0.putExtra("INVITATION_INFO", p1);
            p0.startActivity(v0);
        }

    }
}
