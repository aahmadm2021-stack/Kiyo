package com.kiyo.mobile.room.dialog.pk;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import h9.h;
import java.io.Serializable;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;

// Source file: SourceFile
public final class PkInviteWaitDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkInviteWaitDialog$a f;
    static final kotlin.reflect.j[] g;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView b;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView c;
    private final com.tongdaxing.erban.libcommon.ext.n d;
    private com.tongdaxing.xchat_core.bean.home.HomeRoom e;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkInviteWaitDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkInviteWaitDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkInviteWaitDialog.g = new j[][1];
        PkInviteWaitDialog$a v0 = new PkInviteWaitDialog$a(0);
        PkInviteWaitDialog.f = v0;
    }

    public PkInviteWaitDialog() {
        super();
        n v0 = new n();
        this.d = v0;
    }

    private final com.kiyo.mobile.room.dialog.pk.b b4() {
        Object v0 = this.d.a(this, PkInviteWaitDialog.g[0]);
        return ((b) v0);
    }

    private final void c4(com.kiyo.mobile.room.dialog.pk.b p0) {
        this.d.b(this, PkInviteWaitDialog.g[0], p0);
    }

    protected void P3(android.os.Bundle p0) {
        if (p0 != 0) {
            Serializable p0 = p0.getSerializable("INVITE_USER");
        } else {
        }
        if ((0 instanceof HomeRoom) != 0) {
        }
        this.e = ((HomeRoom) 0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.iv_avatar_inviter);
        } else {
        }
        this.b = 0;
        if (p0 != 0) {
            View p0 = p0.findViewById(R.id.iv_avatar_invitee);
        }
        this.c = ((RecycledShapeableImageView) p0);
    }

    protected int U3() {
        return R.layout.dialog_layout_pk_invite_wait;
    }

    protected int V3() {
        return 80;
    }

    protected boolean X3() {
        return 1;
    }

    protected void Z3(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public final void a4(com.kiyo.mobile.room.dialog.pk.b p0) {
        this.c4(p0);
    }

    protected void initiate() {
        IBaseCore v0 = CoreManager.getCore(IUserCore.class);
        UserInfo v0 = ((IUserCore) v0).getCacheLoginUserInfo();
        if (v0 != 0) {
            String v2 = v0.getAvatar();
            int v5 = v0.getGender();
            h.h(this.b, v2, 0, 0, v5, 6, 0);
        }
        if (this.e != 0) {
            String v2 = this.e.getAvatar();
            h.h(this.c, v2, 0, 0, 0, 14, 0);
        }
    }

    public void onDismiss(android.content.DialogInterface p0) {
        t.f(p0, "dialog");
        b v0 = this.b4();
        if (v0 != 0) {
            v0.Q0();
        }
        this.onDismiss(p0);
    }

    // === Inner / Anonymous Class: PkInviteWaitDialog$a ===
    // Source file: SourceFile
    public final class PkInviteWaitDialog$a {
        private PkInviteWaitDialog$a() {
            super();
        }

        public PkInviteWaitDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkInviteWaitDialog a(com.tongdaxing.xchat_core.bean.home.HomeRoom p0) {
            t.f(p0, "homeRoom");
            PkInviteWaitDialog v0 = new PkInviteWaitDialog();
            Bundle v1 = new Bundle();
            v1.putSerializable("INVITE_USER", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
