package com.jph.takephoto.compress;

// Source file: SourceFile
public abstract interface CompressImage {
    public abstract void compress();

    // === Inner / Anonymous Class: CompressImage$CompressListener ===
    // Source file: SourceFile
    public abstract interface CompressImage$CompressListener {
        // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;Ljava/lang/String;)V
        public abstract void onCompressFailed(java.util.ArrayList p0, String p1);

        // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
        public abstract void onCompressSuccess(java.util.ArrayList p0);

    }
}
