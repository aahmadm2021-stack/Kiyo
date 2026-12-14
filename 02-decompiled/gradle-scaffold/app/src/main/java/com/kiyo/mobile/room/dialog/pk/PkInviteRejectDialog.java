package com.kiyo.mobile.room.dialog.pk;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.x;
import qf.c;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInviteRejectDialog, pkInviteRejectDialog
 */

public final class PkInviteRejectDialog extends BaseCustomDialogFragment {
    public static final a e = new a(null);
    private String b = "";
    private AppCompatTextView c;
    private DrawableTextView d;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkInviteRejectDialog a(String str) {
            PkInviteRejectDialog pkInviteRejectDialog = new PkInviteRejectDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("INVITE_USER", str);
            pkInviteRejectDialog.setArguments(bundle);
            return pkInviteRejectDialog;
        }

        private a() {
        }
    }

    public static final class b extends c {
        b() {
        }

        public void singleClick(View view) {
            PkInviteRejectDialog.this.dismiss();
        }
    }

    protected void E5(Bundle bundle) {
        this.b = bundle != null ? bundle.getString("INVITE_USER", "") : null;
    }

    protected void G5(View view) {
        this.c = view != null ? (AppCompatTextView) view.findViewById(R.id.tv_content) : null;
        this.d = view != null ? (DrawableTextView) view.findViewById(R.id.tv_ok) : null;
    }

    protected int J5() {
        return R.layout.dialog_layout_pk_invited_reject;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        DrawableTextView drawableTextView = this.d;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new b());
        }
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    protected void initiate() {
        String string = this.b;
        if (string == null) {
            string = getString(R.string.app_name);
            r.g(string, "getString(...)");
        }
        AppCompatTextView appCompatTextView = this.c;
        if (appCompatTextView != null) {
            x xVar = x.a;
            Locale locale = Locale.US;
            String string2 = getString(R.string.pk_invite_reject_tip);
            r.g(string2, "getString(...)");
            String str = String.format(locale, string2, Arrays.copyOf(new Object[]{string}, 1));
            r.g(str, "format(...)");
            appCompatTextView.setText(Html.fromHtml(str));
        }
    }
}