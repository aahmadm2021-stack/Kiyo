package com.kiyo.mobile.reciever;

import android.content.BroadcastReceiver;
import android.content.Intent;
import com.tongdaxing.xchat_core.im.state.IPhoneCallStateCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import kotlin.jvm.internal.t;

// Source file: SourceFile
public final class IncomingCallReceiver extends android.content.BroadcastReceiver {
    public IncomingCallReceiver() {
        super();
    }

    public void onReceive(android.content.Context p0, android.content.Intent p1) {
        if (p1 != 0) {
            String p0 = p1.getAction();
        } else {
        }
        boolean p0 = t.a("android.intent.action.PHONE_STATE", 0);
        if (p0 != 0) {
            String p0 = p1.getStringExtra("state");
            IBaseCore p1 = CoreManager.getCore(IPhoneCallStateCore.class);
            ((IPhoneCallStateCore) p1).callStateChanged(p0);
        }
    }

}