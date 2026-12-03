package com.kiyo.mobile.ui.me.user.dialog;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.user.MedalDetailInfo;
import com.tongdaxing.xchat_core.bean.user.MedalInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import h9.h;
import java.util.List;
import kotlin.jvm.internal.t;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class MedalInfoDetailDialog extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements q7.c {
    public static final com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog$a m;
    private com.opensource.svgaplayer.SVGAImageView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private com.juxiao.androidx.widget.DrawableTextView i;
    private android.view.View j;
    private com.tongdaxing.xchat_core.bean.user.MedalInfo k;
    private long l;

    static {
        MedalInfoDetailDialog$a v0 = new MedalInfoDetailDialog$a(0);
        MedalInfoDetailDialog.m = v0;
    }

    public MedalInfoDetailDialog() {
        super();
    }

    public static void c4(com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog p0, android.view.View p1) {
        MedalInfoDetailDialog.d4(p0, p1);
    }

    private static final void d4(com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    protected void R3(android.os.Bundle p0) {
        t.f(p0, "arguments");
        Parcelable v0 = p0.getParcelable("MEDAL_INFO");
        this.k = ((MedalInfo) v0);
        long v0 = p0.getLong("UID");
        this.l = v0;
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        View p1 = p0.findViewById(R.id.iv_medal);
        t.e(p1, "findViewById(...)");
        this.f = ((SVGAImageView) p1);
        View p1 = p0.findViewById(R.id.tv_name);
        t.e(p1, "findViewById(...)");
        this.g = ((TextView) p1);
        View p1 = p0.findViewById(R.id.tv_time);
        t.e(p1, "findViewById(...)");
        this.h = ((TextView) p1);
        View p1 = p0.findViewById(R.id.tv_des);
        t.e(p1, "findViewById(...)");
        this.i = ((DrawableTextView) p1);
        View p0 = p0.findViewById(R.id.root_layout);
        t.e(p0, "findViewById(...)");
        this.j = p0;
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    protected void V3() {
        if (this.k == 0) {
            this.dismiss();
            return;
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).K(this.k, this.l, v3);
    }

    protected int W3() {
        return R.layout.dialog_medal_info;
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    protected void Y3() {
        if (this.j == 0) {
            t.x("rootView");
        }
        d v1 = new d(this);
        0.setOnClickListener(v1);
    }

    protected int a4() {
        return 0;
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    public void onDestroyView() {
        this.onDestroyView();
        if (this.f == 0) {
            t.x("ivMedal");
        }
        SVGAExtKt.loadValue(0, 0, 0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        t.f(p0, "detailInfo");
        if (this.g == 0) {
            t.x("tvName");
        }
        if (this.k != 0) {
            String v2 = this.k.getName();
        } else {
        }
        0.setText(0);
        if (this.i == 0) {
            t.x("dtDesc");
        }
        String v2 = p0.getDetail();
        0.setText(v2);
        if (this.k != 0) {
            int v0 = this.k.getType();
            if (v0 == 1) {
            } else {
            }
            if (0 == 0) {
                long v5 = p0.getTime();
                if (Double.compare(v5, 0) > 0) {
                    AbstractMvpPresenter v0 = this.getMvpPresenter();
                    boolean v0 = ((MinePresenter) v0).isMyself(this.l, v6);
                    if (v0 == 0) {
                    } else {
                        if (this.h == 0) {
                            t.x("tvTime");
                        }
                        0.setVisibility(0);
                        long v5 = p0.getTime();
                        String v5 = TimeUtils.getDateTimeString(v5, v6, "yyyy-MM-dd");
                        new Object[][1][0] = v5;
                        String v0 = this.d.getString(R.string.medal_out_time, new Object[][1]);
                        t.e(v0, "getString(...)");
                        if (this.h == 0) {
                            t.x("tvTime");
                        }
                        0.setText(v0);
                    } else {
                        if (this.h == 0) {
                            t.x("tvTime");
                        }
                        0.setVisibility(4);
                    }
                    String v0 = p0.getVggUrl();
                    boolean v0 = TextUtils.isEmpty(v0);
                    if (v0 != 0) {
                        if (this.f == 0) {
                            t.x("ivMedal");
                        }
                        String p0 = p0.getUrl();
                        h.P(0, p0, 0, 2, 0);
                    } else {
                        if (this.f == 0) {
                            t.x(2);
                        } else {
                        }
                        List v4 = p0.getMedalCustomize();
                        String v5 = p0.getVggUrl();
                        SVGAExtKt.loadValueWithDynamic$default(this.f, v4, v5, 1, 0, 8, 0);
                    }
                }
            }
        }
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    public void w0() {
        b.h(this);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: MedalInfoDetailDialog$a ===
    // Source file: SourceFile
    public final class MedalInfoDetailDialog$a {
        private MedalInfoDetailDialog$a() {
            super();
        }

        public MedalInfoDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.user.dialog.MedalInfoDetailDialog a(long p0, com.tongdaxing.xchat_core.bean.user.MedalInfo p1) {
            Bundle v0 = new Bundle();
            v0.putParcelable("MEDAL_INFO", p2);
            v0.putLong("UID", p0, p1);
            MedalInfoDetailDialog p0 = new MedalInfoDetailDialog();
            p0.setArguments(v0);
            return p0;
        }

    }
}
