package com.kiyo.mobile.room.dialog.pk;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.pk.PkPrepareConnectDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;
import of.h;

public final class PkPrepareConnectDialog extends BaseCustomDialogFragment {
    private View b;
    private AppCompatTextView c;
    private RecycledShapeableImageView d;
    private DrawableTextView e;
    private boolean h;
    static final /* synthetic */ j[] k = {u.f(new MutablePropertyReference1Impl(PkPrepareConnectDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0))};
    public static final a j = new a(null);
    private final v f = new v();
    private int g = -1;
    private Handler i = new c(Looper.getMainLooper());

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPrepareConnectDialog a() {
            return new PkPrepareConnectDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            l9.a aVarW5 = PkPrepareConnectDialog.this.W5();
            if (aVarW5 != null) {
                aVarW5.Z();
            }
        }
    }

    public static final class c extends Handler {
        c(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            r.h(message, "msg");
            if (PkPrepareConnectDialog.this.g > 0) {
                PkPrepareConnectDialog.this.g--;
                AppCompatTextView appCompatTextView = PkPrepareConnectDialog.this.c;
                if (appCompatTextView != null) {
                    x xVar = x.a;
                    Locale locale = Locale.US;
                    String string = PkPrepareConnectDialog.this.getString(R.string.pk_connect_countdown);
                    r.g(string, "getString(...)");
                    String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(PkPrepareConnectDialog.this.g)}, 1));
                    r.g(str, "format(...)");
                    appCompatTextView.setText(Html.fromHtml(str));
                }
                if (PkPrepareConnectDialog.this.g > 0) {
                    sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                l9.a aVarW5 = PkPrepareConnectDialog.this.W5();
                if (aVarW5 != null) {
                    aVarW5.L3();
                }
                PkPrepareConnectDialog.this.g = -1;
                PkPrepareConnectDialog.this.h = false;
                PkPrepareConnectDialog.this.dismiss();
            }
        }
    }

    public final l9.a W5() {
        return (l9.a) this.f.a(this, k[0]);
    }

    public static final void X5(PkPrepareConnectDialog pkPrepareConnectDialog, View view) {
        pkPrepareConnectDialog.dismiss();
    }

    private final void Y5(l9.a aVar) {
        this.f.b(this, k[0], aVar);
    }

    protected void G5(View view) {
        this.b = view != null ? view.findViewById(R.id.blank_close) : null;
        this.c = view != null ? (AppCompatTextView) view.findViewById(R.id.tv_countdown) : null;
        this.e = view != null ? (DrawableTextView) view.findViewById(R.id.dt_cancel) : null;
        this.d = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar_inviter) : null;
    }

    protected int J5() {
        return R.layout.layout_dialog_pk_prepare_connect;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: l9.g
                public final void onClick(View view2) {
                    PkPrepareConnectDialog.X5(this.a, view2);
                }
            });
        }
        DrawableTextView drawableTextView = this.e;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new b());
        }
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

    public final void V5(l9.a aVar) {
        Y5(aVar);
    }

    protected void initiate() {
        UserInfo cacheLoginUserInfo;
        IUserCore core = CoreManager.getCore(IUserCore.class);
        if (core == null || (cacheLoginUserInfo = core.getCacheLoginUserInfo()) == null) {
            dismiss();
            return;
        }
        h.j(this.d, cacheLoginUserInfo.getAvatar(), true, 0, 0, 12, (Object) null);
        this.g = 60;
        this.h = true;
        Handler handler = this.i;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(0, 1000L);
        }
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            x xVar = x.a;
            Locale locale = Locale.US;
            String string = getString(R.string.pk_connect_countdown);
            r.g(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(this.g)}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(Html.fromHtml(str));
        }
    }

    public void onDestroyView() {
        Handler handler = this.i;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.i = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void onDismiss(DialogInterface dialogInterface) {
        int i;
        r.h(dialogInterface, "dialog");
        l9.a aVarW5 = W5();
        if (aVarW5 == null || !this.h || (i = this.g) <= 0) {
            return;
        }
        aVarW5.M(i);
        Y5(null);
    }
}