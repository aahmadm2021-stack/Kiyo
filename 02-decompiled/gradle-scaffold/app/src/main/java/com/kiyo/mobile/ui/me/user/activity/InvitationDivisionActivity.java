package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.jzxiang.pickerview.TimePickerDialog;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.ui.me.presenter.InvitationPresenter;
import com.kiyo.mobile.ui.me.user.adapter.InvitationDivisionAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.invitation.InvitationInfo;
import com.tongdaxing.xchat_core.bean.invitation.InvitationPeopleResult;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;

@lf.b(InvitationPresenter.class)
public final class InvitationDivisionActivity extends BaseMvpListActivity<InvitationDivisionAdapter, rb.a, InvitationPresenter> implements rb.a, s6.a {
    public static final a n = new a(null);
    private AppCompatTextView h;
    private AppCompatTextView i;
    private AppCompatImageView j;
    private InvitationInfo k;
    private String l = "";
    private final kotlin.f m = kotlin.g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.h
        public final Object invoke() {
            return InvitationDivisionActivity.L2(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context, InvitationInfo invitationInfo) {
            r.h(context, "context");
            r.h(invitationInfo, "invitationInfo");
            Intent intent = new Intent(context, InvitationDivisionActivity.class);
            intent.putExtra("INVITATION_INFO", invitationInfo);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final TimePickerDialog.a A2() {
        Object value = this.m.getValue();
        r.g(value, "getValue(...)");
        return (TimePickerDialog.a) value;
    }

    public static final void J2(InvitationDivisionActivity invitationDivisionActivity, View view) {
        invitationDivisionActivity.A2().a().show(invitationDivisionActivity.getSupportFragmentManager(), "year_month_day");
    }

    public static final TimePickerDialog.a L2(InvitationDivisionActivity invitationDivisionActivity) {
        return ka.a.a(invitationDivisionActivity).b(invitationDivisionActivity);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public InvitationDivisionAdapter J1() {
        return new InvitationDivisionAdapter();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_invitation_division;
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
        this.a.setOnItemClickListener(this);
        View view = this.j;
        if (view == null) {
            r.z("ivTime");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.g
            public final void onClick(View view2) {
                InvitationDivisionActivity.J2(this.a, view2);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        this.j = findViewById(R.id.iv_time);
        this.h = findViewById(R.id.bonus_num);
        this.i = findViewById(R.id.bonus_num_total);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void d2(Intent intent) {
        this.k = intent != null ? (InvitationInfo) intent.getParcelableExtra("INVITATION_INFO") : null;
    }

    @Override // rb.a
    public void e0(List list, String str, String str2) {
        r.h(str, "bonusNew");
        r.h(str2, "bonusTotal");
        n1(list);
        TextView textView = this.h;
        TextView textView2 = null;
        if (textView == null) {
            r.z("bonusNum");
            textView = null;
        }
        textView.setText(str);
        TextView textView3 = this.i;
        if (textView3 == null) {
            r.z("bonusNumTotal");
        } else {
            textView2 = textView3;
        }
        textView2.setText(str2);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().g(B1(), this.l);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().g(B1(), this.l);
    }

    @Override // rb.a
    public void h3(InvitationPeopleResult invitationPeopleResult) {
        rb.a.C٠٠٧٧a.e(this, invitationPeopleResult);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.bonus_title);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // rb.a
    public List m2() {
        List data = this.a.getData();
        r.g(data, "getData(...)");
        return data;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void onDestroy() {
        A2().b(null);
        super.onDestroy();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // s6.a
    public void v(TimePickerDialog timePickerDialog, long j) {
        this.l = TimeUtils.getDateTimeString(j, "yyyy-MM") + "-00";
        n2(1);
        getMvpPresenter().g(B1(), this.l);
    }
}