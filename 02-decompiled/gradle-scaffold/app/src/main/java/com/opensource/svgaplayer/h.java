package com.opensource.svgaplayer;

import android.media.SoundPool;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.t;
import w8.c;

// Source file: SourceFile
public final class h {
    private static final String a;
    private static android.media.SoundPool b;
    private static final java.util.Map c;
    private static float d;
    public static final com.opensource.svgaplayer.h e;

    static {
        h v0 = new h();
        h.e = v0;
        String v0 = h.class.getSimpleName();
        h.a = v0;
        LinkedHashMap v0 = new LinkedHashMap();
        h.c = v0;
        h.d = 1065353216;
    }

    private h() {
        super();
    }

    private final boolean a() {
        boolean v0 = this.b();
        if (v0 == 0) {
            t.b(h.a, "TAG");
            c.a.b(h.a, "soundPool is null, you need call init() !!!");
        }
        return v0;
    }

    public final boolean b() {
        if (h.b != 0) {
        } else {
        }
        return 0;
    }

    public final int c(com.opensource.svgaplayer.h$a p0, java.io.FileDescriptor p1, long p2, long p3, int p4) {
        boolean v0 = this.a();
        if (v0 == 0) {
            return -1;
        }
        if (h.b == 0) {
            t.r();
        }
        int p1 = h.b.load(p1, p2, v3, p4, v5, p6);
        t.b(h.a, "TAG");
        StringBuilder p4 = new StringBuilder();
        p4.append("load soundId=");
        p4.append(p1);
        p4.append(" callBack=");
        p4.append(-1);
        String p4 = p4.toString();
        c.a.a(h.a, p4);
        if (-1 != 0) {
            Integer p3 = Integer.valueOf(p1);
            boolean p3 = h.c.containsKey(p3);
            if (p3 == 0) {
                Integer p3 = Integer.valueOf(p1);
                h.c.put(p3, -1);
            }
        }
        return p1;
    }

    public final int d(int p0) {
        boolean v0 = this.a();
        if (v0 == 0) {
            return -1;
        }
        t.b(h.a, "TAG");
        StringBuilder v2 = new StringBuilder();
        v2.append("play soundId=");
        v2.append(-1);
        String v2 = v2.toString();
        c.a.a(h.a, v2);
        if (h.b == 0) {
            t.r();
        }
        int p0 = h.b.play(-1, h.d, h.d, 1, 0, 1065353216);
        return p0;
    }

    public final void e(int p0) {
        boolean v0 = this.a();
        if (v0 == 0) {
            return;
        }
        t.b(h.a, "TAG");
        StringBuilder v2 = new StringBuilder();
        v2.append("stop soundId=");
        v2.append(p0);
        String v2 = v2.toString();
        c.a.a(h.a, v2);
        if (h.b == 0) {
            t.r();
        }
        h.b.stop(p0);
    }

    public final void f(int p0) {
        boolean v0 = this.a();
        if (v0 == 0) {
            return;
        }
        t.b(h.a, "TAG");
        StringBuilder v2 = new StringBuilder();
        v2.append("unload soundId=");
        v2.append(p0);
        String v2 = v2.toString();
        c.a.a(h.a, v2);
        if (h.b == 0) {
            t.r();
        }
        h.b.unload(p0);
        Integer p0 = Integer.valueOf(p0);
        h.c.remove(p0);
    }

    // === Inner / Anonymous Class: h$a ===
    // Source file: SourceFile
    public abstract interface h$a {
    }
}
