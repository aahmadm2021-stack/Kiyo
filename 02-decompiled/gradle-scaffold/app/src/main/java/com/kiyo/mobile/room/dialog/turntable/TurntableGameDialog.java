package com.kiyo.mobile.room.dialog.turntable;

import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableView;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableUserInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.s;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import m9.a;

// Source file: SourceFile
public final class TurntableGameDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.kiyo.mobile.room.avroom.widget.turntable.TurntableView$c {
    public static final com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog$a s;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails b;
    private androidx.appcompat.widget.AppCompatImageView c;
    private androidx.appcompat.widget.AppCompatImageView d;
    private androidx.appcompat.widget.AppCompatImageView e;
    private androidx.appcompat.widget.AppCompatImageView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private com.kiyo.mobile.room.avroom.widget.turntable.TurntableView i;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledImageView j;
    private android.widget.TextView k;
    private boolean l;
    private boolean m;
    private String n;
    private String o;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableUserInfo p;
    private final kotlin.f q;
    private com.kiyo.mobile.room.dialog.turntable.q r;

    static {
        TurntableGameDialog$a v0 = new TurntableGameDialog$a(0);
        TurntableGameDialog.s = v0;
    }

    public TurntableGameDialog() {
        super(0, 1, 0);
    }

    public TurntableGameDialog(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        super();
        this.b = p0;
        this.n = "";
        this.o = "";
        TurntableGameDialog$_rotateAnim$2 p0 = new TurntableGameDialog$_rotateAnim$2(this);
        f p0 = g.a(LazyThreadSafetyMode.NONE, p0);
        this.q = p0;
    }

    public TurntableGameDialog(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0, int p1, kotlin.jvm.internal.o p2) {
        if ((p1 & 1) != 0) {
        }
        super(0);
    }

    public static void a4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0, com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p1) {
        TurntableGameDialog.s4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        TurntableGameDialog.o4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        TurntableGameDialog.p4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        TurntableGameDialog.m4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        TurntableGameDialog.n4(p0, p1);
    }

    private final android.view.animation.Animation g4() {
        Object v0 = this.q.getValue();
        return ((Animation) v0);
    }

    public static final com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog h4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        TurntableGameDialog p0 = TurntableGameDialog.s.a(p0);
        return p0;
    }

    private final void l4() {
        if (this.r != 0) {
            if (this.b != 0) {
                this.r.t3();
            }
        }
        this.dismiss();
    }

    private static final void m4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.r != 0) {
            p0.r.p1();
        }
    }

    private static final void n4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.r != 0) {
            p0.r.f();
        }
    }

    private static final void o4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.l4();
    }

    private static final void p4(com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            long v0 = p0.b.getInitiatorUid();
            IBaseCore v2 = CoreManager.getCore(IAuthCore.class);
            long v2 = ((IAuthCore) v2).getCurrentUid();
            if (Double.compare(v0, v2) == 0) {
                if (p0.m != 0) {
                    if (p0.r != 0) {
                        p0.r.a2();
                        if (p0.r.l == 0) {
                            if (p0.r.r != 0) {
                                int p1 = p0.m.getGold();
                                p0.r.r.F3(p1);
                            }
                        }
                    }
                }
            }
        }
    }

    private static final void s4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0, com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog p1) {
        t.f(p0, "$it");
        t.f(p1, "this$0");
        List p0 = p0.getParticipate();
        int p0 = p0.size();
        if (p0 > 1) {
            if (p1.i == 0) {
                t.x("turntableView");
            }
            0.g();
        }
    }

    public void C3() {
        if (this.r != 0) {
            this.r.q1(this.n, this.o);
        }
        if (this.b != 0) {
            List v1 = this.b.getParticipate();
            if (v1 != 0) {
                v1.remove(this.p);
            }
            if (this.g == 0) {
                t.x("tvPeopleNum");
            }
            List v3 = this.b.getParticipate();
            int v3 = v3.size();
            int v4 = this.b.getTotalPeople();
            StringBuilder v5 = new StringBuilder();
            v5.append(v3);
            v5.append("/");
            v5.append(v4);
            String v3 = v5.toString();
            0.setText(v3);
            if (this.i == 0) {
                t.x("turntableView");
            }
            0.setDetails(this.b);
            if (this.i == 0) {
                t.x("turntableView");
            } else {
            }
            l v1 = new l(this.b, this);
            this.i.postDelayed(v1, 1550, this.b);
        }
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.btn_close);
        t.e(v0, "findViewById(...)");
        this.c = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_rank);
        t.e(v0, "findViewById(...)");
        this.d = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_minimize);
        t.e(v0, "findViewById(...)");
        this.e = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.btn_start);
        t.e(v0, "findViewById(...)");
        this.f = ((AppCompatImageView) v0);
        View v0 = p0.findViewById(R.id.tv_people_num);
        t.e(v0, "findViewById(...)");
        this.g = ((TextView) v0);
        View v0 = p0.findViewById(R.id.tv_coins);
        t.e(v0, "findViewById(...)");
        this.h = ((TextView) v0);
        View v0 = p0.findViewById(R.id.turntable);
        t.e(v0, "findViewById(...)");
        this.i = ((TurntableView) v0);
        View v0 = p0.findViewById(R.id.ic_turntable_animate);
        t.e(v0, "findViewById(...)");
        this.j = ((RecycledImageView) v0);
        if (((RecycledImageView) v0) == 0) {
            t.x("icAnimate");
        }
        Animation v2 = this.g4();
        0.setAnimation(v2);
        View p0 = p0.findViewById(R.id.hint);
        t.e(p0, "findViewById(...)");
        this.k = ((TextView) p0);
    }

    protected int U3() {
        return R.layout.dialog_turntable_game;
    }

    protected void W3() {
        this.W3();
        if (this.c == 0) {
            t.x("btnClose");
        }
        m v2 = new m(this);
        0.setOnClickListener(v2);
        if (this.d == 0) {
            t.x("btnRank");
        }
        n v2 = new n(this);
        0.setOnClickListener(v2);
        if (this.e == 0) {
            t.x("btnMin");
        }
        o v2 = new o(this);
        0.setOnClickListener(v2);
        if (this.f == 0) {
            t.x("btnStart");
        }
        p v2 = new p(this);
        0.setOnClickListener(v2);
        if (this.i == 0) {
            t.x("turntableView");
        } else {
        }
        "turntableView".setTurntableViewListener(this);
    }

    protected boolean X3() {
        return 0;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    public final void f4(com.kiyo.mobile.room.dialog.turntable.q p0) {
        this.r = p0;
    }

    public final void i4(String p0, String p1, long p2) {
        t.f(p0, "nick");
        t.f(p1, "avatar");
        this.o = p0;
        this.n = p1;
        if (this.b != 0) {
            List p1 = this.b.getParticipate();
            boolean p1 = a.b(p1);
            if (p1 != 0) {
                List p1 = this.b.getParticipate();
                int p1 = p1.size();
                if (0 < p1) {
                    List v1 = this.b.getParticipate();
                    Object v1 = v1.get(0);
                    t.e(v1, "get(...)");
                    long v2 = ((TurntableUserInfo) v1).getUid();
                    if (Double.compare(p2, v2) == 0) {
                        this.p = ((TurntableUserInfo) v1);
                        if (this.i == 0) {
                            t.x("turntableView");
                        }
                        0.e(0);
                    } else {
                        // loop back -> :goto_25
                    }
                }
            }
        }
    }

    protected void initiate() {
        this.j4();
    }

    public final void j4() {
        if (this.b != 0) {
            List v1 = this.b.getParticipate();
            boolean v1 = a.a(v1);
            if (v1 == 0) {
                List v1 = this.b.getParticipate();
                t.e(v1, "getParticipate(...)");
                s.u(v1);
            }
            if (this.i == 0) {
                t.x("turntableView");
            }
            0.setDetails(this.b);
            if (this.g == 0) {
                t.x("tvPeopleNum");
            }
            int v3 = this.b.getPeople();
            int v4 = this.b.getTotalPeople();
            StringBuilder v5 = new StringBuilder();
            v5.append(v3);
            v5.append("/");
            v5.append(v4);
            String v3 = v5.toString();
            0.setText(v3);
            if (this.h == 0) {
                t.x("tvCoins");
            }
            int v3 = this.b.getPond();
            String v3 = String.valueOf(v3);
            0.setText(v3);
            this.l = 0;
            boolean v3 = this.b.isRun();
            if (v3 == 0) {
                if (this.f == 0) {
                    t.x("btnStart");
                }
                c.n(0);
                if (this.k == 0) {
                    t.x("hint");
                }
                c.n(0);
            } else {
                if (this.f == 0) {
                    t.x("btnStart");
                }
                c.i(0);
                if (this.k == 0) {
                    t.x("hint");
                }
                c.i(0);
            }
            if (this.c == 0) {
                t.x("btnClose");
            }
            c.i(0);
            long v7 = this.b.getInitiatorUid();
            IBaseCore v9 = CoreManager.getCore(IAuthCore.class);
            long v9 = ((IAuthCore) v9).getCurrentUid();
            if (Double.compare(v7, v9) == 0) {
                if (this.k == 0) {
                    t.x("hint");
                }
                0.setText(R.string.tv_truntable_rule5);
                if (this.c == 0) {
                    t.x("btnClose");
                }
                c.n(0);
                List v3 = this.b.getParticipate();
                boolean v3 = a.b(v3);
                if (v3 != 0) {
                    List v0 = this.b.getParticipate();
                    int v0 = v0.size();
                    if (v0 > 1) {
                        if (this.f == 0) {
                            t.x("btnStart");
                        } else {
                        }
                        this.f.setImageResource(R.mipmap.ic_game_turntable_start_enable);
                        this.m = 1;
                    } else {
                        if (this.f == 0) {
                            t.x("btnStart");
                        } else {
                        }
                        this.f.setImageResource(R.mipmap.ic_game_turntable_start_disable);
                        this.m = 0;
                        if (this.k == 0) {
                            t.x(R.string.tv_truntable_rule5);
                        }
                        this.f.setText(R.string.tv_truntable_rule4);
                        List v1 = R.mipmap.ic_game_turntable_start_disable.getParticipate();
                        boolean v1 = a.a(v1);
                        if (v1 == 0) {
                            List v0 = R.mipmap.ic_game_turntable_start_disable.getParticipate();
                            Iterator v0 = v0.iterator();
                            boolean v1 = v0.hasNext();
                            if (v1 != 0) {
                                Object v1 = v0.next();
                                long v6 = ((TurntableUserInfo) v1).getUid();
                                IBaseCore v1 = CoreManager.getCore(v3);
                                long v9 = ((IAuthCore) v1).getCurrentUid();
                                if (Double.compare(v6, v9) != 0) { /* -> :cond_136 */ }
                                this.l = 1;
                            }
                        }
                        if (this.l != 0) {
                            if (this.f == 0) {
                                t.x("btnStart");
                            } else {
                            }
                            c.i(this.f);
                        } else {
                            if (this.f == 0) {
                                t.x("btnStart");
                            } else {
                            }
                            this.f.setImageResource(R.mipmap.ic_game_turntable_start_join);
                        }
                    }
                }
            }
        }
    }

    public final void k4(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        this.b = p0;
        this.j4();
    }

    public final void q4(androidx.fragment.app.FragmentManager p0) {
        t.f(p0, "fragmentManager");
        try {
            String v0 = TurntableGameDialog.class.getSimpleName();
            this.show(p0, v0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void r4() {
        if (this.f == 0) {
            t.x("btnStart");
        }
        c.i(0);
        if (this.k == 0) {
            t.x("hint");
        }
        c.i(0);
        if (this.i == 0) {
            t.x("turntableView");
        } else {
        }
        "turntableView".g();
    }

    // === Inner / Anonymous Class: TurntableGameDialog$a ===
    // Source file: SourceFile
    public final class TurntableGameDialog$a {
        private TurntableGameDialog$a() {
            super();
        }

        public TurntableGameDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog a(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
            TurntableGameDialog v0 = new TurntableGameDialog(p0);
            return v0;
        }

    }
}
