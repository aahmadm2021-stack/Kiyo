package com.kiyo.mobile.room.dialog.roomModel;

import com.kiyo.mobile.R;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.roomModel.RoomModelPairSuccessDialog;
import com.tongdaxing.erban.databinding.DialogAudioPairSuccessBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.xchat_core.bean.room.RoomPairResultInfo;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_framework.util.util.thread.ThreadUtil;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;

public final class RoomModelPairSuccessDialog extends BaseCustomDialogFragment {
    private final e b = new e(new b(this));
    private RoomPairResultInfo c;
    private ValueAnimator d;
    private ValueAnimator e;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(RoomModelPairSuccessDialog.class, "binding", "getBinding()Lcom/tongdaxing/erban/databinding/DialogAudioPairSuccessBinding;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomModelPairSuccessDialog a(RoomPairResultInfo roomPairResultInfo) {
            r.h(roomPairResultInfo, "roomPairResultInfo");
            RoomModelPairSuccessDialog roomModelPairSuccessDialog = new RoomModelPairSuccessDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", roomPairResultInfo);
            roomModelPairSuccessDialog.setArguments(bundle);
            return roomModelPairSuccessDialog;
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogAudioPairSuccessBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogAudioPairSuccessBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogAudioPairSuccessBinding");
        }
    }

    public static final class c implements Animator.AnimatorListener {
        c() {
        }

        public void onAnimationCancel(Animator animator) {
            r.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            r.h(animator, "animation");
            RoomModelPairSuccessDialog.this.V5();
        }

        public void onAnimationRepeat(Animator animator) {
            r.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            r.h(animator, "animation");
        }
    }

    public static final class d implements Animator.AnimatorListener {
        d() {
        }

        public static final void b(RoomModelPairSuccessDialog roomModelPairSuccessDialog) {
            if (roomModelPairSuccessDialog.H5()) {
                roomModelPairSuccessDialog.a6();
            }
        }

        public void onAnimationCancel(Animator animator) {
            r.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            r.h(animator, "animation");
            final RoomModelPairSuccessDialog roomModelPairSuccessDialog = RoomModelPairSuccessDialog.this;
            ThreadUtil.runOnUiThread(new Runnable() { // from class: n9.y0
                public final void run() {
                    RoomModelPairSuccessDialog.d.b(roomModelPairSuccessDialog);
                }
            });
        }

        public void onAnimationRepeat(Animator animator) {
            r.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            r.h(animator, "animation");
        }
    }

    public static final void W5(final RoomModelPairSuccessDialog roomModelPairSuccessDialog) {
        if (roomModelPairSuccessDialog.H5()) {
            com.tongdaxing.erban.libcommon.ext.b.h(roomModelPairSuccessDialog.Y5().bg);
            com.tongdaxing.erban.libcommon.ext.b.h(roomModelPairSuccessDialog.Y5().close);
            roomModelPairSuccessDialog.Y5().close.post(new Runnable() { // from class: n9.v0
                public final void run() {
                    RoomModelPairSuccessDialog.X5(this.a);
                }
            });
        }
    }

    public static final void X5(RoomModelPairSuccessDialog roomModelPairSuccessDialog) {
        roomModelPairSuccessDialog.dismiss();
    }

    private final DialogAudioPairSuccessBinding Y5() {
        return (DialogAudioPairSuccessBinding) this.b.c(this, g[0]);
    }

    public static final void Z5(RoomModelPairSuccessDialog roomModelPairSuccessDialog, View view) {
        roomModelPairSuccessDialog.V5();
    }

    public static final void b6(RoomModelPairSuccessDialog roomModelPairSuccessDialog) {
        roomModelPairSuccessDialog.dismiss();
    }

    public static final void c6(RoomModelPairSuccessDialog roomModelPairSuccessDialog, float f2, ValueAnimator valueAnimator) {
        r.h(valueAnimator, "it");
        ConstraintLayout constraintLayout = roomModelPairSuccessDialog.Y5().bg;
        Object animatedValue = valueAnimator.getAnimatedValue();
        r.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        constraintLayout.setTranslationY(((Float) animatedValue).floatValue() * f2);
    }

    public static final void e6(ValueAnimator valueAnimator, Ref.BooleanRef booleanRef, RoomModelPairSuccessDialog roomModelPairSuccessDialog, float f2, ValueAnimator valueAnimator2) {
        r.h(valueAnimator2, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        r.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (((int) fFloatValue) == 0) {
            booleanRef.element = true;
        }
        roomModelPairSuccessDialog.Y5().icHeart.setScaleX(fFloatValue);
        roomModelPairSuccessDialog.Y5().icHeart.setScaleY(fFloatValue);
        float f3 = fFloatValue / f2;
        roomModelPairSuccessDialog.Y5().icHeart.setAlpha(booleanRef.element ? 1 - f3 : f3);
        if (!booleanRef.element) {
            ConstraintLayout constraintLayout = roomModelPairSuccessDialog.Y5().bg;
            constraintLayout.setAlpha(0.0f);
            constraintLayout.setScaleX(0.0f);
            constraintLayout.setScaleY(0.0f);
            return;
        }
        ConstraintLayout constraintLayout2 = roomModelPairSuccessDialog.Y5().bg;
        constraintLayout2.setAlpha(f3);
        float fMin = Math.min(fFloatValue, 1.0f);
        constraintLayout2.setScaleX(fMin);
        constraintLayout2.setScaleY(fMin);
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            RoomPairResultInfo serializable = bundle.getSerializable("data");
            this.c = serializable instanceof RoomPairResultInfo ? serializable : null;
        }
        if (this.c == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    protected int J5() {
        return R.layout.dialog_audio_pair_success;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        Y5().close.setOnClickListener(new View.OnClickListener() { // from class: n9.s0
            public final void onClick(View view) {
                RoomModelPairSuccessDialog.Z5(this.a, view);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void V5() {
        ThreadUtil.runOnUiThread(new Runnable() { // from class: n9.u0
            public final void run() {
                RoomModelPairSuccessDialog.W5(this.a);
            }
        });
    }

    public final void a6() {
        if (this.e == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f});
            valueAnimatorOfFloat.setDuration(5000L);
            final float fA = f.a(((BaseCustomDialogFragment) this).a, 312.0f) * (-0.1f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n9.w0
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RoomModelPairSuccessDialog.c6(this.a, fA, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new c());
            this.e = valueAnimatorOfFloat;
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.start();
        }
        Y5().close.postDelayed(new Runnable() { // from class: n9.x0
            public final void run() {
                RoomModelPairSuccessDialog.b6(this.a);
            }
        }, 7000L);
    }

    public final void d6() {
        float screenHeight = Dimens.INSTANCE.getScreenHeight() / f.a(((BaseCustomDialogFragment) this).a, 235.0f);
        final float f2 = 1.5f * screenHeight;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[]{screenHeight, f2, 0.0f, screenHeight, f2});
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n9.t0
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RoomModelPairSuccessDialog.e6(valueAnimatorOfFloat, booleanRef, this, f2, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new d());
        this.d = valueAnimatorOfFloat;
        booleanRef.element = false;
        valueAnimatorOfFloat.cancel();
        valueAnimatorOfFloat.start();
    }

    protected void initiate() {
        RoomPairResultInfo roomPairResultInfo = this.c;
        if (roomPairResultInfo != null) {
            h.j(Y5().avatar1, roomPairResultInfo.getGuestAvatar(), true, 0, 0, 12, (Object) null);
            h.j(Y5().avatar2, roomPairResultInfo.getAvatar(), true, 0, 0, 12, (Object) null);
            Y5().nick1.setText(roomPairResultInfo.getGuestNick());
            Y5().nick2.setText(roomPairResultInfo.getNick());
            Y5().tvPair.setText(String.valueOf(roomPairResultInfo.getPairValue()));
        }
        d6();
    }

    public void onDestroyView() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.e = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}