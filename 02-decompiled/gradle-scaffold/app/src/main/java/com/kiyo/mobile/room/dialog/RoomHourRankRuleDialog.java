package com.kiyo.mobile.room.dialog;

import com.kiyo.mobile.R;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

public final class RoomHourRankRuleDialog extends BaseCustomDialogFragment {
    private final com.tongdaxing.erban.libcommon.ext.v b = new com.tongdaxing.erban.libcommon.ext.v();
    static final /* synthetic */ kotlin.reflect.j[] d = {kotlin.jvm.internal.u.f(new MutablePropertyReference1Impl(RoomHourRankRuleDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/RoomHourRankRuleDialogDelegate;", 0))};
    public static final a c = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomHourRankRuleDialog a() {
            return new RoomHourRankRuleDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            n nVarS5 = RoomHourRankRuleDialog.this.S5();
            if (nVarS5 != null) {
                nVarS5.f4();
            }
            RoomHourRankRuleDialog.this.dismiss();
        }
    }

    public final n S5() {
        return (n) this.b.a(this, d[0]);
    }

    public static final void T5(RoomHourRankRuleDialog roomHourRankRuleDialog, View view) {
        roomHourRankRuleDialog.dismiss();
    }

    public static final RoomHourRankRuleDialog U5() {
        return c.a();
    }

    private final void V5(n nVar) {
        this.b.b(this, d[0], nVar);
    }

    protected void G5(View view) {
        AppCompatImageView appCompatImageViewFindViewById;
        View viewFindViewById;
        if (view != null && (viewFindViewById = view.findViewById(R.id.blank_close)) != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.m
                public final void onClick(View view2) {
                    RoomHourRankRuleDialog.T5(this.a, view2);
                }
            });
        }
        if (view == null || (appCompatImageViewFindViewById = view.findViewById(R.id.iv_close)) == null) {
            return;
        }
        appCompatImageViewFindViewById.setOnClickListener(new b());
    }

    protected int J5() {
        return R.layout.layout_dialog_room_hour_rank_rule;
    }

    protected int K5() {
        return 80;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void R5(n nVar) {
        V5(nVar);
    }
}