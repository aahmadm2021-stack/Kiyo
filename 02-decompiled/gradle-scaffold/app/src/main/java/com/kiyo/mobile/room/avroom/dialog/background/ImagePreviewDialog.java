package com.kiyo.mobile.room.avroom.dialog.background;

import android.view.View;
import android.view.Window;
import androidx.databinding.ViewDataBinding;
import com.github.chrisbanes.photoview.PhotoView;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.databinding.DialogLayoutImagePreviewBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.ext.n;
import e6.a;
import e6.b;
import e6.c;
import e6.d;
import h9.h;
import java.io.File;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.reflect.l;

// Source file: SourceFile
public final class ImagePreviewDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog$a e;
    static final kotlin.reflect.j[] f;
    private boolean b;
    private final com.tongdaxing.erban.libcommon.ext.n c;
    private final com.hi.dhl.binding.databind.b d;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(ImagePreviewDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/background/ImagePreviewDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][2][0] = v1;
        PropertyReference1Impl v1 = new PropertyReference1Impl(ImagePreviewDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLayoutImagePreviewBinding;", 0);
        l v1 = w.h(v1);
        new j[][2][1] = v1;
        ImagePreviewDialog.f = new j[][2];
        ImagePreviewDialog$a v0 = new ImagePreviewDialog$a(0);
        ImagePreviewDialog.e = v0;
    }

    public ImagePreviewDialog() {
        super();
        this.b = 1;
        n v0 = new n();
        this.c = v0;
        new b().<init>(DialogLayoutImagePreviewBinding.class, this, 0, 4, 0);
        this.d = new b();
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        ImagePreviewDialog.g4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        ImagePreviewDialog.h4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        ImagePreviewDialog.i4(p0, p1);
    }

    private final void d4() {
        this.b = (this.b ^ 1);
        DialogLayoutImagePreviewBinding v0 = this.e4();
        c.o(v0.tvPreviewBg, this.b);
        DialogLayoutImagePreviewBinding v0 = this.e4();
        c.o(v0.tvCancel, this.b);
        DialogLayoutImagePreviewBinding v0 = this.e4();
        c.o(v0.tvConfirm, this.b);
    }

    private final com.tongdaxing.erban.databinding.DialogLayoutImagePreviewBinding e4() {
        ViewDataBinding v0 = this.d.f(this, ImagePreviewDialog.f[1]);
        return ((DialogLayoutImagePreviewBinding) v0);
    }

    private static final void g4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.d4();
    }

    private static final void h4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p1 = p0.f4();
        if (p1 != 0) {
            p1.H();
        }
        p0.dismiss();
    }

    private static final void i4(com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        d p1 = p0.f4();
        if (p1 != 0) {
            p1.j0();
        }
        p0.dismiss();
    }

    protected void R3(android.view.View p0) {
        DialogLayoutImagePreviewBinding p0 = this.e4();
        a v0 = new a(this);
        p0.photoView.setOnClickListener(v0);
        DialogLayoutImagePreviewBinding p0 = this.e4();
        b v0 = new b(this);
        p0.tvConfirm.setOnClickListener(v0);
        DialogLayoutImagePreviewBinding p0 = this.e4();
        c v0 = new c(this);
        p0.tvCancel.setOnClickListener(v0);
    }

    protected int T3() {
        return -16777216;
    }

    protected int U3() {
        return R.layout.dialog_layout_image_preview;
    }

    protected int V3() {
        return 17;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            p0.setLayout(-1, -1);
        }
    }

    public final e6.d f4() {
        Object v0 = this.c.a(this, ImagePreviewDialog.f[0]);
        return ((d) v0);
    }

    protected void initiate() {
        DialogLayoutImagePreviewBinding v0 = this.e4();
        d v1 = this.f4();
        if (v1 != 0) {
            File v1 = v1.z();
        } else {
        }
        h.m(v0.photoView, 0);
    }

    public final void j4(e6.d p0) {
        this.c.b(this, ImagePreviewDialog.f[0], p0);
    }

    // === Inner / Anonymous Class: ImagePreviewDialog$a ===
    // Source file: SourceFile
    public final class ImagePreviewDialog$a {
        private ImagePreviewDialog$a() {
            super();
        }

        public ImagePreviewDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog a() {
            ImagePreviewDialog v0 = new ImagePreviewDialog();
            return v0;
        }

    }
}
