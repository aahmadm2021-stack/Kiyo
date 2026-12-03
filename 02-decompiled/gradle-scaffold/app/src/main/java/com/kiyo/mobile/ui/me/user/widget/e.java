package com.kiyo.mobile.ui.me.user.widget;

import aa.d;
import android.view.View;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.UserPhoto;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.zhpan.bannerview.a;
import h9.h;

// Source file: SourceFile
public final class e extends com.zhpan.bannerview.a {
    public e() {
        super();
    }

    public void f(aa.d p0, Object p1, int p2, int p3) {
        this.o(p0, ((UserPhoto) p1), p2, p3);
    }

    public int getLayoutId(int p0) {
        return R.layout.banner_user_page_item;
    }

    protected void o(aa.d p0, com.tongdaxing.xchat_core.bean.user.UserPhoto p1, int p2, int p3) {
        if (p0 != 0) {
            View p0 = p0.b(R.id.iv_page_view);
        } else {
        }
        if (p1 != 0) {
            String p2 = p1.getPhotoUrl();
        }
        int p0 = Dimens.INSTANCE.getScreenWidth();
        h.M(0, p2, (p0 / 2), 0, 4, 0);
    }

}