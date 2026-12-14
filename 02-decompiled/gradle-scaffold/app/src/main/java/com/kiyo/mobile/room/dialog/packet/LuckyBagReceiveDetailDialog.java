package com.kiyo.mobile.room.dialog.packet;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import of.h;

public final class LuckyBagReceiveDetailDialog extends BaseCustomDialogFragment {
    public static final a k = new a(null);
    private AppCompatImageView b;
    private NickNameView c;
    private AppCompatTextView d;
    private AppCompatImageView e;
    private AppCompatTextView f;
    private AppCompatTextView g;
    private AppCompatImageView h;
    private LuckyBagInfo i;
    private int j;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LuckyBagReceiveDetailDialog a(LuckyBagInfo luckyBagInfo, int i) {
            r.h(luckyBagInfo, "luckyBagInfo");
            LuckyBagReceiveDetailDialog luckyBagReceiveDetailDialog = new LuckyBagReceiveDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("LUCKY_BAG_INFO", luckyBagInfo);
            bundle.putInt("LUCKY_BAG_RECEIVE_GOLD", i);
            luckyBagReceiveDetailDialog.setArguments(bundle);
            return luckyBagReceiveDetailDialog;
        }

        private a() {
        }
    }

    public static final LuckyBagReceiveDetailDialog R5(LuckyBagInfo luckyBagInfo, int i) {
        return k.a(luckyBagInfo, i);
    }

    public static final void S5(LuckyBagReceiveDetailDialog luckyBagReceiveDetailDialog, View view) {
        LuckyBagInfo luckyBagInfo = luckyBagReceiveDetailDialog.i;
        if (luckyBagInfo != null) {
            RoomLuckyBagRecordActivity.a aVar = RoomLuckyBagRecordActivity.j;
            Context context = ((BaseCustomDialogFragment) luckyBagReceiveDetailDialog).a;
            r.g(context, "mContext");
            aVar.a(context, String.valueOf(luckyBagInfo.getLuckyBagsId()), luckyBagInfo.getBagType());
        }
        luckyBagReceiveDetailDialog.dismiss();
    }

    public static final void T5(LuckyBagReceiveDetailDialog luckyBagReceiveDetailDialog, View view) {
        luckyBagReceiveDetailDialog.dismiss();
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.i = bundle.getParcelable("LUCKY_BAG_INFO");
            this.j = bundle.getInt("LUCKY_BAG_RECEIVE_GOLD", 0);
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        if (this.i == null) {
            dismiss();
            return;
        }
        this.b = view.findViewById(R.id.iv_avatar);
        this.c = view.findViewById(R.id.tv_nick);
        this.d = view.findViewById(R.id.tv_gold);
        this.e = view.findViewById(R.id.iv_gold);
        this.f = view.findViewById(R.id.tv_tips);
        this.g = view.findViewById(R.id.tv_receive_detail);
        this.h = view.findViewById(R.id.iv_close);
    }

    protected int J5() {
        return R.layout.dialog_lucky_bag_receive_detail;
    }

    protected void L5() {
        AppCompatTextView appCompatTextView = this.g;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: k9.a
                public final void onClick(View view) {
                    LuckyBagReceiveDetailDialog.S5(this.a, view);
                }
            });
        }
        AppCompatImageView appCompatImageView = this.h;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: k9.b
                public final void onClick(View view) {
                    LuckyBagReceiveDetailDialog.T5(this.a, view);
                }
            });
        }
    }

    protected void initiate() {
        LuckyBagInfo luckyBagInfo = this.i;
        if (luckyBagInfo != null) {
            AppCompatTextView appCompatTextView = this.d;
            if (appCompatTextView != null) {
                appCompatTextView.setText(String.valueOf(this.j));
            }
            h.j(this.b, luckyBagInfo.getAvatar(), true, 0, 0, 12, (Object) null);
            NickNameView nickNameView = this.c;
            if (nickNameView != null) {
                nickNameView.setText(luckyBagInfo.getNick());
                nickNameView.setVipGrade(Integer.valueOf(luckyBagInfo.getVipGrade()));
            }
            AppCompatImageView appCompatImageView = this.e;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(this.j > 0 ? 0 : 4);
            }
            AppCompatTextView appCompatTextView2 = this.d;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(this.j > 0 ? 0 : 4);
            }
            AppCompatTextView appCompatTextView3 = this.f;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(getString(this.j > 0 ? R.string.grab_lucky_bag_tips_success : R.string.grab_lucky_bag_tips_fail));
            }
        }
    }
}