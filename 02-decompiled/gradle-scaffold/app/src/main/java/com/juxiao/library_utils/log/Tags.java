package com.juxiao.library_utils.log;

// Source file: SourceFile
public class Tags {
    public final Object[] mTags;

    public Tags(Object[] p0) {
        super();
        this.mTags = p0;
    }

    public String toString() {
        if (this.mTags != 0) {
            if (this.mTags.length == 0) {
            } else {
                StringBuilder v0 = new StringBuilder();
                if (0 < this.mTags.length) {
                    v0.append(91);
                    v0.append(this.mTags[0]);
                    v0.append(93);
                    // loop back -> :goto_11
                }
                String v0 = v0.toString();
                return v0;
            }
        }
        return "EmptyTags";
    }

}