package com.kiyo.mobile.room.avroom.dialog.check;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import f6.a;
import f6.b;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;
import kotlin.reflect.h;
import kotlin.reflect.j;
import ua.a;

// Source file: SourceFile
public final class LiveCheckWarnDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements ua.b {
    public static final com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog$a f;
    static final kotlin.reflect.j[] g;
    private ua.a b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private androidx.appcompat.widget.AppCompatTextView d;
    private androidx.appcompat.widget.AppCompatTextView e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LiveCheckWarnDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/check/LiveCheckWarnDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LiveCheckWarnDialog.g = new j[][1];
        LiveCheckWarnDialog$a v0 = new LiveCheckWarnDialog$a(0);
        LiveCheckWarnDialog.f = v0;
    }

    public LiveCheckWarnDialog() {
        super();
        n v0 = new n();
        this.c = v0;
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog p0, android.view.View p1) {
        LiveCheckWarnDialog.d4(p0, p1);
    }

    private final f6.b c4() {
        Object v0 = this.c.a(this, LiveCheckWarnDialog.g[0]);
        return ((b) v0);
    }

    private static final void d4(com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    private final void e4(f6.b p0) {
        this.c.b(this, LiveCheckWarnDialog.g[0], p0);
    }

    public void L2(long p0) {
        String p0 = TimeUtils.secToTime(((int) (p0 / 1000)));
        if (this.e == 0) {
        } else {
            String v1 = this.getString(R.string.live_check_notice_tips);
            t.e(v1, "getString(...)");
            new Object[][1][0] = p0;
            Object[] p0 = Arrays.copyOf(new Object[][1], 1);
            String p0 = String.format(Locale.US, v1, p0);
            t.e(p0, "format(locale, format, *args)");
            Spanned p0 = Html.fromHtml(p0);
            this.e.setText(p0);
        }
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.tv_countdown);
        } else {
        }
        this.d = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.tv_content);
        }
        this.e = ((AppCompatTextView) p0);
    }

    protected int U3() {
        return R.layout.layout_dialog_live_check_warn;
    }

    protected int V3() {
        return 17;
    }

    protected void W3() {
        if (this.d != 0) {
            a v1 = new a(this);
            this.d.setOnClickListener(v1);
        }
    }

    protected boolean X3() {
        return 0;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    public final void b4(f6.b p0) {
        this.e4(p0);
    }

    protected void initiate() {
        a v0 = new a(300000, v2, 1000, v4);
        v0.m(this);
        v0.n();
        this.b = v0;
    }

    public void onCancel() {
        return;
    }

    public void onDestroyView() {
        if (this.b != 0) {
            this.b.o();
            this.b.m(0);
        }
        b v0 = this.c4();
        if (v0 != 0) {
            v0.Q();
        }
        this.onDestroyView();
    }

    public void u() {
        b v0 = this.c4();
        if (v0 != 0) {
            v0.Q1();
        }
        this.dismiss();
    }

    // === Inner / Anonymous Class: LiveCheckWarnDialog$a ===
    // Source file: SourceFile
    public final class LiveCheckWarnDialog$a {
        private LiveCheckWarnDialog$a() {
            super();
        }

        public LiveCheckWarnDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.check.LiveCheckWarnDialog a() {
            LiveCheckWarnDialog v0 = new LiveCheckWarnDialog();
            return v0;
        }

    }
}
