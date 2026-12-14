package com.kiyo.mobile.ui.example.lottie;

import android.view.View;
import com.airbnb.lottie.e;
import com.airbnb.lottie.h;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.tongdaxing.erban.databinding.ActivityDebugPlayLottieBinding;
import java.util.ArrayList;
import kotlin.collections.u;
import kotlin.jvm.internal.k;

public final class LottiePlayActivity extends Hilt_LottiePlayActivity<ActivityDebugPlayLottieBinding> implements IHomeView {
    public static final a h = new a(null);
    private int f;
    private int e = 1;
    private final ArrayList g = u.h(new Integer[]{5, 15, 25, 35, 45, 60, 70, 80, 90, 100});

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void B1(Throwable th) {
        LogUtil.i("DebugToolActivity", "LuckyPoundView --> startEggAnimation error : " + th.getMessage());
    }

    public static final void r1(LottiePlayActivity lottiePlayActivity, View view) {
        lottiePlayActivity.finish();
    }

    public static final void s1(LottiePlayActivity lottiePlayActivity, View view) {
        int i = lottiePlayActivity.f;
        if (i < 9) {
            lottiePlayActivity.f = i + 1;
            lottiePlayActivity.w1();
            return;
        }
        int i2 = lottiePlayActivity.e;
        if (i2 >= 7) {
            lottiePlayActivity.e = 1;
        } else {
            lottiePlayActivity.e = i2 + 1;
        }
        lottiePlayActivity.f = 0;
        lottiePlayActivity.w1();
    }

    private final void w1() {
        e.d(this, "luckyPound/level_" + this.e + "_" + this.g.get(this.f) + ".json").f(new h() { // from class: com.kiyo.mobile.ui.example.lottie.c
            public final void onResult(Object obj) {
                LottiePlayActivity.y1(this.a, (com.airbnb.lottie.d) obj);
            }
        }).e(new h() { // from class: com.kiyo.mobile.ui.example.lottie.d
            public final void onResult(Object obj) {
                LottiePlayActivity.B1((Throwable) obj);
            }
        });
    }

    public static final void y1(LottiePlayActivity lottiePlayActivity, com.airbnb.lottie.d dVar) {
        lottiePlayActivity.getMBinding().lottie.setComposition(dVar);
        if (lottiePlayActivity.getMBinding().lottie.getProgress() == 1.0f) {
            lottiePlayActivity.getMBinding().lottie.setProgress(0.0f);
        }
        lottiePlayActivity.getMBinding().lottie.m();
    }

    public Class getBindingClass() {
        return ActivityDebugPlayLottieBinding.class;
    }

    public void initiate() {
        getMBinding().toolbar.setOnBackBtnListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.lottie.a
            public final void onClick(View view) {
                LottiePlayActivity.r1(this.a, view);
            }
        });
        w1();
        getMBinding().showGiftView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.example.lottie.b
            public final void onClick(View view) {
                LottiePlayActivity.s1(this.a, view);
            }
        });
    }
}