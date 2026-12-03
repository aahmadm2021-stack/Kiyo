package com.kiyo.mobile.room.avroom.dialog.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.m0;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.a;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.common.ui.imageview.BaseZoomableImageView;
import com.netease.nim.uikit.common.util.media.ImageUtil;
import h9.h;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import k6.a;
import k6.b;
import k6.c;
import k6.d;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.v;
import m2.c;

// Source file: SourceFile
public final class MessageImagePreviewDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements k6.a {
    public static final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog$a m;
    private final java.util.List b;
    private final int c;
    private boolean d;
    private com.netease.nim.uikit.common.ui.imageview.BaseZoomableImageView e;
    private androidx.viewpager.widget.ViewPager f;
    private android.widget.TextView g;
    private androidx.viewpager.widget.a h;
    public java.util.List i;
    private boolean j;
    private k6.d k;
    private final java.util.List l;

    static {
        MessageImagePreviewDialog$a v0 = new MessageImagePreviewDialog$a(0);
        MessageImagePreviewDialog.m = v0;
    }

    public MessageImagePreviewDialog(java.util.List p0, int p1) {
        t.f(p0, "imageList");
        super();
        this.b = p0;
        this.c = p1;
        List p0 = s.l0(((Iterable) p0));
        this.l = p0;
    }

    public static void a4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, int p1) {
        MessageImagePreviewDialog.w4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, android.view.View p1) {
        MessageImagePreviewDialog.t4(p0, p1);
    }

    public static final java.util.List c4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
        return p0.l;
    }

    public static final android.content.Context d4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
        return p0.a;
    }

    public static final boolean e4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
        return p0.d;
    }

    public static final boolean f4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
        return p0.j;
    }

    public static final void g4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, int p1) {
        p0.q4(p1);
    }

    public static final void h4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, boolean p1) {
        p0.j = p1;
    }

    public static final void i4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, boolean p1) {
        p0.d = p1;
    }

    private final int l4() {
        return R.drawable.nim_image_download_failed;
    }

    private final int m4() {
        return R.drawable.nim_image_default;
    }

    public static final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog o4(java.util.List p0, int p1) {
        MessageImagePreviewDialog p0 = MessageImagePreviewDialog.m.a(p0, p1);
        return p0;
    }

    private final void q4(int p0) {
        this.v4(p0);
        if (this.e != 0) {
            this.p4(this.e);
            this.r4(p0);
        }
    }

    private final void r4(int p0) {
        if (this.e == 0) {
            return;
        }
        List v0 = this.n4();
        int v0 = v0.size();
        if (v0 > p0) {
            List v0 = this.n4();
            Object p0 = v0.get(p0);
        } else {
        }
        if (((Bitmap) 0) != 0) {
            if (this.e == 0) {
            } else {
                int v1 = ((Bitmap) 0).getWidth();
                int v2 = ((Bitmap) 0).getHeight();
                Bitmap p0 = Bitmap.createBitmap(((Bitmap) 0), 0, 0, v1, v2);
                this.e.setImageBitmap(p0);
            }
        }
        if (v.a == 0) {
            if (this.e == 0) {
            } else {
                int v0 = this.m4();
                Bitmap v0 = ImageUtil.getBitmapFromDrawableRes(v0);
                this.e.setImageBitmap(v0);
            }
        }
    }

    private static final void t4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.e != 0) {
            if (p0.k != 0) {
                Bitmap p1 = p0.e.getImageBitmap();
                t.e(p1, "getImageBitmap(...)");
                p0.k.a(p1);
            }
        }
    }

    private static final void w4(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0, int p1) {
        t.f(p0, "this$0");
        p0.v4(p1);
    }

    public void I(int p0) {
        List v0 = this.n4();
        int v0 = v0.size();
        if (p0 < v0) {
            List v0 = this.n4();
            int v1 = this.l4();
            Bitmap v1 = ImageUtil.getBitmapFromDrawableRes(v1);
            v0.set(p0, v1);
            if (this.f == 0) {
                t.x("imageViewPager");
            }
            int v0 = 0.getCurrentItem();
            if (p0 == v0) {
                this.r4(p0);
            }
        }
    }

    protected void P3(android.os.Bundle p0) {
        return;
    }

    protected void R3(android.view.View p0) {
        t.f(p0, "view");
        View v0 = p0.findViewById(R.id.ivs);
        t.e(v0, "findViewById(...)");
        this.f = ((ViewPager) v0);
        View p0 = p0.findViewById(R.id.save);
        t.e(p0, "findViewById(...)");
        this.g = ((TextView) p0);
    }

    protected int U3() {
        return R.layout.dialog_message_image_preview;
    }

    protected void W3() {
        this.W3();
        if (this.g == 0) {
            t.x("btnSave");
        }
        b v1 = new b(this);
        0.setOnClickListener(v1);
    }

    protected boolean X3() {
        return 0;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            int v0 = DisplayUtils.getScreenHeight(this.a);
            p0.setLayout(-1, v0);
        }
    }

    public void i1(android.graphics.Bitmap p0, int p1) {
        t.f(p0, "resource");
        List v0 = this.n4();
        int v0 = v0.size();
        if (p1 < v0) {
            boolean v0 = p0.isRecycled();
            if (v0 != 0) {
                List p0 = this.n4();
                int v0 = this.l4();
                Bitmap v0 = ImageUtil.getBitmapFromDrawableRes(v0);
                p0.set(p1, v0);
            } else {
                List v0 = this.n4();
                v0.set(p1, p0);
            }
            if (this.f == 0) {
                t.x("imageViewPager");
            }
            int p0 = 0.getCurrentItem();
            if (p1 == p0) {
                this.r4(p1);
            }
        }
    }

    protected void initiate() {
        ArrayList v0 = new ArrayList();
        this.s4(v0);
        int v0 = this.l.size();
        if (0 < v0) {
            List v2 = this.n4();
            v2.add(0);
            t.e(this.a, "mContext");
            Object v3 = this.l.get(0);
            MessageImagePreviewDialog$b v4 = new MessageImagePreviewDialog$b(this, 0);
            h.p(this.a, ((String) v3), v4);
            // loop back -> :goto_f
        }
        this.u4();
    }

    public final void j4(k6.d p0) {
        this.k = p0;
    }

    public final int k4() {
        return this.c;
    }

    public final java.util.List n4() {
        if (this.i != 0) {
            return this.i;
        }
        t.x("mImgsBitmap");
        return 0;
    }

    public void onDestroy() {
        if (this.f == 0) {
            t.x("imageViewPager");
        }
        0.setAdapter(0);
        List v0 = this.n4();
        v0.clear();
        this.onDestroy();
    }

    protected final void p4(com.netease.nim.uikit.common.ui.imageview.BaseZoomableImageView p0) {
        t.f(p0, "imageView");
        MessageImagePreviewDialog$c v0 = new MessageImagePreviewDialog$c(this);
        p0.setImageGestureListener(v0);
    }

    public final void s4(java.util.List p0) {
        t.f(p0, "<set-?>");
        this.i = p0;
    }

    public final void u4() {
        MessageImagePreviewDialog$d v0 = new MessageImagePreviewDialog$d(this);
        this.h = v0;
        if (this.f == 0) {
            t.x("imageViewPager");
        }
        0.setAdapter(this.h);
        if (this.f == 0) {
            t.x("imageViewPager");
        }
        0.setOffscreenPageLimit(2);
        if (this.f == 0) {
            t.x("imageViewPager");
        }
        0.setCurrentItem(this.c);
        if (this.f == 0) {
            t.x("imageViewPager");
        } else {
        }
        MessageImagePreviewDialog$e v0 = new MessageImagePreviewDialog$e(this);
        this.f.setOnPageChangeListener(v0);
    }

    protected final void v4(int p0) {
        if (this.f == 0) {
            t.x("imageViewPager");
        }
        Integer v3 = Integer.valueOf(p0);
        View v0 = 0.findViewWithTag(v3);
        if (v0 == 0) {
            if (this.f == 0) {
                t.x("imageViewPager");
            } else {
            }
            c v0 = new c(this, p0);
            m0.h0(this.f, v0);
            return;
        }
        View p0 = v0.findViewById(R.id.watch_image_view);
        this.e = ((BaseZoomableImageView) p0);
    }

    // === Inner / Anonymous Class: MessageImagePreviewDialog$a ===
    // Source file: SourceFile
    public final class MessageImagePreviewDialog$a {
        private MessageImagePreviewDialog$a() {
            super();
        }

        public MessageImagePreviewDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog a(java.util.List p0, int p1) {
            t.f(p0, "imageList");
            MessageImagePreviewDialog v0 = new MessageImagePreviewDialog(p0, p1);
            Bundle p0 = new Bundle();
            v0.setArguments(p0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: MessageImagePreviewDialog$b ===
    // Source file: SourceFile
    public final class MessageImagePreviewDialog$b extends m2.c {
        private final int d;
        private final java.lang.ref.WeakReference e;

        public MessageImagePreviewDialog$b(k6.a p0, int p1) {
            t.f(p0, "messageImagePreviewDelegate");
            super();
            this.d = p1;
            WeakReference p1 = new WeakReference(p0);
            this.e = p1;
        }

        public void b(android.graphics.Bitmap p0, n2.d p1) {
            t.f(p0, "resource");
            Object p1 = this.e.get();
            if (((a) p1) != 0) {
                ((a) p1).i1(p0, this.d);
            }
        }

        public void f(android.graphics.drawable.Drawable p0) {
            Object p0 = this.e.get();
            if (((a) p0) != 0) {
                ((a) p0).I(this.d);
            }
        }

        public void g(Object p0, n2.d p1) {
            this.b(((Bitmap) p0), p1);
        }

        public void j(android.graphics.drawable.Drawable p0) {
            Object p0 = this.e.get();
            if (((a) p0) != 0) {
                ((a) p0).I(this.d);
            }
        }

    }

    // === Inner / Anonymous Class: MessageImagePreviewDialog$c ===
    // Source file: SourceFile
    public final class MessageImagePreviewDialog$c implements com.netease.nim.uikit.common.ui.imageview.ImageGestureListener {
        final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog a;

        MessageImagePreviewDialog$c(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
            this.a = p0;
            super();
        }

        public void onImageGestureFlingDown() {
            this.a.dismiss();
        }

        public void onImageGestureLongPress() {
            return;
        }

        public void onImageGestureSingleTapConfirmed() {
            this.a.dismiss();
        }

    }

    // === Inner / Anonymous Class: MessageImagePreviewDialog$d ===
    // Source file: SourceFile
    public final class MessageImagePreviewDialog$d extends androidx.viewpager.widget.a {
        final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog a;

        MessageImagePreviewDialog$d(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
            this.a = p0;
            super();
        }

        public void destroyItem(android.view.ViewGroup p0, int p1, Object p2) {
            t.f(p0, "container");
            t.f(p2, "ob");
            View p1 = ((View) p2).findViewById(R.id.watch_image_view);
            ((BaseZoomableImageView) p1).clear();
            p0.removeView(((View) p2));
        }

        public int getCount() {
            List v0 = MessageImagePreviewDialog.c4(this.a);
            if (v0 == 0) {
            } else {
                List v0 = MessageImagePreviewDialog.c4(this.a);
                int v0 = v0.size();
            }
            return v0;
        }

        public int getItemPosition(Object p0) {
            t.f(p0, "ob");
            return -2;
        }

        public Object instantiateItem(android.view.ViewGroup p0, int p1) {
            t.f(p0, "container");
            Context v0 = MessageImagePreviewDialog.d4(this.a);
            LayoutInflater v0 = LayoutInflater.from(v0);
            View v0 = v0.inflate(R.layout.image_layout_multi_touch, 0);
            t.d(v0, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) v0).setBackgroundColor(-16777216);
            p0.addView(((ViewGroup) v0));
            Integer p0 = Integer.valueOf(p1);
            ((ViewGroup) v0).setTag(p0);
            int p0 = this.a.k4();
            if (p1 == p0) {
                boolean p0 = MessageImagePreviewDialog.f4(this.a);
                if (p0 == 0) {
                    MessageImagePreviewDialog.g4(this.a, p1);
                    MessageImagePreviewDialog.h4(this.a, 1);
                }
            }
            return ((ViewGroup) v0);
        }

        public boolean isViewFromObject(android.view.View p0, Object p1) {
            t.f(p0, "view");
            t.f(p1, "ob");
            if (p0 == p1) {
            } else {
            }
            return 0;
        }

        public void notifyDataSetChanged() {
            this.notifyDataSetChanged();
        }

    }

    // === Inner / Anonymous Class: MessageImagePreviewDialog$e ===
    // Source file: SourceFile
    public final class MessageImagePreviewDialog$e implements androidx.viewpager.widget.ViewPager$j {
        final com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog a;

        MessageImagePreviewDialog$e(com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog p0) {
            this.a = p0;
            super();
        }

        public void onPageScrollStateChanged(int p0) {
            return;
        }

        public void onPageScrolled(int p0, float p1, int p2) {
            if (Double.compare(p1, 0) == 0) {
            } else {
            }
            if (0 != 0) {
                boolean p1 = MessageImagePreviewDialog.e4(this.a);
                if (p1 != 0) {
                    MessageImagePreviewDialog.i4(this.a, 0);
                    MessageImagePreviewDialog.g4(this.a, p0);
                }
            }
        }

        public void onPageSelected(int p0) {
            MessageImagePreviewDialog.i4(this.a, 1);
        }

    }
}
