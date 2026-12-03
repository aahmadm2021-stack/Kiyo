package com.kiyo.mobile.ui.me.shopping.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import m7.a;

// Source file: SourceFile
public class UseRulesDialog extends com.kiyo.mobile.base.fragment.BaseDialogFragment {
    public UseRulesDialog() {
        super();
    }

    public static void Q3(com.kiyo.mobile.ui.me.shopping.dialog.UseRulesDialog p0, android.view.View p1) {
        p0.R3(p1);
    }

    private void R3(android.view.View p0) {
        this.dismiss();
    }

    public static com.kiyo.mobile.ui.me.shopping.dialog.UseRulesDialog S3() {
        UseRulesDialog v0 = new UseRulesDialog();
        return v0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p2 = this.getDialog();
        Window p2 = p2.getWindow();
        if (p2 != 0) {
            ColorDrawable v1 = new ColorDrawable(0);
            p2.setBackgroundDrawable(v1);
            p2.setLayout(-1, -1);
            p2.setGravity(17);
        }
        this.setCancelable(1);
        View p0 = p0.inflate(R.layout.dialog_shop_use_rules, p1, 0);
        return p0;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        View p0 = p0.findViewById(R.id.dialog_true_tv);
        a p1 = new a(this);
        p0.setOnClickListener(p1);
    }

}