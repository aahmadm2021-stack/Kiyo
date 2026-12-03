package com.opensource.svgaplayer;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.squareup.wire.ProtoAdapter;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.io.a;
import kotlin.jvm.internal.t;
import kotlin.text.k;
import kotlin.v;
import mb.a;
import mb.l;
import org.json.JSONObject;
import w8.c;

// Source file: SourceFile
public final class SVGAParser {
    private static final java.util.concurrent.atomic.AtomicInteger e;
    private static com.opensource.svgaplayer.SVGAParser f;
    private static java.util.concurrent.ExecutorService g;
    public static final com.opensource.svgaplayer.SVGAParser$b h;
    private android.content.Context a;
    private volatile int b;
    private volatile int c;
    private com.opensource.svgaplayer.SVGAParser$FileDownloader d;

    static {
        SVGAParser$b v0 = new SVGAParser$b(0);
        SVGAParser.h = v0;
        AtomicInteger v0 = new AtomicInteger(0);
        SVGAParser.e = v0;
        SVGAParser v0 = new SVGAParser(0);
        SVGAParser.f = v0;
        ExecutorService v0 = Executors.newCachedThreadPool(SVGAParser$a.a);
        SVGAParser.g = v0;
    }

    public SVGAParser(android.content.Context p0) {
        super();
        if (p0 != 0) {
            Context v0 = p0.getApplicationContext();
        } else {
        }
        this.a = 0;
        SVGACache.c.k(p0);
        SVGAParser$FileDownloader p0 = new SVGAParser$FileDownloader();
        this.d = p0;
    }

    private final boolean A(byte[] p0) {
        if (p0.length > 4) {
            if (p0[0] == 80) {
                if (p0[1] == 75) {
                    if (p0[2] == 3) {
                        if (p0[3] == 4) {
                        }
                    }
                }
            }
        }
        return 1;
    }

    private final byte[] B(java.io.InputStream p0) {
        ByteArrayOutputStream v0 = new ByteArrayOutputStream();
        try {
            int v4 = p0.read(new byte[][2048], 0, 2048);
            if (v4 <= 0) {
                byte[] p0 = v0.toByteArray();
            }
            a.a(v0, 0);
            return p0;
        }
        try {
            v0.write(new byte[][2048], 0, v4);
        }
        // loop back -> :goto_9
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                    throw e;
                }
                catch (Throwable e) {
                    a.a(v0, e);
                    throw e;
                }
            }
        }
    }

    private final void C(java.io.InputStream p0, String p1) {
        c.a.e("SVGAParser", "================ unzip prepare ================");
        File p1 = SVGACache.c.b(p1);
        p1.mkdirs();
        try {
            BufferedInputStream v2 = new BufferedInputStream(p0);
        }
        try {
            ZipInputStream p0 = new ZipInputStream(v2);
        }
        try {
            ZipEntry v3 = p0.getNextEntry();
            if (v3 != 0) {
                String v6 = v3.getName();
                t.b(v6, "zipItem.name");
                boolean v6 = k.I(v6, "../", 0, 2, 0);
                if (v6 != 0) {
                    // loop back -> :goto_20
                }
                String v6 = v3.getName();
                t.b(v6, "zipItem.name");
                boolean v6 = k.I(v6, "/", 0, 2, 0);
                if (v6 != 0) {
                    // loop back -> :goto_20
                }
                String v3 = v3.getName();
                File v6 = new File(p1, v3);
                String v3 = p1.getAbsolutePath();
                t.b(v3, "cacheDir.absolutePath");
                this.v(v6, v3);
                FileOutputStream v3 = new FileOutputStream(v6);
            }
            try {
                int v7 = p0.read(new byte[][2048]);
                if (v7 <= 0) {
                }
                try {
                    a.a(v3, 0);
                    c.a.b("SVGAParser", "================ unzip complete ================");
                    p0.closeEntry();
                }
                // loop back -> :goto_20
            }
            try {
                c.a.write(v.a, 0, v7);
            }
            // loop back -> :goto_65
            catch (Throwable e) {
                catch (Throwable e) {
                    try {
                        throw e;
                    }
                    catch (Throwable e) {
                        try {
                            a.a(c.a, e);
                            throw e;
                        }
                        try {
                            a.a(p0, e);
                        }
                        try {
                            a.a(v2, e);
                        }
                        return;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                try {
                                throw e;
                                }
                                catch (Throwable e) {
                                try {
                                a.a(p0, e);
                                throw e;
                                }
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                try {
                                throw e;
                                }
                                catch (Throwable e) {
                                try {
                                a.a(v2, e);
                                throw e;
                                }
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                c.a.b("SVGAParser", "================ unzip error ================");
                                c.a.c("SVGAParser", "error", e);
                                String v2 = p1.getAbsolutePath();
                                t.b(v2, "cacheDir.absolutePath");
                                SVGACache.c.f(v2);
                                p1.delete();
                                throw e;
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
        }
    }

    public static final void a(com.opensource.svgaplayer.SVGAParser p0, String p1, com.opensource.svgaplayer.SVGAParser$c p2, String p3) {
        p0.q(p1, p2, p3);
    }

    public static final android.content.Context b(com.opensource.svgaplayer.SVGAParser p0) {
        return p0.a;
    }

    public static final int c(com.opensource.svgaplayer.SVGAParser p0) {
        return p0.c;
    }

    public static final int d(com.opensource.svgaplayer.SVGAParser p0) {
        return p0.b;
    }

    public static final com.opensource.svgaplayer.SVGAParser e() {
        return SVGAParser.f;
    }

    public static final java.util.concurrent.atomic.AtomicInteger f() {
        return SVGAParser.e;
    }

    public static final java.util.concurrent.ExecutorService g() {
        return SVGAParser.g;
    }

    public static final byte[] h(com.opensource.svgaplayer.SVGAParser p0, byte[] p1) {
        byte[] p0 = p0.w(p1);
        return p0;
    }

    public static final void i(com.opensource.svgaplayer.SVGAParser p0, com.opensource.svgaplayer.SVGAVideoEntity p1, com.opensource.svgaplayer.SVGAParser$c p2, String p3) {
        p0.y(p1, p2, p3);
    }

    public static final void j(com.opensource.svgaplayer.SVGAParser p0, Exception p1, com.opensource.svgaplayer.SVGAParser$c p2, String p3) {
        p0.z(p1, p2, p3);
    }

    public static final boolean k(com.opensource.svgaplayer.SVGAParser p0, byte[] p1) {
        boolean p0 = p0.A(p1);
        return p0;
    }

    public static final byte[] l(com.opensource.svgaplayer.SVGAParser p0, java.io.InputStream p1) {
        byte[] p0 = p0.B(p1);
        return p0;
    }

    public static final void m(java.util.concurrent.ExecutorService p0) {
        SVGAParser.g = p0;
    }

    public static final void n(com.opensource.svgaplayer.SVGAParser p0, java.io.InputStream p1, String p2) {
        p0.C(p1, p2);
    }

    public static void p(com.opensource.svgaplayer.SVGAParser p0, String p1, com.opensource.svgaplayer.SVGAParser$c p2, com.opensource.svgaplayer.SVGAParser$d p3, int p4, Object p5) {
        if ((p4 & 4) != 0) {
        }
        p0.o(p1, p2, 0);
    }

    private final void q(String p0, com.opensource.svgaplayer.SVGAParser$c p1, String p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("================ decode ");
        v1.append(p2);
        v1.append(" from cache ================");
        String v1 = v1.toString();
        c.a.e("SVGAParser", v1);
        StringBuilder v1 = new StringBuilder();
        v1.append("decodeFromCacheKey called with cacheKey : ");
        v1.append(p0);
        String v1 = v1.toString();
        c.a.a("SVGAParser", v1);
        if (this.a == 0) {
            c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            File p0 = SVGACache.c.b("在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            File v1 = new File(p0, "movie.binary");
            boolean v3 = v1.isFile();
        }
        if (v3 != 0) {
        } else {
        }
        if (0 != 0) {
            try {
                c.a.e("SVGAParser", "binary change to entity");
                FileInputStream v3 = new FileInputStream(0);
            }
            try {
                c.a.e("SVGAParser", "binary change to entity success");
                Object v6 = MovieEntity.ADAPTER.decode(v3);
                t.b(v6, "MovieEntity.ADAPTER.decode(it)");
                SVGAVideoEntity v5 = new SVGAVideoEntity(((MovieEntity) v6), p0, this.b, this.c);
                this.y(v5, p1, p2);
            }
            try {
                a.a(v3, 0);
            }
            catch (Throwable e) {
                try {
                    throw e;
                }
                catch (Throwable e) {
                    try {
                        a.a(v3, e);
                        throw e;
                    }
                    catch (Exception e) {
                        catch (Exception e) {
                            catch (Exception e) {
                                try {
                                c.a.c("SVGAParser", "binary change to entity fail", e);
                                p0.delete();
                                0.delete();
                                throw e;
                                File v1 = new File(p0, "movie.spec");
                                boolean v3 = v1.isFile();
                                }
                                if (v3 != 0) {
                                } else {
                                }
                                if ("binary change to entity fail" != 0) {
                                try {
                                e.e("SVGAParser", "spec change to entity");
                                FileInputStream v0 = new FileInputStream("binary change to entity fail");
                                }
                                try {
                                ByteArrayOutputStream v3 = new ByteArrayOutputStream();
                                }
                                try {
                                int v8 = v0.read(new byte[][2048], 0, 2048);
                                if (v8 == -1) {
                                String v5 = v3.toString();
                                JSONObject v6 = new JSONObject(v5);
                                c.a.e("SVGAParser", "spec change to entity success");
                                SVGAVideoEntity v5 = new SVGAVideoEntity(v6, p0, this.b, this.c);
                                this.y(v5, p1, p2);
                                }
                                try {
                                a.a(v3, "binary change to entity fail");
                                }
                                try {
                                a.a(v0, "binary change to entity fail");
                                }
                                } else {
                                try {
                                v3.write(v6, this.b, this.c);
                                }
                                // loop back -> :goto_bb
                                catch (Throwable e) {
                                catch (Throwable e) {
                                try {
                                throw e;
                                }
                                catch (Throwable e) {
                                try {
                                a.a(v3, e);
                                throw e;
                                }
                                catch (Throwable e) {
                                catch (Throwable e) {
                                catch (Throwable e) {
                                try {
                                throw e;
                                }
                                catch (Throwable e) {
                                try {
                                a.a(v0, e);
                                throw e;
                                }
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                try {
                                StringBuilder v4 = new StringBuilder();
                                v4.append(p2);
                                v4.append(" movie.spec change to entity fail");
                                String v4 = v4.toString();
                                c.a.c("SVGAParser", v4, e);
                                p0.delete();
                                "binary change to entity fail".delete();
                                throw e;
                                }
                                catch (Exception e) {
                                catch (Exception e) {
                                catch (Exception e) {
                                this.z(e, p1, p2);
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
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static mb.a u(com.opensource.svgaplayer.SVGAParser p0, java.net.URL p1, com.opensource.svgaplayer.SVGAParser$c p2, com.opensource.svgaplayer.SVGAParser$d p3, int p4, Object p5) {
        if ((p4 & 4) != 0) {
        }
        a p0 = p0.t(p1, p2, 0);
        return p0;
    }

    private final void v(java.io.File p0, String p1) {
        File v0 = new File(p1);
        String p1 = v0.getCanonicalPath();
        String p0 = p0.getCanonicalPath();
        t.b(p0, "outputFileCanonicalPath");
        t.b(p1, "dstDirCanonicalPath");
        boolean p0 = k.D(p0, p1, 0, 2, 0);
        if (p0 != 0) {
            return;
        }
        StringBuilder v0 = new StringBuilder();
        v0.append("Found Zip Path Traversal Vulnerability with ");
        v0.append(p1);
        String p1 = v0.toString();
        IOException p0 = new IOException(p1);
        throw p0;
    }

    private final byte[] w(byte[] p0) {
        Inflater v0 = new Inflater();
        v0.setInput(p0, 0, p0.length);
        ByteArrayOutputStream v3 = new ByteArrayOutputStream();
        try {
            int v4 = v0.inflate(new byte[][2048], 0, 2048);
            if (v4 <= 0) {
                v0.end();
                byte[] p0 = v3.toByteArray();
            }
            a.a(v3, 0);
            return p0;
        }
        try {
            v3.write(new byte[][2048], 0, v4);
        }
        // loop back -> :goto_13
        catch (Throwable e) {
            catch (Throwable e) {
                try {
                    throw e;
                }
                catch (Throwable e) {
                    a.a(v3, e);
                    throw e;
                }
            }
        }
    }

    private final void y(com.opensource.svgaplayer.SVGAVideoEntity p0, com.opensource.svgaplayer.SVGAParser$c p1, String p2) {
        Looper v1 = Looper.getMainLooper();
        Handler v0 = new Handler(v1);
        SVGAParser$g v1 = new SVGAParser$g(p2, p1, p0);
        v0.post(v1);
    }

    private final void z(Exception p0, com.opensource.svgaplayer.SVGAParser$c p1, String p2) {
        p0.printStackTrace();
        StringBuilder v1 = new StringBuilder();
        v1.append("================ ");
        v1.append(p2);
        v1.append(" parser error ================");
        String v1 = v1.toString();
        c.a.b("SVGAParser", v1);
        StringBuilder v1 = new StringBuilder();
        v1.append(p2);
        v1.append(" parse error");
        String p2 = v1.toString();
        c.a.c("SVGAParser", p2, p0);
        Looper p2 = Looper.getMainLooper();
        Handler p0 = new Handler(p2);
        SVGAParser$h p2 = new SVGAParser$h(p1);
        p0.post(p2);
    }

    public final void o(String p0, com.opensource.svgaplayer.SVGAParser$c p1, com.opensource.svgaplayer.SVGAParser$d p2) {
        t.g(p0, "name");
        if (this.a == 0) {
            c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        StringBuilder v2 = new StringBuilder();
        v2.append("================ decode ");
        v2.append(c.a);
        v2.append(" from assets ================");
        String v2 = v2.toString();
        c.a.e("SVGAParser", v2);
        SVGAParser$e v1 = new SVGAParser$e(this, c.a, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。", p2);
        SVGAParser.g.execute(v1);
    }

    public final void r(java.io.InputStream p0, String p1, com.opensource.svgaplayer.SVGAParser$c p2, boolean p3, com.opensource.svgaplayer.SVGAParser$d p4, String p5) {
        t.g(p0, "inputStream");
        t.g(p1, "cacheKey");
        if (this.a == 0) {
            c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        StringBuilder v5 = new StringBuilder();
        v5.append("================ decode ");
        v5.append(p5);
        v5.append(" from input stream ================");
        String v5 = v5.toString();
        c.a.e("SVGAParser", v5);
        new SVGAParser$decodeFromInputStream$1().<init>(this, p0, p1, p2, p5, p4, p3);
        SVGAParser.g.execute(new SVGAParser$decodeFromInputStream$1());
    }

    public final void s(String p0, com.opensource.svgaplayer.SVGAParser$c p1, com.opensource.svgaplayer.SVGAParser$d p2, String p3) {
        t.g(p0, "cacheKey");
        new SVGAParser$decodeFromSVGAFileCacheKey$1().<init>(this, p3, p0, p1, p2);
        SVGAParser.g.execute(new SVGAParser$decodeFromSVGAFileCacheKey$1());
    }

    public final mb.a t(java.net.URL p0, com.opensource.svgaplayer.SVGAParser$c p1, com.opensource.svgaplayer.SVGAParser$d p2) {
        t.g(p0, "url");
        if (this.a == 0) {
            c.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return 0;
        }
        String v0 = c.a.toString();
        t.b(v0, "url.toString()");
        StringBuilder v4 = new StringBuilder();
        v4.append("================ decode from url: ");
        v4.append(v0);
        v4.append(" ================");
        String v4 = v4.toString();
        c.a.e("SVGAParser", v4);
        String v5 = SVGACache.c.d(c.a);
        boolean v4 = SVGACache.c.h(v5);
        if (v4 != 0) {
            c.a.e("SVGAParser", "this url cached");
            new SVGAParser$f().<init>(this, v5, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。", v0, p2);
            SVGAParser.g.execute(new SVGAParser$f());
            return 0;
        }
        new SVGAParser$f().e(new SVGAParser$f(), "no cached, prepare to download");
        new SVGAParser$decodeFromURL$2().<init>(this, v5, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。", p2, v0);
        SVGAParser$decodeFromURL$3 p2 = new SVGAParser$decodeFromURL$3(this, SVGAParser.g, "在配置 SVGAParser context 前, 无法解析 SVGA 文件。", v0);
        a p0 = this.d.b(SVGAParser.g, new SVGAParser$decodeFromURL$2(), p2);
        return p0;
    }

    public final void x(android.content.Context p0) {
        t.g(p0, "context");
        Context p0 = p0.getApplicationContext();
        this.a = p0;
        SVGACache.c.k(p0);
    }

    // === Inner / Anonymous Class: SVGAParser$a ===
    // Source file: SourceFile
    final class SVGAParser$a implements java.util.concurrent.ThreadFactory {
        public static final com.opensource.svgaplayer.SVGAParser$a a;

        static {
            SVGAParser$a v0 = new SVGAParser$a();
            SVGAParser$a.a = v0;
        }

        SVGAParser$a() {
            super();
        }

        public final Thread newThread(Runnable p0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("SVGAParser-Thread-");
            AtomicInteger v2 = SVGAParser.f();
            int v2 = v2.getAndIncrement();
            v1.append(v2);
            String v1 = v1.toString();
            Thread v0 = new Thread(p0, v1);
            return v0;
        }

    }

    // === Inner / Anonymous Class: SVGAParser$b ===
    // Source file: SourceFile
    public final class SVGAParser$b {
        private SVGAParser$b() {
            super();
        }

        public SVGAParser$b(kotlin.jvm.internal.o p0) {
            super();
        }

        public final java.util.concurrent.ExecutorService a() {
            ExecutorService v0 = SVGAParser.g();
            return v0;
        }

        public final void b(java.util.concurrent.ThreadPoolExecutor p0) {
            t.g(p0, "executor");
            this.c(p0);
        }

        public final void c(java.util.concurrent.ExecutorService p0) {
            SVGAParser.m(p0);
        }

        public final com.opensource.svgaplayer.SVGAParser d() {
            SVGAParser v0 = SVGAParser.e();
            return v0;
        }

    }

    // === Inner / Anonymous Class: SVGAParser$c ===
    // Source file: SourceFile
    public abstract interface SVGAParser$c {
        public abstract void onComplete(com.opensource.svgaplayer.SVGAVideoEntity p0);

        public abstract void onError();

    }

    // === Inner / Anonymous Class: SVGAParser$d ===
    // Source file: SourceFile
    public abstract interface SVGAParser$d {
    }

    // === Inner / Anonymous Class: SVGAParser$decodeFromInputStream$1 ===
    // Source file: SourceFile
    final class SVGAParser$decodeFromInputStream$1 implements Runnable {
        final com.opensource.svgaplayer.SVGAParser a;
        final java.io.InputStream b;
        final String c;
        final com.opensource.svgaplayer.SVGAParser$c d;
        final String e;
        final boolean f;

        SVGAParser$decodeFromInputStream$1(com.opensource.svgaplayer.SVGAParser p0, java.io.InputStream p1, String p2, com.opensource.svgaplayer.SVGAParser$c p3, String p4, com.opensource.svgaplayer.SVGAParser$d p5, boolean p6) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            this.e = p4;
            this.f = p6;
            super();
        }

        public final void run() {
            try {
                byte[] v0 = SVGAParser.l(this.a, this.b);
                if (v0 != 0) {
                    boolean v1 = SVGAParser.k(this.a, v0);
                    if (v1 != 0) {
                        c.a.e("SVGAParser", "decode from zip file");
                        File v4 = SVGACache.c.b(this.c);
                        boolean v4 = v4.exists();
                        if (v4 != 0) {
                            boolean v4 = g.b();
                            if (v4 != 0) {
                                int v4 = g.a();
                                Integer v4 = Integer.valueOf(v4);
                                synchronized (v4) {
                                }
                                try {
                                    File v3 = SVGACache.c.b(this.c);
                                    boolean v3 = v3.exists();
                                    if (v3 == 0) {
                                    g.c(1);
                                    c.a.e("SVGAParser", "no cached, prepare to unzip");
                                    ByteArrayInputStream v3 = new ByteArrayInputStream(v0);
                                    }
                                    try {
                                    SVGAParser.n(this.a, v3, this.c);
                                    g.c(0);
                                    c.a.e("SVGAParser", "unzip success");
                                    }
                                    try {
                                    a.a(v3, 0);
                                    }
                                    catch (Throwable e) {
                                    try {
                                    throw e;
                                    }
                                    catch (Throwable e) {
                                    try {
                                    a.a(v3, e);
                                    throw e;
                                    }
                                    try {
                                    }
                                    SVGAParser.a(this.a, this.c, this.d, this.e);
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    }
                                    throw e;
                                    boolean v1 = SVGACache.c.i();
                                    if (v1 != 0) { /* -> :cond_9d */ }
                                    ExecutorService v1 = SVGAParser.h.a();
                                    SVGAParser$decodeFromInputStream$1$a v3 = new SVGAParser$decodeFromInputStream$1$a(e, this);
                                    v1.execute(v3);
                                    c.a.e("SVGAParser", "inflate start");
                                    byte[] v0 = SVGAParser.h(this.a, e);
                                    if (v0 == 0) { /* -> :cond_ea */ }
                                    c.a.e("SVGAParser", "inflate complete");
                                    Object v0 = MovieEntity.ADAPTER.decode(v0);
                                    t.b(v0, "MovieEntity.ADAPTER.decode(it)");
                                    File v4 = new File(this.c);
                                    int v5 = SVGAParser.d(this.a);
                                    int v6 = SVGAParser.c(this.a);
                                    SVGAVideoEntity v3 = new SVGAVideoEntity(((MovieEntity) v0), v4, v5, v6);
                                    c.a.e("SVGAParser", "SVGAVideoEntity prepare start");
                                    SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$3 v0 = new SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$3(v3, this);
                                    v3.u(v0, this.d);
                                    Exception v1 = new Exception("inflate(bytes) cause exception");
                                    SVGAParser.j(this.a, v1, this.d, this.e);
                                    Exception v1 = new Exception("readAsBytes(inputStream) cause exception");
                                    SVGAParser.j(this.a, v1, this.d, this.e);
                                    }
                                    if (this.f == 0) { /* -> :cond_114 */ }
                                    this.b.close();
                                    StringBuilder v2 = new StringBuilder();
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    try {
                                    SVGAParser.j(this.a, e, this.d, this.e);
                                    }
                                    if (this.f == 0) { /* -> :cond_133 */ }
                                    this.b.close();
                                    StringBuilder v2 = new StringBuilder();
                                    v2.append("================ decode ");
                                    v2.append(this.e);
                                    v2.append(" from input stream end ================");
                                    String v2 = v2.toString();
                                    c.a.e("SVGAParser", v2);
                                    return;
                                    if (this.f == 0) { /* -> :cond_15c */ }
                                    this.b.close();
                                    StringBuilder v3 = new StringBuilder();
                                    v3.append("================ decode ");
                                    v3.append(this.e);
                                    v3.append(" from input stream end ================");
                                    String v3 = v3.toString();
                                    c.a.e("SVGAParser", v3);
                                    throw c.a;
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
        }

    }

    // === Inner / Anonymous Class: SVGAParser$decodeFromInputStream$1$a ===
    // Source file: SourceFile
    final class SVGAParser$decodeFromInputStream$1$a implements Runnable {
        final byte[] a;
        final com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1 b;

        SVGAParser$decodeFromInputStream$1$a(byte[] p0, com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1 p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public final void run() {
            File v0 = SVGACache.c.e(this.b.c);
            try {
                boolean v1 = v0.exists();
                if ((v1 ^ 1) != 0) {
                } else {
                }
                if (0 != 0) {
                    0.createNewFile();
                }
                FileOutputStream v1 = new FileOutputStream(v0);
                v1.write(this.a);
            }
            catch (Exception e) {
                c.a.c("SVGAParser", "create cache file fail.", e);
                v.a.delete();
            }
        }

    }

    // === Inner / Anonymous Class: SVGAParser$decodeFromSVGAFileCacheKey$1 ===
    // Source file: SourceFile
    final class SVGAParser$decodeFromSVGAFileCacheKey$1 implements Runnable {
        final com.opensource.svgaplayer.SVGAParser a;
        final String b;
        final String c;
        final com.opensource.svgaplayer.SVGAParser$c d;

        SVGAParser$decodeFromSVGAFileCacheKey$1(com.opensource.svgaplayer.SVGAParser p0, String p1, String p2, com.opensource.svgaplayer.SVGAParser$c p3, com.opensource.svgaplayer.SVGAParser$d p4) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            super();
        }

        public final void run() {
            try {
                StringBuilder v4 = new StringBuilder();
                v4.append("================ decode ");
                v4.append(this.b);
                v4.append(" from svga cachel file to entity ================");
                String v4 = v4.toString();
                c.a.e("SVGAParser", v4);
                File v5 = SVGACache.c.e(this.c);
                FileInputStream v4 = new FileInputStream(v5);
            }
            try {
                byte[] v5 = SVGAParser.l(this.a, v4);
                if (v5 != 0) {
                    boolean v7 = SVGAParser.k(this.a, v5);
                    if (v7 != 0) {
                        SVGAParser.a(this.a, this.c, this.d, this.b);
                    } else {
                        c.a.e("SVGAParser", "inflate start");
                        byte[] v5 = SVGAParser.h(this.a, this.a);
                        if (v5 != 0) {
                            c.a.e("SVGAParser", "inflate complete");
                            Object v5 = MovieEntity.ADAPTER.decode(v5);
                            t.b(v5, "MovieEntity.ADAPTER.decode(it)");
                            File v8 = new File(this.c);
                            int v9 = SVGAParser.d(this.a);
                            int v10 = SVGAParser.c(this.a);
                            SVGAVideoEntity v7 = new SVGAVideoEntity(((MovieEntity) v5), v8, v9, v10);
                            c.a.e("SVGAParser", "SVGAVideoEntity prepare start");
                            SVGAParser$decodeFromSVGAFileCacheKey$1$$special$$inlined$use$lambda$1 v5 = new SVGAParser$decodeFromSVGAFileCacheKey$1$$special$$inlined$use$lambda$1(v7, this);
                            v7.u(v5, 0);
                        } else {
                            Exception v7 = new Exception("inflate(bytes) cause exception");
                            SVGAParser.j(this.a, v7, this.d, this.b);
                            Exception v7 = new Exception("readAsBytes(inputStream) cause exception");
                            SVGAParser.j(this.a, v7, this.d, this.b);
                        }
                    }
                }
                try {
                    a.a(v4, 0);
                }
                StringBuilder v4 = new StringBuilder();
                catch (Throwable e) {
                    try {
                        throw e;
                    }
                    catch (Throwable e) {
                        try {
                            a.a(v4, e);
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
                                    SVGAParser.j(this.a, e, this.d, this.b);
                                    }
                                    StringBuilder v4 = new StringBuilder();
                                    v4.append("================ decode ");
                                    v4.append(this.b);
                                    v4.append(" from svga cachel file to entity end ================");
                                    String v0 = v4.toString();
                                    c.a.e("SVGAParser", v0);
                                    return;
                                    StringBuilder v5 = new StringBuilder();
                                    v5.append(this.b);
                                    v5.append(this.b);
                                    v5.append(v0);
                                    String v0 = v5.toString();
                                    c.a.e("SVGAParser", v0);
                                    throw c.a;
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

    // === Inner / Anonymous Class: SVGAParser$e ===
    // Source file: SourceFile
    final class SVGAParser$e implements Runnable {
        final com.opensource.svgaplayer.SVGAParser a;
        final String b;
        final com.opensource.svgaplayer.SVGAParser$c c;

        SVGAParser$e(com.opensource.svgaplayer.SVGAParser p0, String p1, com.opensource.svgaplayer.SVGAParser$c p2, com.opensource.svgaplayer.SVGAParser$d p3) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public final void run() {
            try {
                Context v0 = SVGAParser.b(this.a);
                if (v0 != 0) {
                    AssetManager v0 = v0.getAssets();
                    if (v0 != 0) {
                        InputStream v3 = v0.open(this.b);
                        if (v3 != 0) {
                            StringBuilder v1 = new StringBuilder();
                            v1.append("file:///assets/");
                            v1.append(this.b);
                            String v1 = v1.toString();
                            String v4 = SVGACache.c.c(v1);
                            this.a.r(v3, v4, this.c, 1, 0, this.b);
                        }
                        catch (Exception e) {
                            SVGAParser.j(this.a, e, this.c, this.b);
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: SVGAParser$f ===
    // Source file: SourceFile
    final class SVGAParser$f implements Runnable {
        final com.opensource.svgaplayer.SVGAParser a;
        final String b;
        final com.opensource.svgaplayer.SVGAParser$c c;
        final String d;

        SVGAParser$f(com.opensource.svgaplayer.SVGAParser p0, String p1, com.opensource.svgaplayer.SVGAParser$c p2, String p3, com.opensource.svgaplayer.SVGAParser$d p4) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            super();
        }

        public final void run() {
            boolean v0 = SVGACache.c.i();
            if (v0 != 0) {
                SVGAParser.a(this.a, this.b, this.c, this.d);
            } else {
                this.a.s(this.b, this.c, 0, this.d);
            }
        }

    }

    // === Inner / Anonymous Class: SVGAParser$FileDownloader ===
    // Source file: SourceFile
    public class SVGAParser$FileDownloader {
        private boolean a;

        public SVGAParser$FileDownloader() {
            super();
        }

        public final boolean a() {
            return this.a;
        }

        public mb.a b(java.net.URL p0, mb.l p1, mb.l p2) {
            t.g(p0, "url");
            t.g(p1, "complete");
            t.g(p2, "failure");
            Ref$BooleanRef v4 = new Ref$BooleanRef();
            v4.element = 0;
            SVGAParser$FileDownloader$resume$cancelBlock$1 v0 = new SVGAParser$FileDownloader$resume$cancelBlock$1(v4);
            ExecutorService v7 = SVGAParser.h.a();
            new SVGAParser$FileDownloader$a().<init>(this, p0, v4, p1, p2);
            v7.execute(new SVGAParser$FileDownloader$a());
            return v0;
        }

    }

    // === Inner / Anonymous Class: SVGAParser$FileDownloader$a ===
    // Source file: SourceFile
    final class SVGAParser$FileDownloader$a implements Runnable {
        final com.opensource.svgaplayer.SVGAParser$FileDownloader a;
        final java.net.URL b;
        final kotlin.jvm.internal.Ref$BooleanRef c;
        final mb.l d;
        final mb.l e;

        SVGAParser$FileDownloader$a(com.opensource.svgaplayer.SVGAParser$FileDownloader p0, java.net.URL p1, kotlin.jvm.internal.Ref$BooleanRef p2, mb.l p3, mb.l p4) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            this.e = p4;
            super();
        }

        public final void run() {
            try {
                c.a.e("SVGAParser", "================ svga file download start ================");
                HttpResponseCache v2 = HttpResponseCache.getInstalled();
                if (v2 == 0) {
                    boolean v2 = this.a.a();
                    if (v2 == 0) {
                        c.a.b("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                        c.a.b("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                    }
                }
                URLConnection v1 = this.b.openConnection();
                if ((v1 instanceof HttpURLConnection) == 0) {
                }
                if (((HttpURLConnection) 0) != 0) {
                    ((HttpURLConnection) 0).setConnectTimeout(20000);
                    ((HttpURLConnection) 0).setRequestMethod("GET");
                    ((HttpURLConnection) 0).setRequestProperty("Connection", "close");
                    ((HttpURLConnection) 0).connect();
                    InputStream v1 = ((HttpURLConnection) 0).getInputStream();
                }
                try {
                    ByteArrayOutputStream v2 = new ByteArrayOutputStream();
                }
                try {
                }
                if (this.c.element != 0) {
                    try {
                        c.a.f("SVGAParser", "================ svga file download canceled ================");
                    } else {
                        int v8 = v1.read(new byte[][4096], 0, c.a);
                        if (v8 == -1) {
                            if (this.c.element != 0) {
                                c.a.f("SVGAParser", "================ svga file download canceled ================");
                            }
                            try {
                                a.a(v2, 0);
                            }
                            try {
                                a.a(v1, 0);
                            }
                            return;
                        }
                        try {
                            byte[] v5 = v2.toByteArray();
                            ByteArrayInputStream v4 = new ByteArrayInputStream(v5);
                        }
                        try {
                            c.a.e("SVGAParser", "================ svga file download complete ================");
                            this.d.invoke(v4);
                        }
                        try {
                            a.a(v4, 0);
                        }
                        try {
                            a.a(v2, 0);
                        }
                        try {
                            a.a(v1, 0);
                        }
                        catch (Throwable e) {
                            try {
                                throw e;
                            }
                            catch (Throwable e) {
                                try {
                                    a.a(v4, e);
                                    throw e;
                                    v2.write(e, "================ svga file download complete ================", v8);
                                }
                                // loop back -> :goto_52
                                catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    try {
                                    throw e;
                                    }
                                    catch (Throwable e) {
                                    try {
                                    a.a(v2, e);
                                    throw e;
                                    }
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    catch (Throwable e) {
                                    try {
                                    throw e;
                                    }
                                    catch (Throwable e) {
                                    try {
                                    a.a(v1, e);
                                    throw e;
                                    }
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    catch (Exception e) {
                                    c.a.b("SVGAParser", "================ svga file download fail ================");
                                    StringBuilder v3 = new StringBuilder();
                                    v3.append("error: ");
                                    String v4 = e.getMessage();
                                    v3.append(v4);
                                    String v3 = v3.toString();
                                    c.a.b("SVGAParser", v3);
                                    e.printStackTrace();
                                    this.e.invoke(e);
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
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    // === Inner / Anonymous Class: SVGAParser$g ===
    // Source file: SourceFile
    final class SVGAParser$g implements Runnable {
        final String a;
        final com.opensource.svgaplayer.SVGAParser$c b;
        final com.opensource.svgaplayer.SVGAVideoEntity c;

        SVGAParser$g(String p0, com.opensource.svgaplayer.SVGAParser$c p1, com.opensource.svgaplayer.SVGAVideoEntity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public final void run() {
            StringBuilder v1 = new StringBuilder();
            v1.append("================ ");
            v1.append(this.a);
            v1.append(" parser complete ================");
            String v1 = v1.toString();
            c.a.e("SVGAParser", v1);
            if (this.b != 0) {
                this.b.onComplete(this.c);
            }
        }

    }

    // === Inner / Anonymous Class: SVGAParser$h ===
    // Source file: SourceFile
    final class SVGAParser$h implements Runnable {
        final com.opensource.svgaplayer.SVGAParser$c a;

        SVGAParser$h(com.opensource.svgaplayer.SVGAParser$c p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            if (this.a != 0) {
                this.a.onError();
            }
        }

    }
}
