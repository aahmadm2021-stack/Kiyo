package com.kiyo.mobile.room.dialog.turntable;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableView;
import com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableUserInfo;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.u;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import o9.v;

public final class TurntableGameDialog extends BaseCustomDialogFragment implements TurntableView.c {
    public static final a s = new a(null);
    private AppCompatImageView b;
    private AppCompatImageView c;
    private AppCompatImageView d;
    private AppCompatImageView e;
    private TextView f;
    private TextView g;
    private TurntableView h;
    private RecycledImageView i;
    private TextView j;
    private boolean k;
    private boolean l;
    private TurntableUserInfo o;
    private TurntableDetails p;
    private v r;
    private String m = "";
    private String n = "";
    private final f q = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: o9.u
        public final Object invoke() {
            return TurntableGameDialog.V5(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final TurntableGameDialog a(TurntableDetails turntableDetails) {
            TurntableGameDialog turntableGameDialog = new TurntableGameDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("TURNTABLE_DETAIL_INFO", turntableDetails);
            turntableGameDialog.setArguments(bundle);
            return turntableGameDialog;
        }

        private a() {
        }
    }

    public static final Animation V5(TurntableGameDialog turntableGameDialog) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(turntableGameDialog.getContext(), R.anim.light_bg_rotate_anim);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        return animationLoadAnimation;
    }

    private final Animation X5() {
        return (Animation) this.q.getValue();
    }

    public static final TurntableGameDialog Y5(TurntableDetails turntableDetails) {
        return s.a(turntableDetails);
    }

    private final void c6() {
        v vVar = this.r;
        if (vVar != null && this.p != null) {
            vVar.k2();
        }
        dismiss();
    }

    public static final void d6(TurntableGameDialog turntableGameDialog, View view) {
        v vVar = turntableGameDialog.r;
        if (vVar != null) {
            vVar.T3();
        }
    }

    public static final void e6(TurntableGameDialog turntableGameDialog, View view) {
        v vVar = turntableGameDialog.r;
        if (vVar != null) {
            vVar.f();
        }
    }

    public static final void f6(TurntableGameDialog turntableGameDialog, View view) {
        turntableGameDialog.c6();
    }

    public static final void g6(TurntableGameDialog turntableGameDialog, View view) {
        v vVar;
        v vVar2;
        TurntableDetails turntableDetails = turntableGameDialog.p;
        if (turntableDetails != null) {
            if (turntableDetails.getInitiatorUid() == CoreManager.getCore(IAuthCore.class).getCurrentUid()) {
                if (!turntableGameDialog.l || (vVar2 = turntableGameDialog.r) == null) {
                    return;
                }
                vVar2.p4();
                return;
            }
            if (turntableGameDialog.k || (vVar = turntableGameDialog.r) == null) {
                return;
            }
            vVar.w2(turntableDetails.getGold());
        }
    }

    public static final void j6(TurntableDetails turntableDetails, TurntableGameDialog turntableGameDialog) {
        if (turntableDetails.getParticipate().size() > 1) {
            TurntableView turntableView = turntableGameDialog.h;
            if (turntableView == null) {
                r.z("turntableView");
                turntableView = null;
            }
            turntableView.g();
        }
    }

    protected void E5(Bundle bundle) {
        this.p = bundle != null ? (TurntableDetails) bundle.getParcelable("TURNTABLE_DETAIL_INFO") : null;
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.btn_close);
        this.c = view.findViewById(R.id.btn_rank);
        this.d = view.findViewById(R.id.btn_minimize);
        this.e = view.findViewById(R.id.btn_start);
        this.f = view.findViewById(R.id.tv_people_num);
        this.g = view.findViewById(R.id.tv_coins);
        this.h = (TurntableView) view.findViewById(R.id.turntable);
        View view2 = (RecycledImageView) view.findViewById(R.id.ic_turntable_animate);
        this.i = view2;
        if (view2 == null) {
            r.z("icAnimate");
            view2 = null;
        }
        view2.setAnimation(X5());
        this.j = view.findViewById(R.id.hint);
    }

    protected int J5() {
        return R.layout.dialog_turntable_game;
    }

    protected void L5() {
        super.L5();
        View view = this.b;
        TurntableView turntableView = null;
        if (view == null) {
            r.z("btnClose");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: o9.q
            public final void onClick(View view2) {
                TurntableGameDialog.d6(this.a, view2);
            }
        });
        View view2 = this.c;
        if (view2 == null) {
            r.z("btnRank");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: o9.r
            public final void onClick(View view3) {
                TurntableGameDialog.e6(this.a, view3);
            }
        });
        View view3 = this.d;
        if (view3 == null) {
            r.z("btnMin");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: o9.s
            public final void onClick(View view4) {
                TurntableGameDialog.f6(this.a, view4);
            }
        });
        View view4 = this.e;
        if (view4 == null) {
            r.z("btnStart");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: o9.t
            public final void onClick(View view5) {
                TurntableGameDialog.g6(this.a, view5);
            }
        });
        TurntableView turntableView2 = this.h;
        if (turntableView2 == null) {
            r.z("turntableView");
        } else {
            turntableView = turntableView2;
        }
        turntableView.setTurntableViewListener(this);
    }

    protected boolean M5() {
        return false;
    }

    public final void W5(v vVar) {
        this.r = vVar;
    }

    public final void Z5(String str, String str2, long j) {
        r.h(str, "nick");
        r.h(str2, "avatar");
        this.n = str;
        this.m = str2;
        TurntableDetails turntableDetails = this.p;
        if (turntableDetails == null || !tf.a.b(turntableDetails.getParticipate())) {
            return;
        }
        int size = turntableDetails.getParticipate().size();
        for (int i = 0; i < size; i++) {
            Object obj = turntableDetails.getParticipate().get(i);
            r.g(obj, "get(...)");
            TurntableUserInfo turntableUserInfo = (TurntableUserInfo) obj;
            if (j == turntableUserInfo.getUid()) {
                this.o = turntableUserInfo;
                TurntableView turntableView = this.h;
                if (turntableView == null) {
                    r.z("turntableView");
                    turntableView = null;
                }
                turntableView.e(i);
                return;
            }
        }
    }

    public final void a6() {
        TurntableDetails turntableDetails = this.p;
        if (turntableDetails != null) {
            if (!tf.a.a(turntableDetails.getParticipate())) {
                List participate = turntableDetails.getParticipate();
                r.g(participate, "getParticipate(...)");
                u.A(participate);
            }
            TurntableView turntableView = this.h;
            AppCompatImageView appCompatImageView = null;
            if (turntableView == null) {
                r.z("turntableView");
                turntableView = null;
            }
            turntableView.setDetails(this.p);
            TextView textView = this.f;
            if (textView == null) {
                r.z("tvPeopleNum");
                textView = null;
            }
            textView.setText(turntableDetails.getPeople() + "/" + turntableDetails.getTotalPeople());
            TextView textView2 = this.g;
            if (textView2 == null) {
                r.z("tvCoins");
                textView2 = null;
            }
            textView2.setText(String.valueOf(turntableDetails.getPond()));
            this.k = false;
            if (turntableDetails.isRun()) {
                View view = this.e;
                if (view == null) {
                    r.z("btnStart");
                    view = null;
                }
                b.h(view);
                View view2 = this.j;
                if (view2 == null) {
                    r.z("hint");
                    view2 = null;
                }
                b.h(view2);
            } else {
                View view3 = this.e;
                if (view3 == null) {
                    r.z("btnStart");
                    view3 = null;
                }
                b.l(view3);
                View view4 = this.j;
                if (view4 == null) {
                    r.z("hint");
                    view4 = null;
                }
                b.l(view4);
            }
            View view5 = this.b;
            if (view5 == null) {
                r.z("btnClose");
                view5 = null;
            }
            b.h(view5);
            if (turntableDetails.getInitiatorUid() != CoreManager.getCore(IAuthCore.class).getCurrentUid()) {
                TextView textView3 = this.j;
                if (textView3 == null) {
                    r.z("hint");
                    textView3 = null;
                }
                textView3.setText(R.string.tv_truntable_rule4);
                if (!tf.a.a(turntableDetails.getParticipate())) {
                    Iterator it = turntableDetails.getParticipate().iterator();
                    while (it.hasNext()) {
                        if (((TurntableUserInfo) it.next()).getUid() == CoreManager.getCore(IAuthCore.class).getCurrentUid()) {
                            this.k = true;
                            break;
                        }
                    }
                }
                if (this.k) {
                    AppCompatImageView appCompatImageView2 = this.e;
                    if (appCompatImageView2 == null) {
                        r.z("btnStart");
                    } else {
                        appCompatImageView = appCompatImageView2;
                    }
                    b.h(appCompatImageView);
                    return;
                }
                AppCompatImageView appCompatImageView3 = this.e;
                if (appCompatImageView3 == null) {
                    r.z("btnStart");
                } else {
                    appCompatImageView = appCompatImageView3;
                }
                appCompatImageView.setImageResource(R.mipmap.ic_game_turntable_start_join);
                return;
            }
            TextView textView4 = this.j;
            if (textView4 == null) {
                r.z("hint");
                textView4 = null;
            }
            textView4.setText(R.string.tv_truntable_rule5);
            View view6 = this.b;
            if (view6 == null) {
                r.z("btnClose");
                view6 = null;
            }
            b.l(view6);
            if (!tf.a.b(turntableDetails.getParticipate()) || turntableDetails.getParticipate().size() <= 1) {
                AppCompatImageView appCompatImageView4 = this.e;
                if (appCompatImageView4 == null) {
                    r.z("btnStart");
                } else {
                    appCompatImageView = appCompatImageView4;
                }
                appCompatImageView.setImageResource(R.mipmap.ic_game_turntable_start_disable);
                this.l = false;
                return;
            }
            AppCompatImageView appCompatImageView5 = this.e;
            if (appCompatImageView5 == null) {
                r.z("btnStart");
            } else {
                appCompatImageView = appCompatImageView5;
            }
            appCompatImageView.setImageResource(R.mipmap.ic_game_turntable_start_enable);
            this.l = true;
        }
    }

    public final void b6(TurntableDetails turntableDetails) {
        this.p = turntableDetails;
        a6();
    }

    public final void h6(androidx.fragment.app.u uVar) {
        r.h(uVar, "fragmentManager");
        try {
            super.show(uVar, TurntableGameDialog.class.getSimpleName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void i6() {
        View view = this.e;
        TurntableView turntableView = null;
        if (view == null) {
            r.z("btnStart");
            view = null;
        }
        b.h(view);
        View view2 = this.j;
        if (view2 == null) {
            r.z("hint");
            view2 = null;
        }
        b.h(view2);
        TurntableView turntableView2 = this.h;
        if (turntableView2 == null) {
            r.z("turntableView");
        } else {
            turntableView = turntableView2;
        }
        turntableView.g();
    }

    protected void initiate() {
        a6();
    }

    @Override // com.kiyo.mobile.room.avroom.widget.turntable.TurntableView.c
    public void q5() {
        v vVar = this.r;
        if (vVar != null) {
            vVar.S0(this.m, this.n);
        }
        final TurntableDetails turntableDetails = this.p;
        if (turntableDetails != null) {
            List participate = turntableDetails.getParticipate();
            if (participate != null) {
                participate.remove(this.o);
            }
            TextView textView = this.f;
            TurntableView turntableView = null;
            if (textView == null) {
                r.z("tvPeopleNum");
                textView = null;
            }
            textView.setText(turntableDetails.getParticipate().size() + "/" + turntableDetails.getTotalPeople());
            TurntableView turntableView2 = this.h;
            if (turntableView2 == null) {
                r.z("turntableView");
                turntableView2 = null;
            }
            turntableView2.setDetails(this.p);
            TurntableView turntableView3 = this.h;
            if (turntableView3 == null) {
                r.z("turntableView");
            } else {
                turntableView = turntableView3;
            }
            turntableView.postDelayed(new Runnable() { // from class: o9.p
                public final void run() {
                    TurntableGameDialog.j6(turntableDetails, this);
                }
            }, 1550L);
        }
    }
}