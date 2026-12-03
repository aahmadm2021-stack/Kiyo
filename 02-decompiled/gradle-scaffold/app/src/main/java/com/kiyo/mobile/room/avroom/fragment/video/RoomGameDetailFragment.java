package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.Fragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.library_utils.DisplayUtils;
import com.juxiao.screen.ConstraintRootView;
import com.juxiao.screen.a;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.GameRoomBottomView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ClearScreenPointView;
import com.kiyo.mobile.room.avroom.widget.enter.EnterTransitionView;
import com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.kiyo.mobile.room.avroom.widget.game.WebGameView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.GameRoomMicroView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.FragmentGameRoomDetailBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.BaseMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.play.GameRoomMusicPlayer;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import e9.b;
import j9.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.t;
import n9.a;
import r6.a;
import z4.b;

// Source file: SourceFile
@b("Lcom/kiyo/mobile/room/presenter/video/VideoRoomDetailPresenter;")
public final class RoomGameDetailFragment extends com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment {
    public static final com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment$a u;
    private com.juxiao.screen.a p;
    private int q;
    private int r;
    private String s;
    private com.tongdaxing.erban.databinding.FragmentGameRoomDetailBinding t;

    static {
        RoomGameDetailFragment$a v0 = new RoomGameDetailFragment$a(0);
        RoomGameDetailFragment.u = v0;
    }

    public RoomGameDetailFragment() {
        super();
    }

    public static void m7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        RoomGameDetailFragment.w7(p0);
    }

    public static final com.tongdaxing.erban.databinding.FragmentGameRoomDetailBinding n7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        return p0.t;
    }

    public static final int o7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        return p0.r;
    }

    public static final int p7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        return p0.q;
    }

    public static final void q7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        p0.t6();
    }

    private final void r7(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        boolean v0 = this.checkActivityValid();
        if (v0 == 0) {
            return;
        }
        if (this.t == 0) {
            t.x("mBinding");
        }
        AbstractMvpPresenter v1 = this.getMvpPresenter();
        t.c(v1);
        String v1 = ((VideoRoomDetailPresenter) v1).getCurrentUserIdByStr();
        t.e(v1, "getCurrentUserIdByStr(...)");
        0.webGame.d(p0, v1);
    }

    private final android.view.View[] t7() {
        GameRoomBottomView v2 = this.s7();
        new View[][10][0] = v2;
        MicroUserInfoView v2 = this.V6();
        new View[][10][1] = v2;
        VideoOnlineMembersView v2 = this.W6();
        new View[][10][2] = v2;
        DrawableTextView v2 = this.Y6();
        new View[][10][3] = v2;
        RoomBannerViewPager v2 = this.R4();
        new View[][10][4] = v2;
        MessageView v2 = this.c5();
        new View[][10][5] = v2;
        DrawableTextView v2 = this.U6();
        new View[][10][6] = v2;
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.clearScreenView, "clearScreenView");
        new View[][10][7] = 0.clearScreenView;
        RecycledImageView v2 = this.a7();
        new View[][10][8] = v2;
        LuckyPoundView v2 = this.Z4();
        new View[][10][9] = v2;
        return new View[][10];
    }

    private final String u7(int p0) {
        if (p0 == 5) {
        } else {
        }
        return "1:0.9";
    }

    private static final void w7(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
        t.f(p0, "this$0");
        AbstractMvpPresenter v0 = p0.getMvpPresenter();
        t.c(v0);
        ((VideoRoomDetailPresenter) v0).E(0);
        p0.finish();
    }

    public void D6() {
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        RoomFunctionDialog v0 = new RoomFunctionDialog(v1);
        v0.h(3);
        v0.b(this);
        v0.show();
        v0.f();
    }

    protected void I4() {
        GameRoomMusicPlayer.pauseMusic();
    }

    protected void J4() {
        GameRoomMusicPlayer.resumeMusic();
    }

    protected void Q4() {
        c v6 = new c();
        if (this.t == 0) {
            t.x("mBinding");
        }
        v6.g(0.rlScreenClear);
        if (this.t == 0) {
            t.x("mBinding");
        }
        int v3 = 0.rlScreenClear.getId();
        Context v0 = this.requireContext();
        int v5 = DisplayUtils.getStatusBarH(v0);
        v6.h(R.id.space_top, 3, v3, 3, v5);
        if (this.t == 0) {
            t.x("mBinding");
        } else {
        }
        v6.c(this.t.rlScreenClear);
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager R4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.icRoomBanner, "icRoomBanner");
        return 0.icRoomBanner;
    }

    public com.kiyo.mobile.room.avroom.widget.bottom.a S4() {
        GameRoomBottomView v0 = this.s7();
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView T4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.cmvMsg, "cmvMsg");
        return 0.cmvMsg;
    }

    protected android.view.View U4() {
        return 0;
    }

    protected com.juxiao.androidx.widget.DrawableTextView U6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvHour, "tvHour");
        return 0.tvHour;
    }

    protected com.kiyo.mobile.room.gift.widget.GiftPagerSelector V4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.giftSelector, "giftSelector");
        return 0.giftSelector;
    }

    protected com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView V6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.mivInfo, "mivInfo");
        return 0.mivInfo;
    }

    protected com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView W4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.giftView, "giftView");
        return 0.giftView;
    }

    protected com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView W6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.onlineView, "onlineView");
        return 0.onlineView;
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.InputMsgView X4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.inputLayout, "inputLayout");
        return 0.inputLayout;
    }

    protected com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView Y4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyBag, "luckyBag");
        return 0.luckyBag;
    }

    protected com.juxiao.androidx.widget.DrawableTextView Y6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.tvContributeNum, "tvContributeNum");
        return 0.tvContributeNum;
    }

    protected com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView Z4() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.luckyPound, "luckyPound");
        return 0.luckyPound;
    }

    public boolean Z5() {
        boolean v0 = this.isResumed();
        if (v0 != 0) {
            GiftPagerSelector v0 = this.V4();
            boolean v0 = v0.y();
            if (v0 != 0) {
                GiftPagerSelector v0 = this.V4();
                v0.u();
            } else {
                this.r6();
            }
        } else {
        }
        return 0;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView Z6() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        return 0.ivClose;
    }

    protected com.tongdaxing.erban.libcommon.widget.image.RecycledImageView a7() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ivMission, "ivMission");
        return 0.ivMission;
    }

    public void b6(com.tongdaxing.xchat_core.bean.room.RoomInfo p0) {
        t.f(p0, "roomInfo");
        this.b6(p0);
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.clearScreenView.o();
        this.r7(p0);
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.ltView, "ltView");
        Context v4 = this.requireContext();
        t.e(v4, "requireContext(...)");
        LoadTransitionView.p(0.ltView, v4, 0, 0, 4, 0);
        if (this.t == 0) {
            t.x("mBinding");
        }
        List v3 = p0.getGameRoomBgPics();
        0.microContainer.setupGameRoomMicroView(v3);
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.enterTransitionView.setupEnterTransitionView(0);
        List v0 = p0.getGameRoomMusicList();
        GameRoomMusicPlayer.startProcessMusic(v0);
        int v0 = p0.getGameType();
        if (v0 != 5) {
            int v0 = p0.getGameType();
            if (v0 == 6) {
                c v0 = new c();
                if (this.t == 0) {
                    t.x("mBinding");
                }
                v0.g(0.rlScreenClear);
                if (this.t == 0) {
                    t.x("mBinding");
                }
                int v3 = 0.webGame.getId();
                int p0 = p0.getGameType();
                String p0 = this.u7(p0);
                v0.q(v3, p0);
                if (this.t == 0) {
                    t.x("mBinding");
                } else {
                }
                v0.c(this.t.rlScreenClear);
            }
        }
    }

    protected com.kiyo.mobile.room.avroom.widget.msg.MessageView c5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.messageView, "messageView");
        return 0.messageView;
    }

    public android.view.View createRootView(android.view.LayoutInflater p0, android.view.ViewGroup p1) {
        t.f(p0, "inflater");
        FragmentGameRoomDetailBinding p0 = FragmentGameRoomDetailBinding.inflate(p0, p1, 0);
        t.e(p0, "inflate(...)");
        this.t = p0;
        if (p0 == 0) {
            t.x("mBinding");
        }
        ConstraintRootView p0 = 0.getRoot();
        t.e(p0, "getRoot(...)");
        return p0;
    }

    public com.kiyo.mobile.room.avroom.widget.micro.m d5() {
        GameRoomMicroView v0 = this.v7();
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView e5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.roomLevelTask, "roomLevelTask");
        return 0.roomLevelTask;
    }

    protected com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView f5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.roomMissionView, "roomMissionView");
        return 0.roomMissionView;
    }

    protected com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView g5() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.turntable, "turntable");
        return 0.turntable;
    }

    public int getRootLayoutId() {
        return -1;
    }

    public void initiate() {
        this.initiate();
        Context v0 = this.requireContext();
        int v0 = DisplayUtils.dip2px(v0, 1090519040);
        this.q = v0;
        Resources v0 = this.getResources();
        DisplayMetrics v0 = v0.getDisplayMetrics();
        this.r = v0.widthPixels;
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        if (this.t == 0) {
            t.x("mBinding");
        }
        a v0 = new a(v1, 0.rlScreenClear);
        this.p = v0;
        v0.i(1);
        if (this.p != 0) {
            View[] v1 = this.t7();
            Object[] v1 = Arrays.copyOf(v1, v1.length);
            this.p.c(((View[]) v1));
        }
        if (this.p != 0) {
            RoomGameDetailFragment$b v1 = new RoomGameDetailFragment$b(this);
            this.p.h(v1);
        }
    }

    public void n(com.tongdaxing.xchat_core.bean.room.RoomFunctionBean p0) {
        t.f(p0, "bean");
        RoomFunctionEnum v0 = p0.getFunctionType();
        if (v0 == RoomFunctionEnum.ROOM_REPORT) {
            this.x6(2, this.d, RoomFunctionEnum.ROOM_REPORT);
        } else {
            RoomFunctionEnum v0 = 2.getFunctionType();
            if (v0 == RoomFunctionEnum.ROOM_FEEDBACK) {
                Context v0 = this.requireContext();
                t.e(v0, "requireContext(...)");
                FeedbackActivity.b.a(v0);
            } else {
                RoomFunctionEnum v0 = FeedbackActivity.b.getFunctionType();
                if (v0 == RoomFunctionEnum.ROOM_SHARE) {
                    this.F6();
                } else {
                    RoomFunctionEnum v0 = FeedbackActivity.b.getFunctionType();
                    if (v0 == RoomFunctionEnum.ROOM_QUIT) {
                        AbstractMvpPresenter p0 = this.getMvpPresenter();
                        t.c(p0);
                        ((VideoRoomDetailPresenter) p0).E(0);
                        this.finish();
                    } else {
                        RoomFunctionEnum v1 = ((VideoRoomDetailPresenter) p0).getFunctionType();
                        if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == v1) {
                            Context v0 = this.requireContext();
                            t.e(v0, "requireContext(...)");
                            RoomPersonalChatDialog.c.a(v0);
                        } else {
                            RoomFunctionEnum p0 = RoomPersonalChatDialog.c.getFunctionType();
                            if (RoomFunctionEnum.ROOM_SETTING == p0) {
                                b.c("click_room_setting");
                                Context v0 = this.requireContext();
                                t.e(v0, "requireContext(...)");
                                RoomSettingsByAudienceActivity.c.a(v0);
                            }
                        }
                    }
                }
            }
        }
    }

    @CoreEvent(coreClientClass = "Lcom/tongdaxing/xchat_core/room/attention/IRoomAttentionClient;")
    public final void onAttentionRoom(boolean p0) {
        MicroUserInfoView v0 = this.V6();
        v0.setAttention(p0);
    }

    public void onDestroyView() {
        GameRoomMusicPlayer.releaseAndStop();
        if (this.p != 0) {
            this.p.d();
        }
        this.p = 0;
        this.onDestroyView();
    }

    public void onFindViews() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        0.enterTransitionView.setupEnterTransitionView(1);
        if (this.t == 0) {
            t.x("mBinding");
        } else {
        }
        Context v1 = this.requireContext();
        t.e(v1, "requireContext(...)");
        this.t.ltView.o(v1, 1, this.s);
        this.onFindViews();
    }

    protected void onInitArguments(android.os.Bundle p0) {
        this.onInitArguments(p0);
        if (p0 == 0) {
            return;
        }
        String p0 = p0.getString("ROOM_COVER", "");
        this.s = p0;
    }

    public void onSetListener() {
        this.onSetListener();
        if (this.t == 0) {
            t.x("mBinding");
        }
        RoomGameDetailFragment$c v1 = new RoomGameDetailFragment$c(this);
        0.icRoomSendGift.setOnClickListener(v1);
    }

    protected void r6() {
        ArrayList v0 = new ArrayList();
        String v2 = this.getString(R.string.exit_the_room);
        a v3 = new a(this);
        a v1 = new a(v2, v3);
        v0.add(v1);
        i v1 = this.getDialogManager();
        String v2 = this.getString(R.string.cancel);
        v1.q(v0, v2, 1);
    }

    protected com.kiyo.mobile.room.avroom.widget.bottom.GameRoomBottomView s7() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.bottomView, "bottomView");
        return 0.bottomView;
    }

    protected com.kiyo.mobile.room.avroom.widget.micro.GameRoomMicroView v7() {
        if (this.t == 0) {
            t.x("mBinding");
        }
        t.e(0.microContainer, "microContainer");
        return 0.microContainer;
    }

    // === Inner / Anonymous Class: RoomGameDetailFragment$a ===
    // Source file: SourceFile
    public final class RoomGameDetailFragment$a {
        private RoomGameDetailFragment$a() {
            super();
        }

        public RoomGameDetailFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }

    // === Inner / Anonymous Class: RoomGameDetailFragment$b ===
    // Source file: SourceFile
    public final class RoomGameDetailFragment$b implements com.juxiao.screen.b {
        final com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment a;

        RoomGameDetailFragment$b(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void a() {
            FragmentGameRoomDetailBinding v0 = RoomGameDetailFragment.n7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.clearScreenView.m();
            AvRoomDataManager v0 = AvRoomDataManager.get();
            v0.setNotClearScreen(0);
            FragmentGameRoomDetailBinding v0 = RoomGameDetailFragment.n7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            }
            0.icRoomSendGift.setVisibility(0);
            FragmentGameRoomDetailBinding v0 = RoomGameDetailFragment.n7(this.a);
            if (v0 == 0) {
                t.x("mBinding");
            } else {
            }
            v0.icRoomSendGift.w();
        }

        public void b(int p0) {
            int v0 = RoomGameDetailFragment.o7(this.a);
            int v1 = RoomGameDetailFragment.p7(this.a);
            if (p0 >= ((v0 - v1) + -50)) {
            } else {
            }
            if (0 != 0) {
                FragmentGameRoomDetailBinding p0 = RoomGameDetailFragment.n7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                0.icRoomSendGift.setVisibility(0);
                FragmentGameRoomDetailBinding p0 = RoomGameDetailFragment.n7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                } else {
                }
                p0.icRoomSendGift.w();
            } else {
                FragmentGameRoomDetailBinding p0 = RoomGameDetailFragment.n7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                }
                p0.icRoomSendGift.setVisibility(8);
                FragmentGameRoomDetailBinding p0 = RoomGameDetailFragment.n7(this.a);
                if (p0 == 0) {
                    t.x("mBinding");
                } else {
                }
                p0.icRoomSendGift.B();
            }
        }

        public boolean c() {
            GiftPagerSelector v0 = this.a.V4();
            boolean v0 = v0.y();
            if (v0 == 0) {
                LuckyPoundView v0 = this.a.Z4();
                boolean v0 = v0.A();
                if (v0 == 0) {
                    VideoOnlineMembersView v0 = this.a.W6();
                    boolean v0 = v0.h();
                    if (v0 != 0) {
                    } else {
                    } else {
                    }
                    return 1;
                }
            }
        }

        public void d() {
            AvRoomDataManager v0 = AvRoomDataManager.get();
            v0.setNotClearScreen(1);
        }

    }

    // === Inner / Anonymous Class: RoomGameDetailFragment$c ===
    // Source file: SourceFile
    public final class RoomGameDetailFragment$c extends j9.c {
        final com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment a;

        RoomGameDetailFragment$c(com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment p0) {
            this.a = p0;
            super();
        }

        public void singleClick(android.view.View p0) {
            t.f(p0, "v");
            RoomGameDetailFragment.q7(this.a);
        }

    }
}
