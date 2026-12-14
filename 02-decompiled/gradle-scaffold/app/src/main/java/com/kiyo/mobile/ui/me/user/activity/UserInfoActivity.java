package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import com.google.android.material.appbar.AppBarLayout;
import com.juxiao.androidx.widget.AppToolBar$b;
import com.juxiao.library_utils.log.LogUtil;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.room.avroom.dialog.game.RoomGameLevelDialog;
import com.kiyo.mobile.room.avroom.other.ButtonItemFactory;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.dialog.UserRecordVoiceDialog;
import com.kiyo.mobile.ui.ban.BanSelectReasonDialog;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.dialog.BecomeCoupleDialog;
import com.kiyo.mobile.ui.me.user.dialog.CoupleListDialog;
import com.kiyo.mobile.ui.me.user.dialog.HeadWearDetailDialog;
import com.kiyo.mobile.ui.me.user.fragment.UserInfoDressUpListFragment;
import com.kiyo.mobile.ui.me.user.fragment.UserInfoGiftListFragment;
import com.kiyo.mobile.ui.me.user.fragment.UserInfoMedalListFragment;
import com.kiyo.mobile.ui.me.user.widget.UserInfoHeadView;
import com.kiyo.mobile.ui.message.activity.AttentionListActivity;
import com.kiyo.mobile.ui.message.activity.FansListActivity;
import com.kiyo.mobile.ui.message.activity.VisitorsListActivity;
import com.kiyo.mobile.ui.rank.activity.VideoRankListActivity;
import com.kiyo.mobile.ui.vip.VipAdDialog;
import com.kiyo.mobile.ui.wallet.activity.WalletActivity;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.ui.widget.AnimationPlayerView;
import com.kiyo.mobile.ui.widget.dialog.CommonSelectPopupDialog;
import com.kiyo.mobile.ui.widget.magicindicator.MagicIndicator;
import com.kiyo.mobile.ui.widget.r;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.ActivityUserInfoBinding;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.permission.PermissionActivity;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.DemoCache;
import com.tongdaxing.xchat_core.bean.couple.CoupleInfo;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.home.TabInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.InRoomInfo;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.bean.vip.VipGradeInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.manager.play.VoiceManager;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_core.vip.IVipClient;
import com.tongdaxing.xchat_core.vip.IVipCore;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.StringUtils;
import com.tongdaxing.xchat_framework.util.util.json.JsonParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.u;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor), Host / Room Owner vs Audience, Store Buyer / Gifter vs Wearer (Frames & Entrances), VIP / Noble / CP Couple / Paid Access
 * Self / Owner View Signals: getCurrentUserId, wallet, WalletActivity
 * Other-User / Visitor Signals: ivFollow
 * Domain Role Signals: isRoomOwner, HeadWearDetailDialog, carUrl, headwear, BecomeCoupleDialog, vipGrade
 * Key Role Branches:
 *   - L344 [Store / Equip / Wear]: if (carUrl.length() > 0) {
 *   - L547 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L756 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 *   - L1215 [VIP / CP / Paid]: if (vipGrade2 > vipGrade) {
 */
public final class UserInfoActivity extends BaseMvpActivity<rb.b, MinePresenter> implements rb.b, qb.e, gc.e, com.kiyo.mobile.ui.widget.b, r, com.kiyo.mobile.ui.me.user.widget.h1, com.kiyo.mobile.ui.me.user.fragment.c, pb.g.b, AppBarLayout.OnOffsetChangedListener {
    public static final a r = new a(null);
    private long a;
    private UserInfo b;
    private final ArrayList c = new ArrayList(4);
    private boolean d;
    private boolean e;
    private boolean f;
    private DialogFragment g;
    private VipGradeInfo h;
    private GiftInfo i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private int o;
    private DressUpInfo p;
    private ActivityUserInfoBinding q;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Activity activity, int i, long j, int i2, DressUpInfo dressUpInfo) {
            kotlin.jvm.internal.r.h(activity, "context");
            kotlin.jvm.internal.r.h(dressUpInfo, "dressUpInfo");
            Intent intent = new Intent(activity, UserInfoActivity.class);
            intent.putExtra("USER_ID", j);
            intent.putExtra("IS_PREVIEW", true);
            intent.putExtra("PREVIEW_DRESS_UP_TYPE", i2);
            intent.putExtra("PREVIEW_DRESS_UP_INFO", JsonParser.toJson(dressUpInfo));
            activity.startActivityForResult(intent, i);
        }

        public final void b(Context context, long j) {
            kotlin.jvm.internal.r.h(context, "context");
            Intent intent = new Intent(context, UserInfoActivity.class);
            intent.putExtra("USER_ID", j);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    public static final class b implements lc.a {
        final /* synthetic */ int b;
        final /* synthetic */ long c;

        b(int i, long j) {
            this.b = i;
            this.c = j;
        }

        public static final void c(UserInfoActivity userInfoActivity, int i, long j, String str, int i2) {
            userInfoActivity.getDialogManager().D();
            userInfoActivity.getMvpPresenter().t(i, j, str, i2);
        }

        @Override // lc.a
        public void a(final String str, final int i) {
            kotlin.jvm.internal.r.h(str, "reason");
            vf.g dialogManager = UserInfoActivity.this.getDialogManager();
            String strA = BanSelectReasonDialog.h.a(UserInfoActivity.this, this.b);
            final UserInfoActivity userInfoActivity = UserInfoActivity.this;
            final int i2 = this.b;
            final long j = this.c;
            dialogManager.z(strA, true, new vf.g.c() { // from class: com.kiyo.mobile.ui.me.user.activity.j1
                public final void a() {
                    UserInfoActivity.b.c(userInfoActivity, i2, j, str, i);
                }
            });
        }
    }

    public static final class c implements vf.g.c {
        c() {
        }

        public void a() {
            UserInfoActivity.this.getDialogManager().f();
            ActivityUserInfoBinding activityUserInfoBinding = UserInfoActivity.this.q;
            if (activityUserInfoBinding == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding = null;
            }
            activityUserInfoBinding.cardFollow.setEnabled(false);
            UserInfoActivity.this.getDialogManager().D();
            IPraiseCore core = CoreManager.getCore(IPraiseCore.class);
            if (core != null) {
                core.cancelPraise(String.valueOf(UserInfoActivity.this.a), true);
            }
        }

        public void onCancel() {
            ActivityUserInfoBinding activityUserInfoBinding = UserInfoActivity.this.q;
            if (activityUserInfoBinding == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding = null;
            }
            activityUserInfoBinding.cardFollow.setEnabled(true);
            UserInfoActivity.this.getDialogManager().f();
        }
    }

    public static final void C3(vh.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final eh.w E3(boolean z, UserInfoActivity userInfoActivity, Boolean bool) {
        kotlin.jvm.internal.r.h(bool, "it");
        if (z) {
            return eh.s.h(bool);
        }
        IPraiseCore core = CoreManager.getCore(IPraiseCore.class);
        if (core != null) {
            core.isPraised(String.valueOf(userInfoActivity.a));
        }
        return userInfoActivity.getMvpPresenter().u(String.valueOf(userInfoActivity.a));
    }

    public static final void G4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().p(String.valueOf(userInfoActivity.a), 1);
    }

    public static final eh.w I3(vh.l lVar, Object obj) {
        kotlin.jvm.internal.r.h(obj, "p0");
        return (eh.w) lVar.invoke(obj);
    }

    public static final void I4(UserInfoActivity userInfoActivity) {
        userInfoActivity.n4();
    }

    public static final eh.w J3(UserInfoActivity userInfoActivity, Boolean bool) {
        kotlin.jvm.internal.r.h(bool, "it");
        return userInfoActivity.getMvpPresenter().X(userInfoActivity.a);
    }

    public static final void J4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().e0(userInfoActivity.a, 2);
    }

    public static final void K4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().e0(userInfoActivity.a, 1);
    }

    public static final eh.w L3(vh.l lVar, Object obj) {
        kotlin.jvm.internal.r.h(obj, "p0");
        return (eh.w) lVar.invoke(obj);
    }

    public static final void M4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().e0(userInfoActivity.a, 4);
    }

    public static final void N4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().e0(userInfoActivity.a, 8);
    }

    public static final void O3(UserInfoActivity userInfoActivity) {
        userInfoActivity.k = false;
        userInfoActivity.l = false;
        ActivityUserInfoBinding activityUserInfoBinding = userInfoActivity.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.animateImageview.v();
    }

    public static final void P3(UserInfoActivity userInfoActivity) {
        if (userInfoActivity.k) {
            userInfoActivity.l = true;
        }
    }

    private final void R3(boolean z) {
        ActivityUserInfoBinding activityUserInfoBinding = null;
        if (!z) {
            ActivityUserInfoBinding activityUserInfoBinding2 = this.q;
            if (activityUserInfoBinding2 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding2 = null;
            }
            activityUserInfoBinding2.content.setLayerType(0, (Paint) null);
            ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
            if (activityUserInfoBinding3 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding3 = null;
            }
            activityUserInfoBinding3.cardChat.setLayerType(0, (Paint) null);
            ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
            if (activityUserInfoBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityUserInfoBinding = activityUserInfoBinding4;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityUserInfoBinding.icBan);
            return;
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_195);
        ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
        if (activityUserInfoBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding5 = null;
        }
        of.h.K(activityUserInfoBinding5.icBan, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_ban), dimensionPixelOffset, dimensionPixelOffset);
        ActivityUserInfoBinding activityUserInfoBinding6 = this.q;
        if (activityUserInfoBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding6 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding6.icBan);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        ActivityUserInfoBinding activityUserInfoBinding7 = this.q;
        if (activityUserInfoBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding7 = null;
        }
        activityUserInfoBinding7.content.setLayerType(2, paint);
        ActivityUserInfoBinding activityUserInfoBinding8 = this.q;
        if (activityUserInfoBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityUserInfoBinding = activityUserInfoBinding8;
        }
        activityUserInfoBinding.cardChat.setLayerType(2, paint);
    }

    private final void T3(UserInfo userInfo) throws UnsupportedOperationException {
        if (this.m || this.j || userInfo == null || userInfo.isBlock()) {
            return;
        }
        ActivityUserInfoBinding activityUserInfoBinding = null;
        if (userInfo.getCarVapUrl() != null) {
            String carVapUrl = userInfo.getCarVapUrl();
            kotlin.jvm.internal.r.g(carVapUrl, "getCarVapUrl(...)");
            if (carVapUrl.length() > 0) {
                this.j = true;
                this.k = true;
                ActivityUserInfoBinding activityUserInfoBinding2 = this.q;
                if (activityUserInfoBinding2 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityUserInfoBinding2 = null;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding2.animateImageview);
                ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
                if (activityUserInfoBinding3 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                } else {
                    activityUserInfoBinding = activityUserInfoBinding3;
                }
                AnimationPlayerView.x(activityUserInfoBinding.animateImageview, userInfo.getCarVapUrl(), null, null, userInfo.getCarVoiceUrl(), userInfo.getCarCustomize(), 6, null);
                return;
            }
        }
        if (userInfo.getCarUrl() != null) {
            String carUrl = userInfo.getCarUrl();
            kotlin.jvm.internal.r.g(carUrl, "getCarUrl(...)");
            if (carUrl.length() > 0) { // [ROLE: Store / Equip / Wear]
                this.j = true;
                this.k = true;
                ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
                if (activityUserInfoBinding4 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityUserInfoBinding4 = null;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding4.animateImageview);
                ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
                if (activityUserInfoBinding5 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                } else {
                    activityUserInfoBinding = activityUserInfoBinding5;
                }
                AnimationPlayerView.x(activityUserInfoBinding.animateImageview, null, DESUtils.DESAndBase64DecryptByCar(userInfo.getCarUrl()), null, userInfo.getCarVoiceUrl(), userInfo.getCarCustomize(), 5, null);
            }
        }
    }

    public static final void T4(UserInfoActivity userInfoActivity) {
        cd.a.e.a().l();
        userInfoActivity.getMvpPresenter().e0(userInfoActivity.a, 9);
    }

    public static final void U4(UserInfoActivity userInfoActivity) {
        userInfoActivity.Y2(2, userInfoActivity.a);
    }

    private final void V3() {
        ActivityUserInfoBinding activityUserInfoBinding = null;
        if (this.m) {
            ActivityUserInfoBinding activityUserInfoBinding2 = this.q;
            if (activityUserInfoBinding2 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding2 = null;
            }
            activityUserInfoBinding2.btnBuy.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.c0
                public final void onClick(View view) {
                    UserInfoActivity.W3(this.a, view);
                }
            });
            ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
            if (activityUserInfoBinding3 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityUserInfoBinding = activityUserInfoBinding3;
            }
            activityUserInfoBinding.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.d0
                public final void onClick(View view) {
                    UserInfoActivity.X3(this.a, view);
                }
            });
            return;
        }
        ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
        if (activityUserInfoBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding4 = null;
        }
        activityUserInfoBinding4.animateImageview.k(this);
        ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
        if (activityUserInfoBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding5 = null;
        }
        activityUserInfoBinding5.animateImageview.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.e0
            public final void onClick(View view) {
                UserInfoActivity.d4(this.a, view);
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding6 = this.q;
        if (activityUserInfoBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding6 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.k(activityUserInfoBinding6.cardFollow, new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.f0
            public final Object invoke(Object obj) {
                return UserInfoActivity.f4(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding7 = this.q;
        if (activityUserInfoBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding7 = null;
        }
        activityUserInfoBinding7.cardChat.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.ui.me.user.activity.g0
            public final void onClick(View view) {
                UserInfoActivity.j4(this.a, view);
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding8 = this.q;
        if (activityUserInfoBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding8 = null;
        }
        UserInfoHeadView userInfoHeadView = activityUserInfoBinding8.headView;
        userInfoHeadView.R();
        userInfoHeadView.O(this);
        userInfoHeadView.getVoiceBar().r(this);
        ActivityUserInfoBinding activityUserInfoBinding9 = this.q;
        if (activityUserInfoBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityUserInfoBinding = activityUserInfoBinding9;
        }
        activityUserInfoBinding.appbarView.addOnOffsetChangedListener(this);
    }

    public static final void W3(UserInfoActivity userInfoActivity, View view) {
        userInfoActivity.l4();
    }

    public static final void X3(UserInfoActivity userInfoActivity, View view) {
        userInfoActivity.finish();
    }

    public static final void X4(UserInfoActivity userInfoActivity) {
        userInfoActivity.Y2(3, userInfoActivity.a);
    }

    private final void Y2(int i, long j) {
        CommonSelectPopupDialog commonSelectPopupDialogC = BanSelectReasonDialog.h.c(new b(i, j));
        this.g = commonSelectPopupDialogC;
        showDialogFragment(commonSelectPopupDialogC);
    }

    public static final void Y4(UserInfoActivity userInfoActivity) {
        userInfoActivity.Y2(4, userInfoActivity.a);
    }

    private final void b5() {
        UserRecordVoiceDialog userRecordVoiceDialogA = UserRecordVoiceDialog.r.a();
        userRecordVoiceDialogA.V5(new vh.p() { // from class: com.kiyo.mobile.ui.me.user.activity.b1
            public final Object invoke(Object obj, Object obj2) {
                return UserInfoActivity.c5(this.a, ((Integer) obj).intValue(), (String) obj2);
            }
        });
        showDialogFragment(userRecordVoiceDialogA);
    }

    public static final kotlin.q c5(UserInfoActivity userInfoActivity, int i, String str) {
        kotlin.jvm.internal.r.h(str, "audioPath");
        userInfoActivity.getDialogManager().F("", false);
        userInfoActivity.getMvpPresenter().m0(str);
        return kotlin.q.a;
    }

    public static final void d3(UserInfoActivity userInfoActivity) {
        userInfoActivity.b5();
    }

    public static final void d4(UserInfoActivity userInfoActivity, View view) {
        UserInfo userInfo = userInfoActivity.b;
        if ((userInfo == null || !userInfo.isBlock()) && !userInfoActivity.l) {
            ActivityUserInfoBinding activityUserInfoBinding = userInfoActivity.q;
            if (activityUserInfoBinding == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding = null;
            }
            activityUserInfoBinding.animateImageview.v();
        }
    }

    private final void e5(long j, int i) {
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.headView.getVoiceBar().release();
        o.m(this, j, i, null, 0, false, 56, null);
    }

    public static final kotlin.q f4(final UserInfoActivity userInfoActivity, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.v0
            public final Object invoke(Object obj) {
                return UserInfoActivity.g4(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q g4(UserInfoActivity userInfoActivity, View view) {
        userInfoActivity.m3();
        return kotlin.q.a;
    }

    private final void g5() {
        UserInfo userInfo;
        UserInfo userInfo2 = this.b;
        if ((userInfo2 == null || !userInfo2.isBlock()) && (userInfo = this.b) != null) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            long uid = userInfo.getUid();
            if (currentRoomInfo == null) {
                e5(uid, 3);
                return;
            }
            if (!currentRoomInfo.isVideoRoom()) {
                e5(uid, 3);
                return;
            }
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                toast(R.string.on_live_can_not_skip_room);
            } else if (AvRoomDataManager.get().isOwnerOnMic()) {
                toast(R.string.connect_to_anchor_can_not_skip);
            } else {
                e5(uid, 3);
            }
        }
    }

    public static final void i5(Context context, long j) {
        r.b(context, j);
    }

    private final void initiate() {
        DressUpInfo dressUpInfo;
        IUserCore core;
        if (!this.m && (core = CoreManager.getCore(IUserCore.class)) != null) {
            core.requestUserInfoWithVisit(this.a);
        }
        final boolean zIsMyself = getMvpPresenter().isMyself(this.a);
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        ActivityUserInfoBinding activityUserInfoBinding2 = null;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.toolbar.setRightBtnImage(zIsMyself ? R.mipmap.ic_me_edit : R.mipmap.ic_user_more);
        ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
        if (activityUserInfoBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding3 = null;
        }
        activityUserInfoBinding3.toolbar.setOnRightImgBtnClickListener(new AppToolBar$b() { // from class: com.kiyo.mobile.ui.me.user.activity.s0
            @Override // com.juxiao.androidx.widget.AppToolBar$b
            public final void a() {
                UserInfoActivity.o3(this.a);
            }
        });
        ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
        if (activityUserInfoBinding4 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding4 = null;
        }
        back(activityUserInfoBinding4.toolbar);
        ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
        if (activityUserInfoBinding5 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding5 = null;
        }
        activityUserInfoBinding5.groupBtnContainer.setVisibility(zIsMyself ? 8 : 0);
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new TabInfo(1, getString(R.string.menu_medal)));
        arrayList.add(new TabInfo(2, getString(R.string.headwear)));
        arrayList.add(new TabInfo(3, getString(R.string.car)));
        arrayList.add(new TabInfo(4, getString(R.string.gift)));
        this.c.add(UserInfoMedalListFragment.k.a(this.m, this.a));
        ArrayList arrayList2 = this.c;
        UserInfoDressUpListFragment.a aVar = UserInfoDressUpListFragment.m;
        UserInfoDressUpListFragment userInfoDressUpListFragmentA = aVar.a(this.m, 0, this.a);
        userInfoDressUpListFragmentA.c6(this);
        arrayList2.add(userInfoDressUpListFragmentA);
        ArrayList arrayList3 = this.c;
        UserInfoDressUpListFragment userInfoDressUpListFragmentA2 = aVar.a(this.m, 1, this.a);
        userInfoDressUpListFragmentA2.c6(this);
        arrayList3.add(userInfoDressUpListFragmentA2);
        this.c.add(UserInfoGiftListFragment.k.a(zIsMyself, this.m, this.a));
        pb.g gVar = new pb.g(arrayList);
        gVar.j(this);
        rc.b bVar = new rc.b(this);
        bVar.setAdapter(gVar);
        bVar.setAdjustMode(true);
        ActivityUserInfoBinding activityUserInfoBinding6 = this.q;
        if (activityUserInfoBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding6 = null;
        }
        activityUserInfoBinding6.tabIndicator.setNavigator(bVar);
        ActivityUserInfoBinding activityUserInfoBinding7 = this.q;
        if (activityUserInfoBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding7 = null;
        }
        activityUserInfoBinding7.vpContent.setAdapter(new k1(this, this.c));
        ActivityUserInfoBinding activityUserInfoBinding8 = this.q;
        if (activityUserInfoBinding8 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding8 = null;
        }
        activityUserInfoBinding8.vpContent.setOffscreenPageLimit(2);
        ActivityUserInfoBinding activityUserInfoBinding9 = this.q;
        if (activityUserInfoBinding9 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding9 = null;
        }
        MagicIndicator magicIndicator = activityUserInfoBinding9.tabIndicator;
        ActivityUserInfoBinding activityUserInfoBinding10 = this.q;
        if (activityUserInfoBinding10 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding10 = null;
        }
        oc.c.b(magicIndicator, activityUserInfoBinding10.vpContent);
        eh.s sVarH = eh.s.h(Boolean.TRUE);
        final vh.l lVar = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.f1
            public final Object invoke(Object obj) {
                return UserInfoActivity.E3(zIsMyself, this, (Boolean) obj);
            }
        };
        eh.s sVarF = sVarH.f(new ih.h() { // from class: com.kiyo.mobile.ui.me.user.activity.g1
            public final Object apply(Object obj) {
                return UserInfoActivity.I3(lVar, obj);
            }
        });
        final vh.l lVar2 = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.h1
            public final Object invoke(Object obj) {
                return UserInfoActivity.J3(this.a, (Boolean) obj);
            }
        };
        eh.s sVarF2 = sVarF.f(new ih.h() { // from class: com.kiyo.mobile.ui.me.user.activity.i1
            public final Object apply(Object obj) {
                return UserInfoActivity.L3(lVar2, obj);
            }
        });
        final vh.l lVar3 = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.x
            public final Object invoke(Object obj) {
                return UserInfoActivity.p3(this.a, (Boolean) obj);
            }
        };
        eh.s sVarF3 = sVarF2.f(new ih.h() { // from class: com.kiyo.mobile.ui.me.user.activity.y
            public final Object apply(Object obj) {
                return UserInfoActivity.s3(lVar3, obj);
            }
        });
        final vh.l lVar4 = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.z
            public final Object invoke(Object obj) {
                return UserInfoActivity.u3(this.a, (Boolean) obj);
            }
        };
        eh.s sVarF4 = sVarF3.f(new ih.h() { // from class: com.kiyo.mobile.ui.me.user.activity.a0
            public final Object apply(Object obj) {
                return UserInfoActivity.w3(lVar4, obj);
            }
        });
        final vh.l lVar5 = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.b0
            public final Object invoke(Object obj) {
                return UserInfoActivity.x3((Boolean) obj);
            }
        };
        ih.g gVar2 = new ih.g() { // from class: com.kiyo.mobile.ui.me.user.activity.c1
            public final void accept(Object obj) {
                UserInfoActivity.y3(lVar5, obj);
            }
        };
        final vh.l lVar6 = new vh.l() { // from class: com.kiyo.mobile.ui.me.user.activity.d1
            public final Object invoke(Object obj) {
                return UserInfoActivity.z3((Throwable) obj);
            }
        };
        addDisposable(sVarF4.k(gVar2, new ih.g() { // from class: com.kiyo.mobile.ui.me.user.activity.e1
            public final void accept(Object obj) {
                UserInfoActivity.C3(lVar6, obj);
            }
        }));
        if (zIsMyself) {
            ActivityUserInfoBinding activityUserInfoBinding11 = this.q;
            if (activityUserInfoBinding11 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding11 = null;
            }
            activityUserInfoBinding11.headView.setVisitorNewVisible(!DemoCache.readHasClickUserVisitors());
            CoreManager.getCore(IVipCore.class).getVipGrade(((AbstractMvpActivity) this).TAG, 1);
        } else {
            ActivityUserInfoBinding activityUserInfoBinding12 = this.q;
            if (activityUserInfoBinding12 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding12 = null;
            }
            activityUserInfoBinding12.headView.setVisitorNewVisible(false);
        }
        ActivityUserInfoBinding activityUserInfoBinding13 = this.q;
        if (activityUserInfoBinding13 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding13 = null;
        }
        com.tongdaxing.erban.libcommon.ext.b.m(activityUserInfoBinding13.gPreview, this.m);
        ActivityUserInfoBinding activityUserInfoBinding14 = this.q;
        if (activityUserInfoBinding14 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityUserInfoBinding2 = activityUserInfoBinding14;
        }
        TextView textView = activityUserInfoBinding2.btnBuy;
        DressUpInfo dressUpInfo2 = this.p;
        textView.setText(getString(((dressUpInfo2 == null || !dressUpInfo2.isPurchased()) && ((dressUpInfo = this.p) == null || !dressUpInfo.isPurchasedAndWear())) ? R.string.buy_for_myself : R.string.txt_renewal_fee));
    }

    public static final void j4(UserInfoActivity userInfoActivity, View view) {
        UserInfo userInfo = userInfoActivity.b;
        if (userInfo == null || !userInfo.isBlock()) {
            userInfoActivity.getMvpPresenter().Y(userInfoActivity, userInfoActivity.getMvpPresenter().b0(userInfoActivity.a), userInfoActivity.a);
        }
    }

    private final void j5() {
        UserInfo userInfo;
        UserInfo userInfo2 = this.b;
        if ((userInfo2 == null || !userInfo2.isBlock()) && (userInfo = this.b) != null) {
            RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
            if (currentRoomInfo != null && currentRoomInfo.isVideoRoom()) {
                if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                    toast(R.string.on_live_can_not_skip_room);
                    return;
                } else if (AvRoomDataManager.get().isOwnerOnMic()) {
                    toast(R.string.connect_to_anchor_can_not_skip);
                    return;
                }
            }
            getMvpPresenter().x(String.valueOf(userInfo.getUid()));
        }
    }

    private final void k4(UserInfo userInfo) {
        String picUrl;
        if (userInfo == null) {
            return;
        }
        boolean zIsMyself = getMvpPresenter().isMyself(this.a);
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        ActivityUserInfoBinding activityUserInfoBinding2 = null;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.r.g(lifecycle, "<get-lifecycle>(...)");
        userInfoHeadView.t0(userInfo, zIsMyself, lifecycle);
        R3(userInfo.isBlock());
        if (!this.m || this.o != 7) {
            String floatScreenUrl = userInfo.getFloatScreenUrl();
            if (floatScreenUrl != null) {
                if (floatScreenUrl.length() <= 0) {
                    floatScreenUrl = null;
                }
                if (floatScreenUrl != null) {
                    ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
                    if (activityUserInfoBinding3 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        activityUserInfoBinding2 = activityUserInfoBinding3;
                    }
                    activityUserInfoBinding2.floatScreenView.i(floatScreenUrl);
                    return;
                }
                return;
            }
            return;
        }
        DressUpInfo dressUpInfo = this.p;
        if (dressUpInfo == null || (picUrl = dressUpInfo.getPicUrl()) == null) {
            return;
        }
        if (picUrl.length() <= 0) {
            picUrl = null;
        }
        if (picUrl != null) {
            ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
            if (activityUserInfoBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityUserInfoBinding2 = activityUserInfoBinding4;
            }
            activityUserInfoBinding2.floatScreenView.i(picUrl);
        }
    }

    private final void k5(boolean z) {
        this.f = z;
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        ActivityUserInfoBinding activityUserInfoBinding2 = null;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.tvFollow.setText(getString(z ? R.string.has_attention : R.string.attention));
        ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
        if (activityUserInfoBinding3 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding3 = null;
        }
        activityUserInfoBinding3.tvFollow.setTextColor(androidx.core.content.a.getColor(this, z ? R.color.color_ffd4d4d4 : R.color.color_FFB96A1B));
        if (z) {
            ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
            if (activityUserInfoBinding4 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding4 = null;
            }
            activityUserInfoBinding4.ivFollow.setImageResource(R.mipmap.ic_user_info_attention);
            ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
            if (activityUserInfoBinding5 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityUserInfoBinding2 = activityUserInfoBinding5;
            }
            activityUserInfoBinding2.ivFollow.clearColorFilter();
            return;
        }
        ActivityUserInfoBinding activityUserInfoBinding6 = this.q;
        if (activityUserInfoBinding6 == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding6 = null;
        }
        activityUserInfoBinding6.ivFollow.setImageResource(R.mipmap.ic_user_info_not_attention);
        ActivityUserInfoBinding activityUserInfoBinding7 = this.q;
        if (activityUserInfoBinding7 == null) {
            kotlin.jvm.internal.r.z("_binding");
        } else {
            activityUserInfoBinding2 = activityUserInfoBinding7;
        }
        activityUserInfoBinding2.ivFollow.setColorFilter(androidx.core.content.a.getColor(this, R.color.color_FFB96A1B));
    }

    private final void l4() {
        final DressUpInfo dressUpInfo = this.p;
        if (dressUpInfo != null) {
            String string = getString(R.string.buy_mail_item, new Object[]{String.valueOf(dressUpInfo.getGoldPrice()), dressUpInfo.getDressUpName(this.o), dressUpInfo.getEffectiveTime()});
            kotlin.jvm.internal.r.g(string, "getString(...)");
            getDialogManager().z(string, true, new vf.g.c() { // from class: com.kiyo.mobile.ui.me.user.activity.i0
                public final void a() {
                    UserInfoActivity.m4(this.a, dressUpInfo);
                }
            });
        }
    }

    private final void m3() {
        if (this.f) {
            String string = getString(getMvpPresenter().b0(this.a) ? R.string.cancel_attention_tip : R.string.ensure_cancel_attention);
            kotlin.jvm.internal.r.g(string, "getString(...)");
            getDialogManager().z(string, true, new c());
            return;
        }
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(false);
        getDialogManager().D();
        IPraiseCore core = CoreManager.getCore(IPraiseCore.class);
        if (core != null) {
            core.praise(String.valueOf(this.a));
        }
    }

    public static final void m4(UserInfoActivity userInfoActivity, DressUpInfo dressUpInfo) {
        userInfoActivity.getDialogManager().D();
        userInfoActivity.getMvpPresenter().onPurseDressUpWithoutRefresh(userInfoActivity.o, dressUpInfo.getIsPurse(), dressUpInfo.getDressUpId(userInfoActivity.o));
    }

    private final void n4() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new uf.a(getString(R.string.report_rule_political), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.w0
            public final void onClick() {
                UserInfoActivity.p4(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_vulgar), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.x0
            public final void onClick() {
                UserInfoActivity.r4(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_adv), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.y0
            public final void onClick() {
                UserInfoActivity.s4(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.report_rule_attack), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.z0
            public final void onClick() {
                UserInfoActivity.u4(this.a);
            }
        }));
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    public static final void o3(UserInfoActivity userInfoActivity) {
        if (userInfoActivity.m) {
            return;
        }
        if (userInfoActivity.getMvpPresenter().isMyself(userInfoActivity.a)) {
            com.kiyo.mobile.utils.h.d(userInfoActivity, userInfoActivity.a);
        } else {
            userInfoActivity.x4();
        }
    }

    public static final eh.w p3(UserInfoActivity userInfoActivity, Boolean bool) {
        eh.s sVarO;
        kotlin.jvm.internal.r.h(bool, "it");
        UserInfo userInfo = userInfoActivity.b;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null && (sVarO = userInfoActivity.getMvpPresenter().O(userInfoActivity.a)) != null) {
                return sVarO;
            }
        }
        return userInfoActivity.getMvpPresenter().N(userInfoActivity.a);
    }

    public static final void p4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().B(1, userInfoActivity.a, 1);
    }

    public static final void r4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().B(1, userInfoActivity.a, 2);
    }

    public static final eh.w s3(vh.l lVar, Object obj) {
        kotlin.jvm.internal.r.h(obj, "p0");
        return (eh.w) lVar.invoke(obj);
    }

    public static final void s4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().B(1, userInfoActivity.a, 3);
    }

    public static final eh.w u3(UserInfoActivity userInfoActivity, Boolean bool) {
        kotlin.jvm.internal.r.h(bool, "it");
        return userInfoActivity.getMvpPresenter().S(String.valueOf(userInfoActivity.a));
    }

    public static final void u4(UserInfoActivity userInfoActivity) {
        userInfoActivity.getMvpPresenter().B(1, userInfoActivity.a, 4);
    }

    public static final eh.w w3(vh.l lVar, Object obj) {
        kotlin.jvm.internal.r.h(obj, "p0");
        return (eh.w) lVar.invoke(obj);
    }

    public static final kotlin.q x3(Boolean bool) {
        return kotlin.q.a;
    }

    private final void x4() {
        String string = getString(this.d ? R.string.remove_to_personal_black_list : R.string.add_to_personal_black_list);
        kotlin.jvm.internal.r.g(string, "getString(...)");
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new uf.a(string, new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.j0
            public final void onClick() {
                UserInfoActivity.y4(this.a);
            }
        }));
        arrayList.add(new uf.a(getString(R.string.dialog_user_info_report_text), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.k0
            public final void onClick() {
                UserInfoActivity.I4(this.a);
            }
        }));
        if (getMvpPresenter().isOuterTube()) {
            arrayList.add(ButtonItemFactory.v(this, getString(R.string.official_reset_nick), getString(R.string.official_reset_nick_tip), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.l0
                public final void onClick() {
                    UserInfoActivity.J4(this.a);
                }
            }));
            arrayList.add(ButtonItemFactory.v(this, getString(R.string.official_reset_avater), getString(R.string.official_reset_avater_tip), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.m0
                public final void onClick() {
                    UserInfoActivity.K4(this.a);
                }
            }));
            arrayList.add(ButtonItemFactory.v(this, getString(R.string.official_reset_user_desc), getString(R.string.official_reset_user_desc_tip), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.n0
                public final void onClick() {
                    UserInfoActivity.M4(this.a);
                }
            }));
            arrayList.add(ButtonItemFactory.v(this, getString(R.string.official_reset_user_album), getString(R.string.official_reset_user_album_tip), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.o0
                public final void onClick() {
                    UserInfoActivity.N4(this.a);
                }
            }));
            arrayList.add(ButtonItemFactory.v(this, getString(R.string.official_reset_user_voice), getString(R.string.official_reset_user_voice_tip), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.p0
                public final void onClick() {
                    UserInfoActivity.T4(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.ban_type_account), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.q0
                public final void onClick() {
                    UserInfoActivity.U4(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.ban_type_upmic), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.r0
                public final void onClick() {
                    UserInfoActivity.X4(this.a);
                }
            }));
            arrayList.add(new uf.a(getString(R.string.ban_type_public_chat), new uf.a.a() { // from class: com.kiyo.mobile.ui.me.user.activity.t0
                public final void onClick() {
                    UserInfoActivity.Y4(this.a);
                }
            }));
        }
        getDialogManager().s(arrayList, getString(R.string.cancel), true);
    }

    public static final void y3(vh.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public static final void y4(final UserInfoActivity userInfoActivity) {
        if (userInfoActivity.d) {
            userInfoActivity.getMvpPresenter().g0(String.valueOf(userInfoActivity.a));
        } else {
            userInfoActivity.getDialogManager().z(userInfoActivity.getString(R.string.add_to_personal_black_list_has_no_chat), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.me.user.activity.a1
                public final void a() {
                    UserInfoActivity.G4(this.a);
                }
            });
        }
    }

    public static final kotlin.q z3(Throwable th) {
        return kotlin.q.a;
    }

    @Override // gc.e
    public void D4() {
        if (getMvpPresenter().isMyself(this.a)) {
            CoreManager.getCore(IUserCore.class).requestUserInfo(this.a);
        }
    }

    @Override // rb.b
    public void E4() {
        super.E4();
        Intent intent = new Intent();
        intent.putExtra("DRESS_TYPE", this.o);
        kotlin.q qVar = kotlin.q.a;
        setResult(-1, intent);
        finish();
    }

    @Override // rb.b
    public void K2() {
        UserInfo userInfo = this.b;
        if (userInfo != null) {
            userInfo.setBlock(true);
        }
        R3(true);
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void W4() {
        runOnUiThread(new Runnable() { // from class: com.kiyo.mobile.ui.me.user.activity.w
            public final void run() {
                UserInfoActivity.P3(this.a);
            }
        });
    }

    @Override // rb.b
    public void Y0() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.a);
    }

    @Override // rb.b
    public void Z2(InRoomInfo inRoomInfo) {
        if (inRoomInfo != null) {
            e5(inRoomInfo.getInRoomUid(), inRoomInfo.getInRoomType());
            return;
        }
        toast(R.string.not_in_room);
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.headView.getTrackLive().a();
        UserInfo userInfo = this.b;
        if (userInfo != null) {
            userInfo.setInRoomUid(0L);
            userInfo.setInRoomType(0);
        }
    }

    @Override // pb.g.b
    public void a(int i) {
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.vpContent.setCurrentItem(i);
    }

    @Override // rb.b
    public void b() {
        finish();
        WalletActivity.a.b(WalletActivity.w, this, false, true, 2, null);
    }

    @Override // rb.b
    public void b1(GiftInfo giftInfo) {
        this.i = giftInfo;
        if (giftInfo != null) {
            showDialogFragment(BecomeCoupleDialog.e.a(giftInfo.getGiftName(), giftInfo.getPicUrl()));
        }
    }

    public boolean blackStatusBar() {
        return false;
    }

    public final void c3() {
        if (com.tongdaxing.erban.libcommon.permission.a.g(this, new String[]{"android.permission.RECORD_AUDIO"})) {
            b5();
        } else {
            checkPermission(new PermissionActivity.a() { // from class: com.kiyo.mobile.ui.me.user.activity.u0
                public final void a() {
                    UserInfoActivity.d3(this.a);
                }
            }, R.string.ask_again, new String[]{"android.permission.RECORD_AUDIO"});
        }
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.h1
    public void d(int i) {
        VipGradeInfo vipGradeInfo;
        VipDetailInfo vip;
        UserInfo userInfo;
        boolean zIsMyself = getMvpPresenter().isMyself(this.a);
        String str = null;
        switch (i) {
            case R.id.couple_view:
                UserInfo userInfo2 = this.b;
                if (userInfo2 == null || !userInfo2.isBlock()) {
                    l3();
                }
                break;
            case R.id.gp_fans:
                UserInfo userInfo3 = this.b;
                if ((userInfo3 == null || !userInfo3.isBlock()) && zIsMyself) {
                    FansListActivity.B2(this);
                }
                break;
            case R.id.gp_follow:
                UserInfo userInfo4 = this.b;
                if ((userInfo4 == null || !userInfo4.isBlock()) && zIsMyself) {
                    AttentionListActivity.A2(this);
                }
                break;
            case R.id.gp_visitor:
                UserInfo userInfo5 = this.b;
                if ((userInfo5 == null || !userInfo5.isBlock()) && zIsMyself && (vipGradeInfo = this.h) != null) {
                    DemoCache.clickUserVisitors();
                    String str2 = this.q;
                    if (str2 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        str = str2;
                    }
                    int vipGrade = 0;
                    str.headView.setVisitorNewVisible(false);
                    int vipGrade2 = vipGradeInfo.getVipGrade();
                    UserInfo userInfo6 = this.b;
                    if (userInfo6 != null && (vip = userInfo6.getVip()) != null) {
                        vipGrade = vip.getVipGrade();
                    }
                    if (vipGrade2 > vipGrade) { // [ROLE: VIP / CP / Paid]
                        VipAdDialog vipAdDialogA = VipAdDialog.m.a(this.h, 1);
                        vipAdDialogA.U5(this);
                        showDialogFragment(vipAdDialogA);
                    } else {
                        VisitorsListActivity.d.a(this);
                    }
                }
                break;
            case R.id.home_live:
                g5();
                break;
            case R.id.ic_label_game:
                FirebaseStatisticManager.onFirebaseEvent("label_game_click");
                RoomGameLevelDialog.a aVar = RoomGameLevelDialog.j;
                UserInfo userInfo7 = this.b;
                String strValueOf = String.valueOf(userInfo7 != null ? userInfo7.getUid() : 0L);
                UserInfo userInfo8 = this.b;
                showDialogFragment(aVar.a(strValueOf, userInfo8 != null ? userInfo8.getNick() : null));
                break;
            case R.id.iv_supporter_next:
                UserInfo userInfo9 = this.b;
                if (userInfo9 == null || !userInfo9.isBlock()) {
                    VideoRankListActivity.a aVar2 = VideoRankListActivity.h;
                    long j = this.a;
                    aVar2.a(this, j, j);
                }
                break;
            case R.id.supporter_rank_view:
                UserInfo userInfo10 = this.b;
                if (userInfo10 == null || !userInfo10.isBlock()) {
                    VideoRankListActivity.a aVar3 = VideoRankListActivity.h;
                    long j2 = this.a;
                    aVar3.a(this, j2, j2);
                }
                break;
            case R.id.track_live:
                j5();
                break;
            case R.id.view_guild:
                UserInfo userInfo11 = this.b;
                if ((userInfo11 == null || !userInfo11.isBlock()) && zIsMyself && (userInfo = this.b) != null) {
                    if (!userInfo.isGuildManager()) {
                        CommonWebViewActivity.C.b(this, BaseUrl.getAnchorAuthenticationUrl());
                    } else {
                        CommonWebViewActivity.C.b(this, BaseUrl.getAgencyCenterUrl());
                    }
                }
                break;
        }
    }

    public final void g3(DressUpInfo dressUpInfo) throws UnsupportedOperationException {
        if (dressUpInfo != null) {
            ActivityUserInfoBinding activityUserInfoBinding = null;
            if (dressUpInfo.isHasVapPic()) {
                String vapUrl = dressUpInfo.getVapUrl();
                kotlin.jvm.internal.r.g(vapUrl, "getVapUrl(...)");
                if (vapUrl.length() > 0) {
                    ActivityUserInfoBinding activityUserInfoBinding2 = this.q;
                    if (activityUserInfoBinding2 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                        activityUserInfoBinding2 = null;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding2.animateImageview);
                    ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
                    if (activityUserInfoBinding3 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        activityUserInfoBinding = activityUserInfoBinding3;
                    }
                    AnimationPlayerView.x(activityUserInfoBinding.animateImageview, dressUpInfo.getVapUrl(), null, null, dressUpInfo.getVoiceUrl(), null, 22, null);
                    return;
                }
            }
            if (dressUpInfo.isHasVggPic()) {
                String vggUrl = dressUpInfo.getVggUrl();
                kotlin.jvm.internal.r.g(vggUrl, "getVggUrl(...)");
                if (vggUrl.length() > 0) {
                    ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
                    if (activityUserInfoBinding4 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                        activityUserInfoBinding4 = null;
                    }
                    com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding4.animateImageview);
                    ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
                    if (activityUserInfoBinding5 == null) {
                        kotlin.jvm.internal.r.z("_binding");
                    } else {
                        activityUserInfoBinding = activityUserInfoBinding5;
                    }
                    AnimationPlayerView.x(activityUserInfoBinding.animateImageview, null, DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl()), null, dressUpInfo.getVoiceUrl(), dressUpInfo.getCarCustomize(), 5, null);
                }
            }
        }
    }

    public final void getLaborCenterInfo() {
        UserInfo userInfo = this.b;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null && getMvpPresenter().O(this.a) != null) {
                return;
            }
        }
        getMvpPresenter().N(this.a);
    }

    @Override // qb.e
    public void h() {
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.a);
    }

    @Override // com.kiyo.mobile.ui.widget.b
    public void i2() {
        runOnUiThread(new Runnable() { // from class: com.kiyo.mobile.ui.me.user.activity.h0
            public final void run() {
                UserInfoActivity.O3(this.a);
            }
        });
    }

    public final void k3(DressUpInfo dressUpInfo) {
        if (dressUpInfo != null) {
            showDialogFragment(HeadWearDetailDialog.d.a(dressUpInfo));
        }
    }

    public final void l3() {
        UserInfo userInfo = this.b;
        if (userInfo == null) {
            LogUtil.d(((AbstractMvpActivity) this).TAG, "onCoupleClickListener -- userInfo is null.");
            return;
        }
        if (!getMvpPresenter().isMyself(this.a)) {
            if (getMvpPresenter().isMyself(userInfo.getCpUid())) {
                finish();
                return;
            } else {
                r.b(this, userInfo.getCpUid());
                return;
            }
        }
        if (StringUtils.isNotEmpty(userInfo.getCpAvatar())) {
            CoupleListDialog coupleListDialogA = CoupleListDialog.v.a();
            coupleListDialogA.k6(this);
            showDialogFragment(coupleListDialogA);
        } else {
            GiftInfo giftInfo = this.i;
            if (giftInfo != null) {
                showDialogFragment(BecomeCoupleDialog.e.a(giftInfo.getGiftName(), giftInfo.getPicUrl()));
            } else {
                getMvpPresenter().I();
            }
        }
    }

    @Override // rb.b
    public void m() {
        DialogFragment dialogFragment = this.g;
        if (dialogFragment != null) {
            if (!dialogFragment.isAdded()) {
                dialogFragment = null;
            }
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    @Override // com.kiyo.mobile.ui.me.user.fragment.c
    public void m0(DressUpInfo dressUpInfo, int i) throws UnsupportedOperationException {
        kotlin.jvm.internal.r.h(dressUpInfo, "dressUpInfo");
        if (i == 0) {
            k3(dressUpInfo);
        } else {
            if (i != 1) {
                return;
            }
            g3(dressUpInfo);
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i == 10 && i2 == -1) {
            getMvpPresenter().h0(getMvpPresenter().getCurrentUserId(), true);
        }
        super.onActivityResult(i, i2, intent);
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        kotlin.jvm.internal.r.h(str, "likedUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().f();
        if (z) {
            toast(getString(R.string.cancel_attention_success));
        }
        if (!kotlin.jvm.internal.r.c(str, String.valueOf(this.a))) {
            str = null;
        }
        if (str != null) {
            k5(false);
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraiseFaith(String str, String str2) {
        kotlin.jvm.internal.r.h(str2, "cancelUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().f();
        toast(str);
    }

    protected void onCreate(Bundle bundle) throws UnsupportedOperationException {
        super.onCreate(bundle);
        this.n = com.juxiao.androidx.international.utils.a.a(this);
        if (!DemoCache.readIsCanScreenShoot()) {
            getWindow().setFlags(8192, 8192);
        }
        ActivityUserInfoBinding activityUserInfoBindingInflate = ActivityUserInfoBinding.inflate(getLayoutInflater());
        this.q = activityUserInfoBindingInflate;
        setContentView(activityUserInfoBindingInflate.getRoot());
        this.a = getIntent().getLongExtra("USER_ID", 0L);
        this.m = getIntent().getBooleanExtra("IS_PREVIEW", false);
        this.o = getIntent().getIntExtra("PREVIEW_DRESS_UP_TYPE", 0);
        this.p = (DressUpInfo) JsonParser.parseJsonObject(getIntent().getStringExtra("PREVIEW_DRESS_UP_INFO"), DressUpInfo.class);
        if (this.m && this.o == 8) {
            ActivityUserInfoBinding activityUserInfoBinding = this.q;
            if (activityUserInfoBinding == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding = null;
            }
            UserInfoHeadView userInfoHeadView = activityUserInfoBinding.headView;
            boolean z = this.m;
            DressUpInfo dressUpInfo = this.p;
            String backgroundPicUrl = dressUpInfo != null ? dressUpInfo.getBackgroundPicUrl() : null;
            DressUpInfo dressUpInfo2 = this.p;
            String picUrl = dressUpInfo2 != null ? dressUpInfo2.getPicUrl() : null;
            DressUpInfo dressUpInfo3 = this.p;
            userInfoHeadView.i0(z, backgroundPicUrl, picUrl, dressUpInfo3 != null ? dressUpInfo3.getVggUrl() : null);
        }
        IUserCore core = CoreManager.getCore(IUserCore.class);
        this.b = core != null ? core.getCacheUserInfoByUid(this.a, false) : null;
        initiate();
        k4(this.b);
        T3(this.b);
        V3();
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onCurrentUserInfoUpdate(UserInfo userInfo) {
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.b = userInfo;
                getLaborCenterInfo();
                k4(userInfo);
            }
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        VoiceManager.releaseAndStop();
    }

    @Override // rb.b
    public void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.headView.h0(laborInfo, getMvpPresenter().isMyself(this.a));
    }

    @CoreEvent(coreClientClass = IVipClient.class)
    public final void onGetVipGrade(String str, int i, VipGradeInfo vipGradeInfo) {
        kotlin.jvm.internal.r.h(str, "tag");
        kotlin.jvm.internal.r.h(vipGradeInfo, "vipGradeInfo");
        if (kotlin.jvm.internal.r.c(str, ((AbstractMvpActivity) this).TAG) && i == 1) {
            this.h = vipGradeInfo;
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        kotlin.jvm.internal.r.h(str, "uid");
        if (!kotlin.text.q.E(str, String.valueOf(this.a), false)) {
            str = null;
        }
        if (str != null) {
            k5(z);
        }
    }

    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        if (appBarLayout != null) {
            float totalScrollRange = (-i) / appBarLayout.getTotalScrollRange();
            ActivityUserInfoBinding activityUserInfoBinding = null;
            if (totalScrollRange >= 0.99f) {
                ActivityUserInfoBinding activityUserInfoBinding2 = this.q;
                if (activityUserInfoBinding2 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityUserInfoBinding2 = null;
                }
                activityUserInfoBinding2.toolbarBg.setBackgroundResource(R.drawable.shape_white);
                ActivityUserInfoBinding activityUserInfoBinding3 = this.q;
                if (activityUserInfoBinding3 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityUserInfoBinding3 = null;
                }
                activityUserInfoBinding3.toolbar.getIvLeft().setColorFilter(-16777216);
                ActivityUserInfoBinding activityUserInfoBinding4 = this.q;
                if (activityUserInfoBinding4 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                    activityUserInfoBinding4 = null;
                }
                ImageView ivRight = activityUserInfoBinding4.toolbar.getIvRight();
                if (ivRight != null) {
                    ivRight.setColorFilter(-16777216);
                }
                ActivityUserInfoBinding activityUserInfoBinding5 = this.q;
                if (activityUserInfoBinding5 == null) {
                    kotlin.jvm.internal.r.z("_binding");
                } else {
                    activityUserInfoBinding = activityUserInfoBinding5;
                }
                com.tongdaxing.erban.libcommon.ext.b.l(activityUserInfoBinding.toolbar.getLine());
                return;
            }
            ActivityUserInfoBinding activityUserInfoBinding6 = this.q;
            if (activityUserInfoBinding6 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding6 = null;
            }
            activityUserInfoBinding6.toolbarBg.setBackgroundResource(R.drawable.bg_user_info_top);
            ActivityUserInfoBinding activityUserInfoBinding7 = this.q;
            if (activityUserInfoBinding7 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding7 = null;
            }
            activityUserInfoBinding7.toolbar.getIvLeft().clearColorFilter();
            ActivityUserInfoBinding activityUserInfoBinding8 = this.q;
            if (activityUserInfoBinding8 == null) {
                kotlin.jvm.internal.r.z("_binding");
                activityUserInfoBinding8 = null;
            }
            ImageView ivRight2 = activityUserInfoBinding8.toolbar.getIvRight();
            if (ivRight2 != null) {
                ivRight2.clearColorFilter();
            }
            ActivityUserInfoBinding activityUserInfoBinding9 = this.q;
            if (activityUserInfoBinding9 == null) {
                kotlin.jvm.internal.r.z("_binding");
            } else {
                activityUserInfoBinding = activityUserInfoBinding9;
            }
            com.tongdaxing.erban.libcommon.ext.b.h(activityUserInfoBinding.toolbar.getLine());
        }
    }

    protected void onPause() {
        super.onPause();
        cd.a.e.a().l();
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        kotlin.jvm.internal.r.h(str, "likedUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().f();
        if (!kotlin.jvm.internal.r.c(str, String.valueOf(this.a))) {
            str = null;
        }
        if (str != null) {
            if (this.e) {
                toast(getString(R.string.attention_success_tip));
            }
            k5(true);
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraiseFaith(String str, String str2) {
        kotlin.jvm.internal.r.h(str2, "praiseUid");
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.cardFollow.setEnabled(true);
        getDialogManager().f();
        toast(str);
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) throws UnsupportedOperationException {
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.b = userInfo;
                getLaborCenterInfo();
                k4(userInfo);
                T3(userInfo);
            }
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfoWithVisit(UserInfo userInfo) throws UnsupportedOperationException {
        if (userInfo != null) {
            if (userInfo.getUid() != this.a) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.b = userInfo;
                getLaborCenterInfo();
                k4(userInfo);
                T3(userInfo);
            }
        }
    }

    protected void onResume() {
        super.onResume();
        this.e = true;
    }

    protected void onStop() {
        super/*com.tongdaxing.erban.libcommon.base.AbstractMvpActivity*/.onStop();
        this.e = false;
    }

    @Override // rb.b
    public void p2(boolean z, boolean z2, boolean z3) {
        this.d = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rb.b
    public void r3(List list) {
        kotlin.jvm.internal.r.h(list, "datas");
        if (!list.isEmpty()) {
            list = u.B0(list, 5);
        }
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.headView.setupGiftBadgeView(list);
    }

    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.ui.widget.r
    public void u() {
        c3();
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.h1
    public void u0() {
        UserInfo userInfo = this.b;
        if (userInfo == null || !userInfo.isBlock()) {
            MedalListActivity.j.a(this, this.a);
        }
    }

    @Override // rb.b
    public void x(List list) {
        ActivityUserInfoBinding activityUserInfoBinding = this.q;
        if (activityUserInfoBinding == null) {
            kotlin.jvm.internal.r.z("_binding");
            activityUserInfoBinding = null;
        }
        activityUserInfoBinding.headView.setSupporterList(list);
    }

    @Override // qb.e
    public void y(CoupleInfo coupleInfo) {
        kotlin.jvm.internal.r.h(coupleInfo, "coupleInfo");
        UserInfo userInfo = this.b;
        if (userInfo == null || userInfo.getCpUid() != coupleInfo.requireValidUid()) {
            return;
        }
        CoreManager.getCore(IUserCore.class).requestUserInfo(this.a);
    }
}