package com.kiyo.mobile.room.avroom.dialog.message;

import com.kiyo.mobile.R;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.a1;
import androidx.viewpager.widget.ViewPager;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog;
import com.netease.nim.uikit.common.ui.imageview.BaseZoomableImageView;
import com.netease.nim.uikit.common.ui.imageview.ImageGestureListener;
import com.netease.nim.uikit.common.util.media.ImageUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import of.h;

public final class MessageImagePreviewDialog extends BaseCustomDialogFragment implements x7.a {
    public static final a l = new a(null);
    private boolean b;
    private BaseZoomableImageView c;
    private ViewPager d;
    private TextView e;
    private androidx.viewpager.widget.a f;
    public List g;
    private boolean h;
    private x7.d i;
    private List j;
    private int k;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MessageImagePreviewDialog a(ArrayList arrayList, int i) {
            r.h(arrayList, "imageList");
            MessageImagePreviewDialog messageImagePreviewDialog = new MessageImagePreviewDialog();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("MESSAGE_IMAGE_LIST", arrayList);
            bundle.putInt("MESSAGE_IMAGE_INDEX", i);
            messageImagePreviewDialog.setArguments(bundle);
            return messageImagePreviewDialog;
        }

        private a() {
        }
    }

    public static final class b extends x3.c {
        private final int a;
        private final WeakReference b;

        public b(x7.a aVar, int i) {
            r.h(aVar, "messageImagePreviewDelegate");
            this.a = i;
            this.b = new WeakReference(aVar);
        }

        public void onLoadCleared(Drawable drawable) {
            x7.a aVar = (x7.a) this.b.get();
            if (aVar != null) {
                aVar.R2(this.a);
            }
        }

        public void onLoadFailed(Drawable drawable) {
            x7.a aVar = (x7.a) this.b.get();
            if (aVar != null) {
                aVar.R2(this.a);
            }
        }

        public void onResourceReady(Bitmap bitmap, y3.d dVar) {
            r.h(bitmap, "resource");
            x7.a aVar = (x7.a) this.b.get();
            if (aVar != null) {
                aVar.P3(bitmap, this.a);
            }
        }
    }

    public static final class c implements ImageGestureListener {
        c() {
        }

        @Override // com.netease.nim.uikit.common.ui.imageview.ImageGestureListener
        public void onImageGestureFlingDown() {
            MessageImagePreviewDialog.this.dismiss();
        }

        @Override // com.netease.nim.uikit.common.ui.imageview.ImageGestureListener
        public void onImageGestureLongPress() {
        }

        @Override // com.netease.nim.uikit.common.ui.imageview.ImageGestureListener
        public void onImageGestureSingleTapConfirmed() {
            MessageImagePreviewDialog.this.dismiss();
        }
    }

    public static final class d extends androidx.viewpager.widget.a {
        d() {
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            r.h(viewGroup, "container");
            r.h(obj, "ob");
            View view = (View) obj;
            ((BaseZoomableImageView) view.findViewById(R.id.watch_image_view)).clear();
            viewGroup.removeView(view);
        }

        public int getCount() {
            if (MessageImagePreviewDialog.this.j == null) {
                r.z("data");
            }
            List list = MessageImagePreviewDialog.this.j;
            if (list == null) {
                r.z("data");
                list = null;
            }
            return list.size();
        }

        public int getItemPosition(Object obj) {
            r.h(obj, "ob");
            return -2;
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            r.h(viewGroup, "container");
            ViewGroup viewGroupInflate = LayoutInflater.from(((BaseCustomDialogFragment) MessageImagePreviewDialog.this).a).inflate(R.layout.image_layout_multi_touch, (ViewGroup) null);
            r.f(viewGroupInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = viewGroupInflate;
            viewGroup2.setBackgroundColor(-16777216);
            viewGroup.addView(viewGroup2);
            viewGroup2.setTag(Integer.valueOf(i));
            if (i == MessageImagePreviewDialog.this.k && !MessageImagePreviewDialog.this.h) {
                MessageImagePreviewDialog.this.f6(i);
                MessageImagePreviewDialog.this.h = true;
            }
            return viewGroup2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            r.h(view, "view");
            r.h(obj, "ob");
            return view == obj;
        }

        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
        }
    }

    public static final class e implements ViewPager.j {
        e() {
        }

        public void onPageScrollStateChanged(int i) {
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (f == 0.0f && MessageImagePreviewDialog.this.b) {
                MessageImagePreviewDialog.this.b = false;
                MessageImagePreviewDialog.this.f6(i);
            }
        }

        public void onPageSelected(int i) {
            MessageImagePreviewDialog.this.b = true;
        }
    }

    private final int a6() {
        return R.drawable.nim_image_download_failed;
    }

    private final int b6() {
        return 2131231234;
    }

    public static final MessageImagePreviewDialog d6(ArrayList arrayList, int i) {
        return l.a(arrayList, i);
    }

    public final void f6(int i) {
        k6(i);
        BaseZoomableImageView baseZoomableImageView = this.c;
        if (baseZoomableImageView != null) {
            e6(baseZoomableImageView);
            g6(i);
        }
    }

    private final void g6(int i) {
        if (this.c == null) {
            return;
        }
        Object obj = c6().size() > i ? c6().get(i) : null;
        Bitmap bitmap = (Bitmap) ((obj == null || !((Bitmap) obj).isRecycled()) ? obj : null);
        if (bitmap != null) {
            BaseZoomableImageView baseZoomableImageView = this.c;
            if (baseZoomableImageView != null) {
                baseZoomableImageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight()));
                return;
            }
            return;
        }
        BaseZoomableImageView baseZoomableImageView2 = this.c;
        if (baseZoomableImageView2 != null) {
            baseZoomableImageView2.setImageBitmap(ImageUtil.getBitmapFromDrawableRes(b6()));
        }
    }

    public static final void i6(MessageImagePreviewDialog messageImagePreviewDialog, View view) {
        x7.d dVar;
        BaseZoomableImageView baseZoomableImageView = messageImagePreviewDialog.c;
        if (baseZoomableImageView == null || (dVar = messageImagePreviewDialog.i) == null) {
            return;
        }
        Bitmap imageBitmap = baseZoomableImageView.getImageBitmap();
        r.g(imageBitmap, "getImageBitmap(...)");
        dVar.a(imageBitmap);
    }

    public static final void l6(MessageImagePreviewDialog messageImagePreviewDialog, int i) {
        messageImagePreviewDialog.k6(i);
    }

    protected void E5(Bundle bundle) {
        List listN;
        if (bundle != null) {
            ArrayList stringArrayList = bundle.getStringArrayList("MESSAGE_IMAGE_LIST");
            if (stringArrayList == null || (listN = u.F0(stringArrayList)) == null) {
                listN = u.n();
            }
            this.j = listN;
            this.k = bundle.getInt("MESSAGE_IMAGE_INDEX", 0);
        }
    }

    protected void G5(View view) {
        r.h(view, "view");
        this.d = view.findViewById(R.id.ivs);
        this.e = view.findViewById(R.id.save);
    }

    protected int J5() {
        return R.layout.dialog_message_image_preview;
    }

    protected void L5() {
        super.L5();
        View view = this.e;
        if (view == null) {
            r.z("btnSave");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: x7.c
            public final void onClick(View view2) {
                MessageImagePreviewDialog.i6(this.a, view2);
            }
        });
    }

    protected boolean M5() {
        return false;
    }

    @Override // x7.a
    public void P3(Bitmap bitmap, int i) {
        r.h(bitmap, "resource");
        if (i < c6().size()) {
            if (bitmap.isRecycled()) {
                c6().set(i, ImageUtil.getBitmapFromDrawableRes(a6()));
            } else {
                c6().set(i, bitmap);
            }
            ViewPager viewPager = this.d;
            if (viewPager == null) {
                r.z("imageViewPager");
                viewPager = null;
            }
            if (i == viewPager.getCurrentItem()) {
                g6(i);
            }
        }
    }

    @Override // x7.a
    public void R2(int i) {
        if (i < c6().size()) {
            c6().set(i, ImageUtil.getBitmapFromDrawableRes(a6()));
            ViewPager viewPager = this.d;
            if (viewPager == null) {
                r.z("imageViewPager");
                viewPager = null;
            }
            if (i == viewPager.getCurrentItem()) {
                g6(i);
            }
        }
    }

    public final void Z5(x7.d dVar) {
        this.i = dVar;
    }

    public final List c6() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        r.z("mImgsBitmap");
        return null;
    }

    protected final void e6(BaseZoomableImageView baseZoomableImageView) {
        r.h(baseZoomableImageView, "imageView");
        baseZoomableImageView.setImageGestureListener(new c());
    }

    public final void h6(List list) {
        r.h(list, "<set-?>");
        this.g = list;
    }

    protected void initiate() {
        h6(new ArrayList());
        List list = this.j;
        if (list == null) {
            r.z("data");
            list = null;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c6().add((Object) null);
            Context context = ((BaseCustomDialogFragment) this).a;
            r.g(context, "mContext");
            List list2 = this.j;
            if (list2 == null) {
                r.z("data");
                list2 = null;
            }
            h.v(context, (String) list2.get(i), new b(this, i));
        }
        j6();
    }

    public final void j6() {
        this.f = new d();
        ViewPager viewPager = this.d;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            r.z("imageViewPager");
            viewPager = null;
        }
        viewPager.setAdapter(this.f);
        ViewPager viewPager3 = this.d;
        if (viewPager3 == null) {
            r.z("imageViewPager");
            viewPager3 = null;
        }
        viewPager3.setOffscreenPageLimit(2);
        ViewPager viewPager4 = this.d;
        if (viewPager4 == null) {
            r.z("imageViewPager");
            viewPager4 = null;
        }
        viewPager4.setCurrentItem(this.k);
        ViewPager viewPager5 = this.d;
        if (viewPager5 == null) {
            r.z("imageViewPager");
        } else {
            viewPager2 = viewPager5;
        }
        viewPager2.setOnPageChangeListener(new e());
    }

    protected final void k6(final int i) {
        View view = this.d;
        View view2 = null;
        if (view == null) {
            r.z("imageViewPager");
            view = null;
        }
        View viewFindViewWithTag = view.findViewWithTag(Integer.valueOf(i));
        if (viewFindViewWithTag != null) {
            this.c = (BaseZoomableImageView) viewFindViewWithTag.findViewById(R.id.watch_image_view);
            return;
        }
        View view3 = this.d;
        if (view3 == null) {
            r.z("imageViewPager");
        } else {
            view2 = view3;
        }
        a1.g0(view2, new Runnable() { // from class: x7.b
            public final void run() {
                MessageImagePreviewDialog.l6(this.a, i);
            }
        });
    }

    public void onDestroy() {
        ViewPager viewPager = this.d;
        if (viewPager == null) {
            r.z("imageViewPager");
            viewPager = null;
        }
        viewPager.setAdapter((androidx.viewpager.widget.a) null);
        c6().clear();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }
}