package com.kiyo.mobile.room.avroom.other;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a;
import com.blankj.utilcode.util.d0;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.RoomFrameActivity;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import z4.b;

// Source file: SourceFile
public final class p {
    public static final com.kiyo.mobile.room.avroom.other.p a;

    static {
        p v0 = new p();
        p.a = v0;
    }

    private p() {
        super();
    }

    private final boolean a(long p0, int p1) {
        boolean v0 = UIUtils.isTopActivity(RoomFrameActivity.class);
        if (v0 != 0) {
            boolean p0 = this.b(p0, p1, p2);
        } else {
            boolean v0 = this.c();
            if (v0 != 0) {
                AvRoomDataManager v0 = AvRoomDataManager.get();
                RoomInfo v0 = v0.getCurrentRoomInfo();
                if (v0 == 0) {
                    return 0;
                }
                long v2 = v0.getUid();
                if (Double.compare(v2, p0) == 0) {
                    int p0 = v0.getType();
                    if (p0 == p2) {
                        ToastUtils.r(R.string.in_same_room);
                        return 1;
                    }
                }
                return 0;
            }
            AvRoomDataManager p0 = AvRoomDataManager.get();
            RoomInfo p0 = p0.getCurrentRoomInfo();
            if (p0 != 0) {
                AvRoomDataManager p1 = AvRoomDataManager.get();
                boolean p1 = p1.isMinimize();
                if (p1 == 0) {
                } else {
                }
                if (0 != 0) {
                    AvRoomDataManager p0 = AvRoomDataManager.get();
                    p0.release();
                }
            }
        }
        return 0;
    }

    private final boolean b(long p0, int p1) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.checkVideoRoomStart();
        if (v0 != 0) {
            ToastUtils.r(R.string.on_live_can_not_skip_room);
            return 1;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
        long v2 = ((IAuthCore) v2).getCurrentUid();
        boolean v0 = v0.isOnMic(v2, v3);
        if (v0 != 0) {
            ToastUtils.r(R.string.connect_to_anchor_can_not_skip);
            return 1;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean p0 = v0.isSameRoom(R.string.connect_to_anchor_can_not_skip, p1, p2);
        if (p0 != 0) {
            return 1;
        }
        return 0;
    }

    private final boolean c() {
        List v0 = a.d();
        Iterator v0 = v0.iterator();
        boolean v1 = v0.hasNext();
        if (v1 != 0) {
            Object v1 = v0.next();
            if ((((Activity) v1) instanceof RoomFrameActivity) == 0) { /* -> :cond_8 */ }
            boolean v0 = a.g(((Activity) v1));
        } else {
        }
        return 0;
    }

    public static final void d(android.content.Context p0, long p1, int p2, String p3, String p4, boolean p5, int p6) {
        t.f(p0, "activityContext");
        p.f(p0, p1, v3, p3, "", 1, p4, p5, p6, p7, 0, 512, 0);
    }

    public static final void e(android.content.Context p0, long p1, int p2, String p3, boolean p4, String p5, String p6, boolean p7, int p8, boolean p9) {
        t.f(p0, "activityContext");
        t.f(p4, "pwd");
        if (p10 != 0) {
            boolean p10 = p.a.a(p1, p2, p3);
            if (p10 != 0) {
                return;
            }
        }
        AvRoomDataManager p10 = AvRoomDataManager.get();
        boolean p10 = p10.isFirstEnterRoomOrChangeOtherRoom(p1, p2, p3);
        if (p10 != 0) {
            if (p5 == 0) {
                IBaseCore p5 = CoreManager.getCore(IAuthCore.class);
                long v1 = ((IAuthCore) p5).getCurrentUid();
                if (Double.compare(p1, v1) == 0) {
                    if (p3 == 6) {
                        p$a$a p4 = new p$a$a();
                        p4.a(p0);
                        p4.p(p1, p2);
                        p4.o(p3);
                        p4.s(2);
                        p4.q(p9);
                        p4.b();
                    } else {
                        b.c("access_room");
                        p$a$a p5 = new p$a$a();
                        p5.a(2);
                        p5.p(p1, p2);
                        p5.o(p3);
                        p5.m(p6);
                        p5.r(p7);
                        p5.n(p4);
                        p5.s(1);
                        p5.l(p8);
                        p5.q(p9);
                        p5.b();
                        p$a$a p5 = new p$a$a();
                        p5.a(2);
                        p5.p(p1, p2);
                        p5.o(p3);
                        p5.m(p6);
                        p5.r(p7);
                        p5.n(p4);
                        p5.s(1);
                        p5.l(p8);
                        p5.q(p9);
                        p5.b();
                    }
                }
            }
        }
    }

    public static void f(android.content.Context p0, long p1, int p2, String p3, boolean p4, String p5, String p6, boolean p7, int p8, boolean p9, int p10, Object p11) {
        if ((p11 & 8) != 0) {
        } else {
        }
        if ((p11 & 16) != 0) {
        } else {
        }
        if ((p11 & 32) != 0) {
        } else {
        }
        if ((p11 & 64) != 0) {
        } else {
        }
        if ((p11 & 128) != 0) {
        } else {
        }
        if ((p11 & 256) != 0) {
        } else {
        }
        if ((p11 & 512) != 0) {
        } else {
        }
        p.e(p0, p1, v5, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public static final boolean g(int p0) {
        if (p0 == 1) {
        } else {
        }
        return 0;
    }

    public static final void h(android.content.Context p0, long p1, int p2, String p3, int p4, boolean p5) {
        t.f(p0, "activityContext");
        p.e(p0, p1, v3, p3, "", p6, p4, "", 0, p5, 0);
    }

    public static void i(android.content.Context p0, long p1, int p2, String p3, int p4, boolean p5, int p6, Object p7) {
        if ((p7 & 8) != 0) {
        }
        if ((p7 & 16) != 0) {
        } else {
        }
        if ((p7 & 32) != 0) {
        } else {
        }
        p.h(p0, p1, v2, p3, "", p5, p6);
    }

    public static final void j(android.content.Context p0, long p1, int p2) {
        t.f(p0, "activityContext");
        p.n(p0, p1, v3, p3, 0, 0, 0, 56, 0);
    }

    public static final void k(android.content.Context p0, long p1, int p2, String p3) {
        t.f(p0, "activityContext");
        p.n(p0, p1, v3, p3, p4, 0, 0, 48, 0);
    }

    public static final void l(android.content.Context p0, long p1, int p2, String p3, int p4) {
        t.f(p0, "activityContext");
        p.n(p0, p1, v3, p3, p4, p5, 0, 32, 0);
    }

    public static final void m(android.content.Context p0, long p1, int p2, String p3, int p4, boolean p5) {
        t.f(p0, "activityContext");
        p.f(p0, p1, v3, p3, "", p6, p4, "", 0, p5, 0, 512, 0);
    }

    public static void n(android.content.Context p0, long p1, int p2, String p3, int p4, boolean p5, int p6, Object p7) {
        if ((p7 & 8) != 0) {
        }
        if ((p7 & 16) != 0) {
        } else {
        }
        if ((p7 & 32) != 0) {
        } else {
        }
        p.m(p0, p1, v2, p3, "", p5, p6);
    }

    // === Inner / Anonymous Class: p$a ===
    // Source file: SourceFile
    public final class p$a {
        public static final com.kiyo.mobile.room.avroom.other.p$a$b j;
        private final android.content.Context a;
        private final long b;
        private final int c;
        private final int d;
        private final String e;
        private final String f;
        private final String g;
        private final boolean h;
        private final int i;

        static {
            p$a$b v0 = new p$a$b(0);
            p$a.j = v0;
        }

        private p$a(android.content.Context p0, long p1, int p2, int p3, String p4, String p5, String p6, boolean p7, int p8) {
            super();
            this.a = p0;
            this.b = p1;
            this.c = p3;
            this.d = p4;
            this.e = p5;
            this.f = p6;
            this.g = p7;
            this.h = p8;
            this.i = p9;
        }

        private p$a(com.kiyo.mobile.room.avroom.other.p$a$a p0) {
            Context v1 = p0.c();
            long v2 = p0.h();
            int v4 = p0.g();
            int v5 = p0.k();
            String v6 = p0.f();
            String v7 = p0.e();
            String v8 = p0.j();
            boolean v9 = p0.d();
            int v10 = p0.i();
            this.<init>(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10);
        }

        public p$a(com.kiyo.mobile.room.avroom.other.p$a$a p0, kotlin.jvm.internal.o p1) {
            super(p0);
        }

        public final void a() {
            Intent v1 = new Intent(this.a, RoomFrameActivity.class);
            v1.putExtra("ROOM_UID", this.b, v4);
            v1.putExtra("ROOM_TYPE", this.c);
            v1.putExtra("ROOM_VIEW_TYPE", this.d);
            v1.putExtra("ROOM_PWD", this.e);
            v1.putExtra("ROOM_COVER", this.f);
            v1.putExtra("ROOM_TITLE", this.g);
            v1.putExtra("ROOM_CONNECT_MIC", this.h);
            v1.putExtra("ROOM_SEAT_COUNT", this.i);
            this.a.startActivity(v1);
        }

    }

    // === Inner / Anonymous Class: p$a$a ===
    // Source file: SourceFile
    public final class p$a$a {
        private android.content.Context a;
        private long b;
        private int c;
        private int d;
        private String e;
        private String f;
        private String g;
        private boolean h;
        private int i;

        public p$a$a() {
            super();
            Application v0 = d0.a();
            t.e(v0, "getApp(...)");
            this.a = v0;
            IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
            long v0 = ((IAuthCore) v0).getCurrentUid();
            this.b = v0;
            this.c = 6;
            this.d = 1;
            this.e = "";
            this.f = "";
            this.g = "";
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a a(android.content.Context p0) {
            t.f(p0, "activityContext");
            this.a = p0;
            return this;
        }

        public final void b() {
            p$a v0 = new p$a(this, 0);
            v0.a();
        }

        public final android.content.Context c() {
            return this.a;
        }

        public final boolean d() {
            return this.h;
        }

        public final String e() {
            return this.f;
        }

        public final String f() {
            return this.e;
        }

        public final int g() {
            return this.c;
        }

        public final long h() {
            return this.b;
        }

        public final int i() {
            return this.i;
        }

        public final String j() {
            return this.g;
        }

        public final int k() {
            return this.d;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a l(boolean p0) {
            this.h = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a m(String p0) {
            this.f = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a n(String p0) {
            this.e = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a o(int p0) {
            this.c = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a p(long p0) {
            this.b = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a q(int p0) {
            this.i = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a r(String p0) {
            this.g = p0;
            return this;
        }

        public final com.kiyo.mobile.room.avroom.other.p$a$a s(int p0) {
            this.d = p0;
            return this;
        }

        public String toString() {
            StringBuilder v9 = new StringBuilder();
            v9.append("Builder(activityContext=");
            v9.append(this.a);
            v9.append(", roomUid=");
            v9.append(this.b, v2);
            v9.append(", roomType=");
            v9.append(this.c);
            v9.append(", viewType=");
            v9.append(this.d);
            v9.append(", pwd='");
            v9.append(this.e);
            v9.append("', cover='");
            v9.append(this.f);
            v9.append("', title='");
            v9.append(this.g);
            v9.append("', canConnectMic=");
            v9.append(this.h);
            v9.append(")");
            String v0 = v9.toString();
            return v0;
        }

    }

    // === Inner / Anonymous Class: p$a$b ===
    // Source file: SourceFile
    public final class p$a$b {
        private p$a$b() {
            super();
        }

        public p$a$b(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
