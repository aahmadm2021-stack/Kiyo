package com.kiyo.mobile.room.avroom.dialog.apply;

import android.os.Bundle;
import android.view.View;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.netease.nimlib.report.extension.DualStackEventExtension;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.xchat_core.bean.room.LianMicroStatusInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import of.h;

public class LianMicroWaitDialog extends BaseCustomDialogFragment {
    private LianMicroStatusInfo b;
    private a.InterfaceC٠٠٠٩a c;

    public /* synthetic */ void R5(View view) {
        a.InterfaceC٠٠٠٩a r1 = this.c;
        if (r1 != null) {
            r1.H1();
        }
    }

    public /* synthetic */ void S5(View view) {
        dismiss();
    }

    public static LianMicroWaitDialog T5(LianMicroStatusInfo lianMicroStatusInfo, a.InterfaceC٠٠٠٩a r5) {
        LianMicroWaitDialog lianMicroWaitDialog = new LianMicroWaitDialog();
        Bundle bundle = new Bundle();
        bundle.putString("avatar", lianMicroStatusInfo.getAvatar());
        bundle.putInt("connectNum", lianMicroStatusInfo.getConnectNum());
        bundle.putInt("status", lianMicroStatusInfo.getStatus());
        bundle.putString(DualStackEventExtension.KEY_MESSAGE, lianMicroStatusInfo.getMessage());
        bundle.putInt("type", lianMicroStatusInfo.getType());
        lianMicroWaitDialog.setArguments(bundle);
        lianMicroWaitDialog.U5(r5);
        return lianMicroWaitDialog;
    }

    protected void E5(Bundle bundle) {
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
        view.findViewById(R.id.btn_room_lian_micro_cancel).setOnClickListener(new View.OnClickListener() { // from class: r7.g
            public final void onClick(View view2) {
                this.a.R5(view2);
            }
        });
        if (AvRoomDataManager.get().getCurrentRoomType() == 3) {
            view.findViewById(R.id.tv_content).setText(R.string.audio_micro_apply_wait);
        } else if (this.b != null) {
            view.findViewById(R.id.tv_content).setText(getString(R.string.apply_connecting_micro, new Object[]{getString(this.b.isAudioMicroType() ? R.string.msg_type_audio : R.string.video)}));
        }
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            h.i(view.findViewById(R.id.iv_room_lian_micro_avatar), cacheLoginUserInfo.getAvatar(), true, 200, cacheLoginUserInfo.getGender());
            NickNameView nickNameViewFindViewById = view.findViewById(R.id.tv_nick);
            if (cacheLoginUserInfo.getVip() != null) {
                nickNameViewFindViewById.setVipGrade(Integer.valueOf(cacheLoginUserInfo.getVip().getVipGrade()));
            }
            nickNameViewFindViewById.setText(cacheLoginUserInfo.getNick());
        }
        view.findViewById(R.id.blank_close).setOnClickListener(new View.OnClickListener() { // from class: r7.h
            public final void onClick(View view2) {
                this.a.S5(view2);
            }
        });
    }

    protected int J5() {
        return R.layout.dialog_lian_micro_wait;
    }

    protected int K5() {
        return 80;
    }

    protected boolean M5() {
        return true;
    }

    public void U5(a.InterfaceC٠٠٠٩a r1) {
        this.c = r1;
    }

    public void onDestroyView() {
        this.c = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}