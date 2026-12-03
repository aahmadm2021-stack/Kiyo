package com.kiyo.mobile.room.avroom.widget.pk;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.databinding.LayoutWidgetPkTimerBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import ua.a;

// Source file: SourceFile
public final class PkCountDownTimerView extends android.widget.LinearLayout {
    public static final com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView$a d;
    static final kotlin.reflect.j[] e;
    private com.kiyo.mobile.room.avroom.widget.pk.d a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.tongdaxing.erban.databinding.LayoutWidgetPkTimerBinding c;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkCountDownTimerView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/PkCountDownTimerViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkCountDownTimerView.e = new j[][1];
        PkCountDownTimerView$a v0 = new PkCountDownTimerView$a(0);
        PkCountDownTimerView.d = v0;
    }

    public PkCountDownTimerView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public PkCountDownTimerView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.b = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutWidgetPkTimerBinding p1 = LayoutWidgetPkTimerBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.c = p1;
        this.setOrientation(1);
        this.setGravity(1);
        int p2 = DisplayUtils.dip2px(p0, 1073741824);
        int p0 = DisplayUtils.dip2px(p0, 1073741824);
        this.setPadding(p2, p0, p2, p0);
        this.setBackgroundResource(R.drawable.shape_pk_timer_black_30);
    }

    public PkCountDownTimerView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static final void a(com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView p0, androidx.appcompat.widget.AppCompatTextView p1, long p2) {
        p0.f(p1, p2, p3);
    }

    public static final com.tongdaxing.erban.databinding.LayoutWidgetPkTimerBinding b(com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView p0) {
        return p0.c;
    }

    private final void c(int p0) {
        if (p0 != 1) {
        } else {
        }
        c.o(this.c.tvPenalty, 0);
        if (p0 == 1) {
        } else {
        }
        c.o(this.c.tvPkTimer, 0);
        if (p0 != 1) {
        }
        c.o(this.c.tvPenaltyTimer, 1);
    }

    private final void d() {
        if (this.a != 0) {
            this.a.o();
        }
        this.a = 0;
    }

    private final void f(androidx.appcompat.widget.AppCompatTextView p0, long p1) {
        if (p0 == 0) {
        } else {
            String p1 = TimeUtils.getDateTimeString(p1, p2, "mm:ss");
            p0.setText(p1);
        }
    }

    public static void h(com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView p0, int p1, int p2, int p3, Object p4) {
        if ((p3 & 1) != 0) {
        }
        p0.g(120, p2);
    }

    private final void j(int p0, boolean p1) {
        c.o(this, p1);
        this.c(1);
        this.d();
        this.setBackgroundResource(R.drawable.shape_pk_timer_black_30);
        if (p1 != 0) {
            this.m(p0, 1);
        }
        String p0 = TimeUtils.secToTime(p0);
        new Object[][1][0] = p0;
        Object[] p0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(Locale.US, "%s", p0);
        t.e(p0, "format(locale, format, *args)");
        this.c.tvPkTimer.setText(p0);
    }

    static void l(com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView p0, int p1, boolean p2, int p3, Object p4) {
        if ((p3 & 1) != 0) {
        }
        if ((p3 & 2) != 0) {
        }
        p0.j(360, 0);
    }

    private final void m(int p0, int p1) {
        new d().<init>((((long) p0) * 1000), 1000, 1000, v4, p1);
        PkCountDownTimerView$b p0 = new PkCountDownTimerView$b(p1, new d(), this);
        new d().m(p0);
        new d().n();
        this.a = new d();
    }

    public final void e() {
        this.d();
        c.i(this);
    }

    public final void g(int p0, int p1) {
        c.n(this);
        this.d();
        this.c(2);
        this.m(p0, 2);
        this.setBackgroundResource(R.drawable.shape_penalty_timer_black_30);
        String p0 = TimeUtils.secToTime(p0);
        new Object[][1][0] = p0;
        Object[] p0 = Arrays.copyOf(new Object[][1], 1);
        String p0 = String.format(Locale.US, "%s", p0);
        t.e(p0, "format(locale, format, *args)");
        this.c.tvPenaltyTimer.setText(p0);
        AvRoomDataManager p0 = AvRoomDataManager.get();
        boolean p0 = p0.isRoomOwner();
        if (p0 != 0) {
            StringBuilder p0 = new StringBuilder();
            p0.append("setupPenaltyTimer --> pkResult : ");
            p0.append(p1);
            p0.append(" ; isRoomOwner : true.");
            String p0 = p0.toString();
            LogUtil.i("room_log ---> IM", p0);
            AvRoomDataManager p0 = AvRoomDataManager.get();
            boolean p0 = p0.hasMemberInPk();
            if (p0 != 0) {
                e p0 = this.get_delegate();
                if (p0 != 0) {
                    p0.c(p1);
                    LogUtil.d("room_log ---> IM", "setupPenaltyTimer --> has no member in pk micro position, do not render pk sticker.");
                    StringBuilder p0 = new StringBuilder();
                    p0.append(" ; isRoomOwner : true.");
                    p0.append(p1);
                    p0.append(" ; isRoomOwner : false.");
                    String p0 = p0.toString();
                    LogUtil.i("room_log ---> IM", p0);
                }
            }
        }
    }

    public final com.kiyo.mobile.room.avroom.widget.pk.e get_delegate() {
        Object v0 = this.b.a(this, PkCountDownTimerView.e[0]);
        return ((e) v0);
    }

    public final void i() {
        c.n(this);
        this.c(1);
        this.d();
        this.setBackgroundResource(R.drawable.shape_pk_timer_black_30);
        String v4 = TimeUtils.secToTime(360);
        new Object[][1][0] = v4;
        Object[] v0 = Arrays.copyOf(new Object[][1], 1);
        String v0 = String.format(Locale.US, "%s", v0);
        t.e(v0, "format(locale, format, *args)");
        this.c.tvPkTimer.setText(v0);
    }

    public final void k(boolean p0, com.tongdaxing.xchat_core.bean.room.pk.PkValueInfo p1) {
        if (p1 != 0) {
            int v2 = p1.getDurationSecond();
            if (v2 == 0) {
                int p1 = p1.getDurationSecond();
                this.j((360 - p1), p0);
            } else {
                if (1 <= v2) {
                    if (v2 < 361) {
                    } else {
                    }
                    if (0 != 0) {
                        int p1 = (360 - p1).getDurationSecond();
                        this.j(((360 - p1) + 2), p0);
                    } else {
                        if (361 <= v2) {
                            if (v2 < 481) {
                            } else {
                            }
                            if (0 != 0) {
                                int v0 = ((360 - p1) + 2).getDurationSecond();
                                int p1 = ((360 - p1) + 2).getPkResult();
                                this.g(((480 - v0) + 2), p1);
                            } else {
                                PkCountDownTimerView.l(this, -1, 0, 2, ((480 - v0) + 2));
                            }
                            if (v.a == 0) {
                                this.j(360, p0);
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onDetachedFromWindow() {
        this.d();
        this.onDetachedFromWindow();
    }

    public final void set_delegate(com.kiyo.mobile.room.avroom.widget.pk.e p0) {
        this.b.b(this, PkCountDownTimerView.e[0], p0);
    }

    public final void setupPenaltyTimer(int p0) {
        PkCountDownTimerView.h(this, 0, p0, 1, 0);
    }

    // === Inner / Anonymous Class: PkCountDownTimerView$a ===
    // Source file: SourceFile
    public final class PkCountDownTimerView$a {
        private PkCountDownTimerView$a() {
            super();
        }

        public PkCountDownTimerView$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: PkCountDownTimerView$b ===
    // Source file: SourceFile
    public final class PkCountDownTimerView$b implements ua.b {
        final int a;
        final com.kiyo.mobile.room.avroom.widget.pk.d b;
        final com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView c;

        PkCountDownTimerView$b(int p0, com.kiyo.mobile.room.avroom.widget.pk.d p1, com.kiyo.mobile.room.avroom.widget.pk.PkCountDownTimerView p2) {
            this.a = p0;
            this.b = p1;
            this.c = p2;
            super();
        }

        public void L2(long p0) {
            String v1 = TimeUtils.getDateTimeString(p0, p1, "mm:ss");
            StringBuilder v2 = new StringBuilder();
            v2.append("onTick ; ");
            v2.append(this.a);
            v2.append(" : ");
            v2.append(v1);
            String v0 = v2.toString();
            LogUtil.d("PkCountDownTimerView", v0);
            int v0 = this.b.q();
            if (v0 == 1) {
                LayoutWidgetPkTimerBinding v1 = PkCountDownTimerView.b(this.c);
                PkCountDownTimerView.a(this.c, v1.tvPkTimer, p0, p1);
            } else {
                int v0 = this.b.q();
                if (v0 == 2) {
                    LayoutWidgetPkTimerBinding v1 = PkCountDownTimerView.b(this.c);
                    PkCountDownTimerView.a(this.c, v1.tvPenaltyTimer, p0, p1);
                }
            }
        }

        public void onCancel() {
            return;
        }

        public void u() {
            StringBuilder v1 = new StringBuilder();
            v1.append("onFinish ; ");
            v1.append(this.a);
            String v0 = v1.toString();
            LogUtil.d("PkCountDownTimerView", v0);
            int v0 = this.b.q();
            if (v0 == 1) {
                LayoutWidgetPkTimerBinding v4 = PkCountDownTimerView.b(this.c);
                PkCountDownTimerView.a(this.c, v4.tvPkTimer, 0, "onFinish ; ");
                e v0 = this.c.get_delegate();
                if (v0 != 0) {
                    v0.b(1);
                    int v0 = this.b.q();
                    if (v0 == 2) {
                        LayoutWidgetPkTimerBinding v4 = PkCountDownTimerView.b(this.c);
                        PkCountDownTimerView.a(this.c, v4.tvPenaltyTimer, 0, "onFinish ; ");
                        e v0 = this.c.get_delegate();
                        if (v0 != 0) {
                            v0.b(2);
                        }
                    }
                }
            }
        }

    }
}
