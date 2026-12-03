package com.kiyo.mobile.room.avroom.activity;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.dialog.background.ImagePreviewDialog;
import com.kiyo.mobile.room.avroom.dialog.background.UploadCustomRoomBackgroundDialog;
import com.kiyo.mobile.room.presenter.audio.CustomRoomBackgroundPresenter;
import com.kiyo.mobile.room.presenter.audio.b;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityCustomRoomBackgroundBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import e9.b;
import f9.a;
import h9.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import kotlin.v;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/kiyo/mobile/room/presenter/audio/c;Lcom/kiyo/mobile/room/presenter/audio/CustomRoomBackgroundPresenter;>;Lcom/kiyo/mobile/room/presenter/audio/c;Le6/d;
@b("Lcom/kiyo/mobile/room/presenter/audio/CustomRoomBackgroundPresenter;")
public final class CustomRoomBackgroundActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.kiyo.mobile.room.presenter.audio.c, e6.d {
    private com.tongdaxing.erban.databinding.ActivityCustomRoomBackgroundBinding a;
    private java.io.File b;
    private com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo c;
    private final kotlin.f d;

    public CustomRoomBackgroundActivity() {
        super();
        CustomRoomBackgroundActivity$previews$2 v0 = new CustomRoomBackgroundActivity$previews$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.d = v0;
    }

    private static final void C1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.s1();
    }

    private static final void E1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.s1();
    }

    private static final void F1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.t1();
    }

    private final void H1() {
        ImagePreviewDialog v0 = ImagePreviewDialog.e.a();
        v0.j4(this);
        this.showDialogFragment(v0);
    }

    private final void I1() {
        if (this.c == 0) {
            return;
        }
        boolean v1 = this.c.isSign();
        if (v1 != 0) {
            if (this.a == 0) {
                t.x("_binding");
            }
            String v6 = this.c.getPrice();
            new Object[][2][0] = v6;
            String v0 = this.c.getDay();
            new Object[][2][1] = v0;
            String v0 = this.getString(R.string.upload_price_day, new Object[][2]);
            0.tvUploadPrice.setText(v0);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.n(0.tvUploadPrice);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivUploadState.setImageResource(R.mipmap.ic_upload_image);
            if (this.a == 0) {
                t.x("_binding");
            }
            String v1 = this.getString(R.string.upload_tips);
            0.tvUploadState.setText(v1);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.i(0.ivReviewUpload);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivReviewUpload.setImageDrawable(0);
        } else {
            if (this.a == 0) {
                t.x("_binding");
            }
            c.n(0.viewCustomBackground);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.n(0.groupUploadState);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.i(0.tvUploadPrice);
            if (this.a == 0) {
                t.x("_binding");
            }
            String v1 = this.getString(R.string.in_audit);
            0.tvUploadTitle.setText(v1);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.i(0.tvUploadPrice);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivUploadState.setImageResource(R.mipmap.ic_custom_status);
            if (this.a == 0) {
                t.x("_binding");
            }
            String v1 = this.getString(R.string.image_in_audit);
            0.tvUploadState.setText(v1);
            if (this.a == 0) {
                t.x("_binding");
            }
            c.i(0.ivReviewUpload);
            if (this.a == 0) {
                t.x("_binding");
            }
            0.ivReviewUpload.setImageDrawable(0);
        }
    }

    private final void K1(java.io.File p0, com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo p1) {
        i v0 = this.getDialogManager();
        String p1 = p1.getPrice();
        String p1 = String.valueOf(p1);
        new Object[][1][0] = p1;
        String p1 = this.getString(R.string.upload_confirm, new Object[][1]);
        Spanned p1 = Html.fromHtml(p1);
        String p1 = p1.toString();
        f v2 = new f(this, p0);
        v0.x(p1, 1, v2);
    }

    private static final void L1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, java.io.File p1) {
        t.f(p0, "this$0");
        t.f(p1, "$file");
        i v0 = p0.getDialogManager();
        v0.y();
        IBaseCore v0 = CoreManager.getCore(IFileCore.class);
        t.e(p0.TAG, "TAG");
        ((IFileCore) v0).upload(p1, p0.TAG);
    }

    private final void initiate() {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((CustomRoomBackgroundPresenter) v0).a();
        if (this.a == 0) {
            t.x("_binding");
        }
        this.back(0.toolbar);
        if (this.a == 0) {
            t.x("_binding");
        }
        b v3 = new b(this);
        0.ivUploadState.setOnClickListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        c v3 = new c(this);
        0.tvUploadState.setOnClickListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        }
        d v3 = new d(this);
        0.ivReviewUpload.setOnClickListener(v3);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        e v1 = new e(this);
        this.a.tvUpload.setOnClickListener(v1);
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        CustomRoomBackgroundActivity.E1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        CustomRoomBackgroundActivity.C1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        CustomRoomBackgroundActivity.F1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, java.io.File p1) {
        CustomRoomBackgroundActivity.L1(p0, p1);
    }

    public static void q1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        CustomRoomBackgroundActivity.w1(p0, p1);
    }

    public static final String r1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0) {
        return p0.TAG;
    }

    private final void s1() {
        if (this.c == 0) {
            return;
        }
        boolean v0 = this.c.isSign();
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        ArrayList v1 = this.u1();
        String v2 = this.getString(R.string.cancel);
        v0.p(v1, v2);
    }

    private final void t1() {
        if (this.c == 0) {
            return;
        }
        boolean v1 = this.c.isSign();
        if (v1 == 0) {
            return;
        }
        if (this.b != 0) {
            this.K1(this.b, this.c);
        } else {
        }
        if (0 == 0) {
            this.toast(R.string.please_slelct_image);
        }
    }

    private final java.util.ArrayList u1() {
        Object v0 = this.d.getValue();
        return ((ArrayList) v0);
    }

    private static final void w1(com.kiyo.mobile.room.avroom.activity.CustomRoomBackgroundActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.s1();
    }

    public void H() {
        if (this.a == 0) {
            t.x("_binding");
        }
        h.s(0.ivReviewUpload, this.b, R.dimen.dp_8, 0, 4, 0);
        if (this.a == 0) {
            t.x("_binding");
        }
        c.n(0.ivReviewUpload);
        if (this.a == 0) {
            t.x("_binding");
        }
        c.i(0.viewCustomBackground);
        if (this.a == 0) {
            t.x("_binding");
        } else {
        }
        c.i(this.a.groupUploadState);
    }

    public void K0(com.tongdaxing.xchat_core.bean.room.background.CustomBackgroundInfo p0) {
        t.f(p0, "customBackgroundInfo");
        this.c = p0;
        this.I1();
    }

    public void j0() {
        if (this.a == 0) {
            t.x("_binding");
        }
        c.i(0.ivReviewUpload);
        if (this.a == 0) {
            t.x("_binding");
        }
        0.ivReviewUpload.setImageDrawable(0);
        this.b = 0;
    }

    public void o() {
        UploadCustomRoomBackgroundDialog v0 = UploadCustomRoomBackgroundDialog.b.a();
        this.showDialogFragment(v0);
        if (this.c == 0) {
            return;
        }
        this.c.setSign(0);
        this.I1();
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        LayoutInflater p0 = this.getLayoutInflater();
        ActivityCustomRoomBackgroundBinding p0 = ActivityCustomRoomBackgroundBinding.inflate(p0);
        t.c(p0);
        this.a = p0;
        View p0 = p0.getRoot();
        this.setContentView(p0);
        this.initiate();
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoCancel(String p0) {
        t.f(p0, "requestTag");
    }

    // Signature: (Ljava/lang/String;Ljava/util/ArrayList<Lcom/luck/picture/lib/entity/LocalMedia;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public final void onPhotoResult(String p0, java.util.ArrayList p1) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        if (p1 != 0) {
            boolean v1 = p1.isEmpty();
            if (v1 != 0) {
            } else {
            } else {
            }
            if (1 == 0) {
                Object v1 = p1.get(0);
                if (v1 == 0) {
                } else {
                    Object p1 = p1.get(0);
                    if (((LocalMedia) p1) != 0) {
                        String v1 = ((LocalMedia) p1).getAvailablePath();
                        String v3 = ((LocalMedia) p1).getPath();
                        boolean v3 = v1.equals(v3);
                        if (v3 != 0) {
                            String v1 = ((LocalMedia) p1).getRealPath();
                            if (v1 != 0) {
                                int v1 = v1.length();
                                if (v1 == 0) {
                                } else {
                                }
                            }
                            if (0 != 0) {
                                String p0 = ((LocalMedia) p1).getPath();
                            } else {
                                String p0 = "getPath(...)".getRealPath();
                            }
                            t.e(p0, "getRealPath(...)");
                        } else {
                            t.c(p0);
                        }
                        File p0 = new File(p0);
                        this.b = p0;
                        this.H1();
                    } else {
                    }
                    if (0 == 0) {
                        String p0 = this.getString(R.string.picker_image_error);
                        this.toast(p0);
                        String p0 = this.getString(R.string.picker_image_error);
                        this.toast(p0);
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUpload(String p0, String p1) {
        t.f(p0, "requestTag");
        boolean v0 = t.a(p0, this.TAG);
        if (v0 == 0) {
            return;
        }
        if (p1 != 0) {
            int v1 = p1.length();
            if (v1 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((CustomRoomBackgroundPresenter) v0).d(0);
            }
        }
        if (v.a == 0) {
            this.onUploadFail(p0);
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public final void onUploadFail(String p0) {
        t.f(p0, "requestTag");
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        i p0 = this.getDialogManager();
        p0.e();
        this.toast(R.string.upload_failed);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void y1(java.util.List p0) {
        b.b(this, p0);
    }

    public java.io.File z() {
        return this.b;
    }

}