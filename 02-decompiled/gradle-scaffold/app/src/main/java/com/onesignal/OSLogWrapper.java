package com.onesignal;

// Source file: SourceFile
class OSLogWrapper implements com.onesignal.OSLogger {
    OSLogWrapper() {
        super();
    }

    public void debug(String p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, p0);
    }

    public void error(String p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p0);
    }

    public void error(String p0, Throwable p1) {
        OneSignal.Log(OneSignal$LOG_LEVEL.ERROR, p0, p1);
    }

    public void info(String p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.INFO, p0);
    }

    public void verbose(String p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.VERBOSE, p0);
    }

    public void warning(String p0) {
        OneSignal.Log(OneSignal$LOG_LEVEL.WARN, p0);
    }

}