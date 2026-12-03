package com.kiyo.mobile.room.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import java.io.Serializable;

// Source file: SourceFile
public class LianMicroApplyDialog extends com.kiyo.mobile.base.fragment.BaseDialogFragment {
    private com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo b;
    private com.kiyo.mobile.room.dialog.c$a c;

    public LianMicroApplyDialog() {
        super();
    }

    public static void Q3(com.kiyo.mobile.room.dialog.LianMicroApplyDialog p0, android.view.View p1) {
        p0.T3(p1);
    }

    public static void R3(com.kiyo.mobile.room.dialog.LianMicroApplyDialog p0, android.view.View p1) {
        p0.U3(p1);
    }

    private void S3(android.view.View p0) {
        View v0 = p0.findViewById(R.id.btn_room_lian_micro_video);
        a v1 = new a(this);
        v0.setOnClickListener(v1);
        View v0 = p0.findViewById(R.id.btn_room_lian_micro_audio);
        b v1 = new b(this);
        v0.setOnClickListener(v1);
        View p0 = p0.findViewById(R.id.tv_room_lian_micro_online_num);
        int v1 = this.b.getConnectNum();
        Integer v1 = Integer.valueOf(v1);
        new Object[][1][0] = v1;
        String v0 = this.getString(R.string.current_apply_count, new Object[][1]);
        ((TextView) p0).setText(v0);
    }

    private void T3(android.view.View p0) {
        if (this.c != 0) {
            this.c.a();
        }
    }

    private void U3(android.view.View p0) {
        if (this.c != 0) {
            this.c.c();
        }
    }

    public static com.kiyo.mobile.room.dialog.LianMicroApplyDialog V3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0, com.kiyo.mobile.room.dialog.c$a p1) {
        LianMicroApplyDialog v0 = new LianMicroApplyDialog();
        Bundle v1 = new Bundle();
        v1.putSerializable("status_info", p0);
        v0.setArguments(v1);
        v0.W3(p1);
        return v0;
    }

    public void W3(com.kiyo.mobile.room.dialog.c$a p0) {
        this.c = p0;
    }

    public void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        Bundle p0 = this.getArguments();
        if (p0 != 0) {
            Serializable p0 = p0.getSerializable("status_info");
            this.b = ((LianMicroStatusInfo) p0);
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        Dialog p1 = this.getDialog();
        Window p1 = p1.getWindow();
        View p2 = p1.findViewById(16908290);
        View p0 = p0.inflate(R.layout.dialog_lian_micro_apply, ((ViewGroup) p2), 0);
        p1.setLayout(-1, -2);
        ColorDrawable p2 = new ColorDrawable(0);
        p1.setBackgroundDrawable(p2);
        p1.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        p1.setGravity(80);
        this.setCancelable(1);
        this.S3(p0);
        return p0;
    }

    public void onDestroyView() {
        this.c = 0;
        this.onDestroyView();
    }

}