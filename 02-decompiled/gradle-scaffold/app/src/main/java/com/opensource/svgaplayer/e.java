package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.io.a;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
public final class e {
    private java.util.HashMap a;
    private java.util.HashMap b;
    private java.util.HashMap c;
    private java.util.HashMap d;
    private java.util.HashMap e;
    private java.util.HashMap f;
    private java.util.HashMap g;
    private java.util.HashMap h;
    private java.util.HashMap i;
    private java.util.HashMap j;
    private boolean k;

    public e() {
        super();
        HashMap v0 = new HashMap();
        this.a = v0;
        HashMap v0 = new HashMap();
        this.b = v0;
        HashMap v0 = new HashMap();
        this.c = v0;
        HashMap v0 = new HashMap();
        this.d = v0;
        HashMap v0 = new HashMap();
        this.e = v0;
        HashMap v0 = new HashMap();
        this.f = v0;
        HashMap v0 = new HashMap();
        this.g = v0;
        HashMap v0 = new HashMap();
        this.h = v0;
        HashMap v0 = new HashMap();
        this.i = v0;
        HashMap v0 = new HashMap();
        this.j = v0;
    }

    public final java.util.HashMap a() {
        return this.f;
    }

    public final java.util.HashMap b() {
        return this.g;
    }

    public final java.util.HashMap c() {
        return this.j;
    }

    public final java.util.HashMap d() {
        return this.a;
    }

    public final java.util.HashMap e() {
        return this.i;
    }

    public final java.util.HashMap f() {
        return this.b;
    }

    public final java.util.HashMap g() {
        return this.e;
    }

    public final java.util.HashMap h() {
        return this.c;
    }

    public final java.util.HashMap i() {
        return this.d;
    }

    public final java.util.HashMap j() {
        return this.h;
    }

    public final boolean k() {
        return this.k;
    }

    public final void l(android.graphics.Bitmap p0, String p1) {
        t.g(p0, "bitmap");
        t.g(p1, "forKey");
        this.b.put(p1, p0);
    }

    public final void m(String p0, String p1) {
        t.g(p0, "url");
        t.g(p1, "forKey");
        Handler v0 = new Handler();
        ExecutorService v1 = SVGAParser.h.a();
        e$a v2 = new e$a(this, p0, v0, p1);
        v1.execute(v2);
    }

    public final void n(android.text.StaticLayout p0, String p1) {
        t.g(p0, "layoutText");
        t.g(p1, "forKey");
        this.k = 1;
        this.e.put(p1, p0);
    }

    public final void o(String p0, android.text.TextPaint p1, String p2) {
        t.g(p0, "text");
        t.g(p1, "textPaint");
        t.g(p2, "forKey");
        this.k = 1;
        this.c.put(p2, p0);
        this.d.put(p2, p1);
    }

    public final void p(boolean p0) {
        this.k = p0;
    }

    // === Inner / Anonymous Class: e$a ===
    // Source file: SourceFile
    final class e$a implements Runnable {
        final com.opensource.svgaplayer.e a;
        final String b;
        final android.os.Handler c;
        final String d;

        e$a(com.opensource.svgaplayer.e p0, String p1, android.os.Handler p2, String p3) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            super();
        }

        public final void run() {
            URL v0 = new URL(this.b);
            URLConnection v0 = v0.openConnection();
            if ((v0 instanceof HttpURLConnection) == 0) {
            }
            if (((HttpURLConnection) 0) != 0) {
                try {
                    ((HttpURLConnection) 0).setConnectTimeout(20000);
                    ((HttpURLConnection) 0).setRequestMethod("GET");
                    ((HttpURLConnection) 0).connect();
                    InputStream v1 = ((HttpURLConnection) 0).getInputStream();
                }
                try {
                    Bitmap v3 = BitmapFactory.decodeStream(v1);
                    if (v3 != 0) {
                        e$a$a v5 = new e$a$a(v3, this);
                        this.c.post(v5);
                    }
                }
                try {
                    a.a(v1, 0);
                }
                try {
                    ((HttpURLConnection) 0).disconnect();
                }
                catch (Throwable e) {
                    try {
                        throw e;
                    }
                    catch (Throwable e) {
                        try {
                            a.a(v1, e);
                            throw e;
                        }
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    try {
                                    e.printStackTrace();
                                    }
                                    // loop back -> :goto_39
                                    try {
                                    ((HttpURLConnection) 0).disconnect();
                                    }
                                    catch (Throwable e) {
                                    throw v.a;
                                    catch (Throwable e) {
                                    }
                                    }
                                    }
                                    }
                                    }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: e$a$a ===
    // Source file: SourceFile
    final class e$a$a implements Runnable {
        final android.graphics.Bitmap a;
        final com.opensource.svgaplayer.e$a b;

        e$a$a(android.graphics.Bitmap p0, com.opensource.svgaplayer.e$a p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public final void run() {
            this.b.a.l(this.a, this.b.d);
        }

    }
}
