package com.jph.takephoto.model;

import android.net.Uri;
import androidx.collection.a;
import com.jph.takephoto.uitl.TImageFiles;
import com.jph.takephoto.uitl.TUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

// Source file: SourceFile
public class MultipleCrop {
    private com.jph.takephoto.model.TImage$FromType fromType;
    public boolean hasFailed;
    private java.util.ArrayList outUris;
    private java.util.ArrayList tImages;
    private java.util.ArrayList uris;

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;Landroid/app/Activity;Lcom/jph/takephoto/model/TImage$FromType;)V
    private MultipleCrop(java.util.ArrayList p0, android.app.Activity p1, com.jph.takephoto.model.TImage$FromType p2) {
        super();
        this.uris = p0;
        ArrayList v0 = new ArrayList();
        Iterator p0 = p0.iterator();
        boolean v1 = p0.hasNext();
        if (v1 != 0) {
            Object v1 = p0.next();
            File v1 = TImageFiles.getTempFile(p1, ((Uri) v1));
            Uri v1 = Uri.fromFile(v1);
            v0.add(v1);
            // loop back -> :goto_e
        }
        this.outUris = v0;
        ArrayList p0 = TUtils.getTImagesWithUris(v0, p2);
        this.tImages = p0;
        this.fromType = p2;
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;Ljava/util/ArrayList<Landroid/net/Uri;>;Lcom/jph/takephoto/model/TImage$FromType;)V
    private MultipleCrop(java.util.ArrayList p0, java.util.ArrayList p1, com.jph.takephoto.model.TImage$FromType p2) {
        super();
        this.uris = p0;
        this.outUris = p1;
        ArrayList p0 = TUtils.getTImagesWithUris(p1, p2);
        this.tImages = p0;
        this.fromType = p2;
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;Landroid/app/Activity;Lcom/jph/takephoto/model/TImage$FromType;)Lcom/jph/takephoto/model/MultipleCrop;
    public static com.jph.takephoto.model.MultipleCrop of(java.util.ArrayList p0, android.app.Activity p1, com.jph.takephoto.model.TImage$FromType p2) {
        MultipleCrop v0 = new MultipleCrop(p0, p1, p2);
        return v0;
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;Ljava/util/ArrayList<Landroid/net/Uri;>;Lcom/jph/takephoto/model/TImage$FromType;)Lcom/jph/takephoto/model/MultipleCrop;
    public static com.jph.takephoto.model.MultipleCrop of(java.util.ArrayList p0, java.util.ArrayList p1, com.jph.takephoto.model.TImage$FromType p2) {
        MultipleCrop v0 = new MultipleCrop(p0, p1, p2);
        return v0;
    }

    // Signature: ()Ljava/util/ArrayList<Landroid/net/Uri;>;
    public java.util.ArrayList getOutUris() {
        return this.outUris;
    }

    // Signature: ()Ljava/util/ArrayList<Landroid/net/Uri;>;
    public java.util.ArrayList getUris() {
        return this.uris;
    }

    // Signature: ()Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;
    public java.util.ArrayList gettImages() {
        return this.tImages;
    }

    public java.util.Map setCropWithUri(android.net.Uri p0, boolean p1) {
        if (p1 == 0) {
            this.hasFailed = 1;
        }
        int p0 = this.outUris.indexOf(p0);
        Object v1 = this.tImages.get(p0);
        ((TImage) v1).setCropped(p1);
        a p1 = new a();
        Integer v2 = Integer.valueOf(p0);
        p1.put("index", v2);
        int v1 = this.outUris.size();
        if (p0 == (v1 - 1)) {
        } else {
        }
        Boolean p0 = Boolean.valueOf(0);
        p1.put("isLast", p0);
        return p1;
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;)V
    public void setOutUris(java.util.ArrayList p0) {
        this.outUris = p0;
    }

    // Signature: (Ljava/util/ArrayList<Landroid/net/Uri;>;)V
    public void setUris(java.util.ArrayList p0) {
        this.uris = p0;
    }

    // Signature: (Ljava/util/ArrayList<Lcom/jph/takephoto/model/TImage;>;)V
    public void settImages(java.util.ArrayList p0) {
        this.tImages = p0;
    }

}