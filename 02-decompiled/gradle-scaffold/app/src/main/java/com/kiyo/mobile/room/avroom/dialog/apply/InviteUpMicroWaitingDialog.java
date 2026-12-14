package com.kiyo.mobile.room.avroom.dialog.apply;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class InviteUpMicroWaitingDialog extends BaseCustomDialogFragment {
    private DrawableTextView b;
    private TextView c;
    private DrawableTextView d;
    private int e = 20;
    private final v f = new v();
    private Handler g = new d(Looper.getMainLooper());
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(InviteUpMicroWaitingDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/apply/InviteUpMicroWaitingDialogDelegate;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final InviteUpMicroWaitingDialog a() {
            return new InviteUpMicroWaitingDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            InviteUpMicroWaitingDialog.this.dismiss();
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            r7.a aVarU5 = InviteUpMicroWaitingDialog.this.U5();
            if (aVarU5 != null) {
                aVarU5.J0();
            }
            InviteUpMicroWaitingDialog.this.dismiss();
        }
    }

    public static final class d extends Handler {
        d(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            r.h(message, "msg");
            if (InviteUpMicroWaitingDialog.this.e > 0) {
                InviteUpMicroWaitingDialog.this.e--;
                TextView textView = InviteUpMicroWaitingDialog.this.c;
                if (textView != null) {
                    textView.setText(" (" + InviteUpMicroWaitingDialog.this.e + ")");
                }
                if (InviteUpMicroWaitingDialog.this.e > 0) {
                    sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                InviteUpMicroWaitingDialog.this.e = 0;
                TextView textView2 = InviteUpMicroWaitingDialog.this.c;
                if (textView2 != null) {
                    textView2.setText(" (" + InviteUpMicroWaitingDialog.this.e + ")");
                }
                removeCallbacksAndMessages((Object) null);
                InviteUpMicroWaitingDialog.this.dismiss();
            }
        }
    }

    public final r7.a U5() {
        return (r7.a) this.f.a(this, i[0]);
    }

    private final void V5(r7.a aVar) {
        this.f.b(this, i[0], aVar);
    }

    protected void E5(Bundle bundle) {
    }

    protected void G5(View view) {
        this.b = view != null ? (DrawableTextView) view.findViewById(R.id.btn_reject) : null;
        this.c = view != null ? (TextView) view.findViewById(R.id.tv_reject_time) : null;
        this.d = view != null ? (DrawableTextView) view.findViewById(R.id.tv_confirm) : null;
    }

    protected int J5() {
        return R.layout.layout_dialog_invite_up_micro_waiting;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        DrawableTextView drawableTextView = this.b;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new b());
        }
        DrawableTextView drawableTextView2 = this.d;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new c());
        }
    }

    public final void T5(r7.a aVar) {
        V5(aVar);
    }

    protected void initiate() {
        this.e = 20;
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(" (20)");
        }
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        Handler handler2 = this.g;
        if (handler2 != null) {
            handler2.sendEmptyMessageDelayed(0, 1000L);
        }
    }

    public void onDestroyView() {
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.g = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}