package com.kiyo.mobile.room.avroom.widget.game;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.text.k;

// Source file: SourceFile
public final class LudoGameFloatView extends androidx.appcompat.widget.AppCompatImageView {
    static final kotlin.reflect.j[] m;
    private String a;
    private int b;
    private final int c;
    private float d;
    private float e;
    private float f;
    private float g;
    private int h;
    private int i;
    private long j;
    private boolean k;
    private final com.tongdaxing.erban.libcommon.ext.n l;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LudoGameFloatView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/game/LudoGameFloatViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LudoGameFloatView.m = new j[][1];
    }

    public LudoGameFloatView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        super(p0, p1, 0);
    }

    public LudoGameFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        this.c = 150;
        n p1 = new n();
        this.l = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.b = p0;
        this.j();
    }

    private final void b(android.view.MotionEvent p0) {
        float v0 = this.getX();
        this.f = v0;
        float v0 = this.getY();
        this.g = v0;
        float v0 = p0.getRawX();
        this.d = v0;
        float p0 = p0.getRawY();
        this.e = p0;
    }

    private final void c() {
        this.setVisibility(8);
        this.setImageResource(0);
    }

    private final void g() {
        this.k = 0;
        long v0 = System.currentTimeMillis();
        if (Double.compare((v0 - this.j), ((long) this.c)) >= 0) {
            return;
        }
        int v0 = this.getVisibility();
        if (v0 != 0) {
            return;
        }
        a v0 = this.get_delegate();
        if (v0 != 0) {
            v0.p3();
        }
    }

    private final int getImageResource() {
        if (this.a != 0) {
            t.e(BaseUrl.FISH_HALF, "FISH_HALF");
            boolean v2 = k.I(this.a, BaseUrl.FISH_HALF, 0, 2, 0);
            if (v2 != 0) {
            } else {
                t.e(BaseUrl.SLOT_HALF, "SLOT_HALF");
                boolean v2 = k.I(R.mipmap.ic_fishing, BaseUrl.SLOT_HALF, 0, 2, 0);
                if (v2 != 0) {
                } else {
                    t.e(BaseUrl.AIRCRAFT_HALF, "AIRCRAFT_HALF");
                    boolean v0 = k.I(R.mipmap.ic_slot_machine, BaseUrl.AIRCRAFT_HALF, 0, 2, 0);
                    if (v0 != 0) {
                    } else {
                    }
                }
            }
            return R.mipmap.ic_bejeweled;
        }
        return 0;
    }

    private final com.kiyo.mobile.room.avroom.widget.game.a get_delegate() {
        Object v0 = this.l.a(this, LudoGameFloatView.m[0]);
        return ((a) v0);
    }

    private final void i() {
        int v0 = this.getImageResource();
        if (v0 == 0) {
            this.setVisibility(8);
            this.setImageResource(0);
        } else {
            this.setImageResource(8);
            this.setVisibility(0);
        }
    }

    private final void j() {
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenWidth(v0);
        int v1 = this.getWidth();
        this.h = (v0 - v1);
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenHeight(v0);
        this.i = v0;
    }

    private final void k(android.view.MotionEvent p0) {
        float v1 = p0.getRawX();
        if (Double.compare(((this.f + v1) - this.d), 0) < 0) {
        }
        if (Double.compare(0, ((float) this.h)) > 0) {
        }
        this.setX(((float) this.h));
        float p0 = p0.getRawY();
        if (Double.compare(((this.g + p0) - this.e), ((float) this.b)) < 0) {
        }
        int v1 = this.getHeight();
        if (Double.compare(((float) this.b), ((float) (this.i - v1))) > 0) {
            int v0 = this.getHeight();
        }
        this.setY(((float) (this.i - v0)));
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.game.a p0) {
        this.l.b(this, LudoGameFloatView.m[0], p0);
    }

    public final void a(com.kiyo.mobile.room.avroom.widget.game.a p0) {
        this.set_delegate(p0);
    }

    public final boolean d() {
        return this.k;
    }

    public final void h(boolean p0, String p1) {
        this.a = p1;
        if (p0 != 0) {
            this.i();
        } else {
            this.c();
        }
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        this.k(p0);
                        this.g();
                        this.k = 1;
                        long v2 = System.currentTimeMillis();
                        this.j = v2;
                        this.b(p0);
                        this.j();
                    }
                    return 0;
                }
            }
        }
    }

}