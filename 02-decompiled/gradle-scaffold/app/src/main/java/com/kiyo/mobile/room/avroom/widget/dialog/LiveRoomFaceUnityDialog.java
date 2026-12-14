package com.kiyo.mobile.room.avroom.widget.dialog;

import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.d0;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.h0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.DialogLiveRoomFaceunityBinding;
import com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.home.StickerInfo;
import com.tongdaxing.xchat_core.faceu.FaceUnityDownloader;
import com.tongdaxing.xchat_core.faceu.entity.Filter;
import com.tongdaxing.xchat_core.faceu.repo.FaceBeautySource;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManager;
import com.tongdaxing.xchat_core.manager.sticker.StickerFileManagerDelegate;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;

public final class LiveRoomFaceUnityDialog extends BaseCustomDialogFragment implements StickerFileManagerDelegate {
    private final com.hi.dhl.binding.databind.b b = new com.hi.dhl.binding.databind.b(DialogLiveRoomFaceunityBinding.class, this, (vh.l) null, 4, (kotlin.jvm.internal.k) null);
    private final kotlin.f c;
    private final kotlin.f d;
    private int e;
    private boolean f;
    private final kotlin.f g;
    private final kotlin.f h;
    static final /* synthetic */ kotlin.reflect.j[] j = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(LiveRoomFaceUnityDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogLiveRoomFaceunityBinding;", 0))};
    public static final a i = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final LiveRoomFaceUnityDialog a() {
            return new LiveRoomFaceUnityDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.a {
        final /* synthetic */ List a;
        final /* synthetic */ LiveRoomFaceUnityDialog b;

        b(List list, LiveRoomFaceUnityDialog liveRoomFaceUnityDialog) {
            this.a = list;
            this.b = liveRoomFaceUnityDialog;
        }

        public void onSuccess(List list) {
            List list2 = this.a;
            kotlin.jvm.internal.r.e(list2);
            StickerFileManager.bundleTransform(list2);
            this.b.u6().setNewData(this.a);
        }
    }

    public static final class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            LiveRoomFaceUnityDialog.this.s6().beautyBarValueTv.setText(i + "%");
            if (z && LiveRoomFaceUnityDialog.this.e != -1) {
                LiveRoomFaceUnityDialog liveRoomFaceUnityDialog = LiveRoomFaceUnityDialog.this;
                liveRoomFaceUnityDialog.n6(liveRoomFaceUnityDialog.e, ((double) i) / 100.0d);
            }
        }

        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    @kotlin.coroutines.jvm.internal.d(c = "com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1", f = "LiveRoomFaceUnityDialog.kt", l = {138}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements vh.p {
        private /* synthetic */ Object L$0;
        int label;

        @kotlin.coroutines.jvm.internal.d(c = "com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$1", f = "LiveRoomFaceUnityDialog.kt", l = {}, m = "invokeSuspend")
        static final class C٠٠١١1 extends SuspendLambda implements vh.p {
            final /* synthetic */ long $progress;
            int label;
            final /* synthetic */ LiveRoomFaceUnityDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C٠٠١١1(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, long j, kotlin.coroutines.e<? super C٠٠١١1> eVar) {
                super(2, eVar);
                this.this$0 = liveRoomFaceUnityDialog;
                this.$progress = j;
            }

            public final kotlin.coroutines.e<kotlin.q> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new C٠٠١١1(this.this$0, this.$progress, eVar);
            }

            public final Object invokeSuspend(Object obj) throws IllegalStateException {
                kotlin.coroutines.intrinsics.a.f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.k.b(obj);
                this.this$0.s6().loadSeekBar.setProgress((int) this.$progress);
                this.this$0.s6().tvLoad.setText(this.this$0.getString(R.string.faceunity_load_tip, new Object[]{String.valueOf(this.$progress)}));
                return kotlin.q.a;
            }

            public final Object invoke(n0 n0Var, kotlin.coroutines.e<? super kotlin.q> eVar) {
                return create(n0Var, eVar).invokeSuspend(kotlin.q.a);
            }
        }

        @kotlin.coroutines.jvm.internal.d(c = "com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$2", f = "LiveRoomFaceUnityDialog.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements vh.p {
            int label;
            final /* synthetic */ LiveRoomFaceUnityDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, kotlin.coroutines.e<? super AnonymousClass2> eVar) {
                super(2, eVar);
                this.this$0 = liveRoomFaceUnityDialog;
            }

            public final kotlin.coroutines.e<kotlin.q> create(Object obj, kotlin.coroutines.e<?> eVar) {
                return new AnonymousClass2(this.this$0, eVar);
            }

            public final Object invokeSuspend(Object obj) throws IllegalStateException {
                kotlin.coroutines.intrinsics.a.f();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.k.b(obj);
                com.tongdaxing.erban.libcommon.ext.b.h(this.this$0.s6().loadSeekBar);
                com.tongdaxing.erban.libcommon.ext.b.h(this.this$0.s6().tvLoad);
                com.tongdaxing.erban.libcommon.ext.b.h(this.this$0.s6().ivRefresh);
                return kotlin.q.a;
            }

            public final Object invoke(n0 n0Var, kotlin.coroutines.e<? super kotlin.q> eVar) {
                return create(n0Var, eVar).invokeSuspend(kotlin.q.a);
            }
        }

        AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        public final kotlin.coroutines.e<kotlin.q> create(Object obj, kotlin.coroutines.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = LiveRoomFaceUnityDialog.this.new AnonymousClass1(eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002b  */
        /* JADX WARN: Code duplicated, block: B:13:0x0037 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x004f  */
        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:19:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:14:0x0038). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x004f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.f()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
                kotlin.k.b(r9)
                goto L38
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1b:
                kotlin.k.b(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.n0 r9 = (kotlinx.coroutines.n0) r9
                r1 = r9
            L23:
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r9 = com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                boolean r9 = com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.l6(r9)
                if (r9 != 0) goto L6c
                r8.L$0 = r1
                r8.label = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.b(r3, r8)
                if (r9 != r0) goto L38
                return r0
            L38:
                com.tongdaxing.xchat_core.faceu.FaceUnityDownloader r9 = com.tongdaxing.xchat_core.faceu.FaceUnityDownloader.INSTANCE
                long r3 = r9.faceUnityProgress()
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$1 r5 = new com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$1
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r6 = com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                r7 = 0
                r5.<init>(r6, r3, r7)
                com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt.e(r1, r5)
                boolean r3 = r9.isInitFaceUnity()
                if (r3 == 0) goto L5f
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r9 = com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.m6(r9, r2)
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$2 r9 = new com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog$initiate$1$2
                com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog r3 = com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.this
                r9.<init>(r3, r7)
                com.tongdaxing.erban.libcommon.ext.CoroutineScopeExtKt.e(r1, r9)
                goto L23
            L5f:
                boolean r9 = r9.isLoadFailed()
                if (r9 == 0) goto L23
                r9 = 2131821811(0x7f1104f3, float:1.9276376E38)
                com.blankj.utilcode.util.ToastUtils.u(r9)
                goto L23
            L6c:
                kotlin.q r9 = kotlin.q.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kiyo.mobile.room.avroom.widget.dialog.LiveRoomFaceUnityDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(n0 n0Var, kotlin.coroutines.e<? super kotlin.q> eVar) {
            return create(n0Var, eVar).invokeSuspend(kotlin.q.a);
        }
    }

    public LiveRoomFaceUnityDialog() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.d
            public final Object invoke() {
                return LiveRoomFaceUnityDialog.f6();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.d = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.e
            public final Object invoke() {
                return LiveRoomFaceUnityDialog.g6();
            }
        });
        this.e = -1;
        this.g = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.f
            public final Object invoke() {
                return Integer.valueOf(LiveRoomFaceUnityDialog.p6(this.a));
            }
        });
        this.h = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.g
            public final Object invoke() {
                return Integer.valueOf(LiveRoomFaceUnityDialog.z6(this.a));
            }
        });
    }

    public static final void A6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.y6(3, view.getId());
    }

    public static final void B6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.o6(BeautyType.Sticker);
    }

    public static final void C6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.o6(BeautyType.Beauty);
    }

    public static final void D6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.o6(BeautyType.Filter);
    }

    public static final void E6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.dismiss();
    }

    public static final boolean F6(View view, MotionEvent motionEvent) {
        return true;
    }

    public static final void G6(View view) {
        FaceUnityDownloader faceUnityDownloader = FaceUnityDownloader.INSTANCE;
        if (faceUnityDownloader.hasDownloadTask()) {
            ToastUtils.u(R.string.loading);
        } else {
            faceUnityDownloader.downLoadFaceBundle();
        }
    }

    public static final void H6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.y6(0, view.getId());
    }

    public static final void I6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.y6(1, view.getId());
    }

    public static final void J6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, View view) {
        liveRoomFaceUnityDialog.y6(2, view.getId());
    }

    public static final FilterRecyclerAdapter f6() {
        return new FilterRecyclerAdapter();
    }

    public static final StickerRecyclerAdapter g6() {
        return new StickerRecyclerAdapter();
    }

    public final void n6(int i2, double d) {
        if (d >= 1000.0d) {
            d = 0.0d;
        }
        switch (i2) {
            case R.id.beauty_big_eyes_fcb:
                FaceBeautySource.INSTANCE.saveBeautyEnlargeEye(d);
                break;
            case R.id.beauty_buffing_fcb:
                FaceBeautySource.INSTANCE.saveBeautyBlurLevel(d);
                break;
            case R.id.beauty_face_lift_fcb:
                FaceBeautySource.INSTANCE.saveBeautyCheekThin(d);
                break;
            case R.id.beauty_skin_fcb:
                FaceBeautySource.INSTANCE.saveBeautyColorLevel(d);
                break;
        }
    }

    private final void o6(BeautyType beautyType) {
        AppCompatTextView appCompatTextView = s6().stickerTv;
        BeautyType beautyType2 = BeautyType.Sticker;
        appCompatTextView.setTextColor(beautyType == beautyType2 ? r6() : q6());
        AppCompatTextView appCompatTextView2 = s6().beautyTv;
        BeautyType beautyType3 = BeautyType.Beauty;
        appCompatTextView2.setTextColor(beautyType == beautyType3 ? r6() : q6());
        AppCompatTextView appCompatTextView3 = s6().filterTv;
        BeautyType beautyType4 = BeautyType.Filter;
        appCompatTextView3.setTextColor(beautyType == beautyType4 ? r6() : q6());
        com.tongdaxing.erban.libcommon.ext.b.d(s6().stickerIv, beautyType == beautyType2);
        com.tongdaxing.erban.libcommon.ext.b.d(s6().beautyIv, beautyType == beautyType3);
        com.tongdaxing.erban.libcommon.ext.b.d(s6().filterIv, beautyType == beautyType4);
        com.tongdaxing.erban.libcommon.ext.b.m(s6().stickerRv, beautyType == beautyType2);
        com.tongdaxing.erban.libcommon.ext.b.m(s6().groupBeauty, beautyType == beautyType3);
        com.tongdaxing.erban.libcommon.ext.b.m(s6().filterRv, beautyType == beautyType4);
    }

    public static final int p6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog) {
        return androidx.core.content.a.getColor(((BaseCustomDialogFragment) liveRoomFaceUnityDialog).a, R.color.color_ffa19f9f);
    }

    private final int q6() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int r6() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final DialogLiveRoomFaceunityBinding s6() {
        return (DialogLiveRoomFaceunityBinding) this.b.g(this, j[0]);
    }

    private final FilterRecyclerAdapter t6() {
        return (FilterRecyclerAdapter) this.c.getValue();
    }

    public final StickerRecyclerAdapter u6() {
        return (StickerRecyclerAdapter) this.d.getValue();
    }

    public static final void v6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Filter filter;
        List data = liveRoomFaceUnityDialog.t6().getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (filter = (Filter) data.get(i2)) == null) {
            return;
        }
        FaceBeautySource.INSTANCE.saveFilterConfig(filter, i2);
        liveRoomFaceUnityDialog.t6().h(i2);
    }

    public static final void w6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        StickerInfo stickerInfo;
        List data = liveRoomFaceUnityDialog.u6().getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (stickerInfo = (StickerInfo) data.get(i2)) == null) {
            return;
        }
        FaceBeautySource faceBeautySource = FaceBeautySource.INSTANCE;
        if (faceBeautySource.isInPkPenaltyState()) {
            ToastUtils.u(R.string.face_beauty_sticker_err_in_pk);
            return;
        }
        String localFilePath = stickerInfo.getLocalFilePath();
        if ((localFilePath != null && localFilePath.length() != 0) || stickerInfo.getId() == -1) {
            stickerInfo.setDownloading(false);
            faceBeautySource.saveStickerConfig(stickerInfo, i2);
            liveRoomFaceUnityDialog.u6().i(i2);
            return;
        }
        String stickerUrl = stickerInfo.getStickerUrl();
        if (stickerUrl == null || stickerUrl.length() == 0) {
            ToastUtils.u(R.string.face_beauty_sticker_err_empty);
            return;
        }
        if (!NetworkUtils.isNetworkStrictlyAvailable(h0.a())) {
            ToastUtils.r(R.string.network_abnormal_tip);
            liveRoomFaceUnityDialog.u6().i(i2);
        } else {
            stickerInfo.setDownloading(StickerFileManager.INSTANCE.doRequestSticker(stickerInfo));
            faceBeautySource.saveStickerConfig(stickerInfo, i2);
            liveRoomFaceUnityDialog.u6().i(i2);
        }
    }

    public static final LiveRoomFaceUnityDialog x6() {
        return i.a();
    }

    private final void y6(int i2, int i3) {
        double beautyEnlargeEye;
        this.e = i3;
        s6().beautySkinFcb.setCheck(i2 == 0);
        s6().beautyBuffingFcb.setCheck(i2 == 1);
        s6().beautyFaceLiftFcb.setCheck(i2 == 2);
        s6().beautyBigEyesFcb.setCheck(i2 == 3);
        switch (i3) {
            case R.id.beauty_big_eyes_fcb:
                beautyEnlargeEye = FaceBeautySource.INSTANCE.readBeautyEnlargeEye();
                break;
            case R.id.beauty_buffing_fcb:
                beautyEnlargeEye = FaceBeautySource.INSTANCE.readBeautyBlurLevel();
                break;
            case R.id.beauty_face_lift_fcb:
                beautyEnlargeEye = FaceBeautySource.INSTANCE.readBeautyCheekThin();
                break;
            case R.id.beauty_iv:
            case R.id.beauty_seek_bar:
            default:
                beautyEnlargeEye = 0.0d;
                break;
            case R.id.beauty_skin_fcb:
                beautyEnlargeEye = FaceBeautySource.INSTANCE.readBeautyColorLevel();
                break;
        }
        int i4 = (int) (beautyEnlargeEye * ((double) 100));
        s6().beautyBarValueTv.setText(i4 + "%");
        s6().beautySeekBar.setProgress(i4);
    }

    public static final int z6(LiveRoomFaceUnityDialog liveRoomFaceUnityDialog) {
        return androidx.core.content.a.getColor(((BaseCustomDialogFragment) liveRoomFaceUnityDialog).a, R.color.white);
    }

    protected int J5() {
        return R.layout.dialog_live_room_faceunity;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        s6().blankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.i
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.E6(this.a, view);
            }
        });
        s6().loadSeekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.j
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LiveRoomFaceUnityDialog.F6(view, motionEvent);
            }
        });
        s6().ivRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.k
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.G6(view);
            }
        });
        s6().beautySeekBar.setOnSeekBarChangeListener(new c());
        s6().beautySkinFcb.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.l
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.H6(this.a, view);
            }
        });
        s6().beautyBuffingFcb.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.m
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.I6(this.a, view);
            }
        });
        s6().beautyFaceLiftFcb.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.n
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.J6(this.a, view);
            }
        });
        s6().beautyBigEyesFcb.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.o
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.A6(this.a, view);
            }
        });
        s6().stickerTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.p
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.B6(this.a, view);
            }
        });
        s6().beautyTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.b
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.C6(this.a, view);
            }
        });
        s6().filterTv.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.c
            public final void onClick(View view) {
                LiveRoomFaceUnityDialog.D6(this.a, view);
            }
        });
        StickerFileManager.INSTANCE.set_delegate(this);
    }

    protected boolean M5() {
        return true;
    }

    protected void initiate() {
        if (FaceUnityDownloader.INSTANCE.isInitFaceUnity()) {
            this.f = true;
            com.tongdaxing.erban.libcommon.ext.b.h(s6().loadSeekBar);
            com.tongdaxing.erban.libcommon.ext.b.h(s6().tvLoad);
            com.tongdaxing.erban.libcommon.ext.b.h(s6().ivRefresh);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.l(s6().loadSeekBar);
            com.tongdaxing.erban.libcommon.ext.b.l(s6().tvLoad);
            com.tongdaxing.erban.libcommon.ext.b.l(s6().ivRefresh);
            CoroutineScopeExtKt.c(d0.a(this), (j0) null, new AnonymousClass1(null), 1, (Object) null);
        }
        s6().filterRv.setItemAnimator((RecyclerView.ItemAnimator) null);
        s6().filterRv.setAdapter(t6());
        t6().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.a
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                LiveRoomFaceUnityDialog.v6(this.a, baseQuickAdapter, view, i2);
            }
        });
        t6().setNewData(b3.a.a());
        s6().stickerRv.setItemAnimator((RecyclerView.ItemAnimator) null);
        s6().stickerRv.setAdapter(u6());
        u6().setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.kiyo.mobile.room.avroom.widget.dialog.h
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                LiveRoomFaceUnityDialog.w6(this.a, baseQuickAdapter, view, i2);
            }
        });
        List roomStickerList = DemoCache.readRoomStickerList();
        if (roomStickerList == null || roomStickerList.isEmpty()) {
            StickerFileManager.INSTANCE.set_requestCallbackListener(new b(roomStickerList, this));
            StickerFileManager.doRequestStickers();
        } else {
            StickerFileManager.bundleTransform(roomStickerList);
            u6().setNewData(roomStickerList);
        }
        o6(BeautyType.Sticker);
        if (DemoCache.isFaceBeautyStickerNotNew()) {
            com.tongdaxing.erban.libcommon.ext.b.h(s6().stickerNew);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.l(s6().stickerNew);
            DemoCache.saveFaceBeautyStickerNotNew();
        }
        y6(0, s6().beautySkinFcb.getId());
        FilterRecyclerAdapter filterRecyclerAdapterT6 = t6();
        FaceBeautySource faceBeautySource = FaceBeautySource.INSTANCE;
        filterRecyclerAdapterT6.h(faceBeautySource.readFilterPosition());
        u6().i(faceBeautySource.readStickerPosition());
    }

    public void onDestroyView() {
        StickerFileManager stickerFileManager = StickerFileManager.INSTANCE;
        stickerFileManager.set_requestCallbackListener((qf.a) null);
        FaceBeautySource.INSTANCE.saveFaceUnityConfigure();
        stickerFileManager.set_delegate((StickerFileManagerDelegate) null);
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public void stickerFileManagerDelegateItemStateChanged() {
        RecyclerView recyclerView = s6().stickerRv;
        kotlin.jvm.internal.r.g(recyclerView, "stickerRv");
        if (recyclerView.getVisibility() == 0) {
            u6().h();
        }
    }
}