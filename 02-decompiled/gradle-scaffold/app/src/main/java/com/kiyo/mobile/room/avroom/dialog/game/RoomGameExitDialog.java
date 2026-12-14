package com.kiyo.mobile.room.avroom.dialog.game;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;

public final class RoomGameExitDialog extends BaseCustomDialogFragment {
    public static final a e = new a(null);
    private TextView b;
    private TextView c;
    private com.kiyo.mobile.room.avroom.dialog.game.a d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomGameExitDialog a() {
            return new RoomGameExitDialog();
        }

        private a() {
        }
    }

    public static final RoomGameExitDialog S5() {
        return e.a();
    }

    public static final void T5(RoomGameExitDialog roomGameExitDialog, View view) {
        roomGameExitDialog.dismiss();
        com.kiyo.mobile.room.avroom.dialog.game.a aVar = roomGameExitDialog.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static final void U5(RoomGameExitDialog roomGameExitDialog, View view) {
        roomGameExitDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
    }

    protected void G5(View view) {
        this.b = view != null ? (TextView) view.findViewById(R.id.btn_confirm) : null;
        this.c = view != null ? (TextView) view.findViewById(R.id.btn_cancel) : null;
    }

    protected int J5() {
        return R.layout.dialog_layout_room_game_exit;
    }

    protected void L5() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.dialog.game.b
                public final void onClick(View view) {
                    RoomGameExitDialog.T5(this.a, view);
                }
            });
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.dialog.game.c
                public final void onClick(View view) {
                    RoomGameExitDialog.U5(this.a, view);
                }
            });
        }
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void R5(com.kiyo.mobile.room.avroom.dialog.game.a aVar) {
        this.d = aVar;
    }
}