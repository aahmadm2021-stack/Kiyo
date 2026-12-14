package com.kiyo.mobile.room.dialog.level;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.level.RoomLevelRankRuleDialog;
import com.tongdaxing.xchat_core.constant.Dimens;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class RoomLevelRankRuleDialog extends BaseCustomDialogFragment {
    public static final a c = new a(null);
    private TextView b;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelRankRuleDialog a() {
            return new RoomLevelRankRuleDialog();
        }

        private a() {
        }
    }

    public static final RoomLevelRankRuleDialog Q5() {
        return c.a();
    }

    public static final void R5(RoomLevelRankRuleDialog roomLevelRankRuleDialog, View view) {
        roomLevelRankRuleDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
    }

    protected void G5(View view) {
        r.h(view, "view");
        Dimens dimens = Dimens.INSTANCE;
        if (dimens.getDecorViewPaddingBottom() <= 0 && dimens.getNewInsetsBottom() > 0) {
            view.setPadding(0, 0, 0, dimens.getNewInsetsBottom());
        }
        this.b = view.findViewById(R.id.btn);
    }

    protected int J5() {
        return R.layout.dialog_layout_room_level_rank_rule;
    }

    protected void L5() {
        super.L5();
        View view = this.b;
        if (view == null) {
            r.z("btn");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: j9.j
            public final void onClick(View view2) {
                RoomLevelRankRuleDialog.R5(this.a, view2);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        if (window != null) {
            Dimens dimens = Dimens.INSTANCE;
            if (dimens.getDecorViewPaddingBottom() > 0) {
                window.setLayout(-1, -1);
            } else {
                window.setLayout(-1, dimens.getScreenHeight());
            }
        }
    }

    protected void initiate() {
    }
}