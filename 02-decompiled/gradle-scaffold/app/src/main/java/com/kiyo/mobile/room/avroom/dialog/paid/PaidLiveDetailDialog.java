package com.kiyo.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import b8.d;
import com.juxiao.androidx.widget.DrawableTextView;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveDetailAdapter;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveDetailDialog;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.c;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.erban.libcommon.widget.image.RecycledImageView;
import com.tongdaxing.xchat_core.bean.gift.GiftInfo;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.room.RoomTicketInfo;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import of.h;

@b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Video Live Room — Co-Host / Slave
 * Detected Roles: Video Live Room (Camera / Stream), Room Slave / Co-Host / Audience Perspective, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveDetailAdapter, PaidLiveDetailDialog, PaidLiveDetailDialogDelegate, paidLiveDetailDialog
 */
public final class PaidLiveDetailDialog extends BaseMvpListStatusDialogFragment<PaidLiveDetailAdapter, c, VideoRoomDetailPresenter> implements c {
    private AppCompatImageView n;
    private AppCompatTextView o;
    private DrawableTextView p;
    private final v q = new v();
    private RecycledImageView r;
    private AppCompatTextView s;
    private AppCompatTextView t;
    private AppCompatTextView u;
    static final /* synthetic */ j[] w = {u.f(new MutablePropertyReference1Impl(PaidLiveDetailDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/dialog/paid/PaidLiveDetailDialogDelegate;", 0))};
    public static final a v = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PaidLiveDetailDialog a() {
            return new PaidLiveDetailDialog();
        }

        private a() {
        }
    }

    private final d m6() {
        return (d) this.q.a(this, w[0]);
    }

    public static final void o6(PaidLiveDetailDialog paidLiveDetailDialog, View view) {
        paidLiveDetailDialog.dismiss();
    }

    public static final void p6(PaidLiveDetailDialog paidLiveDetailDialog, View view) {
        d dVarM6 = paidLiveDetailDialog.m6();
        if (dVarM6 != null) {
            dVarM6.N0();
        }
    }

    public static final void q6(PaidLiveDetailDialog paidLiveDetailDialog, View view) {
        d dVarM6 = paidLiveDetailDialog.m6();
        if (dVarM6 != null) {
            dVarM6.V3();
        }
        paidLiveDetailDialog.dismiss();
    }

    private final void r6(d dVar) {
        this.q.b(this, w[0], dVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_paid_live_detail;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return false;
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

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void S4(RoomTicketInfo roomTicketInfo) {
        if (roomTicketInfo != null) {
            GiftInfo gift = roomTicketInfo.getGift();
            if (gift != null) {
                h.o(this.r, gift.getGiftUrl());
                AppCompatTextView appCompatTextView = this.t;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(this.d.getResources().getString(R.string.fee_room_coins, new Object[]{String.valueOf(gift.getGoldPrice())}));
                }
            }
            d dVarM6 = m6();
            if (dVarM6 != null) {
                dVarM6.b5(roomTicketInfo.getTotalCount());
            }
            AppCompatTextView appCompatTextView2 = this.u;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(getString(R.string.room_tickets_total, new Object[]{Integer.valueOf(roomTicketInfo.getTotalCount())}));
            }
        }
        T5(roomTicketInfo != null ? roomTicketInfo.getRecords() : null, "", R.mipmap.icon_yu_chat_list_empty);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().m1(roomInfoT);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected RecyclerView.LayoutManager Z5() {
        Context context = this.d;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 3, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        AppCompatImageView appCompatImageView = this.n;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: b8.a
                public final void onClick(View view) {
                    PaidLiveDetailDialog.o6(this.a, view);
                }
            });
        }
        AppCompatTextView appCompatTextView = this.o;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: b8.b
                public final void onClick(View view) {
                    PaidLiveDetailDialog.p6(this.a, view);
                }
            });
        }
        DrawableTextView drawableTextView = this.p;
        if (drawableTextView != null) {
            drawableTextView.setOnClickListener(new View.OnClickListener() { // from class: b8.c
                public final void onClick(View view) {
                    PaidLiveDetailDialog.q6(this.a, view);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.n = view.findViewById(R.id.iv_close);
        this.o = view.findViewById(R.id.tv_view_all);
        this.p = view.findViewById(R.id.dt_confirm);
        this.r = view.findViewById(R.id.iv_gift);
        this.s = view.findViewById(R.id.tv_gift_count);
        this.t = view.findViewById(R.id.tv_gift_gold);
        this.u = view.findViewById(R.id.tv_people_total);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().m1(roomInfoT);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().m1(roomInfoT);
        }
    }

    public final void l6(d dVar) {
        r6(dVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public PaidLiveDetailAdapter X5() {
        return new PaidLiveDetailAdapter();
    }
}