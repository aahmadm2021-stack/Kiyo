package com.onesignal;

// Source file: SourceFile
public abstract interface PushRegistrator {
    public abstract void registerForPush(android.content.Context p0, String p1, com.onesignal.PushRegistrator$RegisteredHandler p2);

    // === Inner / Anonymous Class: PushRegistrator$RegisteredHandler ===
    // Source file: SourceFile
    public abstract interface PushRegistrator$RegisteredHandler {
        public abstract void complete(String p0, int p1);

    }
}
