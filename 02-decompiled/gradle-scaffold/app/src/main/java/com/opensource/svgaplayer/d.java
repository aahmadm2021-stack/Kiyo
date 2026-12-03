package com.opensource.svgaplayer;

import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import t8.b;
import u8.a;

// Source file: SourceFile
public final class d extends android.graphics.drawable.Drawable {
    private boolean a;
    private int b;
    private android.widget.ImageView$ScaleType c;
    private final t8.b d;
    private final com.opensource.svgaplayer.SVGAVideoEntity e;
    private final com.opensource.svgaplayer.e f;

    public d(com.opensource.svgaplayer.SVGAVideoEntity p0) {
        t.g(p0, "videoItem");
        e v0 = new e();
        super(p0, v0);
    }

    public d(com.opensource.svgaplayer.SVGAVideoEntity p0, com.opensource.svgaplayer.e p1) {
        t.g(p0, "videoItem");
        t.g(p1, "dynamicItem");
        super();
        this.e = p0;
        this.f = p1;
        this.a = 1;
        this.c = ImageView$ScaleType.MATRIX;
        b v0 = new b(p0, p1);
        this.d = v0;
    }

    public final void a() {
        List v0 = this.e.l();
        Iterator v0 = ((Iterable) v0).iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Integer v2 = ((a) v1).b();
            if (v2 != 0) {
                int v2 = v2.intValue();
                boolean v4 = h.e.b();
                if (v4 != 0) {
                    h.e.e(v2);
                } else {
                    SoundPool v3 = this.e.p();
                    if (v3 != 0) {
                        v3.stop(v2);
                    }
                }
            }
            ((a) v1).e(0);
            // loop back -> :goto_c
        }
        this.e.b();
    }

    public final int b() {
        return this.b;
    }

    public final com.opensource.svgaplayer.e c() {
        return this.f;
    }

    public final com.opensource.svgaplayer.SVGAVideoEntity d() {
        return this.e;
    }

    public void draw(android.graphics.Canvas p0) {
        if (this.a != 0) {
            return;
        }
        if (p0 != 0) {
            this.d.a(p0, this.b, this.c);
        }
    }

    public final void e(boolean p0) {
        if (this.a == p0) {
            return;
        }
        this.a = p0;
        this.invalidateSelf();
    }

    public final void f(int p0) {
        if (this.b == p0) {
            return;
        }
        this.b = p0;
        this.invalidateSelf();
    }

    public final void g(android.widget.ImageView$ScaleType p0) {
        t.g(p0, "<set-?>");
        this.c = p0;
    }

    public int getOpacity() {
        return -2;
    }

    public final void h() {
        List v0 = this.e.l();
        Iterator v0 = ((Iterable) v0).iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            Integer v1 = ((a) v1).b();
            if (v1 == 0) { /* -> :cond_c */ }
            int v1 = v1.intValue();
            boolean v3 = h.e.b();
            if (v3 != 0) {
                h.e.e(v1);
                // loop back -> :goto_c
            }
            SoundPool v2 = this.e.p();
            if (v2 == 0) { /* -> :cond_c */ }
            v2.stop(v1);
            // loop back -> :goto_c
        }
    }

    public void setAlpha(int p0) {
        return;
    }

    public void setColorFilter(android.graphics.ColorFilter p0) {
        return;
    }

}