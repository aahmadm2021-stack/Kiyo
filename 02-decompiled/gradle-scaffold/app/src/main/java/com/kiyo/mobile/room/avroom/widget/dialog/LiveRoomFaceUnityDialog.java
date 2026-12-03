package com.kiyo.mobile.room.avroom.widget.dialog;

import android.app.Application;
import android.view.View;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.androidx.faceunity.entity.a;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.d0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hi.dhl.binding.databind.b;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.avroom.widget.faceu.FaceuCheckBox;
import com.tongdaxing.erban.databinding.DialogLiveRoomFaceunityBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.StickerInfo;
import com.tongdaxing.xchat_core.faceu.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import j9.a;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.j;
import kotlin.reflect.l;
import q1.a;

// Source file: SourceFile
public final class LiveRoomFaceUnityDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment implements com.tongdaxing.xchat_core.manager.sticker.StickerFileManagerDelegate {
    public static final com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$a h;
    static final kotlin.reflect.j[] i;
    private final com.hi.dhl.binding.databind.b b;
    private final kotlin.f c;
    private final kotlin.f d;
    private int e;
    private final kotlin.f f;
    private final kotlin.f g;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(LiveRoomFaceUnityDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLiveRoomFaceunityBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        LiveRoomFaceUnityDialog.i = new j[][1];
        LiveRoomFaceUnityDialog$a v0 = new LiveRoomFaceUnityDialog$a(0);
        LiveRoomFaceUnityDialog.h = v0;
    }

    public LiveRoomFaceUnityDialog() {
        super();
        new b().<init>(DialogLiveRoomFaceunityBinding.class, this, 0, 4, 0);
        this.b = new b();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LiveRoomFaceUnityDialog$_filterAdapter$2.INSTANCE);
        this.c = v0;
        f v0 = g.a(LazyThreadSafetyMode.NONE, LiveRoomFaceUnityDialog$_stickerAdapter$2.INSTANCE);
        this.d = v0;
        this.e = -1;
        LiveRoomFaceUnityDialog$defaultTextColor$2 v0 = new LiveRoomFaceUnityDialog$defaultTextColor$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.f = v0;
        LiveRoomFaceUnityDialog$selectedTextColor$2 v0 = new LiveRoomFaceUnityDialog$selectedTextColor$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.g = v0;
    }

    private static final void A4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        int p1 = p1.getId();
        p0.x4(2, p1);
    }

    private static final void B4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        int p1 = p1.getId();
        p0.x4(3, p1);
    }

    private static final void C4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.p4(BeautyType.Sticker);
    }

    private static final void D4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.p4(BeautyType.Beauty);
    }

    private static final void E4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.p4(BeautyType.Filter);
    }

    public static void a4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.E4(p0, p1);
    }

    public static void b4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.C4(p0, p1);
    }

    public static void c4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.B4(p0, p1);
    }

    public static void d4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.z4(p0, p1);
    }

    public static void e4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.y4(p0, p1);
    }

    public static void f4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.D4(p0, p1);
    }

    public static void g4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        LiveRoomFaceUnityDialog.w4(p0, p1, p2, p3);
    }

    public static void h4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        LiveRoomFaceUnityDialog.v4(p0, p1, p2, p3);
    }

    public static void i4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        LiveRoomFaceUnityDialog.A4(p0, p1);
    }

    public static final void j4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, int p1, double p2) {
        p0.o4(p1, p2, p3);
    }

    public static final android.content.Context k4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0) {
        return p0.a;
    }

    public static final int l4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0) {
        return p0.e;
    }

    public static final com.tongdaxing.erban.databinding.DialogLiveRoomFaceunityBinding m4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0) {
        DialogLiveRoomFaceunityBinding p0 = p0.s4();
        return p0;
    }

    public static final com.kiyo.mobile.room.avroom.widget.dialog.StickerRecyclerAdapter n4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0) {
        StickerRecyclerAdapter p0 = p0.u4();
        return p0;
    }

    private final void o4(int p0, double p1) {
        if (Double.compare(p1, 0x408f400000000000L) >= 0) {
        }
        switch (p0) {
            case 2131296424: /* branch -> @0x21 */ break;
            case 2131296425: /* branch -> @0x1b */ break;
            case 2131296426: /* branch -> @0x15 */ break;
            case 2131296427: /* branch -> @0xe */ break;
            case 2131296428: /* branch -> @0xe */ break;
            case 2131296429: /* branch -> @0xf */ break;
        }
        FaceBeautySource.INSTANCE.saveBeautyColorLevel(0, p2);
        FaceBeautySource.INSTANCE.saveBeautyCheekThin(0, p2);
        FaceBeautySource.INSTANCE.saveBeautyBlurLevel(0, p2);
        FaceBeautySource.INSTANCE.saveBeautyEnlargeEye(0, p2);
        return;
    }

    private final void p4(com.kiyo.mobile.room.avroom.widget.dialog.BeautyType p0) {
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Sticker) {
            int v2 = this.r4();
        } else {
            int v2 = this.q4();
        }
        v0.stickerTv.setTextColor(v2);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Beauty) {
            int v3 = this.r4();
        } else {
            int v3 = this.q4();
        }
        v0.beautyTv.setTextColor(v3);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Filter) {
            int v4 = this.r4();
        } else {
            int v4 = this.q4();
        }
        v0.filterTv.setTextColor(v4);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Sticker) {
        } else {
        }
        c.e(v0.stickerIv, 0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Beauty) {
        } else {
        }
        c.e(v0.beautyIv, 0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Filter) {
        } else {
        }
        c.e(v0.filterIv, 0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Sticker) {
        } else {
        }
        c.o(v0.stickerRv, 0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Beauty) {
        } else {
        }
        c.o(v0.groupBeauty, 0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == BeautyType.Filter) {
        } else {
        }
        c.o(v0.filterRv, 0);
    }

    private final int q4() {
        Object v0 = this.f.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final int r4() {
        Object v0 = this.g.getValue();
        int v0 = ((Number) v0).intValue();
        return v0;
    }

    private final com.tongdaxing.erban.databinding.DialogLiveRoomFaceunityBinding s4() {
        ViewDataBinding v0 = this.b.f(this, LiveRoomFaceUnityDialog.i[0]);
        return ((DialogLiveRoomFaceunityBinding) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.dialog.FilterRecyclerAdapter t4() {
        Object v0 = this.c.getValue();
        return ((FilterRecyclerAdapter) v0);
    }

    private final com.kiyo.mobile.room.avroom.widget.dialog.StickerRecyclerAdapter u4() {
        Object v0 = this.d.getValue();
        return ((StickerRecyclerAdapter) v0);
    }

    private static final void v4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        FilterRecyclerAdapter p1 = p0.t4();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((a) p1) != 0) {
                        FaceBeautySource.INSTANCE.saveFilterConfig(((a) p1), p3);
                        FilterRecyclerAdapter p0 = p0.t4();
                        p0.h(p3);
                    }
                }
            }
        }
    }

    private static final void w4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3) {
        t.f(p0, "this$0");
        StickerRecyclerAdapter p1 = p0.u4();
        List p1 = p1.getData();
        t.c(p1);
        boolean p2 = ((Collection) p1).isEmpty();
        if ((p2 ^ 1) != 0) {
            if (p3 >= 0) {
                int p2 = p1.size();
                if (p3 < p2) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p1 = 0.get(p3);
                    if (((StickerInfo) p1) != 0) {
                        String p2 = ((StickerInfo) p1).getLocalFilePath();
                        if (p2 != 0) {
                            int p2 = p2.length();
                            if (p2 == 0) {
                            } else {
                            } else {
                            }
                            if (1 != 0) {
                                int p2 = ((StickerInfo) p1).getId();
                                if (p2 == -1) {
                                } else {
                                String p2 = ((StickerInfo) p1).getStickerUrl();
                                if (p2 != 0) {
                                int p2 = p2.length();
                                if (p2 != 0) { /* -> :cond_5c */ }
                                }
                                if (0 != 0) {
                                ToastUtils.t("该贴纸效果暂无法使用。", new Object[][0]);
                                } else {
                                Application p2 = d0.a();
                                boolean p2 = NetworkUtils.isNetworkStrictlyAvailable(p2);
                                if (p2 == 0) { /* -> :cond_87 */ }
                                boolean p2 = StickerFileManager.INSTANCE.doRequestSticker(new Object[][0]);
                                new Object[][0].setDownloading(p2);
                                FaceBeautySource.INSTANCE.saveStickerConfig(new Object[][0], p3);
                                StickerRecyclerAdapter p0 = "该贴纸效果暂无法使用。".u4();
                                p0.i(p3);
                                ToastUtils.r(R.string.network_abnormal_tip);
                                StickerRecyclerAdapter p0 = p0.u4();
                                p0.i(p3);
                                R.string.network_abnormal_tip.setDownloading(0);
                                FaceBeautySource.INSTANCE.saveStickerConfig(R.string.network_abnormal_tip, p3);
                                StickerRecyclerAdapter p0 = p0.u4();
                                p0.i(p3);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private final void x4(int p0, int p1) {
        this.e = p1;
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == 0) {
        } else {
        }
        v0.beautySkinFcb.setCheck(0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == 1) {
        } else {
        }
        v0.beautyBuffingFcb.setCheck(0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == 2) {
        } else {
        }
        v0.beautyFaceLiftFcb.setCheck(0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        if (p0 == 3) {
        }
        v0.beautyBigEyesFcb.setCheck(1);
        switch (p1) {
            case 2131296424: /* branch -> @0x57 */ break;
            case 2131296425: /* branch -> @0x50 */ break;
            case 2131296426: /* branch -> @0x49 */ break;
            case 2131296427: /* branch -> @0x3f */ break;
            case 2131296428: /* branch -> @0x3f */ break;
            case 2131296429: /* branch -> @0x42 */ break;
        }
        double p0 = FaceBeautySource.INSTANCE.readBeautyColorLevel();
        double p0 = FaceBeautySource.INSTANCE.readBeautyCheekThin();
        double p0 = FaceBeautySource.INSTANCE.readBeautyBlurLevel();
        double p0 = FaceBeautySource.INSTANCE.readBeautyEnlargeEye();
        DialogLiveRoomFaceunityBinding p1 = this.s4();
        StringBuilder v0 = new StringBuilder();
        v0.append(((int) (p0 * ((double) 100))));
        v0.append("%");
        String v0 = v0.toString();
        p1.beautyBarValueTv.setText(v0);
        DialogLiveRoomFaceunityBinding p1 = this.s4();
        p1.beautySeekBar.setProgress(((int) (p0 * ((double) 100))));
        return;
    }

    private static final void y4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        int p1 = p1.getId();
        p0.x4(0, p1);
    }

    private static final void z4(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        int p1 = p1.getId();
        p0.x4(1, p1);
    }

    protected int U3() {
        return R.layout.dialog_live_room_faceunity;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        LiveRoomFaceUnityDialog$c v1 = new LiveRoomFaceUnityDialog$c(this);
        v0.beautySeekBar.setOnSeekBarChangeListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        a v1 = new a(this);
        v0.beautySkinFcb.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        b v1 = new b(this);
        v0.beautyBuffingFcb.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        c v1 = new c(this);
        v0.beautyFaceLiftFcb.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        d v1 = new d(this);
        v0.beautyBigEyesFcb.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        e v1 = new e(this);
        v0.stickerTv.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        f v1 = new f(this);
        v0.beautyTv.setOnClickListener(v1);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        g v1 = new g(this);
        v0.filterTv.setOnClickListener(v1);
        StickerFileManager.INSTANCE.set_delegate(this);
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            v0.dimAmount = 0;
            p0.setLayout(-1, -2);
        }
    }

    protected void initiate() {
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        v0.filterRv.setItemAnimator(0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        FilterRecyclerAdapter v2 = this.t4();
        v0.filterRv.setAdapter(v2);
        FilterRecyclerAdapter v0 = this.t4();
        h v2 = new h(this);
        v0.setOnItemClickListener(v2);
        FilterRecyclerAdapter v0 = this.t4();
        List v2 = a.a();
        v0.setNewData(v2);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        v0.stickerRv.setItemAnimator(0);
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        StickerRecyclerAdapter v1 = this.u4();
        v0.stickerRv.setAdapter(v1);
        StickerRecyclerAdapter v0 = this.u4();
        i v1 = new i(this);
        v0.setOnItemClickListener(v1);
        List v0 = DemoCache.readRoomStickerList();
        if (((Collection) v0) != 0) {
            boolean v1 = ((Collection) v0).isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                LiveRoomFaceUnityDialog$b v3 = new LiveRoomFaceUnityDialog$b(v0, this);
                StickerFileManager.INSTANCE.set_requestCallbackListener(v3);
                StickerFileManager.doRequestStickers();
            } else {
                t.c(v0);
                StickerFileManager.bundleTransform(v0);
                StickerRecyclerAdapter v1 = this.u4();
                v1.setNewData(v0);
            }
            this.p4(BeautyType.Beauty);
            DialogLiveRoomFaceunityBinding v0 = this.s4();
            int v0 = v0.beautySkinFcb.getId();
            this.x4(0, v0);
            FilterRecyclerAdapter v0 = this.t4();
            int v2 = FaceBeautySource.INSTANCE.readFilterPosition();
            v0.h(v2);
            StickerRecyclerAdapter v0 = this.u4();
            int v1 = FaceBeautySource.INSTANCE.readStickerPosition();
            v0.i(v1);
        }
    }

    public void onDestroyView() {
        StickerFileManager.INSTANCE.set_requestCallbackListener(0);
        FaceBeautySource.INSTANCE.saveFaceUnityConfigure();
        StickerFileManager.INSTANCE.set_delegate(0);
        this.onDestroyView();
    }

    public void stickerFileManagerDelegateItemStateChanged() {
        DialogLiveRoomFaceunityBinding v0 = this.s4();
        t.e(v0.stickerRv, "stickerRv");
        int v0 = v0.stickerRv.getVisibility();
        if (v0 == 0) {
        } else {
        }
        if (0 != 0) {
            StickerRecyclerAdapter v0 = this.u4();
            v0.h();
        }
    }

    // === Inner / Anonymous Class: LiveRoomFaceUnityDialog$a ===
    // Source file: SourceFile
    public final class LiveRoomFaceUnityDialog$a {
        private LiveRoomFaceUnityDialog$a() {
            super();
        }

        public LiveRoomFaceUnityDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog a() {
            LiveRoomFaceUnityDialog v0 = new LiveRoomFaceUnityDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: LiveRoomFaceUnityDialog$b ===
    // Source file: SourceFile
    public final class LiveRoomFaceUnityDialog$b extends j9.a {
        final java.util.List a;
        final com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog b;

        LiveRoomFaceUnityDialog$b(java.util.List p0, com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p1) {
            this.a = p0;
            this.b = p1;
            super();
        }

        public void onSuccess(Object p0) {
            this.onSuccess(((List) p0));
        }

        public void onSuccess(java.util.List p0) {
            t.e(this.a, "$stickers");
            StickerFileManager.bundleTransform(this.a);
            StickerRecyclerAdapter p0 = LiveRoomFaceUnityDialog.n4(this.b);
            p0.setNewData(this.a);
        }

    }

    // === Inner / Anonymous Class: LiveRoomFaceUnityDialog$c ===
    // Source file: SourceFile
    public final class LiveRoomFaceUnityDialog$c implements android.widget.SeekBar$OnSeekBarChangeListener {
        final com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog a;

        LiveRoomFaceUnityDialog$c(com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog p0) {
            this.a = p0;
            super();
        }

        public void onProgressChanged(android.widget.SeekBar p0, int p1, boolean p2) {
            DialogLiveRoomFaceunityBinding p0 = LiveRoomFaceUnityDialog.m4(this.a);
            StringBuilder v0 = new StringBuilder();
            v0.append(p1);
            v0.append("%");
            String v0 = v0.toString();
            p0.beautyBarValueTv.setText(v0);
            if (p2 == 0) {
                return;
            }
            int p0 = LiveRoomFaceUnityDialog.l4(this.a);
            if (p0 == -1) {
                return;
            }
            int v0 = LiveRoomFaceUnityDialog.l4(this.a);
            LiveRoomFaceUnityDialog.j4(this.a, v0, (((double) p1) / 1079574528), p1);
        }

        public void onStartTrackingTouch(android.widget.SeekBar p0) {
            return;
        }

        public void onStopTrackingTouch(android.widget.SeekBar p0) {
            return;
        }

    }
}
