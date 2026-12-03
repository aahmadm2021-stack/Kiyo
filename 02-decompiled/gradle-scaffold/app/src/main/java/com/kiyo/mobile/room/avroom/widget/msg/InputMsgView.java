package com.kiyo.mobile.room.avroom.widget.msg;

import android.content.Context;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.a;
import com.blankj.utilcode.util.ToastUtils;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.room.model.RoomModel;
import com.tongdaxing.erban.databinding.LayoutInputMsgBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.xchat_core.bean.room.FreeBarragesBean;
import com.tongdaxing.xchat_core.constant.Dimens;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class InputMsgView extends android.widget.RelativeLayout implements x5.b, android.text.TextWatcher {
    static final kotlin.reflect.j[] f;
    private boolean a;
    private final com.tongdaxing.erban.libcommon.ext.n b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final kotlin.f d;
    private final com.tongdaxing.erban.databinding.LayoutInputMsgBinding e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(InputMsgView.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/msg/InputMsgViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(InputMsgView.class, "_aitTextWatcherDelegate", "get_aitTextWatcherDelegate()Landroid/text/TextWatcher;", 0);
        h v1 = w.e(v1);
        new j[][2][1] = v1;
        InputMsgView.f = new j[][2];
    }

    public InputMsgView(android.content.Context p0, android.util.AttributeSet p1) {
        t.f(p0, "context");
        this.<init>(p0, p1, 0, 4, 0);
    }

    public InputMsgView(android.content.Context p0, android.util.AttributeSet p1, int p2) {
        t.f(p0, "context");
        super(p0, p1, p2);
        n p1 = new n();
        this.b = p1;
        n p1 = new n();
        this.c = p1;
        f p1 = g.a(LazyThreadSafetyMode.NONE, InputMsgView$roomModel$2.INSTANCE);
        this.d = p1;
        LayoutInflater p1 = LayoutInflater.from(p0);
        LayoutInputMsgBinding p1 = LayoutInputMsgBinding.inflate(p1, this, 1);
        t.e(p1, "inflate(...)");
        this.e = p1;
        int p2 = a.getColor(p0, R.color.black_transparent_20);
        this.setBackgroundColor(p2);
        a p2 = new a(this);
        this.setOnTouchListener(p2);
        InputMsgView$2 v0 = new InputMsgView$2(this);
        c.l(p1.inputSend, v0);
        b v0 = new b(this);
        p1.inputEdit.setOnEditorActionListener(v0);
        p1.inputEdit.addTextChangedListener(this);
        c p2 = new c(this, p0);
        p1.inputBarrageIv.setOnClickListener(p2);
    }

    public InputMsgView(android.content.Context p0, android.util.AttributeSet p1, int p2, int p3, kotlin.jvm.internal.o p4) {
        if ((p3 & 2) != 0) {
        }
        if ((p3 & 4) != 0) {
        }
        super(p0, 0, 0);
    }

    public static void c(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.content.Context p1, android.view.View p2) {
        InputMsgView.h(p0, p1, p2);
    }

    public static boolean d(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.view.View p1, android.view.MotionEvent p2) {
        boolean p0 = InputMsgView.f(p0, p1, p2);
        return p0;
    }

    public static boolean e(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        boolean p0 = InputMsgView.g(p0, p1, p2, p3);
        return p0;
    }

    private static final boolean f(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.view.View p1, android.view.MotionEvent p2) {
        t.f(p0, "this$0");
        p0.e.inputEdit.clearFocus();
        p0.o();
        c.i(p0);
        return 0;
    }

    private static final boolean g(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3) {
        t.f(p0, "this$0");
        if (p2 == 0) {
            Editable p2 = p0.e.inputEdit.getText();
            StringBuilder p3 = new StringBuilder();
            p3.append(p2);
            p3.append(" ");
            String p2 = p3.toString();
            p0.e.inputEdit.setText(p2);
            Editable p1 = p0.e.inputEdit.getText();
            String p1 = String.valueOf(p1);
            int p1 = p1.length();
            p0.e.inputEdit.setSelection(p1);
        }
        return 0;
    }

    private final com.kiyo.mobile.room.model.RoomModel getRoomModel() {
        Object v0 = this.d.getValue();
        return ((RoomModel) v0);
    }

    private final android.text.TextWatcher get_aitTextWatcherDelegate() {
        Object v0 = this.c.a(this, InputMsgView.f[1]);
        return ((TextWatcher) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.msg.d get_delegate() {
        Object v0 = this.b.a(this, InputMsgView.f[0]);
        return ((d) v0);
    }

    private static final void h(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0, android.content.Context p1, android.view.View p2) {
        t.f(p0, "this$0");
        t.f(p1, "$context");
        p0.a = (p0.a ^ 1);
        if ((p0.a ^ 1) != 0) {
            p0.e.inputBarrageIv.setImageResource(R.mipmap.icon_barrage_open);
            String p1 = p1.getString(R.string.live_room_send_barrage_cost);
            p0.e.inputEdit.setHint(p1);
            p0.r();
        } else {
            c.i(p0.e.rlBarrage);
            p0.e.inputBarrageIv.setImageResource(R.mipmap.icon_barrage_close);
            String p1 = p1.getString(R.string.input_send_msg_content);
            p0.e.inputEdit.setHint(p1);
        }
    }

    public static final boolean i(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
        return p0.a;
    }

    public static final com.tongdaxing.erban.databinding.LayoutInputMsgBinding j(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
        return p0.e;
    }

    public static final com.kiyo.mobile.room.avroom.widget.msg.d k(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
        d p0 = p0.get_delegate();
        return p0;
    }

    private final void r() {
        RoomModel v0 = this.getRoomModel();
        InputMsgView$refreshData$1 v1 = new InputMsgView$refreshData$1(this);
        v0.r(v1);
    }

    private final void set_aitTextWatcherDelegate(android.text.TextWatcher p0) {
        this.c.b(this, InputMsgView.f[1], p0);
    }

    private final void set_delegate(com.kiyo.mobile.room.avroom.widget.msg.d p0) {
        this.b.b(this, InputMsgView.f[0], p0);
    }

    public void a(String p0, int p1, int p2) {
        Editable p2 = this.e.inputEdit.getEditableText();
        p2.insert(p1, p0);
    }

    public void afterTextChanged(android.text.Editable p0) {
        TextWatcher v0 = this.get_aitTextWatcherDelegate();
        if (v0 != 0) {
            v0.afterTextChanged(p0);
        }
    }

    public void b(int p0, int p1) {
        Editable v0 = this.e.inputEdit.getEditableText();
        v0.replace(p0, ((p1 + p0) + -1), "");
    }

    public void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        TextWatcher v0 = this.get_aitTextWatcherDelegate();
        if (v0 != 0) {
            v0.beforeTextChanged(p0, p1, p2, p3);
        }
    }

    public final String getInputText() {
        Editable v0 = this.e.inputEdit.getText();
        String v0 = String.valueOf(v0);
        return v0;
    }

    public final void l(android.text.TextWatcher p0) {
        t.f(p0, "_aitTextWatcherDelegate");
        this.set_aitTextWatcherDelegate(p0);
    }

    public final void m(com.kiyo.mobile.room.avroom.widget.msg.d p0) {
        this.set_delegate(p0);
    }

    public final void n() {
        this.e.inputEdit.clearFocus();
        this.o();
        c.i(this);
    }

    public final void o() {
        Context v0 = this.getContext();
        Object v0 = v0.getSystemService("input_method");
        t.d(v0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        IBinder v1 = this.e.inputEdit.getWindowToken();
        ((InputMethodManager) v0).hideSoftInputFromWindow(v1, 0);
        d v0 = this.get_delegate();
        if (v0 != 0) {
            v0.D2();
        }
        this.setInputText("");
    }

    protected void onDetachedFromWindow() {
        this.n();
        this.e.inputEdit.removeTextChangedListener(this);
        this.onDetachedFromWindow();
    }

    public void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        TextWatcher v0 = this.get_aitTextWatcherDelegate();
        if (v0 != 0) {
            v0.onTextChanged(p0, p1, p2, p3);
        }
    }

    public final void p(int p0) {
        ViewGroup$LayoutParams p0 = this.getLayoutParams();
        t.d(p0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout$b) p0).bottomMargin = 0;
        this.setLayoutParams(((ConstraintLayout$b) p0));
        this.n();
    }

    public final void q(int p0) {
        ViewGroup$LayoutParams v0 = this.getLayoutParams();
        t.d(v0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        int v1 = Dimens.INSTANCE.getScreenHeight();
        StringBuilder v2 = new StringBuilder();
        v2.append("keyBoardShow --> height : ");
        v2.append(p0);
        v2.append(" ; screen : ");
        v2.append(v1);
        String v1 = v2.toString();
        LogUtil.d("InputMsgViewKt", v1);
        ((ConstraintLayout$b) v0).bottomMargin = p0;
        this.setLayoutParams(((ConstraintLayout$b) v0));
    }

    public final void s() {
        this.e.inputEdit.setFocusable(1);
        this.e.inputEdit.setFocusableInTouchMode(1);
        this.e.inputEdit.requestFocus();
    }

    public final void setFreeBarrages(int p0) {
        if (p0 > 0) {
        } else {
        }
        c.o(this.e.rlBarrage, 0);
        if (p0 > 99) {
        } else {
            String p0 = String.valueOf("99+");
        }
        this.e.tvFreeBarrages.setText(p0);
    }

    public final void setInputText(String p0) {
        if (p0 == 0) {
        }
        this.e.inputEdit.setText("");
        int p0 = "".length();
        this.e.inputEdit.setSelection(p0);
        this.e.inputEdit.setFocusable(1);
        this.e.inputEdit.setFocusableInTouchMode(1);
        this.e.inputEdit.requestFocus();
    }

    public final void t() {
        InputMsgView$a v0 = new InputMsgView$a(this);
        this.postDelayed(v0, 80, v2);
    }

    // === Inner / Anonymous Class: InputMsgView$a ===
    // Source file: SourceFile
    public final class InputMsgView$a implements Runnable {
        final com.kiyo.mobile.room.avroom.widget.msg.InputMsgView a;

        public InputMsgView$a(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            Context v0 = this.a.getContext();
            Object v0 = v0.getSystemService("input_method");
            t.d(v0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            LayoutInputMsgBinding v1 = InputMsgView.j(this.a);
            ((InputMethodManager) v0).showSoftInput(v1.inputEdit, 2);
        }

    }

    // === Inner / Anonymous Class: InputMsgView$refreshData$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Lcom/tongdaxing/xchat_core/bean/room/FreeBarragesBean;>;
    public final class InputMsgView$refreshData$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.avroom.widget.msg.InputMsgView a;

        InputMsgView$refreshData$1(com.kiyo.mobile.room.avroom.widget.msg.InputMsgView p0) {
            this.a = p0;
            super();
        }

        public void a(String p0, com.tongdaxing.xchat_core.bean.room.FreeBarragesBean p1) {
            t.f(p0, "message");
            if (p1 != 0) {
                int p0 = p1.getBarrageNum();
            } else {
            }
            this.a.setFreeBarrages(0);
        }

        public void onFailure(int p0, String p1) {
            t.f(p1, "msg");
            ToastUtils.t(p1, new Object[][0]);
        }

        public void onSuccess(String p0, Object p1) {
            this.a(p0, ((FreeBarragesBean) p1));
        }

    }
}
