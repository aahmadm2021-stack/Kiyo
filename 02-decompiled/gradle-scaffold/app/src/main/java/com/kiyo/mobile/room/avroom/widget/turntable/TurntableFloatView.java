package com.kiyo.mobile.room.avroom.widget.turntable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetTurntableFloatBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class TurntableFloatView extends androidx.constraintlayout.widget.ConstraintLayout {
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
    private final com.tongdaxing.erban.databinding.LayoutWidgetTurntableFloatBinding j;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(TurntableFloatView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/turntable/TurntableFloatViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        TurntableFloatView.k = new j[][1];
    }

    public TurntableFloatView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public TurntableFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.a = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetTurntableFloatBinding p1 = LayoutWidgetTurntableFloatBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.j = p1;
        int p0 = DisplayUtils.getStatusBarH(p0);
        this.b = p0;
        this.n();
    }

    public TurntableFloatView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    private final com.kiyo.mobile.room.avroom.widget.turntable.c get_delegate() {
        Object v0 = this.a.a(this, TurntableFloatView.k[0]);
        return ((c) v0);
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

    private final android.graphics.drawable.Drawable m(android.content.Context p0) {
        Drawable p0 = a.getDrawable(p0, R.mipmap.ic_game_turntable_people);
        if (p0 != 0) {
            int v0 = p0.getMinimumWidth();
            int v1 = p0.getMinimumHeight();
            p0.setBounds(0, 0, v0, v1);
        } else {
        }
        return 0;
    }

    private final void n() {
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenWidth(v0);
        int v1 = this.getWidth();
        this.g = (v0 - v1);
        Context v0 = this.getContext();
        int v0 = DisplayUtils.getScreenHeight(v0);
        this.h = v0;
    }

    private final void o(android.view.MotionEvent p0) {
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

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.turntable.c p0) {
        this.a.b(this, TurntableFloatView.k[0], p0);
    }

    public final void k(com.kiyo.mobile.room.avroom.widget.turntable.c p0) {
        this.set_delegate(p0);
    }

    public boolean onTouchEvent(android.view.MotionEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getAction();
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 != 2) {
                    } else {
                        this.o(p0);
                        c p0 = this.get_delegate();
                        if (p0 != 0) {
                            p0.W1();
                            long v2 = System.currentTimeMillis();
                            this.i = v2;
                            this.l(p0);
                            this.n();
                        }
                    }
                    return 0;
                }
            }
        }
    }

    public final void setupTurntableFloatView(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        if (p0 != 0) {
            IBaseCore v1 = CoreManager.getCore(IAuthCore.class);
            if (((IAuthCore) v1) != 0) {
                long v2 = p0.getInitiatorUid();
                long v4 = ((IAuthCore) v1).getCurrentUid();
                if (Double.compare(v2, v4) == 0) {
                } else {
                }
                if (0 == 0) {
                    this.j.tvTurntableState.setVisibility(8);
                } else {
                    boolean v1 = this.j.tvTurntableState.isRun();
                    if (v1 == 0) {
                        this.j.tvTurntableState.setVisibility(0);
                        int v1 = this.j.tvTurntableState.getPeople();
                        int p0 = this.j.tvTurntableState.getTotalPeople();
                        StringBuilder v2 = new StringBuilder();
                        v2.append(v1);
                        v2.append("/");
                        v2.append(p0);
                        String p0 = v2.toString();
                        this.j.tvTurntableState.setText(p0);
                        Context v0 = this.getContext();
                        t.e(v0, "getContext(...)");
                        Drawable v0 = this.m(v0);
                        this.j.tvTurntableState.setCompoundDrawablesRelative(v0, 0, 0, 0);
                    } else {
                        this.j.tvTurntableState.setVisibility(v2);
                        this.setupTurntableFloatView(v0);
                    }
                }
            }
        }
    }

    public final void setupTurntableFloatView(boolean p0) {
        c.o(this, p0);
    }

}