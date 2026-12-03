package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public abstract class NotificationOpenedReceiverBase extends android.app.Activity {
    public NotificationOpenedReceiverBase() {
        super();
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Intent p0 = this.getIntent();
        NotificationOpenedProcessor.processFromContext(this, p0);
        this.finish();
    }

    protected void onNewIntent(android.content.Intent p0) {
        t.f(p0, "intent");
        this.onNewIntent(p0);
        Intent p0 = this.getIntent();
        NotificationOpenedProcessor.processFromContext(this, p0);
        this.finish();
    }

}