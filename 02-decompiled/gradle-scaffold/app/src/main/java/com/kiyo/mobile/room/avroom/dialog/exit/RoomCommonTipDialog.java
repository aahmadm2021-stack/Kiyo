package com.kiyo.mobile.room.avroom.dialog.exit;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.exit.RoomCommonTipDialog;
import com.netease.nim.uikit.R;
import kotlin.jvm.internal.k;

public final class RoomCommonTipDialog extends BaseCustomDialogFragment {
    public static final a f = new a(null);
    private DrawableTextView b;
    private TextView c;
    private int d;
    private v7.a e;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public static /* synthetic */ RoomCommonTipDialog b(a aVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return aVar.a(i);
        }

        public final RoomCommonTipDialog a(int i) {
            RoomCommonTipDialog roomCommonTipDialog = new RoomCommonTipDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            roomCommonTipDialog.setArguments(bundle);
            return roomCommonTipDialog;
        }

        private a() {
        }
    }

    public static final RoomCommonTipDialog R5(int i) {
        return f.a(i);
    }

    public static final void S5(RoomCommonTipDialog roomCommonTipDialog, View view) {
        roomCommonTipDialog.dismiss();
        v7.a aVar = roomCommonTipDialog.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.d = bundle.getInt("type", 0);
        }
    }

    protected void G5(View view) {
        String string;
        this.b = view != null ? (DrawableTextView) view.findViewById(R.id.dt_confirm) : null;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.tv_hint) : null;
        this.c = textView;
        if (textView != null) {
            int i = this.d;
            if (i != 0) {
                string = i != 1 ? "" : getString(R.string.agora_join_channel_fail_hint);
            } else {
                string = getString(R.string.switch_to_background_stop_live);
            }
            textView.setText(string);
        }
    }

    protected int J5() {
        return R.layout.dialog_layout_room_master_background;
    }

    protected void L5() {
        DrawableTextView drawableTextView = this.b;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: v7.b
                public final void onClick(View view) {
                    RoomCommonTipDialog.S5(this.a, view);
                }
            });
        }
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void Q5(v7.a aVar) {
        this.e = aVar;
    }
}