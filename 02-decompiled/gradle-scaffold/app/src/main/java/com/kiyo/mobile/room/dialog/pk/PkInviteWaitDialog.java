package com.kiyo.mobile.room.dialog.pk;

import com.kiyo.mobile.R;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.pk.PkInviteWaitDialog;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import java.io.Serializable;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import l9.c;
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInviteWaitDialog, PkInviteWaitDialogDelegate, pkInviteWaitDialog
 */

public final class PkInviteWaitDialog extends BaseCustomDialogFragment {
    private View b;
    private RecycledShapeableImageView c;
    private RecycledShapeableImageView d;
    private final v e = new v();
    private HomeRoom f;
    static final /* synthetic */ j[] h = {u.f(new MutablePropertyReference1Impl(PkInviteWaitDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkInviteWaitDialogDelegate;", 0))};
    public static final a g = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkInviteWaitDialog a(HomeRoom homeRoom) {
            r.h(homeRoom, "homeRoom");
            PkInviteWaitDialog pkInviteWaitDialog = new PkInviteWaitDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("INVITE_USER", homeRoom);
            pkInviteWaitDialog.setArguments(bundle);
            return pkInviteWaitDialog;
        }

        private a() {
        }
    }

    private final c R5() {
        return (c) this.e.a(this, h[0]);
    }

    public static final void S5(PkInviteWaitDialog pkInviteWaitDialog, View view) {
        pkInviteWaitDialog.dismiss();
    }

    private final void T5(c cVar) {
        this.e.b(this, h[0], cVar);
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("INVITE_USER") : null;
        this.f = serializable instanceof HomeRoom ? (HomeRoom) serializable : null;
    }

    protected void G5(View view) {
        View viewFindViewById = view != null ? view.findViewById(R.id.blank_close) : null;
        this.b = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: l9.b
                public final void onClick(View view2) {
                    PkInviteWaitDialog.S5(this.a, view2);
                }
            });
        }
        this.c = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar_inviter) : null;
        this.d = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar_invitee) : null;
    }

    protected int J5() {
        return R.layout.dialog_layout_pk_invite_wait;
    }

    protected int K5() {
        return 80;
    }

    protected boolean M5() {
        return true;
    }

    protected void O5(Window window) {
        WindowManager.LayoutParams attributes;
        super.O5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void Q5(c cVar) {
        T5(cVar);
    }

    protected void initiate() {
        UserInfo cacheLoginUserInfo = CoreManager.getCore(IUserCore.class).getCacheLoginUserInfo();
        if (cacheLoginUserInfo != null) {
            h.j(this.c, cacheLoginUserInfo.getAvatar(), false, 0, cacheLoginUserInfo.getGender(), 6, (Object) null);
        }
        HomeRoom homeRoom = this.f;
        if (homeRoom != null) {
            h.j(this.d, homeRoom.getAvatar(), false, 0, 0, 14, (Object) null);
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        r.h(dialogInterface, "dialog");
        c cVarR5 = R5();
        if (cVarR5 != null) {
            cVarR5.C3();
        }
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialogInterface);
    }
}