package com.onesignal;

// Source file: SourceFile
public abstract interface OSLogger {
    public abstract void debug(String p0);

    public abstract void error(String p0);

    public abstract void error(String p0, Throwable p1);

    public abstract void info(String p0);

    public abstract void verbose(String p0);

    public abstract void warning(String p0);

}