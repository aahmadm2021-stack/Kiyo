package com.kiyo.mobile.ui.home.adpater;

import aa.d;
import android.view.View;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo;
import com.zhpan.bannerview.a;
import h9.h;

// Source file: SourceFile
public final class l extends com.zhpan.bannerview.a {
    public l() {
        super();
    }

    public void f(aa.d p0, Object p1, int p2, int p3) {
        this.o(p0, ((ActionDialogInfo) p1), p2, p3);
    }

    public int getLayoutId(int p0) {
        return R.layout.room_banner_page_item;
    }

    protected void o(aa.d p0, com.tongdaxing.xchat_core.bean.redpacket.ActionDialogInfo p1, int p2, int p3) {
        if (p0 != 0) {
            View p0 = p0.b(R.id.iv_banner_view);
        } else {
        }
        if (p1 != 0) {
            String p2 = p1.getAlertWinPic();
        }
        h.H(0, p2, R.dimen.dp_5, 100, 100);
    }

}