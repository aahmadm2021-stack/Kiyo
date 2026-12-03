package com.kiyo.mobile.room.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseDialogFragment;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import java.io.Serializable;

// Source file: SourceFile
public class LianMicroWaitDialog extends com.kiyo.mobile.base.fragment.BaseDialogFragment {
    private com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo b;
    private com.kiyo.mobile.room.dialog.c$a c;

    public LianMicroWaitDialog() {
        super();
    }

    public static void Q3(com.kiyo.mobile.room.dialog.LianMicroWaitDialog p0, android.view.View p1) {
        p0.R3(p1);
    }

    private void R3(android.view.View p0) {
        if (this.c != 0) {
            this.c.b();
        }
    }

    public static com.kiyo.mobile.room.dialog.LianMicroWaitDialog S3(com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo p0, com.kiyo.mobile.room.dialog.c$a p1) {
        LianMicroWaitDialog v0 = new LianMicroWaitDialog();
        Bundle v1 = new Bundle();
        v1.putSerializable("status_info", p0);
        v0.setArguments(v1);
        v0.T3(p1);
        return v0;
    }

    public void T3(com.kiyo.mobile.room.dialog.c$a p0) {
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
        View p0 = p0.inflate(R.layout.dialog_lian_micro_wait, ((ViewGroup) p2), 0);
        p1.setLayout(-1, -2);
        ColorDrawable p2 = new ColorDrawable(0);
        p1.setBackgroundDrawable(p2);
        p1.setWindowAnimations(R.style.WindowBottomAnimationStyle);
        p1.setGravity(80);
        this.setCancelable(1);
        return p0;
    }

    public void onDestroyView() {
        this.c = 0;
        this.onDestroyView();
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        View p1 = p0.findViewById(R.id.btn_room_lian_micro_cancel);
        d v0 = new d(this);
        p1.setOnClickListener(v0);
        IBaseCore p1 = CoreManager.getCore(IUserCore.class);
        UserInfo p1 = ((IUserCore) p1).getCacheLoginUserInfo();
        if (p1 != 0) {
            View v1 = p0.findViewById(R.id.iv_room_lian_micro_avatar);
            String v2 = p1.getAvatar();
            int p1 = p1.getGender();
            h.g(((ImageView) v1), v2, 1, 200, p1);
        }
        if (this.b != 0) {
            View p0 = p0.findViewById(R.id.tv_content);
            boolean v0 = this.b.isAudioMicroType();
            if (v0 != 0) {
            } else {
            }
            String v0 = this.getString(R.string.video);
            new Object[][1][0] = v0;
            String p1 = this.getString(R.string.apply_connecting_micro, new Object[][1]);
            ((AppCompatTextView) p0).setText(p1);
        }
    }

}