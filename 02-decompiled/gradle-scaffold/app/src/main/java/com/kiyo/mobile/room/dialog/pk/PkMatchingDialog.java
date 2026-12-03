package com.kiyo.mobile.room.dialog.pk;

import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import h9.h;
import io.reactivex.disposables.b;
import io.reactivex.processors.PublishProcessor;
import j9.c;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import kotlin.v;
import mb.l;
import wa.e;

// Source file: SourceFile
public final class PkMatchingDialog extends com.kiyo.mobile.base.fragment.BaseCustomDialogFragment {
    public static final com.kiyo.mobile.room.dialog.pk.PkMatchingDialog$a g;
    static final kotlin.reflect.j[] h;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView b;
    private com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView c;
    private com.juxiao.androidx.widget.DrawableTextView d;
    private final com.tongdaxing.erban.libcommon.ext.n e;
    private io.reactivex.disposables.b f;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(PkMatchingDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/pk/PkConnectWaitViewDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        PkMatchingDialog.h = new j[][1];
        PkMatchingDialog$a v0 = new PkMatchingDialog$a(0);
        PkMatchingDialog.g = v0;
    }

    public PkMatchingDialog() {
        super();
        n v0 = new n();
        this.e = v0;
    }

    public static void a4(mb.l p0, Object p1) {
        PkMatchingDialog.e4(p0, p1);
    }

    public static final com.kiyo.mobile.room.dialog.pk.a b4(com.kiyo.mobile.room.dialog.pk.PkMatchingDialog p0) {
        a p0 = p0.d4();
        return p0;
    }

    private final com.kiyo.mobile.room.dialog.pk.a d4() {
        Object v0 = this.e.a(this, PkMatchingDialog.h[0]);
        return ((a) v0);
    }

    private static final void e4(mb.l p0, Object p1) {
        t.f(p0, "$tmp0");
        p0.invoke(p1);
    }

    private final void f4(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.e.b(this, PkMatchingDialog.h[0], p0);
    }

    protected void R3(android.view.View p0) {
        if (p0 != 0) {
            View v1 = p0.findViewById(R.id.dt_cancel);
        } else {
        }
        this.d = 0;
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
        return R.layout.layout_dialog_pk_matching;
    }

    protected int V3() {
        return 80;
    }

    protected void W3() {
        if (this.d != 0) {
            PkMatchingDialog$b v1 = new PkMatchingDialog$b(this);
            this.d.setOnClickListener(v1);
        }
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

    public final void c4(com.kiyo.mobile.room.dialog.pk.a p0) {
        this.f4(p0);
    }

    protected void initiate() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(-1);
        if (v0 != 0) {
            if (v0.mChatRoomMember != 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                t.c(0.mChatRoomMember);
                String v5 = 0.mChatRoomMember.getAvatar();
                t.c(0.mChatRoomMember);
                int v8 = 0.mChatRoomMember.getGender();
                h.h(this.b, v5, 1, 0, v8, 4, 0);
            } else {
            }
            if (0 == 0) {
                this.dismiss();
            }
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomQueueInfo v0 = v0.getRoomQueueMemberInfoByMicPosition(1);
            if (v0 != 0) {
                if (v0.mChatRoomMember != 0) {
                }
                if (1 != 0) {
                } else {
                }
                if (0 != 0) {
                    t.c(0.mChatRoomMember);
                    String v5 = 0.mChatRoomMember.getAvatar();
                    t.c(0.mChatRoomMember);
                    int v8 = 0.mChatRoomMember.getGender();
                    h.h(this.c, v5, 1, 0, v8, 4, 0);
                }
            }
            if (v.a == 0) {
                this.dismiss();
            }
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        t.f(p0, "inflater");
        IMNetEaseManager v0 = IMNetEaseManager.get();
        PublishProcessor v0 = v0.getChatRoomEventObservable();
        PkMatchingDialog$onCreateView$1 v1 = new PkMatchingDialog$onCreateView$1(this);
        c v2 = new c(v1);
        b v0 = v0.m(v2);
        this.f = v0;
        View p0 = this.onCreateView(p0, p1, p2);
        return p0;
    }

    public void onDestroyView() {
        if (this.f != 0) {
            boolean v2 = this.f.isDisposed();
            if (v2 == 0) {
            } else {
            }
            if (0 != 0) {
                0.dispose();
            }
        }
        this.f = 0;
        this.onDestroyView();
    }

    // === Inner / Anonymous Class: PkMatchingDialog$a ===
    // Source file: SourceFile
    public final class PkMatchingDialog$a {
        private PkMatchingDialog$a() {
            super();
        }

        public PkMatchingDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.pk.PkMatchingDialog a() {
            PkMatchingDialog v0 = new PkMatchingDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: PkMatchingDialog$b ===
    // Source file: SourceFile
    public final class PkMatchingDialog$b extends j9.c {
        final com.kiyo.mobile.room.dialog.pk.PkMatchingDialog a;

        PkMatchingDialog$b(com.kiyo.mobile.room.dialog.pk.PkMatchingDialog p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            a p0 = PkMatchingDialog.b4(this.a);
            if (p0 != 0) {
                p0.q();
            }
            this.a.dismiss();
        }

    }
}
