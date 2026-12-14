package com.kiyo.mobile.room.dialog.pk;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.room.dialog.pk.PkMatchingDialog;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import ih.g;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import kotlin.reflect.j;
import of.h;
import qf.c;
import vh.l;

public final class PkMatchingDialog extends BaseCustomDialogFragment {
    private View b;
    private RecycledShapeableImageView c;
    private RecycledShapeableImageView d;
    private DrawableTextView e;
    private final v f = new v();
    private io.reactivex.disposables.b g;
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(PkMatchingDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkMatchingDialog a() {
            return new PkMatchingDialog();
        }

        private a() {
        }
    }

    public static final class b extends c {
        b() {
        }

        public void singleClick(View view) {
            l9.a aVarU5 = PkMatchingDialog.this.U5();
            if (aVarU5 != null) {
                aVarU5.r();
            }
            PkMatchingDialog.this.dismiss();
        }
    }

    public final l9.a U5() {
        return (l9.a) this.f.a(this, i[0]);
    }

    public static final q V5(PkMatchingDialog pkMatchingDialog, RoomEvent roomEvent) {
        if (roomEvent != null) {
            if (roomEvent.getEvent() != 6 && roomEvent.getEvent() != 41 && roomEvent.getEvent() != 1) {
                roomEvent = null;
            }
            if (roomEvent != null) {
                pkMatchingDialog.dismiss();
            }
        }
        return q.a;
    }

    public static final void W5(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void X5(PkMatchingDialog pkMatchingDialog, View view) {
        pkMatchingDialog.dismiss();
    }

    private final void Y5(l9.a aVar) {
        this.f.b(this, i[0], aVar);
    }

    protected void G5(View view) {
        this.b = view != null ? view.findViewById(R.id.blank_close) : null;
        this.e = view != null ? (DrawableTextView) view.findViewById(R.id.dt_cancel) : null;
        this.c = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar_inviter) : null;
        this.d = view != null ? (RecycledShapeableImageView) view.findViewById(R.id.iv_avatar_invitee) : null;
    }

    protected int J5() {
        return R.layout.layout_dialog_pk_matching;
    }

    protected int K5() {
        return 80;
    }

    protected void L5() {
        View view = this.b;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: l9.f
                public final void onClick(View view2) {
                    PkMatchingDialog.X5(this.a, view2);
                }
            });
        }
        DrawableTextView drawableTextView = this.e;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new b());
        }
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

    public final void T5(l9.a aVar) {
        Y5(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    protected void initiate() {
        RoomQueueInfo roomQueueMemberInfoByMicPosition = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(-1);
        if (roomQueueMemberInfoByMicPosition == null) {
            dismiss();
        } else {
            if (roomQueueMemberInfoByMicPosition.mChatRoomMember == null) {
                roomQueueMemberInfoByMicPosition = null;
            }
            if (roomQueueMemberInfoByMicPosition != null) {
                RecycledShapeableImageView recycledShapeableImageView = this.c;
                IMChatRoomMember iMChatRoomMember = roomQueueMemberInfoByMicPosition.mChatRoomMember;
                r.e(iMChatRoomMember);
                String avatar = iMChatRoomMember.getAvatar();
                IMChatRoomMember iMChatRoomMember2 = roomQueueMemberInfoByMicPosition.mChatRoomMember;
                r.e(iMChatRoomMember2);
                h.j(recycledShapeableImageView, avatar, true, 0, iMChatRoomMember2.getGender(), 4, (Object) null);
            } else {
                dismiss();
            }
        }
        RoomQueueInfo roomQueueMemberInfoByMicPosition2 = AvRoomDataManager.get().getRoomQueueMemberInfoByMicPosition(1);
        if (roomQueueMemberInfoByMicPosition2 != null) {
            RoomQueueInfo roomQueueInfo = roomQueueMemberInfoByMicPosition2.mChatRoomMember != null ? roomQueueMemberInfoByMicPosition2 : null;
            if (roomQueueInfo != null) {
                RecycledShapeableImageView recycledShapeableImageView2 = this.d;
                IMChatRoomMember iMChatRoomMember3 = roomQueueInfo.mChatRoomMember;
                r.e(iMChatRoomMember3);
                String avatar2 = iMChatRoomMember3.getAvatar();
                IMChatRoomMember iMChatRoomMember4 = roomQueueInfo.mChatRoomMember;
                r.e(iMChatRoomMember4);
                h.j(recycledShapeableImageView2, avatar2, true, 0, iMChatRoomMember4.getGender(), 4, (Object) null);
                return;
            }
        }
        dismiss();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        r.h(layoutInflater, "inflater");
        PublishSubject chatRoomEventObservable = IMNetEaseManager.get().getChatRoomEventObservable();
        final l lVar = new l() { // from class: l9.d
            public final Object invoke(Object obj) {
                return PkMatchingDialog.V5(this.a, (RoomEvent) obj);
            }
        };
        this.g = chatRoomEventObservable.t(new g() { // from class: l9.e
            public final void accept(Object obj) {
                PkMatchingDialog.W5(lVar, obj);
            }
        });
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public void onDestroyView() {
        io.reactivex.disposables.b bVar = this.g;
        if (bVar != null) {
            if (bVar.isDisposed()) {
                bVar = null;
            }
            if (bVar != null) {
                bVar.dispose();
            }
        }
        this.g = null;
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }
}