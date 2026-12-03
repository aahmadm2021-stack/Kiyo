package com.jph.takephoto.model;

import java.util.ArrayList;

// Source file: SourceFile
public class TResult {
    private com.jph.takephoto.model.TImage image;
    private java.util.ArrayList images;

    // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
    private TResult(java.util.ArrayList p0) {
        super();
        this.images = p0;
        if (p0 != 0) {
            boolean v0 = p0.isEmpty();
            if (v0 == 0) {
                Object p0 = p0.get(0);
                this.image = ((TImage) p0);
            }
        }
    }

    public static com.jph.takephoto.model.TResult of(com.jph.takephoto.model.TImage p0) {
        ArrayList v0 = new ArrayList(1);
        v0.add(p0);
        TResult p0 = new TResult(v0);
        return p0;
    }

    // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)Lcom/jph/takephoto/model/TResult;
    public static com.jph.takephoto.model.TResult of(java.util.ArrayList p0) {
        TResult v0 = new TResult(p0);
        return v0;
    }

    public com.jph.takephoto.model.TImage getImage() {
        return this.image;
    }

    // Signature: ()Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;
    public java.util.ArrayList getImages() {
        return this.images;
    }

    public void setImage(com.jph.takephoto.model.TImage p0) {
        this.image = p0;
    }

    // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
    public void setImages(java.util.ArrayList p0) {
        this.images = p0;
    }

}