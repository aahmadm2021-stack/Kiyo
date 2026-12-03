package com.jph.takephoto.compress;

import com.jph.takephoto.model.LubanOptions;
import com.jph.takephoto.model.TImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ub.a;

// Source file: SourceFile
public class CompressWithLuBan implements com.jph.takephoto.compress.CompressImage {
    private final android.content.Context context;
    private final java.util.ArrayList files;
    private final java.util.ArrayList images;
    private final com.jph.takephoto.compress.CompressImage$CompressListener listener;
    private final com.jph.takephoto.model.LubanOptions options;

    // Signature: (Landroid/content/Context;Lcom/jph/takephoto/compress/CompressConfig;Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;Lcom/jph/takephoto/compress/CompressImage$CompressListener;)V
    public CompressWithLuBan(android.content.Context p0, com.jph.takephoto.compress.CompressConfig p1, java.util.ArrayList p2, com.jph.takephoto.compress.CompressImage$CompressListener p3) {
        super();
        ArrayList v0 = new ArrayList();
        this.files = v0;
        LubanOptions p1 = p1.getLubanOptions();
        this.options = p1;
        this.images = p2;
        this.listener = p3;
        this.context = p0;
    }

    static java.util.ArrayList a(com.jph.takephoto.compress.CompressWithLuBan p0) {
        return p0.images;
    }

    static com.jph.takephoto.compress.CompressImage$CompressListener b(com.jph.takephoto.compress.CompressWithLuBan p0) {
        return p0.listener;
    }

    static void c(com.jph.takephoto.compress.CompressWithLuBan p0, java.util.List p1) {
        p0.handleCompressCallBack(p1);
    }

    private void compressMulti() {
        a v0 = a.d(this.context, this.files);
        a v0 = v0.i(4);
        int v1 = this.options.getMaxSize();
        a v0 = v0.k((v1 / 1000));
        int v1 = this.options.getMaxHeight();
        a v0 = v0.j(v1);
        int v1 = this.options.getMaxWidth();
        a v0 = v0.l(v1);
        CompressWithLuBan$2 v1 = new CompressWithLuBan$2(this);
        v0.h(v1);
    }

    private void compressOne() {
        Object v1 = this.files.get(0);
        a v0 = a.c(this.context, ((File) v1));
        a v0 = v0.i(4);
        int v1 = this.options.getMaxHeight();
        a v0 = v0.j(v1);
        int v1 = this.options.getMaxWidth();
        a v0 = v0.l(v1);
        int v1 = this.options.getMaxSize();
        a v0 = v0.k((v1 / 1000));
        CompressWithLuBan$1 v1 = new CompressWithLuBan$1(this);
        v0.g(v1);
    }

    // Signature: (Ljava/util/List<Ljava/io/File;>;)V
    private void handleCompressCallBack(java.util.List p0) {
        int v0 = this.images.size();
        if (0 < v0) {
            Object v2 = this.images.get(0);
            ((TImage) v2).setCompressed(1);
            Object v3 = p0.get(0);
            String v3 = ((File) v3).getPath();
            ((TImage) v2).setCompressPath(v3);
            // loop back -> :goto_7
        }
        this.listener.onCompressSuccess(this.images);
    }

    public void compress() {
        if (this.images != 0) {
            boolean v0 = this.images.isEmpty();
            if (v0 != 0) {
            } else {
                Iterator v0 = this.images.iterator();
                boolean v1 = v0.hasNext();
                if (v1 != 0) {
                    Object v1 = v0.next();
                    if (((TImage) v1) == 0) {
                        this.listener.onCompressFailed(this.images, " There are pictures of compress  is null.");
                        return;
                    }
                    String v1 = this.images.getOriginalPath();
                    File v3 = new File(v1);
                    this.files.add(v3);
                    // loop back -> :goto_11
                }
                int v0 = this.images.size();
                if (v0 == 1) {
                    this.compressOne();
                } else {
                    this.compressMulti();
                }
                return;
            }
        }
        this.listener.onCompressFailed(this.images, " images is null");
    }

    // === Inner / Anonymous Class: CompressWithLuBan$1 ===
    // Source file: SourceFile
    class CompressWithLuBan$1 implements ub.d {
        final com.jph.takephoto.compress.CompressWithLuBan this$0;

        CompressWithLuBan$1(com.jph.takephoto.compress.CompressWithLuBan p0) {
            this.this$0 = p0;
            super();
        }

        public void onError(Throwable p0) {
            CompressImage$CompressListener v0 = CompressWithLuBan.b(this.this$0);
            ArrayList v1 = CompressWithLuBan.a(this.this$0);
            StringBuilder v2 = new StringBuilder();
            String p0 = p0.getMessage();
            v2.append(p0);
            v2.append(" is compress failures");
            String p0 = v2.toString();
            v0.onCompressFailed(v1, p0);
        }

        public void onStart() {
            return;
        }

        public void onSuccess(java.io.File p0) {
            ArrayList v0 = CompressWithLuBan.a(this.this$0);
            Object v0 = v0.get(0);
            String p0 = p0.getPath();
            ((TImage) v0).setCompressPath(p0);
            ((TImage) v0).setCompressed(1);
            CompressImage$CompressListener p0 = CompressWithLuBan.b(this.this$0);
            ArrayList v0 = CompressWithLuBan.a(this.this$0);
            p0.onCompressSuccess(v0);
        }

    }

    // === Inner / Anonymous Class: CompressWithLuBan$2 ===
    // Source file: SourceFile
    class CompressWithLuBan$2 implements ub.e {
        final com.jph.takephoto.compress.CompressWithLuBan this$0;

        CompressWithLuBan$2(com.jph.takephoto.compress.CompressWithLuBan p0) {
            this.this$0 = p0;
            super();
        }

        public void onError(Throwable p0) {
            CompressImage$CompressListener v0 = CompressWithLuBan.b(this.this$0);
            ArrayList v1 = CompressWithLuBan.a(this.this$0);
            StringBuilder v2 = new StringBuilder();
            String p0 = p0.getMessage();
            v2.append(p0);
            v2.append(" is compress failures");
            String p0 = v2.toString();
            v0.onCompressFailed(v1, p0);
        }

        public void onStart() {
            return;
        }

        // Signature: (Ljava/util/List<Ljava/io/File;>;)V
        public void onSuccess(java.util.List p0) {
            CompressWithLuBan.c(this.this$0, p0);
        }

    }
}
