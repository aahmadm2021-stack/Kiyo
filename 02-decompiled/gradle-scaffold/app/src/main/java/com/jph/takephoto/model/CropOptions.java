package com.jph.takephoto.model;

// Source file: SourceFile
public class CropOptions implements java.io.Serializable {
    private int aspectX;
    private int aspectY;
    private int outputX;
    private int outputY;
    private boolean withOwnCrop;

    private CropOptions() {
        super();
    }

    CropOptions(com.jph.takephoto.model.a p0) {
        super();
    }

    public int getAspectX() {
        return this.aspectX;
    }

    public int getAspectY() {
        return this.aspectY;
    }

    public int getOutputX() {
        return this.outputX;
    }

    public int getOutputY() {
        return this.outputY;
    }

    public boolean isWithOwnCrop() {
        return this.withOwnCrop;
    }

    public void setAspectX(int p0) {
        this.aspectX = p0;
    }

    public void setAspectY(int p0) {
        this.aspectY = p0;
    }

    public void setOutputX(int p0) {
        this.outputX = p0;
    }

    public void setOutputY(int p0) {
        this.outputY = p0;
    }

    public void setWithOwnCrop(boolean p0) {
        this.withOwnCrop = p0;
    }

    // === Inner / Anonymous Class: CropOptions$Builder ===
    // Source file: SourceFile
    public class CropOptions$Builder {
        private com.jph.takephoto.model.CropOptions options;

        public CropOptions$Builder() {
            super();
            CropOptions v0 = new CropOptions(0);
            this.options = v0;
        }

        public com.jph.takephoto.model.CropOptions create() {
            return this.options;
        }

        public com.jph.takephoto.model.CropOptions$Builder setAspectX(int p0) {
            this.options.setAspectX(p0);
            return this;
        }

        public com.jph.takephoto.model.CropOptions$Builder setAspectY(int p0) {
            this.options.setAspectY(p0);
            return this;
        }

        public com.jph.takephoto.model.CropOptions$Builder setOutputX(int p0) {
            this.options.setOutputX(p0);
            return this;
        }

        public com.jph.takephoto.model.CropOptions$Builder setOutputY(int p0) {
            this.options.setOutputY(p0);
            return this;
        }

        public com.jph.takephoto.model.CropOptions$Builder setWithOwnCrop(boolean p0) {
            this.options.setWithOwnCrop(p0);
            return this;
        }

    }
}
