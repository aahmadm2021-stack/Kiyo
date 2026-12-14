package com.kiyo.mobile.room.avroom.dialog.paid;

import com.kiyo.mobile.R;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b8.h;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.paid.PaidLivePrepareAdapter;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLivePrepareDialog;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.c;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;

@b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Host / Master
 * Detected Roles: Video Live Room (Camera / Stream), Room Master / Host Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLivePrepareAdapter, PaidLivePrepareDialog, PaidLivePrepareDialogDelegate, paidLivePrepareDialog
 * Key Role Branches:
 *   - L62 [Host / Master / Slave]: if (giftInfoH != null && (hVarL6 = paidLivePrepareDialog.l6()) != null) {
 */
public final class PaidLivePrepareDialog extends BaseMvpListStatusDialogFragment<PaidLivePrepareAdapter, c, VideoRoomDetailPresenter> implements c {
    private ImageView n;
    private DrawableTextView o;
    private final v p = new v();
    static final /* synthetic */ j[] r = {u.f(new MutablePropertyReference1Impl(PaidLivePrepareDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/paid/PaidLivePrepareDialogDelegate;", 0))};
    public static final a q = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PaidLivePrepareDialog a() {
            return new PaidLivePrepareDialog();
        }

        private a() {
        }
    }

    private final h l6() {
        return (h) this.p.a(this, r[0]);
    }

    public static final void n6(PaidLivePrepareDialog paidLivePrepareDialog, View view) {
        paidLivePrepareDialog.dismiss();
    }

    public static final void o6(PaidLivePrepareDialog paidLivePrepareDialog, View view) {
        h hVarL6;
        GiftInfo giftInfoH = ((PaidLivePrepareAdapter) paidLivePrepareDialog.i).h();
        if (giftInfoH != null && (hVarL6 = paidLivePrepareDialog.l6()) != null) { // [ROLE: Host / Master / Slave]
            hVarL6.Y(giftInfoH);
        }
        paidLivePrepareDialog.dismiss();
    }

    private final void p6(h hVar) {
        this.p.b(this, r[0], hVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_paid_live_prepare;
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void M3(List list) {
        R5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.0f;
            }
            window.setLayout(-2, -2);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().l1();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected RecyclerView.LayoutManager Z5() {
        Context context = this.d;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        ((PaidLivePrepareAdapter) this.i).setOnItemClickListener(this);
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: b8.f
                public final void onClick(View view) {
                    PaidLivePrepareDialog.n6(this.a, view);
                }
            });
        }
        DrawableTextView drawableTextView = this.o;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: b8.g
                public final void onClick(View view) {
                    PaidLivePrepareDialog.o6(this.a, view);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.n = view.findViewById(R.id.iv_close);
        this.o = view.findViewById(R.id.dt_confirm);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().l1();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().l1();
    }

    public final void k6(h hVar) {
        p6(hVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public PaidLivePrepareAdapter X5() {
        return new PaidLivePrepareAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (c6()) {
            return;
        }
        ((PaidLivePrepareAdapter) this.i).i(i);
    }
}