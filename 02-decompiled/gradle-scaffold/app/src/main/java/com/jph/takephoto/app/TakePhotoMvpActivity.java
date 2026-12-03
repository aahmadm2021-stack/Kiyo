package com.jph.takephoto.app;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.jph.takephoto.model.InvokeParam;
import com.jph.takephoto.model.TContextWrap;
import com.jph.takephoto.model.TImage;
import com.jph.takephoto.model.TResult;
import com.jph.takephoto.permission.PermissionManager;
import com.jph.takephoto.permission.TakePhotoInvocationHandler;
import com.juxiao.library_utils.log.LogUtil;
import com.juxiao.library_utils.storage.StorageType;
import com.juxiao.library_utils.storage.StorageUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import f9.a;
import java.io.File;
import java.lang.reflect.Method;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: <V::Lcom/tongdaxing/erban/libcommon/base/a;P:Lcom/tongdaxing/xchat_core/BaseMvpPresenter<TV;>;>Lcom/kiyo/mobile/base/activity/BaseMvpActivity<TV;TP;>;Lcom/jph/takephoto/app/TakePhoto$TakeResultListener;Lcom/jph/takephoto/permission/InvokeListener;
public class TakePhotoMvpActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.jph.takephoto.app.TakePhoto$TakeResultListener, com.jph.takephoto.permission.InvokeListener {
    private static final String CAMERA_PREFIX;
    public static final com.jph.takephoto.app.TakePhotoMvpActivity$Companion Companion;
    private static final String TAG_LOG;
    private com.jph.takephoto.model.InvokeParam invokeParam;
    private com.jph.takephoto.app.TakePhoto takePhoto;

    static {
        TakePhotoMvpActivity$Companion v0 = new TakePhotoMvpActivity$Companion(0);
        TakePhotoMvpActivity.Companion = v0;
        String v0 = TakePhotoMvpActivity.class.getName();
        TakePhotoMvpActivity.TAG_LOG = v0;
    }

    public TakePhotoMvpActivity() {
        super();
    }

    public final com.jph.takephoto.app.TakePhoto getTakePhotoImpl() {
        if (this.takePhoto == 0) {
            TakePhotoImpl v0 = new TakePhotoImpl(this, this);
            v0.setCorrectImage(1);
            TakePhotoInvocationHandler v1 = TakePhotoInvocationHandler.of(this);
            Object v0 = v1.bind(v0);
            t.d(v0, "null cannot be cast to non-null type com.jph.takephoto.app.TakePhoto");
            this.takePhoto = ((TakePhoto) v0);
        }
        if (this.takePhoto == 0) {
            t.x("takePhoto");
        }
        return 0;
    }

    public java.io.File getTakePhotoTempFile() {
        String v0 = StorageUtil.getDirectoryByDirType(StorageType.TYPE_TEMP);
        long v1 = System.currentTimeMillis();
        StringBuilder v3 = new StringBuilder();
        v3.append(v0);
        v3.append("/picture_");
        v3.append(v1, v2);
        v3.append(".jpg");
        String v0 = v3.toString();
        File v1 = new File(v0);
        File v0 = v1.getParentFile();
        if (v0 != 0) {
            boolean v2 = v0.exists();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.mkdirs();
            }
        }
        return v1;
    }

    public com.jph.takephoto.permission.PermissionManager$TPermissionType invoke(com.jph.takephoto.model.InvokeParam p0) {
        t.f(p0, "invokeParam");
        TContextWrap v0 = TContextWrap.of(this);
        Method v1 = p0.getMethod();
        PermissionManager$TPermissionType v0 = PermissionManager.checkPermission(v0, v1);
        if (PermissionManager$TPermissionType.WAIT == v0) {
            this.invokeParam = p0;
        }
        t.c(v0);
        return v0;
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        TakePhoto v0 = this.getTakePhotoImpl();
        v0.onActivityResult(p0, p1, p2);
        this.onActivityResult(p0, p1, p2);
    }

    protected void onCreate(android.os.Bundle p0) {
        TakePhoto v0 = this.getTakePhotoImpl();
        v0.onCreate(p0);
        this.onCreate(p0);
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        t.f(p1, "permissions");
        t.f(p2, "grantResults");
        this.onRequestPermissionsResult(p0, p1, p2);
        PermissionManager$TPermissionType p0 = PermissionManager.onRequestPermissionsResult(p0, p1, p2);
        PermissionManager.handlePermissionsResult(this, p0, this.invokeParam, this);
    }

    protected void onSaveInstanceState(android.os.Bundle p0) {
        t.f(p0, "outState");
        TakePhoto v0 = this.getTakePhotoImpl();
        v0.onSaveInstanceState(p0);
        this.onSaveInstanceState(p0);
    }

    public void showLoading() {
        a.a(this);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void showLoading(android.view.View p0, int p1, int p2) {
        a.d(this, p0, p1, p2);
    }

    public void showNoData(android.view.View p0, int p1, CharSequence p2) {
        a.h(this, p0, p1, p2);
    }

    public void takeCancel() {
        Resources v1 = this.getResources();
        String v1 = v1.getString(R.string.msg_operation_canceled);
        LogUtil.d(TakePhotoMvpActivity.TAG_LOG, v1);
    }

    public void takeFail(com.jph.takephoto.model.TResult p0, String p1) {
        StringBuilder v0 = new StringBuilder();
        v0.append("takeFail:");
        v0.append(p1);
        String p1 = v0.toString();
        LogUtil.d(TakePhotoMvpActivity.TAG_LOG, p1);
    }

    public void takeSuccess(com.jph.takephoto.model.TResult p0) {
        if (p0 != 0) {
            TImage p0 = p0.getImage();
            if (p0 != 0) {
                String p0 = p0.getCompressPath();
            } else {
            }
            StringBuilder v1 = new StringBuilder();
            v1.append("takeSuccess：");
            v1.append(0);
            String p0 = v1.toString();
            LogUtil.d(TakePhotoMvpActivity.TAG_LOG, p0);
        }
    }

    // === Inner / Anonymous Class: TakePhotoMvpActivity$Companion ===
    // Source file: SourceFile
    public final class TakePhotoMvpActivity$Companion {
        private TakePhotoMvpActivity$Companion() {
            super();
        }

        public TakePhotoMvpActivity$Companion(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
