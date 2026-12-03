package com.kiyo.mobile.room.avroom.dialog.multi;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;

// Source file: SourceFile
public final class MultiGuestRuleDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog$a b;

    static {
        MultiGuestRuleDialog$a v0 = new MultiGuestRuleDialog$a(0);
        MultiGuestRuleDialog.b = v0;
    }

    public MultiGuestRuleDialog() {
        super();
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.tv_multi_rule);
        } else {
        }
        if (0 == 0) {
        } else {
            String v0 = this.getString(R.string.multi_guest_rule_tips);
            Spanned v0 = Html.fromHtml(v0);
            0.setText(v0);
        }
    }

    protected int U3() {
        return R.layout.layout_dialog_multi_guest_rule;
    }

    protected int V3() {
        return 17;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -2);
        }
    }

    // === Inner / Anonymous Class: MultiGuestRuleDialog$a ===
    // Source file: SourceFile
    public final class MultiGuestRuleDialog$a {
        private MultiGuestRuleDialog$a() {
            super();
        }

        public MultiGuestRuleDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.multi.MultiGuestRuleDialog a() {
            MultiGuestRuleDialog v0 = new MultiGuestRuleDialog();
            return v0;
        }

    }
}
