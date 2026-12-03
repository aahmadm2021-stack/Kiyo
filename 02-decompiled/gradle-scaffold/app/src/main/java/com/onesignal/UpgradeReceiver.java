package com.onesignal;

import android.content.BroadcastReceiver;

// Source file: SourceFile
public class UpgradeReceiver extends android.content.BroadcastReceiver {
    public UpgradeReceiver() {
        super();
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        if (Build$VERSION.SDK_INT == 24) {
            return;
        }
        OSNotificationRestoreWorkManager.beginEnqueueingWork(p0, 1);
    }

}