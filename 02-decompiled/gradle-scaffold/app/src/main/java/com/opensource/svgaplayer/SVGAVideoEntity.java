package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.io.a;
import kotlin.jvm.internal.t;
import kotlin.ranges.h;
import kotlin.ranges.l;
import kotlin.text.k;
import kotlin.v;
import mb.a;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;
import s8.b;
import s8.c;
import s8.d;
import u8.a;
import u8.f;
import v8.d;
import w8.c;

// Source file: SourceFile
public final class SVGAVideoEntity {
    private final String a;
    private boolean b;
    private com.opensource.svgaplayer.proto.MovieEntity c;
    private v8.d d;
    private int e;
    private int f;
    private java.util.List g;
    private java.util.List h;
    private android.media.SoundPool i;
    private com.opensource.svgaplayer.h$a j;
    private java.util.HashMap k;
    private java.io.File l;
    private int m;
    private int n;
    private mb.a o;

    public SVGAVideoEntity(com.opensource.svgaplayer.proto.MovieEntity p0, java.io.File p1, int p2, int p3) {
        t.g(p0, "entity");
        t.g(p1, "cacheDir");
        super();
        this.a = "SVGAVideoEntity";
        this.b = 1;
        new d().<init>(0, v3, 0, v5, 0, v7, 0, v9);
        this.d = new d();
        this.e = 15;
        List v0 = s.j();
        this.g = v0;
        List v0 = s.j();
        this.h = v0;
        HashMap v0 = new HashMap();
        this.k = v0;
        this.n = p2;
        this.m = p3;
        this.l = p1;
        this.c = p0;
        if (p0.params != 0) {
            this.A(p0.params);
        }
        try {
            this.s(p0);
        }
        catch (OutOfMemoryError e) {
            e.printStackTrace();
            catch (Exception e) {
                e.printStackTrace();
                this.v(p0);
            }
        }
    }

    public SVGAVideoEntity(org.json.JSONObject p0, java.io.File p1, int p2, int p3) {
        t.g(p0, "json");
        t.g(p1, "cacheDir");
        super();
        this.a = "SVGAVideoEntity";
        this.b = 1;
        new d().<init>(0, v3, 0, v5, 0, v7, 0, v9);
        this.d = new d();
        this.e = 15;
        List v0 = s.j();
        this.g = v0;
        List v0 = s.j();
        this.h = v0;
        HashMap v0 = new HashMap();
        this.k = v0;
        this.n = p2;
        this.m = p3;
        this.l = p1;
        JSONObject p1 = p0.optJSONObject("movie");
        if (p1 != 0) {
            this.z(p1);
            try {
                this.t(p0);
            }
            catch (OutOfMemoryError e) {
                e.printStackTrace();
                catch (Exception e) {
                    e.printStackTrace();
                    this.w(p0);
                }
            }
        }
    }

    private final void A(com.opensource.svgaplayer.proto.MovieParams p0) {
        if (p0.viewBoxWidth != 0) {
            float v0 = p0.viewBoxWidth.floatValue();
        } else {
        }
        if (p0.viewBoxHeight != 0) {
            float v1 = p0.viewBoxHeight.floatValue();
        }
        new d().<init>(0, v4, 0, v6, ((double) 0), v8, ((double) v1), v10);
        this.d = new d();
        if (p0.fps != 0) {
            int v0 = p0.fps.intValue();
        } else {
        }
        this.e = 20;
        if (p0.frames != 0) {
            int p0 = p0.frames.intValue();
        } else {
        }
        this.f = 0;
    }

    private final void B(com.opensource.svgaplayer.proto.MovieEntity p0, mb.a p1) {
        Ref$IntRef v0 = new Ref$IntRef();
        v0.element = 0;
        boolean v1 = h.e.b();
        if (v1 != 0) {
            SVGAVideoEntity$a v1 = new SVGAVideoEntity$a(this, v0, p0, p1);
            this.j = v1;
            return;
        }
        SoundPool v1 = this.j(p0);
        this.i = v1;
        c.a.e("SVGAParser", "pool_start");
        if (this.i != 0) {
            SVGAVideoEntity$b v2 = new SVGAVideoEntity$b(v0, p0, p1);
            this.i.setOnLoadCompleteListener(v2);
        }
    }

    public static final mb.a a(com.opensource.svgaplayer.SVGAVideoEntity p0) {
        if (p0.o == 0) {
            t.x("mCallback");
        }
        return p0.o;
    }

    private final android.graphics.Bitmap c(String p0) {
        Bitmap p0 = d.a.a(p0, this.n, this.m);
        return p0;
    }

    private final android.graphics.Bitmap d(byte[] p0, String p1) {
        Bitmap p0 = b.a.a(p0, this.n, this.m);
        if (p0 != 0) {
        } else {
            Bitmap p0 = this.c(p1);
        }
        return p0;
    }

    private final u8.a e(com.opensource.svgaplayer.proto.AudioEntity p0, java.util.HashMap p1) {
        a v2 = new a(p0);
        if (p0.startTime != 0) {
            int v3 = p0.startTime.intValue();
        } else {
        }
        if (p0.totalTime != 0) {
            int v4 = p0.totalTime.intValue();
        }
        if (((int) ((double) v4)) == 0) {
            return v2;
        }
        Object v0 = p1.get(p0.audioKey);
        if (((File) v0) != 0) {
            FileInputStream v7 = new FileInputStream(((File) v0));
            try {
                int v0 = v7.available();
                boolean v0 = h.e.b();
                if (v0 != 0) {
                    FileDescriptor v12 = v7.getFD();
                    int v0 = h.e.c(this.j, v12, ((long) ((((double) 0) / ((double) v4)) * ((double) v0))), v14, ((long) ((double) v0)), v16, 1);
                    Integer v0 = Integer.valueOf(v0);
                    v2.f(v0);
                } else {
                    if (this.i != 0) {
                        FileDescriptor v11 = v7.getFD();
                        int v0 = this.i.load(v11, ((long) ((((double) 0) / ((double) v4)) * ((double) v0))), ((long) ((((double) 0) / ((double) v4)) * ((double) v0))), ((long) ((long) ((double) v0))), ((long) ((double) v0)), 1);
                        Integer v0 = Integer.valueOf(v0);
                    } else {
                    }
                    v2.f(0);
                }
            }
            a.a(v7, 0);
            catch (Throwable e) {
                try {
                    throw e;
                }
                catch (Throwable e) {
                    a.a(v7, e);
                    throw e;
                    return e;
                }
            }
        }
    }

    private final java.io.File f(java.io.File p0, byte[] p1) {
        p0.createNewFile();
        FileOutputStream v0 = new FileOutputStream(p0);
        v0.write(p1);
        return p0;
    }

    private final java.util.HashMap g(com.opensource.svgaplayer.proto.MovieEntity p0) {
        HashMap p0 = this.h(p0);
        HashMap v0 = new HashMap();
        int v1 = p0.size();
        if (v1 > 0) {
            Set p0 = p0.entrySet();
            Iterator p0 = p0.iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                Object v3 = ((Map$Entry) v1).getKey();
                File v2 = SVGACache.c.a(((String) v3));
                Object v3 = ((Map$Entry) v1).getKey();
                boolean v4 = v2.exists();
                if (v4 != 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                    Object v1 = ((Map$Entry) v1).getValue();
                    File v4 = this.f(v2, ((byte[]) v1));
                }
                v0.put(v3, v4);
                // loop back -> :goto_17
            }
        }
        return v0;
    }

    private final java.util.HashMap h(com.opensource.svgaplayer.proto.MovieEntity p0) {
        HashMap v0 = new HashMap();
        if (p0.images != 0) {
            Set p0 = p0.images.entrySet();
            if (p0 != 0) {
                Iterator p0 = p0.iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    Object v2 = ((Map$Entry) v1).getKey();
                    Object v1 = ((Map$Entry) v1).getValue();
                    byte[] v1 = ((ByteString) v1).toByteArray();
                    t.b(v1, "byteArray");
                    if (v1.length < 4) {
                        // loop back -> :goto_13
                    }
                    h v3 = new h(0, 3);
                    List v3 = j.Y(v1, v3);
                    Object v4 = v3.get(0);
                    byte v4 = ((Number) v4).byteValue();
                    if (v4 == 73) {
                        Object v4 = v3.get(1);
                        byte v4 = ((Number) v4).byteValue();
                        if (v4 == 68) {
                            Object v4 = v3.get(2);
                            byte v4 = ((Number) v4).byteValue();
                            if (v4 == 51) {
                                t.b(((String) v2), "imageKey");
                                v0.put(((String) v2), v1);
                                // loop back -> :goto_13
                            }
                        }
                    }
                    Object v4 = v3.get(0);
                    byte v4 = ((Number) v4).byteValue();
                    if (v4 != -1) { /* -> :cond_13 */ }
                    Object v4 = v3.get(1);
                    byte v4 = ((Number) v4).byteValue();
                    if (v4 != -5) { /* -> :cond_13 */ }
                    Object v3 = v3.get(2);
                    byte v3 = ((Number) v3).byteValue();
                    if (v3 != -108) { /* -> :cond_13 */ }
                    t.b(((String) v2), "imageKey");
                    v0.put(((String) v2), v1);
                    // loop back -> :goto_13
                }
            }
        }
        return v0;
    }

    private final String i(String p0, String p1) {
        StringBuilder v0 = new StringBuilder();
        String v1 = this.l.getAbsolutePath();
        v0.append(v1);
        v0.append("/");
        v0.append(p0);
        String p0 = v0.toString();
        StringBuilder v0 = new StringBuilder();
        v0.append(p0);
        v0.append(".png");
        String v0 = v0.toString();
        StringBuilder v3 = new StringBuilder();
        String v4 = this.l.getAbsolutePath();
        v3.append(v4);
        v3.append("/");
        v3.append(p1);
        v3.append(".png");
        String p1 = v3.toString();
        File v1 = new File(p0);
        boolean v1 = v1.exists();
        if (v1 != 0) {
        } else {
            File p0 = new File(v0);
            boolean p0 = p0.exists();
            if (p0 != 0) {
            } else {
                File p0 = new File(p1);
                boolean p0 = p0.exists();
                if (p0 != 0) {
                } else {
                }
            }
        }
        return "";
    }

    private final android.media.SoundPool j(com.opensource.svgaplayer.proto.MovieEntity p0) {
        try {
            AudioAttributes$Builder v0 = new AudioAttributes$Builder();
            AudioAttributes$Builder v0 = v0.setUsage(1);
            AudioAttributes v0 = v0.build();
            SoundPool$Builder v1 = new SoundPool$Builder();
            SoundPool$Builder v0 = v1.setAudioAttributes(v0);
            t.b(p0.audios, "entity.audios");
            int p0 = ((Collection) p0.audios).size();
            int p0 = l.f(12, p0);
            SoundPool$Builder p0 = v0.setMaxStreams(p0);
            SoundPool p0 = p0.build();
        }
        catch (Exception e) {
            c.a.d(this.a, e);
            return 0;
        }
    }

    private final void s(com.opensource.svgaplayer.proto.MovieEntity p0) {
        if (p0.images != 0) {
            Set p0 = p0.images.entrySet();
            if (p0 != 0) {
                Iterator p0 = p0.iterator();
                boolean v0 = p0.hasNext();
                if (v0 != 0) {
                    Object v0 = p0.next();
                    Object v1 = ((Map$Entry) v0).getValue();
                    byte[] v1 = ((ByteString) v1).toByteArray();
                    t.b(v1, "byteArray");
                    if (v1.length < 4) {
                        // loop back -> :goto_e
                    }
                    h v2 = new h(0, 3);
                    List v2 = j.Y(v1, v2);
                    Object v3 = v2.get(0);
                    byte v3 = ((Number) v3).byteValue();
                    if (v3 == 73) {
                        Object v3 = v2.get(1);
                        byte v3 = ((Number) v3).byteValue();
                        if (v3 == 68) {
                            Object v2 = v2.get(2);
                            byte v2 = ((Number) v2).byteValue();
                            if (v2 == 51) {
                                // loop back -> :goto_e
                            }
                        }
                    }
                    Object v2 = ((Map$Entry) v0).getValue();
                    String v2 = ((ByteString) v2).utf8();
                    t.b(v2, "entry.value.utf8()");
                    Object v3 = ((Map$Entry) v0).getKey();
                    t.b(v3, "entry.key");
                    String v2 = this.i(v2, ((String) v3));
                    Bitmap v1 = this.d(v1, v2);
                    if (v1 == 0) { /* -> :cond_e */ }
                    Object v0 = ((Map$Entry) v0).getKey();
                    t.b(v0, "entry.key");
                    this.k.put(v0, v1);
                    // loop back -> :goto_e
                }
            }
        }
    }

    private final void t(org.json.JSONObject p0) {
        JSONObject p0 = p0.optJSONObject("images");
        if (p0 != 0) {
            Iterator v0 = p0.keys();
            t.b(v0, "imgJson.keys()");
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                Object v1 = p0.get(((String) v1));
                String v1 = v1.toString();
                t.b(((String) v1), "imgKey");
                String v1 = this.i(v1, ((String) v1));
                int v3 = v1.length();
                if (v3 == 0) {
                } else {
                }
                if (0 != 0) {
                    return;
                }
                String v2 = k.z(((String) v1), ".matte", "", 0, 4, 0);
                Bitmap v1 = this.c(v1);
                if (v1 == 0) { /* -> :cond_11 */ }
                this.k.put(v2, v1);
                // loop back -> :goto_11
            }
        }
    }

    private final void v(com.opensource.svgaplayer.proto.MovieEntity p0) {
        if (p0.sprites != 0) {
            int v1 = s.t(((Iterable) p0.sprites), 10);
            ArrayList v0 = new ArrayList(v1);
            Iterator p0 = ((Iterable) p0.sprites).iterator();
            boolean v1 = p0.hasNext();
            if (v1 != 0) {
                Object v1 = p0.next();
                t.b(((SpriteEntity) v1), "it");
                f v2 = new f(((SpriteEntity) v1));
                v0.add(v2);
                // loop back -> :goto_15
                List v0 = s.j();
            }
            this.g = v0;
        }
    }

    private final void w(org.json.JSONObject p0) {
        ArrayList v0 = new ArrayList();
        JSONArray p0 = p0.optJSONArray("sprites");
        if (p0 != 0) {
            int v1 = p0.length();
            if (0 < v1) {
                JSONObject v3 = p0.optJSONObject(0);
                if (v3 != 0) {
                    f v4 = new f(v3);
                    v0.add(v4);
                }
                // loop back -> :goto_12
            }
        }
        List p0 = s.l0(v0);
        this.g = p0;
    }

    private final void y(com.opensource.svgaplayer.proto.MovieEntity p0, mb.a p1) {
        if (p0.audios != 0) {
            boolean v0 = p0.audios.isEmpty();
            if (v0 != 0) {
            } else {
                this.B(p0, p1);
                HashMap v0 = this.g(p0);
                int v1 = v0.size();
                if (v1 == 0) {
                    p1.invoke();
                    return;
                }
                int v1 = s.t(((Iterable) p0.audios), 10);
                ArrayList p1 = new ArrayList(v1);
                Iterator p0 = ((Iterable) p0.audios).iterator();
                boolean v1 = p0.hasNext();
                if (v1 != 0) {
                    Object v1 = p0.next();
                    t.b(((AudioEntity) v1), "audio");
                    a v1 = this.e(((AudioEntity) v1), v0);
                    p1.add(v1);
                    // loop back -> :goto_2f
                }
                this.h = p1;
                return;
            }
        }
        p1.invoke();
    }

    private final void z(org.json.JSONObject p0) {
        JSONObject v0 = p0.optJSONObject("viewBox");
        if (v0 != 0) {
            double v9 = v0.optDouble("width", 0, v3);
            double v11 = v0.optDouble("height", 0, v3);
            new d().<init>(0, v6, 0, v8, v9, v10, v11, v12);
            this.d = new d();
        }
        int v0 = p0.optInt("fps", 20);
        this.e = v0;
        int p0 = p0.optInt("frames", 0);
        this.f = p0;
    }

    public final void b() {
        boolean v0 = h.e.b();
        if (v0 != 0) {
            Iterator v0 = ((Iterable) this.h).iterator();
            boolean v2 = v0.hasNext();
            if (v2 != 0) {
                Object v2 = v0.next();
                Integer v2 = ((a) v2).c();
                if (v2 == 0) { /* -> :cond_11 */ }
                int v2 = v2.intValue();
                h.e.f(v2);
                // loop back -> :goto_11
            }
            this.j = 0;
        }
        if (this.i != 0) {
            this.i.release();
        }
        this.i = 0;
        List v0 = s.j();
        this.h = v0;
        List v0 = s.j();
        this.g = v0;
        this.k.clear();
    }

    public final boolean k() {
        return this.b;
    }

    public final java.util.List l() {
        return this.h;
    }

    public final int m() {
        return this.e;
    }

    public final int n() {
        return this.f;
    }

    public final java.util.HashMap o() {
        return this.k;
    }

    public final android.media.SoundPool p() {
        return this.i;
    }

    public final java.util.List q() {
        return this.g;
    }

    public final v8.d r() {
        return this.d;
    }

    public final void u(mb.a p0, com.opensource.svgaplayer.SVGAParser$d p1) {
        t.g(p0, "callback");
        this.o = p0;
        if (this.c == 0) {
            if (p0 == 0) {
                t.x("mCallback");
            }
            p0.invoke();
        } else {
            if ("mCallback" == 0) {
                t.r();
            }
            SVGAVideoEntity$prepare$1 p0 = new SVGAVideoEntity$prepare$1(this);
            this.y("mCallback", p0);
        }
    }

    public final void x(boolean p0) {
        this.b = p0;
    }

    // === Inner / Anonymous Class: SVGAVideoEntity$a ===
    // Source file: SourceFile
    public final class SVGAVideoEntity$a implements com.opensource.svgaplayer.h$a {
        final com.opensource.svgaplayer.SVGAVideoEntity a;
        final kotlin.jvm.internal.Ref$IntRef b;
        final com.opensource.svgaplayer.proto.MovieEntity c;
        final mb.a d;

        SVGAVideoEntity$a(com.opensource.svgaplayer.SVGAVideoEntity p0, kotlin.jvm.internal.Ref$IntRef p1, com.opensource.svgaplayer.proto.MovieEntity p2, mb.a p3) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            this.d = p3;
            super();
        }

    }

    // === Inner / Anonymous Class: SVGAVideoEntity$b ===
    // Source file: SourceFile
    final class SVGAVideoEntity$b implements android.media.SoundPool$OnLoadCompleteListener {
        final kotlin.jvm.internal.Ref$IntRef a;
        final com.opensource.svgaplayer.proto.MovieEntity b;
        final mb.a c;

        SVGAVideoEntity$b(kotlin.jvm.internal.Ref$IntRef p0, com.opensource.svgaplayer.proto.MovieEntity p1, mb.a p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public final void onLoadComplete(android.media.SoundPool p0, int p1, int p2) {
            c.a.e("SVGAParser", "pool_complete");
            this.a.element = (this.a.element + 1);
            t.b(this.b.audios, "entity.audios");
            int p0 = ((Collection) this.b.audios).size();
            if ((this.a.element + 1) >= p0) {
                this.c.invoke();
            }
        }

    }
}
