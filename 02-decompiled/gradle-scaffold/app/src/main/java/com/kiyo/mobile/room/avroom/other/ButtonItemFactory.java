package com.kiyo.mobile.room.avroom.other;

import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.b0;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.im.entity.IMReportResult;
import n9.a;

// Source file: SourceFile
public abstract class ButtonItemFactory {
    private static void A(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1) {
        if (p0 != 0) {
            i p1 = ((BaseMvpActivity) p1).getDialogManager();
            String v0 = ButtonItemFactory.x(R.string.no_again_receiver_back_list, new Object[][0]);
            ButtonItemFactory$3 v1 = new ButtonItemFactory$3(p0);
            p1.x(v0, 1, v1);
        } else {
            LogUtil.d("incomingChatObserver", "无用户信息");
        }
    }

    private static void B() {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        long v0 = ((IAuthCore) v0).getCurrentUid();
        IMNetEaseManager v2 = IMNetEaseManager.get();
        AvRoomDataManager v3 = AvRoomDataManager.get();
        int v0 = v3.getMicPosition(v0, v1);
        v2.downMicroPhoneBySdk(v0, 0);
    }

    private static void C(long p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isOnMic(p0, p1);
        if (v0 != 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            int v2 = v0.getMicPosition(p0, p1);
            AvRoomDataManager v0 = AvRoomDataManager.get();
            RoomInfo v0 = v0.getRoomInfo();
            if (v0 != 0) {
                IMNetEaseManager v1 = IMNetEaseManager.get();
                long v5 = v0.getRoomId();
                v1.kickMicroPhoneBySdk(v2, p0, v4, v5, v6);
            }
        }
    }

    private static void D(String p0) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        ButtonItemFactory$1 v1 = new ButtonItemFactory$1();
        v0.kickMember(p0, v1);
    }

    private static void E(android.content.Context p0, String p1, String p2) {
        i p0 = ((BaseMvpActivity) p0).getDialogManager();
        new Object[][1][0] = p1;
        String p1 = ButtonItemFactory.x(R.string.kit_out_user_room, new Object[][1]);
        c v1 = new c(p2);
        p0.x(p1, 1, v1);
    }

    private static void F(String p0, boolean p1) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        v0.markManager(p0, p1, 0);
    }

    private static void G(n9.a$a p0) {
        p0.onClick();
    }

    private static void H(android.content.Context p0, String p1, n9.a$a p2) {
        i p0 = ((BaseMvpActivity) p0).getDialogManager();
        m v0 = new m(p2);
        p0.x(p1, 1, v0);
    }

    private static void I(n9.a$a p0) {
        p0.onClick();
    }

    private static void J(android.content.Context p0, String p1, n9.a$a p2) {
        i p0 = ((BaseMvpActivity) p0).getDialogManager();
        d v0 = new d(p2);
        p0.x(p1, 1, v0);
    }

    public static void a(long p0, String p1, String p2) {
        ButtonItemFactory.y(p0, p1, p2, p3);
    }

    public static void b(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1) {
        ButtonItemFactory.A(p0, p1);
    }

    public static void c(android.content.Context p0, String p1, String p2) {
        ButtonItemFactory.E(p0, p1, p2);
    }

    public static void d(long p0) {
        ButtonItemFactory.C(p0, p1);
    }

    public static void e(String p0) {
        ButtonItemFactory.D(p0);
    }

    public static void f(android.content.Context p0, String p1, n9.a$a p2) {
        ButtonItemFactory.J(p0, p1, p2);
    }

    public static void g(n9.a$a p0) {
        ButtonItemFactory.G(p0);
    }

    public static void h(n9.a$a p0) {
        ButtonItemFactory.I(p0);
    }

    public static void i(android.content.Context p0, String p1, n9.a$a p2) {
        ButtonItemFactory.H(p0, p1, p2);
    }

    public static void j(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1, long p2, String p3, String p4) {
        ButtonItemFactory.z(p0, p1, p2, p3, p4, p5);
    }

    public static void k(String p0, boolean p1) {
        ButtonItemFactory.F(p0, p1);
    }

    public static void l() {
        ButtonItemFactory.B();
    }

    static String m(int p0, Object[] p1) {
        String p0 = ButtonItemFactory.x(p0, p1);
        return p0;
    }

    public static n9.a n(android.content.Context p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1, boolean p2) {
        if (p2 != 0) {
        } else {
        }
        String p2 = ButtonItemFactory.x(R.string.add_to_room_black_list, new Object[][0]);
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        long v4 = v0.getRoomId();
        String v6 = p1.getAccount();
        new b().<init>(p1, p0, v4, v5, v6, p2);
        a v0 = new a(p2, new b());
        return v0;
    }

    public static n9.a o(android.content.Context p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1, String p2) {
        String v0 = ButtonItemFactory.x(R.string.add_to_personal_black_list, new Object[][0]);
        h v1 = new h(p1, p0);
        a p2 = new a(v0, v1);
        return p2;
    }

    public static n9.a p() {
        String v1 = ButtonItemFactory.x(R.string.down_mic_text, new Object[][0]);
        g v2 = new g();
        a v0 = new a(v1, v2);
        return v0;
    }

    public static n9.a q(boolean p0, n9.a$a p1) {
        if (p0 != 0) {
        } else {
        }
        String p0 = ButtonItemFactory.x(R.string.forbid_mic, new Object[][0]);
        a v0 = new a(p0, p1);
        return v0;
    }

    public static n9.a r(long p0) {
        String v1 = ButtonItemFactory.x(R.string.embrace_down_mic, new Object[][0]);
        f v2 = new f(p0, p1);
        a v0 = new a(v1, v2);
        return v0;
    }

    public static n9.a s(android.content.Context p0, String p1, String p2) {
        String v1 = ButtonItemFactory.x(R.string.kick_out_room, new Object[][0]);
        j v2 = new j(p0, p2, p1);
        a v0 = new a(v1, v2);
        return v0;
    }

    public static n9.a t(String p0, String p1, boolean p2) {
        if (p2 != 0) {
        } else {
        }
        String p0 = ButtonItemFactory.x(R.string.remove_manager, new Object[][0]);
        e v1 = new e(p1, p2);
        a v0 = new a(p0, v1);
        return v0;
    }

    public static n9.a u(boolean p0, n9.a$a p1) {
        if (p0 != 0) {
        } else {
        }
        String p0 = ButtonItemFactory.x(R.string.lock_mic, new Object[][0]);
        a v0 = new a(p0, p1);
        return v0;
    }

    public static n9.a v(android.content.Context p0, int p1, String p2, String p3, n9.a$a p4) {
        l v1 = new l(p0, p3, p4);
        a v0 = new a(p1, p2, v1);
        return v0;
    }

    public static n9.a w(android.content.Context p0, String p1, String p2, n9.a$a p3) {
        i v1 = new i(p0, p2, p3);
        a v0 = new a(p1, v1);
        return v0;
    }

    private static String x(int p0, Object[] p1) {
        String p0 = b0.c(p0, p1);
        return p0;
    }

    private static void y(long p0, String p1, String p2) {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        String v1 = String.valueOf(p0, p1);
        ButtonItemFactory$2 v5 = new ButtonItemFactory$2(p3);
        v0.addRoomBlackList(v1, p2, 1, 1, v5);
    }

    private static void z(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0, android.content.Context p1, long p2, String p3, String p4) {
        if (p0 != 0) {
            i p0 = ((BaseMvpActivity) p1).getDialogManager();
            String p1 = ButtonItemFactory.x(R.string.add_to_black_list_tip, new Object[][0]);
            k v0 = new k(p2, p3, p4, p5);
            p0.x(p1, 1, v0);
        } else {
            LogUtil.d("incomingChatObserver", "无用户信息");
        }
    }

    // === Inner / Anonymous Class: ButtonItemFactory$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Ljava/lang/Object;>;>;
    class ButtonItemFactory$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        ButtonItemFactory$1() {
            super();
        }

        public void onError(Exception p0) {
            ToastUtils.r(R.string.room_network_anomaly);
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            boolean v0 = p0.isSuccess();
            if (v0 != 0) {
                ToastUtils.r(R.string.kicked_user_out_room_tips);
            } else {
                String p0 = R.string.kicked_user_out_room_tips.getErrmsg();
                ToastUtils.s(p0);
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: ButtonItemFactory$2 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/im/entity/IMReportResult<Ljava/lang/Object;>;>;
    class ButtonItemFactory$2 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final String a;

        ButtonItemFactory$2(String p0) {
            this.a = p0;
            super();
        }

        public void onError(Exception p0) {
            new Object[][1][0] = this.a;
            String p0 = ButtonItemFactory.m(R.string.is_can_not_enter_room, new Object[][1]);
            ToastUtils.s(p0);
        }

        public void onResponse(com.tongdaxing.xchat_framework.im.entity.IMReportResult p0) {
            boolean v0 = p0.isSuccess();
            if (v0 != 0) {
                ToastUtils.r(R.string.add_to_room_black_list_success);
            } else {
                StringBuilder v0 = new StringBuilder();
                int v1 = R.string.add_to_room_black_list_success.getErrno();
                v0.append(v1);
                v0.append(" : ");
                String p0 = R.string.add_to_room_black_list_success.getErrmsg();
                v0.append(p0);
                String p0 = v0.toString();
                ToastUtils.s(p0);
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((IMReportResult) p0));
        }

    }

    // === Inner / Anonymous Class: ButtonItemFactory$3 ===
    // Source file: SourceFile
    class ButtonItemFactory$3 extends com.tongdaxing.erban.libcommon.widget.dialog.i$b {
        final com.tongdaxing.xchat_core.bean.IMChatRoomMember a;

        ButtonItemFactory$3(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
            this.a = p0;
            super();
        }

        public void a() {
            IMNetEaseManager v0 = IMNetEaseManager.get();
            String v1 = this.a.getAccount();
            ButtonItemFactory$3$1 v2 = new ButtonItemFactory$3$1(this);
            v0.addUserBlackList(v1, v2);
        }

    }

    // === Inner / Anonymous Class: ButtonItemFactory$3$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/HttpRequestCallBack<Ljava/lang/Object;>;
    class ButtonItemFactory$3$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.HttpRequestCallBack {
        final com.kiyo.mobile.room.avroom.other.ButtonItemFactory$3 a;

        ButtonItemFactory$3$1(com.kiyo.mobile.room.avroom.other.ButtonItemFactory$3 p0) {
            this.a = p0;
            super();
        }

        public void onFailure(int p0, String p1) {
            StringBuilder v0 = new StringBuilder();
            v0.append(p0);
            v0.append(p1);
            String p0 = v0.toString();
            ToastUtils.s(p0);
        }

        public void onSuccess(String p0, Object p1) {
            ToastUtils.r(R.string.ad_to_personal_black_list_success);
        }

    }
}
