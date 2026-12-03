package com.linkv.player.misc;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.media.MediaPlayer;

// Source file: SourceFile
public class AndroidTrackInfo implements com.linkv.player.misc.ITrackInfo {
    public final android.media.MediaPlayer$TrackInfo mTrackInfo;

    public AndroidTrackInfo(android.media.MediaPlayer$TrackInfo p0) {
        super();
        this.mTrackInfo = p0;
    }

    public static com.linkv.player.misc.AndroidTrackInfo[] fromMediaPlayer(android.media.MediaPlayer p0) {
        MediaPlayer$TrackInfo[] p0 = p0.getTrackInfo();
        AndroidTrackInfo[] p0 = AndroidTrackInfo.fromTrackInfo(p0);
        return p0;
    }

    public static com.linkv.player.misc.AndroidTrackInfo[] fromTrackInfo(android.media.MediaPlayer$TrackInfo[] p0) {
        if (p0 == 0) {
            return 0;
        }
        if (0 < 0.length) {
            AndroidTrackInfo v2 = new AndroidTrackInfo(0[0]);
            new AndroidTrackInfo[][0.length][0] = v2;
            // loop back -> :goto_8
        }
        return new AndroidTrackInfo[][0.length];
    }

    @TargetApi(19)
    public com.linkv.player.misc.IMediaFormat getFormat() {
        if (this.mTrackInfo == 0) {
            return 0;
        }
        MediaFormat v0 = this.mTrackInfo.getFormat();
        if (v0 == 0) {
            return 0;
        }
        AndroidMediaFormat v1 = new AndroidMediaFormat(v0);
        return v1;
    }

    @TargetApi(16)
    public String getInfoInline() {
        if (this.mTrackInfo != 0) {
            String v0 = this.mTrackInfo.toString();
            return v0;
        }
        return "null";
    }

    @TargetApi(16)
    public String getLanguage() {
        if (this.mTrackInfo == 0) {
            return "und";
        }
        String v0 = "und".getLanguage();
        return v0;
    }

    @TargetApi(16)
    public int getTrackType() {
        if (this.mTrackInfo == 0) {
            return 0;
        }
        int v0 = 0.getTrackType();
        return v0;
    }

    @TargetApi(16)
    public String toString() {
        StringBuilder v0 = new StringBuilder(128);
        String v1 = AndroidTrackInfo.class.getSimpleName();
        v0.append(v1);
        v0.append(123);
        if (this.mTrackInfo != 0) {
            String v1 = this.mTrackInfo.toString();
            v0.append(v1);
        } else {
            v0.append("null");
        }
        v0.append(125);
        String v0 = v0.toString();
        return v0;
    }

}