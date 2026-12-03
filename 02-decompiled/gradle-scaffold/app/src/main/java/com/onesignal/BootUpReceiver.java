package com.onesignal;

import android.content.BroadcastReceiver;

// Source file: SourceFile
public class BootUpReceiver extends android.content.BroadcastReceiver {
    public BootUpReceiver() {
        super();
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        OSNotificationRestoreWorkManager.beginEnqueueingWork(p0, 1);
    }

}