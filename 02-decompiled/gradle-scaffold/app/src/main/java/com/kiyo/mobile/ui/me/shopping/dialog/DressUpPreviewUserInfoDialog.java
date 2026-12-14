package com.kiyo.mobile.ui.me.shopping.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.ThreadUtils;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.activity.RoomPersonalChatDialog;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.shopping.dialog.DressUpPreviewUserInfoDialog;
import com.kiyo.mobile.utils.g;
import com.netease.nim.uikit.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.d;
import com.tongdaxing.erban.databinding.DialogUserInfoPreviewBinding;
import com.tongdaxing.erban.libcommon.ext.e;
import com.tongdaxing.erban.libcommon.ext.f;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomUserRoleBean;
import com.tongdaxing.xchat_core.bean.user.DressUpInfo;
import com.tongdaxing.xchat_core.bean.user.LaborInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.ext.SVGAExtKt;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.praise.IPraiseCore;
import com.tongdaxing.xchat_core.user.IUserClient;
import com.tongdaxing.xchat_framework.coremanager.CoreEvent;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.DESUtils;
import com.tongdaxing.xchat_framework.util.util.UIUtils;
import java.util.List;
import jb.j;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.q;
import of.h;
import vh.l;

@lf.b(MinePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Self / Owner View, Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: getCurrentUserId
 */
public final class DressUpPreviewUserInfoDialog extends BaseMvpStatusDialogFragment<rb.b, MinePresenter> implements rb.b {
    private UserInfo h;
    private long i;
    private DressUpInfo k;
    private j l;
    static final /* synthetic */ kotlin.reflect.j[] n = {u.i(new PropertyReference1Impl(DressUpPreviewUserInfoDialog.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/DialogUserInfoPreviewBinding;", 0))};
    public static final a m = new a(null);
    private final e g = new e(new b(this));
    private boolean j = true;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final DressUpPreviewUserInfoDialog a(DressUpInfo dressUpInfo) {
            r.h(dressUpInfo, "dressUpInfo");
            DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog = new DressUpPreviewUserInfoDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", dressUpInfo);
            dressUpPreviewUserInfoDialog.setArguments(bundle);
            return dressUpPreviewUserInfoDialog;
        }

        private a() {
        }
    }

    public static final class b implements vh.a {
        final /* synthetic */ Fragment a;

        public b(Fragment fragment) {
            this.a = fragment;
        }

        public final g2.a invoke() throws NullPointerException {
            View viewRequireView = this.a.requireView();
            r.g(viewRequireView, "requireView(...)");
            Object objInvoke = DialogUserInfoPreviewBinding.class.getMethod("bind", new Class[]{View.class}).invoke((Object) null, new Object[]{viewRequireView});
            if (objInvoke != null) {
                return (DialogUserInfoPreviewBinding) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tongdaxing.erban.databinding.DialogUserInfoPreviewBinding");
        }
    }

    private final void a6() {
        DressUpInfo dressUpInfo = this.k;
        if (dressUpInfo == null) {
            f.c(g6().ivNobleFrameBg, 0);
            d6();
            return;
        }
        h.L(g6().ivNobleFrameBg, dressUpInfo.getBackgroundPicUrl(), com.juxiao.androidx.widget.f.e(this.d));
        String strDESAndBase64DecryptByCar = DESUtils.DESAndBase64DecryptByCar(dressUpInfo.getVggUrl());
        String picUrl = dressUpInfo.getPicUrl();
        if (picUrl == null || picUrl.length() == 0) {
            f.c(g6().ivFrame, 0);
        } else {
            h.t(g6().ivFrame, picUrl);
        }
        if (strDESAndBase64DecryptByCar == null || strDESAndBase64DecryptByCar.length() == 0) {
            d6();
            return;
        }
        SVGAImageView sVGAImageView = g6().ivNobleFrame;
        SVGAImageView.q(sVGAImageView, strDESAndBase64DecryptByCar, (d) null, new l() { // from class: lb.g
            public final Object invoke(Object obj) {
                return DressUpPreviewUserInfoDialog.b6(this.a, (SVGAImageView) obj);
            }
        }, new l() { // from class: lb.h
            public final Object invoke(Object obj) {
                return DressUpPreviewUserInfoDialog.c6(this.a, (SVGADynamicEntity) obj);
            }
        }, 2, (Object) null);
        r.e(sVGAImageView);
    }

    public static final q b6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, SVGAImageView sVGAImageView) {
        r.h(sVGAImageView, "it");
        dressUpPreviewUserInfoDialog.d6();
        return q.a;
    }

    public static final q c6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, SVGADynamicEntity sVGADynamicEntity) {
        r.h(sVGADynamicEntity, "$this$load");
        if (UIUtils.isValidContext(sVGADynamicEntity.f())) {
            f.c(dressUpPreviewUserInfoDialog.g6().ivFrame, 0);
            com.tongdaxing.erban.libcommon.ext.b.l(dressUpPreviewUserInfoDialog.g6().ivNobleFrame);
        }
        return q.a;
    }

    private final void d6() {
        ThreadUtils.f(new Runnable() { // from class: lb.m
            public final void run() {
                DressUpPreviewUserInfoDialog.e6(this.a);
            }
        });
    }

    public static final void e6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog) {
        if (UIUtils.isValidContext(dressUpPreviewUserInfoDialog.getContext()) && dressUpPreviewUserInfoDialog.I5()) {
            SVGAExtKt.release$default(dressUpPreviewUserInfoDialog.g6().ivNobleFrame, false, 1, (Object) null);
        }
    }

    private final void f6() {
        UserInfo userInfo = this.h;
        if (userInfo != null) {
            if (!userInfo.isGuildManager()) {
                userInfo = null;
            }
            if (userInfo != null && getMvpPresenter().O(this.i) != null) {
                return;
            }
        }
        getMvpPresenter().N(this.i);
    }

    private final DialogUserInfoPreviewBinding g6() {
        return (DialogUserInfoPreviewBinding) this.g.c(this, n[0]);
    }

    public static final void h6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, View view) {
        dressUpPreviewUserInfoDialog.dismiss();
    }

    public static final void i6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, View view) {
        dressUpPreviewUserInfoDialog.dismiss();
    }

    public static final void j6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, View view) {
        dressUpPreviewUserInfoDialog.dismiss();
    }

    public static final void k6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, View view) {
        j jVar = dressUpPreviewUserInfoDialog.l;
        if (jVar != null) {
            jVar.i5(dressUpPreviewUserInfoDialog.k);
        }
        dressUpPreviewUserInfoDialog.dismiss();
    }

    private final void l6(UserInfo userInfo) {
        g6().ivAvatar.setupWearPreviewView(userInfo);
        g6().vInfo.setupUserInfo(userInfo);
        a6();
    }

    public static final Boolean m6(DressUpPreviewUserInfoDialog dressUpPreviewUserInfoDialog, long j, Boolean bool) {
        Context context = dressUpPreviewUserInfoDialog.getContext();
        if (context == null) {
            return Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            RoomPersonalChatDialog.c.b(context, String.valueOf(j));
            dressUpPreviewUserInfoDialog.dismiss();
        }
        return Boolean.FALSE;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        super.F5(bundle);
        DressUpInfo parcelable = bundle.getParcelable("data");
        this.k = parcelable;
        if (parcelable == null) {
            dismiss();
            q qVar = q.a;
        }
    }

    @Override // rb.b
    public void G3(final long j) {
        if (UIUtils.isValidContext(getContext())) {
            g.a(j, new l() { // from class: lb.f
                public final Object invoke(Object obj) {
                    return DressUpPreviewUserInfoDialog.m6(this.a, j, (Boolean) obj);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        r.h(view, "view");
        this.i = getMvpPresenter().getCurrentUserId();
        g6().vInfo.D(this.i, this.j);
        DressUpInfo dressUpInfo = this.k;
        if (dressUpInfo != null) {
            g6().btnBuy.setText(getString((dressUpInfo.isPurchased() || dressUpInfo.isPurchasedAndWear()) ? R.string.txt_renewal_fee : R.string.buy_for_myself));
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        RoomInfo roomInfo;
        IPraiseCore core;
        UserInfo userInfoRequestUserInfo = getMvpPresenter().requestUserInfo(this.i, true);
        if (userInfoRequestUserInfo != null) {
            l6(userInfoRequestUserInfo);
        } else {
            userInfoRequestUserInfo = null;
        }
        this.h = userInfoRequestUserInfo;
        if (!this.j && (core = CoreManager.getCore(IPraiseCore.class)) != null) {
            core.isPraised(String.valueOf(this.i));
        }
        getMvpPresenter().X(this.i);
        if (AvRoomDataManager.get().isAudioRoom() && (roomInfo = AvRoomDataManager.get().getRoomInfo()) != null) {
            getMvpPresenter().V(this.i, roomInfo.getRoomId());
        }
        f6();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_user_info_preview;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void N5() {
        g6().viewBlankClose.setOnClickListener(new View.OnClickListener() { // from class: lb.i
            public final void onClick(View view) {
                DressUpPreviewUserInfoDialog.h6(this.a, view);
            }
        });
        g6().viewClose.setOnClickListener(new View.OnClickListener() { // from class: lb.j
            public final void onClick(View view) {
                DressUpPreviewUserInfoDialog.i6(this.a, view);
            }
        });
        g6().btnCancel.setOnClickListener(new View.OnClickListener() { // from class: lb.k
            public final void onClick(View view) {
                DressUpPreviewUserInfoDialog.j6(this.a, view);
            }
        });
        g6().btnBuy.setOnClickListener(new View.OnClickListener() { // from class: lb.l
            public final void onClick(View view) {
                DressUpPreviewUserInfoDialog.k6(this.a, view);
            }
        });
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

    public final void Z5(j jVar) {
        this.l = jVar;
    }

    @Override // rb.b
    public void a1(RoomUserRoleBean roomUserRoleBean) {
        if (UIUtils.isValidContext(getContext()) && roomUserRoleBean != null) {
            g6().vInfo.setUserRoomRole(AvRoomDataManager.get().isAudioRoom() && roomUserRoleBean.isRoomAdmin());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        g6().ivNobleFrameBg.setImageDrawable(null);
        super.onDestroyView();
    }

    @Override // rb.b
    public void onGetLaborInfoSuccess(LaborInfo laborInfo) {
        if (UIUtils.isValidContext(getContext())) {
            g6().vInfo.setLaborInfo(laborInfo);
        }
    }

    @CoreEvent(coreClientClass = IUserClient.class)
    public final void onRequestUserInfo(UserInfo userInfo) {
        if (UIUtils.isValidContext(getContext()) && userInfo != null) {
            if (this.i != userInfo.getUid()) {
                userInfo = null;
            }
            if (userInfo != null) {
                l6(userInfo);
                this.h = userInfo;
                f6();
            }
        }
    }

    @Override // rb.b
    public void r3(List list) {
        r.h(list, "datas");
        super.r3(list);
        if (UIUtils.isValidContext(getContext())) {
            g6().vInfo.setWearMedals(list);
        }
    }
}