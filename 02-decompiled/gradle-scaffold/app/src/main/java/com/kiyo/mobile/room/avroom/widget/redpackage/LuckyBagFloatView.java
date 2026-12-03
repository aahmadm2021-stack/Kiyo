package com.kiyo.mobile.room.avroom.widget.redpackage;

import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagFloatBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e7.a;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LuckyBagFloatView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] x;
    private io.reactivex.disposables.b a;
    private boolean b;
    private long c;
    private long d;
    private final int e;
    private int f;
    private com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private int i;
    private final int j;
    private float k;
    private float l;
    private float m;
    private float n;
    private int o;
    private int p;
    private long q;
    private final com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagFloatBinding r;
    private final android.os.Handler s;
    private android.animation.ObjectAnimator t;
    private android.animation.PropertyValuesHolder u;
    private android.animation.PropertyValuesHolder v;
    private android.animation.PropertyValuesHolder w;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LuckyBagFloatView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/redpackage/LuckyBagFloatViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LuckyBagFloatView.x = new j[][1];
    }

    public LuckyBagFloatView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyBagFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.d = 1000;
        this.e = 60;
        this.f = 60;
        n p1 = new n();
        this.h = p1;
        this.j = 150;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetLuckyBagFloatBinding p1 = LayoutWidgetLuckyBagFloatBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.r = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.i = p0;
        this.I();
        Looper p0 = Looper.getMainLooper();
        LuckyBagFloatView$b p1 = new LuckyBagFloatView$b(this, p0);
        this.s = p1;
    }

    public LuckyBagFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final void A() {
        long v0 = System.currentTimeMillis();
        if (Double.compare((v0 - this.q), ((long) this.j)) >= 0) {
            return;
        }
        int v0 = this.getVisibility();
        if (v0 != 8) {
            if (this.g == 0) {
            } else {
                if (this.b != 0) {
                    Context v0 = this.getContext();
                    Integer v2 = Integer.valueOf(this.f);
                    new Object[][1][0] = v2;
                    String v0 = v0.getString(R.string.after_second_receive, new Object[][1]);
                    ToastUtils.w(v0, new Object[][0]);
                    return;
                }
                e v0 = this.get_delegate();
                if (v0 != 0) {
                    t.c(this.g);
                    v0.d2(this.g);
                }
            }
        }
    }

    private final long B() {
        long v0 = System.currentTimeMillis();
        if (Double.compare(this.c, 0) != 0) {
            this.d = (this.d - (v0 - this.c));
            this.c = (this.c + 1000);
        } else {
            this.c = ((v0 - this.c) + 1000);
        }
        if (Double.compare(this.d, 980) < 0) {
            this.d = 1000;
        }
        return this.d;
    }

    private final void C(boolean p0, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p1) {
        this.s.removeCallbacksAndMessages(0);
        if (p0 != 0) {
            if (p1 != 0) {
                int p0 = p1.getRemainSecond();
            } else {
            }
            this.f = 0;
            String p0 = TimeUtils.secToTime(0);
            this.r.tvTime.setText(p0);
            if (this.f > 0) {
                this.E();
                c.n(this.r.tvTime);
                LogUtil.d("LuckyBagFloatView", "releasePostDelayMessage -- start");
                long v1 = this.B();
                this.s.sendEmptyMessageDelayed(0, v1, v2);
            } else {
                c.i(this.r.tvTime);
                this.b = 1;
                this.f = 1;
            }
            this.b = 1;
        } else {
            c.i(this.r.tvTime);
            this.b = 1;
            this.f = 1;
        }
        if (p1 != 0) {
            boolean p0 = p1.isHadGrab();
            this.G(p0, this.f);
        }
    }

    private final void E() {
        this.c = 0;
        this.d = 1000;
    }

    private final void F() {
        this.setRotation(0);
        this.setScaleX(1065353216);
        this.setScaleY(1065353216);
    }

    private final void G(boolean p0, int p1) {
        if (p0 == 0) {
            if (p1 > 0) {
            } else {
                ObjectAnimator p0 = LuckyBagFloatView.w(this, this.r.ivLuckyBag, 0, 2, 0);
                if (p0 != 0) {
                    LuckyBagFloatView$a p1 = new LuckyBagFloatView$a(this);
                    p0.addListener(p1);
                    p0.setRepeatCount(-1);
                    p0.start();
                }
                this.t = p0;
            } else {
                if (this.t != 0) {
                    this.clearAnimation();
                    this.t.cancel();
                }
            }
        }
    }

    private final void I() {
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenWidth(v0);
        int v1 = this.getWidth();
        this.o = (v0 - v1);
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenHeight(v0);
        this.p = v0;
    }

    private final void J(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.m + v1) - this.k), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.o)) > 0) {
        }
        this.setX(((float) this.o));
        float p0 = p0.getRawY();
        if (Double.compare(((this.n + p0) - this.l), ((float) this.i)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.i), ((float) (this.p - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.p - v0)));
    }

    private final com.kiyo.mobile.room.avroom.widget.redpackage.e get_delegate() {
        Object v0 = this.h.a(this, LuckyBagFloatView.x[0]);
        return ((e) v0);
    }

    public static void k(mb.l p0, Object p1) {
        LuckyBagFloatView.y(p0, p1);
    }

    public static final int l(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
        return p0.f;
    }

    public static final com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo m(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
        return p0.g;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetLuckyBagFloatBinding n(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
        return p0.r;
    }

    public static final void o(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.z(p1);
    }

    public static final long p(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
        long v0 = p0.B();
        return v0;
    }

    public static final void q(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, boolean p1, com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p2) {
        p0.C(p1, p2);
    }

    public static final void r(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
        p0.F();
    }

    public static final void s(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, boolean p1) {
        p0.b = p1;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.redpackage.e p0) {
        this.h.b(this, LuckyBagFloatView.x[0], p0);
    }

    private final void setupLuckyBagResultFloatView(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        if (p0 != 0) {
            if (this.g != 0) {
                long v1 = p0.getLuckyBagsId();
                long v3 = this.g.getLuckyBagsId();
                if (Double.compare(v1, v3) != 0) {
                    return;
                }
                this.setVisibility(8);
                this.s.removeCallbacksAndMessages(0);
                if (this.t != 0) {
                    this.r.ivLuckyBag.clearAnimation();
                    this.t.cancel();
                }
                this.b = 0;
            }
        }
    }

    public static final void t(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, int p1) {
        p0.f = p1;
    }

    private final android.animation.ObjectAnimator v(android.view.View p0, float p1) {
        if (p0 == 0) {
            return 0;
        }
        if (this.u == 0) {
            Keyframe v20 = Keyframe.ofFloat(0, 1065353216);
            new Keyframe[][11][0] = v20;
            Keyframe v20 = Keyframe.ofFloat(1036831949, 1063675494);
            new Keyframe[][11][1] = v20;
            Keyframe v20 = Keyframe.ofFloat(1045220557, 1063675494);
            new Keyframe[][11][2] = v20;
            Keyframe v20 = Keyframe.ofFloat(1050253722, 1066192077);
            new Keyframe[][11][3] = v20;
            Keyframe v20 = Keyframe.ofFloat(1053609165, 1066192077);
            new Keyframe[][11][4] = v20;
            Keyframe v20 = Keyframe.ofFloat(1056964608, 1066192077);
            new Keyframe[][11][5] = v20;
            Keyframe v21 = Keyframe.ofFloat(1058642330, 1066192077);
            new Keyframe[][11][6] = v21;
            Keyframe v21 = Keyframe.ofFloat(1060320051, 1066192077);
            new Keyframe[][11][7] = v21;
            Keyframe v21 = Keyframe.ofFloat(1061997773, 1066192077);
            new Keyframe[][11][8] = v21;
            Keyframe v21 = Keyframe.ofFloat(1063675494, 1066192077);
            new Keyframe[][11][9] = v21;
            Keyframe v21 = Keyframe.ofFloat(1065353216, 1065353216);
            new Keyframe[][11][10] = v21;
            PropertyValuesHolder v2 = PropertyValuesHolder.ofKeyframe(ViewGroup.SCALE_X, new Keyframe[][11]);
            this.u = v2;
        }
        if (this.v == 0) {
            Keyframe v10 = Keyframe.ofFloat(0, 1065353216);
            new Keyframe[][11][0] = v10;
            Keyframe v10 = Keyframe.ofFloat(1036831949, 1063675494);
            new Keyframe[][11][1] = v10;
            Keyframe v10 = Keyframe.ofFloat(1045220557, 1063675494);
            new Keyframe[][11][2] = v10;
            Keyframe v10 = Keyframe.ofFloat(1050253722, 1066192077);
            new Keyframe[][11][3] = v10;
            Keyframe v10 = Keyframe.ofFloat(1053609165, 1066192077);
            new Keyframe[][11][4] = v10;
            Keyframe v21 = Keyframe.ofFloat(1056964608, 1066192077);
            new Keyframe[][11][5] = v21;
            Keyframe v21 = Keyframe.ofFloat(1058642330, 1066192077);
            new Keyframe[][11][6] = v21;
            Keyframe v21 = Keyframe.ofFloat(1060320051, 1066192077);
            new Keyframe[][11][7] = v21;
            Keyframe v21 = Keyframe.ofFloat(1061997773, 1066192077);
            new Keyframe[][11][8] = v21;
            Keyframe v7 = Keyframe.ofFloat(1063675494, 1066192077);
            new Keyframe[][11][9] = v7;
            Keyframe v10 = Keyframe.ofFloat(1065353216, 1065353216);
            new Keyframe[][11][10] = v10;
            PropertyValuesHolder v2 = PropertyValuesHolder.ofKeyframe(ViewGroup.SCALE_Y, new Keyframe[][11]);
            this.v = v2;
        }
        if (this.w == 0) {
            Keyframe v7 = Keyframe.ofFloat(0, 0);
            new Keyframe[][11][0] = v7;
            Keyframe v9 = Keyframe.ofFloat(1036831949, (-1069547520 * p1));
            new Keyframe[][11][1] = v9;
            Keyframe v9 = Keyframe.ofFloat(1045220557, (-1069547520 * p1));
            new Keyframe[][11][2] = v9;
            Keyframe v10 = Keyframe.ofFloat(1050253722, (1077936128 * p1));
            new Keyframe[][11][3] = v10;
            Keyframe v10 = Keyframe.ofFloat(1053609165, (-1069547520 * p1));
            new Keyframe[][11][4] = v10;
            Keyframe v10 = Keyframe.ofFloat(1056964608, (1077936128 * p1));
            new Keyframe[][11][5] = v10;
            Keyframe v10 = Keyframe.ofFloat(1058642330, (-1069547520 * p1));
            new Keyframe[][11][6] = v10;
            Keyframe v10 = Keyframe.ofFloat(1060320051, (1077936128 * p1));
            new Keyframe[][11][7] = v10;
            Keyframe v7 = Keyframe.ofFloat(1061997773, (-1069547520 * p1));
            new Keyframe[][11][8] = v7;
            Keyframe v5 = Keyframe.ofFloat(1063675494, (1077936128 * p1));
            new Keyframe[][11][9] = v5;
            Keyframe v6 = Keyframe.ofFloat(1065353216, 0);
            new Keyframe[][11][10] = v6;
            PropertyValuesHolder v2 = PropertyValuesHolder.ofKeyframe(ViewGroup.ROTATION, new Keyframe[][11]);
            this.w = v2;
        }
        new PropertyValuesHolder[][3][0] = this.u;
        new PropertyValuesHolder[][3][1] = this.v;
        new PropertyValuesHolder[][3][2] = this.w;
        ObjectAnimator v1 = ObjectAnimator.ofPropertyValuesHolder(0, new PropertyValuesHolder[][3]);
        ObjectAnimator v1 = v1.setDuration(2500, this.w);
        return v1;
    }

    static android.animation.ObjectAnimator w(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, android.view.View p1, float p2, int p3, Object p4) {
        if ((p3 & 2) != 0) {
        }
        ObjectAnimator p0 = p0.v(p1, 1084227584);
        return p0;
    }

    private final void x(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.m = v0;
        float v0 = this.getY();
        this.n = v0;
        float v0 = p0.getRawX();
        this.k = v0;
        float p0 = p0.getRawY();
        this.l = p0;
    }

    private static final void y(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void z(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                int v0 = 0.getEvent();
                if (v0 != 116) {
                    if (v0 != 117) {
                    } else {
                        LuckyBagInfo p0 = 0.getLuckyBagInfo();
                        this.setupLuckyBagResultFloatView(p0);
                        LuckyBagInfo p0 = p0.getLuckyBagInfo();
                        this.setupLuckyBagFloatView(p0);
                    }
                }
            }
        }
    }

    public final void H() {
        if (this.g == 0) {
        } else {
            this.g.setHadGrab(1);
        }
        this.G(1, this.e);
    }

    public final com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo getLuckyBagInfo() {
        return this.g;
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LuckyBagFloatView$onAttachedToWindow$1 v1 = new LuckyBagFloatView$onAttachedToWindow$1(this);
        d v2 = new d(v1);
        b v0 = v0.m(v2);
        this.a = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        this.g = 0;
        if (this.a != 0) {
            boolean v2 = this.a.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.s.removeCallbacksAndMessages(0);
        this.r.ivLuckyBag.clearAnimation();
        if (this.t != 0) {
            this.t.removeAllListeners();
            this.t.cancel();
        }
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.onDetachedFromWindow();
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        this.J(p0);
                        this.A();
                        long v2 = System.currentTimeMillis();
                        this.q = v2;
                        this.x(p0);
                        this.I();
                    }
                    return 0;
                }
            }
        }
    }

    public final void setupLuckyBagFloatView(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        if (p0 != 0) {
            this.C(1, p0);
            this.g = p0;
            this.setVisibility(0);
        } else {
        }
        if (0 == 0) {
            this.s.removeCallbacksAndMessages(0);
            this.g = 0;
            this.setVisibility(8);
        }
    }

    public final void u(com.kiyo.mobile.room.avroom.widget.redpackage.e p0) {
        this.set_delegate(p0);
    }

    // === Inner / Anonymous Class: LuckyBagFloatView$a ===
    // Source file: SourceFile
    public final class LuckyBagFloatView$a extends e7.a {
        final com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView a;

        LuckyBagFloatView$a(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0) {
            this.a = p0;
            super();
        }

        public void onAnimationCancel(android.animation.Animator p0) {
            t.f(p0, "animation");
            this.onAnimationCancel(p0);
            LuckyBagFloatView.r(this.a);
        }

    }

    // === Inner / Anonymous Class: LuckyBagFloatView$b ===
    // Source file: SourceFile
    public final class LuckyBagFloatView$b extends android.os.Handler {
        final com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView a;

        LuckyBagFloatView$b(com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = LuckyBagFloatView.l(this.a);
            if (p0 > 0) {
                int v1 = LuckyBagFloatView.l(this.a);
                LuckyBagFloatView.t(this.a, (v1 + -1));
                LayoutWidgetLuckyBagFloatBinding p0 = LuckyBagFloatView.n(this.a);
                int v1 = LuckyBagFloatView.l(this.a);
                String v1 = TimeUtils.secToTime(v1);
                p0.tvTime.setText(v1);
                int p0 = LuckyBagFloatView.l(this.a);
                if (p0 > 0) {
                    int p0 = LuckyBagFloatView.l(this.a);
                    StringBuilder v2 = new StringBuilder();
                    v2.append("releasePostDelayMessage -- playing -- currentSecond : ");
                    v2.append(p0);
                    String p0 = v2.toString();
                    LogUtil.d("LuckyBagFloatView", p0);
                    long v1 = LuckyBagFloatView.p(this.a);
                    this.sendEmptyMessageDelayed(0, v1, v2);
                } else {
                    LogUtil.d(v1, "releasePostDelayMessage -- end");
                    LuckyBagInfo v1 = LuckyBagFloatView.m(this.a);
                    LuckyBagFloatView.q(this.a, 0, v1);
                    LuckyBagFloatView.t(this.a, 0);
                    LayoutWidgetLuckyBagFloatBinding p0 = LuckyBagFloatView.n(this.a);
                    int v1 = LuckyBagFloatView.l(this.a);
                    String v1 = TimeUtils.secToTime(v1);
                    p0.tvTime.setText(v1);
                    LayoutWidgetLuckyBagFloatBinding p0 = LuckyBagFloatView.n(this.a);
                    c.i(p0.tvTime);
                    LuckyBagFloatView.s(this.a, 0);
                }
            }
        }

    }
}
