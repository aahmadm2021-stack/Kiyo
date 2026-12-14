package com.kiyo.mobile.room.avroom.dialog.apply;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;

public class LianMicroApplyDialog extends BaseCustomDialogFragment {
    private LianMicroStatusInfo b;
    private a.InterfaceC٠٠٠٩a c;

    public /* synthetic */ void T5(View view) {
        a.InterfaceC٠٠٠٩a r1 = this.c;
        if (r1 != null) {
            r1.w3();
        }
    }

    public /* synthetic */ void U5(View view) {
        a.InterfaceC٠٠٠٩a r1 = this.c;
        if (r1 != null) {
            r1.b2();
        }
    }

    public /* synthetic */ void V5(View view) {
        a.InterfaceC٠٠٠٩a r1 = this.c;
        if (r1 != null) {
            r1.b2();
        }
    }

    public /* synthetic */ void W5(View view) {
        dismiss();
    }

    public static LianMicroApplyDialog X5(LianMicroStatusInfo lianMicroStatusInfo, a.InterfaceC٠٠٠٩a r5) {
        LianMicroApplyDialog lianMicroApplyDialog = new LianMicroApplyDialog();
        Bundle bundle = new Bundle();
        bundle.putString("avatar", lianMicroStatusInfo.getAvatar());
        bundle.putInt("connectNum", lianMicroStatusInfo.getConnectNum());
        bundle.putInt("status", lianMicroStatusInfo.getStatus());
        bundle.putString(DualStackEventExtension.KEY_MESSAGE, lianMicroStatusInfo.getMessage());
        bundle.putInt("type", lianMicroStatusInfo.getType());
        lianMicroApplyDialog.setArguments(bundle);
        lianMicroApplyDialog.Y5(r5);
        return lianMicroApplyDialog;
    }

    protected void E5(Bundle bundle) {
        super.E5(bundle);
        if (bundle != null) {
            LianMicroStatusInfo lianMicroStatusInfo = new LianMicroStatusInfo();
            this.b = lianMicroStatusInfo;
            lianMicroStatusInfo.setAvatar(bundle.getString("avatar"));
            this.b.setConnectNum(bundle.getInt("connectNum"));
            this.b.setStatus(bundle.getInt("status"));
            this.b.setMessage(bundle.getString(DualStackEventExtension.KEY_MESSAGE));
            this.b.setType(bundle.getInt("type"));
        }
    }

    protected void G5(View view) {
        DrawableTextView drawableTextViewFindViewById = view.findViewById(R.id.btn_room_lian_micro_audio);
        DrawableTextView drawableTextViewFindViewById2 = view.findViewById(R.id.btn_room_lian_micro_video);
        DrawableTextView drawableTextViewFindViewById3 = view.findViewById(R.id.btn_apply);
        TextView textViewFindViewById = view.findViewById(R.id.tv_title);
        TextView textViewFindViewById2 = view.findViewById(R.id.hint);
        int currentRoomType = AvRoomDataManager.get().getCurrentRoomType();
        if (currentRoomType == 3) {
            textViewFindViewById.setText(R.string.audio_micro_apply_title);
            textViewFindViewById2.setText(R.string.audio_micro_apply_hint);
            drawableTextViewFindViewById.setVisibility(8);
            drawableTextViewFindViewById2.setVisibility(8);
            drawableTextViewFindViewById3.setVisibility(0);
        } else if (currentRoomType == 6) {
            textViewFindViewById.setText(R.string.connect_to_anchor);
            textViewFindViewById2.setText(R.string.send_connect_apply);
            drawableTextViewFindViewById.setVisibility(0);
            drawableTextViewFindViewById2.setVisibility(0);
            drawableTextViewFindViewById3.setVisibility(8);
        } else if (currentRoomType == 8) {
            textViewFindViewById.setText(R.string.connect_to_anchor);
            textViewFindViewById2.setText(R.string.send_connect_apply);
            drawableTextViewFindViewById.setVisibility(8);
            drawableTextViewFindViewById2.setVisibility(0);
            drawableTextViewFindViewById3.setVisibility(8);
        }
        drawableTextViewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: r7.b
            public final void onClick(View view2) {
                this.a.T5(view2);
            }
        });
        drawableTextViewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: r7.c
            public final void onClick(View view2) {
                this.a.U5(view2);
            }
        });
        drawableTextViewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: r7.d
            public final void onClick(View view2) {
                this.a.V5(view2);
            }
        });
        view.findViewById(R.id.tv_room_lian_micro_online_num).setText(getString(R.string.current_apply_count, new Object[]{Integer.valueOf(this.b.getConnectNum())}));
        view.findViewById(R.id.blank_close).setOnClickListener(new View.OnClickListener() { // from class: r7.e
            public final void onClick(View view2) {
                this.a.W5(view2);
            }
        });
    }

    protected int J5() {
        return R.layout.dialog_lian_micro_apply;
    }

    protected int K5() {
        return 80;
    }

    protected boolean M5() {
        return true;
    }

    public void Y5(a.InterfaceC٠٠٠٩a r1) {
        this.c = r1;
    }

    public void onDestroyView() {
        this.c = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}