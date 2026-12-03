package com.onesignal;

import android.app.Activity;
import android.content.Intent;

// Source file: SourceFile
public class NotificationOpenedActivityHMS extends android.app.Activity {
    public NotificationOpenedActivityHMS() {
        super();
    }

    private void processIntent() {
        Intent v0 = this.getIntent();
        this.processOpen(v0);
        this.finish();
    }

    private void processOpen(android.content.Intent p0) {
        NotificationPayloadProcessorHMS.handleHMSNotificationOpenIntent(this, p0);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.processIntent();
    }

    protected void onNewIntent(android.content.Intent p0) {
        this.onNewIntent(p0);
        this.processIntent();
    }

}