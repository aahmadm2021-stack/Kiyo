package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import com.hi.dhl.binding.databind.a;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.dialog.check.RoomExceptionUserDialog;
import com.kiyo.mobile.room.avroom.dialog.micromode.MicroModelSwitchDialog;
import com.kyleduo.switchbutton.SwitchButton;
import com.luck.picture.lib.entity.LocalMedia;
import com.tongdaxing.erban.databinding.ActivityRoomSettingBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomSettingsPresenter;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import e9.b;
import f9.a;
import java.io.File;
import java.util.ArrayList;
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
import kotlin.v;
import v9.g;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpActivity<Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomSettingView;Lcom/kiyo/mobile/room/avroom/dialog/micromode/d;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomSettingsPresenter;")
public final class RoomSettingsActivity extends com.kiyo.mobile.base.activity.BaseMvpActivity implements com.tongdaxing.xchat_core.room.view.IRoomSettingView, com.kiyo.mobile.room.avroom.dialog.micromode.d {
    public static final com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity$a h;
    static final kotlin.reflect.j[] i;
    private final com.hi.dhl.binding.databind.a a;
    private com.tongdaxing.xchat_core.bean.room.RoomInfo b;
    private String c;
    private int d;
    private int e;
    private String f;
    private final kotlin.f g;

    static {
        PropertyReference1Impl v1 = new PropertyReference1Impl(RoomSettingsActivity.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/ActivityRoomSettingBinding;", 0);
        l v1 = w.h(v1);
        new j[][1][0] = v1;
        RoomSettingsActivity.i = new j[][1];
        RoomSettingsActivity$a v0 = new RoomSettingsActivity$a(0);
        RoomSettingsActivity.h = v0;
    }

    public RoomSettingsActivity() {
        super();
        new a().<init>(this, R.layout.activity_room_setting, 0, 4, 0);
        this.a = new a();
        this.c = "";
        this.d = -1;
        this.e = 9;
        this.f = "";
        RoomSettingsActivity$buttonItems$2 v0 = new RoomSettingsActivity$buttonItems$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.g = v0;
    }

    private final java.util.List C1() {
        Object v0 = this.g.getValue();
        return ((List) v0);
    }

    private final com.tongdaxing.erban.databinding.ActivityRoomSettingBinding E1() {
        ViewDataBinding v0 = this.a.h(this, RoomSettingsActivity.i[0]);
        return ((ActivityRoomSettingBinding) v0);
    }

    private final void F1() {
        ActivityRoomSettingBinding v0 = this.E1();
        w v1 = new w(this);
        v0.sbSmallGiftEffect.setOnCheckedChangeListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        x v1 = new x(this);
        v0.rlRoomTip.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        y v1 = new y(this);
        v0.managerLayout.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        z v1 = new z(this);
        v0.blackLayout.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        a0 v1 = new a0(this);
        v0.bgLayout.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        b0 v1 = new b0(this);
        v0.flAvatarMode.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        c0 v1 = new c0(this);
        v0.toolbar.setOnRightTitleClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        d0 v1 = new d0(this);
        v0.flMicroMode.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        e0 v1 = new e0(this);
        v0.rlRoomTest.setOnClickListener(v1);
        ActivityRoomSettingBinding v0 = this.E1();
        this.back(v0.toolbar);
    }

    private static final void H1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.widget.CompoundButton p1, boolean p2) {
        t.f(p0, "this$0");
        p0.d = (p2 ^ 1);
    }

    private static final void I1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        RoomPlayTipActivity.c.a(p0);
    }

    private static final void K1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            i v0 = p0.getDialogManager();
            v0.y();
            AbstractMvpPresenter p0 = p0.getMvpPresenter();
            long v0 = p0.b.getRoomId();
            ((RoomSettingsPresenter) p0).queryIllegal(v0, v1);
        }
    }

    private static final void L1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        RoomManagerListActivity.h.a(p0);
    }

    private static final void M1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        AudioRoomBlackListActivity.i.a(p0);
    }

    private static final void N1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        if (p0.b != 0) {
            String v0 = p0.b.getBackPic();
        } else {
        }
        if (0 == 0) {
        }
        RoomSelectBackgroundActivity.j.a(p0, "");
    }

    private static final void O1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        i p1 = p0.getDialogManager();
        List v0 = p0.C1();
        String p0 = p0.getString(R.string.cancel);
        p1.q(v0, p0, 0);
    }

    private static final void P1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0) {
        t.f(p0, "this$0");
        p0.V1();
    }

    private static final void Q1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        t.f(p0, "this$0");
        MicroModelSwitchDialog p1 = MicroModelSwitchDialog.h.a();
        p1.m4(p0);
        p0.showDialogFragment(p1);
    }

    private final void U1(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        String v0 = p0.getTitle();
        String v3 = p0.getBackPic();
        ActivityRoomSettingBinding v4 = this.E1();
        Editable v4 = v4.nameEdit.getText();
        String v4 = String.valueOf(v4);
        String v5 = p0.getTitle();
        boolean v4 = t.a(v4, v5);
        if (v4 == 0) {
            ActivityRoomSettingBinding v0 = this.E1();
            Editable v0 = v0.nameEdit.getText();
            String v0 = String.valueOf(v0);
        } else {
        }
        ActivityRoomSettingBinding v7 = this.E1();
        Editable v7 = v7.pwdEdit.getText();
        String v7 = String.valueOf(v7);
        String v8 = p0.getRoomPwd();
        boolean v7 = t.a(v7, v8);
        if (v7 == 0) {
            ActivityRoomSettingBinding v1 = this.E1();
            Editable v1 = v1.pwdEdit.getText();
            String v1 = String.valueOf(v1);
        } else {
        }
        String v9 = p0.getBackPic();
        boolean v8 = t.a(this.c, v9);
        if (v8 == 0) {
            if (this.c == 0) {
            }
        } else {
        }
        if (0 == 0) {
            if (0 == 0) {
                if (1 == 0) {
                    int v3 = p0.getGiftEffectSwitch();
                    if (this.d == v3) {
                        ActivityRoomSettingBinding v1 = this.E1();
                        boolean v1 = v1.sbBlockChatZone.isChecked();
                        boolean v3 = p0.isOpenedPublicChatSwitch();
                        if (v1 == v3) {
                            int v3 = p0.getSeats();
                            if (this.e == v3) {
                                String v3 = p0.getAvatar();
                                boolean v1 = t.a(this.f, v3);
                                if (v1 != 0) {
                                String v0 = this.getString(R.string.room_setting_no_change);
                                this.toast(v0);
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
        i v1 = this.getDialogManager();
        v1.y();
        ActivityRoomSettingBinding v1 = this.E1();
        boolean v1 = v1.sbBlockChatZone.isChecked();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        ((RoomSettingsPresenter) v1).updateRoomInfo(p0, v0, 1, this.f, "", this.d, (v1 ^ 1), this.e);
    }

    private final void V1() {
        ActivityRoomSettingBinding v0 = this.E1();
        this.hideIME(v0.nameEdit);
        if (this.b != 0) {
            this.U1(this.b);
        } else {
        }
        if (0 == 0) {
            this.toast("Room info is null or error.");
        }
    }

    private final void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getCurrentRoomInfo();
        this.b = v0;
        if (v0 != 0) {
            int v0 = v0.getGiftEffectSwitch();
        } else {
        }
        this.d = 1;
        if (this.b != 0) {
            int v0 = this.b.getSeats();
        } else {
        }
        this.e = 9;
        if (this.b != 0) {
            String v0 = this.b.getBackPic();
            if (v0 == 0) {
            }
            this.c = "";
            ActivityRoomSettingBinding v0 = this.E1();
            AvRoomDataManager v3 = AvRoomDataManager.get();
            boolean v3 = v3.isRoomOwner();
            c.o(v0.managerLayout, v3);
            ActivityRoomSettingBinding v0 = this.E1();
            if (this.d == 0) {
            } else {
            }
            v0.sbSmallGiftEffect.setChecked(0);
            ActivityRoomSettingBinding v0 = this.E1();
            if (this.b != 0) {
                boolean v4 = this.b.isOpenedPublicChatSwitch();
            }
            v0.sbBlockChatZone.setChecked(v4);
            ActivityRoomSettingBinding v0 = this.E1();
            if (this.b != 0) {
            } else {
            }
            if (0 == 0) {
            }
            v0.pwdEdit.setText("");
            ActivityRoomSettingBinding v0 = this.E1();
            if (this.b != 0) {
                String v3 = this.b.getTitle();
            } else {
            }
            if (0 == 0) {
            } else {
            }
            v0.nameEdit.setText(0);
            ActivityRoomSettingBinding v0 = this.E1();
            String v1 = String.valueOf((this.e - 1));
            v0.tvSeats.setText(v1);
            if (this.b != 0) {
                String v4 = this.b.getAvatar();
            }
            this.f = v4;
        }
    }

    public static void l1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.Q1(p0, p1);
    }

    public static void n1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.O1(p0, p1);
    }

    public static void o1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.N1(p0, p1);
    }

    public static void p1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0) {
        RoomSettingsActivity.P1(p0);
    }

    public static void q1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.M1(p0, p1);
    }

    public static void r1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.L1(p0, p1);
    }

    public static void s1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.I1(p0, p1);
    }

    public static void t1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.view.View p1) {
        RoomSettingsActivity.K1(p0, p1);
    }

    public static void u1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0, android.widget.CompoundButton p1, boolean p2) {
        RoomSettingsActivity.H1(p0, p1, p2);
    }

    public static final String w1(com.kiyo.mobile.room.avroom.activity.RoomSettingsActivity p0) {
        return p0.TAG;
    }

    public void L(boolean p0) {
        if (p0 != 0) {
        } else {
        }
        this.e = 13;
        ActivityRoomSettingBinding p0 = this.E1();
        String v0 = String.valueOf((this.e + -1));
        p0.tvSeats.setText(v0);
    }

    protected void onActivityResult(int p0, int p1, android.content.Intent p2) {
        if (p0 == 2) {
            if (p1 == 2) {
                if (p2 != 0) {
                    String v0 = p2.getStringExtra("SELECT_INDEX");
                    if (v0 == 0) {
                    }
                    boolean v1 = StringUtils.isNotEmpty("");
                    if (v1 != 0) {
                    } else {
                    }
                    this.c = "0";
                    this.onActivityResult(p0, p1, p2);
                }
            }
        }
    }

    protected void onCreate(android.os.Bundle p0) {
        this.onCreate(p0);
        this.initiate();
        this.F1();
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
                        i p0 = this.getDialogManager();
                        p0.y();
                        IBaseCore p0 = CoreManager.getCore(IFileCore.class);
                        File p1 = new File(p0);
                        t.e(this.TAG, "TAG");
                        ((IFileCore) p0).upload(p1, this.TAG);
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
        boolean p0 = t.a(p0, this.TAG);
        if (p0 == 0) {
            return;
        }
        i p0 = this.getDialogManager();
        p0.e();
        if (p1 == 0) {
            if (this.b != 0) {
                String p1 = this.b.getAvatar();
            } else {
            }
        }
        this.f = 0;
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
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
    }

    public void queryIllegalSuccess(java.util.List p0) {
        g.a(this, p0);
        if (((Collection) p0) != 0) {
            boolean v0 = ((Collection) p0).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                this.toast(R.string.room_anomaly_no_exception);
                return;
            }
            if (this.b != 0) {
                ArrayList v1 = new ArrayList();
                v1.addAll(R.string.room_anomaly_no_exception);
                long v2 = this.b.getRoomId();
                RoomExceptionUserDialog p0 = RoomExceptionUserDialog.e.a(v2, v3, v1);
                this.showDialogFragment(p0);
            }
        }
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void updateRoomInfoSuccess(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        g.b(this, p0);
    }

    // === Inner / Anonymous Class: RoomSettingsActivity$a ===
    // Source file: SourceFile
    public final class RoomSettingsActivity$a {
        private RoomSettingsActivity$a() {
            super();
        }

        public RoomSettingsActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomSettingsActivity.class);
            p0.startActivity(v0);
        }

    }
}
