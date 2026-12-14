package com.kiyo.mobile.ui.me.user.dialog;

import com.kiyo.mobile.R;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogHeadwearDetailBinding;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.svg.SVGAParserManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import vh.l;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: HeadWearDetailDialog, headWearDetailDialog, headwearCustomize, headwearCustomize2
 */

public final class HeadWearDetailDialog extends BaseTransparentDialogFragment {
    private DressUpInfo b;
    private final b c = new b(DialogHeadwearDetailBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] e = {u.i(new PropertyReference1Impl(HeadWearDetailDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogHeadwearDetailBinding;", 0))};
    public static final a d = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final HeadWearDetailDialog a(DressUpInfo dressUpInfo) {
            r.h(dressUpInfo, "dressUpInfo");
            HeadWearDetailDialog headWearDetailDialog = new HeadWearDetailDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("HEAD_WEAR_DETAIL_INFO", dressUpInfo);
            headWearDetailDialog.setArguments(bundle);
            return headWearDetailDialog;
        }

        private a() {
        }
    }

    private final DialogHeadwearDetailBinding L5() {
        return (DialogHeadwearDetailBinding) this.c.g(this, e[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseTransparentDialogFragment
    protected int I5() {
        return R.layout.dialog_headwear_detail;
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            DressUpInfo parcelable = arguments.getParcelable("HEAD_WEAR_DETAIL_INFO");
            if (parcelable == null) {
                parcelable = new DressUpInfo();
            }
            this.b = parcelable;
        }
    }

    public void onDestroyView() {
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
        L5().ivHeadwear.setImageDrawable((Drawable) null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        DressUpInfo dressUpInfo = this.b;
        DressUpInfo dressUpInfo2 = null;
        if (dressUpInfo == null) {
            r.z("dressUpInfo");
            dressUpInfo = null;
        }
        if (StringUtils.isNotEmpty(dressUpInfo.getVggUrl())) {
            RecycledImageView recycledImageView = L5().ivHeadwear;
            DressUpInfo dressUpInfo3 = this.b;
            if (dressUpInfo3 == null) {
                r.z("dressUpInfo");
                dressUpInfo3 = null;
            }
            f.b(recycledImageView, dressUpInfo3.getPicUrl(), false, 0, 0, 12, (Object) null);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_200);
            SVGAImageView sVGAImageView = L5().svgaWear;
            DressUpInfo dressUpInfo4 = this.b;
            if (dressUpInfo4 == null) {
                r.z("dressUpInfo");
                dressUpInfo4 = null;
            }
            List headwearCustomize = dressUpInfo4.getHeadwearCustomize();
            DressUpInfo dressUpInfo5 = this.b;
            if (dressUpInfo5 == null) {
                r.z("dressUpInfo");
                dressUpInfo5 = null;
            }
            SVGAExtKt.loadValueWithDynamic$default(sVGAImageView, headwearCustomize, DESUtils.DESAndBase64DecryptByCar(dressUpInfo5.getVggUrl()), true, (SVGAParserManager.SVGAParserManagerCallback) null, dimensionPixelOffset, dimensionPixelOffset, 0, 72, (Object) null);
        } else {
            RecycledImageView recycledImageView2 = L5().ivHeadwear;
            DressUpInfo dressUpInfo6 = this.b;
            if (dressUpInfo6 == null) {
                r.z("dressUpInfo");
                dressUpInfo6 = null;
            }
            f.b(recycledImageView2, dressUpInfo6.getPicUrl(), true, 0, 0, 12, (Object) null);
            SVGAImageView sVGAImageView2 = L5().svgaWear;
            DressUpInfo dressUpInfo7 = this.b;
            if (dressUpInfo7 == null) {
                r.z("dressUpInfo");
                dressUpInfo7 = null;
            }
            List headwearCustomize2 = dressUpInfo7.getHeadwearCustomize();
            DressUpInfo dressUpInfo8 = this.b;
            if (dressUpInfo8 == null) {
                r.z("dressUpInfo");
                dressUpInfo8 = null;
            }
            SVGAExtKt.loadValueWithDynamic$default(sVGAImageView2, headwearCustomize2, DESUtils.DESAndBase64DecryptByCar(dressUpInfo8.getVggUrl()), false, (SVGAParserManager.SVGAParserManagerCallback) null, 0, 0, 0, 120, (Object) null);
        }
        TextView textView = L5().tvName;
        DressUpInfo dressUpInfo9 = this.b;
        if (dressUpInfo9 == null) {
            r.z("dressUpInfo");
        } else {
            dressUpInfo2 = dressUpInfo9;
        }
        textView.setText(dressUpInfo2.getHeadwearName());
    }
}