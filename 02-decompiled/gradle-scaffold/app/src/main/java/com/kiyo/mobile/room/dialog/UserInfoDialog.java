package com.kiyo.mobile.room.dialog;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ThreadUtils;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.tongdaxing.erban.databinding.DialogUserInfoBinding;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomUserRoleBean;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.bean.user.VipDetailInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseClient;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import com.tongdaxing.xchat_framework.util.util.VipResUtil;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: isRoomOwner
 */
public final class UserInfoDialog extends BaseMvpStatusDialogFragment<rb.b, MinePresenter> implements rb.b {
    private final kotlin.f g;
    private final kotlin.f h;
    private final com.tongdaxing.erban.libcommon.ext.e i;
    private final com.tongdaxing.erban.libcommon.ext.v j;
    private UserInfo k;
    private long l;
    private boolean m;
    private boolean n;
    private boolean o;
    private long p;
    static final /* synthetic */ kotlin.reflect.j[] r = {kotlin.jvm.internal.u.i(new PropertyReference1Impl(UserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogUserInfoBinding;", 0)), kotlin.jvm.internal.u.f(new MutablePropertyReference1Impl(UserInfoDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/UserInfoDialogDelegate;", 0))};
    public static final a q = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public static /* synthetic */ UserInfoDialog c(a aVar, long j, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return aVar.b(j, z);
        }

        public final UserInfoDialog a(long j) {
            return c(this, j, false, 2, null);
        }

        public final UserInfoDialog b(long j, boolean z) {
            UserInfoDialog userInfoDialog = new UserInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("USER_ID", j);
            bundle.putBoolean("FORCE_HIDE_GIFT", z);
            userInfoDialog.setArguments(bundle);
            return userInfoDialog;
        }

        private a() {
        }
    }

    public static final class b implements g0 {
        b() {
        }

        @Override // com.kiyo.mobile.room.dialog.g0
        public void R3(UserInfo userInfo) {
            kotlin.jvm.internal.r.h(userInfo, "userInfo");
            g0 g0VarZ6 = UserInfoDialog.this.z6();
            if (g0VarZ6 != null) {
                g0VarZ6.R3(userInfo);
            }
        }

        @Override // com.kiyo.mobile.room.dialog.g0
        public void w1(long j, String str) {
            kotlin.jvm.internal.r.h(str, "userIcon");
            g0 g0VarZ6 = UserInfoDialog.this.z6();
            if (g0VarZ6 != null) {
                g0VarZ6.w1(j, str);
            }
        }

        @Override // com.kiyo.mobile.room.dialog.g0
        public void y1(String str, String str2) {
            g0 g0VarZ6 = UserInfoDialog.this.z6();
            if (g0VarZ6 != null) {
                g0VarZ6.y1(str, str2);
            }
            UserInfoDialog.this.dismiss();
        }

        @Override // com.kiyo.mobile.room.dialog.g0
        public void z3(long j, String str) {
            kotlin.jvm.internal.r.h(str, "nickName");
            g0 g0VarZ6 = UserInfoDialog.this.z6();
            if (g0VarZ6 != null) {
                g0VarZ6.z3(j, str);
            }
        }
    }

    public static final class c implements vh.a {
        final /* synthetic */ Fragment a;

        public c(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            kotlin.jvm.internal.r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogUserInfoBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogUserInfoBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogUserInfoBinding");
        }
    }

    public UserInfoDialog() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.room.dialog.a0
            public final Object invoke() {
                return UserInfoDialog.k6(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.h = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.dialog.b0
            public final Object invoke() {
                return UserInfoDialog.j6(this.a);
            }
        });
        this.i = new com.tongdaxing.erban.libcommon.ext.e(new c(this));
        this.j = new com.tongdaxing.erban.libcommon.ext.v();
    }

    public static final UserInfoDialog A6(long j) {
        return q.a(j);
    }

    private final void B6(boolean z) {
        if (!z) {
            com.tongdaxing.erban.libcommon.ext.b.h(y6().icBan);
            y6().dtBackground.setLayerType(0, (Paint) null);
            y6().ivNobleFrameBg.setLayerType(0, (Paint) null);
            y6().ivFrame.setLayerType(0, (Paint) null);
            y6().ivNobleFrame.setLayerType(0, (Paint) null);
            y6().ivAvatar.setLayerType(0, (Paint) null);
            y6().ivOperate.setLayerType(0, (Paint) null);
            y6().vInfo.setLayerType(0, (Paint) null);
            y6().tvAttention.setLayerType(0, (Paint) null);
            y6().tvAtUser.setLayerType(0, (Paint) null);
            y6().tvUserHome.setLayerType(0, (Paint) null);
            y6().tvSendGift.setLayerType(0, (Paint) null);
            return;
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dp_195);
        of.h.K(y6().icBan, AppGlobalVariable.INSTANCE.getResourceOnlinePathById(R.string.ic_ban), dimensionPixelOffset, dimensionPixelOffset);
        com.tongdaxing.erban.libcommon.ext.b.l(y6().icBan);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        y6().dtBackground.setLayerType(2, paint);
        y6().ivNobleFrameBg.setLayerType(2, paint);
        y6().ivFrame.setLayerType(2, paint);
        y6().ivNobleFrame.setLayerType(2, paint);
        y6().ivAvatar.setLayerType(2, paint);
        y6().ivOperate.setLayerType(2, paint);
        y6().vInfo.setLayerType(2, paint);
        y6().tvAttention.setLayerType(0, (Paint) null);
        y6().tvAtUser.setLayerType(2, paint);
        y6().tvUserHome.setLayerType(2, paint);
        y6().tvSendGift.setLayerType(2, paint);
    }

    public static final void C6(UserInfoDialog userInfoDialog, View view) {
        String avatar;
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo == null || !userInfo.isBlock()) {
            g0 g0VarZ6 = userInfoDialog.z6();
            if (g0VarZ6 != null) {
                long j = userInfoDialog.l;
                UserInfo userInfo2 = userInfoDialog.k;
                if (userInfo2 == null || (avatar = userInfo2.getAvatar()) == null) {
                    avatar = "";
                }
                g0VarZ6.w1(j, avatar);
            }
            userInfoDialog.dismiss();
        }
    }

    public static final void D6(UserInfoDialog userInfoDialog, View view) {
        userInfoDialog.dismiss();
    }

    public static final void E6(UserInfoDialog userInfoDialog, View view) {
        userInfoDialog.dismiss();
    }

    public static final void F6(UserInfoDialog userInfoDialog, View view) {
        com.kiyo.mobile.utils.h.c(userInfoDialog.d, userInfoDialog.l);
        userInfoDialog.dismiss();
    }

    public static final kotlin.q G6(final UserInfoDialog userInfoDialog, com.tongdaxing.erban.libcommon.ext.r rVar) {
        kotlin.jvm.internal.r.h(rVar, "$this$setThrottleClickListener");
        rVar.b(new vh.l() { // from class: com.kiyo.mobile.room.dialog.v
            public final Object invoke(Object obj) {
                return UserInfoDialog.H6(this.a, (View) obj);
            }
        });
        return kotlin.q.a;
    }

    public static final kotlin.q H6(UserInfoDialog userInfoDialog, View view) {
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo != null && userInfo.isBlock()) {
            return kotlin.q.a;
        }
        if (!userInfoDialog.getMvpPresenter().isMyself(userInfoDialog.l)) {
            return kotlin.q.a;
        }
        UserInfo userInfo2 = userInfoDialog.k;
        if (userInfo2 != null) {
            if (userInfo2.isGuildManager()) {
                CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
                Context context = userInfoDialog.d;
                kotlin.jvm.internal.r.g(context, "mContext");
                aVar.b(context, BaseUrl.getAgencyCenterUrl());
            } else {
                CommonWebViewActivity.a aVar2 = CommonWebViewActivity.C;
                Context context2 = userInfoDialog.d;
                kotlin.jvm.internal.r.g(context2, "mContext");
                aVar2.b(context2, BaseUrl.getAnchorAuthenticationUrl());
            }
        }
        return kotlin.q.a;
    }

    public static final void I6(UserInfoDialog userInfoDialog, View view) {
        g0 g0VarZ6;
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo == null || !userInfo.isBlock()) {
            UserInfo userInfo2 = userInfoDialog.k;
            if (userInfo2 != null && (g0VarZ6 = userInfoDialog.z6()) != null) {
                long j = userInfoDialog.l;
                String nick = userInfo2.getNick();
                kotlin.jvm.internal.r.g(nick, "getNick(...)");
                g0VarZ6.z3(j, nick);
            }
            userInfoDialog.dismiss();
        }
    }

    public static final void J6(UserInfoDialog userInfoDialog, View view) {
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo == null || !userInfo.isBlock()) {
            if (!userInfoDialog.n) {
                userInfoDialog.getMvpPresenter().Z(userInfoDialog.getContext(), userInfoDialog.getMvpPresenter().b0(userInfoDialog.l), userInfoDialog.l, true);
            } else {
                com.kiyo.mobile.utils.h.c(userInfoDialog.d, userInfoDialog.l);
                userInfoDialog.dismiss();
            }
        }
    }

    public static final void K6(UserInfoDialog userInfoDialog, View view) {
        g0 g0VarZ6;
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo == null || !userInfo.isBlock()) {
            UserInfo userInfo2 = userInfoDialog.k;
            if (userInfo2 != null && (g0VarZ6 = userInfoDialog.z6()) != null) {
                g0VarZ6.R3(userInfo2);
            }
            userInfoDialog.dismiss();
        }
    }

    public static final void L6(UserInfoDialog userInfoDialog, View view) {
        IPraiseCore core;
        UserInfo userInfo = userInfoDialog.k;
        if (userInfo == null || (core = CoreManager.getCore(IPraiseCore.class)) == null) {
            return;
        }
        if (userInfoDialog.o) {
            core.cancelPraise(String.valueOf(userInfo.getUid()), true);
        } else {
            core.praise(String.valueOf(userInfo.getUid()));
        }
    }

    private final void M6(g0 g0Var) {
        this.j.b(this, r[1], g0Var);
    }

    private final void N6(UserInfo userInfo, boolean z) {
        y6().ivAvatar.setupWearPreviewView(userInfo);
        y6().vInfo.setupUserInfo(userInfo);
        if (z) {
            if (userInfo.hasInfoCard()) {
                n6(userInfo.getInfoCardBackgroundPicUrl(), userInfo.getInfoCardUrl(), userInfo.getInfoCardVggUrl());
            } else {
                q6(userInfo.getVip());
            }
        }
        B6(userInfo.isBlock());
    }

    public static final Boolean O6(UserInfoDialog userInfoDialog, long j, Boolean bool) {
        Context context = userInfoDialog.getContext();
        if (context == null) {
            return Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            RoomPersonalChatDialog.c.b(context, String.valueOf(j));
            userInfoDialog.dismiss();
        }
        return Boolean.FALSE;
    }

    public static final Drawable j6(UserInfoDialog userInfoDialog) {
        return androidx.core.content.a.getDrawable(userInfoDialog.d, R.mipmap.ic_user_info_attentioned);
    }

    public static final Drawable k6(UserInfoDialog userInfoDialog) {
        return androidx.core.content.a.getDrawable(userInfoDialog.d, R.mipmap.ic_user_info_add_attention);
    }

    private final void n6(String str, final String str2, String str3) {
        int iE = com.juxiao.androidx.widget.f.e(this.d);
        if (str == null || str.length() == 0) {
            com.tongdaxing.erban.libcommon.ext.f.c(y6().ivNobleFrameBg, 0);
        } else {
            of.h.L(y6().ivNobleFrameBg, str, iE);
        }
        if (str3 != null) {
            if (str3.length() <= 0) {
                str3 = null;
            }
            if (str3 != null) {
                String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(str3);
                if (strDESAndBase64DecryptByCar != null && strDESAndBase64DecryptByCar.length() != 0) {
                    SVGAImageView sVGAImageView = y6().ivNobleFrame;
                    SVGAImageView.q(sVGAImageView, strDESAndBase64DecryptByCar, (com.opensource.svgaplayer.d) null, new vh.l() { // from class: com.kiyo.mobile.room.dialog.o
                        public final Object invoke(Object obj) {
                            return UserInfoDialog.o6(this.a, str2, (SVGAImageView) obj);
                        }
                    }, new vh.l() { // from class: com.kiyo.mobile.room.dialog.x
                        public final Object invoke(Object obj) {
                            return UserInfoDialog.p6(this.a, (SVGADynamicEntity) obj);
                        }
                    }, 2, (Object) null);
                    kotlin.jvm.internal.r.e(sVGAImageView);
                    return;
                }
                t6();
                if (str2 != null) {
                    if ((str2.length() > 0 ? str2 : null) != null && of.h.t(y6().ivFrame, str2) != null) {
                        return;
                    }
                }
                com.tongdaxing.erban.libcommon.ext.f.c(y6().ivFrame, 0);
                kotlin.q qVar = kotlin.q.a;
                return;
            }
        }
        t6();
        if (str2 != null) {
            if ((str2.length() > 0 ? str2 : null) != null && of.h.t(y6().ivFrame, str2) != null) {
                return;
            }
        }
        com.tongdaxing.erban.libcommon.ext.f.c(y6().ivFrame, 0);
        kotlin.q qVar2 = kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public static final kotlin.q o6(UserInfoDialog userInfoDialog, String str, SVGAImageView sVGAImageView) {
        kotlin.jvm.internal.r.h(sVGAImageView, "it");
        userInfoDialog.t6();
        if (str == null) {
            com.tongdaxing.erban.libcommon.ext.f.c(userInfoDialog.y6().ivFrame, 0);
            kotlin.q qVar = kotlin.q.a;
        } else {
            if ((str.length() > 0 ? str : null) == null || of.h.t(userInfoDialog.y6().ivFrame, str) == null) {
                com.tongdaxing.erban.libcommon.ext.f.c(userInfoDialog.y6().ivFrame, 0);
                kotlin.q qVar2 = kotlin.q.a;
            }
        }
        return kotlin.q.a;
    }

    public static final kotlin.q p6(UserInfoDialog userInfoDialog, SVGADynamicEntity sVGADynamicEntity) {
        kotlin.jvm.internal.r.h(sVGADynamicEntity, "$this$load");
        if (UIUtils.isValidContext(sVGADynamicEntity.f())) {
            com.tongdaxing.erban.libcommon.ext.b.l(userInfoDialog.y6().ivNobleFrame);
        }
        return kotlin.q.a;
    }

    private final void q6(VipDetailInfo vipDetailInfo) {
        if (vipDetailInfo == null) {
            com.tongdaxing.erban.libcommon.ext.f.c(y6().ivNobleFrameBg, 0);
            t6();
            return;
        }
        y6().ivNobleFrameBg.setImageResource(VipResUtil.getVipNobleFrameBackgroundResources(vipDetailInfo.getVipGrade()));
        int vipNobleFrameResource = VipResUtil.getVipNobleFrameResource(vipDetailInfo.getVipGrade());
        String resourceOnlinePathById = vipNobleFrameResource > 0 ? AppGlobalVariable.INSTANCE.getResourceOnlinePathById(vipNobleFrameResource) : "";
        if (resourceOnlinePathById == null || resourceOnlinePathById.length() == 0) {
            t6();
            return;
        }
        SVGAImageView sVGAImageView = y6().ivNobleFrame;
        SVGAImageView.q(sVGAImageView, resourceOnlinePathById, (com.opensource.svgaplayer.d) null, new vh.l() { // from class: com.kiyo.mobile.room.dialog.y
            public final Object invoke(Object obj) {
                return UserInfoDialog.r6(this.a, (SVGAImageView) obj);
            }
        }, new vh.l() { // from class: com.kiyo.mobile.room.dialog.z
            public final Object invoke(Object obj) {
                return UserInfoDialog.s6(this.a, (SVGADynamicEntity) obj);
            }
        }, 2, (Object) null);
        kotlin.jvm.internal.r.e(sVGAImageView);
    }

    public static final kotlin.q r6(UserInfoDialog userInfoDialog, SVGAImageView sVGAImageView) {
        kotlin.jvm.internal.r.h(sVGAImageView, "it");
        userInfoDialog.t6();
        return kotlin.q.a;
    }

    public static final kotlin.q s6(UserInfoDialog userInfoDialog, SVGADynamicEntity sVGADynamicEntity) {
        kotlin.jvm.internal.r.h(sVGADynamicEntity, "$this$load");
        if (UIUtils.isValidContext(sVGADynamicEntity.f())) {
            com.tongdaxing.erban.libcommon.ext.b.l(userInfoDialog.y6().ivNobleFrame);
        }
        return kotlin.q.a;
    }

    private final void t6() {
        ThreadUtils.f(new Runnable() { // from class: com.kiyo.mobile.room.dialog.w
            public final void run() {
                UserInfoDialog.u6(this.a);
            }
        });
    }

    public static final void u6(UserInfoDialog userInfoDialog) {
        if (UIUtils.isValidContext(userInfoDialog.getContext()) && userInfoDialog.I5()) {
            SVGAExtKt.release$default(userInfoDialog.y6().ivNobleFrame, false, 1, (Object) null);
        }
    }

    private final void v6() {
        UserInfo userInfo = this.k;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null && getMvpPresenter().O(this.l) != null) {
                return;
            }
        }
        getMvpPresenter().N(this.l);
    }

    private final Drawable w6() {
        return (Drawable) this.h.getValue();
    }

    private final Drawable x6() {
        return (Drawable) this.g.getValue();
    }

    private final DialogUserInfoBinding y6() {
        return (DialogUserInfoBinding) this.i.c(this, r[0]);
    }

    public final g0 z6() {
        return (g0) this.j.a(this, r[1]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        kotlin.jvm.internal.r.h(bundle, "arguments");
        this.l = bundle.getLong("USER_ID", 0L);
        this.n = getMvpPresenter().isMyself(this.l);
        this.m = bundle.getBoolean("FORCE_HIDE_GIFT", false);
    }

    @Override // rb.b
    public void G3(final long j) {
        if (UIUtils.isValidContext(getContext())) {
            com.kiyo.mobile.utils.g.a(j, new vh.l() { // from class: com.kiyo.mobile.room.dialog.u
                public final Object invoke(Object obj) {
                    return UserInfoDialog.O6(this.a, j, (Boolean) obj);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        y6().vInfo.D(this.l, this.n);
        com.tongdaxing.erban.libcommon.ext.b.m(y6().ivOperate, !this.n);
        com.tongdaxing.erban.libcommon.ext.b.m(y6().groupAttention, !this.n);
        if (this.m) {
            com.tongdaxing.erban.libcommon.ext.b.h(y6().tvSendGift);
        } else if (AvRoomDataManager.get().isVideoLiveRoom()) {
            com.tongdaxing.erban.libcommon.ext.b.m(y6().tvSendGift, AvRoomDataManager.get().isRoomOwner(this.l) && !this.n);
        } else {
            com.tongdaxing.erban.libcommon.ext.b.m(y6().tvSendGift, !this.n);
        }
        if (this.n) {
            AppCompatTextView appCompatTextView = y6().tvUserHome;
            kotlin.jvm.internal.r.g(appCompatTextView, "tvUserHome");
            com.tongdaxing.erban.libcommon.ext.b.g(appCompatTextView, androidx.core.content.a.getDrawable(this.d, R.mipmap.ic_user_info_home));
            y6().tvUserHome.setText(R.string.home);
            return;
        }
        AppCompatTextView appCompatTextView2 = y6().tvUserHome;
        kotlin.jvm.internal.r.g(appCompatTextView2, "tvUserHome");
        com.tongdaxing.erban.libcommon.ext.b.g(appCompatTextView2, androidx.core.content.a.getDrawable(this.d, R.mipmap.ic_user_info_message));
        y6().tvUserHome.setText(R.string.recent_message_default_title);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        RoomInfo roomInfo;
        IPraiseCore core;
        UserInfo userInfoRequestUserInfo = getMvpPresenter().requestUserInfo(this.l, true);
        if (userInfoRequestUserInfo != null) {
            N6(userInfoRequestUserInfo, false);
        } else {
            userInfoRequestUserInfo = null;
        }
        this.k = userInfoRequestUserInfo;
        if (!this.n && (core = CoreManager.getCore(IPraiseCore.class)) != null) {
            core.isPraised(String.valueOf(this.l));
        }
        getMvpPresenter().X(this.l);
        if (AvRoomDataManager.get().isAudioRoom() && (roomInfo = AvRoomDataManager.get().getRoomInfo()) != null) {
            getMvpPresenter().V(this.l, roomInfo.getRoomId());
        }
        v6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_user_info;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        y6().ivOperate.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.c0
            public final void onClick(View view) {
                UserInfoDialog.I6(this.a, view);
            }
        });
        y6().tvUserHome.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.d0
            public final void onClick(View view) {
                UserInfoDialog.J6(this.a, view);
            }
        });
        y6().tvAtUser.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.e0
            public final void onClick(View view) {
                UserInfoDialog.K6(this.a, view);
            }
        });
        y6().tvAttention.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.f0
            public final void onClick(View view) {
                UserInfoDialog.L6(this.a, view);
            }
        });
        y6().tvSendGift.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.p
            public final void onClick(View view) {
                UserInfoDialog.C6(this.a, view);
            }
        });
        y6().viewClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.q
            public final void onClick(View view) {
                UserInfoDialog.D6(this.a, view);
            }
        });
        y6().viewBlankClose.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.r
            public final void onClick(View view) {
                UserInfoDialog.E6(this.a, view);
            }
        });
        y6().ivAvatar.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.s
            public final void onClick(View view) {
                UserInfoDialog.F6(this.a, view);
            }
        });
        com.tongdaxing.erban.libcommon.ext.b.k(y6().vInfo.getViewGuild(), new vh.l() { // from class: com.kiyo.mobile.room.dialog.t
            public final Object invoke(Object obj) {
                return UserInfoDialog.G6(this.a, (com.tongdaxing.erban.libcommon.ext.r) obj);
            }
        });
        y6().vInfo.A(new b());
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

    @Override // rb.b
    public void a1(RoomUserRoleBean roomUserRoleBean) {
        if (UIUtils.isValidContext(getContext()) && roomUserRoleBean != null) {
            y6().vInfo.setUserRoomRole(AvRoomDataManager.get().isAudioRoom() && roomUserRoleBean.isRoomAdmin());
        }
    }

    public final void m6(g0 g0Var) {
        M6(g0Var);
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onCanceledPraise(String str, boolean z) {
        kotlin.jvm.internal.r.h(str, "uid");
        if (UIUtils.isValidContext(getContext())) {
            this.o = false;
            AppCompatTextView appCompatTextView = y6().tvAttention;
            kotlin.jvm.internal.r.g(appCompatTextView, "tvAttention");
            com.tongdaxing.erban.libcommon.ext.b.g(appCompatTextView, w6());
            y6().tvAttention.setText(getResources().getText(R.string.room_my_follow));
            long j = this.p;
            if (j > 0) {
                this.p = j - 1;
            }
            y6().vInfo.setFansNum(this.p);
            toast(getResources().getString(R.string.cancel_attention_success));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        y6().ivNobleFrameBg.setImageDrawable(null);
        super.onDestroyView();
    }

    @Override // rb.b
    public void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        if (UIUtils.isValidContext(getContext())) {
            y6().vInfo.setLaborInfo(laborInfo);
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onIsLiked(boolean z, String str) {
        kotlin.jvm.internal.r.h(str, "uid");
        if (UIUtils.isValidContext(getContext())) {
            this.o = z;
            AppCompatTextView appCompatTextView = y6().tvAttention;
            kotlin.jvm.internal.r.g(appCompatTextView, "tvAttention");
            com.tongdaxing.erban.libcommon.ext.b.g(appCompatTextView, z ? x6() : w6());
            y6().tvAttention.setText(getResources().getText(z ? R.string.has_attention : R.string.room_my_follow));
        }
    }

    @CoreEvent(coreClientClass = IPraiseClient.class)
    public final void onPraise(String str) {
        kotlin.jvm.internal.r.h(str, "likedUid");
        if (UIUtils.isValidContext(getContext())) {
            this.o = true;
            y6().tvAttention.setText(getResources().getText(R.string.has_attention));
            AppCompatTextView appCompatTextView = y6().tvAttention;
            kotlin.jvm.internal.r.g(appCompatTextView, "tvAttention");
            com.tongdaxing.erban.libcommon.ext.b.g(appCompatTextView, x6());
            this.p++;
            y6().vInfo.setFansNum(this.p);
            toast(getResources().getString(R.string.attention_success_tip));
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (UIUtils.isValidContext(getContext()) && userInfo != null) {
            if (this.l != userInfo.getUid()) {
                userInfo = null;
            }
            if (userInfo != null) {
                this.k = userInfo;
                N6(userInfo, true);
                v6();
            }
        }
    }

    @Override // rb.b
    public void r3(List list) {
        kotlin.jvm.internal.r.h(list, "datas");
        super.r3(list);
        if (UIUtils.isValidContext(getContext())) {
            y6().vInfo.setWearMedals(list);
        }
    }
}