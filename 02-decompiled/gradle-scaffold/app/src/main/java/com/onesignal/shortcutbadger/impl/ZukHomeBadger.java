package com.onesignal.shortcutbadger.impl;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;

// Source file: SourceFile
public class ZukHomeBadger implements com.onesignal.shortcutbadger.Badger {
    private final android.net.Uri CONTENT_URI;

    public ZukHomeBadger() {
        super();
        Uri v0 = Uri.parse("content://com.android.badge/badge");
        this.CONTENT_URI = v0;
    }

    @TargetApi(11)
    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        Bundle p1 = new Bundle();
        p1.putInt("app_badge_count", p2);
        ContentResolver p0 = p0.getContentResolver();
        p0.call(this.CONTENT_URI, "setAppBadgeCount", 0, p1);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        List v0 = Collections.singletonList("com.zui.launcher");
        return v0;
    }

}