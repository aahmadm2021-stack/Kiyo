package com.kiyo.mobile.ui.me.wallet.dialog;

import com.kiyo.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.kiyo.mobile.ui.me.wallet.dialog.NewbieFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class NewbieFirstChargeSuccessDialog extends BaseCustomDialogFragment {
    public static final a f = new a(null);
    private TextView b;
    private TextView c;
    private TextView d;
    private View e;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final NewbieFirstChargeSuccessDialog a() {
            return new NewbieFirstChargeSuccessDialog();
        }

        private a() {
        }
    }

    public static final void T5(NewbieFirstChargeSuccessDialog newbieFirstChargeSuccessDialog, View view) {
        newbieFirstChargeSuccessDialog.dismiss();
    }

    public static final void U5(NewbieFirstChargeSuccessDialog newbieFirstChargeSuccessDialog, View view) {
        newbieFirstChargeSuccessDialog.dismiss();
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) newbieFirstChargeSuccessDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getFirstChargeUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_rechange_new_take_part");
    }

    public static final void V5(NewbieFirstChargeSuccessDialog newbieFirstChargeSuccessDialog, View view) {
        newbieFirstChargeSuccessDialog.dismiss();
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) newbieFirstChargeSuccessDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getFirstChargeUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_rechange_new_detail");
    }

    public static final void W5(NewbieFirstChargeSuccessDialog newbieFirstChargeSuccessDialog, View view) {
        newbieFirstChargeSuccessDialog.dismiss();
        DressUpMallActivity.a aVar = DressUpMallActivity.j;
        Context context = ((BaseCustomDialogFragment) newbieFirstChargeSuccessDialog).a;
        r.g(context, "mContext");
        aVar.a(context);
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.e = view;
        this.b = view.findViewById(R.id.btn_next);
        this.c = view.findViewById(R.id.btn_backpack);
        this.d = view.findViewById(R.id.tv_detail);
    }

    protected int J5() {
        return R.layout.dialog_layout_newbie_first_charge_success;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        View view = this.e;
        View view2 = null;
        if (view == null) {
            r.z("bg");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: ub.n
            public final void onClick(View view3) {
                NewbieFirstChargeSuccessDialog.T5(this.a, view3);
            }
        });
        View view3 = this.b;
        if (view3 == null) {
            r.z("btnNext");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: ub.o
            public final void onClick(View view4) {
                NewbieFirstChargeSuccessDialog.U5(this.a, view4);
            }
        });
        View view4 = this.d;
        if (view4 == null) {
            r.z("btnDetail");
            view4 = null;
        }
        view4.setOnClickListener(new View.OnClickListener() { // from class: ub.p
            public final void onClick(View view5) {
                NewbieFirstChargeSuccessDialog.V5(this.a, view5);
            }
        });
        View view5 = this.c;
        if (view5 == null) {
            r.z("btnBackpack");
        } else {
            view2 = view5;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: ub.q
            public final void onClick(View view6) {
                NewbieFirstChargeSuccessDialog.W5(this.a, view6);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }
}