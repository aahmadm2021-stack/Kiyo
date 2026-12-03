package com.kiyo.mobile.ui.me.user.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.kiyo.mobile.R;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/chad/library/adapter/base/BaseQuickAdapter<Lcom/tongdaxing/xchat_core/bean/user/DressUpInfo;Lcom/chad/library/adapter/base/BaseViewHolder;>;
public final class DressUpWallAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final com.kiyo.mobile.ui.me.user.adapter.DressUpWallAdapter$a b;
    private final int a;

    static {
        DressUpWallAdapter$a v0 = new DressUpWallAdapter$a(0);
        DressUpWallAdapter.b = v0;
    }

    public DressUpWallAdapter(int p0) {
        super(R.layout.item_user_info_dressup_wall_content);
        this.a = p0;
    }

    public void convert(com.chad.library.adapter.base.BaseViewHolder p0, Object p1) {
        this.g(p0, ((DressUpInfo) p1));
    }

    protected void g(com.chad.library.adapter.base.BaseViewHolder p0, com.tongdaxing.xchat_core.bean.user.DressUpInfo p1) {
        t.f(p0, "helper");
        if (p1 == 0) {
            return;
        }
        View v0 = p0.getView(R.id.iv_dressup);
        String v1 = p1.getPicUrl();
        f.a(((RecycledImageView) v0), v1, 1);
        if (this.a == 0) {
            String p1 = p1.getHeadwearName();
        } else {
            String p1 = p1.getCarName();
        }
        p0.setText(R.id.tv_dressup, p1);
    }

    // === Inner / Anonymous Class: DressUpWallAdapter$a ===
    // Source file: SourceFile
    public final class DressUpWallAdapter$a {
        private DressUpWallAdapter$a() {
            super();
        }

        public DressUpWallAdapter$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
