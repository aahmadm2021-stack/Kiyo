package com.kiyo.mobile.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.kiyo.mobile.R;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import g7.h;
import java.util.Map;
import l.a;
import l.f;

// Source file: SourceFile
public class FirebaseMessageService extends com.google.firebase.messaging.FirebaseMessagingService {
    public FirebaseMessageService() {
        super();
    }

    private String c(com.tongdaxing.xchat_framework.util.util.json.Json p0, String p1) {
        boolean v0 = p0.has(p1);
        if (v0 != 0) {
            String p0 = p0.str(p1, "Kiyo");
            return p0;
        }
        return "Kiyo";
    }

    private void d(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
        Intent v1 = new Intent(this, SplashActivity.class);
        v1.addFlags(67108864);
        v1.setAction("com.kiyo.mobile.PUSH");
        String v3 = p0.toString();
        v1.putExtra("MessageExtra", v3);
        PendingIntent v1 = PendingIntent.getActivity(this, 0, v1, 67108864);
        Uri v2 = RingtoneManager.getDefaultUri(2);
        try {
            n$e v4 = new n$e(this, "notify_channel_fire");
            n$e v4 = v4.B(R.mipmap.ic_launcher);
            String v5 = this.c(p0, "title");
            n$e v4 = v4.m(v5);
            String p0 = this.c(p0, "body");
            n$e p0 = v4.l(p0);
            n$e p0 = p0.g(1);
            n$e p0 = p0.C(v2);
            n$e p0 = p0.k(v1);
            Object v1 = this.getSystemService("notification");
            if (Build$VERSION.SDK_INT >= 26) {
                h.a();
                NotificationChannel v0 = f.a("notify_channel_fire", "Channel human readable title", 4);
                a.a(((NotificationManager) v1), v0);
            }
            if (p0 != 0) {
                Notification p0 = p0.b();
                ((NotificationManager) v1).notify(0, p0);
            }
            catch (Exception e) {
                CrashReport.postCatchedException(e);
            }
        }
    }

    public void onMessageReceived(com.google.firebase.messaging.RemoteMessage p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("RemoteMessage = ");
        Map v1 = p0.getData();
        v0.append(v1);
        v0.append(" Notification ");
        RemoteMessage$Notification v1 = p0.getNotification();
        v0.append(v1);
        Map v0 = p0.getData();
        if (v0 != 0) {
            Map p0 = p0.getData();
            Object p0 = p0.get("notify_extra");
            Json p0 = Json.parse(((String) p0));
            this.d(p0);
        }
    }

    public void onNewToken(String p0) {
        this.onNewToken(p0);
        StringBuilder v0 = new StringBuilder();
        v0.append("Token = ");
        v0.append(p0);
    }

}