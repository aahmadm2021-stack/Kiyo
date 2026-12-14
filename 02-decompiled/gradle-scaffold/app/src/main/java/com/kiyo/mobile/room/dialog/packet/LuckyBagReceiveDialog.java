package com.kiyo.mobile.room.dialog.packet;

import com.kiyo.mobile.R;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import k9.e;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class LuckyBagReceiveDialog extends BaseCustomDialogFragment {
    private final v b = new v();
    private NickNameView c;
    private AppCompatTextView d;
    private AppCompatTextView e;
    private AppCompatImageView f;
    private AppCompatImageView g;
    private LuckyBagInfo h;
    private ObjectAnimator i;
    static final /* synthetic */ j[] k = {u.f(new MutablePropertyReference1Impl(LuckyBagReceiveDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/packet/LuckyBagReceiveDialogDelegate;", 0))};
    public static final a j = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LuckyBagReceiveDialog a(LuckyBagInfo luckyBagInfo) {
            r.h(luckyBagInfo, "luckyBagInfo");
            LuckyBagReceiveDialog luckyBagReceiveDialog = new LuckyBagReceiveDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("LUCKY_BAG_INFO", luckyBagInfo);
            luckyBagReceiveDialog.setArguments(bundle);
            return luckyBagReceiveDialog;
        }

        private a() {
        }
    }

    private final void S5() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.i = null;
    }

    private final e T5() {
        return (e) this.b.a(this, k[0]);
    }

    public static final LuckyBagReceiveDialog U5(LuckyBagInfo luckyBagInfo) {
        return j.a(luckyBagInfo);
    }

    public static final void W5(LuckyBagReceiveDialog luckyBagReceiveDialog, View view) {
        luckyBagReceiveDialog.Z5();
        AppCompatTextView appCompatTextView = luckyBagReceiveDialog.e;
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(false);
        }
        e eVarT5 = luckyBagReceiveDialog.T5();
        if (eVarT5 != null) {
            LuckyBagInfo luckyBagInfo = luckyBagReceiveDialog.h;
            r.e(luckyBagInfo);
            eVarT5.V(luckyBagInfo);
        }
    }

    public static final void X5(LuckyBagReceiveDialog luckyBagReceiveDialog, View view) {
        luckyBagReceiveDialog.dismiss();
    }

    private final void Y5(e eVar) {
        this.b.b(this, k[0], eVar);
    }

    private final void Z5() {
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatImageView, "rotationY", new float[]{0.0f, 720.0f});
            this.i = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setDuration(2500L);
                objectAnimatorOfFloat.start();
            }
        }
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.h = bundle.getParcelable("LUCKY_BAG_INFO");
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        if (this.h == null) {
            dismiss();
            return;
        }
        this.c = view.findViewById(R.id.tv_nick);
        this.d = view.findViewById(R.id.tv_gold);
        this.g = view.findViewById(R.id.iv_gold);
        this.e = view.findViewById(R.id.tv_open);
        this.f = view.findViewById(R.id.iv_close);
    }

    protected int J5() {
        return R.layout.dialog_lucky_bag_receive;
    }

    protected void L5() {
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: k9.c
                public final void onClick(View view) {
                    LuckyBagReceiveDialog.W5(this.a, view);
                }
            });
        }
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: k9.d
                public final void onClick(View view) {
                    LuckyBagReceiveDialog.X5(this.a, view);
                }
            });
        }
    }

    public final void R5(e eVar) {
        Y5(eVar);
    }

    public final void V5() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setEnabled(true);
        }
    }

    public void dismiss() {
        super.dismiss();
        e eVarT5 = T5();
        if (eVarT5 != null) {
            eVarT5.B1();
        }
    }

    protected void initiate() {
        LuckyBagInfo luckyBagInfo = this.h;
        if (luckyBagInfo != null) {
            NickNameView nickNameView = this.c;
            if (nickNameView != null) {
                nickNameView.setText(luckyBagInfo.getNick());
                nickNameView.setVipGrade(Integer.valueOf(luckyBagInfo.getVipGrade()));
            }
            AppCompatTextView appCompatTextView = this.d;
            if (appCompatTextView != null) {
                appCompatTextView.setText(String.valueOf(luckyBagInfo.getTotalGold()));
            }
        }
    }

    public void onDestroyView() {
        S5();
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}