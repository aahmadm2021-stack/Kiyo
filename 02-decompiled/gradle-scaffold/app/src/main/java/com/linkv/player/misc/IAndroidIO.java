package com.linkv.player.misc;

// Source file: SourceFile
public abstract interface IAndroidIO {
    public abstract int close();

    public abstract int open(String p0);

    public abstract int read(byte[] p0, int p1);

    public abstract long seek(long p0, int p1);

}