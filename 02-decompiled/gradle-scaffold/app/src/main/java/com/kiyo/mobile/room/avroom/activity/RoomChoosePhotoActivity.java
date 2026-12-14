package com.kiyo.mobile.room.avroom.activity;

import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.LubanOptions;
import com.jph.takephoto.model.TResult;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.file.IFileCoreClient;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomChoosePhotoPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomChoosePhotoView;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.File;
import java.util.ArrayList;
import kotlin.collections.u;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(RoomChoosePhotoPresenter.class)
public final class RoomChoosePhotoActivity extends TakePhotoMvpActivity<IRoomChoosePhotoView, RoomChoosePhotoPresenter<IRoomChoosePhotoView>> implements IRoomChoosePhotoView {
    public static final a c = new a(null);
    private PermissionActivity.a a = new PermissionActivity.a() { // from class: i7.n
        public final void a() {
            RoomChoosePhotoActivity.s1(this.a);
        }
    };
    private String b;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final void B1(RoomChoosePhotoActivity roomChoosePhotoActivity) {
        roomChoosePhotoActivity.r1();
    }

    public static final void C1(RoomChoosePhotoActivity roomChoosePhotoActivity) {
        roomChoosePhotoActivity.J1();
    }

    public static final void H1(RoomChoosePhotoActivity roomChoosePhotoActivity) {
        roomChoosePhotoActivity.finish();
    }

    private final void J1() {
        String str = "deadline_delete_picture_" + System.currentTimeMillis() + ".jpg";
        LogUtil.d("onClick-album mCameraCapturingName:" + str);
        File file = new File(StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP) + File.separator + str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        Uri uriFromFile = Uri.fromFile(file);
        LogUtil.d("onClick-album uri:" + uriFromFile);
        CompressConfig compressConfigCreate = new CompressConfig.Builder().create();
        compressConfigCreate.setLubanOptions(new LubanOptions.Builder().create());
        getTakePhotoImpl().onEnableCompress(compressConfigCreate, true);
        getTakePhotoImpl().onPickFromGallery(uriFromFile, new CropOptions.Builder().setWithOwnCrop(false).create());
    }

    private final void O1() {
        String str = "deadline_delete_picture_" + System.currentTimeMillis() + ".jpg";
        File file = new File(StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP) + File.separator + str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        Uri uriFromFile = Uri.fromFile(file);
        getTakePhotoImpl().onEnableCompress(new CompressConfig.Builder().create(), false);
        getTakePhotoImpl().onPickFromCapture(uriFromFile);
    }

    private final void r1() {
        checkPermission(this.a, R.string.ask_camera, new String[]{"android.permission.CAMERA"});
    }

    public static final void s1(RoomChoosePhotoActivity roomChoosePhotoActivity) {
        roomChoosePhotoActivity.O1();
    }

    private final void w1() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(getString(R.string.take_pic_upload), new uf.a.a() { // from class: i7.j
            public final void onClick() {
                RoomChoosePhotoActivity.B1(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.local_album), new uf.a.a() { // from class: i7.k
            public final void onClick() {
                RoomChoosePhotoActivity.C1(this.a);
            }
        }));
        getDialogManager().t(arrayList, new uf.a(getString(R.string.cancel), new uf.a.a() { // from class: i7.l
            public final void onClick() {
                RoomChoosePhotoActivity.H1(this.a);
            }
        }), false);
        getDialogManager().h().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: i7.m
            public final void onCancel(DialogInterface dialogInterface) {
                RoomChoosePhotoActivity.y1(this.a, dialogInterface);
            }
        });
    }

    public static final void y1(RoomChoosePhotoActivity roomChoosePhotoActivity, DialogInterface dialogInterface) {
        roomChoosePhotoActivity.finish();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    public void checkImagesResult(String str, CheckImageInfo checkImageInfo) {
        r.h(str, "imageUrl");
        r.h(checkImageInfo, "checkImageInfo");
        if (checkImageInfo.getSuggestion() == 0) {
            IMNetEaseManager.get().sendImageMsg(str);
        } else {
            String errmsg = checkImageInfo.getErrmsg();
            if (errmsg == null) {
                ToastUtils.u(R.string.check_image_error);
            } else {
                if (errmsg.length() <= 0) {
                    errmsg = null;
                }
                if (errmsg != null) {
                    ToastUtils.v(errmsg, new Object[0]);
                } else {
                    ToastUtils.u(R.string.check_image_error);
                }
            }
        }
        getDialogManager().f();
        finish();
    }

    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        super.onCreate(bundle);
        w1();
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUpload(String str, String str2, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            try {
                new File(this.b).delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (str2 != null) {
                String str3 = str2.length() > 0 ? str2 : null;
                if (str3 != null) {
                    u.h(new String[]{str3});
                    getMvpPresenter().checkImages(str2);
                    return;
                }
            }
            getDialogManager().f();
            finish();
        }
    }

    @CoreEvent(coreClientClass = IFileCoreClient.class)
    public final void onUploadFail(String str, int i) {
        r.h(str, "requestTag");
        if (r.c(str, ((AbstractMvpActivity) this).TAG)) {
            toast(getString(R.string.upload_failed));
            getDialogManager().f();
            finish();
        }
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    public void takeCancel() {
        super.takeCancel();
        finish();
    }

    public void takeFail(TResult tResult, String str) {
        super.takeFail(tResult, str);
        toast(getString(R.string.picker_image_error));
        finish();
    }

    public void takeSuccess(TResult tResult) {
        if (tResult == null) {
            toast(getString(R.string.picker_image_error));
            finish();
            return;
        }
        this.b = tResult.getImage().getCompressPath();
        getDialogManager().D();
        IFileCore core = CoreManager.getCore(IFileCore.class);
        File file = new File(tResult.getImage().getCompressPath());
        String str = ((AbstractMvpActivity) this).TAG;
        r.g(str, "TAG");
        core.upload(file, (String) null, str, 1);
    }
}