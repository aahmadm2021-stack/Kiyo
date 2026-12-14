package com.kiyo.mobile.room.dialog.pk;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.NickNameView;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import java.io.Serializable;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkInvitedInfoDialog, pkInvitedInfoDialog
 * Key Role Branches:
 *   - L64 [PK Role]: if (homeRoom != null && (aVarV5 = PkInvitedInfoDialog.this.V5()) != null) {
 *   - L78 [PK Role]: if (homeRoom != null && (aVarV5 = PkInvitedInfoDialog.this.V5()) != null) {
 *   - L92 [PK Role]: if (PkInvitedInfoDialog.this.h > 0) {
 *   - L98 [PK Role]: if (PkInvitedInfoDialog.this.h > 0) {
 */

public final class PkInvitedInfoDialog extends BaseCustomDialogFragment {
    private RecycledShapeableImageView b;
    private NickNameView c;
    private DrawableTextView d;
    private TextView e;
    private DrawableTextView f;
    private HomeRoom g;
    private int h = 20;
    private final v i = new v();
    private Handler j = new d(Looper.getMainLooper());
    static final /* synthetic */ j[] l = {u.f(new MutablePropertyReference1Impl(PkInvitedInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a k = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkInvitedInfoDialog a(HomeRoom homeRoom) {
            r.h(homeRoom, "homeRoom");
            PkInvitedInfoDialog pkInvitedInfoDialog = new PkInvitedInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("INVITE_USER", homeRoom);
            pkInvitedInfoDialog.setArguments(bundle);
            return pkInvitedInfoDialog;
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            c9.a aVarV5;
            HomeRoom homeRoom = PkInvitedInfoDialog.this.g;
            if (homeRoom != null && (aVarV5 = PkInvitedInfoDialog.this.V5()) != null) { // [ROLE: PK Role]
                aVarV5.s4(homeRoom);
            }
            PkInvitedInfoDialog.this.dismiss();
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            c9.a aVarV5;
            HomeRoom homeRoom = PkInvitedInfoDialog.this.g;
            if (homeRoom != null && (aVarV5 = PkInvitedInfoDialog.this.V5()) != null) { // [ROLE: PK Role]
                aVarV5.Q0(homeRoom);
            }
            PkInvitedInfoDialog.this.dismiss();
        }
    }

    public static final class d extends Handler {
        d(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            r.h(message, "msg");
            if (PkInvitedInfoDialog.this.h > 0) { // [ROLE: PK Role]
                PkInvitedInfoDialog.this.h--;
                TextView textView = PkInvitedInfoDialog.this.e;
                if (textView != null) {
                    textView.setText(" (" + PkInvitedInfoDialog.this.h + ")");
                }
                if (PkInvitedInfoDialog.this.h > 0) { // [ROLE: PK Role]
                    sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
                PkInvitedInfoDialog.this.h = 0;
                TextView textView2 = PkInvitedInfoDialog.this.e;
                if (textView2 != null) {
                    textView2.setText(" (" + PkInvitedInfoDialog.this.h + ")");
                }
                removeCallbacksAndMessages((Object) null);
                PkInvitedInfoDialog.this.dismiss();
            }
        }
    }

    public final c9.a V5() {
        return (c9.a) this.i.a(this, l[0]);
    }

    private final void W5(c9.a aVar) {
        this.i.b(this, l[0], aVar);
    }

    protected void E5(Bundle bundle) {
        Serializable serializable = bundle != null ? bundle.getSerializable("INVITE_USER") : null;
        this.g = serializable instanceof HomeRoom ? (HomeRoom) serializable : null;
    }

    protected void G5(View view) {
        this.b = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar) : null;
        this.c = view != null ? (NickNameView) view.findViewById(R.id.tv_nick) : null;
        this.d = view != null ? (DrawableTextView) view.findViewById(R.id.btn_reject) : null;
        this.e = view != null ? (TextView) view.findViewById(R.id.tv_reject_time) : null;
        this.f = view != null ? (DrawableTextView) view.findViewById(R.id.tv_connect) : null;
    }

    protected int J5() {
        return R.layout.dialog_layout_pk_invited_info;
    }

    protected int K5() {
        return 17;
    }

    protected void L5() {
        DrawableTextView drawableTextView = this.d;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new b());
        }
        DrawableTextView drawableTextView2 = this.f;
        if (drawableTextView2 != null) {
            drawableTextView2.setOnClickListener(new c());
        }
    }

    protected void O5(Window window) {
        if (window != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void U5(c9.a aVar) {
        W5(aVar);
    }

    protected void initiate() {
        this.h = 20;
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        HomeRoom homeRoom = this.g;
        if (homeRoom != null) {
            NickNameView nickNameView = this.c;
            if (nickNameView != null) {
                nickNameView.setText(homeRoom.getNick());
                nickNameView.setVipGrade(Integer.valueOf(homeRoom.getVipGrade()));
            }
            h.j(this.b, homeRoom.getAvatar(), false, 0, homeRoom.getGender(), 6, (Object) null);
        }
        Handler handler2 = this.j;
        if (handler2 != null) {
            handler2.sendEmptyMessageDelayed(0, 1000L);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(" (" + this.h + ")");
        }
    }

    public void onDestroyView() {
        Handler handler = this.j;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.j = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}