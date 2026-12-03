package com.onesignal;

// Source file: SourceFile
public abstract interface OneSignalApiResponseHandler {
    public abstract void onFailure(int p0, String p1, Throwable p2);

    public abstract void onSuccess(String p0);

}