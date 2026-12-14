package com.kiyo.mobile.room.avroom.dialog.background;

import com.kiyo.mobile.R;

import android.view.View;
import com.github.chrisbanes.photoview.PhotoView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import com.tongdaxing.erban.databinding.DialogLayoutImagePreviewBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
import s7.d;
import vh.l;

public final class ImagePreviewDialog extends BaseCustomDialogFragment {
    private boolean b = true;
    private final v c = new v();
    private final b d = new b(DialogLayoutImagePreviewBinding.class, this, (l) null, 4, (k) null);
    static final /* synthetic */ j[] f = {u.f(new MutablePropertyReference1Impl(ImagePreviewDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/background/ImagePreviewDialogDelegate;", 0)), u.i(new PropertyReference1Impl(ImagePreviewDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutImagePreviewBinding;", 0))};
    public static final a e = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final ImagePreviewDialog a() {
            return new ImagePreviewDialog();
        }

        private a() {
        }
    }

    private final void S5() {
        this.b = !this.b;
        com.tongdaxing.erban.libcommon.ext.b.m(T5().tvPreviewBg, this.b);
        com.tongdaxing.erban.libcommon.ext.b.m(T5().tvCancel, this.b);
        com.tongdaxing.erban.libcommon.ext.b.m(T5().tvConfirm, this.b);
    }

    private final DialogLayoutImagePreviewBinding T5() {
        return (DialogLayoutImagePreviewBinding) this.d.g(this, f[1]);
    }

    public static final void V5(ImagePreviewDialog imagePreviewDialog, View view) {
        imagePreviewDialog.S5();
    }

    public static final void W5(ImagePreviewDialog imagePreviewDialog, View view) {
        d dVarU5 = imagePreviewDialog.U5();
        if (dVarU5 != null) {
            dVarU5.c0();
        }
        imagePreviewDialog.dismiss();
    }

    public static final void X5(ImagePreviewDialog imagePreviewDialog, View view) {
        d dVarU5 = imagePreviewDialog.U5();
        if (dVarU5 != null) {
            dVarU5.O();
        }
        imagePreviewDialog.dismiss();
    }

    protected void G5(View view) {
        T5().photoView.setOnClickListener(new View.OnClickListener() { // from class: s7.a
            public final void onClick(View view2) {
                ImagePreviewDialog.V5(this.a, view2);
            }
        });
        T5().tvConfirm.setOnClickListener(new View.OnClickListener() { // from class: s7.b
            public final void onClick(View view2) {
                ImagePreviewDialog.W5(this.a, view2);
            }
        });
        T5().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: s7.c
            public final void onClick(View view2) {
                ImagePreviewDialog.X5(this.a, view2);
            }
        });
    }

    protected int I5() {
        return -16777216;
    }

    protected int J5() {
        return R.layout.dialog_layout_image_preview;
    }

    protected int K5() {
        return 17;
    }

    public final d U5() {
        return (d) this.c.a(this, f[0]);
    }

    public final void Y5(d dVar) {
        this.c.b(this, f[0], dVar);
    }

    protected void initiate() {
        PhotoView photoView = T5().photoView;
        d dVarU5 = U5();
        h.r(photoView, dVarU5 != null ? dVarU5.i() : null);
    }
}