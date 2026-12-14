package com.kiyo.mobile.room.avroom.dialog.apply;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;

public class LianMicroCloseDialog extends BaseCustomDialogFragment {
    private String b;

    public /* synthetic */ void Q5(View view) {
        dismiss();
    }

    public static LianMicroCloseDialog R5(String str) {
        LianMicroCloseDialog lianMicroCloseDialog = new LianMicroCloseDialog();
        Bundle bundle = new Bundle();
        bundle.putString("MESSAGE", str);
        lianMicroCloseDialog.setArguments(bundle);
        return lianMicroCloseDialog;
    }

    protected void E5(Bundle bundle) {
        if (bundle != null) {
            this.b = bundle.getString("MESSAGE");
        }
    }

    protected void G5(View view) {
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(R.id.tv_content);
        AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(R.id.tv_title);
        if (!TextUtils.isEmpty(this.b)) {
            appCompatTextViewFindViewById.setText(this.b);
        } else if (AvRoomDataManager.get().getCurrentRoomType() == 3) {
            appCompatTextViewFindViewById2.setText(R.string.audio_micro_apply_title);
            appCompatTextViewFindViewById.setText(R.string.audio_micro_apply_can_not);
        } else {
            appCompatTextViewFindViewById2.setText(R.string.connect_to_anchor);
            appCompatTextViewFindViewById.setText(R.string.anchor_reject_connect_line);
        }
        view.findViewById(R.id.blank_close).setOnClickListener(new View.OnClickListener() { // from class: r7.f
            public final void onClick(View view2) {
                this.a.Q5(view2);
            }
        });
    }

    protected int J5() {
        return R.layout.dialog_lian_micro_close;
    }

    protected int K5() {
        return 80;
    }

    protected boolean M5() {
        return true;
    }
}