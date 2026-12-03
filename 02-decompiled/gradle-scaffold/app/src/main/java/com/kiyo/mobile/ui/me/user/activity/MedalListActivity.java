package com.kiyo.mobile.ui.me.user.activity;

import a8.c;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.p0;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.g;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.me.user.adapter.c;
import com.kiyo.mobile.ui.me.user.fragment.MedalListFragment;
import com.kiyo.mobile.ui.me.user.widget.MedalWearView;
import com.kiyo.mobile.ui.me.viewmodels.MedalViewModel;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.tongdaxing.erban.databinding.ActivityMedalListBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.mvi.base.BaseViewModel;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import d8.b;
import e9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.c;
import kotlin.v;
import n5.c;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/user/activity/Hilt_MedalListActivity<Lcom/tongdaxing/erban/databinding/ActivityMedalListBinding;>;Lcom/kiyo/mobile/ui/me/user/adapter/c$b;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class MedalListActivity extends com.kiyo.mobile.ui.me.user.activity.Hilt_MedalListActivity implements com.kiyo.mobile.ui.me.user.adapter.c$b {
    public static final com.kiyo.mobile.ui.me.user.activity.MedalListActivity$a h;
    private final kotlin.f d;
    private final kotlin.f e;
    private com.tongdaxing.xchat_core.bean.user.UserInfo f;
    private final java.util.List g;

    static {
        MedalListActivity$a v0 = new MedalListActivity$a(0);
        MedalListActivity.h = v0;
    }

    public MedalListActivity() {
        super();
        MedalListActivity$operatorUid$2 v0 = new MedalListActivity$operatorUid$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.d = v0;
        MedalListActivity$special$$inlined$viewModels$default$1 v0 = new MedalListActivity$special$$inlined$viewModels$default$1(this);
        c v2 = w.b(MedalViewModel.class);
        MedalListActivity$special$$inlined$viewModels$default$2 v3 = new MedalListActivity$special$$inlined$viewModels$default$2(this);
        MedalListActivity$special$$inlined$viewModels$default$3 v4 = new MedalListActivity$special$$inlined$viewModels$default$3(0, this);
        p0 v1 = new p0(v2, v3, v0, v4);
        this.e = v1;
        ArrayList v0 = new ArrayList(2);
        this.g = v0;
    }

    private final void C1(boolean p0) {
        a v0 = this.getMBinding();
        ((ActivityMedalListBinding) v0).medalWearView.l(p0);
        a v0 = this.getMBinding();
        if (p0 != 0) {
        } else {
        }
        String v1 = this.getString(R.string.up_medal);
        ((ActivityMedalListBinding) v0).tvWear.setText(v1);
        a v0 = this.getMBinding();
        if (p0 != 0) {
        } else {
        }
        int p0 = g.a(R.color.white_alpha_70);
        ((ActivityMedalListBinding) v0).tvWear.i(p0);
    }

    public static void o1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0) {
        MedalListActivity.u1(p0);
    }

    public static void p1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0, android.view.View p1) {
        MedalListActivity.w1(p0, p1);
    }

    public static final com.tongdaxing.erban.databinding.ActivityMedalListBinding q1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0) {
        a p0 = p0.getMBinding();
        return ((ActivityMedalListBinding) p0);
    }

    public static final void r1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0, boolean p1) {
        p0.C1(p1);
    }

    private final long s1() {
        Object v0 = this.d.getValue();
        long v0 = ((Number) v0).longValue();
        return v0;
    }

    private final com.kiyo.mobile.ui.me.viewmodels.MedalViewModel t1() {
        Object v0 = this.e.getValue();
        return ((MedalViewModel) v0);
    }

    private static final void u1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0) {
        t.f(p0, "this$0");
        CommonWebViewActivity.x.b(p0, BaseUrl.BADGE_RULE);
    }

    private static final void w1(com.kiyo.mobile.ui.me.user.activity.MedalListActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        MedalViewModel p0 = p0.t1();
        p0.r();
    }

    public void a(int p0) {
        a v0 = this.getMBinding();
        ((ActivityMedalListBinding) v0).viewPager.setCurrentItem(p0, 1);
    }

    public boolean blackStatusBar() {
        return 0;
    }

    public Class getBindingClass() {
        return ActivityMedalListBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        t.e(((ActivityMedalListBinding) v0).toolbar, "toolbar");
        this.back(((ActivityMedalListBinding) v0).toolbar);
        a v0 = this.getMBinding();
        f v1 = new f(this);
        ((ActivityMedalListBinding) v0).toolbar.setOnRightImgBtnClickListener(v1);
        ArrayList v0 = new ArrayList(2);
        String v3 = this.getString(R.string.medal_type_1);
        TabInfo v2 = new TabInfo(1, v3);
        v0.add(v2);
        String v3 = this.getString(R.string.medal_type_2);
        TabInfo v2 = new TabInfo(2, v3);
        v0.add(v2);
        long v5 = this.s1();
        MedalListFragment v5 = MedalListFragment.j.a(1, v5, v6);
        this.g.add(v5);
        long v5 = this.s1();
        MedalListFragment v3 = MedalListFragment.j.a(2, v5, v6);
        this.g.add(v3);
        c v2 = new c(v0);
        v2.j(this);
        b v0 = new b(this);
        v0.setAdapter(v2);
        v0.setAdjustMode(1);
        a v2 = this.getMBinding();
        ((ActivityMedalListBinding) v2).tabIndicator.setNavigator(v0);
        a v0 = this.getMBinding();
        FragmentManager v3 = this.getSupportFragmentManager();
        c v2 = new c(v3, this.g);
        ((ActivityMedalListBinding) v0).viewPager.setAdapter(v2);
        a v0 = this.getMBinding();
        ((ActivityMedalListBinding) v0).viewPager.setOffscreenPageLimit(2);
        a v0 = this.getMBinding();
        a v1 = this.getMBinding();
        c.a(((ActivityMedalListBinding) v0).tabIndicator, ((ActivityMedalListBinding) v1).viewPager);
        MedalViewModel v0 = this.t1();
        long v1 = this.s1();
        boolean v0 = v0.isMyself(v1, v2);
        if (v0 != 0) {
            a v0 = this.getMBinding();
            ((ActivityMedalListBinding) v0).groupWear.setVisibility(0);
            IBaseCore v1 = CoreManager.getCore(IUserCore.class);
            if (((IUserCore) v1) != 0) {
                long v5 = this.s1();
                UserInfo v1 = ((IUserCore) v1).getCacheUserInfoByUid(v5, v6, 1);
            } else {
            }
            this.f = 0;
            if (0 != 0) {
                a v2 = this.getMBinding();
                String v1 = 0.getAvatar();
                ((ActivityMedalListBinding) v2).medalWearView.setAvatar(v1);
            }
            if (v.a == 0) {
                IBaseCore v0 = CoreManager.getCore(IUserCore.class);
                long v1 = this.s1();
                ((IUserCore) v0).requestUserInfo(v1, v.a);
            }
            a v0 = this.getMBinding();
            g v1 = new g(this);
            ((ActivityMedalListBinding) v0).tvWear.setOnClickListener(v1);
            MedalViewModel v0 = this.t1();
            LiveData v0 = v0.m();
            MedalListActivity$initiate$$inlined$observer$1 v1 = new MedalListActivity$initiate$$inlined$observer$1(this);
            ActivityExtKt$a v2 = new ActivityExtKt$a(v1);
            v0.h(this, v2);
            MedalViewModel v0 = this.t1();
            LiveData v0 = v0.h();
            MedalListActivity$initiate$$inlined$observer$2 v1 = new MedalListActivity$initiate$$inlined$observer$2(this);
            ActivityExtKt$a v2 = new ActivityExtKt$a(v1);
            v0.h(this, v2);
            MedalViewModel v0 = this.t1();
            LiveData v0 = v0.n();
            MedalListActivity$initiate$$inlined$observer$3 v1 = new MedalListActivity$initiate$$inlined$observer$3(this);
            ActivityExtKt$a v2 = new ActivityExtKt$a(v1);
            v0.h(this, v2);
        } else {
            a v0 = this.getMBinding();
            ((ActivityMedalListBinding) v0).groupWear.setVisibility(8);
        }
        MedalViewModel v0 = this.t1();
        LiveData v0 = v0.j();
        MedalListActivity$initiate$$inlined$observeUiState$1 v1 = new MedalListActivity$initiate$$inlined$observeUiState$1(this);
        ActivityExtKt$a v2 = new ActivityExtKt$a(v1);
        v0.h(this, v2);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/user/IUserClient;")
    public final void onRequestUserInfo(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        if (p0 != 0) {
            long v0 = p0.getUid();
            long v2 = this.s1();
            if (Double.compare(v0, v2) == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                a v0 = this.getMBinding();
                String p0 = 0.getAvatar();
                ((ActivityMedalListBinding) v0).medalWearView.setAvatar(p0);
            }
        }
    }

    // === Inner / Anonymous Class: MedalListActivity$a ===
    // Source file: SourceFile
    public final class MedalListActivity$a {
        private MedalListActivity$a() {
            super();
        }

        public MedalListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0, long p1) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, MedalListActivity.class);
            v0.putExtra("UID", p1, p2);
            p0.startActivity(v0);
        }

    }
}
