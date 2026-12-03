package com.linkv.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;

// Source file: SourceFile
public class AndroidMediaFormat implements com.linkv.player.misc.IMediaFormat {
    public final android.media.MediaFormat mMediaFormat;

    public AndroidMediaFormat(android.media.MediaFormat p0) {
        super();
        this.mMediaFormat = p0;
    }

    @TargetApi(16)
    public int getInteger(String p0) {
        if (this.mMediaFormat == 0) {
            return 0;
        }
        int p0 = this.mMediaFormat.getInteger(0);
        return p0;
    }

    @TargetApi(16)
    public String getString(String p0) {
        if (this.mMediaFormat == 0) {
            return 0;
        }
        String p0 = this.mMediaFormat.getString(0);
        return p0;
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder v0 = new StringBuilder(128);
        String v1 = AndroidMediaFormat.class.getName();
        v0.append(v1);
        v0.append(123);
        if (this.mMediaFormat != 0) {
            String v1 = this.mMediaFormat.toString();
            v0.append(v1);
        } else {
            v0.append("null");
        }
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}