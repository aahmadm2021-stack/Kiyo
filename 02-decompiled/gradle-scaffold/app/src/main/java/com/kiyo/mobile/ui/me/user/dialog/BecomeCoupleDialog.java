package com.kiyo.mobile.ui.me.user.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.user.dialog.BecomeCoupleDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.b;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.ext.r;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.x;
import kotlin.q;
import of.h;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: BecomeCoupleDialog, becomeCoupleDialog
 */

public final class BecomeCoupleDialog extends BaseCustomDialogFragment {
    public static final a e = new a(null);
    private AppCompatImageView b;
    private String c = "";
    private String d = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final BecomeCoupleDialog a(String str, String str2) {
            BecomeCoupleDialog becomeCoupleDialog = new BecomeCoupleDialog();
            Bundle bundle = new Bundle();
            bundle.putString("GIFT_NAME", str);
            bundle.putString("GIFT_PIC", str2);
            becomeCoupleDialog.setArguments(bundle);
            return becomeCoupleDialog;
        }

        private a() {
        }
    }

    public static final q R5(final BecomeCoupleDialog becomeCoupleDialog, r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new l() { // from class: qb.b
            public final Object invoke(Object obj) {
                return BecomeCoupleDialog.S5(this.a, (View) obj);
            }
        });
        return q.a;
    }

    public static final q S5(BecomeCoupleDialog becomeCoupleDialog, View view) {
        becomeCoupleDialog.dismiss();
        return q.a;
    }

    protected void E5(Bundle bundle) {
        String string;
        String string2;
        String str = "";
        if (bundle == null || (string = bundle.getString("GIFT_NAME", "")) == null) {
            string = "";
        }
        this.c = string;
        if (bundle != null && (string2 = bundle.getString("GIFT_PIC", "")) != null) {
            str = string2;
        }
        this.d = str;
    }

    protected void G5(View view) {
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextViewFindViewById;
        DrawableTextView drawableTextViewFindViewById;
        if (view == null || (appCompatImageView = (AppCompatImageView) view.findViewById(R.id.iv_couple_gift)) == null) {
            appCompatImageView = null;
        } else if (this.d.length() > 0) {
            h.t(appCompatImageView, this.d);
        } else {
            f.c(appCompatImageView, R.mipmap.icon_yu_chat_list_empty);
        }
        this.b = appCompatImageView;
        if (view != null && (drawableTextViewFindViewById = view.findViewById(R.id.tv_confirm)) != null) {
            b.k(drawableTextViewFindViewById, new l() { // from class: qb.a
                public final Object invoke(Object obj) {
                    return BecomeCoupleDialog.R5(this.a, (r) obj);
                }
            });
        }
        if (view == null || (appCompatTextViewFindViewById = view.findViewById(R.id.tv_rule_content)) == null) {
            return;
        }
        x xVar = x.a;
        String string = getString(R.string.become_couple_rule_content);
        kotlin.jvm.internal.r.g(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.c}, 1));
        kotlin.jvm.internal.r.g(str, "format(...)");
        appCompatTextViewFindViewById.setText(str);
    }

    protected int J5() {
        return R.layout.dialog_layout_become_couple;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    public void onDestroyView() {
        h.a(this.b);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}