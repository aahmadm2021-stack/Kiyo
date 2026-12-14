package com.kiyo.mobile.ui.home.dialog;

import android.text.method.ScrollingMovementMethod;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogLayoutRankGameListRuleBinding;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import ta.r;
import vh.l;

public final class RankGameListRuleDialog extends BaseCustomDialogFragment {
    public r b;
    private final b c = new b(DialogLayoutRankGameListRuleBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(RankGameListRuleDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutRankGameListRuleBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RankGameListRuleDialog a() {
            return new RankGameListRuleDialog();
        }

        private a() {
        }
    }

    private final DialogLayoutRankGameListRuleBinding P5() {
        return (DialogLayoutRankGameListRuleBinding) this.c.g(this, e[0]);
    }

    protected int J5() {
        return R.layout.dialog_layout_rank_game_list_rule;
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

    public final r Q5() {
        r rVar = this.b;
        if (rVar != null) {
            return rVar;
        }
        kotlin.jvm.internal.r.z("_uiModel");
        return null;
    }

    public final void R5(r rVar) {
        kotlin.jvm.internal.r.h(rVar, "<set-?>");
        this.b = rVar;
    }

    protected void initiate() {
        int i;
        int iA = Q5().a();
        if (iA == 5) {
            i = R.string.game_rank_poker_rule;
        } else if (iA != 6) {
            i = iA != 8 ? R.string.game_rank_record_rule : R.string.game_rank_roulette_rule;
        } else {
            i = R.string.game_rank_fruit_rule;
        }
        if (i == 0) {
            return;
        }
        AppCompatTextView appCompatTextView = P5().tvRuleContent;
        appCompatTextView.setMovementMethod(ScrollingMovementMethod.getInstance());
        appCompatTextView.setText(getString(i));
    }
}