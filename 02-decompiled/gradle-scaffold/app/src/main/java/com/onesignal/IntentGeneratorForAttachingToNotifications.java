package com.onesignal;

import android.app.PendingIntent;
import android.content.Intent;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class IntentGeneratorForAttachingToNotifications {
    private final android.content.Context context;
    private final Class notificationOpenedClassAndroid22AndOlder;
    private final Class notificationOpenedClassAndroid23Plus;

    public IntentGeneratorForAttachingToNotifications(android.content.Context p0) {
        t.f(p0, "context");
        super();
        this.context = p0;
        this.notificationOpenedClassAndroid23Plus = NotificationOpenedReceiver.class;
        this.notificationOpenedClassAndroid22AndOlder = NotificationOpenedReceiverAndroid22AndOlder.class;
    }

    private final android.content.Intent getNewBaseIntentAndroidAPI22AndOlder() {
        Intent v0 = new Intent(this.context, this.notificationOpenedClassAndroid22AndOlder);
        v0.addFlags(403177472);
        return v0;
    }

    private final android.content.Intent getNewBaseIntentAndroidAPI23Plus() {
        Intent v0 = new Intent(this.context, this.notificationOpenedClassAndroid23Plus);
        return v0;
    }

    public final android.content.Context getContext() {
        return this.context;
    }

    public final android.app.PendingIntent getNewActionPendingIntent(int p0, android.content.Intent p1) {
        t.f(p1, "oneSignalIntent");
        PendingIntent p0 = PendingIntent.getActivity(this.context, p0, p1, 201326592);
        return p0;
    }

    public final android.content.Intent getNewBaseIntent(int p0) {
        Intent v0 = this.getNewBaseIntentAndroidAPI23Plus();
        Intent p0 = v0.putExtra("androidNotificationId", p0);
        Intent p0 = p0.addFlags(603979776);
        t.e(p0, "intent\n            .putE…Y_CLEAR_TOP\n            )");
        return p0;
    }

}