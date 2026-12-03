package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.me.user.adapter.InvitationDivisionAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/me/user/adapter/InvitationDivisionAdapter;Lq7/a;Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;>;Lq7/a;Lk5/a;
@b("Lcom/kiyo/mobile/ui/me/presenter/InvitationPresenter;")
public final class InvitationDivisionActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements q7.a, k5.a {
    public static final com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity$a n;
    private androidx.appcompat.widget.AppCompatTextView h;
    private androidx.appcompat.widget.AppCompatTextView i;
    private androidx.appcompat.widget.AppCompatImageView j;
    private com.tongdaxing.xchat_core.bean.invitation.InvitationInfo k;
    private String l;
    private final kotlin.f m;

    static {
        InvitationDivisionActivity$a v0 = new InvitationDivisionActivity$a(0);
        InvitationDivisionActivity.n = v0;
    }

    public InvitationDivisionActivity() {
        super();
        this.l = "";
        InvitationDivisionActivity$mDialogYearMonthDayBuild$2 v0 = new InvitationDivisionActivity$mDialogYearMonthDayBuild$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.m = v0;
    }

    public static void d2(com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity p0, android.view.View p1) {
        InvitationDivisionActivity.k2(p0, p1);
    }

    private final com.jzxiang.pickerview.TimePickerDialog$a f2() {
        Object v0 = this.m.getValue();
        t.e(v0, "getValue(...)");
        return ((TimePickerDialog$a) v0);
    }

    private static final void k2(com.kiyo.mobile.ui.me.user.activity.InvitationDivisionActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        TimePickerDialog$a p1 = p0.f2();
        TimePickerDialog p1 = p1.a();
        FragmentManager p0 = p0.getSupportFragmentManager();
        p1.show(p0, "year_month_day");
    }

    protected int C1() {
        return R.layout.activity_invitation_division;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        InvitationDivisionAdapter v0 = this.h2();
        return v0;
    }

    protected void H1() {
        ((InvitationDivisionAdapter) this.a).setOnItemClickListener(this);
        if (this.j == 0) {
            t.x("ivTime");
        }
        d v1 = new d(this);
        0.setOnClickListener(v1);
    }

    protected void I1() {
        View v0 = this.findViewById(R.id.iv_time);
        t.e(v0, "findViewById(...)");
        this.j = ((AppCompatImageView) v0);
        View v0 = this.findViewById(R.id.bonus_num);
        t.e(v0, "findViewById(...)");
        this.h = ((AppCompatTextView) v0);
        View v0 = this.findViewById(R.id.bonus_num_total);
        t.e(v0, "findViewById(...)");
        this.i = ((AppCompatTextView) v0);
    }

    protected void M1(android.content.Intent p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelableExtra("INVITATION_INFO");
        } else {
        }
        this.k = 0;
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((InvitationPresenter) v0).e(v1, this.l);
    }

    public void N2(boolean p0) {
        a$a.b(this, p0);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((InvitationPresenter) v0).e(v1, this.l);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.bonus_title);
        t.e(v0, "getString(...)");
        return v0;
    }

    public void W0(com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p0) {
        a$a.d(this, p0);
    }

    public void c0(com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult p0) {
        a$a.e(this, p0);
    }

    public void e0(java.util.List p0, String p1, String p2) {
        t.f(p1, "bonusNew");
        t.f(p2, "bonusTotal");
        this.q1(p0);
        if (this.h == 0) {
            t.x("bonusNum");
        }
        0.setText(p1);
        if (this.i == 0) {
            t.x("bonusNumTotal");
        } else {
        }
        "bonusNumTotal".setText(p2);
    }

    protected com.kiyo.mobile.ui.me.user.adapter.InvitationDivisionAdapter h2() {
        InvitationDivisionAdapter v0 = new InvitationDivisionAdapter();
        return v0;
    }

    protected void onDestroy() {
        TimePickerDialog$a v0 = this.f2();
        v0.b(0);
        this.onDestroy();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public java.util.List u3() {
        List v0 = ((InvitationDivisionAdapter) this.a).getData();
        t.e(v0, "getData(...)");
        return v0;
    }

    public void w(com.jzxiang.pickerview.TimePickerDialog p0, long p1) {
        String p0 = TimeUtils.getDateTimeString(p1, p2, "yyyy-MM");
        StringBuilder p1 = new StringBuilder();
        p1.append(p0);
        p1.append("-00");
        String p0 = p1.toString();
        this.l = p0;
        this.U1(1);
        AbstractMvpPresenter p0 = this.getMvpPresenter();
        int p1 = this.w1();
        ((InvitationPresenter) p0).e(p1, this.l);
    }

    // === Inner / Anonymous Class: InvitationDivisionActivity$a ===
    // Source file: SourceFile
    public final class InvitationDivisionActivity$a {
        private InvitationDivisionActivity$a() {
            super();
        }

        public InvitationDivisionActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, com.tongdaxing.xchat_core.bean.invitation.InvitationInfo p1) {
            t.f(p0, "context");
            t.f(p1, "invitationInfo");
            Intent v0 = new Intent(p0, InvitationDivisionActivity.class);
            v0.putExtra("INVITATION_INFO", p1);
            p0.startActivity(v0);
        }

    }
}
