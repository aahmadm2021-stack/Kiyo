package com.kiyo.mobile.room.avroom.fragment.video;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.juxiao.androidx.widget.DrawableTextView;
import com.juxiao.androidx.widget.f;
import com.juxiao.screen.ConstraintRootView;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.room.avroom.activity.RoomSettingsByAudienceActivity;
import com.kiyo.mobile.room.avroom.fragment.video.RoomGameDetailFragment;
import com.kiyo.mobile.room.avroom.widget.bottom.GameRoomBottomView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainBannerView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainSuccessView;
import com.kiyo.mobile.room.avroom.widget.coinRain.CoinRainView;
import com.kiyo.mobile.room.avroom.widget.dialog.RoomFunctionDialog;
import com.kiyo.mobile.room.avroom.widget.enter.ComingMsgView;
import com.kiyo.mobile.room.avroom.widget.enter.LoadTransitionView;
import com.kiyo.mobile.room.avroom.widget.game.WebGameView;
import com.kiyo.mobile.room.avroom.widget.gift.GiftLazyView;
import com.kiyo.mobile.room.avroom.widget.level.RoomLevelTaskFloatView;
import com.kiyo.mobile.room.avroom.widget.link.MicroUserInfoView;
import com.kiyo.mobile.room.avroom.widget.lucky.LuckyPoundView;
import com.kiyo.mobile.room.avroom.widget.micro.GameRoomMicroView;
import com.kiyo.mobile.room.avroom.widget.msg.InputMsgView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageOperationView;
import com.kiyo.mobile.room.avroom.widget.msg.MessageView;
import com.kiyo.mobile.room.avroom.widget.online.VideoOnlineMembersView;
import com.kiyo.mobile.room.avroom.widget.redpackage.LuckyBagFloatView;
import com.kiyo.mobile.room.avroom.widget.room.RoomBannerViewPager;
import com.kiyo.mobile.room.avroom.widget.room.RoomMissionUpdateView;
import com.kiyo.mobile.room.avroom.widget.turntable.TurntableFloatView;
import com.kiyo.mobile.room.gift.widget.GiftPagerSelector;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.ui.me.setting.activity.FeedbackActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentGameRoomDetailBinding;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionBean;
import com.tongdaxing.xchat_core.bean.room.RoomFunctionEnum;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.play.GameRoomMusicPlayer;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.attention.IRoomAttentionClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(VideoRoomDetailPresenter.class)
public final class RoomGameDetailFragment extends VideoRoomDetailFragment {
    public static final a t = new a(null);
    private com.juxiao.screen.a o;
    private int p;
    private int q;
    private String r;
    private FragmentGameRoomDetailBinding s;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements com.juxiao.screen.b {
        b() {
        }

        @Override // com.juxiao.screen.b
        public void a() {
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = RoomGameDetailFragment.this.s;
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = null;
            if (fragmentGameRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding = null;
            }
            fragmentGameRoomDetailBinding.clearScreenView.o();
            AvRoomDataManager.get().setNotClearScreen(false);
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = RoomGameDetailFragment.this.s;
            if (fragmentGameRoomDetailBinding3 == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding3 = null;
            }
            fragmentGameRoomDetailBinding3.icRoomSendGift.setVisibility(0);
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding4 = RoomGameDetailFragment.this.s;
            if (fragmentGameRoomDetailBinding4 == null) {
                r.z("mBinding");
            } else {
                fragmentGameRoomDetailBinding2 = fragmentGameRoomDetailBinding4;
            }
            fragmentGameRoomDetailBinding2.icRoomSendGift.G();
        }

        @Override // com.juxiao.screen.b
        public void b(int i) {
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = null;
            if (i >= (RoomGameDetailFragment.this.q - RoomGameDetailFragment.this.p) - 50) {
                FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = RoomGameDetailFragment.this.s;
                if (fragmentGameRoomDetailBinding2 == null) {
                    r.z("mBinding");
                    fragmentGameRoomDetailBinding2 = null;
                }
                fragmentGameRoomDetailBinding2.icRoomSendGift.setVisibility(0);
                FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = RoomGameDetailFragment.this.s;
                if (fragmentGameRoomDetailBinding3 == null) {
                    r.z("mBinding");
                } else {
                    fragmentGameRoomDetailBinding = fragmentGameRoomDetailBinding3;
                }
                fragmentGameRoomDetailBinding.icRoomSendGift.G();
                return;
            }
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding4 = RoomGameDetailFragment.this.s;
            if (fragmentGameRoomDetailBinding4 == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding4 = null;
            }
            fragmentGameRoomDetailBinding4.icRoomSendGift.setVisibility(8);
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding5 = RoomGameDetailFragment.this.s;
            if (fragmentGameRoomDetailBinding5 == null) {
                r.z("mBinding");
            } else {
                fragmentGameRoomDetailBinding = fragmentGameRoomDetailBinding5;
            }
            fragmentGameRoomDetailBinding.icRoomSendGift.M();
        }

        @Override // com.juxiao.screen.b
        public boolean c() {
            return RoomGameDetailFragment.this.z6().d0() || RoomGameDetailFragment.this.D6().E() || RoomGameDetailFragment.this.t8().j();
        }

        @Override // com.juxiao.screen.b
        public void d() {
            AvRoomDataManager.get().setNotClearScreen(true);
        }
    }

    public static final class c extends qf.c {
        c() {
        }

        public void singleClick(View view) {
            r.h(view, "v");
            RoomGameDetailFragment.this.M7();
        }
    }

    private final void P8(RoomInfo roomInfo) {
        if (checkActivityValid()) {
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
            if (fragmentGameRoomDetailBinding == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding = null;
            }
            WebGameView webGameView = fragmentGameRoomDetailBinding.webGame;
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            r.e(mvpPresenter);
            String currentUserIdByStr = mvpPresenter.getCurrentUserIdByStr();
            r.g(currentUserIdByStr, "getCurrentUserIdByStr(...)");
            webGameView.d(roomInfo, currentUserIdByStr);
        }
    }

    private final View[] R8() {
        View viewT6 = t6();
        View viewS8 = s8();
        View viewT8 = t8();
        View viewV8 = v8();
        View viewS6 = s6();
        View viewH6 = H6();
        View viewR8 = r8();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        return new View[]{viewT6, viewS8, viewT8, viewV8, viewS6, viewH6, viewR8, fragmentGameRoomDetailBinding.clearScreenView, x8(), D6()};
    }

    private final String S8(int i) {
        return i == 5 ? "1:0.92" : "1:0.9";
    }

    public static final void V8(RoomGameDetailFragment roomGameDetailFragment) {
        VideoRoomDetailPresenter mvpPresenter = roomGameDetailFragment.getMvpPresenter();
        r.e(mvpPresenter);
        mvpPresenter.Q(null);
        roomGameDetailFragment.finish();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftLazyView A6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        GiftLazyView giftLazyView = fragmentGameRoomDetailBinding.giftView;
        r.g(giftLazyView, "giftView");
        return giftLazyView;
    }

    @Override // com.kiyo.mobile.room.avroom.widget.dialog.w
    public void B2(RoomFunctionBean roomFunctionBean) {
        r.h(roomFunctionBean, "bean");
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_REPORT) {
            Q7(2, this.b);
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_FEEDBACK) {
            FeedbackActivity.a aVar = FeedbackActivity.b;
            Context contextRequireContext = requireContext();
            r.g(contextRequireContext, "requireContext(...)");
            aVar.a(contextRequireContext);
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_SHARE) {
            a8();
            return;
        }
        if (roomFunctionBean.getFunctionType() == RoomFunctionEnum.ROOM_QUIT) {
            VideoRoomDetailPresenter mvpPresenter = getMvpPresenter();
            r.e(mvpPresenter);
            mvpPresenter.Q(null);
            finish();
            return;
        }
        if (RoomFunctionEnum.ROOM_PRIVATE_CHAT == roomFunctionBean.getFunctionType()) {
            RoomPersonalChatDialog.a aVar2 = RoomPersonalChatDialog.c;
            Context contextRequireContext2 = requireContext();
            r.g(contextRequireContext2, "requireContext(...)");
            aVar2.a(contextRequireContext2);
            return;
        }
        if (RoomFunctionEnum.ROOM_SETTING == roomFunctionBean.getFunctionType()) {
            FirebaseStatisticManager.onFirebaseEvent("click_room_setting");
            RoomSettingsByAudienceActivity.a aVar3 = RoomSettingsByAudienceActivity.c;
            Context contextRequireContext3 = requireContext();
            r.g(contextRequireContext3, "requireContext(...)");
            aVar3.a(contextRequireContext3);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected InputMsgView B6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        InputMsgView inputMsgView = fragmentGameRoomDetailBinding.inputLayout;
        r.g(inputMsgView, "inputLayout");
        return inputMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyBagFloatView C6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        LuckyBagFloatView luckyBagFloatView = fragmentGameRoomDetailBinding.luckyBag;
        r.g(luckyBagFloatView, "luckyBag");
        return luckyBagFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected LuckyPoundView D6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        LuckyPoundView luckyPoundView = fragmentGameRoomDetailBinding.luckyPound;
        r.g(luckyPoundView, "luckyPound");
        return luckyPoundView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageOperationView G6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        MessageOperationView messageOperationView = fragmentGameRoomDetailBinding.messageOperationView;
        r.g(messageOperationView, "messageOperationView");
        return messageOperationView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected MessageView H6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        MessageView messageView = fragmentGameRoomDetailBinding.messageView;
        r.g(messageView, "messageView");
        return messageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomLevelTaskFloatView J6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        RoomLevelTaskFloatView roomLevelTaskFloatView = fragmentGameRoomDetailBinding.roomLevelTask;
        r.g(roomLevelTaskFloatView, "roomLevelTask");
        return roomLevelTaskFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomMissionUpdateView K6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        RoomMissionUpdateView roomMissionUpdateView = fragmentGameRoomDetailBinding.roomMissionView;
        r.g(roomMissionUpdateView, "roomMissionView");
        return roomMissionUpdateView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void K7() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new uf.a(getString(R.string.exit_the_room), new uf.a.a() { // from class: j8.a
            public final void onClick() {
                RoomGameDetailFragment.V8(this.a);
            }
        }));
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected TurntableFloatView M6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        TurntableFloatView turntableFloatView = fragmentGameRoomDetailBinding.turntable;
        r.g(turntableFloatView, "turntable");
        return turntableFloatView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public GameRoomBottomView t6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        GameRoomBottomView gameRoomBottomView = fragmentGameRoomDetailBinding.bottomView;
        r.g(gameRoomBottomView, "bottomView");
        return gameRoomBottomView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public GameRoomMicroView I6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        GameRoomMicroView gameRoomMicroView = fragmentGameRoomDetailBinding.microContainer;
        r.g(gameRoomMicroView, "microContainer");
        return gameRoomMicroView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public DrawableTextView L6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentGameRoomDetailBinding.tvTopTime;
        r.g(drawableTextView, "tvTopTime");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void Y7() {
        RoomFunctionDialog roomFunctionDialog = new RoomFunctionDialog();
        roomFunctionDialog.e6(5);
        roomFunctionDialog.Y5(this);
        showDialogFragment((DialogFragment) roomFunctionDialog);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public View createRootView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        r.h(layoutInflater, "inflater");
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBindingInflate = FragmentGameRoomDetailBinding.inflate(layoutInflater, viewGroup, false);
        this.s = fragmentGameRoomDetailBindingInflate;
        if (fragmentGameRoomDetailBindingInflate == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBindingInflate = null;
        }
        ConstraintRootView root = fragmentGameRoomDetailBindingInflate.getRoot();
        r.g(root, "getRoot(...)");
        return root;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return -1;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void initiate() {
        super.initiate();
        this.p = f.a(requireContext(), 8.0f);
        this.q = getResources().getDisplayMetrics().widthPixels;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        com.juxiao.screen.a aVar = new com.juxiao.screen.a(contextRequireContext, fragmentGameRoomDetailBinding.rlScreenClear);
        this.o = aVar;
        aVar.i(1);
        com.juxiao.screen.a aVar2 = this.o;
        if (aVar2 != null) {
            View[] viewArrR8 = R8();
            aVar2.c((View[]) Arrays.copyOf(viewArrR8, viewArrR8.length));
        }
        com.juxiao.screen.a aVar3 = this.o;
        if (aVar3 != null) {
            aVar3.h(new b());
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void j6() {
        GameRoomMusicPlayer.pauseMusic();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void k6() {
        GameRoomMusicPlayer.resumeMusic();
    }

    @CoreEvent(coreClientClass = IRoomAttentionClient.class)
    public final void onAttentionRoom(boolean z) {
        s8().setAttention(z);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        GameRoomMusicPlayer.releaseAndStop();
        com.juxiao.screen.a aVar = this.o;
        if (aVar != null) {
            aVar.d();
        }
        this.o = null;
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onFindViews() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = null;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        fragmentGameRoomDetailBinding.enterTransitionView.setupEnterTransitionView(true);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = this.s;
        if (fragmentGameRoomDetailBinding3 == null) {
            r.z("mBinding");
        } else {
            fragmentGameRoomDetailBinding2 = fragmentGameRoomDetailBinding3;
        }
        LoadTransitionView loadTransitionView = fragmentGameRoomDetailBinding2.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        loadTransitionView.r(contextRequireContext, true, this.r);
        super.onFindViews();
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        super.onInitArguments(bundle);
        if (bundle == null) {
            return;
        }
        this.r = bundle.getString("ROOM_COVER", "");
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void onSetListener() {
        super.onSetListener();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        fragmentGameRoomDetailBinding.icRoomSendGift.setOnClickListener(new c());
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected void r6() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = null;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        cVar.p(fragmentGameRoomDetailBinding.rlScreenClear);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = this.s;
        if (fragmentGameRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding3 = null;
        }
        cVar.r(R.id.space_top, 3, fragmentGameRoomDetailBinding3.rlScreenClear.getId(), 3, f.f(requireContext()));
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding4 = this.s;
        if (fragmentGameRoomDetailBinding4 == null) {
            r.z("mBinding");
        } else {
            fragmentGameRoomDetailBinding2 = fragmentGameRoomDetailBinding4;
        }
        cVar.i(fragmentGameRoomDetailBinding2.rlScreenClear);
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView r8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentGameRoomDetailBinding.tvHour;
        r.g(drawableTextView, "tvHour");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected RoomBannerViewPager s6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        RoomBannerViewPager roomBannerViewPager = fragmentGameRoomDetailBinding.icRoomBanner;
        r.g(roomBannerViewPager, "icRoomBanner");
        return roomBannerViewPager;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public boolean s7() {
        if (!isResumed()) {
            return false;
        }
        if (z6().d0()) {
            z6().W();
            return true;
        }
        K7();
        return true;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected MicroUserInfoView s8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        MicroUserInfoView microUserInfoView = fragmentGameRoomDetailBinding.mivInfo;
        r.g(microUserInfoView, "mivInfo");
        return microUserInfoView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected VideoOnlineMembersView t8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        VideoOnlineMembersView videoOnlineMembersView = fragmentGameRoomDetailBinding.onlineView;
        r.g(videoOnlineMembersView, "onlineView");
        return videoOnlineMembersView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainBannerView u6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        CoinRainBannerView coinRainBannerView = fragmentGameRoomDetailBinding.coinRainBanner;
        r.g(coinRainBannerView, "coinRainBanner");
        return coinRainBannerView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment, com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    public void u7(RoomInfo roomInfo) {
        r.h(roomInfo, "roomInfo");
        super.u7(roomInfo);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding2 = null;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        fragmentGameRoomDetailBinding.clearScreenView.q();
        P8(roomInfo);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding3 = this.s;
        if (fragmentGameRoomDetailBinding3 == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding3 = null;
        }
        LoadTransitionView loadTransitionView = fragmentGameRoomDetailBinding3.ltView;
        Context contextRequireContext = requireContext();
        r.g(contextRequireContext, "requireContext(...)");
        LoadTransitionView.s(loadTransitionView, contextRequireContext, false, null, 4, null);
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding4 = this.s;
        if (fragmentGameRoomDetailBinding4 == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding4 = null;
        }
        fragmentGameRoomDetailBinding4.microContainer.setupGameRoomMicroView(roomInfo.getGameRoomBgPics());
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding5 = this.s;
        if (fragmentGameRoomDetailBinding5 == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding5 = null;
        }
        fragmentGameRoomDetailBinding5.enterTransitionView.setupEnterTransitionView(false);
        GameRoomMusicPlayer.startProcessMusic(roomInfo.getGameRoomMusicList());
        if (roomInfo.getGameType() == 5 || roomInfo.getGameType() == 6) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding6 = this.s;
            if (fragmentGameRoomDetailBinding6 == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding6 = null;
            }
            cVar.p(fragmentGameRoomDetailBinding6.rlScreenClear);
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding7 = this.s;
            if (fragmentGameRoomDetailBinding7 == null) {
                r.z("mBinding");
                fragmentGameRoomDetailBinding7 = null;
            }
            cVar.R(fragmentGameRoomDetailBinding7.webGame.getId(), S8(roomInfo.getGameType()));
            FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding8 = this.s;
            if (fragmentGameRoomDetailBinding8 == null) {
                r.z("mBinding");
            } else {
                fragmentGameRoomDetailBinding2 = fragmentGameRoomDetailBinding8;
            }
            cVar.i(fragmentGameRoomDetailBinding2.rlScreenClear);
        }
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainSuccessView v6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        CoinRainSuccessView coinRainSuccessView = fragmentGameRoomDetailBinding.coinRainSuccessView;
        r.g(coinRainSuccessView, "coinRainSuccessView");
        return coinRainSuccessView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected DrawableTextView v8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        DrawableTextView drawableTextView = fragmentGameRoomDetailBinding.tvContributeNum;
        r.g(drawableTextView, "tvContributeNum");
        return drawableTextView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected CoinRainView w6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        CoinRainView coinRainView = fragmentGameRoomDetailBinding.coinRainView;
        r.g(coinRainView, "coinRainView");
        return coinRainView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView w8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        return fragmentGameRoomDetailBinding.ivClose;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected ComingMsgView x6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        ComingMsgView comingMsgView = fragmentGameRoomDetailBinding.cmvMsg;
        r.g(comingMsgView, "cmvMsg");
        return comingMsgView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.video.VideoRoomDetailFragment
    protected RecycledImageView x8() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        RecycledImageView recycledImageView = fragmentGameRoomDetailBinding.ivMission;
        r.g(recycledImageView, "ivMission");
        return recycledImageView;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected View y6() {
        return null;
    }

    @Override // com.kiyo.mobile.room.avroom.fragment.base.BaseRoomDetailFragment
    protected GiftPagerSelector z6() {
        FragmentGameRoomDetailBinding fragmentGameRoomDetailBinding = this.s;
        if (fragmentGameRoomDetailBinding == null) {
            r.z("mBinding");
            fragmentGameRoomDetailBinding = null;
        }
        GiftPagerSelector giftPagerSelector = fragmentGameRoomDetailBinding.giftSelector;
        r.g(giftPagerSelector, "giftSelector");
        return giftPagerSelector;
    }
}