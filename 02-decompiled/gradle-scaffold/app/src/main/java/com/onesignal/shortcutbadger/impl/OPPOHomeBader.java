package com.onesignal.shortcutbadger.impl;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import com.onesignal.shortcutbadger.ShortcutBadgeException;
import com.onesignal.shortcutbadger.util.BroadcastHelper;
import java.util.Collections;
import java.util.List;

// Source file: SourceFile
public class OPPOHomeBader implements com.onesignal.shortcutbadger.Badger {
    private static final String INTENT_ACTION;
    private static final String INTENT_EXTRA_BADGEUPGRADE_COUNT;
    private static final String INTENT_EXTRA_BADGE_COUNT;
    private static final String INTENT_EXTRA_BADGE_UPGRADENUMBER;
    private static final String INTENT_EXTRA_PACKAGENAME;
    private static final String PROVIDER_CONTENT_URI;
    private int mCurrentTotalCount;

    public OPPOHomeBader() {
        super();
        this.mCurrentTotalCount = -1;
    }

    private void executeBadgeByBroadcast(android.content.Context p0, android.content.ComponentName p1, int p2) {
        if (p2 == 0) {
        }
        Intent v0 = new Intent("com.oppo.unsettledevent");
        String p1 = p1.getPackageName();
        v0.putExtra("pakeageName", p1);
        v0.putExtra("number", -1);
        v0.putExtra("upgradeNumber", -1);
        BroadcastHelper.sendIntentExplicitly(p0, v0);
    }

    @TargetApi(11)
    private void executeBadgeByContentProvider(android.content.Context p0, int p1) {
        try {
            Bundle v0 = new Bundle();
            v0.putInt("app_badge_count", p1);
            ContentResolver p0 = p0.getContentResolver();
            Uri p1 = Uri.parse("content://com.android.badge/badge");
            p0.call(p1, "setAppBadgeCount", 0, v0);
        }
        return;
        catch (Throwable e) {
            ShortcutBadgeException p0 = new ShortcutBadgeException("Unable to execute Badge By Content Provider");
            throw p0;
        }
    }

    public void executeBadge(android.content.Context p0, android.content.ComponentName p1, int p2) {
        if (this.mCurrentTotalCount == p2) {
            return;
        }
        this.mCurrentTotalCount = p2;
        this.executeBadgeByContentProvider(p0, p2);
    }

    // Signature: ()Ljava/util/List<Ljava/lang/String;>;
    public java.util.List getSupportLaunchers() {
        List v0 = Collections.singletonList("com.oppo.launcher");
        return v0;
    }

}