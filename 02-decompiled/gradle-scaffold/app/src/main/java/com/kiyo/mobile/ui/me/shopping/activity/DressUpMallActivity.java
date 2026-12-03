package com.kiyo.mobile.ui.me.shopping.activity;

import a8.c;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.ui.home.adpater.c;
import com.kiyo.mobile.ui.me.shopping.dialog.UseRulesDialog;
import com.kiyo.mobile.ui.widget.WearPreviewView;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.ActivityDressUpMallBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import d8.b;
import e9.b;
import f9.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;
import n5.a;
import p7.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lp7/b;Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;>;Lp7/b;Lcom/kiyo/mobile/ui/home/adpater/c$a;Ln7/d;
@b("Lcom/kiyo/mobile/presenter/shopping/DressUpPresenter;")
public final class DressUpMallActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements p7.b, com.kiyo.mobile.ui.home.adpater.c$a, n7.d {
    public static final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity$a g;
    private final kotlin.f a;
    private boolean b;
    private com.tongdaxing.xchat_core.bean.user.UserInfo c;
    private final kotlin.f d;
    private final kotlin.f e;
    private final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity$b f;

    static {
        DressUpMallActivity$a v0 = new DressUpMallActivity$a(0);
        DressUpMallActivity.g = v0;
    }

    public DressUpMallActivity() {
        super();
        DressUpMallActivity$special$$inlined$binding$1 v0 = new DressUpMallActivity$special$$inlined$binding$1(this);
        f v0 = g.b(v0);
        this.a = v0;
        DressUpMallActivity$tabs$2 v0 = new DressUpMallActivity$tabs$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.d = v0;
        DressUpMallActivity$fragments$2 v0 = new DressUpMallActivity$fragments$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.e = v0;
        DressUpMallActivity$b v0 = new DressUpMallActivity$b(this);
        this.f = v0;
    }

    private final void initiate() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
        if (v0 != 0) {
            ActivityDressUpMallBinding v1 = this.r1();
            v1.hwIv.setupWearPreviewView(v0);
        } else {
        }
        this.c = 0;
        ActivityDressUpMallBinding v0 = this.r1();
        a v1 = new a(this);
        v0.ivMy.setOnClickListener(v1);
        ActivityDressUpMallBinding v0 = this.r1();
        b v1 = new b(this);
        v0.ivRules.setOnClickListener(v1);
        ActivityDressUpMallBinding v0 = this.r1();
        b v1 = new b(this);
        List v3 = this.s1();
        c v2 = new c(v3);
        Typeface v4 = Typeface.defaultFromStyle(1);
        v2.s(v4);
        v2.p(this);
        v2.q(R.color.mm_theme);
        v2.r(18);
        v2.j(R.color.mm_theme);
        v1.setAdapter(v2);
        v1.setAdjustMode(1);
        v0.miDressType.setNavigator(v1);
        ActivityDressUpMallBinding v0 = this.r1();
        FragmentManager v2 = this.getSupportFragmentManager();
        List v3 = this.q1();
        a v1 = new a(v2, v3);
        v0.vpShop.setAdapter(v1);
        List v1 = this.q1();
        int v1 = v1.size();
        v0.vpShop.setOffscreenPageLimit(v1);
        ActivityDressUpMallBinding v0 = this.r1();
        ActivityDressUpMallBinding v1 = this.r1();
        c.a(v0.miDressType, v1.vpShop);
        ActivityDressUpMallBinding v0 = this.r1();
        DressUpMallActivity$c v1 = new DressUpMallActivity$c(this);
        v0.svgaImageview.setCallback(v1);
        ActivityDressUpMallBinding v0 = this.r1();
        this.back(v0.toolbar);
    }

    public static void l1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0, android.view.View p1) {
        DressUpMallActivity.u1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0, android.view.View p1) {
        DressUpMallActivity.t1(p0, p1);
    }

    public static final com.tongdaxing.erban.databinding.ActivityDressUpMallBinding o1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0) {
        ActivityDressUpMallBinding p0 = p0.r1();
        return p0;
    }

    public static final void p1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0, boolean p1) {
        p0.b = p1;
    }

    private final java.util.List q1() {
        Object v0 = this.e.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.ActivityDressUpMallBinding r1() {
        Object v0 = this.a.getValue();
        return ((ActivityDressUpMallBinding) v0);
    }

    private final java.util.List s1() {
        Object v0 = this.d.getValue();
        return ((List) v0);
    }

    private static final void t1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        DressUpMallBackpackActivity.f.a(p0);
    }

    private static final void u1(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        UseRulesDialog p1 = UseRulesDialog.S3();
        p0.showDialogFragment(p1);
    }

    public void V2(int p0) {
        a.b(this, p0);
    }

    public void a(int p0) {
        ActivityDressUpMallBinding v0 = this.r1();
        v0.vpShop.setCurrentItem(p0);
    }

    public void k0(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        t.f(p0, "dressUpInfo");
        if (this.b == 0) {
            String v0 = p0.getVggUrl();
            boolean v0 = StringUtils.isEmpty(v0);
            if (v0 != 0) {
            } else {
                this.b = 1;
                String p0 = p0.getVggUrl();
                String p0 = DESUtils.DESAndBase64DecryptByCar(p0);
                if (p0 != 0) {
                    SVGAParserManager.decodeFromURL$default(p0, this.f, 0, 4, 0);
                }
                if (v.a == 0) {
                    this.toast("decode car url is error.");
                    this.b = 0;
                }
                return;
            }
        }
        this.toast(R.string.txt_dress_up_car_try);
    }

    public void m0(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        t.f(p0, "dressUpInfo");
        ActivityDressUpMallBinding v0 = this.r1();
        v0.hwIv.setupWearPreviewView(p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.initiate();
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void z2(java.util.List p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1, int p2, boolean p3) {
        a.a(this, p0, p1, p2, p3);
    }

    // === Inner / Anonymous Class: DressUpMallActivity$a ===
    // Source file: SourceFile
    public final class DressUpMallActivity$a {
        private DressUpMallActivity$a() {
            super();
        }

        public DressUpMallActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, DressUpMallActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: DressUpMallActivity$b ===
    // Source file: SourceFile
    public final class DressUpMallActivity$b implements com.opensource.svgaplayer.SVGAParser$c {
        final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity a;

        DressUpMallActivity$b(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0) {
            this.a = p0;
            super();
        }

        public void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0) {
            t.f(p0, "videoItem");
            ActivityDressUpMallBinding v0 = DressUpMallActivity.o1(this.a);
            c.n(v0.svgaImageview);
            v0.svgaImageview.setVideoItem(p0);
            v0.svgaImageview.w();
        }

        public void onError() {
            LogUtil.d("SVGAImageView loadValue", "error");
            DressUpMallActivity.p1(this.a, 0);
            ActivityDressUpMallBinding v0 = DressUpMallActivity.o1(this.a);
            v0.svgaImageview.setVisibility(8);
            v0.svgaImageview.setVideoItem(0);
            v0.svgaImageview.k();
            v0.svgaImageview.B();
            v0.svgaImageview.clearAnimation();
        }

    }

    // === Inner / Anonymous Class: DressUpMallActivity$c ===
    // Source file: SourceFile
    public final class DressUpMallActivity$c implements com.opensource.svgaplayer.b {
        final com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity a;

        DressUpMallActivity$c(com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity p0) {
            this.a = p0;
            super();
        }

        public void a() {
            ActivityDressUpMallBinding v0 = DressUpMallActivity.o1(this.a);
            c.i(v0.svgaImageview);
            v0.svgaImageview.setVideoItem(0);
            v0.svgaImageview.B();
            v0.svgaImageview.clearAnimation();
            DressUpMallActivity.p1(this.a, 0);
        }

        public void b(int p0, double p1) {
            return;
        }

        public void c() {
            return;
        }

        public void onPause() {
            return;
        }

    }
}
