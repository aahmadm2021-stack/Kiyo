package com.kiyo.mobile.service;

import com.kiyo.mobile.R;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Build;
import android.util.Log;
import androidx.core.app.q;
import com.google.android.exoplayer2.util.c;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.kiyo.mobile.ui.launch.activity.SplashActivity;
import com.netease.nim.uikit.team.helper.AnnouncementHelper;
import com.netease.nimlib.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import m.e;

public class FirebaseMessageService extends FirebaseMessagingService {
    private String c(Json json, String str) {
        return json.has(str) ? json.str(str, "Kiyo") : "Kiyo";
    }

    private void d(Json json) {
        Intent intent = new Intent(this, SplashActivity.class);
        intent.addFlags(67108864);
        intent.setAction("com.kiyo.mobile.PUSH");
        intent.putExtra("MessageExtra", json.toString());
        try {
            q.e eVarH = new q.e(this, "notify_channel_fire").u(R.mipmap.ic_launcher).j(c(json, AnnouncementHelper.JSON_KEY_TITLE)).i(c(json, "body")).e(true).v(RingtoneManager.getDefaultUri(2)).h(PendingIntent.getActivity(this, 0, intent, 67108864));
            NotificationManager notificationManager = (NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
            if (Build.VERSION.SDK_INT >= 26) {
                c.a();
                m.c.a(notificationManager, e.a("notify_channel_fire", "Channel human readable title", 4));
            }
            if (eVarH != null) {
                notificationManager.notify(0, eVarH.b());
            }
        } catch (Exception e) {
            CrashReport.postCatchedException(e);
        }
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
        Log.d("MyFirebase", "RemoteMessage = " + remoteMessage.getData() + " Notification " + remoteMessage.getNotification());
        if (remoteMessage.getData() != null) {
            d(Json.parse((String) remoteMessage.getData().get("notify_extra")));
        }
    }

    public void onNewToken(String str) {
        super.onNewToken(str);
        Log.d("MyFirebase", "Token = " + str);
    }
}