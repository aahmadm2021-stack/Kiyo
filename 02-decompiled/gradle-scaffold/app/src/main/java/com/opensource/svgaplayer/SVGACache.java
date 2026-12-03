package com.opensource.svgaplayer;

import android.content.Context;
import java.io.File;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.z;
import w8.c;

// Source file: SourceFile
public final class SVGACache {
    private static com.opensource.svgaplayer.SVGACache$Type a;
    private static String b;
    public static final com.opensource.svgaplayer.SVGACache c;

    static {
        SVGACache v0 = new SVGACache();
        SVGACache.c = v0;
        SVGACache.a = SVGACache$Type.DEFAULT;
        SVGACache.b = "/";
    }

    private SVGACache() {
        super();
    }

    private final String g() {
        boolean v0 = t.a(SVGACache.b, "/");
        if ((v0 ^ 1) != 0) {
            File v0 = new File(SVGACache.b);
            boolean v1 = v0.exists();
            if (v1 == 0) {
                v0.mkdirs();
            }
        }
        return SVGACache.b;
    }

    public final java.io.File a(String p0) {
        t.g(p0, "audio");
        StringBuilder v1 = new StringBuilder();
        String v2 = this.g();
        v1.append(v2);
        v1.append(p0);
        v1.append(".mp3");
        String p0 = v1.toString();
        File v0 = new File(p0);
        return v0;
    }

    public final java.io.File b(String p0) {
        t.g(p0, "cacheKey");
        StringBuilder v1 = new StringBuilder();
        String v2 = this.g();
        v1.append(v2);
        v1.append(p0);
        v1.append(47);
        String p0 = v1.toString();
        File v0 = new File(p0);
        return v0;
    }

    public final String c(String p0) {
        t.g(p0, "str");
        MessageDigest v0 = MessageDigest.getInstance("MD5");
        Charset v1 = Charset.forName("UTF-8");
        t.b(v1, "Charset.forName(charsetName)");
        byte[] p0 = p0.getBytes(v1);
        t.b(p0, "(this as java.lang.String).getBytes(charset)");
        v0.update(p0);
        byte[] p0 = v0.digest();
        if (0 < p0.length) {
            StringBuilder v5 = new StringBuilder();
            v5.append("");
            Byte v4 = Byte.valueOf(p0[0]);
            new Object[][1][0] = v4;
            Object[] v1 = Arrays.copyOf(new Object[][1], 1);
            String v1 = String.format("%02x", v1);
            t.b(v1, "java.lang.String.format(format, *args)");
            v5.append(v1);
            String v1 = v5.toString();
            // loop back -> :goto_2b
        }
        return v1;
    }

    public final String d(java.net.URL p0) {
        t.g(p0, "url");
        String p0 = p0.toString();
        t.b(p0, "url.toString()");
        String p0 = this.c(p0);
        return p0;
    }

    public final java.io.File e(String p0) {
        t.g(p0, "cacheKey");
        StringBuilder v1 = new StringBuilder();
        String v2 = this.g();
        v1.append(v2);
        v1.append(p0);
        v1.append(".svga");
        String p0 = v1.toString();
        File v0 = new File(p0);
        return v0;
    }

    public final void f(String p0) {
        t.g(p0, "path");
        try {
            File v0 = new File(p0);
            boolean v1 = v0.exists();
            if (v1 != 0) {
            } else {
            }
            if (0 != 0) {
                File[] v0 = 0.listFiles();
                if (v0 != 0) {
                    if (0 < v0.length) {
                        boolean v4 = v0[0].exists();
                        if (v4 == 0) {
                        } else {
                            t.b(v0[0], "file");
                            boolean v4 = v0[0].isDirectory();
                            if (v4 != 0) {
                                String v5 = v0[0].getAbsolutePath();
                                t.b(v5, "file.absolutePath");
                                SVGACache.c.f(v5);
                            }
                            v0[0].delete();
                        }
                    }
                    // loop back -> :goto_1c
                    catch (Exception e) {
                        StringBuilder v2 = new StringBuilder();
                        v2.append("Clear svga cache path: ");
                        v2.append(p0);
                        v2.append(" fail");
                        String p0 = v2.toString();
                        c.a.c("SVGACache", p0, e);
                    }
                }
            }
        }
    }

    public final boolean h(String p0) {
        t.g(p0, "cacheKey");
        boolean v0 = this.i();
        if (v0 != 0) {
            File p0 = this.b(p0);
        } else {
            File p0 = this.e(p0);
        }
        boolean p0 = p0.exists();
        return p0;
    }

    public final boolean i() {
        if (SVGACache.a == SVGACache$Type.DEFAULT) {
        } else {
        }
        return 0;
    }

    public final boolean j() {
        String v1 = this.g();
        boolean v0 = t.a("/", v1);
        if ((v0 ^ 1) != 0) {
            String v2 = this.g();
            File v0 = new File(v2);
            boolean v0 = v0.exists();
            if (v0 != 0) {
            } else {
            }
            return 0;
        }
    }

    public final void k(android.content.Context p0) {
        this.l(p0, SVGACache$Type.DEFAULT);
    }

    public final void l(android.content.Context p0, com.opensource.svgaplayer.SVGACache$Type p1) {
        t.g(p1, "type");
        boolean v0 = this.j();
        if (v0 != 0) {
            return;
        }
        if (p0 != 0) {
            StringBuilder v0 = new StringBuilder();
            File p0 = p0.getCacheDir();
            t.b(p0, "context.cacheDir");
            String p0 = p0.getAbsolutePath();
            v0.append(p0);
            v0.append("/svga/");
            String p0 = v0.toString();
            SVGACache.b = p0;
            String v0 = this.g();
            File p0 = new File(v0);
            boolean v0 = p0.exists();
            if ((v0 ^ 1) != 0) {
            } else {
            }
            if (0 != 0) {
                0.mkdirs();
            }
            SVGACache.a = p1;
        }
    }

    // === Inner / Anonymous Class: SVGACache$Type ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/opensource/svgaplayer/SVGACache$Type;>;
    public final enum SVGACache$Type {
        private static final com.opensource.svgaplayer.SVGACache$Type[] $VALUES;
        public static final com.opensource.svgaplayer.SVGACache$Type DEFAULT;
        public static final com.opensource.svgaplayer.SVGACache$Type FILE;

        static {
            SVGACache$Type v1 = new SVGACache$Type("DEFAULT", 0);
            SVGACache$Type.DEFAULT = v1;
            new SVGACache$Type[][2][0] = v1;
            SVGACache$Type v1 = new SVGACache$Type("FILE", 1);
            SVGACache$Type.FILE = v1;
            new SVGACache$Type[][2][1] = v1;
            SVGACache$Type.$VALUES = new SVGACache$Type[][2];
        }

        // Signature: ()V
        private SVGACache$Type(String p0, int p1) {
            super(p0, p1);
        }

        public static com.opensource.svgaplayer.SVGACache$Type valueOf(String p0) {
            Enum p0 = Enum.valueOf(SVGACache$Type.class, p0);
            return ((SVGACache$Type) p0);
        }

        public static com.opensource.svgaplayer.SVGACache$Type[] values() {
            Object v0 = SVGACache$Type.$VALUES.clone();
            return ((SVGACache$Type[]) v0);
        }

    }
}
