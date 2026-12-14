package com.kiyo.mobile.room.avroom.dialog.multi;

import android.text.Html;
import android.view.View;
import android.view.Window;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import kotlin.jvm.internal.k;

public final class MultiGuestRuleDialog extends BaseCustomDialogFragment {
    public static final a b = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MultiGuestRuleDialog a() {
            return new MultiGuestRuleDialog();
        }

        private a() {
        }
    }

    protected void G5(View view) {
        DrawableTextView drawableTextViewFindViewById;
        if (view == null || (drawableTextViewFindViewById = view.findViewById(R.id.tv_multi_rule)) == null) {
            return;
        }
        drawableTextViewFindViewById.setText(Html.fromHtml(getString(R.string.multi_guest_rule_tips)));
    }

    protected int J5() {
        return R.layout.layout_dialog_multi_guest_rule;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }
}