package com.kiyo.mobile.room.avroom.dialog.multi;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.dialog.multi.MultiUserInfoDialog;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.LayoutDialogMultiUserInfoBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import of.h;
import vh.l;

@lf.b(MinePresenter.class)
public final class MultiUserInfoDialog extends BaseMvpStatusDialogFragment<rb.b, MinePresenter> implements rb.b {
    private IMChatRoomMember h;
    static final /* synthetic */ j[] l = {u.f(new MutablePropertyReference1Impl(MultiUserInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/multi/MultiUserInfoDialogDelegate;", 0)), u.i(new PropertyReference1Impl(MultiUserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/LayoutDialogMultiUserInfoBinding;", 0))};
    public static final a k = new a(null);
    private int g = -2;
    private final v i = new v();
    private final com.hi.dhl.binding.databind.b j = new com.hi.dhl.binding.databind.b(LayoutDialogMultiUserInfoBinding.class, this, (l) null, 4, (k) null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final MultiUserInfoDialog a(int i, IMChatRoomMember iMChatRoomMember) {
            r.h(iMChatRoomMember, "imChatRoomMember");
            MultiUserInfoDialog multiUserInfoDialog = new MultiUserInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("CHAT_MEMBER_INFO", iMChatRoomMember);
            bundle.putInt("MEMBER_MICRO_POS", i);
            multiUserInfoDialog.setArguments(bundle);
            return multiUserInfoDialog;
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            MultiUserInfoDialog multiUserInfoDialog;
            a8.b bVarX5;
            IMChatRoomMember iMChatRoomMember = MultiUserInfoDialog.this.h;
            if (iMChatRoomMember != null && (bVarX5 = (multiUserInfoDialog = MultiUserInfoDialog.this).X5()) != null) {
                int i = multiUserInfoDialog.g;
                String account = iMChatRoomMember.getAccount();
                r.g(account, "getAccount(...)");
                bVarX5.x4(i, Long.parseLong(account));
            }
            MultiUserInfoDialog.this.dismiss();
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            MultiUserInfoDialog multiUserInfoDialog;
            a8.b bVarX5;
            IMChatRoomMember iMChatRoomMember = MultiUserInfoDialog.this.h;
            if (iMChatRoomMember != null && (bVarX5 = (multiUserInfoDialog = MultiUserInfoDialog.this).X5()) != null) {
                bVarX5.l1(multiUserInfoDialog.g, iMChatRoomMember);
            }
            MultiUserInfoDialog.this.dismiss();
        }
    }

    public static final class d extends qf.c {
        d() {
        }

        public void singleClick(View view) {
            MultiUserInfoDialog multiUserInfoDialog;
            a8.b bVarX5;
            IMChatRoomMember iMChatRoomMember = MultiUserInfoDialog.this.h;
            if (iMChatRoomMember != null && (bVarX5 = (multiUserInfoDialog = MultiUserInfoDialog.this).X5()) != null) {
                bVarX5.B0(multiUserInfoDialog.g, iMChatRoomMember);
            }
            MultiUserInfoDialog.this.dismiss();
        }
    }

    public static final class e extends qf.c {
        e() {
        }

        public void singleClick(View view) {
            MultiUserInfoDialog multiUserInfoDialog;
            a8.b bVarX5;
            IMChatRoomMember iMChatRoomMember = MultiUserInfoDialog.this.h;
            if (iMChatRoomMember != null && (bVarX5 = (multiUserInfoDialog = MultiUserInfoDialog.this).X5()) != null) {
                int i = multiUserInfoDialog.g;
                long longAccount = iMChatRoomMember.getLongAccount();
                String avatar = iMChatRoomMember.getAvatar();
                r.g(avatar, "getAvatar(...)");
                bVarX5.u(i, longAccount, avatar);
            }
            MultiUserInfoDialog.this.dismiss();
        }
    }

    private final LayoutDialogMultiUserInfoBinding W5() {
        return (LayoutDialogMultiUserInfoBinding) this.j.g(this, l[1]);
    }

    public final a8.b X5() {
        return (a8.b) this.i.a(this, l[0]);
    }

    public static final void Y5(MultiUserInfoDialog multiUserInfoDialog, View view) {
        multiUserInfoDialog.dismiss();
    }

    private final void Z5(a8.b bVar) {
        this.i.b(this, l[0], bVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.h = bundle.getParcelable("CHAT_MEMBER_INFO");
        this.g = bundle.getInt("MEMBER_MICRO_POS", -2);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        IMChatRoomMember iMChatRoomMember = this.h;
        if (iMChatRoomMember == null) {
            dismiss();
            return;
        }
        W5().tvNick.setText(iMChatRoomMember.getNick());
        h.i(W5().ivAvatar, iMChatRoomMember.getAvatar(), true, 100, iMChatRoomMember.getGender());
        RoomQueueInfo roomQueueMemberInfoByAccount = AvRoomDataManager.get().getRoomQueueMemberInfoByAccount(iMChatRoomMember.getAccount());
        if (roomQueueMemberInfoByAccount != null) {
            if (roomQueueMemberInfoByAccount.mRoomMicInfo == null || roomQueueMemberInfoByAccount.mChatRoomMember == null) {
                roomQueueMemberInfoByAccount = null;
            }
            if (roomQueueMemberInfoByAccount != null) {
                RoomMicInfo roomMicInfo = roomQueueMemberInfoByAccount.mRoomMicInfo;
                W5().ivMicroState.setImageResource(roomMicInfo.isMicMute() ? R.mipmap.icon_multi_video_sound_off : R.mipmap.icon_multi_video_sound_on);
                W5().tvMicroState.setText(getString(roomMicInfo.isMicMute() ? R.string.no_forbid_mic : R.string.forbid_mic));
                return;
            }
        }
        dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_dialog_multi_user_info;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        W5().blankClose.setOnClickListener(new View.OnClickListener() { // from class: a8.a
            public final void onClick(View view) {
                MultiUserInfoDialog.Y5(this.a, view);
            }
        });
        W5().ivAvatar.setOnClickListener(new b());
        W5().ivMicroState.setOnClickListener(new c());
        W5().ivHangup.setOnClickListener(new d());
        W5().ivGift.setOnClickListener(new e());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void V5(a8.b bVar) {
        Z5(bVar);
    }
}