package com.linkv.player.misc;

// Source file: SourceFile
public abstract interface IMediaDataSource {
    public abstract void close();

    public abstract long getSize();

    public abstract int readAt(long p0, byte[] p1, int p2, int p3);

}