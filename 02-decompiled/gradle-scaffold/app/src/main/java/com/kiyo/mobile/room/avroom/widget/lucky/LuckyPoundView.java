package com.kiyo.mobile.room.avroom.widget.lucky;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.e;
import com.airbnb.lottie.l;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.tongdaxing.erban.databinding.LayoutWidgetLuckyPoundBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.initial.LuckyPoundConfigure;
import com.tongdaxing.xchat_core.bean.room.LuckyPoundBannerInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class LuckyPoundView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] A;
    private final int a;
    private final int b;
    private int c;
    private float d;
    private float e;
    private float f;
    private float g;
    private int h;
    private int i;
    private long j;
    private long k;
    private long l;
    private double m;
    private int n;
    private int o;
    private int p;
    private String q;
    private boolean r;
    private float s;
    private boolean t;
    private io.reactivex.disposables.b u;
    private final kotlin.f v;
    private final com.tongdaxing.erban.libcommon.ext.n w;
    private final com.tongdaxing.erban.databinding.LayoutWidgetLuckyPoundBinding x;
    private long y;
    private final android.os.Handler z;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LuckyPoundView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/lucky/LuckyPoundViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LuckyPoundView.A = new j[][1];
    }

    public LuckyPoundView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public LuckyPoundView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.a = 150;
        this.b = 10;
        this.l = 1000;
        this.n = -1;
        this.p = -1;
        this.q = "";
        f p1 = g.a(LazyThreadSafetyMode.NONE, LuckyPoundView$poundConfigure$2.INSTANCE);
        this.v = p1;
        n p1 = new n();
        this.w = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetLuckyPoundBinding p1 = LayoutWidgetLuckyPoundBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.x = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.c = p0;
        this.T();
        Looper p0 = Looper.getMainLooper();
        LuckyPoundView$a p1 = new LuckyPoundView$a(this, p0);
        this.z = p1;
    }

    public LuckyPoundView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private static final void B(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void C(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 97) {
                int v0 = p0.getEvent();
                if (v0 != 98) {
                    int v0 = p0.getEvent();
                    if (v0 == 99) {
                    } else {
                    } else {
                    }
                    if (1 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        this.P(0);
                    }
                }
            }
        }
    }

    private final void E() {
        this.t = 0;
        long v0 = System.currentTimeMillis();
        if (Double.compare((v0 - this.j), ((long) this.a)) >= 0) {
            return;
        }
        int v0 = this.getVisibility();
        if (v0 != 0) {
            return;
        }
        k v0 = this.get_delegate();
        if (v0 != 0) {
            v0.J0(this.r);
        }
    }

    private final long F() {
        long v0 = System.currentTimeMillis();
        if (Double.compare(this.k, 0) != 0) {
            this.l = (this.l - (v0 - this.k));
            this.k = (this.k + 1000);
        } else {
            this.k = ((v0 - this.k) + 1000);
        }
        if (Double.compare(this.l, 980) < 0) {
            this.l = 1000;
        }
        return this.l;
    }

    private final void G() {
        this.k = 0;
        this.l = 1000;
    }

    private final void H() {
        this.R();
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            boolean v3 = v0.isShowEgg();
            if (v3 != 0) {
                LuckyPoundConfigure v3 = this.getPoundConfigure();
                int v3 = v3.getShow();
                if (Double.compare(this.m, ((double) v3)) >= 0) {
                    if (this.o >= 0) {
                        if (this.o <= this.b) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            this.setupLuckyEggView(1);
                            this.L();
                        }
                        if (v.a == 0) {
                            this.setupLuckyEggView(0);
                        }
                    }
                }
            }
        }
    }

    private final void I(int p0, boolean p1) {
        if (this.r == 0) {
            if (this.n < 0) {
            } else {
                this.r = 1;
                this.setupLuckyEggView(1);
                switch (p0) {
                    case 1: /* branch -> @0x41 */ break;
                    case 2: /* branch -> @0x3d */ break;
                    case 3: /* branch -> @0x38 */ break;
                    case 4: /* branch -> @0x33 */ break;
                    case 5: /* branch -> @0x2f */ break;
                    case 6: /* branch -> @0x2c */ break;
                    case 7: /* branch -> @0x29 */ break;
                    case 8: /* branch -> @0x24 */ break;
                    case 9: /* branch -> @0x1f */ break;
                    case 10: /* branch -> @0x1a */ break;
                }
                this.q = "luckyPound/level_2_100.json";
                Context p0 = this.getContext();
                l p0 = e.d(p0, "luckyPound/level_2_100.json");
                i v1 = new i(this);
                l p0 = p0.f(v1);
                j v1 = new j();
                p0.e(v1);
                this.x.tvEggTime.setVisibility(0);
                this.G();
                String v2 = TimeUtils.secToTime(this.n);
                this.x.tvEggTime.setText(v2);
                long v2 = this.F();
                this.z.sendEmptyMessageDelayed(0, v2, v3);
                k p0 = this.get_delegate();
                if (p0 != 0) {
                    if (p1 != 0) {
                    } else {
                    }
                    if (0 != 0) {
                        0.r0("luckyPound/level_2_boom.svga");
                    }
                }
            }
        }
        return;
    }

    private static final void J(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, com.airbnb.lottie.d p1) {
        t.f(p0, "this$0");
        p0.O(p1);
    }

    private static final void K(Throwable p0) {
        String p0 = p0.getMessage();
        StringBuilder v0 = new StringBuilder();
        v0.append("LuckyPoundView --> startCountDown error : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("room_log ---> IM", p0);
    }

    private final void L() {
        String v0 = this.z(this.s, this.o);
        boolean v1 = t.a(v0, this.q);
        if (v1 != 0) {
            return;
        }
        this.q = v0;
        Context v1 = this.getContext();
        l v0 = e.d(v1, v0);
        f v1 = new f(this);
        l v0 = v0.f(v1);
        g v1 = new g();
        v0.e(v1);
    }

    private static final void M(Throwable p0) {
        String p0 = p0.getMessage();
        StringBuilder v0 = new StringBuilder();
        v0.append("LuckyPoundView --> startEggAnimation error : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("room_log ---> IM", p0);
    }

    private static final void N(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, com.airbnb.lottie.d p1) {
        t.f(p0, "this$0");
        p0.O(p1);
    }

    private final void O(com.airbnb.lottie.d p0) {
        if (p0 != 0) {
            this.x.animationView.setComposition(p0);
            float p0 = this.x.animationView.getProgress();
            if (Double.compare(p0, 1065353216) == 0) {
            } else {
            }
            if (0 != 0) {
                this.x.animationView.setProgress(0);
            }
            this.x.animationView.m();
        }
    }

    private final void P(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        int v0 = p0.getEvent();
        if (v0 != 97) {
            if (v0 != 98) {
                LuckyPoundBannerInfo p0 = p0.getLuckyPoundBannerInfo();
                AvRoomDataManager v0 = AvRoomDataManager.get();
                RoomInfo v0 = v0.getCurrentRoomInfo();
                if (v0 != 0) {
                    long v3 = p0.getRoomUid();
                    long v5 = v0.getUid();
                    if (Double.compare(v3, v5) == 0) {
                    }
                }
                if (1 != 0) {
                } else {
                }
                if (0 != 0) {
                    if (this.r != 0) {
                        this.Q();
                    }
                    String v0 = 0.getGrade();
                    t.e(v0, "getGrade(...)");
                    int v0 = Integer.parseInt(v0);
                    if (v0 > 0) {
                        if (v0 > this.b) {
                        } else {
                            int p0 = 0.getTime();
                            this.n = p0;
                            this.p = v0;
                            this.I(v0, 1);
                        } else {
                            this.Q();
                            this.S(3, "-1", "1", "0.0", "-1", 0, v9);
                            LuckyPoundBannerInfo p0 = p0.getLuckyPoundBannerInfo();
                            String v2 = p0.getRoomRocketTime();
                            t.e(v2, "getRoomRocketTime(...)");
                            String v3 = p0.getRoomRocketGrade();
                            t.e(v3, "getRoomRocketGrade(...)");
                            String v4 = p0.getRoomRocketWater();
                            t.e(v4, "getRoomRocketWater(...)");
                            String v5 = p0.getRoomBlastGrade();
                            t.e(v5, "getRoomBlastGrade(...)");
                            long v6 = p0.getTimestamp();
                            this.S(2, v2, v3, v4, v5, v6, "-1");
                        }
                    }
                }
            }
        }
    }

    private final void Q() {
        this.n = -1;
        this.r = 0;
        c.i(this.x.tvEggTime);
        this.z.removeCallbacksAndMessages(0);
        AvRoomDataManager v1 = AvRoomDataManager.get();
        RoomInfo v1 = v1.getCurrentRoomInfo();
        if (v1 != 0) {
            this.x();
        }
        if (v.a == 0) {
            this.setupLuckyEggView(0);
        }
    }

    private final void R() {
        this.s = 0;
        switch (this.o) {
            case 1: /* branch -> @0x11f */ break;
            case 2: /* branch -> @0x101 */ break;
            case 3: /* branch -> @0xe3 */ break;
            case 4: /* branch -> @0xc5 */ break;
            case 5: /* branch -> @0xa6 */ break;
            case 6: /* branch -> @0x87 */ break;
            case 7: /* branch -> @0x68 */ break;
            case 8: /* branch -> @0x49 */ break;
            case 9: /* branch -> @0x2a */ break;
            case 10: /* branch -> @0xb */ break;
        }
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade9();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade10();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade9();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade8();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade9();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade8();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade7();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade8();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade7();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade6();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade7();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade6();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade5();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade6();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade5();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade4();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade5();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade4();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade3();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade4();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade3();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade2();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade3();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade2();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade1();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade2();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getGrade1();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getShow();
        LuckyPoundConfigure v2 = this.getPoundConfigure();
        int v2 = v2.getGrade1();
        LuckyPoundConfigure v3 = this.getPoundConfigure();
        int v3 = v3.getShow();
        if (Double.compare(((double) (((float) (this.m - ((double) v3))) / ((float) (v2 - v3)))), 0x3f847ae147ae147bL) > 0) {
        }
        this.s = (((float) (this.m - ((double) v3))) / ((float) (v2 - v3)));
        return;
    }

    private final void S(int p0, String p1, String p2, String p3, String p4, long p5) {
        if (p0 == 2) {
            if (Double.compare(this.y, 0) != 0) {
                if (Double.compare(p5, 0) != 0) {
                    if (Double.compare(p5, this.y) < 0) {
                        return;
                    }
                }
            }
        }
        this.y = p5;
        int p1 = Integer.parseInt(p1);
        this.n = p1;
        boolean p1 = StringUtils.isNotEmpty(p2);
        if (p1 != 0) {
            int p1 = Integer.parseInt(p2);
            this.o = p1;
        }
        int p1 = Integer.parseInt(p4);
        this.p = p1;
        double p1 = Double.parseDouble(p3);
        this.m = p1;
        if (p0 != 1) {
            if (p0 != 2) {
                if (p0 != 3) {
                    StringBuilder p1 = new StringBuilder();
                    p1.append("poundState else : mBlastGrade >> ");
                    p1.append(this.p);
                    String p0 = p1.toString();
                    LogUtil.d("LuckyPoundView", p0);
                } else {
                    this.r = "poundState else : mBlastGrade >> ";
                    c.i(this.x.tvEggTime);
                    this.z.removeCallbacksAndMessages(0);
                    this.H();
                    StringBuilder p1 = new StringBuilder();
                    p1.append("poundState 3 : mBlastGrade >> ");
                    p1.append(this.p);
                    String p0 = p1.toString();
                    LogUtil.d("LuckyPoundView", p0);
                    if (this.p < 0) {
                        this.x();
                    } else {
                        if (p1 <= this.p) {
                            if (this.p <= this.b) {
                            } else {
                            }
                            if ("poundState 3 : mBlastGrade >> " != 0) {
                                this.I(this.p, "poundState 3 : mBlastGrade >> ");
                            }
                            StringBuilder p1 = new StringBuilder();
                            p1.append("poundState 2 : mBlastGrade >> ");
                            p1.append(this.p);
                            String p0 = p1.toString();
                            LogUtil.d("LuckyPoundView", p0);
                            if (p1 <= this.p) {
                                if (this.p <= this.b) {
                                } else {
                                }
                                if ("poundState 2 : mBlastGrade >> " != 0) {
                                this.o = this.p;
                                this.I(this.p, "poundState 2 : mBlastGrade >> ");
                                }
                                this.x();
                            }
                        }
                    }
                }
            }
        }
    }

    private final void T() {
        int v1 = Dimens.INSTANCE.getScreenWidth();
        int v2 = this.getWidth();
        this.h = (v1 - v2);
        int v0 = Dimens.INSTANCE.getScreenHeight();
        this.i = v0;
    }

    private final void U(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.f + v1) - this.d), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.h)) > 0) {
        }
        this.setX(((float) this.h));
        float p0 = p0.getRawY();
        if (Double.compare(((this.g + p0) - this.e), ((float) this.c)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.c), ((float) (this.i - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.i - v0)));
    }

    private final com.tongdaxing.xchat_core.bean.initial.LuckyPoundConfigure getPoundConfigure() {
        Object v0 = this.v.getValue();
        return ((LuckyPoundConfigure) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.lucky.k get_delegate() {
        Object v0 = this.w.a(this, LuckyPoundView.A[0]);
        return ((k) v0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, com.airbnb.lottie.d p1) {
        LuckyPoundView.N(p0, p1);
    }

    public static void l(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, com.airbnb.lottie.d p1) {
        LuckyPoundView.J(p0, p1);
    }

    public static void m(mb.l p0, Object p1) {
        LuckyPoundView.B(p0, p1);
    }

    public static void n(Throwable p0) {
        LuckyPoundView.K(p0);
    }

    public static void o(Throwable p0) {
        LuckyPoundView.M(p0);
    }

    public static final int p(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0) {
        return p0.n;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetLuckyPoundBinding q(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0) {
        return p0.x;
    }

    public static final void r(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, com.tongdaxing.xchat_core.manager.log.RoomEvent p1) {
        p0.C(p1);
    }

    public static final long s(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0) {
        long v0 = p0.F();
        return v0;
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.lucky.k p0) {
        this.w.b(this, LuckyPoundView.A[0], p0);
    }

    private final void setupLuckyEggView(boolean p0) {
        int v0 = this.getVisibility();
        StringBuilder v1 = new StringBuilder();
        v1.append("当前状态：");
        v1.append(v0);
        String v0 = v1.toString();
        LogUtil.d("LuckyPoundView", v0);
        if (p0 != 0) {
        } else {
        }
        this.setVisibility(8);
        int p0 = this.getVisibility();
        StringBuilder v0 = new StringBuilder();
        v0.append("展示状态：");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.d("LuckyPoundView", p0);
    }

    public static final void t(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, int p1) {
        p0.n = p1;
    }

    public static final void u(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0) {
        p0.Q();
    }

    private final void w(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.f = v0;
        float v0 = this.getY();
        this.g = v0;
        float v0 = p0.getRawX();
        this.d = v0;
        float p0 = p0.getRawY();
        this.e = p0;
    }

    private final void x() {
        if (this.r != 0) {
            return;
        }
        this.H();
    }

    private final void y() {
        this.m = 0;
        this.o = 1;
        this.n = -1;
        this.p = -1;
    }

    private final String z(float p0, int p1) {
        if (Double.compare(p0, 0) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_5.json");
            String v0 = v0.toString();
        } else {
        }
        if (Double.compare(((double) p0), 0x3fc3333333333333L) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_15.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 1070596096) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_25.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3fd6666666666666L) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_35.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3fdccccccccccccdL) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_45.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3fe3333333333333L) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_60.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3fe6666666666666L) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_70.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3fe999999999999aL) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_80.json");
            String v0 = v0.toString();
        }
        if (Double.compare(((double) p0), 0x3feccccccccccccdL) >= 0) {
            StringBuilder v0 = new StringBuilder();
            v0.append("luckyPound/level_");
            v0.append(p1);
            v0.append("_90.json");
            String v0 = v0.toString();
        }
        if (Double.compare(p0, 1065353216) >= 0) {
            StringBuilder p0 = new StringBuilder();
            p0.append("luckyPound/level_");
            p0.append(p1);
            p0.append("_100.json");
            String v0 = p0.toString();
        }
        return v0;
    }

    public final boolean A() {
        return this.t;
    }

    protected void onAttachedToWindow() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        LuckyPoundView$onAttachedToWindow$1 v1 = new LuckyPoundView$onAttachedToWindow$1(this);
        h v2 = new h(v1);
        b v0 = v0.m(v2);
        this.u = v0;
        this.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        if (this.u != 0) {
            boolean v2 = this.u.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.u = 0;
        this.z.removeCallbacksAndMessages(0);
        this.y();
        this.q = "";
        this.r = 0;
        this.s = 0;
        this.onDetachedFromWindow();
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        this.U(p0);
                        this.E();
                        this.t = 1;
                        long v2 = System.currentTimeMillis();
                        this.j = v2;
                        this.w(p0);
                        this.T();
                    }
                    return 0;
                }
            }
        }
    }

    public final void setupLuckyPoundView(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        String v3 = p0.getRoomRocketTime();
        t.e(v3, "getRoomRocketTime(...)");
        String v4 = p0.getRoomRocketGrade();
        t.e(v4, "getRoomRocketGrade(...)");
        String v5 = p0.getRoomRocketWater();
        t.e(v5, "getRoomRocketWater(...)");
        String v6 = p0.getRoomBlastGrade();
        t.e(v6, "getRoomBlastGrade(...)");
        this.S(1, v3, v4, v5, v6, 0, v8);
    }

    public final void v(com.kiyo.mobile.room.avroom.widget.lucky.k p0) {
        this.set_delegate(p0);
    }

    // === Inner / Anonymous Class: LuckyPoundView$a ===
    // Source file: SourceFile
    public final class LuckyPoundView$a extends android.os.Handler {
        final com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView a;

        LuckyPoundView$a(com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = LuckyPoundView.p(this.a);
            if (p0 > 0) {
                int v0 = LuckyPoundView.p(this.a);
                LuckyPoundView.t(this.a, (v0 + -1));
                LayoutWidgetLuckyPoundBinding p0 = LuckyPoundView.q(this.a);
                int v0 = LuckyPoundView.p(this.a);
                String v0 = TimeUtils.secToTime(v0);
                p0.tvEggTime.setText(v0);
                int p0 = LuckyPoundView.p(this.a);
                if (p0 > 0) {
                    long v0 = LuckyPoundView.s(this.a);
                    this.sendEmptyMessageDelayed(0, v0, -1);
                } else {
                    LuckyPoundView.t(this.a, -1);
                    LuckyPoundView.u(this.a);
                }
            }
        }

    }
}
