package com.kiyo.mobile.ui.me.wallet.dialog;

import com.kiyo.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.ui.me.shopping.activity.DressUpMallActivity;
import com.kiyo.mobile.ui.me.wallet.dialog.MonthFirstChargeSuccessDialog;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

public final class MonthFirstChargeSuccessDialog extends BaseCustomDialogFragment {
    public static final a e = new a(null);
    private TextView b;
    private TextView c;
    private View d;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MonthFirstChargeSuccessDialog a() {
            return new MonthFirstChargeSuccessDialog();
        }

        private a() {
        }
    }

    public static final void S5(MonthFirstChargeSuccessDialog monthFirstChargeSuccessDialog, View view) {
        monthFirstChargeSuccessDialog.dismiss();
    }

    public static final void T5(MonthFirstChargeSuccessDialog monthFirstChargeSuccessDialog, View view) {
        monthFirstChargeSuccessDialog.dismiss();
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = ((BaseCustomDialogFragment) monthFirstChargeSuccessDialog).a;
        r.g(context, "mContext");
        aVar.b(context, BaseUrl.getFirstChargeUrl());
        FirebaseStatisticManager.onFirebaseEvent("click_rechange_month_detail");
    }

    public static final void U5(MonthFirstChargeSuccessDialog monthFirstChargeSuccessDialog, View view) {
        monthFirstChargeSuccessDialog.dismiss();
        DressUpMallActivity.a aVar = DressUpMallActivity.j;
        Context context = ((BaseCustomDialogFragment) monthFirstChargeSuccessDialog).a;
        r.g(context, "mContext");
        aVar.a(context);
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.d = view;
        this.b = view.findViewById(R.id.btn_backpack);
        this.c = view.findViewById(R.id.tv_detail);
    }

    protected int J5() {
        return R.layout.dialog_layout_month_first_charge_success;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        View view = this.d;
        View view2 = null;
        if (view == null) {
            r.z("bg");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: ub.e
            public final void onClick(View view3) {
                MonthFirstChargeSuccessDialog.S5(this.a, view3);
            }
        });
        View view3 = this.c;
        if (view3 == null) {
            r.z("btnDetail");
            view3 = null;
        }
        view3.setOnClickListener(new View.OnClickListener() { // from class: ub.f
            public final void onClick(View view4) {
                MonthFirstChargeSuccessDialog.T5(this.a, view4);
            }
        });
        View view4 = this.b;
        if (view4 == null) {
            r.z("btnBackpack");
        } else {
            view2 = view4;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: ub.g
            public final void onClick(View view5) {
                MonthFirstChargeSuccessDialog.U5(this.a, view5);
            }
        });
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }
}