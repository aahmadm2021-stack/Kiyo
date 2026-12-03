package com.kiyo.mobile.room.avroom.fragment.base;

import a7.a;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseCustomDialogFragment;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.presenter.redpackage.a;
import com.kiyo.mobile.room.avroom.activity.redpackage.RoomLuckyBagRecordActivity;
import com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog;
import com.kiyo.mobile.room.avroom.dialog.message.MessageImagePreviewDialog;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.other.SoftKeyBoardManager;
import com.kiyo.mobile.room.avroom.other.a;
import com.kiyo.mobile.room.avroom.other.n;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.avroom.widget.bottom.a;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView;
import com.kiyo.mobile.room.avroom.widget.game.LudoGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.m;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.dialog.RoomHourRankListDialog;
import com.kiyo.mobile.room.dialog.RoomHourRankRuleDialog;
import com.kiyo.mobile.room.dialog.UserInfoDialog;
import com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog;
import com.kiyo.mobile.room.dialog.level.RoomLevelInfoDialog;
import com.kiyo.mobile.room.dialog.level.RoomLevelTaskDialog;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDetailDialog;
import com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog;
import com.kiyo.mobile.room.dialog.packet.RoomLuckyBagDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog;
import com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog;
import com.kiyo.mobile.room.egg.PlantBeansDialog;
import com.kiyo.mobile.room.gift.dialog.LackOfCandyDialog;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.base.a;
import com.kiyo.mobile.ui.me.user.activity.ShareToFansActivity;
import com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity;
import com.kiyo.mobile.ui.rank.activity.RankingChatListActivity;
import com.kiyo.mobile.ui.rank.activity.VideoRankListActivity;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.web.dialog.WebViewStatusDialog;
import com.kiyo.mobile.ui.widget.dialog.j;
import com.kiyo.mobile.ui.widget.dialog.k;
import com.luck.picture.lib.entity.LocalMedia;
import com.netease.nim.uikit.ait.AitBlock;
import com.netease.nim.uikit.common.ui.dialog.EasyAlertDialogHelper;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack;
import com.tongdaxing.erban.libcommon.widget.dialog.CommonSelectPopupDialog;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.ChatRoomMessage;
import com.tongdaxing.xchat_core.bean.CheckImageInfo;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.RoomMicInfo;
import com.tongdaxing.xchat_core.bean.RoomQueueInfo;
import com.tongdaxing.xchat_core.bean.UserExperienceUpdateInfo;
import com.tongdaxing.xchat_core.bean.barrage.BarrageInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.gift.IGiftCore;
import com.tongdaxing.xchat_core.bean.im.IMCustomAttachment;
import com.tongdaxing.xchat_core.bean.im.RoomTurntableAttachment;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo;
import com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.constant.Dimens;
import com.tongdaxing.xchat_core.file.IFileCore;
import com.tongdaxing.xchat_core.manager.log.RoomEvent;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.manager.room.IMNetEaseManager;
import com.tongdaxing.xchat_core.manager.rtc.RtcEngineManager;
import com.tongdaxing.xchat_core.manager.socket.ReUsedSocketFactory;
import com.tongdaxing.xchat_core.photo.IPhotoCore;
import com.tongdaxing.xchat_core.share.IShareCore;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.utils.SaveToAlbumUtil;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.coremanager.IBaseCore;
import com.tongdaxing.xchat_framework.util.util.ChatUtil;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.json.Json;
import h9.h;
import j6.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import m9.a;
import n9.a;
import x5.a;
import z4.b;

// Source file: SourceFile
// Generic Signature: <V::Lcom/kiyo/mobile/room/presenter/base/b;P:Lcom/kiyo/mobile/room/presenter/base/BaseRoomDetailPresenter<TV;>;>Lcom/kiyo/mobile/base/fragment/BaseMvpFragment<TV;TP;>;Lcom/kiyo/mobile/room/presenter/base/b;Lcom/kiyo/mobile/ui/widget/dialog/l;Lcom/kiyo/mobile/room/avroom/widget/msg/k;Lcom/kiyo/mobile/room/avroom/widget/enter/c;Lcom/kiyo/mobile/room/gift/widget/c;Lx6/e;Lcom/kiyo/mobile/room/dialog/p;Lcom/kiyo/mobile/room/avroom/widget/lucky/k;Lcom/kiyo/mobile/room/avroom/dialog/game/a;Lx6/j;Lcom/kiyo/mobile/room/dialog/r;Lcom/kiyo/mobile/room/avroom/widget/redpackage/e;Lcom/kiyo/mobile/room/dialog/g;Lcom/kiyo/mobile/room/dialog/h;Lcom/tongdaxing/xchat_core/listener/SkipRoomInterceptorDelegate;Lcom/kiyo/mobile/room/avroom/widget/bottom/b;Lcom/kiyo/mobile/room/avroom/other/r;Lcom/kiyo/mobile/room/avroom/other/o;Lcom/kiyo/mobile/room/avroom/widget/msg/d;Lcom/kiyo/mobile/room/avroom/widget/dialog/k;Lcom/kiyo/mobile/room/avroom/widget/game/a;Lcom/kiyo/mobile/room/avroom/widget/game/h;Lt6/a;Lw6/c;Lw6/j;Lcom/kiyo/mobile/room/avroom/widget/turntable/c;Lcom/kiyo/mobile/room/dialog/turntable/k;Lcom/kiyo/mobile/room/dialog/turntable/q;Lcom/kiyo/mobile/room/dialog/turntable/w;
public abstract class BaseRoomDetailFragment extends com.kiyo.mobile.base.fragment.BaseMvpFragment implements com.kiyo.mobile.room.presenter.base.b, com.kiyo.mobile.ui.widget.dialog.l, com.kiyo.mobile.room.avroom.widget.msg.k, com.kiyo.mobile.room.avroom.widget.enter.c, com.kiyo.mobile.room.gift.widget.c, x6.e, com.kiyo.mobile.room.dialog.p, com.kiyo.mobile.room.avroom.widget.lucky.k, com.kiyo.mobile.room.avroom.dialog.game.a, x6.j, com.kiyo.mobile.room.dialog.r, com.kiyo.mobile.room.avroom.widget.redpackage.e, com.kiyo.mobile.room.dialog.g, com.kiyo.mobile.room.dialog.h, com.tongdaxing.xchat_core.listener.SkipRoomInterceptorDelegate, com.kiyo.mobile.room.avroom.widget.bottom.b, com.kiyo.mobile.room.avroom.other.r, com.kiyo.mobile.room.avroom.other.o, com.kiyo.mobile.room.avroom.widget.msg.d, com.kiyo.mobile.room.avroom.widget.dialog.k, com.kiyo.mobile.room.avroom.widget.game.a, com.kiyo.mobile.room.avroom.widget.game.h, t6.a, w6.c, w6.j, com.kiyo.mobile.room.avroom.widget.turntable.c, com.kiyo.mobile.room.dialog.turntable.k, com.kiyo.mobile.room.dialog.turntable.q, com.kiyo.mobile.room.dialog.turntable.w {
    private x5.a a;
    private com.kiyo.mobile.room.avroom.dialog.game.RoomGameFuncDialog b;
    protected androidx.fragment.app.DialogFragment c;
    protected long d;
    protected int e;
    private com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails f;
    private com.kiyo.mobile.room.dialog.turntable.TurntableCreateDialog g;
    private com.kiyo.mobile.room.dialog.turntable.TurntableGameDialog h;
    private com.kiyo.mobile.room.dialog.turntable.TurntableWinDialog i;
    private com.kiyo.mobile.room.dialog.turntable.TurntableOutDialog j;
    private com.tongdaxing.erban.libcommon.permission.PermissionActivity$a k;
    private a7.a l;
    private com.kiyo.mobile.room.dialog.packet.LuckyBagReceiveDialog m;
    private j6.b n;

    public BaseRoomDetailFragment() {
        super();
        this.b = 0;
        this.c = 0;
        this.l = 0;
    }

    public static void A4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.X5(p1, p2);
    }

    private void A5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 2);
    }

    private void A6() {
        RoomHourRankRuleDialog v0 = RoomHourRankRuleDialog.d4();
        v0.b4(this);
        this.showDialogFragment(v0);
    }

    public static void B4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.T5(p1, p2, p3);
    }

    private void B5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 1);
    }

    public static void C4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1, com.google.android.material.bottomsheet.BottomSheetDialogFragment p2, String p3) {
        p0.l5(p1, p2, p3, p4);
    }

    private void C5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 4);
    }

    public static void D4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.S5(p1, p2);
    }

    private void D5(long p0) {
        this.L4(p0, p1);
    }

    public static void E4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.V5(p1, p2);
    }

    private void E5(boolean p0, long p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).k0((p0 ^ 1), p1, p2);
    }

    static void F4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, java.util.List p1, long p2, boolean p3, boolean p4) {
        p0.h5(p1, p2, p3, p4, p5);
    }

    private void F5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).p0(p0, p1, 1, 1);
    }

    static void G4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, android.graphics.Bitmap p1) {
        p0.l6(p1);
    }

    private void G5(long p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.add_to_black_list_tip);
        j0 v2 = new j0(this, p0, p1);
        v0.x(v1, 1, v2);
    }

    static android.content.Context H4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        return p0.mContext;
    }

    private void H5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).p0(p0, p1, 1, 0);
    }

    private void I5(long p0) {
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.add_to_personal_black_list_has_no_enter_room);
        i0 v2 = new i0(this, p0, p1);
        v0.x(v1, 1, v2);
    }

    private void I6() {
        boolean v0 = this.h.S3();
        if (v0 != 0) {
            FragmentActivity v0 = this.getActivity();
            boolean v0 = UIUtils.checkActivityValid(v0);
            if (v0 != 0) {
                this.h.r4();
            }
        }
    }

    private void J5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).r0(1, p0, p1);
    }

    private void K5(boolean p0, long p1) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).r0(0, p1, p2);
        } else {
            i p0 = this.getDialogManager();
            String v0 = this.getString(R.string.add_to_personal_black_list_has_no_chat);
            c0 v1 = new c0(this, p1, p2);
            p0.x(v0, 1, v1);
        }
    }

    private void K6(com.tongdaxing.xchat_core.bean.im.RoomTurntableAttachment p0) {
        TurntableDetails v0 = p0.getTurntableDetails();
        try {
            int p0 = p0.getFirst();
            switch (p0) {
                case 100022: /* branch -> @0x70 */ break;
                case 100023: /* branch -> @0x58 */ break;
                case 100024: /* branch -> @0x4d */ break;
                case 100025: /* branch -> @0x49 */ break;
                case 100026: /* branch -> @0x25 */ break;
                case 100027: /* branch -> @0xc */ break;
            }
            boolean p0 = this.h.S3();
            if (p0 != 0) {
                FragmentActivity p0 = this.getActivity();
                boolean p0 = UIUtils.checkActivityValid(p0);
                if (p0 != 0) {
                    this.L6(v0);
                }
            }
            this.O0();
            boolean p0 = this.h.S3();
            if (p0 != 0) {
                FragmentActivity p0 = this.getActivity();
                boolean p0 = UIUtils.checkActivityValid(p0);
                if (p0 != 0) {
                    String v1 = v0.getNick();
                    String v2 = v0.getAvatar();
                    long v3 = v0.getUid();
                    this.h.i4(v1, v2, v3, v4);
                    this.O0();
                    this.I6();
                    TurntableFloatView p0 = this.g5();
                    p0.setupTurntableFloatView(v0);
                    if (this.h != 0) {
                        boolean p0 = this.h.S3();
                        if (p0 != 0) {
                            this.c1(v0);
                        } else {
                            this.f = v0;
                            TurntableFloatView p0 = this.g5();
                            p0.setupTurntableFloatView(v0);
                            this.c1(v0);
                        }
                    }
                    catch (Exception e) {
                        return;
                    }
                }
            }
        }
    }

    private void L4(long p0) {
        g0 v1 = new g0(this, p0, p1);
        BottomSheetDialogFragment p0 = CommonSelectPopupDialog.h.b(v1);
        this.c = p0;
        this.showDialogFragment(p0);
    }

    private void L5() {
        WalletActivity.a2(this.mContext);
    }

    private void L6(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        boolean v0 = this.i5();
        if (v0 != 0) {
            return;
        }
        if (this.i == 0) {
            TurntableWinDialog p0 = TurntableWinDialog.g4(p0);
            this.i = p0;
            p0.d4(this);
        } else {
            this.i.h4(p0);
        }
        boolean p0 = this.i.S3();
        if (p0 == 0) {
            FragmentActivity p0 = this.getActivity();
            boolean p0 = UIUtils.checkActivityValid(p0);
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                this.i.l4(v0);
            }
        }
    }

    private void M4(java.util.List p0, long p1, boolean p2) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        new BaseRoomDetailFragment$1().<init>(this, p0, p1, v5, p3);
        ((BaseRoomDetailPresenter) v0).v(p1, p2, new BaseRoomDetailFragment$1());
    }

    private void M5(int p0, long p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).z(p0, p1, p2, 1);
    }

    private void N4() {
        View v0 = this.U4();
        if (v0 == 0) {
            return;
        }
        View v0 = this.U4();
        w v1 = new w(this);
        v0.setOnClickListener(v1);
        View v0 = this.U4();
        boolean v1 = DemoCache.getRoomGameState();
        c.o(v0, v1);
    }

    private void N5(int p0, long p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).z(p0, p1, p2, 2);
    }

    private void O4() {
        if (this.m != 0) {
            this.m.c4(0);
            this.m.dismiss();
            this.m = 0;
        }
    }

    private void O5(int p0, long p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).z(p0, p1, p2, 3);
    }

    public static void P3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.s5(p1, p2);
    }

    private void P5(int p0, long p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).z(p0, p1, p2, 4);
    }

    public static void Q3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.D5(p1, p2);
    }

    private void Q5() {
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        ((IPhotoCore) v0).pickFromCamera(this.mContext, this.TAG);
    }

    public static void R3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        p0.L5();
    }

    private void R5() {
        IBaseCore v0 = CoreManager.getCore(IPhotoCore.class);
        ((IPhotoCore) v0).pickFromGallery(this.mContext, this.TAG);
    }

    public static void S3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.u5(p1, p2);
    }

    private void S5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).r0(1, p0, p1);
    }

    public static void T3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.q5(p1, p2);
    }

    private void T5(boolean p0, long p1) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).r0(0, p1, p2);
        } else {
            i p0 = this.getDialogManager();
            String v0 = this.getString(R.string.add_to_personal_black_list_has_no_chat);
            e0 v1 = new e0(this, p1, p2);
            p0.x(v0, 1, v1);
        }
    }

    public static void U3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, int p1, long p2) {
        p0.O5(p1, p2, p3);
    }

    private void U5(long p0) {
        this.x6(1, p0, p1);
    }

    public static void V3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, android.content.DialogInterface p1) {
        p0.j5(p1);
    }

    private void V5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 2);
    }

    public static void W3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.C5(p1, p2);
    }

    private void W5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 1);
    }

    public static void X3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.J5(p1, p2);
    }

    private void X5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).i0(p0, p1, 4);
    }

    public static void Y3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, int p1, long p2) {
        p0.N5(p1, p2, p3);
    }

    private void Y5(long p0) {
        this.L4(p0, p1);
    }

    public static void Z3(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.E5(p1, p2, p3);
    }

    public static void a4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.r5(p1, p2, p3);
    }

    public static void b4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        p0.R5();
    }

    public static void c4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.x5(p1, p2);
    }

    public static void d4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.Y5(p1, p2);
    }

    public static void e4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        p0.n5();
    }

    public static void f4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, android.content.DialogInterface p1) {
        p0.k5(p1);
    }

    public static void g4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.F5(p1, p2);
    }

    public static void h4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.H5(p1, p2);
    }

    private void h5(java.util.List p0, long p1, boolean p2, boolean p3) {
        if (p4 != 0) {
        } else {
        }
        String v0 = this.getString(R.string.room_mute_chat);
        if (p3 != 0) {
        } else {
        }
        String v1 = this.getString(R.string.add_to_personal_black_list);
        AbstractMvpPresenter v2 = this.getMvpPresenter();
        boolean v2 = ((BaseRoomDetailPresenter) v2).g0();
        if (v2 != 0) {
            String v3 = this.getString(R.string.kick_out_room);
            t v4 = new t(this, p1, p2);
            a v2 = new a(v3, v4);
            p0.add(v2);
            u v3 = new u(this, p1, p2, p4);
            a v2 = new a(v0, v3);
            p0.add(v2);
            AbstractMvpPresenter p4 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p4).d0(p1, p2);
            v v0 = new v(this, p3, p1, p2);
            a p4 = new a(v1, v0);
            p0.add(p4);
        } else {
            AbstractMvpPresenter p4 = this.getMvpPresenter();
            boolean p4 = ((BaseRoomDetailPresenter) p4).e0();
            if (p4 != 0) {
                x v0 = new x(this, p3, p1, p2);
                a p4 = new a(v1, v0);
                p0.add(p4);
            }
        }
        String p4 = this.getString(R.string.report_user);
        y v0 = new y(this, p1, p2);
        a p3 = new a(p4, v0);
        p0.add(p3);
        i p1 = this.getDialogManager();
        String p2 = this.getString(R.string.cancel);
        p1.p(p0, p2);
    }

    public static void i4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.A5(p1, p2);
    }

    private boolean i5() {
        FragmentActivity v0 = this.getActivity();
        if (v0 != 0) {
            FragmentActivity v0 = this.requireActivity();
            boolean v0 = v0.isFinishing();
            if (v0 != 0) {
            } else {
            } else {
            }
            return 1;
        }
    }

    public static void j4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1, boolean p2) {
        p0.p5(p1, p2, p3);
    }

    private void j5(android.content.DialogInterface p0) {
        this.b = 0;
    }

    public static void k4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.o5(p1, p2);
    }

    private void k5(android.content.DialogInterface p0) {
        this.l = 0;
    }

    public static void l4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        p0.Q5();
    }

    private void l5(long p0, com.google.android.material.bottomsheet.BottomSheetDialogFragment p1, String p2) {
        i p2 = this.getDialogManager();
        p2.y();
        AbstractMvpPresenter p2 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) p2).t(p0, p1, p3);
    }

    private void l6(android.graphics.Bitmap p0) {
        if (Build$VERSION.SDK_INT < 33) {
            if (this.k == 0) {
                BaseRoomDetailFragment$b v0 = new BaseRoomDetailFragment$b(this, p0);
                this.k = v0;
            }
            String[] v0 = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
            this.checkPermission(this.k, R.string.ask_camera, v0);
        } else {
            boolean p0 = SaveToAlbumUtil.saveBitmap(this.mContext, this.k);
            if (p0 != 0) {
                ToastUtils.u(R.string.picture_save_to);
            } else {
                ToastUtils.u(R.string.picture_save_fail);
            }
        }
    }

    public static void m4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1, int p2, String p3) {
        p0.v5(p1, p2, p3, p4);
    }

    private void m5(android.view.View p0) {
        this.K4();
    }

    private void m6(boolean p0) {
        a v0 = this.S4();
        v0.setInputMsgBtnEnable(p0);
    }

    public static void n4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.y5(p1, p2, p3);
    }

    private void n5() {
        this.P4();
    }

    public static void o4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.U5(p1, p2);
    }

    private void o5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).l0(p0, p1);
    }

    public static void p4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
        p0.w5();
    }

    private void p5(long p0, boolean p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        StringBuilder v1 = new StringBuilder();
        v1.append(p0, p1);
        v1.append("");
        String p0 = v1.toString();
        ((BaseRoomDetailPresenter) v0).m0(p0, (p2 ^ 1));
    }

    public static void q4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.I5(p1, p2);
    }

    private void q5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).p0(p0, p1, 1, 1);
    }

    private void q6(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        IMChatRoomMember v0 = p0.getChatRoomMember();
        if (v0 != 0) {
            BarrageInfo v1 = new BarrageInfo();
            String p0 = p0.getBarrageMsg();
            v1.setMessage(p0);
            String p0 = v0.getAvatar();
            v1.setAvatar(p0);
            String p0 = v0.getNick();
            v1.setName(p0);
            GiftLazyView p0 = this.W4();
            p0.m(v1);
        }
    }

    public static void r4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.z5(p1, p2);
    }

    private void r5(boolean p0, long p1) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).p0(p1, p2, 0, 1);
        } else {
            i p0 = this.getDialogManager();
            String v1 = this.getString(R.string.add_to_personal_black_list_has_no_chat);
            k0 v2 = new k0(this, p1, p2);
            p0.x(v1, 1, v2);
        }
    }

    public static void s4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, int p1, long p2) {
        p0.P5(p1, p2, p3);
    }

    private void s5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).p0(p0, p1, 1, 1);
    }

    public static void t4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.B5(p1, p2);
    }

    private void t5(boolean p0, long p1) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).p0(p1, p2, 0, 1);
        } else {
            i p0 = this.getDialogManager();
            String v1 = this.getString(R.string.add_to_personal_black_list_has_no_enter_room);
            f0 v2 = new f0(this, p1, p2);
            p0.x(v1, 1, v2);
        }
    }

    public static void u4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.K5(p1, p2, p3);
    }

    private void u5(long p0) {
        this.x6(1, p0, p1);
    }

    private void u6() {
        RoomLuckyBagDialog v0 = RoomLuckyBagDialog.k4();
        v0.e4(this);
        this.showDialogFragment(v0);
    }

    public static void v4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.G5(p1, p2);
    }

    private void v5(long p0, int p1, String p2) {
        p.k(this.mContext, p0, p1, p2, p3);
    }

    private void v6(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        if (this.m != 0) {
            return;
        }
        LuckyBagReceiveDialog p0 = LuckyBagReceiveDialog.f4(p0);
        this.m = p0;
        p0.c4(this);
        this.showDialogFragment(this.m);
    }

    public static void w4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, int p1, long p2) {
        p0.M5(p1, p2, p3);
    }

    private void w5() {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        RoomInfo v1 = ((BaseRoomDetailPresenter) v1).H();
        long v1 = v1.getRoomId();
        ((BaseRoomDetailPresenter) v0).h0(v1, v2);
    }

    public static void x4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, android.view.View p1) {
        p0.m5(p1);
    }

    private void x5(long p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).r0(1, p0, p1);
    }

    public static void y4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, boolean p1, long p2) {
        p0.t5(p1, p2, p3);
    }

    private void y5(boolean p0, long p1) {
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).r0(0, p1, p2);
        } else {
            i p0 = this.getDialogManager();
            String v0 = this.getString(R.string.add_to_personal_black_list_has_no_chat);
            d0 v1 = new d0(this, p1, p2);
            p0.x(v0, 1, v1);
        }
    }

    public static void z4(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, long p1) {
        p0.W5(p1, p2);
    }

    private void z5(long p0) {
        this.x6(1, p0, p1);
    }

    public void A0(int p0) {
        if (p0 != 0) {
            if (p0 != 1) {
                if (p0 != 2) {
                    if (p0 != 3) {
                    } else {
                        this.j6();
                        this.k6();
                        this.F6();
                        this.t6();
                    }
                }
            }
        }
    }

    public void A3() {
        this.t6();
    }

    public void B6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            return;
        }
        b.c("click_room_card");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        RoomInfo v1 = v1.getRoomInfo();
        long v1 = v1.getRoomId();
        ((BaseRoomDetailPresenter) v0).O(v1, v2);
    }

    public void C0() {
        a.q(this);
    }

    public void C2() {
        k.a(this);
    }

    public void C6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        if (v0 == 0) {
            return;
        }
        AvRoomDataManager v0 = AvRoomDataManager.get();
        RoomInfo v0 = v0.getRoomInfo();
        long v0 = v0.getRoomId();
        RoomLevelTaskDialog v0 = RoomLevelTaskDialog.l4(v0, v1);
        v0.g4(this);
        this.showDialogFragment(v0);
    }

    public void D() {
        boolean v0 = ChatUtil.checkBanned();
        if (v0 != 0) {
            return;
        }
        InputMsgView v0 = this.X4();
        v0.setVisibility(0);
        InputMsgView v0 = this.X4();
        v0.setInputText("");
        InputMsgView v0 = this.X4();
        v0.t();
    }

    public void D0() {
        this.O0();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).V();
    }

    public void D2() {
        if (this.a != 0) {
            this.a.i();
        }
    }

    public abstract void D6();

    public void E0() {
        this.k6();
    }

    public void E1(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        String p0 = p0.getAccount();
        int p0 = Integer.parseInt(p0);
        this.G6(((long) p0), v1);
    }

    public void E6() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.take_pic_upload);
        q v3 = new q(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.local_album);
        r v3 = new r(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v1.p(v0, v2);
    }

    public void F(String p0, String p1, boolean p2) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        long v7 = v0.getRoomId();
        ((BaseRoomDetailPresenter) v0).s(p0, p1, p2, this.d, v6, v7, v8);
    }

    public void F1() {
        RtcEngineManager v0 = RtcEngineManager.get();
        RtcEngineManager v1 = RtcEngineManager.get();
        boolean v1 = v1.isRemoteMute();
        v0.setRemoteMute((v1 ^ 1));
        this.h6();
    }

    public void F3(int p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.turntable_join_tips);
        Integer p0 = Integer.valueOf(p0);
        new Object[][1][0] = p0;
        String p0 = String.format(v1, new Object[][1]);
        a0 v1 = new a0(this);
        v0.x(p0, 1, v1);
    }

    public void F6() {
        j v0 = new j(this.mContext, 0);
        v0.i(this);
        FragmentActivity v1 = this.getActivity();
        boolean v1 = UIUtils.checkActivityValid(v1);
        if (v1 != 0) {
            v0.show();
        }
    }

    public void G6(long p0) {
        UserInfoDialog p0 = UserInfoDialog.s4(p0, p1);
        p0.k4(this);
        this.showDialogFragment(p0);
    }

    public void H() {
        this.A6();
    }

    public void H1() {
        PlantBeansDialog v0 = PlantBeansDialog.m4();
        this.showDialogFragment(v0);
    }

    public void H6(long p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v1).w(p0, p1, p2, v0);
    }

    public void I1() {
        this.z6();
    }

    public void I2() {
        this.r6();
    }

    protected void I4() {
        LogUtil.i(this.TAG, "appOnBackground");
    }

    public void J() {
        ShareToFansActivity.C1(this.mContext);
    }

    public void J0(boolean p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        if (p0 != 0) {
            i p0 = this.getDialogManager();
            p0.y();
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).D();
        } else {
            long v1 = v0.getUid();
            int v0 = v0.getRoomType();
            String v0 = BaseUrl.LUCKY_POUND_RULE(v1, v2, v0);
            CommonWebViewActivity.start(this.mContext, v0);
        }
    }

    public void J2() {
        boolean v0 = ReUsedSocketFactory.isDisConnect();
        if (v0 != 0) {
            String v0 = this.getString(R.string.network_bad);
            this.toast(v0);
            return;
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomQueueInfo v0 = ((BaseRoomDetailPresenter) v0).K();
        if (v0 != 0) {
            if (v0.mRoomMicInfo == 0) {
            } else {
                boolean v0 = v0.mRoomMicInfo.isMicMute();
                if (v0 == 0) {
                    AbstractMvpPresenter v0 = this.getMvpPresenter();
                    boolean v0 = ((BaseRoomDetailPresenter) v0).Z();
                    if (v0 == 0) {
                        LogUtil.i("room_log ---> IM", "switchMicroMuteStatus -- ");
                        AbstractMvpPresenter v0 = this.getMvpPresenter();
                        ((BaseRoomDetailPresenter) v0).C0();
                        this.f6("onOpenMicBtnClick");
                    }
                }
            }
        }
    }

    protected void J4() {
        LogUtil.i(this.TAG, "appOnForeground");
    }

    public void J6() {
        IMNetEaseManager v0 = IMNetEaseManager.get();
        k v1 = new k(this);
        v0.subscribeChatRoomEventObservable(v1, this);
    }

    public void K1() {
        b.c("click_room_task");
        this.C6();
    }

    public void K4() {
        if (this.b == 0) {
            RoomGameFuncDialog v0 = new RoomGameFuncDialog(this.mContext);
            this.b = v0;
            v0.b(this);
            b0 v1 = new b0(this);
            this.b.setOnDismissListener(v1);
        }
        boolean v0 = this.b.isShowing();
        if (v0 == 0) {
            FragmentActivity v0 = this.getActivity();
            boolean v0 = UIUtils.checkActivityValid(v0);
            if (v0 != 0) {
                this.b.show();
            }
        }
    }

    public void L0(java.util.List p0) {
        RoomBannerViewPager v0 = this.R4();
        Lifecycle v1 = this.getLifecycle();
        v0.O(v1, p0);
    }

    public void M(com.tongdaxing.xchat_core.bean.room.pk.ContributeInfo p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        n.c(this, p0, p1);
    }

    public void M0(com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo p0) {
        a.h(this, p0);
    }

    public void M1(int p0) {
        n.g(this, p0);
    }

    public void N(com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo p0) {
        a.g(this, p0);
    }

    public void N1(String p0, String p1) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).A(p0, p1, 1);
    }

    public void O0() {
        TurntableFloatView v0 = this.g5();
        v0.setupTurntableFloatView(0);
        if (this.h != 0) {
            this.h.dismiss();
            this.h = 0;
        }
        this.f = 0;
    }

    public void P1() {
        LudoGameView v0 = this.b5();
        if (v0 != 0) {
            LudoGameFloatView v0 = this.a5();
            if (v0 != 0) {
                boolean v0 = this.checkActivityValid();
                if (v0 == 0) {
                } else {
                    LudoGameFloatView v0 = this.a5();
                    LudoGameView v1 = this.b5();
                    boolean v1 = v1.x();
                    LudoGameView v2 = this.b5();
                    String v2 = v2.getLudoGameUrl();
                    v0.h(v1, v2);
                }
            }
        }
    }

    public void P4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AbstractMvpPresenter v3 = this.getMvpPresenter();
        RoomInfo v3 = ((BaseRoomDetailPresenter) v3).H();
        long v3 = v3.getRoomId();
        ((BaseRoomDetailPresenter) v0).y(this.d, v2, v3, v4);
    }

    protected abstract void Q4();

    public void R2(long p0) {
        this.G6(p0, p1);
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4();

    public void S1() {
        LackOfCandyDialog v0 = LackOfCandyDialog.V3();
        this.showDialogFragment(v0);
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.bottom.a S4();

    public void T(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).W(p0);
    }

    public void T0(int p0) {
        InputMsgView v0 = this.X4();
        if (v0 != 0) {
            v0.q(p0);
        }
        MessageView v0 = this.c5();
        if (v0 != 0) {
            v0.i(p0);
        }
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4();

    public void U(com.tongdaxing.xchat_core.bean.room.level.RoomLevelInfo p0) {
        RoomLevelInfoDialog p0 = RoomLevelInfoDialog.i4(p0);
        p0.c4(this);
        this.showDialogFragment(p0);
    }

    protected abstract android.view.View U4();

    protected abstract com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4();

    public void W1() {
        if (this.f != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
            if (v0 != 0) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                RoomInfo v1 = ((BaseRoomDetailPresenter) v1).H();
                long v1 = v1.getRoomId();
                ((BaseRoomDetailPresenter) v0).U(v1, v2);
                this.c1(this.f);
            }
        }
    }

    public void W2(long p0, boolean p1) {
        if (p2 != 0) {
        } else {
        }
        String v0 = this.getString(R.string.add_to_personal_black_list);
        ArrayList v1 = new ArrayList();
        AbstractMvpPresenter v2 = this.getMvpPresenter();
        boolean v2 = ((BaseRoomDetailPresenter) v2).g0();
        if (v2 != 0) {
            this.M4(v1, p0, p1, p2);
        } else {
            h0 v3 = new h0(this, p2, p0, p1);
            a v2 = new a(v0, v3);
            v1.add(v2);
            String v0 = this.getString(R.string.report_user);
            l0 v2 = new l0(this, p0, p1);
            a p2 = new a(v0, v2);
            v1.add(p2);
            AbstractMvpPresenter p2 = this.getMvpPresenter();
            boolean p2 = ((BaseRoomDetailPresenter) p2).isOuterTube();
            if (p2 != 0) {
                String v0 = this.getString(R.string.official_reset_nick);
                String v2 = this.getString(R.string.official_reset_nick_tip);
                m0 v3 = new m0(this, p0, p1);
                a p2 = ButtonItemFactory.w(this.mContext, v0, v2, v3);
                v1.add(p2);
                String v0 = this.getString(R.string.official_reset_avater);
                String v2 = this.getString(R.string.official_reset_avater_tip);
                n0 v3 = new n0(this, p0, p1);
                a p2 = ButtonItemFactory.w(this.mContext, v0, v2, v3);
                v1.add(p2);
                String v0 = this.getString(R.string.official_reset_user_desc);
                String v2 = this.getString(R.string.official_reset_user_desc_tip);
                o0 v3 = new o0(this, p0, p1);
                a p2 = ButtonItemFactory.w(this.mContext, v0, v2, v3);
                v1.add(p2);
                String v0 = this.getString(R.string.user_block);
                p0 v2 = new p0(this, p0, p1);
                a p2 = new a(v0, v2);
                v1.add(p2);
            }
            i p0 = this.getDialogManager();
            String p1 = this.getString(R.string.cancel);
            p0.p(v1, p1);
        }
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4();

    protected abstract com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4();

    public void Y2(String p0) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).B(p0);
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4();

    public void Z1(com.tongdaxing.xchat_core.bean.room.LuckyPoundGiftInfo p0) {
        if (this.n == 0) {
            b v0 = new b(this.mContext);
            this.n = v0;
        }
        this.n.d(p0);
        boolean p0 = this.n.isShowing();
        if (p0 == 0) {
            FragmentActivity p0 = this.getActivity();
            boolean p0 = UIUtils.checkActivityValid(p0);
            if (p0 != 0) {
                this.n.show();
            }
        }
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4();

    public abstract boolean Z5();

    public void a0(int p0, com.tongdaxing.xchat_core.bean.IMChatRoomMember p1) {
        n.a(this, p0, p1);
    }

    public void a2() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        AbstractMvpPresenter v3 = this.getMvpPresenter();
        RoomInfo v3 = ((BaseRoomDetailPresenter) v3).H();
        long v3 = v3.getRoomId();
        ((BaseRoomDetailPresenter) v0).B0(this.d, v2, v3, v4);
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameFloatView a5() {
        return 0;
    }

    public void a6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        TurntableFloatView v0 = this.g5();
        if (v0 != 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            long v1 = p0.getRoomId();
            ((BaseRoomDetailPresenter) v0).U(v1, v2);
        }
    }

    public void b(long p0) {
        this.G6(p0, p1);
    }

    public void b3(int p0) {
        n.f(this, p0);
    }

    protected com.kiyo.mobile.room.avroom.widget.game.LudoGameView b5() {
        return 0;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        this.i6(p0);
        this.d6();
        IBaseCore v0 = CoreManager.getCore(IGiftCore.class);
        ((IGiftCore) v0).updateGiftInfo();
        a v0 = new a();
        this.a = v0;
        InputMsgView v0 = this.X4();
        v0.l(this.a);
        InputMsgView v1 = this.X4();
        this.a.b(v1);
        a v0 = this.S4();
        v0.n();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).j0();
        LuckyPoundView v0 = this.Z4();
        v0.setupLuckyPoundView(p0);
        m p0 = this.d5();
        p0.a(this);
        this.f6("onRoomEnter");
        AvRoomDataManager p0 = AvRoomDataManager.get();
        p0.bindSkipRoomInterceptorDelegate(this);
    }

    public void c1(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        this.u2(p0);
    }

    public void c3(String p0, boolean p1) {
        WebViewStatusDialog p0 = WebViewStatusDialog.h4(p0, p1);
        this.showDialogFragment(p0);
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.msg.MessageView c5();

    public void c6(com.tongdaxing.xchat_core.manager.log.RoomEvent p0) {
        if (p0 != 0) {
            int v0 = p0.getEvent();
            if (v0 != 0) {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                if (v0 == 0) {
                } else {
                    int v0 = p0.getEvent();
                    if (v0 != 4) {
                        if (v0 != 5) {
                            if (v0 != 6) {
                                if (v0 != 7) {
                                if (v0 != 34) {
                                if (v0 == 41) { /* -> :cond_1af */ }
                                if (v0 == 53) { /* -> :cond_182 */ }
                                if (v0 == 68) { /* -> :cond_16b */ }
                                if (v0 == 72) { /* -> :cond_166 */ }
                                if (v0 == 96) { /* -> :cond_161 */ }
                                if (v0 == 102) { /* -> :cond_148 */ }
                                if (v0 == 120) { /* -> :cond_137 */ }
                                if (v0 == 82) { /* -> :cond_11d */ }
                                if (v0 == 83) { /* -> :cond_104 */ }
                                if (v0 == 88) { /* -> :cond_ff */ }
                                if (v0 == 89) { /* -> :cond_fa */ }
                                if (v0 == 126) { /* -> :cond_d5 */ }
                                if (v0 == 127) { /* -> :cond_aa */ }
                                switch (v0) {
                                    case 9: /* branch -> @0x201 */ break;
                                    case 10: /* branch -> @0xa1 */ break;
                                    case 11: /* branch -> @0x63 */ break;
                                    case 12: /* branch -> @0x63 */ break;
                                }
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                if (v0 == 0) { /* -> :cond_273 */ }
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                String v1 = p0.getAccount();
                                boolean v0 = ((BaseRoomDetailPresenter) v0).isMyself(v1);
                                if (v0 == 0) { /* -> :cond_273 */ }
                                int v0 = p0.getEvent();
                                if (v0 != 11) { /* -> :cond_88 */ }
                                this.toast(R.string.set_room_manager);
                                int p0 = R.string.set_room_manager.getEvent();
                                if (p0 != 12) { /* -> :cond_96 */ }
                                this.toast(R.string.remove_room_manager);
                                this.g6(-2);
                                this.e6();
                                this.x2();
                                RoomInfo p0 = R.string.remove_room_manager.getRoomInfo();
                                this.i6(p0);
                                TurntableFloatView p0 = this.g5();
                                if (p0 == 0) { /* -> :cond_273 */ }
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                RoomInfo p0 = ((BaseRoomDetailPresenter) p0).H();
                                if (p0 == 0) { /* -> :cond_273 */ }
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
                                long v0 = v0.getRoomId();
                                ((BaseRoomDetailPresenter) p0).U(v0, 11);
                                ChatRoomMessage v0 = ((BaseRoomDetailPresenter) p0).getChatRoomMessage();
                                if (v0 == 0) { /* -> :cond_f9 */ }
                                ChatRoomMessage v0 = ((BaseRoomDetailPresenter) p0).getChatRoomMessage();
                                IMCustomAttachment v0 = v0.getAttachment();
                                if (v0 != 0) { /* -> :cond_e6 */ }
                                ChatRoomMessage p0 = ((BaseRoomDetailPresenter) p0).getChatRoomMessage();
                                IMCustomAttachment p0 = p0.getAttachment();
                                if ((p0 instanceof RoomTurntableAttachment) == 0) { /* -> :cond_273 */ }
                                this.K6(((RoomTurntableAttachment) p0));
                                return;
                                this.I4();
                                this.J4();
                                int v0 = ((RoomTurntableAttachment) p0).getPublicChatSwitch();
                                if (v0 != 0) { /* -> :cond_10b */ }
                                this.m6(1);
                                int p0 = ((RoomTurntableAttachment) p0).getPublicChatSwitch();
                                if (p0 != 1) { /* -> :cond_273 */ }
                                InputMsgView p0 = this.X4();
                                p0.n();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                UserExperienceUpdateInfo p0 = p0.getUserExperienceUpdateInfo();
                                ((BaseRoomDetailPresenter) v0).z0(p0);
                                IBaseCore p0 = CoreManager.getCore(IUserCore.class);
                                ((IUserCore) p0).updateCurrentUserInfo();
                                String v0 = ((IUserCore) p0).getRoomId();
                                String p0 = ((IUserCore) p0).getAccount();
                                RoomContributeListDialog p0 = RoomContributeListDialog.u4(v0, p0);
                                this.showDialogFragment(p0);
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                if (p0 == 0) { /* -> :cond_273 */ }
                                LogUtil.i("room_log ---> IM", "exit room -- RTC_FAIL_EXIT");
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((BaseRoomDetailPresenter) p0).E(0);
                                this.finish();
                                this.p6();
                                this.q6(((BaseRoomDetailPresenter) p0));
                                Context v5 = this.getContext();
                                String v7 = ((BaseRoomDetailPresenter) p0).getReason_msg();
                                String v8 = this.getString(R.string.confirm);
                                EasyAlertDialogHelper.showOneButtonDiolag(v5, 0, v7, v8, 1, 0);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                String v1 = R.string.confirm.getAccount();
                                boolean v0 = ((BaseRoomDetailPresenter) v0).isMyself(v1);
                                if (v0 == 0) { /* -> :cond_273 */ }
                                boolean v0 = R.string.confirm.isBanSendMsg();
                                if (v0 == 0) { /* -> :cond_19c */ }
                                this.toast(R.string.you_have_been_unbanned);
                                AvRoomDataManager v0 = AvRoomDataManager.get();
                                boolean p0 = R.string.confirm.isBanSendMsg();
                                v0.setBanSendMsg(p0);
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                ((BaseRoomDetailPresenter) p0).u();
                                this.g6(0);
                                this.f6("ROOM_RECONNECT");
                                TurntableFloatView p0 = this.g5();
                                if (p0 == 0) { /* -> :cond_273 */ }
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                RoomInfo p0 = ((BaseRoomDetailPresenter) p0).H();
                                if (p0 == 0) { /* -> :cond_273 */ }
                                AbstractMvpPresenter p0 = this.getMvpPresenter();
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
                                long v0 = v0.getRoomId();
                                ((BaseRoomDetailPresenter) p0).U(v0, v1);
                                } else {
                                ComingMsgView p0 = this.T4();
                                p0.d();
                                int p0 = p0.getMicPosition();
                                this.g6(p0);
                                this.f6("MIC_QUEUE_STATE_CHANGE");
                                this.e6();
                                this.g6(0);
                                i v0 = this.getDialogManager();
                                String v1 = this.getString(R.string.tip_tips);
                                String v6 = this.getString(R.string.embrace_on_mic);
                                v0.s(v1, v6, v5, 0);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
                                StringBuilder v1 = new StringBuilder();
                                v1.append("do invite up mic -- micPosition : ");
                                int v4 = "MIC_QUEUE_STATE_CHANGE".getMicPosition();
                                v1.append(v4);
                                v1.append(" ; roomType : ");
                                if (v0 != 0) { /* -> :cond_240 */ }
                                int v2 = v0.getRoomType();
                                v1.append(v2);
                                v1.append(" ; roomId : ");
                                if (v0 != 0) { /* -> :cond_251 */ }
                                long v6 = v0.getRoomId();
                                v1.append(v6, v7);
                                String v0 = v1.toString();
                                LogUtil.i("room_log ---> IM", v0);
                                AbstractMvpPresenter v0 = this.getMvpPresenter();
                                int p0 = "MIC_QUEUE_STATE_CHANGE".getMicPosition();
                                ((BaseRoomDetailPresenter) v0).q0(p0, v5);
                                this.toast(R.string.kick_mic);
                                }
                                return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void checkImagesResult(String p0, com.tongdaxing.xchat_core.bean.CheckImageInfo p1) {
        int v0 = p1.getSuggestion();
        if (v0 == 0) {
            IMNetEaseManager p1 = IMNetEaseManager.get();
            p1.sendImageMsg(p0);
        } else {
            String p0 = p1.getErrmsg();
            boolean p0 = StringUtils.isNotEmpty(p0);
            if (p0 != 0) {
                String p0 = p1.getErrmsg();
                this.toast(p0);
            } else {
                this.toast(R.string.check_image_error);
            }
        }
        i p0 = this.getDialogManager();
        p0.e();
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        return 0;
    }

    public void d() {
        b.c("click_room_Progress_bar");
        this.C6();
    }

    public void d0(int p0) {
        n.d(this, p0);
    }

    public void d2(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        boolean v0 = p0.isHadGrab();
        if (v0 != 0) {
            RoomLuckyBagRecordActivity.f2(this.mContext, p0);
        } else {
            this.v6(p0);
        }
    }

    public void d3() {
        a.m(this);
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.micro.m d5();

    protected void d6() {
        return;
    }

    public void e1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((BaseRoomDetailPresenter) v0).g0();
        if (v0 == 0) {
            AbstractMvpPresenter v0 = this.getMvpPresenter();
            boolean v0 = ((BaseRoomDetailPresenter) v0).e0();
            if (v0 != 0) {
            } else {
                String v0 = this.getString(R.string.home_truntable_tip);
                this.toast(v0);
            } else {
                AbstractMvpPresenter v0 = this.getMvpPresenter();
                ((BaseRoomDetailPresenter) v0).V();
            }
        }
    }

    public void e3(boolean p0, String p1) {
        if (this.a != 0) {
            AitBlock v0 = this.a.d();
        } else {
        }
        if (p0 != 0) {
            if (0 != 0) {
                String p0 = this.getString(R.string.barrage_not_support_ait_msg);
                this.toast(p0);
                return;
            }
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).v0(p1);
            InputMsgView p0 = this.X4();
            p0.o();
        } else {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).y0(p1, 0);
            InputMsgView p0 = this.X4();
            p0.setInputText("");
        }
        if (this.a != 0) {
            this.a.i();
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        return 0;
    }

    public void e6() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        boolean v0 = ((BaseRoomDetailPresenter) v0).b0();
        if (v0 != 0) {
            a v0 = this.S4();
            v0.q();
        } else {
            a v0 = this.S4();
            v0.p();
        }
        this.f6("refreshBottomView");
        this.h6();
    }

    public void f() {
        WebViewStatusDialog v0 = WebViewStatusDialog.g4(BaseUrl.GAME_TURNTABLE_RANK);
        this.showDialogFragment(v0);
    }

    public void f0() {
        a.j(this);
    }

    public void f1(com.tongdaxing.xchat_core.bean.gift.GiftInfo p0, java.util.List p1, long p2, int p3, long p4, long p5, long p6) {
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.isMultiVideoRoom();
        if (v1 != 0) {
            AvRoomDataManager v1 = AvRoomDataManager.get();
            boolean v1 = v1.isOnMic(p2, v5);
            if (v1 != 0) {
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                int v3 = p0.getGiftId();
                ((BaseRoomDetailPresenter) v1).x0(v3, p2, v5, p1, p4, p5, v9, p7, v11, p9, v13);
            } else {
                String v1 = this.getString(R.string.current_user_down_mic);
                this.toast(v1);
                GiftPagerSelector v1 = this.V4();
                v1.q();
                AbstractMvpPresenter v1 = this.getMvpPresenter();
                int v3 = p0.getGiftId();
                ((BaseRoomDetailPresenter) v1).x0(v3, p2, v5, p1, p4, p5, v9, p7, v11, p9, v13);
            }
        }
    }

    protected abstract com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5();

    public void f6(String p0) {
        StringBuilder v0 = new StringBuilder();
        v0.append("refreshMicBtnStatus : ");
        v0.append(p0);
        String p0 = v0.toString();
        LogUtil.i("room_log ---> IM", p0);
        a p0 = this.S4();
        p0.o();
    }

    public void g(String p0) {
        CommonWebViewActivity.start(this.mContext, p0);
    }

    public void g0() {
        WebViewStatusDialog v0 = WebViewStatusDialog.g4(BaseUrl.GAME_TURNTABLE_RULE);
        this.showDialogFragment(v0);
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        return 0;
    }

    public void g6(int p0) {
        m v0 = this.d5();
        v0.b(p0);
    }

    public void h() {
        if (this.c != 0) {
            boolean v0 = this.c.isAdded();
            if (v0 != 0) {
                this.c.dismissAllowingStateLoss();
            }
        }
    }

    public void h0() {
        i v0 = this.getDialogManager();
        v0.e();
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.no_money_tip);
        a v2 = new a(this);
        v0.x(v1, 1, v2);
    }

    public void h6() {
        a v0 = this.S4();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((BaseRoomDetailPresenter) v1).c0();
        v0.setRemoteMuteOpen((v1 ^ 1));
    }

    public void i(java.util.List p0, int p1) {
        MessageImagePreviewDialog p0 = MessageImagePreviewDialog.o4(p0, p1);
        BaseRoomDetailFragment$a p1 = new BaseRoomDetailFragment$a(this);
        p0.j4(p1);
        this.showDialogFragment(p0);
    }

    public void i0(com.tongdaxing.xchat_core.bean.RoomMemberComeInfo p0) {
        try {
            GiftLazyView v0 = this.W4();
            v0.s(p0, 0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void i2() {
        ShareToFriendsActivity.C1(this.mContext);
    }

    public void i3() {
        CommonWebViewActivity.start(this.mContext, BaseUrl.LOTTERY_LUCKY);
    }

    protected void i6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        this.e6();
    }

    public void initiate() {
        LogUtil.d("room_log ---> IM", "initiate -------- ");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((BaseRoomDetailPresenter) v0).u0(0);
        this.J6();
    }

    public void intercept(long p0, int p1, String p2) {
        StringBuilder v1 = new StringBuilder();
        v1.append("SkipRoomInterceptor --> roomUid : ");
        v1.append(p0, p1);
        v1.append(" ; roomType : ");
        v1.append(p2);
        v1.append(" ; avatar : ");
        v1.append(p3);
        String v1 = v1.toString();
        LogUtil.d(this.TAG, v1);
        i v0 = this.getDialogManager();
        String v1 = this.getString(R.string.sure_to_leave_room);
        new l().<init>(this, p0, v5, p2, p3);
        v0.x(v1, 1, new l());
    }

    public void j0(int p0) {
        n.b(this, p0);
    }

    protected void j6() {
        return;
    }

    public void k1(com.tongdaxing.xchat_core.bean.user.UserInfo p0) {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isBanSendMsg();
        if (v0 != 0) {
            String p0 = this.getString(R.string.you_have_been_muted);
            this.toast(p0);
            return;
        }
        InputMsgView v0 = this.X4();
        int v0 = v0.getVisibility();
        if (v0 == 8) {
            boolean v0 = ChatUtil.checkBanned();
            if (v0 != 0) {
                return;
            }
            InputMsgView v0 = this.X4();
            v0.setVisibility(0);
            InputMsgView v0 = this.X4();
            v0.s();
            InputMsgView v0 = this.X4();
            v0.t();
            if (this.a != 0) {
                long v1 = p0.getUid();
                String v1 = String.valueOf(v1, v2);
                String p0 = p0.getNick();
                this.a.f(v1, p0);
            }
        }
    }

    public void k3() {
        this.D6();
    }

    protected void k6() {
        return;
    }

    public void l1(long p0) {
        this.G6(p0, p1);
    }

    public void n2() {
        this.O4();
    }

    public void n3(com.tongdaxing.xchat_core.share.PlatformName p0) {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        IBaseCore v1 = CoreManager.getCore(IShareCore.class);
        long v5 = v0.getUid();
        int v7 = v0.getType();
        ((IShareCore) v1).shareRoom(this, p0, v5, v6, v7);
    }

    protected void n6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0, androidx.appcompat.widget.AppCompatImageView p1) {
        String v0 = p0.getBackPicUrl();
        boolean v0 = StringUtils.isNotEmpty(v0);
        if (v0 != 0) {
            boolean v0 = p0.isVideoRoom();
            if (v0 != 0) {
            } else {
            }
            String p0 = p0.getBackPicUrl();
            h.d(p1, p0, Dimens.HD_360_W, Dimens.HD_640_H, R.mipmap.bg_room_audio_default);
        } else {
            int p0 = a.a();
            Integer p0 = Integer.valueOf(p0);
            h.t(p1, p0);
        }
    }

    public void o1(long p0) {
        this.s6(p0, p1);
    }

    public void o2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableCreateInfo p0) {
        boolean v0 = this.i5();
        if (v0 != 0) {
            return;
        }
        if (this.g == 0) {
            TurntableCreateDialog p0 = TurntableCreateDialog.r4(p0);
            this.g = p0;
            p0.k4(this);
        }
        this.showDialogFragment(this.g);
    }

    public void o3() {
        this.u6();
    }

    public void o6() {
        AvRoomDataManager v0 = AvRoomDataManager.get();
        boolean v0 = v0.isRoomOwner();
        AvRoomDataManager v1 = AvRoomDataManager.get();
        boolean v1 = v1.isVideoRoom(this.e);
        String v0 = BaseUrl.getAnchorStarTask(v0, v1, this.d, v3);
        WebViewStatusDialog v0 = WebViewStatusDialog.g4(v0);
        this.showDialogFragment(v0);
    }

    public android.view.View onCreateView(android.view.LayoutInflater p0, android.view.ViewGroup p1, android.os.Bundle p2) {
        View p0 = this.onCreateView(p0, p1, p2);
        return p0;
    }

    public void onDestroy() {
        this.onDestroy();
    }

    public void onDestroyView() {
        this.onDestroyView();
    }

    public void onFindViews() {
        this.Q4();
    }

    public void onGetRoomLuckyDetailListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGrabRoomLuckyBagAlreadyReceived() {
        this.O4();
        LuckyBagFloatView v0 = this.Y4();
        v0.H();
    }

    public void onGrabRoomLuckyBagReset() {
        if (this.m != 0) {
            this.m.g4();
        }
    }

    public void onGrabRoomLuckyBagResult(int p0) {
        this.O4();
        LuckyBagFloatView v0 = this.Y4();
        LuckyBagInfo v0 = v0.getLuckyBagInfo();
        if (v0 == 0) {
            return;
        }
        LuckyBagReceiveDetailDialog p0 = LuckyBagReceiveDetailDialog.c4(v0, p0);
        this.showDialogFragment(p0);
        LuckyBagFloatView p0 = this.Y4();
        p0.H();
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 == 0) {
            return;
        }
        long v0 = p0.getLong("ROOM_UID", 0, v2);
        this.d = v0;
        int p0 = p0.getInt("ROOM_TYPE", 0);
        this.e = p0;
    }

    public void onInitRoomLuckyBagResult(com.tongdaxing.xchat_core.bean.room.lucky.LuckyBagInfo p0) {
        LuckyBagFloatView v0 = this.Y4();
        v0.setupLuckyBagFloatView(p0);
    }

    public void onPause() {
        this.onPause();
        MessageView v0 = this.c5();
        if (v0 != 0) {
            v0.l();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public void onPhotoCancel(String p0) {
        return;
    }

    // Signature: (Ljava/lang/String;Ljava/util/ArrayList<Lcom/luck/picture/lib/entity/LocalMedia;>;)V
    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/photo/IPhotoCoreClient;")
    public void onPhotoResult(String p0, java.util.ArrayList p1) {
        boolean p0 = p0.equals(this.TAG);
        if (p0 == 0) {
            return;
        }
        boolean p0 = p1.isEmpty();
        if (p0 == 0) {
            int p0 = p1.size();
            if (p0 != 0) {
                Object v0 = p1.get(0);
                if (v0 == 0) {
                } else {
                    Object p0 = p1.get(0);
                    String p1 = ((LocalMedia) p0).getPath();
                    String v0 = ((LocalMedia) p0).getAvailablePath();
                    String v1 = ((LocalMedia) p0).getPath();
                    boolean v1 = v0.equals(v1);
                    if (v1 != 0) {
                        String v0 = ((LocalMedia) p0).getRealPath();
                        boolean v0 = StringUtils.isNotEmpty(v0);
                        if (v0 != 0) {
                            String p1 = ((LocalMedia) p0).getRealPath();
                        }
                        i p0 = this.getDialogManager();
                        p0.y();
                        IBaseCore p0 = CoreManager.getCore(IFileCore.class);
                        File v0 = new File(v0);
                        ((IFileCore) p0).upload(v0, this.TAG);
                        String p0 = this.getString(R.string.picker_image_error);
                        this.toast(p0);
                    }
                }
            }
        }
    }

    public void onResume() {
        this.onResume();
        GiftLazyView v0 = this.W4();
        v0.setLiveState(0, v2);
        MessageView v0 = this.c5();
        if (v0 != 0) {
            v0.n();
        }
    }

    public void onSetListener() {
        InputMsgView v0 = this.X4();
        v0.m(this);
        MessageView v0 = this.c5();
        v0.f(this);
        ComingMsgView v0 = this.T4();
        v0.c(this);
        a v0 = this.S4();
        v0.l(this);
        LuckyPoundView v0 = this.Z4();
        v0.v(this);
        FragmentActivity v0 = this.getActivity();
        SoftKeyBoardManager.d(v0, this);
        LuckyBagFloatView v0 = this.Y4();
        v0.u(this);
        LudoGameView v0 = this.b5();
        v0.r(this);
        LudoGameFloatView v0 = this.a5();
        v0.a(this);
        RoomLevelTaskFloatView v0 = this.e5();
        v0.k(this);
        TurntableFloatView v0 = this.g5();
        v0.k(this);
    }

    public void onStop() {
        this.onStop();
        GiftLazyView v0 = this.W4();
        v0.setLiveState(1, v2);
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public void onUpload(String p0, String p1) {
        boolean p0 = p0.equals(this.TAG);
        if (p0 == 0) {
            return;
        }
        boolean p0 = StringUtils.isNotEmpty(p1);
        if (p0 != 0) {
            AbstractMvpPresenter p0 = this.getMvpPresenter();
            ((BaseRoomDetailPresenter) p0).checkImages(p1);
        } else {
            i p0 = this.getDialogManager();
            p0.e();
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/file/IFileCoreClient;")
    public void onUploadFail(String p0) {
        boolean p0 = p0.equals(this.TAG);
        if (p0 == 0) {
            return;
        }
        String p0 = this.getString(R.string.upload_failed);
        this.toast(p0);
        i p0 = this.getDialogManager();
        p0.e();
    }

    public void onViewCreated(android.view.View p0, android.os.Bundle p1) {
        this.onViewCreated(p0, p1);
        this.N4();
    }

    public void p1() {
        if (this.f != 0) {
            List v0 = this.f.getParticipate();
            boolean v0 = a.b(v0);
            if (v0 != 0) {
                i v0 = this.getDialogManager();
                String v1 = this.getString(R.string.turntable_close_tips);
                int v4 = this.f.getPeople();
                Integer v4 = Integer.valueOf(v4);
                new Object[][1][0] = v4;
                String v1 = String.format(v1, new Object[][1]);
                z v3 = new z(this);
                v0.x(v1, 1, v3);
            } else {
                this.P4();
            }
        }
    }

    public void p3() {
        LudoGameView v0 = this.b5();
        if (v0 != 0) {
            boolean v0 = this.checkActivityValid();
            if (v0 == 0) {
            } else {
                LudoGameView v0 = this.b5();
                v0.s(1);
            }
        }
    }

    public void p6() {
        RoomMissionUpdateView v0 = this.f5();
        v0.G();
    }

    public void q1(String p0, String p1) {
        boolean v0 = this.i5();
        if (v0 != 0) {
            return;
        }
        if (this.j == 0) {
            TurntableOutDialog p0 = TurntableOutDialog.d4(p0, p1);
            this.j = p0;
        } else {
            this.j.e4(p0, p1);
        }
        boolean p0 = this.j.S3();
        if (p0 == 0) {
            FragmentActivity p0 = this.getActivity();
            boolean p0 = UIUtils.checkActivityValid(p0);
            if (p0 != 0) {
                FragmentManager p1 = this.getChildFragmentManager();
                this.j.h4(p1);
            }
        }
    }

    public void q3(int p0) {
        InputMsgView v0 = this.X4();
        if (v0 != 0) {
            v0.p(p0);
        }
        MessageView v0 = this.c5();
        if (v0 != 0) {
            v0.h(p0);
        }
    }

    public void r0(String p0) {
        GiftLazyView v0 = this.W4();
        v0.r(p0);
    }

    public void r1(int p0) {
        n.e(this, p0);
    }

    protected void r6() {
        return;
    }

    public void s2(long p0, boolean p1, com.tongdaxing.xchat_core.bean.user.UserInfo p2) {
        if (p2 != 0) {
        } else {
        }
        String v0 = this.getString(R.string.add_to_personal_black_list);
        ArrayList v1 = new ArrayList();
        AbstractMvpPresenter v2 = this.getMvpPresenter();
        boolean v2 = ((BaseRoomDetailPresenter) v2).g0();
        if (v2 != 0) {
            AbstractMvpPresenter p2 = this.getMvpPresenter();
            boolean p2 = ((BaseRoomDetailPresenter) p2).d0(p0, p1);
            if (p2 != 0) {
            } else {
            }
            String v2 = this.getString(R.string.set_team_admin);
            q0 v4 = new q0(this, p2, p0, p1);
            a v0 = new a(v2, v4);
            v1.add(v0);
            String v0 = this.getString(R.string.add_to_room_black_list);
            b v2 = new b(this, p0, p1);
            a p2 = new a(v0, v2);
            v1.add(p2);
            long v2 = p3.getUid();
            String v0 = String.valueOf(v2, R.string.add_to_room_black_list);
            String p3 = p3.getNick();
            a p2 = ButtonItemFactory.s(this.mContext, v0, p3);
            v1.add(p2);
        } else {
            AbstractMvpPresenter v2 = this.getMvpPresenter();
            boolean v2 = ((BaseRoomDetailPresenter) v2).e0();
            if (v2 != 0) {
                AbstractMvpPresenter v2 = this.getMvpPresenter();
                boolean v2 = ((BaseRoomDetailPresenter) v2).f0(p0, p1);
                if (v2 == 0) {
                    AbstractMvpPresenter v2 = this.getMvpPresenter();
                    boolean v2 = ((BaseRoomDetailPresenter) v2).d0(p0, p1);
                    if (v2 == 0) {
                        long v4 = p3.getUid();
                        String v4 = String.valueOf(v4, v5);
                        String p3 = p3.getNick();
                        a p3 = ButtonItemFactory.s(this.mContext, v4, p3);
                        v1.add(p3);
                        String v2 = this.getString(R.string.add_to_room_black_list);
                        c v3 = new c(this, p0, p1);
                        a p3 = new a(v2, v3);
                        v1.add(p3);
                    }
                }
                d v2 = new d(this, p2, p0, p1);
                a p3 = new a(v0, v2);
                v1.add(p3);
            } else {
                e v2 = new e(this, p2, p0, p1);
                a p3 = new a(v0, v2);
                v1.add(p3);
            }
        }
        String p3 = this.getString(R.string.report_user);
        f v0 = new f(this, p0, p1);
        a p2 = new a(p3, v0);
        v1.add(p2);
        AbstractMvpPresenter p2 = this.getMvpPresenter();
        boolean p2 = ((BaseRoomDetailPresenter) p2).isOuterTube();
        if (p2 != 0) {
            String p3 = this.getString(R.string.official_reset_nick);
            String v0 = this.getString(R.string.official_reset_nick_tip);
            g v2 = new g(this, p0, p1);
            a p2 = ButtonItemFactory.w(this.mContext, p3, v0, v2);
            v1.add(p2);
            String p3 = this.getString(R.string.official_reset_avater);
            String v0 = this.getString(R.string.official_reset_avater_tip);
            h v2 = new h(this, p0, p1);
            a p2 = ButtonItemFactory.w(this.mContext, p3, v0, v2);
            v1.add(p2);
            String p3 = this.getString(R.string.official_reset_user_desc);
            String v0 = this.getString(R.string.official_reset_user_desc_tip);
            i v2 = new i(this, p0, p1);
            a p2 = ButtonItemFactory.w(this.mContext, p3, v0, v2);
            v1.add(p2);
            String p3 = this.getString(R.string.user_block);
            j v0 = new j(this, p0, p1);
            a p2 = new a(p3, v0);
            v1.add(p2);
        }
        i p0 = this.getDialogManager();
        String p1 = this.getString(R.string.cancel);
        p0.p(v1, p1);
    }

    public abstract void s6(long p0);

    public void t3() {
        TurntableFloatView v0 = this.g5();
        v0.setupTurntableFloatView(1);
        if (this.h != 0) {
            this.h.dismiss();
        }
    }

    protected void t6() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        long v0 = ((BaseRoomDetailPresenter) v0).I();
        this.s6(v0, v1);
    }

    public void u2(com.tongdaxing.xchat_core.bean.room.turntable.TurntableDetails p0) {
        boolean v0 = this.i5();
        if (v0 != 0) {
            return;
        }
        this.f = p0;
        if (this.h == 0) {
            TurntableGameDialog p0 = TurntableGameDialog.h4(p0);
            this.h = p0;
            p0.f4(this);
        } else {
            this.h.k4(p0);
        }
        boolean p0 = this.h.S3();
        if (p0 == 0) {
            FragmentActivity p0 = this.getActivity();
            boolean p0 = UIUtils.checkActivityValid(p0);
            if (p0 != 0) {
                FragmentManager v0 = this.getChildFragmentManager();
                this.h.q4(v0);
            }
        }
        TurntableFloatView p0 = this.g5();
        p0.setupTurntableFloatView(0);
        TurntableFloatView p0 = this.g5();
        p0.setupTurntableFloatView(this.f);
    }

    public void w2(long p0, com.tongdaxing.xchat_core.bean.user.UserInfo p1) {
        this.H6(p0, p1, p2);
    }

    public void w3() {
        LudoGameView v0 = this.b5();
        if (v0 != 0) {
            LudoGameFloatView v0 = this.a5();
            if (v0 != 0) {
                boolean v0 = this.checkActivityValid();
                if (v0 == 0) {
                } else {
                    LudoGameFloatView v0 = this.a5();
                    LudoGameView v1 = this.b5();
                    String v1 = v1.getLudoGameUrl();
                    v0.h(0, v1);
                }
            }
        }
    }

    protected void w6(com.tongdaxing.xchat_core.bean.IMChatRoomMember p0) {
        if (p0 == 0) {
            VideoRoomOnlineDialog p0 = VideoRoomOnlineDialog.k4();
            p0.e4(this);
            this.showDialogFragment(p0);
        } else {
            long v0 = p0.getLongAccount();
            this.G6(v0, v1);
        }
    }

    public void x0() {
        IBaseCore v0 = CoreManager.getCore(IAuthCore.class);
        long v0 = ((IAuthCore) v0).getCurrentUid();
        AvRoomDataManager v2 = AvRoomDataManager.get();
        boolean v0 = v2.isOnMic(v0, v1);
        if (v0 == 0) {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            boolean v0 = v0.isRoomOwner();
            if (v0 != 0) {
            } else {
                String v0 = this.getString(R.string.speak_must_on_mic_tip);
                this.toast(v0);
            } else {
                if (this.l == 0) {
                    a v0 = new a(this.mContext);
                    this.l = v0;
                    s v1 = new s(this);
                    v0.setOnDismissListener(v1);
                }
                boolean v0 = this.l.isShowing();
                if (v0 == 0) {
                    FragmentActivity v0 = this.getActivity();
                    boolean v0 = UIUtils.checkActivityValid(v0);
                    if (v0 != 0) {
                        this.l.show();
                    }
                }
            }
        }
    }

    public void x2() {
        RoomLevelTaskFloatView v0 = this.e5();
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        boolean v1 = ((BaseRoomDetailPresenter) v1).g0();
        if (v1 == 0) {
            AbstractMvpPresenter v1 = this.getMvpPresenter();
            boolean v1 = ((BaseRoomDetailPresenter) v1).e0();
            if (v1 != 0) {
            } else {
            } else {
            }
            v0.setupRoomLevelTaskFloatView(1);
        }
    }

    public void x6(int p0, long p1) {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.report_rule_political);
        m v3 = new m(this, p0, p1, p2);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_vulgar);
        n v3 = new n(this, p0, p1, p2);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_adv);
        o v3 = new o(this, p0, p1, p2);
        a v1 = new a(v2, v3);
        v0.add(v1);
        String v2 = this.getString(R.string.report_rule_attack);
        p v3 = new p(this, p0, p1, p2);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i p0 = this.getDialogManager();
        String p1 = this.getString(R.string.cancel);
        p0.p(v0, p1);
    }

    public void y3(int p0, String p1, int p2) {
        if (p0 != 200) {
            if (p0 != 100702) {
                this.toast(p1);
            } else {
                this.h0();
                InputMsgView p0 = this.X4();
                p0.setInputText("");
                InputMsgView p0 = this.X4();
                p0.setFreeBarrages(100702);
            }
        }
    }

    protected void y6() {
        b.c("room_click_hostrank");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        RoomInfo v0 = ((BaseRoomDetailPresenter) v0).H();
        if (v0 == 0) {
            return;
        }
        boolean v1 = v0.isAudioLiveRoom();
        if (v1 != 0) {
            RankingChatListActivity.u1(this.mContext);
        } else {
            AbstractMvpPresenter v2 = this.getMvpPresenter();
            long v2 = ((BaseRoomDetailPresenter) v2).getCurrentUserId();
            long v4 = this.mContext.getUid();
            VideoRankListActivity.r1(this.mContext, v2, v3, v4, v5);
        }
    }

    public void z0(String p0) {
        LudoGameView v0 = this.b5();
        if (v0 != 0) {
            boolean v0 = this.checkActivityValid();
            if (v0 == 0) {
            } else {
                LudoGameView v0 = this.b5();
                v0.setupLudoGameView(p0);
            }
        }
    }

    protected void z6() {
        b.c("room_click_hourrank");
        RoomHourRankListDialog v0 = RoomHourRankListDialog.B4();
        v0.y4(this);
        this.showDialogFragment(v0);
    }

    // === Inner / Anonymous Class: BaseRoomDetailFragment$1 ===
    // Source file: SourceFile
    // Generic Signature: Lcom/tongdaxing/erban/libcommon/net/rxnet/callback/MyCallBack<Lcom/tongdaxing/xchat_framework/util/util/json/Json;>;
    class BaseRoomDetailFragment$1 extends com.tongdaxing.erban.libcommon.net.rxnet.callback.MyCallBack {
        final java.util.List a;
        final long b;
        final boolean c;
        final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment d;

        BaseRoomDetailFragment$1(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, java.util.List p1, long p2, boolean p3) {
            this.d = p0;
            this.a = p1;
            this.b = p2;
            this.c = p4;
            super();
        }

        public void onError(Exception p0) {
            String p0 = p0.toString();
            this.d.toast(p0);
        }

        public void onResponse(com.tongdaxing.xchat_framework.util.util.json.Json p0) {
            Json[] v0 = p0.arr("data");
            if (v0 == 0) {
                int p0 = p0.num("code");
                this.d.toast(p0);
            } else {
                if (this.d.length > 0) {
                } else {
                }
                BaseRoomDetailFragment.F4(this.d, this.a, this.b, v3, this.c, 0);
            }
        }

        public void onResponse(Object p0) {
            this.onResponse(((Json) p0));
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailFragment$a ===
    // Source file: SourceFile
    class BaseRoomDetailFragment$a implements k6.d {
        final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment a;

        BaseRoomDetailFragment$a(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a(android.graphics.Bitmap p0) {
            BaseRoomDetailFragment.G4(this.a, p0);
        }

    }

    // === Inner / Anonymous Class: BaseRoomDetailFragment$b ===
    // Source file: SourceFile
    class BaseRoomDetailFragment$b implements com.tongdaxing.erban.libcommon.permission.PermissionActivity$a {
        final android.graphics.Bitmap a;
        final com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment b;

        BaseRoomDetailFragment$b(com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment p0, android.graphics.Bitmap p1) {
            this.b = p0;
            this.a = p1;
            super();
        }

        public void a() {
            Context v0 = BaseRoomDetailFragment.H4(this.b);
            boolean v0 = SaveToAlbumUtil.saveBitmap(v0, this.a);
            if (v0 != 0) {
                ToastUtils.u(R.string.picture_save_to);
            } else {
                ToastUtils.u(R.string.picture_save_fail);
            }
        }

    }
}
