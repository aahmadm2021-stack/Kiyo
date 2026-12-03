package com.jph.takephoto.model;

// Source file: SourceFile
public class LubanOptions implements java.io.Serializable {
    private int maxHeight;
    private int maxSize;
    private int maxWidth;

    private LubanOptions() {
        super();
    }

    LubanOptions(com.jph.takephoto.model.b p0) {
        super();
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public void setMaxHeight(int p0) {
        this.maxHeight = p0;
    }

    public void setMaxSize(int p0) {
        this.maxSize = p0;
    }

    public void setMaxWidth(int p0) {
        this.maxWidth = p0;
    }

    // === Inner / Anonymous Class: LubanOptions$Builder ===
    // Source file: SourceFile
    public class LubanOptions$Builder {
        private com.jph.takephoto.model.LubanOptions options;

        public LubanOptions$Builder() {
            super();
            LubanOptions v0 = new LubanOptions(0);
            this.options = v0;
        }

        public com.jph.takephoto.model.LubanOptions create() {
            return this.options;
        }

        public com.jph.takephoto.model.LubanOptions$Builder setMaxHeight(int p0) {
            this.options.setMaxHeight(p0);
            return this;
        }

        public com.jph.takephoto.model.LubanOptions$Builder setMaxSize(int p0) {
            this.options.setMaxSize(p0);
            return this;
        }

        public com.jph.takephoto.model.LubanOptions$Builder setMaxWidth(int p0) {
            this.options.setMaxWidth(p0);
            return this;
        }

    }
}
