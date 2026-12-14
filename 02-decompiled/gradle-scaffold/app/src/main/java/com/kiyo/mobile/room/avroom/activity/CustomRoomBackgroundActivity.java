package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity;
import com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog;
import com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.kiyo.mobile.room.presenter.audio.c;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityCustomRoomBackgroundBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.photo.IPhotoCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import of.h;
import s7.d;

@b(CustomRoomBackgroundPresenter.class)
public final class CustomRoomBackgroundActivity extends BaseMvpActivity<c, CustomRoomBackgroundPresenter> implements c, d {
    public static final a f = new a(null);
    private ActivityCustomRoomBackgroundBinding a;
    private File b;
    private CustomBackgroundInfo c;
    private long d;
    private final f e = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: i7.b
        public final Object invoke() {
            return CustomRoomBackgroundActivity.Y1(this.a);
        }
    });

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context, long j) {
            r.h(context, "context");
            Intent intent = new Intent(context, CustomRoomBackgroundActivity.class);
            intent.putExtra("ROOM_ID", j);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final void B1() {
        CustomBackgroundInfo customBackgroundInfo = this.c;
        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
            File file = this.b;
            if (file != null) {
                h2(file, customBackgroundInfo);
            } else {
                toast(R.string.please_slelct_image);
            }
        }
    }

    private final ArrayList C1() {
        return (ArrayList) this.e.getValue();
    }

    public static final void H1(CustomRoomBackgroundActivity customRoomBackgroundActivity, View view) {
        customRoomBackgroundActivity.y1();
    }

    public static final void J1(CustomRoomBackgroundActivity customRoomBackgroundActivity, View view) {
        customRoomBackgroundActivity.y1();
    }

    public static final void O1(CustomRoomBackgroundActivity customRoomBackgroundActivity, View view) {
        customRoomBackgroundActivity.y1();
    }

    public static final void Q1(CustomRoomBackgroundActivity customRoomBackgroundActivity, View view) {
        customRoomBackgroundActivity.B1();
    }

    public static final ArrayList Y1(final CustomRoomBackgroundActivity customRoomBackgroundActivity) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(customRoomBackgroundActivity.getString(R.string.take_pic_upload), new uf.a.a() { // from class: i7.g
            public final void onClick() {
                CustomRoomBackgroundActivity.b2(this.a);
            }
        }));
        arrayList.add(new uf.a(customRoomBackgroundActivity.getString(R.string.local_album), new uf.a.a() { // from class: i7.h
            public final void onClick() {
                CustomRoomBackgroundActivity.c2(this.a);
            }
        }));
        return arrayList;
    }

    public static final void b2(CustomRoomBackgroundActivity customRoomBackgroundActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromCamera(customRoomBackgroundActivity, ((AbstractMvpActivity) customRoomBackgroundActivity).TAG);
        }
    }

    public static final void c2(CustomRoomBackgroundActivity customRoomBackgroundActivity) {
        IPhotoCore core = CoreManager.getCore(IPhotoCore.class);
        if (core != null) {
            core.pickFromGallery(customRoomBackgroundActivity, ((AbstractMvpActivity) customRoomBackgroundActivity).TAG);
        }
    }

    private final void d2() {
        ImagePreviewDialog imagePreviewDialogA = ImagePreviewDialog.e.a();
        imagePreviewDialogA.Y5(this);
        showDialogFragment(imagePreviewDialogA);
    }

    private final void e2() {
        CustomBackgroundInfo customBackgroundInfo = this.c;
        if (customBackgroundInfo == null) {
            return;
        }
        if (customBackgroundInfo.isSign()) {
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.a;
            if (activityCustomRoomBackgroundBinding == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding = null;
            }
            activityCustomRoomBackgroundBinding.tvUploadPrice.setText(getString(R.string.upload_price_day, new Object[]{customBackgroundInfo.getPrice(), customBackgroundInfo.getDay()}));
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = this.a;
            if (activityCustomRoomBackgroundBinding2 == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding2 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.l(activityCustomRoomBackgroundBinding2.tvUploadPrice);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding3 = this.a;
            if (activityCustomRoomBackgroundBinding3 == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding3 = null;
            }
            activityCustomRoomBackgroundBinding3.ivUploadState.setImageResource(R.mipmap.ic_upload_image);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding4 = this.a;
            if (activityCustomRoomBackgroundBinding4 == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding4 = null;
            }
            activityCustomRoomBackgroundBinding4.tvUploadState.setText(getString(R.string.upload_tips));
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding5 = this.a;
            if (activityCustomRoomBackgroundBinding5 == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding5 = null;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding5.ivReviewUpload);
            ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding6 = this.a;
            if (activityCustomRoomBackgroundBinding6 == null) {
                r.z("_binding");
                activityCustomRoomBackgroundBinding6 = null;
            }
            activityCustomRoomBackgroundBinding6.ivReviewUpload.setImageDrawable((Drawable) null);
            return;
        }
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding7 = this.a;
        if (activityCustomRoomBackgroundBinding7 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding7 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityCustomRoomBackgroundBinding7.viewCustomBackground);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding8 = this.a;
        if (activityCustomRoomBackgroundBinding8 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding8 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityCustomRoomBackgroundBinding8.groupUploadState);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding9 = this.a;
        if (activityCustomRoomBackgroundBinding9 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding9 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding9.tvUploadPrice);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding10 = this.a;
        if (activityCustomRoomBackgroundBinding10 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding10 = null;
        }
        activityCustomRoomBackgroundBinding10.tvUploadTitle.setText(getString(R.string.in_audit));
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding11 = this.a;
        if (activityCustomRoomBackgroundBinding11 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding11 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding11.tvUploadPrice);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding12 = this.a;
        if (activityCustomRoomBackgroundBinding12 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding12 = null;
        }
        activityCustomRoomBackgroundBinding12.ivUploadState.setImageResource(R.mipmap.ic_custom_status);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding13 = this.a;
        if (activityCustomRoomBackgroundBinding13 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding13 = null;
        }
        activityCustomRoomBackgroundBinding13.tvUploadState.setText(getString(R.string.image_in_audit));
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding14 = this.a;
        if (activityCustomRoomBackgroundBinding14 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding14 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding14.ivReviewUpload);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding15 = this.a;
        if (activityCustomRoomBackgroundBinding15 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding15 = null;
        }
        activityCustomRoomBackgroundBinding15.ivReviewUpload.setImageDrawable((Drawable) null);
    }

    private final void h2(final File file, CustomBackgroundInfo customBackgroundInfo) {
        getDialogManager().z(Html.fromHtml(getString(R.string.upload_confirm, new Object[]{String.valueOf(customBackgroundInfo.getPrice())})).toString(), true, new vf.g.c() { // from class: i7.i
            public final void a() {
                CustomRoomBackgroundActivity.k2(this.a, file);
            }
        });
    }

    private final void initiate() {
        getDialogManager().D();
        getMvpPresenter().b(this.d);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.a;
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = null;
        if (activityCustomRoomBackgroundBinding == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding = null;
        }
        back(activityCustomRoomBackgroundBinding.toolbar);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding3 = this.a;
        if (activityCustomRoomBackgroundBinding3 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding3 = null;
        }
        activityCustomRoomBackgroundBinding3.ivUploadState.setOnClickListener(new View.OnClickListener() { // from class: i7.c
            public final void onClick(View view) {
                CustomRoomBackgroundActivity.H1(this.a, view);
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding4 = this.a;
        if (activityCustomRoomBackgroundBinding4 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding4 = null;
        }
        activityCustomRoomBackgroundBinding4.tvUploadState.setOnClickListener(new View.OnClickListener() { // from class: i7.d
            public final void onClick(View view) {
                CustomRoomBackgroundActivity.J1(this.a, view);
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding5 = this.a;
        if (activityCustomRoomBackgroundBinding5 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding5 = null;
        }
        activityCustomRoomBackgroundBinding5.ivReviewUpload.setOnClickListener(new View.OnClickListener() { // from class: i7.e
            public final void onClick(View view) {
                CustomRoomBackgroundActivity.O1(this.a, view);
            }
        });
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding6 = this.a;
        if (activityCustomRoomBackgroundBinding6 == null) {
            r.z("_binding");
        } else {
            activityCustomRoomBackgroundBinding2 = activityCustomRoomBackgroundBinding6;
        }
        activityCustomRoomBackgroundBinding2.tvUpload.setOnClickListener(new View.OnClickListener() { // from class: i7.f
            public final void onClick(View view) {
                CustomRoomBackgroundActivity.Q1(this.a, view);
            }
        });
    }

    public static final void k2(CustomRoomBackgroundActivity customRoomBackgroundActivity, File file) {
        customRoomBackgroundActivity.getDialogManager().D();
        IFileCore core = CoreManager.getCore(IFileCore.class);
        String str = ((AbstractMvpActivity) customRoomBackgroundActivity).TAG;
        r.g(str, "TAG");
        core.upload(file, (String) null, str, 1);
    }

    private final void y1() {
        CustomBackgroundInfo customBackgroundInfo = this.c;
        if (customBackgroundInfo != null && customBackgroundInfo.isSign()) {
            getDialogManager().r(C1(), getString(R.string.cancel));
        }
    }

    @Override // com.kiyo.mobile.room.presenter.audio.c
    public void D0(CustomBackgroundInfo customBackgroundInfo) {
        r.h(customBackgroundInfo, "customBackgroundInfo");
        this.c = customBackgroundInfo;
        e2();
    }

    @Override // com.kiyo.mobile.room.presenter.audio.c
    public void E2() {
        showDialogFragment(UploadCustomRoomBackgroundDialog.b.a());
        CustomBackgroundInfo customBackgroundInfo = this.c;
        if (customBackgroundInfo == null) {
            return;
        }
        customBackgroundInfo.setSign(false);
        e2();
    }

    @Override // s7.d
    public void O() {
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.a;
        if (activityCustomRoomBackgroundBinding == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding.ivReviewUpload);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = this.a;
        if (activityCustomRoomBackgroundBinding2 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding2 = null;
        }
        activityCustomRoomBackgroundBinding2.ivReviewUpload.setImageDrawable((Drawable) null);
        this.b = null;
    }

    @Override // com.kiyo.mobile.room.presenter.audio.c
    public void b() {
        WalletActivity.a.b(WalletActivity.w, this, false, true, 2, null);
    }

    @Override // s7.d
    public void c0() {
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding = this.a;
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding2 = null;
        if (activityCustomRoomBackgroundBinding == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding = null;
        }
        h.x(activityCustomRoomBackgroundBinding.ivReviewUpload, this.b, R.dimen.dp_8, 0, 4, (Object) null);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding3 = this.a;
        if (activityCustomRoomBackgroundBinding3 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding3 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityCustomRoomBackgroundBinding3.ivReviewUpload);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding4 = this.a;
        if (activityCustomRoomBackgroundBinding4 == null) {
            r.z("_binding");
            activityCustomRoomBackgroundBinding4 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding4.viewCustomBackground);
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBinding5 = this.a;
        if (activityCustomRoomBackgroundBinding5 == null) {
            r.z("_binding");
        } else {
            activityCustomRoomBackgroundBinding2 = activityCustomRoomBackgroundBinding5;
        }
        com.tongdaxing.erban.libcommon.ext.b.h(activityCustomRoomBackgroundBinding2.groupUploadState);
    }

    @Override // s7.d
    public File i() {
        return this.b;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("ROOM_ID", 0L);
        this.d = longExtra;
        if (longExtra <= 0) {
            finish();
            return;
        }
        ActivityCustomRoomBackgroundBinding activityCustomRoomBackgroundBindingInflate = ActivityCustomRoomBackgroundBinding.inflate(getLayoutInflater());
        this.a = activityCustomRoomBackgroundBindingInflate;
        setContentView(activityCustomRoomBackgroundBindingInflate.getRoot());
        initiate();
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoCancel(String str) {
        r.h(str, "requestTag");
    }

    @CoreEvent(coreClientClass = IPhotoCoreClient.class)
    public final void onPhotoResult(String str, ArrayList<LocalMedia> arrayList) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            if (arrayList == null || arrayList.isEmpty() || arrayList.get(0) == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            LocalMedia localMedia = (LocalMedia) arrayList.get(0);
            if (localMedia == null) {
                toast(getString(R.string.picker_image_error));
                return;
            }
            String availablePath = localMedia.getAvailablePath();
            if (availablePath.equals(localMedia.getPath())) {
                String realPath = localMedia.getRealPath();
                availablePath = (realPath == null || realPath.length() == 0) ? localMedia.getPath() : localMedia.getRealPath();
                r.e(availablePath);
            } else {
                r.e(availablePath);
            }
            this.b = new File(availablePath);
            d2();
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            if (str2 != null) {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    getMvpPresenter().f(this.d, str2);
                    return;
                }
            }
            onUploadFail(str, i);
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            getDialogManager().f();
            toast(R.string.upload_failed);
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }
}