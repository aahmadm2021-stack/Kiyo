package com.onesignal;

import java.lang.reflect.Method;

// Source file: SourceFile
class GoogleApiClientCompatProxy {
    private final com.google.android.gms.common.api.GoogleApiClient googleApiClient;
    private final Class googleApiClientListenerClass;

    GoogleApiClientCompatProxy(com.google.android.gms.common.api.GoogleApiClient p0) {
        super();
        this.googleApiClient = p0;
        Class p0 = p0.getClass();
        this.googleApiClientListenerClass = p0;
    }

    void connect() {
        try {
            Method v0 = this.googleApiClientListenerClass.getMethod("connect", new Class[][0]);
            v0.invoke(this.googleApiClient, new Object[][0]);
        }
        catch (Throwable e) {
            e.printStackTrace();
        }
    }

    void disconnect() {
        try {
            Method v0 = this.googleApiClientListenerClass.getMethod("disconnect", new Class[][0]);
            v0.invoke(this.googleApiClient, new Object[][0]);
        }
        catch (Throwable e) {
            e.printStackTrace();
        }
    }

    com.google.android.gms.common.api.GoogleApiClient realInstance() {
        return this.googleApiClient;
    }

}