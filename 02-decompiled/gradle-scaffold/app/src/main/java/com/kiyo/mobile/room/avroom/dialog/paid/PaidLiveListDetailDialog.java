package com.kiyo.mobile.room.avroom.dialog.paid;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.paid.PaidLiveListDetailAdapter;
import com.kiyo.mobile.room.avroom.dialog.paid.PaidLiveListDetailDialog;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.video.VideoRoomDetailPresenter;
import com.kiyo.mobile.room.presenter.video.c;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(VideoRoomDetailPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Video Live Room (Camera / Stream), Host / Room Owner vs Audience, VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: PaidLiveListDetailAdapter, PaidLiveListDetailDialog, paidLiveListDetailDialog
 */
public final class PaidLiveListDetailDialog extends BaseMvpListStatusDialogFragment<PaidLiveListDetailAdapter, c, VideoRoomDetailPresenter> implements c {
    public static final a o = new a(null);
    private ImageView n;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PaidLiveListDetailDialog a() {
            return new PaidLiveListDetailDialog();
        }

        private a() {
        }
    }

    public static final void k6(PaidLiveListDetailDialog paidLiveListDetailDialog, View view) {
        paidLiveListDetailDialog.dismiss();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_paid_live_list_detail;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int P5() {
        return 0;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.0f;
        }
        if (window != null) {
            window.setLayout(-2, -2);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().n1(roomInfoT, W5());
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
        ((PaidLiveListDetailAdapter) this.i).setOnItemClickListener(this);
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: b8.e
                public final void onClick(View view) {
                    PaidLiveListDetailDialog.k6(this.a, view);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        this.n = view.findViewById(R.id.iv_close);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().n1(roomInfoT, W5());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        RoomInfo roomInfoT = getMvpPresenter().T();
        if (roomInfoT == null) {
            R5(null);
        } else {
            getMvpPresenter().n1(roomInfoT, W5());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public PaidLiveListDetailAdapter X5() {
        return new PaidLiveListDetailAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        ((PaidLiveListDetailAdapter) this.i).setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        c6();
    }

    @Override // com.kiyo.mobile.room.presenter.video.c
    public void y2(List list) {
        T5(list, "", R.mipmap.icon_yu_chat_list_empty);
    }
}