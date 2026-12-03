package com.kiyo.mobile.room.avroom.widget.pk;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.room.pk.PkResultInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class PkResultView extends com.tongdaxing.erban.libcommon.widget.image.RecycledImageView {
    private io.reactivex.disposables.b a;
    private final kotlin.f b;

    public PkResultView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkResultView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        f p0 = g.a(LazyThreadSafetyMode.NONE, PkResultView$delay$2.INSTANCE);
        this.b = p0;
    }

    public PkResultView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void a(mb.l p0, Object p1) {
        PkResultView.i(p0, p1);
    }

    public static final android.os.Handler b(com.kiyo.mobile.room.avroom.widget.pk.PkResultView p0) {
        Handler p0 = p0.getDelay();
        return p0;
    }

    public static final void c(com.kiyo.mobile.room.avroom.widget.pk.PkResultView p0) {
        p0.h();
    }

    public static final void d(com.kiyo.mobile.room.avroom.widget.pk.PkResultView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.j(p1);
    }

    private final android.view.animation.Animation g(boolean p0) {
        Context v0 = this.getContext();
        if (p0 != 0) {
        } else {
        }
        Animation v0 = AnimationUtils.loadAnimation(v0, R.anim.anim_pk_result_out);
        PkResultView$a v1 = new PkResultView$a(p0, this);
        v0.setAnimationListener(v1);
        t.e(v0, "apply(...)");
        return v0;
    }

    private final android.os.Handler getDelay() {
        Object v0 = this.b.getValue();
        return ((Handler) v0);
    }

    private final void h() {
        Animation v0 = this.g(0);
        this.startAnimation(v0);
    }

    private static final void i(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void j(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 == 107) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                PkResultInfo p0 = 0.getPkResultInfo();
                t.e(p0, "getPkResultInfo(...)");
                this.k(p0);
            }
        }
    }

    private final void k(com.tongdaxing.xchat_core.bean.room.pk.PkResultInfo p0) {
        int v0 = p0.getResult();
        if (v0 == 3) {
            return;
        }
        int p0 = p0.getResultDrawable();
        this.setImageResource(p0);
        this.setVisibility(0);
        Animation p0 = this.g(1);
        this.startAnimation(p0);
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        PkResultView$onAttachedToWindow$1 v1 = new PkResultView$onAttachedToWindow$1(this);
        o v2 = new o(v1);
        b v0 = v0.m(v2);
        this.a = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.a != 0) {
            boolean v2 = this.a.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.a = 0;
        Handler v0 = this.getDelay();
        v0.removeCallbacksAndMessages(0);
        this.clearAnimation();
        this.onDetachedFromWindow();
    }

    // === Inner / Anonymous Class: PkResultView$a ===
    // Source file: SourceFile
    public final class PkResultView$a implements android.view.animation.Animation$AnimationListener {
        final boolean a;
        final com.kiyo.mobile.room.avroom.widget.pk.PkResultView b;

        PkResultView$a(boolean p0, com.kiyo.mobile.room.avroom.widget.pk.PkResultView p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public static void a(com.kiyo.mobile.room.avroom.widget.pk.PkResultView p0) {
            PkResultView$a.b(p0);
        }

        private static final void b(com.kiyo.mobile.room.avroom.widget.pk.PkResultView p0) {
            t.f(p0, "this$0");
            PkResultView.c(p0);
        }

        public void onAnimationEnd(android.view.animation.Animation p0) {
            if (this.a != 0) {
                Handler p0 = PkResultView.b(this.b);
                p v1 = new p(this.b);
                p0.postDelayed(v1, 3000, v3);
            } else {
                this.b.setVisibility(8);
            }
            this.b.clearAnimation();
        }

        public void onAnimationRepeat(android.view.animation.Animation p0) {
            return;
        }

        public void onAnimationStart(android.view.animation.Animation p0) {
            return;
        }

    }
}
