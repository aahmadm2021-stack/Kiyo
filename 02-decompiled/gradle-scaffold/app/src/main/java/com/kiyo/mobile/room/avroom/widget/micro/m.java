package com.kiyo.mobile.room.avroom.widget.micro;

import android.widget.RelativeLayout;
import com.kiyo.mobile.room.avroom.other.o;
import com.tongdaxing.erban.libcommon.ext.n;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public abstract class m extends android.widget.RelativeLayout {
    public static final com.kiyo.mobile.room.avroom.widget.micro.m$a b;
    static final kotlin.reflect.j[] c;
    private final com.tongdaxing.erban.libcommon.ext.n a;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(m.class, "_onMicroItemClickListener", "get_onMicroItemClickListener()Lcom/kiyo/mobile/room/avroom/other/OnMicroItemClickListener;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        m.c = new j[][1];
        m$a v0 = new m$a(0);
        m.b = v0;
    }

    public m(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p0 = new n();
        this.a = p0;
    }

    public final void a(com.kiyo.mobile.room.avroom.other.o p0) {
        this.set_onMicroItemClickListener(p0);
    }

    public void b(int p0) {
        return;
    }

    public abstract void c();

    public com.kiyo.mobile.room.avroom.other.o getOnMicroItemClickListener() {
        o v0 = this.get_onMicroItemClickListener();
        return v0;
    }

    protected final com.kiyo.mobile.room.avroom.other.o get_onMicroItemClickListener() {
        Object v0 = this.a.a(this, m.c[0]);
        return ((o) v0);
    }

    protected void onDetachedFromWindow() {
        this.c();
        this.onDetachedFromWindow();
    }

    protected final void set_onMicroItemClickListener(com.kiyo.mobile.room.avroom.other.o p0) {
        this.a.b(this, m.c[0], p0);
    }

    // === Inner / Anonymous Class: m$a ===
    // Source file: SourceFile
    public final class m$a {
        private m$a() {
            super();
        }

        public m$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
