package com.kiyo.mobile.room.avroom.widget.level;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.juxiao.library_utils.DisplayUtils;
import com.tongdaxing.erban.databinding.LayoutWidgetRoomLevelTaskFloatBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import t6.a;

// Source file: SourceFile
public final class RoomLevelTaskFloatView extends androidx.constraintlayout.widget.ConstraintLayout {
    static final kotlin.reflect.j[] k;
    private final com.tongdaxing.erban.libcommon.ext.n a;
    private int b;
    private float c;
    private float d;
    private float e;
    private float f;
    private int g;
    private int h;
    private long i;
    private final com.tongdaxing.erban.databinding.LayoutWidgetRoomLevelTaskFloatBinding j;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(RoomLevelTaskFloatView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/level/RoomLevelTaskFloatViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        RoomLevelTaskFloatView.k = new j[][1];
    }

    public RoomLevelTaskFloatView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public RoomLevelTaskFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetRoomLevelTaskFloatBinding p1 = LayoutWidgetRoomLevelTaskFloatBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.j = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.b = p0;
        this.m();
    }

    public RoomLevelTaskFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final t6.a get_delegate() {
        Object v0 = this.a.a(this, RoomLevelTaskFloatView.k[0]);
        return ((a) v0);
    }

    private final void l(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.e = v0;
        float v0 = this.getY();
        this.f = v0;
        float v0 = p0.getRawX();
        this.c = v0;
        float p0 = p0.getRawY();
        this.d = p0;
    }

    private final void m() {
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenWidth(v0);
        int v1 = this.getWidth();
        this.g = (v0 - v1);
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenHeight(v0);
        this.h = v0;
    }

    private final void n(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.e + v1) - this.c), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.g)) > 0) {
        }
        this.setX(((float) this.g));
        float p0 = p0.getRawY();
        if (Double.compare(((this.f + p0) - this.d), ((float) this.b)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.b), ((float) (this.h - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.h - v0)));
    }

    private final void set_delegate(t6.a p0) {
        this.a.b(this, RoomLevelTaskFloatView.k[0], p0);
    }

    public final void k(t6.a p0) {
        this.set_delegate(p0);
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        this.n(p0);
                        a p0 = this.get_delegate();
                        if (p0 != 0) {
                            p0.K1();
                            long v2 = System.currentTimeMillis();
                            this.i = v2;
                            this.l(p0);
                            this.m();
                        }
                    }
                    return 0;
                }
            }
        }
    }

    public final void setupRoomLevelTaskFloatView(boolean p0) {
        c.o(this, p0);
    }

}