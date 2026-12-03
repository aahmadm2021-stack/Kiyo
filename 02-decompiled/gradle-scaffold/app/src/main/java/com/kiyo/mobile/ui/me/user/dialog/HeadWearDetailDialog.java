package com.kiyo.mobile.ui.me.user.dialog;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogHeadwearDetailBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class HeadWearDetailDialog extends com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment {
    public static final com.kiyo.mobile.ui.me.user.dialog.HeadWearDetailDialog$a d;
    static final kotlin.reflect.j[] e;
    private final com.tongdaxing.xchat_core.bean.user.DressUpInfo b;
    private final com.hi.dhl.binding.databind.b c;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(HeadWearDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogHeadwearDetailBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        HeadWearDetailDialog.e = new j[][1];
        HeadWearDetailDialog$a v0 = new HeadWearDetailDialog$a(0);
        HeadWearDetailDialog.d = v0;
    }

    public HeadWearDetailDialog(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
        t.f(p0, "dressUpInfo");
        super();
        this.b = p0;
        new b().<init>(DialogHeadwearDetailBinding.class, this, 0, 4, 0);
        this.c = new b();
    }

    private final com.tongdaxing.erban.databinding.DialogHeadwearDetailBinding T3() {
        ViewDataBinding v0 = this.c.f(this, HeadWearDetailDialog.e[0]);
        return ((DialogHeadwearDetailBinding) v0);
    }

    protected int Q3() {
        return R.layout.dialog_headwear_detail;
    }

    public void onDestroyView() {
        this.onDestroyView();
        DialogHeadwearDetailBinding v0 = this.T3();
        v0.ivHeadwear.setImageDrawable(0);
        DialogHeadwearDetailBinding v0 = this.T3();
        v0.svgaWear.k();
        v0.svgaWear.B();
        v0.svgaWear.clearAnimation();
        v0.svgaWear.setVideoItem(0);
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        this.onViewCreated(p0, p1);
        String p0 = this.b.getVggUrl();
        boolean p0 = StringUtils.isNotEmpty(p0);
        if (p0 != 0) {
            DialogHeadwearDetailBinding p0 = this.T3();
            String p1 = this.b.getPicUrl();
            f.a(p0.ivHeadwear, p1, 0);
            DialogHeadwearDetailBinding p0 = this.T3();
            List v1 = this.b.getHeadwearCustomize();
            String p0 = this.b.getVggUrl();
            String v2 = DESUtils.DESAndBase64DecryptByCar(p0);
            SVGAExtKt.loadValueWithDynamic$default(p0.svgaWear, v1, v2, 1, 0, 8, 0);
        } else {
            DialogHeadwearDetailBinding p0 = this.T3();
            String p1 = this.b.getPicUrl();
            f.a(p0.ivHeadwear, p1, 1);
            DialogHeadwearDetailBinding p0 = this.T3();
            List v1 = this.b.getHeadwearCustomize();
            String p0 = this.b.getVggUrl();
            String v2 = DESUtils.DESAndBase64DecryptByCar(p0);
            SVGAExtKt.loadValueWithDynamic$default(p0.svgaWear, v1, v2, 0, 0, 8, 0);
        }
        DialogHeadwearDetailBinding p0 = this.T3();
        String p1 = this.b.getHeadwearName();
        p0.tvName.setText(p1);
    }

    // === Inner / Anonymous Class: HeadWearDetailDialog$a ===
    // Source file: SourceFile
    public final class HeadWearDetailDialog$a {
        private HeadWearDetailDialog$a() {
            super();
        }

        public HeadWearDetailDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.me.user.dialog.HeadWearDetailDialog a(com.tongdaxing.xchat_core.bean.user.DressUpInfo p0) {
            t.f(p0, "dressUpInfo");
            HeadWearDetailDialog v0 = new HeadWearDetailDialog(p0);
            return v0;
        }

    }
}
