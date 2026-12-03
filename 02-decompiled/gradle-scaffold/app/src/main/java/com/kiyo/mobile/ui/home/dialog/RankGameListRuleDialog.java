package com.kiyo.mobile.ui.home.dialog;

import android.text.method.MovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.view.Window;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogLayoutRankGameListRuleBinding;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class RankGameListRuleDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog$a d;
    static final kotlin.reflect.j[] e;
    public com.kiyo.mobile.ui.home.dialog.d b;
    private final com.hi.dhl.binding.databind.b c;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RankGameListRuleDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutRankGameListRuleBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RankGameListRuleDialog.e = new j[][1];
        RankGameListRuleDialog$a v0 = new RankGameListRuleDialog$a(0);
        RankGameListRuleDialog.d = v0;
    }

    public RankGameListRuleDialog() {
        super();
        new b().<init>(DialogLayoutRankGameListRuleBinding.class, this, 0, 4, 0);
        this.c = new b();
    }

    private final com.tongdaxing.erban.databinding.DialogLayoutRankGameListRuleBinding a4() {
        ViewDataBinding v0 = this.c.f(this, RankGameListRuleDialog.e[0]);
        return ((DialogLayoutRankGameListRuleBinding) v0);
    }

    protected int U3() {
        return R.layout.dialog_layout_rank_game_list_rule;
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

    public final com.kiyo.mobile.ui.home.dialog.d b4() {
        if (this.b != 0) {
            return this.b;
        }
        t.x("_uiModel");
        return 0;
    }

    public final void c4(com.kiyo.mobile.ui.home.dialog.d p0) {
        t.f(p0, "<set-?>");
        this.b = p0;
    }

    protected void initiate() {
        d v0 = this.b4();
        int v0 = v0.a();
        if (v0 != 5) {
            if (v0 != 6) {
                if (v0 != 8) {
                } else {
                }
                if (R.string.game_rank_poker_rule == 0) {
                    return;
                }
                DialogLayoutRankGameListRuleBinding v1 = this.a4();
                MovementMethod v2 = ScrollingMovementMethod.getInstance();
                v1.tvRuleContent.setMovementMethod(v2);
                String v0 = this.getString(R.string.game_rank_poker_rule);
                v1.tvRuleContent.setText(v0);
            }
        }
    }

    // === Inner / Anonymous Class: RankGameListRuleDialog$a ===
    // Source file: SourceFile
    public final class RankGameListRuleDialog$a {
        private RankGameListRuleDialog$a() {
            super();
        }

        public RankGameListRuleDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.dialog.RankGameListRuleDialog a() {
            RankGameListRuleDialog v0 = new RankGameListRuleDialog();
            return v0;
        }

    }
}
