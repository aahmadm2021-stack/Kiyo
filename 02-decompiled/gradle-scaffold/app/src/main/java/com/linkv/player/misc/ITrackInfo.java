package com.linkv.player.misc;

// Source file: SourceFile
public abstract interface ITrackInfo {
    public static final int MEDIA_TRACK_TYPE_AUDIO;
    public static final int MEDIA_TRACK_TYPE_METADATA;
    public static final int MEDIA_TRACK_TYPE_SUBTITLE;
    public static final int MEDIA_TRACK_TYPE_TIMEDTEXT;
    public static final int MEDIA_TRACK_TYPE_UNKNOWN;
    public static final int MEDIA_TRACK_TYPE_VIDEO;

    public abstract com.linkv.player.misc.IMediaFormat getFormat();

    public abstract String getInfoInline();

    public abstract String getLanguage();

    public abstract int getTrackType();

}