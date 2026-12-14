package com.kiyo.mobile.room.dialog.turntable;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.u;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import o9.a0;
import of.h;

public final class TurntableWinDialog extends BaseCustomDialogFragment {
    public static final a j = new a(null);
    private AppCompatTextView b;
    private AppCompatTextView c;
    private RecycledImageView d;
    private RecycledImageView e;
    private AppCompatImageView f;
    private TurntableDetails g;
    private final f h = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: o9.y
        public final Object invoke() {
            return TurntableWinDialog.S5(this.a);
        }
    });
    private a0 i;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final TurntableWinDialog a(TurntableDetails turntableDetails) {
            TurntableWinDialog turntableWinDialog = new TurntableWinDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("TURNTABLE_DETAIL_INFO", turntableDetails);
            turntableWinDialog.setArguments(bundle);
            return turntableWinDialog;
        }

        private a() {
        }
    }

    public static final Animation S5(TurntableWinDialog turntableWinDialog) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(turntableWinDialog.getContext(), R.anim.light_bg_rotate_anim);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        return animationLoadAnimation;
    }

    private final Animation U5() {
        return (Animation) this.h.getValue();
    }

    public static final TurntableWinDialog V5(TurntableDetails turntableDetails) {
        return j.a(turntableDetails);
    }

    public static final void X5(TurntableWinDialog turntableWinDialog, View view) {
        turntableWinDialog.dismiss();
        a0 a0Var = turntableWinDialog.i;
        if (a0Var != null) {
            a0Var.x0();
        }
    }

    private final void Y5() {
        ImageView imageView;
        TurntableDetails turntableDetails = this.g;
        if (turntableDetails != null) {
            TextView textView = this.b;
            View view = null;
            if (textView == null) {
                r.z("tvNick");
                textView = null;
            }
            textView.setText(turntableDetails.getNick());
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                r.z("icAvater");
                imageView = null;
            } else {
                imageView = imageView2;
            }
            h.j(imageView, turntableDetails.getAvatar(), true, 0, 0, 12, (Object) null);
            TextView textView2 = this.c;
            if (textView2 == null) {
                r.z("tvCoin");
                textView2 = null;
            }
            textView2.setText(String.valueOf(turntableDetails.getPond()));
            View view2 = this.f;
            if (view2 == null) {
                r.z("btn");
                view2 = null;
            }
            b.m(view2, turntableDetails.getInitiatorUid() == CoreManager.getCore(IAuthCore.class).getCurrentUid());
            View view3 = this.b;
            if (view3 == null) {
                r.z("tvNick");
            } else {
                view = view3;
            }
            view.postDelayed(new Runnable() { // from class: o9.z
                public final void run() {
                    TurntableWinDialog.Z5(this.a);
                }
            }, 5000L);
        }
    }

    public static final void Z5(TurntableWinDialog turntableWinDialog) {
        try {
            turntableWinDialog.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void E5(Bundle bundle) {
        if (this.g == null) {
            this.g = bundle != null ? (TurntableDetails) bundle.getParcelable("TURNTABLE_DETAIL_INFO") : null;
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.b = view.findViewById(R.id.tv_nick);
        this.c = view.findViewById(R.id.tv_coins);
        this.d = view.findViewById(R.id.ic_avatar);
        this.e = view.findViewById(R.id.bg_animate);
        this.f = view.findViewById(R.id.btn);
        View view2 = this.e;
        if (view2 == null) {
            r.z("icAnimate");
            view2 = null;
        }
        view2.setAnimation(U5());
    }

    protected int J5() {
        return R.layout.dialog_turntable_win;
    }

    protected void L5() {
        super.L5();
        View view = this.f;
        if (view == null) {
            r.z("btn");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: o9.x
            public final void onClick(View view2) {
                TurntableWinDialog.X5(this.a, view2);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void T5(a0 a0Var) {
        this.i = a0Var;
    }

    public final void W5(TurntableDetails turntableDetails) {
        this.g = turntableDetails;
        Y5();
    }

    public final void a6(u uVar) {
        r.h(uVar, "fragmentManager");
        try {
            super.show(uVar, TurntableWinDialog.class.getSimpleName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void initiate() {
        Y5();
    }
}