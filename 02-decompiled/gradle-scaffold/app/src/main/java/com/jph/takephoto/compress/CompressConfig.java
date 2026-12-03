package com.jph.takephoto.compress;

// Source file: SourceFile
public class CompressConfig implements java.io.Serializable {
    private boolean enablePixelCompress;
    private boolean enableQualityCompress;
    private boolean enableReserveRaw;
    private com.jph.takephoto.model.LubanOptions lubanOptions;
    private int maxPixel;
    private int maxSize;

    private CompressConfig() {
        super();
        this.maxPixel = 1280;
        this.maxSize = 512000;
        this.enablePixelCompress = 1;
        this.enableQualityCompress = 1;
        this.enableReserveRaw = 1;
    }

    CompressConfig(com.jph.takephoto.compress.a p0) {
        super();
    }

    private CompressConfig(com.jph.takephoto.model.LubanOptions p0) {
        super();
        this.maxPixel = 1280;
        this.maxSize = 512000;
        this.enablePixelCompress = 1;
        this.enableQualityCompress = 1;
        this.enableReserveRaw = 1;
        this.lubanOptions = p0;
    }

    public static com.jph.takephoto.compress.CompressConfig ofDefaultConfig() {
        CompressConfig v0 = new CompressConfig();
        return v0;
    }

    public static com.jph.takephoto.compress.CompressConfig ofLuban(com.jph.takephoto.model.LubanOptions p0) {
        CompressConfig v0 = new CompressConfig(p0);
        return v0;
    }

    public void enablePixelCompress(boolean p0) {
        this.enablePixelCompress = p0;
    }

    public void enableQualityCompress(boolean p0) {
        this.enableQualityCompress = p0;
    }

    public void enableReserveRaw(boolean p0) {
        this.enableReserveRaw = p0;
    }

    public com.jph.takephoto.model.LubanOptions getLubanOptions() {
        return this.lubanOptions;
    }

    public int getMaxPixel() {
        return this.maxPixel;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public boolean isEnablePixelCompress() {
        return this.enablePixelCompress;
    }

    public boolean isEnableQualityCompress() {
        return this.enableQualityCompress;
    }

    public boolean isEnableReserveRaw() {
        return this.enableReserveRaw;
    }

    public void setLubanOptions(com.jph.takephoto.model.LubanOptions p0) {
        this.lubanOptions = p0;
    }

    public com.jph.takephoto.compress.CompressConfig setMaxPixel(int p0) {
        this.maxPixel = p0;
        return this;
    }

    public void setMaxSize(int p0) {
        this.maxSize = p0;
    }

    // === Inner / Anonymous Class: CompressConfig$Builder ===
    // Source file: SourceFile
    public class CompressConfig$Builder {
        private com.jph.takephoto.compress.CompressConfig config;

        public CompressConfig$Builder() {
            super();
            CompressConfig v0 = new CompressConfig(0);
            this.config = v0;
        }

        public com.jph.takephoto.compress.CompressConfig create() {
            return this.config;
        }

        public com.jph.takephoto.compress.CompressConfig$Builder enablePixelCompress(boolean p0) {
            this.config.enablePixelCompress(p0);
            return this;
        }

        public com.jph.takephoto.compress.CompressConfig$Builder enableQualityCompress(boolean p0) {
            this.config.enableQualityCompress(p0);
            return this;
        }

        public com.jph.takephoto.compress.CompressConfig$Builder enableReserveRaw(boolean p0) {
            this.config.enableReserveRaw(p0);
            return this;
        }

        public com.jph.takephoto.compress.CompressConfig$Builder setMaxPixel(int p0) {
            this.config.setMaxPixel(p0);
            return this;
        }

        public com.jph.takephoto.compress.CompressConfig$Builder setMaxSize(int p0) {
            this.config.setMaxSize(p0);
            return this;
        }

    }
}
