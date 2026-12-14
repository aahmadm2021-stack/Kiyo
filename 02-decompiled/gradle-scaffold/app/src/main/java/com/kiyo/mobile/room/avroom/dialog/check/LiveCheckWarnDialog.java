package com.kiyo.mobile.room.avroom.dialog.check;

import android.os.CountDownTimer;
import android.text.Html;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: LiveCheckWarnDialog, LiveCheckWarnDialogDelegate, liveCheckWarnDialog
 */

public final class LiveCheckWarnDialog extends BaseCustomDialogFragment {
    private CountDownTimer b;
    private final v c = new v();
    private AppCompatTextView d;
    private AppCompatTextView e;
    static final /* synthetic */ j[] g = {u.f(new MutablePropertyReference1Impl(LiveCheckWarnDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/check/LiveCheckWarnDialogDelegate;", 0))};
    public static final a f = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LiveCheckWarnDialog a() {
            return new LiveCheckWarnDialog();
        }

        private a() {
        }
    }

    public static final class b extends CountDownTimer {
        b() {
            super(300000L, 1000L);
        }

        public void onFinish() {
            t7.b bVarT5 = LiveCheckWarnDialog.this.T5();
            if (bVarT5 != null) {
                bVarT5.n1();
            }
            LiveCheckWarnDialog.this.dismiss();
        }

        public void onTick(long j) {
            String str = (j / 1000) + "s";
            AppCompatTextView appCompatTextView = LiveCheckWarnDialog.this.e;
            if (appCompatTextView != null) {
                x xVar = x.a;
                Locale locale = Locale.US;
                String string = LiveCheckWarnDialog.this.getString(R.string.live_check_notice_tips);
                r.g(string, "getString(...)");
                String str2 = String.format(locale, string, Arrays.copyOf(new Object[]{str}, 1));
                r.g(str2, "format(...)");
                appCompatTextView.setText(Html.fromHtml(str2));
            }
        }
    }

    public final t7.b T5() {
        return (t7.b) this.c.a(this, g[0]);
    }

    public static final void U5(LiveCheckWarnDialog liveCheckWarnDialog, View view) {
        liveCheckWarnDialog.dismiss();
    }

    private final void V5(t7.b bVar) {
        this.c.b(this, g[0], bVar);
    }

    protected void G5(View view) {
        this.d = view != null ? (AppCompatTextView) view.findViewById(R.id.tv_countdown) : null;
        this.e = view != null ? (AppCompatTextView) view.findViewById(R.id.tv_content) : null;
    }

    protected int J5() {
        return R.layout.layout_dialog_live_check_warn;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: t7.a
                public final void onClick(View view) {
                    LiveCheckWarnDialog.U5(this.a, view);
                }
            });
        }
    }

    protected boolean M5() {
        return false;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void S5(t7.b bVar) {
        V5(bVar);
    }

    protected void initiate() {
        b bVar = new b();
        this.b = bVar;
        bVar.start();
    }

    public void onDestroyView() {
        CountDownTimer countDownTimer = this.b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.b = null;
        t7.b bVarT5 = T5();
        if (bVarT5 != null) {
            bVarT5.R();
        }
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}