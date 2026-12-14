package com.kiyo.mobile.ui.me.shopping.dialog;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;

public class UseRulesDialog extends BaseCustomDialogFragment {
    public /* synthetic */ void Q5(View view) {
        dismiss();
    }

    public static UseRulesDialog R5() {
        return new UseRulesDialog();
    }

    protected int J5() {
        return R.layout.dialog_shop_use_rules;
    }

    protected int K5() {
        return 17;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        window.setLayout(-1, -2);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(R.id.dialog_true_tv).setOnClickListener(new View.OnClickListener() { // from class: lb.n
            public final void onClick(View view2) {
                this.a.Q5(view2);
            }
        });
    }
}