package com.kiyo.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tongdaxing.xchat_core.im.state.IPhoneCallStateCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.jvm.internal.r;

public final class IncomingCallReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        if (r.c("android.intent.action.PHONE_STATE", intent != null ? intent.getAction() : null)) {
            CoreManager.getCore(IPhoneCallStateCore.class).callStateChanged(intent.getStringExtra("state"));
        }
    }
}