package com.linkv.player.misc;

// Source file: SourceFile
public abstract interface IMediaFormat {
    public static final String KEY_HEIGHT;
    public static final String KEY_MIME;
    public static final String KEY_WIDTH;

    public abstract int getInteger(String p0);

    public abstract String getString(String p0);

}