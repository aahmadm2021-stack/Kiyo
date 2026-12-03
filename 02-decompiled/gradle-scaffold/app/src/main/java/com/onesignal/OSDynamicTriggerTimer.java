package com.onesignal;

import java.util.Timer;

// Source file: SourceFile
class OSDynamicTriggerTimer {
    OSDynamicTriggerTimer() {
        super();
    }

    static void scheduleTrigger(java.util.TimerTask p0, String p1, long p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("scheduleTrigger: ");
        v1.append(p1);
        v1.append(" delay: ");
        v1.append(p2, p3);
        String v1 = v1.toString();
        OneSignal.onesignalLog(OneSignal$LOG_LEVEL.DEBUG, v1);
        StringBuilder v1 = new StringBuilder();
        v1.append("trigger_timer:");
        v1.append(p1);
        String p1 = v1.toString();
        Timer v0 = new Timer(p1);
        v0.schedule(p0, p2, p3);
    }

}