package com.kiyo.mobile.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.google.android.exoplayer2.util.c;
import com.kiyo.mobile.ui.RoomNotificationActivity;
import com.netease.nim.uikit.R;
import com.netease.nimlib.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.libcommon.exception.StartServiceOnBackgroundException;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import m.e;

public final class DaemonService extends Service {
    public static final a c = new a(null);
    private static final long[] d = {0};
    private static boolean e;
    private boolean a;
    private Notification b;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final boolean a() {
            return DaemonService.e;
        }

        public final void b(Context context) {
            r.h(context, "context");
            Object systemService = context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            int i = Build.VERSION.SDK_INT;
            if ((notificationManager != null ? notificationManager.areNotificationsEnabled() : true) && !a()) {
                Intent intent = new Intent(context, DaemonService.class);
                if (i >= 31) {
                    if (!IMNetEaseManager.get().isAppFrontState()) {
                        CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 2, message:isAppFrontState is false", (Throwable) null, 2, (k) null));
                        return;
                    }
                    try {
                        w1.a.a(context, intent);
                        return;
                    } catch (Exception e) {
                        CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 1, message:" + e.getMessage(), (Throwable) null, 2, (k) null));
                        q qVar = q.a;
                        return;
                    }
                }
                if (i >= 26) {
                    try {
                        w1.a.a(context, intent);
                        return;
                    } catch (Exception e2) {
                        CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 3, message:" + e2.getMessage(), (Throwable) null, 2, (k) null));
                        q qVar2 = q.a;
                        return;
                    }
                }
                try {
                    context.startService(intent);
                } catch (Exception e3) {
                    CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常 code = 4, message:" + e3.getMessage(), (Throwable) null, 2, (k) null));
                    q qVar3 = q.a;
                }
            }
        }

        public final void c(Context context) {
            r.h(context, "context");
            if (a()) {
                Intent intent = new Intent(context, DaemonService.class);
                intent.setAction("ACTION_STOP_SERVICE");
                context.startService(intent);
            }
        }

        private a() {
        }
    }

    private final void b() {
        String string;
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo == null || (string = currentRoomInfo.getTitle()) == null) {
            string = getString(R.string.app_name);
            r.g(string, "getString(...)");
        }
        androidx.core.app.q.e eVar = new androidx.core.app.q.e(this, getPackageName());
        Object systemService = getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && notificationManager != null) {
            c.a();
            NotificationChannel notificationChannelA = e.a(getPackageName(), getResources().getString(R.string.app_name), 2);
            notificationChannelA.canShowBadge();
            notificationChannelA.enableLights(false);
            notificationChannelA.enableVibration(false);
            notificationChannelA.setVibrationPattern(d);
            notificationChannelA.setSound(null, null);
            notificationChannelA.setLockscreenVisibility(-1);
            m.c.a(notificationManager, notificationChannelA);
        }
        eVar.k(8);
        eVar.y(d);
        eVar.u(R.mipmap.ic_launcher);
        eVar.s(-2);
        eVar.j(string);
        eVar.i(getString(R.string.click_back_room));
        eVar.e(true);
        Intent intent = new Intent(this, RoomNotificationActivity.class);
        intent.addFlags(268435456);
        eVar.h(PendingIntent.getActivity(this, (int) System.currentTimeMillis(), intent, i >= 31 ? 33554432 : 134217728));
        this.b = eVar.b();
        c();
        this.a = true;
    }

    private final void c() {
        Notification notification = this.b;
        if (notification != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    startForeground(100, notification, 2);
                    return;
                } catch (Exception e2) {
                    CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常  code = 5, message:" + e2.getMessage(), (Throwable) null, 2, (k) null));
                    return;
                }
            }
            try {
                startForeground(100, notification);
            } catch (Exception e3) {
                CrashReport.postCatchedException(new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常  code = 6, message:" + e3.getMessage(), (Throwable) null, 2, (k) null));
            }
        }
    }

    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
        super.onCreate();
        b();
        e = true;
    }

    public void onDestroy() {
        stopForeground(true);
        e = false;
        super.onDestroy();
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        if (!r.c(intent != null ? intent.getAction() : null, "ACTION_STOP_SERVICE")) {
            c();
            return 1;
        }
        if (this.b == null) {
            b();
        }
        stopSelf();
        return 2;
    }

    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        c.c(this);
        ReUsedSocketFactory.destroy();
        AvRoomDataManager.get().release();
    }
}