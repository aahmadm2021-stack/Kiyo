package com.kiyo.mobile.room.avroom.widget.pk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.room.dialog.pk.a;
import com.tongdaxing.erban.databinding.LayoutWidgetPkConnectBinding;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;

// Source file: SourceFile
public final class PkConnectWaitView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] n;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private final com.tongdaxing.erban.databinding.LayoutWidgetPkConnectBinding b;
    private int c;
    private boolean d;
    private int e;
    private float f;
    private float g;
    private float h;
    private float i;
    private int j;
    private int k;
    private long l;
    private android.os.Handler m;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkConnectWaitView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkConnectWaitView.n = new j[][1];
    }

    public PkConnectWaitView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkConnectWaitView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetPkConnectBinding p1 = LayoutWidgetPkConnectBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.b = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.e = p0;
        this.t();
        Looper p0 = Looper.getMainLooper();
        PkConnectWaitView$a p1 = new PkConnectWaitView$a(this, p0);
        this.m = p1;
    }

    public PkConnectWaitView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.kiyo.mobile.room.dialog.pk.a get_delegate() {
        Object v0 = this.a.a(this, PkConnectWaitView.n[0]);
        return ((a) v0);
    }

    public static void k(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0, android.view.View p1) {
        PkConnectWaitView.s(p0, p1);
    }

    public static final int l(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0) {
        return p0.c;
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetPkConnectBinding m(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0) {
        return p0.b;
    }

    public static final void n(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0, int p1) {
        p0.c = p1;
    }

    private final void p(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.h = v0;
        float v0 = this.getY();
        this.i = v0;
        float v0 = p0.getRawX();
        this.f = v0;
        float p0 = p0.getRawY();
        this.g = p0;
    }

    public static void r(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0, int p1, int p2, Object p3) {
        if ((p2 & 1) != 0) {
        }
        p0.setupPkConnectWaitView(0);
    }

    private static final void s(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0, android.view.View p1) {
        t.f(p0, "this$0");
        a p0 = p0.get_delegate();
        if (p0 != 0) {
            p0.W();
        }
    }

    private final void set_delegate(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.a.b(this, PkConnectWaitView.n[0], p0);
    }

    private final void t() {
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenWidth(v0);
        int v1 = this.getWidth();
        this.j = (v0 - v1);
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenHeight(v0);
        this.k = v0;
    }

    private final void u(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.h + v1) - this.f), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.j)) > 0) {
        }
        this.setX(((float) this.j));
        float p0 = p0.getRawY();
        if (Double.compare(((this.i + p0) - this.g), ((float) this.e)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.e), ((float) (this.k - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.k - v0)));
    }

    public final void o(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.set_delegate(p0);
    }

    protected void onDetachedFromWindow() {
        this.release();
        this.onDetachedFromWindow();
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 2) {
                } else {
                    this.u(p0);
                    long v0 = System.currentTimeMillis();
                    this.l = v0;
                    this.p(p0);
                    this.t();
                }
                return 0;
            }
        }
    }

    public final boolean q() {
        return this.d;
    }

    public final void release() {
        this.c = 0;
        this.setVisibility(8);
        this.d = 0;
        if (this.m != 0) {
            this.m.removeCallbacksAndMessages(0);
        }
        Integer v5 = Integer.valueOf(this.c);
        new Object[][1][0] = v5;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String v0 = String.format(Locale.US, "%ds", v0);
        t.e(v0, "format(locale, format, *args)");
        this.b.tvCountdown.setText(v0);
    }

    public final void setupPkConnectWaitView(int p0) {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        if (((IUserCore) v0) != 0) {
            UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
            if (v0 != 0) {
                if (p0 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    this.c = p0;
                    this.d = 1;
                    this.setVisibility(0);
                    if (this.m != 0) {
                        this.m.sendEmptyMessageDelayed(0, 1000, 0);
                    }
                    Integer v4 = Integer.valueOf(this.c);
                    new Object[][1][0] = v4;
                    Object[] v1 = Arrays.copyOf(new Object[][1], 1);
                    String v0 = String.format(Locale.US, "%ds", v1);
                    t.e(v0, "format(locale, format, *args)");
                    this.b.tvCountdown.setText(v0);
                    b v0 = new b(this);
                    this.b.dtCancel.setOnClickListener(v0);
                }
            }
        }
        if (v.a == 0) {
            this.release();
        }
    }

    // === Inner / Anonymous Class: PkConnectWaitView$a ===
    // Source file: SourceFile
    public final class PkConnectWaitView$a extends android.os.Handler {
        final com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView a;

        PkConnectWaitView$a(com.kiyo.mobile.room.avroom.widget.pk.PkConnectWaitView p0, android.os.Looper p1) {
            this.a = p0;
            super(p1);
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            int p0 = PkConnectWaitView.l(this.a);
            if (p0 > 0) {
                int v0 = PkConnectWaitView.l(this.a);
                PkConnectWaitView.n(this.a, (v0 + -1));
                LayoutWidgetPkConnectBinding p0 = PkConnectWaitView.m(this.a);
                int v3 = PkConnectWaitView.l(this.a);
                Integer v3 = Integer.valueOf(v3);
                new Object[][1][0] = v3;
                Object[] v1 = Arrays.copyOf(new Object[][1], 1);
                String v0 = String.format(Locale.US, "%ds", v1);
                t.e(v0, "format(locale, format, *args)");
                p0.tvCountdown.setText(v0);
                int p0 = PkConnectWaitView.l(this.a);
                if (p0 > 0) {
                    this.sendEmptyMessageDelayed(0, 1000, "format(locale, format, *args)");
                } else {
                    this.a.release();
                }
            }
        }

    }
}
