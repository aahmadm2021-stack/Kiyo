package com.kiyo.mobile.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.kiyo.mobile.R;
import com.kiyo.mobile.reciever.NotificationClickReceiver;
import com.tencent.bugly.crashreport.CrashReport;
import com.tongdaxing.erban.libcommon.exception.StartServiceOnBackgroundException;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import g0.a;
import g7.a;
import g7.b;
import g7.c;
import g7.d;
import g7.e;
import g7.f;
import g7.g;
import g7.h;
import kotlin.jvm.internal.t;
import l.a;
import l.f;

// Source file: SourceFile
public final class DaemonService extends android.app.Service {
    public static final com.kiyo.mobile.service.DaemonService$a b;
    private static final long[] c;
    private static boolean d;
    private boolean a;

    static {
        DaemonService$a v0 = new DaemonService$a(0);
        DaemonService.b = v0;
        new long[][1][0] = 0;
        DaemonService.c = new long[][1];
    }

    public DaemonService() {
        super();
    }

    public static final boolean a() {
        return DaemonService.d;
    }

    private final void b() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        if (v0 != 0) {
            String v0 = v0.getTitle();
        } else {
        }
        if (0 == 0) {
            String v0 = this.getString(R.string.app_name);
            t.e(v0, "getString(...)");
        }
        String v4 = this.getPackageName();
        n$e v3 = new n$e(this, v4);
        Object v4 = this.getSystemService("notification");
        if ((v4 instanceof NotificationManager) != 0) {
        } else {
        }
        if (Build$VERSION.SDK_INT >= 26) {
            if (0 != 0) {
                h.a();
                String v6 = this.getPackageName();
                Resources v8 = this.getResources();
                String v2 = v8.getString(R.string.app_name);
                NotificationChannel v2 = f.a(v6, v2, 2);
                a.a(v2);
                b.a(v2, 0);
                c.a(v2, 0);
                d.a(v2, DaemonService.c);
                e.a(v2, 0, 0);
                f.a(v2, -1);
                a.a(0, v2);
            }
        }
        v3.n(8);
        v3.F(DaemonService.c);
        v3.B(R.mipmap.ic_launcher);
        v3.z(-2);
        v3.m(v0);
        String v0 = this.getString(R.string.click_back_room);
        v3.l(v0);
        v3.g(1);
        Intent v1 = new Intent(this, NotificationClickReceiver.class);
        Context v2 = this.getApplicationContext();
        long v8 = System.currentTimeMillis();
        if (Build$VERSION.SDK_INT >= 31) {
        } else {
        }
        PendingIntent v1 = PendingIntent.getBroadcast(v2, ((int) v8), v1, 134217728);
        v3.k(v1);
        Notification v1 = v3.b();
        t.e(v1, "build(...)");
        if (Build$VERSION.SDK_INT >= 31) {
            g.a(this, 100, v1, -1);
        } else {
            this.startForeground(100, v1);
        }
        this.a = 1;
    }

    public android.os.IBinder onBind(android.content.Intent p0) {
        return 0;
    }

    public void onCreate() {
        this.onCreate();
        this.b();
        DaemonService.d = 1;
    }

    public void onDestroy() {
        this.stopForeground(1);
        DaemonService.d = 0;
        this.onDestroy();
    }

    public int onStartCommand(android.content.Intent p0, int p1, int p2) {
        if (p0 != 0) {
            String v0 = p0.getAction();
            boolean v0 = t.a(v0, "ACTION_STOP_SERVICE");
            if (v0 != 0) {
                if (this.a == 0) {
                    this.b();
                }
                this.stopSelf();
            }
        }
        int p0 = this.onStartCommand(p0, p1, p2);
        return p0;
    }

    public void onTaskRemoved(android.content.Intent p0) {
        this.onTaskRemoved(p0);
        DaemonService.b.c(this);
        ReUsedSocketFactory.destroy();
        AvRoomDataManager p0 = AvRoomDataManager.get();
        p0.release();
    }

    // === Inner / Anonymous Class: DaemonService$a ===
    // Source file: SourceFile
    public final class DaemonService$a {
        private DaemonService$a() {
            super();
        }

        public DaemonService$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final boolean a() {
            boolean v0 = DaemonService.a();
            return v0;
        }

        public final void b(android.content.Context p0) {
            t.f(p0, "context");
            boolean v0 = this.a();
            if (v0 != 0) {
                return;
            }
            Intent v0 = new Intent(p0, DaemonService.class);
            if (Build$VERSION.SDK_INT >= 31) {
                IMNetEaseManager v1 = IMNetEaseManager.get();
                boolean v1 = v1.isAppFrontState();
                if (v1 != 0) {
                    try {
                        a.a(p0, v0);
                    }
                } else {
                    StartServiceOnBackgroundException p0 = new StartServiceOnBackgroundException("DaemonService --> 在后台中，异常启动前台通知，导致该异常", 0, 2, 0);
                    CrashReport.postCatchedException(p0);
                    if (2 >= 26) {
                        a.a(p0, "DaemonService --> 在后台中，异常启动前台通知，导致该异常");
                    } else {
                        p0.startService("DaemonService --> 在后台中，异常启动前台通知，导致该异常");
                    }
                }
                catch (Exception e) {
                }
            }
        }

        public final void c(android.content.Context p0) {
            t.f(p0, "context");
            boolean v0 = this.a();
            if (v0 == 0) {
                return;
            }
            Intent v0 = new Intent(p0, DaemonService.class);
            v0.setAction("ACTION_STOP_SERVICE");
            p0.startService(v0);
        }

    }
}
