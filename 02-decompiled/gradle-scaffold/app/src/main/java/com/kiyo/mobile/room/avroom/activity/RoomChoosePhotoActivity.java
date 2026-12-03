package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.view.Window;
import com.blankj.utilcode.util.ToastUtils;
import com.jph.takephoto.app.TakePhoto;
import com.jph.takephoto.app.TakePhotoMvpActivity;
import com.jph.takephoto.compress.CompressConfig;
import com.jph.takephoto.model.CropOptions;
import com.jph.takephoto.model.LubanOptions;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.room.presenter.RoomChoosePhotoPresenter;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import java.io.File;
import java.util.ArrayList;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.v;
import n9.a;

// Source file: SourceFile
// Generic Signature: Lcom/jph/takephoto/app/TakePhotoMvpActivity<Lcom/tongdaxing/xchat_core/room/view/IRoomChoosePhotoView;Lcom/tongdaxing/xchat_core/room/presenter/RoomChoosePhotoPresenter<Lcom/tongdaxing/xchat_core/room/view/IRoomChoosePhotoView;>;>;Lcom/tongdaxing/xchat_core/room/view/IRoomChoosePhotoView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomChoosePhotoPresenter;")
public final class RoomChoosePhotoActivity extends com.jph.takephoto.app.TakePhotoMvpActivity implements com.tongdaxing.xchat_core.room.view.IRoomChoosePhotoView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity$a c;
    private com.tongdaxing.erban.libcommon.permission.PermissionActivity$a a;
    private String b;

    static {
        RoomChoosePhotoActivity$a v0 = new RoomChoosePhotoActivity$a(0);
        RoomChoosePhotoActivity.c = v0;
    }

    public RoomChoosePhotoActivity() {
        super();
        i v0 = new i(this);
        this.a = v0;
    }

    private static final void C1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        t.f(p0, "this$0");
        p0.F1();
    }

    private static final void E1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private final void F1() {
        long v0 = System.currentTimeMillis();
        StringBuilder v2 = new StringBuilder();
        v2.append("deadline_delete_picture_");
        v2.append(v0, v1);
        v2.append(".jpg");
        String v0 = v2.toString();
        StringBuilder v1 = new StringBuilder();
        v1.append("onClick-album mCameraCapturingName:");
        v1.append(v0);
        String v1 = v1.toString();
        LogUtil.d(v1);
        String v2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP);
        StringBuilder v4 = new StringBuilder();
        v4.append(v2);
        v4.append(File.separator);
        v4.append(v0);
        String v0 = v4.toString();
        File v1 = new File(v0);
        File v0 = v1.getParentFile();
        boolean v0 = v0.exists();
        if (v0 == 0) {
            File v0 = v1.getParentFile();
            v0.mkdirs();
        }
        Uri v0 = Uri.fromFile(v1);
        StringBuilder v1 = new StringBuilder();
        v1.append("onClick-album uri:");
        v1.append(v0);
        String v1 = v1.toString();
        LogUtil.d(v1);
        CompressConfig$Builder v1 = new CompressConfig$Builder();
        CompressConfig v1 = v1.create();
        LubanOptions$Builder v2 = new LubanOptions$Builder();
        LubanOptions v2 = v2.create();
        v1.setLubanOptions(v2);
        TakePhoto v2 = this.getTakePhotoImpl();
        v2.onEnableCompress(v1, 1);
        CropOptions$Builder v1 = new CropOptions$Builder();
        CropOptions$Builder v1 = v1.setWithOwnCrop(0);
        CropOptions v1 = v1.create();
        TakePhoto v2 = this.getTakePhotoImpl();
        v2.onPickFromGallery(v0, v1);
    }

    private final void H1() {
        long v0 = System.currentTimeMillis();
        StringBuilder v2 = new StringBuilder();
        v2.append("deadline_delete_picture_");
        v2.append(v0, v1);
        v2.append(".jpg");
        String v0 = v2.toString();
        String v2 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP);
        StringBuilder v4 = new StringBuilder();
        v4.append(v2);
        v4.append(File.separator);
        v4.append(v0);
        String v0 = v4.toString();
        File v1 = new File(v0);
        File v0 = v1.getParentFile();
        boolean v0 = v0.exists();
        if (v0 == 0) {
            File v0 = v1.getParentFile();
            v0.mkdirs();
        }
        Uri v0 = Uri.fromFile(v1);
        CompressConfig$Builder v1 = new CompressConfig$Builder();
        CompressConfig v1 = v1.create();
        TakePhoto v2 = this.getTakePhotoImpl();
        v2.onEnableCompress(v1, 0);
        TakePhoto v1 = this.getTakePhotoImpl();
        v1.onPickFromCapture(v0);
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        RoomChoosePhotoActivity.C1(p0);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        RoomChoosePhotoActivity.E1(p0);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        RoomChoosePhotoActivity.s1(p0);
    }

    public static void p1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        RoomChoosePhotoActivity.w1(p0);
    }

    public static void q1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0, android.content.DialogInterface p1) {
        RoomChoosePhotoActivity.u1(p0, p1);
    }

    private final void r1() {
        String[] v1 = new String[]{"android.permission.CAMERA"};
        this.checkPermission(this.a, R.string.ask_camera, v1);
    }

    private static final void s1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        t.f(p0, "this$0");
        p0.H1();
    }

    private final void t1() {
        ArrayList v0 = new ArrayList(2);
        String v2 = this.getString(R.string.take_pic_upload);
        j v3 = new j(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.local_album);
        k v3 = new k(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v3 = this.getString(R.string.cancel);
        l v4 = new l(this);
        a v2 = new a(v3, v4);
        v1.r(v0, v2, 0);
        i v0 = this.getDialogManager();
        Dialog v0 = v0.g();
        m v1 = new m(this);
        v0.setOnCancelListener(v1);
    }

    private static final void u1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0, android.content.DialogInterface p1) {
        t.f(p0, "this$0");
        p0.finish();
    }

    private static final void w1(com.kiyo.mobile.room.avroom.activity.RoomChoosePhotoActivity p0) {
        t.f(p0, "this$0");
        p0.r1();
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        t.f(p0, "imageUrl");
        t.f(p1, "checkImageInfo");
        int v0 = p1.getSuggestion();
        if (v0 == 0) {
            IMNetEaseManager p1 = IMNetEaseManager.get();
            p1.sendImageMsg(p0);
        } else {
            String p0 = p1.getErrmsg();
            if (p0 != 0) {
                int v0 = p0.length();
                if (v0 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    ToastUtils.w(0, new Object[][0]);
                }
            }
            if (v.a == 0) {
                ToastUtils.u(R.string.check_image_error);
            }
        }
        i p0 = this.getDialogManager();
        p0.e();
        this.finish();
    }

    protected void onCreate(android.os.Bundle p0) {
        this.requestWindowFeature(1);
        Window v0 = this.getWindow();
        v0.setFlags(1024, 1024);
        this.onCreate(p0);
        this.t1();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUpload(String p0, String p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        try {
            File p0 = new File(this.b);
            p0.delete();
        }
        catch (Exception e) {
            e.printStackTrace();
            if (p1 != 0) {
                int v0 = p1.length();
                if (v0 > 0) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    String[] p0 = new String[]{0};
                    s.f(p0);
                    AbstractMvpPresenter p0 = this.getMvpPresenter();
                    ((RoomChoosePhotoPresenter) p0).checkImages(p1);
                }
            }
            if (v.a == 0) {
                i p0 = this.getDialogManager();
                p0.e();
                this.finish();
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
        i p0 = this.getDialogManager();
        p0.e();
        this.finish();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadPhotoFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
        i p0 = this.getDialogManager();
        p0.e();
        this.finish();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void takeCancel() {
        this.takeCancel();
        this.finish();
    }

    public void takeFail(com.jph.takephoto.model.TResult p0, String p1) {
        this.takeFail(p0, p1);
        String p0 = this.getString(R.string.picker_image_error);
        this.toast(p0);
        this.finish();
    }

    public void takeSuccess(com.jph.takephoto.model.TResult p0) {
        if (p0 != 0) {
            TImage v0 = p0.getImage();
            String v0 = v0.getCompressPath();
            this.b = v0;
            i v0 = this.getDialogManager();
            v0.y();
            IBaseCore v0 = CoreManager.getCore(IFileCore.class);
            TImage p0 = p0.getImage();
            String p0 = p0.getCompressPath();
            File v1 = new File(p0);
            t.e(this.TAG, "TAG");
            ((IFileCore) v0).upload(v1, this.TAG);
        } else {
        }
        if (0 == 0) {
            String p0 = this.getString(R.string.picker_image_error);
            this.toast(p0);
            this.finish();
        }
    }

    // === Inner / Anonymous Class: RoomChoosePhotoActivity$a ===
    // Source file: SourceFile
    public final class RoomChoosePhotoActivity$a {
        private RoomChoosePhotoActivity$a() {
            super();
        }

        public RoomChoosePhotoActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
