package com.kiyo.mobile.room.avroom.dialog.paid;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.paid.SendFeeRoomGiftDialog;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.c;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;

public final class SendFeeRoomGiftDialog extends BaseStatusMvpDialogFragment<c, VideoRoomDetailPresenter> implements c {
    private AppCompatImageView f;
    private RecycledImageView g;
    private AppCompatTextView h;
    private DrawableTextView i;
    private int k;
    private int m;
    static final /* synthetic */ j[] o = {u.f(new MutablePropertyReference1Impl(SendFeeRoomGiftDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/paid/SendFeeRoomGiftDialogDelegate;", 0))};
    public static final a n = new a(null);
    private final v j = new v();
    private String l = "";

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final SendFeeRoomGiftDialog a(int i, String str, int i2) {
            r.h(str, "giftUrl");
            SendFeeRoomGiftDialog sendFeeRoomGiftDialog = new SendFeeRoomGiftDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("GIFT_ID", i);
            bundle.putString("GIFT_URL", str);
            bundle.putInt("GIFT_PRICE", i2);
            sendFeeRoomGiftDialog.setArguments(bundle);
            return sendFeeRoomGiftDialog;
        }

        private a() {
        }
    }

    private final b8.k Q5() {
        return (b8.k) this.j.a(this, o[0]);
    }

    public static final void R5(SendFeeRoomGiftDialog sendFeeRoomGiftDialog, View view) {
        b8.k kVarQ5 = sendFeeRoomGiftDialog.Q5();
        if (kVarQ5 != null) {
            kVarQ5.v0();
        }
        sendFeeRoomGiftDialog.dismiss();
    }

    public static final void S5(SendFeeRoomGiftDialog sendFeeRoomGiftDialog, View view) {
        b8.k kVarQ5 = sendFeeRoomGiftDialog.Q5();
        if (kVarQ5 != null) {
            kVarQ5.a0(sendFeeRoomGiftDialog.k);
        }
        sendFeeRoomGiftDialog.dismiss();
    }

    private final void T5(b8.k kVar) {
        this.j.b(this, o[0], kVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected void D5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.k = bundle.getInt("GIFT_ID", 0);
        String string = bundle.getString("GIFT_URL", "");
        r.g(string, "getString(...)");
        this.l = string;
        this.m = bundle.getInt("GIFT_PRICE", 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected void E5(View view, Bundle bundle) {
        r.h(view, "view");
        this.f = view.findViewById(R.id.iv_close);
        this.g = view.findViewById(R.id.iv_gift);
        this.h = view.findViewById(R.id.tv_gift_gold);
        this.i = view.findViewById(R.id.dt_confirm);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected void G5() {
        h.o(this.g, this.l);
        AppCompatTextView appCompatTextView = this.h;
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.d.getResources().getString(R.string.fee_room_coins, new Object[]{String.valueOf(this.m)}));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected int H5() {
        return R.layout.dialog_layout_send_fee_room_gift;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected void J5() {
        AppCompatImageView appCompatImageView = this.f;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: b8.i
                public final void onClick(View view) {
                    SendFeeRoomGiftDialog.R5(this.a, view);
                }
            });
        }
        DrawableTextView drawableTextView = this.i;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: b8.j
                public final void onClick(View view) {
                    SendFeeRoomGiftDialog.S5(this.a, view);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseStatusMvpDialogFragment
    protected void M5(Window window) {
        WindowManager.LayoutParams attributes;
        super.M5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void P5(b8.k kVar) {
        T5(kVar);
    }
}