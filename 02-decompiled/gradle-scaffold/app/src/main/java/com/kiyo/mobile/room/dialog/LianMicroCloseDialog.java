package com.kiyo.mobile.room.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;

// Source file: SourceFile
public class LianMicroCloseDialog extends com.kiyo.mobile.base.fragment.BaseDialogFragment {
    private String b;

    public LianMicroCloseDialog() {
        super();
    }

    public static com.kiyo.mobile.room.dialog.LianMicroCloseDialog Q3(String p0) {
        LianMicroCloseDialog v0 = new LianMicroCloseDialog();
        Bundle v1 = new Bundle();
        v1.putString("MESSAGE", p0);
        v0.setArguments(v1);
        return v0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            String p0 = p0.getString("MESSAGE");
            this.b = p0;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p1 = this.getDialog();
        Window p1 = p1.getWindow();
        View p2 = p1.findViewById(16908290);
        View p0 = p0.inflate(R.layout.dialog_lian_micro_close, ((ViewGroup) p2), 0);
        p1.setLayout(-1, -2);
        ColorDrawable p2 = new ColorDrawable(0);
        p1.setBackgroundDrawable(p2);
        p1.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        p1.setGravity(80);
        this.setCancelable(1);
        return p0;
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        View p0 = p0.findViewById(R.id.tv_content);
        boolean p1 = TextUtils.isEmpty(this.b);
        if (p1 == 0) {
            ((AppCompatTextView) p0).setText(this.b);
        }
    }

}