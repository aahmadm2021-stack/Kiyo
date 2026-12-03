package com.kiyo.mobile.ui.example.lazyFragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.juxiao.androidx.international.widget.viewpager.RtlViewPager;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.databinding.ActivityDebugLazyFragmentBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.t;
import n5.b;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/example/lazyFragment/Hilt_DebugLazyFragmentActivity<Lcom/tongdaxing/erban/databinding/ActivityDebugLazyFragmentBinding;>;
public final class DebugLazyFragmentActivity extends com.kiyo.mobile.ui.example.lazyFragment.Hilt_DebugLazyFragmentActivity {
    public static final com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity$a d;

    static {
        DebugLazyFragmentActivity$a v0 = new DebugLazyFragmentActivity$a(0);
        DebugLazyFragmentActivity.d = v0;
    }

    public DebugLazyFragmentActivity() {
        super();
    }

    public static void o1(com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity p0, android.view.View p1) {
        DebugLazyFragmentActivity.p1(p0, p1);
    }

    private static final void p1(com.kiyo.mobile.ui.example.lazyFragment.DebugLazyFragmentActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    public Class getBindingClass() {
        return ActivityDebugLazyFragmentBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        a v1 = new a(this);
        ((ActivityDebugLazyFragmentBinding) v0).toolbar.setOnBackBtnListener(v1);
        ArrayList v0 = new ArrayList(6);
        RankFirstVisibilityFragment v2 = RankFirstVisibilityFragment.e.a();
        c v4 = c.c.a("DebugLazyFragmentActivity", "1");
        v2.Y3(v4);
        v0.add(v2);
        RankFirstVisibilityFragment v2 = RankFirstVisibilityFragment.e.a();
        c v4 = c.c.a("DebugLazyFragmentActivity", "2");
        v2.Y3(v4);
        v0.add(v2);
        RankFirstVisibilityFragment v2 = RankFirstVisibilityFragment.e.a();
        c v4 = c.c.a("DebugLazyFragmentActivity", "3");
        v2.Y3(v4);
        v0.add(v2);
        RankFirstVisibilityFragment v2 = RankFirstVisibilityFragment.e.a();
        c v4 = c.c.a("DebugLazyFragmentActivity", "4");
        v2.Y3(v4);
        v0.add(v2);
        RankFirstVisibilityFragment v2 = RankFirstVisibilityFragment.e.a();
        c v4 = c.c.a("DebugLazyFragmentActivity", "5");
        v2.Y3(v4);
        v0.add(v2);
        RankFirstVisibilityFragment v1 = RankFirstVisibilityFragment.e.a();
        c v2 = c.c.a("DebugLazyFragmentActivity", "6");
        v1.Y3(v2);
        v0.add(v1);
        a v1 = this.getMBinding();
        FragmentManager v3 = this.getSupportFragmentManager();
        b v2 = new b(v3, v0);
        ((ActivityDebugLazyFragmentBinding) v1).viewPager.setAdapter(v2);
        a v1 = this.getMBinding();
        int v0 = v0.size();
        ((ActivityDebugLazyFragmentBinding) v1).viewPager.setOffscreenPageLimit(v0);
    }

    // === Inner / Anonymous Class: DebugLazyFragmentActivity$a ===
    // Source file: SourceFile
    public final class DebugLazyFragmentActivity$a {
        private DebugLazyFragmentActivity$a() {
            super();
        }

        public DebugLazyFragmentActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, DebugLazyFragmentActivity.class);
            p0.startActivity(v0);
        }

    }
}
