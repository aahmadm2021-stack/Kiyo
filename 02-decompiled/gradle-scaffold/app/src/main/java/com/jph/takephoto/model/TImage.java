package com.jph.takephoto.model;

import android.net.Uri;

// Source file: SourceFile
public class TImage implements java.io.Serializable {
    private String compressPath;
    private boolean compressed;
    private boolean cropped;
    private com.jph.takephoto.model.TImage$FromType fromType;
    private String originalPath;

    private TImage(android.net.Uri p0, com.jph.takephoto.model.TImage$FromType p1) {
        super();
        String p0 = p0.getPath();
        this.originalPath = p0;
        this.fromType = p1;
    }

    private TImage(String p0, com.jph.takephoto.model.TImage$FromType p1) {
        super();
        this.originalPath = p0;
        this.fromType = p1;
    }

    public static com.jph.takephoto.model.TImage of(android.net.Uri p0, com.jph.takephoto.model.TImage$FromType p1) {
        TImage v0 = new TImage(p0, p1);
        return v0;
    }

    public static com.jph.takephoto.model.TImage of(String p0, com.jph.takephoto.model.TImage$FromType p1) {
        TImage v0 = new TImage(p0, p1);
        return v0;
    }

    public String getCompressPath() {
        return this.compressPath;
    }

    public com.jph.takephoto.model.TImage$FromType getFromType() {
        return this.fromType;
    }

    public String getOriginalPath() {
        return this.originalPath;
    }

    public boolean isCompressed() {
        return this.compressed;
    }

    public boolean isCropped() {
        return this.cropped;
    }

    public void setCompressPath(String p0) {
        this.compressPath = p0;
    }

    public void setCompressed(boolean p0) {
        this.compressed = p0;
    }

    public void setCropped(boolean p0) {
        this.cropped = p0;
    }

    public void setFromType(com.jph.takephoto.model.TImage$FromType p0) {
        this.fromType = p0;
    }

    public void setOriginalPath(String p0) {
        this.originalPath = p0;
    }

    public String toString() {
        StringBuilder v0 = new StringBuilder();
        v0.append("TImage{originalPath='");
        v0.append(this.originalPath);
        v0.append(39);
        v0.append(", compressPath='");
        v0.append(this.compressPath);
        v0.append(39);
        v0.append(", fromType=");
        v0.append(this.fromType);
        v0.append(", cropped=");
        v0.append(this.cropped);
        v0.append(", compressed=");
        v0.append(this.compressed);
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

    // === Inner / Anonymous Class: TImage$FromType ===
    // Source file: SourceFile
    // Generic Signature: Ljava/lang/Enum<Lcom/jph/takephoto/model/TImage$FromType;>;
    public final enum TImage$FromType {
        private static final com.jph.takephoto.model.TImage$FromType[] $VALUES;
        public static final com.jph.takephoto.model.TImage$FromType CAMERA;
        public static final com.jph.takephoto.model.TImage$FromType OTHER;

        private static com.jph.takephoto.model.TImage$FromType[] $values() {
            new TImage$FromType[][2][0] = TImage$FromType.CAMERA;
            new TImage$FromType[][2][1] = TImage$FromType.OTHER;
            return new TImage$FromType[][2];
        }

        static {
            TImage$FromType v0 = new TImage$FromType("CAMERA", 0);
            TImage$FromType.CAMERA = v0;
            TImage$FromType v0 = new TImage$FromType("OTHER", 1);
            TImage$FromType.OTHER = v0;
            TImage$FromType[] v0 = TImage$FromType.$values();
            TImage$FromType.$VALUES = v0;
        }

        // Signature: ()V
        private TImage$FromType(String p0, int p1) {
            super(p0, p1);
        }

        public static com.jph.takephoto.model.TImage$FromType valueOf(String p0) {
            Enum p0 = Enum.valueOf(TImage$FromType.class, p0);
            return ((TImage$FromType) p0);
        }

        public static com.jph.takephoto.model.TImage$FromType[] values() {
            Object v0 = TImage$FromType.$VALUES.clone();
            return ((TImage$FromType[]) v0);
        }

    }
}
