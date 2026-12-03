package com.kiyo.mobile.ui.example.lottie;

import android.app.Activity;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.l;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.presenter.home.a;
import com.tongdaxing.erban.databinding.ActivityDebugPlayLottieBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import java.util.ArrayList;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/example/lottie/Hilt_LottiePlayActivity<Lcom/tongdaxing/erban/databinding/ActivityDebugPlayLottieBinding;>;Lcom/kiyo/mobile/presenter/home/IHomeView;
public final class LottiePlayActivity extends com.kiyo.mobile.ui.example.lottie.Hilt_LottiePlayActivity implements com.kiyo.mobile.presenter.home.IHomeView {
    public static final com.kiyo.mobile.ui.example.lottie.LottiePlayActivity$a g;
    private int d;
    private int e;
    private final java.util.ArrayList f;

    static {
        LottiePlayActivity$a v0 = new LottiePlayActivity$a(0);
        LottiePlayActivity.g = v0;
    }

    public LottiePlayActivity() {
        super();
        this.d = 1;
        Integer v3 = Integer.valueOf(5);
        new Integer[][10][0] = v3;
        Integer v3 = Integer.valueOf(15);
        new Integer[][10][1] = v3;
        Integer v0 = Integer.valueOf(25);
        new Integer[][10][2] = v0;
        Integer v0 = Integer.valueOf(35);
        new Integer[][10][3] = v0;
        Integer v0 = Integer.valueOf(45);
        new Integer[][10][4] = v0;
        Integer v0 = Integer.valueOf(60);
        new Integer[][10][5] = v0;
        Integer v0 = Integer.valueOf(70);
        new Integer[][10][6] = v0;
        Integer v0 = Integer.valueOf(80);
        new Integer[][10][7] = v0;
        Integer v0 = Integer.valueOf(90);
        new Integer[][10][8] = v0;
        Integer v0 = Integer.valueOf(100);
        new Integer[][10][9] = v0;
        ArrayList v0 = s.f(new Integer[][10]);
        this.f = v0;
    }

    private static final void C1(Throwable p0) {
        String p0 = p0.getMessage();
        StringBuilder v0 = new StringBuilder();
        v0.append("LuckyPoundView --> startEggAnimation error : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("DebugToolActivity", p0);
    }

    public static void o1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, com.airbnb.lottie.d p1) {
        LottiePlayActivity.w1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, android.view.View p1) {
        LottiePlayActivity.s1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, android.view.View p1) {
        LottiePlayActivity.t1(p0, p1);
    }

    public static void r1(Throwable p0) {
        LottiePlayActivity.C1(p0);
    }

    private static final void s1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private static final void t1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.e >= 9) {
            if (p0.d >= 7) {
                p0.d = 1;
            } else {
                p0.d = (p0.d + 1);
            }
            p0.e = 0;
            p0.u1();
        } else {
            p0.e = (0 + 1);
            p0.u1();
        }
    }

    private final void u1() {
        Object v1 = this.f.get(this.e);
        StringBuilder v2 = new StringBuilder();
        v2.append("luckyPound/level_");
        v2.append(this.d);
        v2.append("_");
        v2.append(v1);
        v2.append(".json");
        String v0 = v2.toString();
        l v0 = e.d(this, v0);
        c v1 = new c(this);
        l v0 = v0.f(v1);
        d v1 = new d();
        v0.e(v1);
    }

    private static final void w1(com.kiyo.mobile.ui.example.lottie.LottiePlayActivity p0, com.airbnb.lottie.d p1) {
        t.f(p0, "this$0");
        a v0 = p0.getMBinding();
        ((ActivityDebugPlayLottieBinding) v0).lottie.setComposition(p1);
        a p1 = p0.getMBinding();
        float p1 = ((ActivityDebugPlayLottieBinding) p1).lottie.getProgress();
        if (Double.compare(p1, 1065353216) == 0) {
        } else {
        }
        if (0 != 0) {
            a p1 = p0.getMBinding();
            ((ActivityDebugPlayLottieBinding) p1).lottie.setProgress(0);
        }
        a p0 = p0.getMBinding();
        ((ActivityDebugPlayLottieBinding) p0).lottie.m();
    }

    public Class getBindingClass() {
        return ActivityDebugPlayLottieBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        a v1 = new a(this);
        ((ActivityDebugPlayLottieBinding) v0).toolbar.setOnBackBtnListener(v1);
        this.u1();
        a v0 = this.getMBinding();
        b v1 = new b(this);
        ((ActivityDebugPlayLottieBinding) v0).showGiftView.setOnClickListener(v1);
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        a.c(this, p0);
    }

    public void onGetTagVideoRoomListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: LottiePlayActivity$a ===
    // Source file: SourceFile
    public final class LottiePlayActivity$a {
        private LottiePlayActivity$a() {
            super();
        }

        public LottiePlayActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
