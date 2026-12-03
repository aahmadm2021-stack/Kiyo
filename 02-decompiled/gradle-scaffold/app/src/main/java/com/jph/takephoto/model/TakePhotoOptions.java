package com.jph.takephoto.model;

// Source file: SourceFile
public class TakePhotoOptions implements java.io.Serializable {
    @Deprecated
    private boolean correctImage;
    private boolean withOwnGallery;

    private TakePhotoOptions() {
        super();
    }

    TakePhotoOptions(com.jph.takephoto.model.c p0) {
        super();
    }

    public boolean isCorrectImage() {
        return this.correctImage;
    }

    public boolean isWithOwnGallery() {
        return this.withOwnGallery;
    }

    public void setCorrectImage(boolean p0) {
        this.correctImage = p0;
    }

    public void setWithOwnGallery(boolean p0) {
        this.withOwnGallery = p0;
    }

    // === Inner / Anonymous Class: TakePhotoOptions$Builder ===
    // Source file: SourceFile
    public class TakePhotoOptions$Builder implements java.io.Serializable {
        private com.jph.takephoto.model.TakePhotoOptions options;

        public TakePhotoOptions$Builder() {
            super();
            TakePhotoOptions v0 = new TakePhotoOptions(0);
            this.options = v0;
        }

        public com.jph.takephoto.model.TakePhotoOptions create() {
            return this.options;
        }

        public com.jph.takephoto.model.TakePhotoOptions$Builder setCorrectImage(boolean p0) {
            this.options.setCorrectImage(p0);
            return this;
        }

        public com.jph.takephoto.model.TakePhotoOptions$Builder setWithOwnGallery(boolean p0) {
            this.options.setWithOwnGallery(p0);
            return this;
        }

    }
}
