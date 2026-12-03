package com.kiyo.mobile.ui.me.setting.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.entity.Language;
import com.juxiao.androidx.international.utils.LanguageUtils;
import com.juxiao.androidx.international.utils.g;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.model.InitModel;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.setting.adapter.LanguageAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.setting.ILanguageClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import q7.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/me/setting/adapter/LanguageAdapter;Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class LanguageActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements q7.c {
    public static final com.kiyo.mobile.ui.me.setting.activity.LanguageActivity$a i;
    private final kotlin.f h;

    static {
        LanguageActivity$a v0 = new LanguageActivity$a(0);
        LanguageActivity.i = v0;
    }

    public LanguageActivity() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LanguageActivity$data$2.INSTANCE);
        this.h = v0;
    }

    public static void d2(com.kiyo.mobile.ui.me.setting.activity.LanguageActivity p0) {
        LanguageActivity.k2(p0);
    }

    private final java.util.List f2() {
        Object v0 = this.h.getValue();
        return ((List) v0);
    }

    private static final void k2(com.kiyo.mobile.ui.me.setting.activity.LanguageActivity p0) {
        t.f(p0, "this$0");
        SplashActivity.m.a(p0);
        p0.finish();
    }

    private final void l2(String p0) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).Z(p0);
    }

    private final void n2() {
        String v0 = g.a(this);
        boolean v1 = StringUtils.isEmpty(v0);
        if (v1 != 0) {
            String v0 = LanguageUtils.j();
        }
        List v1 = this.f2();
        Iterator v1 = v1.iterator();
        boolean v2 = v1.hasNext();
        if (v2 != 0) {
            Object v2 = v1.next();
            String v3 = ((Language) v2).getLanguageCode();
            boolean v3 = Objects.equals(v3, v0);
            ((Language) v2).setSelect(v3);
            // loop back -> :goto_16
        }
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

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        LanguageAdapter v0 = this.h2();
        return v0;
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        b.B(this, p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        t.f(p0, "updateLanguageCode");
        g.b(this, p0);
        Locale p0 = LanguageUtils.g(p0);
        LanguageUtils.k(this, p0);
        CoreManager.notifyClients(ILanguageClient.class, "languageModify", new Object[][0]);
        this.n2();
        List v1 = this.f2();
        int v1 = v1.size();
        ((LanguageAdapter) this.a).notifyItemRangeChanged(0, v1);
        DemoCache.resetSplashImageCount();
        InitModel p0 = InitModel.n();
        p0.y();
        c v0 = new c(this);
        this.g.postDelayed(v0, 200, "languageModify");
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    protected void H1() {
        ((LanguageAdapter) this.a).setOnItemClickListener(this);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    protected void N1() {
        this.n2();
        List v1 = this.f2();
        ((LanguageAdapter) this.a).setNewData(v1);
        ((LanguageAdapter) this.a).disableLoadMoreIfNotFullPage(this.g);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.menu_language);
        t.e(v0, "getString(...)");
        return v0;
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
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

    public boolean W1() {
        return 0;
    }

    public void X1(String p0) {
        b.d(this, p0);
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

    protected com.kiyo.mobile.ui.me.setting.adapter.LanguageAdapter h2() {
        LanguageAdapter v0 = new LanguageAdapter();
        return v0;
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((LanguageAdapter) this.a).getData();
        if (p2 >= 0) {
            int p1 = p0.size();
            if (p2 < p1) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                Object p0 = 0.get(p2);
                if (((Language) p0) != 0) {
                    String p1 = ((Language) p0).getLanguageCode();
                    boolean p1 = StringUtils.isNotEmpty(p1);
                    if (p1 != 0) {
                    }
                    if (((Language) p0) != 0) {
                        String p0 = ((Language) p0).getLanguageCode();
                        t.c(p0);
                        this.l2(p0);
                    }
                }
            }
        }
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        b.u(this, p0);
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    protected boolean t1() {
        return 0;
    }

    protected boolean u1() {
        return 0;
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

    // === Inner / Anonymous Class: LanguageActivity$a ===
    // Source file: SourceFile
    public final class LanguageActivity$a {
        private LanguageActivity$a() {
            super();
        }

        public LanguageActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, LanguageActivity.class);
            p0.startActivity(v0);
        }

    }
}
