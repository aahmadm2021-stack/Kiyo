package com.jph.takephoto.compress;

import android.text.TextUtils;
import com.jph.takephoto.model.LubanOptions;
import com.jph.takephoto.model.TImage;
import com.juxiao.library_utils.log.LogUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

// Source file: SourceFile
public class CompressImageImpl implements com.jph.takephoto.compress.CompressImage {
    public static final String TAG;
    private com.jph.takephoto.compress.CompressImageUtil compressImageUtil;
    private java.util.ArrayList images;
    private com.jph.takephoto.compress.CompressImage$CompressListener listener;

    // Signature: (Landroid/content/Context;Lcom/jph/takephoto/compress/CompressConfig;Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;Lcom/jph/takephoto/compress/CompressImage$CompressListener;)V
    private CompressImageImpl(android.content.Context p0, com.jph.takephoto.compress.CompressConfig p1, java.util.ArrayList p2, com.jph.takephoto.compress.CompressImage$CompressListener p3) {
        super();
        CompressImageUtil v0 = new CompressImageUtil(p0, p1);
        this.compressImageUtil = v0;
        this.images = p2;
        this.listener = p3;
    }

    static void a(com.jph.takephoto.compress.CompressImageImpl p0, com.jph.takephoto.model.TImage p1, boolean p2, String[] p3) {
        p0.continueCompress(p1, p2, p3);
    }

    private void compress(com.jph.takephoto.model.TImage p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("CLASS : CompressImageImpl --> METHOD_NAME : compress --> FILED : image ");
        v0.append(p0);
        String v0 = v0.toString();
        LogUtil.w("CompressImage", v0);
        String v0 = p0.getOriginalPath();
        boolean v0 = TextUtils.isEmpty(v0);
        if (v0 != 0) {
            this.continueCompress(p0, 0, new String[][0]);
            return;
        }
        String v2 = p0.getOriginalPath();
        File v0 = new File(v2);
        boolean v2 = v0.exists();
        if (v2 != 0) {
            boolean v0 = v0.isFile();
            if (v0 == 0) {
            } else {
                String v1 = p0.getOriginalPath();
                CompressImageImpl$1 v2 = new CompressImageImpl$1(this, p0);
                this.compressImageUtil.compress(v1, v2);
                return;
            }
        }
        this.continueCompress(p0, v1, new String[][v1]);
    }

    private void continueCompress(com.jph.takephoto.model.TImage p0, boolean p1, String[] p2) {
        p0.setCompressed(p1);
        int p0 = this.images.indexOf(p0);
        int p1 = this.images.size();
        if (p0 == (p1 - 1)) {
        } else {
        }
        if (0 != 0) {
            this.handleCompressCallBack(p2);
        } else {
            Object p0 = this.images.get((p0 + 1));
            this.compress(((TImage) p0));
        }
    }

    private void handleCompressCallBack(String[] p0) {
        if (p0.length > 0) {
            this.listener.onCompressFailed(this.images, p0[0]);
            return;
        }
        Iterator p0 = this.images.iterator();
        boolean v0 = p0.hasNext();
        if (v0 != 0) {
            Object v0 = p0.next();
            boolean v1 = ((TImage) v0).isCompressed();
            if (v1 != 0) { /* -> :cond_14 */ }
            StringBuilder v2 = new StringBuilder();
            String v0 = ((TImage) v0).getCompressPath();
            v2.append(v0);
            v2.append(" is compress failures");
            String v0 = v2.toString();
            this.listener.onCompressFailed(this.images, v0);
            return;
        }
        this.listener.onCompressSuccess(this.images);
    }

    // Signature: (Landroid/content/Context;Lcom/jph/takephoto/compress/CompressConfig;Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;Lcom/jph/takephoto/compress/CompressImage$CompressListener;)Lcom/jph/takephoto/compress/CompressImage;
    public static com.jph.takephoto.compress.CompressImage of(android.content.Context p0, com.jph.takephoto.compress.CompressConfig p1, java.util.ArrayList p2, com.jph.takephoto.compress.CompressImage$CompressListener p3) {
        LubanOptions v0 = p1.getLubanOptions();
        if (v0 != 0) {
            CompressWithLuBan v0 = new CompressWithLuBan(p0, p1, p2, p3);
            return v0;
        }
        CompressImageImpl v0 = new CompressImageImpl(p0, p1, p2, p3);
        return v0;
    }

    public void compress() {
        if (this.images != 0) {
            boolean v0 = this.images.isEmpty();
            if (v0 != 0) {
                this.listener.onCompressFailed(this.images, " images is null");
            }
            Iterator v0 = this.images.iterator();
            boolean v1 = v0.hasNext();
            if (v1 != 0) {
                Object v1 = v0.next();
                if (((TImage) v1) != 0) { /* -> :cond_19 */ }
                this.listener.onCompressFailed(this.images, " There are pictures of compress  is null.");
                return;
            }
            Object v0 = this.images.get(0);
            this.compress(((TImage) v0));
        }
    }

    // === Inner / Anonymous Class: CompressImageImpl$1 ===
    // Source file: SourceFile
    class CompressImageImpl$1 implements com.jph.takephoto.compress.CompressImageUtil$CompressListener {
        final com.jph.takephoto.compress.CompressImageImpl this$0;
        final com.jph.takephoto.model.TImage val$image;

        // Signature: ()V
        CompressImageImpl$1(com.jph.takephoto.compress.CompressImageImpl p0, com.jph.takephoto.model.TImage p1) {
            this.this$0 = p0;
            this.val$image = p1;
            super();
        }

        public void onCompressFailed(String p0, String p1) {
            String[] p1 = new String[]{p1};
            CompressImageImpl.a(this.this$0, this.val$image, 0, p1);
        }

        public void onCompressSuccess(String p0) {
            this.val$image.setCompressPath(p0);
            CompressImageImpl.a(this.this$0, this.val$image, 1, new String[][0]);
        }

    }
}
