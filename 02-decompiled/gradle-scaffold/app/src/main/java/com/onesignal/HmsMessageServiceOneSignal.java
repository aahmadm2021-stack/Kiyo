package com.onesignal;

import com.huawei.hms.push.HmsMessageService;

// Source file: SourceFile
public class HmsMessageServiceOneSignal extends com.huawei.hms.push.HmsMessageService {
    public HmsMessageServiceOneSignal() {
        super();
    }

    public void onMessageReceived(com.huawei.hms.push.RemoteMessage p0) {
        OneSignalHmsEventBridge.onMessageReceived(this, p0);
    }

    @Deprecated
    public void onNewToken(String p0) {
        StringBuilder v1 = new StringBuilder();
        v1.append("HmsMessageServiceOneSignal onNewToken refresh token:");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        OneSignalHmsEventBridge.onNewToken(this, p0);
    }

    public void onNewToken(String p0, android.os.Bundle p1) {
        StringBuilder v1 = new StringBuilder();
        v1.append("HmsMessageServiceOneSignal onNewToken refresh token:");
        v1.append(p0);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        OneSignalHmsEventBridge.onNewToken(this, p0, p1);
    }

}