package com.onesignal;

import android.content.BroadcastReceiver;

// Source file: SourceFile
public class NotificationDismissReceiver extends android.content.BroadcastReceiver {
    public NotificationDismissReceiver() {
        super();
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        NotificationOpenedProcessor.processFromContext(p0, p1);
    }

}