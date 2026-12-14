package com.kiyo.mobile.room.dialog;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.func.RoomHourRankListAdapter;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.luck.picture.lib.config.FileSizeUnit;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@lf.b(PkViewPresenter.class)
public final class RoomHourRankListDialog extends BaseMvpListStatusDialogFragment<RoomHourRankListAdapter, com.kiyo.mobile.room.presenter.video.b, PkViewPresenter> implements com.kiyo.mobile.room.presenter.video.b {
    private View n;
    private AppCompatTextView o;
    private AppCompatImageView p;
    private long q;
    private long r;
    private final com.tongdaxing.erban.libcommon.ext.v s = new com.tongdaxing.erban.libcommon.ext.v();
    private final Handler t = new c(Looper.getMainLooper());
    static final /* synthetic */ kotlin.reflect.j[] v = {kotlin.jvm.internal.u.f(new MutablePropertyReference1Impl(RoomHourRankListDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/RoomHourRankListDialogDelegate;", 0))};
    public static final a u = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final RoomHourRankListDialog a() {
            return new RoomHourRankListDialog();
        }

        private a() {
        }
    }

    public static final class b extends qf.c {
        b() {
        }

        public void singleClick(View view) {
            l lVarP6 = RoomHourRankListDialog.this.p6();
            if (lVarP6 != null) {
                lVarP6.K();
            }
            RoomHourRankListDialog.this.dismiss();
        }
    }

    public static final class c extends Handler {
        c(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            kotlin.jvm.internal.r.h(message, "msg");
            if (RoomHourRankListDialog.this.q <= 0) {
                RoomHourRankListDialog.this.q = 0L;
                AppCompatTextView appCompatTextView = RoomHourRankListDialog.this.o;
                if (appCompatTextView != null) {
                    appCompatTextView.setText(com.blankj.utilcode.util.e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.getDateTimeString(RoomHourRankListDialog.this.r, "MM-dd HH:mm:ss")}));
                }
                removeCallbacksAndMessages((Object) null);
                return;
            }
            RoomHourRankListDialog.this.q -= (long) FileSizeUnit.ACCURATE_KB;
            AppCompatTextView appCompatTextView2 = RoomHourRankListDialog.this.o;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(com.blankj.utilcode.util.e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(RoomHourRankListDialog.this.q)}));
            }
            if (RoomHourRankListDialog.this.q > 0) {
                sendMessageDelayed(Message.obtain(), 1000L);
                return;
            }
            RoomHourRankListDialog.this.q = 0L;
            AppCompatTextView appCompatTextView3 = RoomHourRankListDialog.this.o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(com.blankj.utilcode.util.e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.getDateTimeString(RoomHourRankListDialog.this.r, "MM-dd HH:mm:ss")}));
            }
            removeCallbacksAndMessages((Object) null);
        }
    }

    public final l p6() {
        return (l) this.s.a(this, v[0]);
    }

    public static final void r6(RoomHourRankListDialog roomHourRankListDialog, View view) {
        roomHourRankListDialog.dismiss();
    }

    public static final RoomHourRankListDialog s6() {
        return u.a();
    }

    private final void t6(long j, long j2) {
        this.q = j;
        this.r = j2;
        v6(j > 0 && j2 > 0);
    }

    private final void u6(l lVar) {
        this.s.b(this, v[0], lVar);
    }

    private final void v6(boolean z) {
        this.t.removeCallbacksAndMessages((Object) null);
        if (!z) {
            AppCompatTextView appCompatTextView = this.o;
            if (appCompatTextView != null) {
                appCompatTextView.setText(com.blankj.utilcode.util.e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.getDateTimeString(this.r, "MM-dd HH:mm:ss")}));
            }
            this.t.removeCallbacksAndMessages((Object) null);
            return;
        }
        AppCompatTextView appCompatTextView2 = this.o;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(com.blankj.utilcode.util.e0.c(R.string.rank_list_item_countdown, new Object[]{TimeUtils.secondToMS(this.q)}));
        }
        Handler handler = this.t;
        handler.sendMessageDelayed(Message.obtain(handler), 1000L);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_room_hour_rank_list;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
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

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public boolean U5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void Y5() {
        getMvpPresenter().c();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        View view = this.n;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.k
                public final void onClick(View view2) {
                    RoomHourRankListDialog.r6(this.a, view2);
                }
            });
        }
        AppCompatImageView appCompatImageView = this.p;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new b());
        }
        ((RoomHourRankListAdapter) this.i).setOnItemClickListener(this);
        ((RoomHourRankListAdapter) this.i).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        kotlin.jvm.internal.r.h(view, "view");
        this.n = view.findViewById(R.id.blank_close);
        this.o = view.findViewById(R.id.tv_countdown);
        this.p = view.findViewById(R.id.iv_rule);
    }

    @Override // com.kiyo.mobile.room.presenter.video.b
    public void c4(List list, long j, long j2) {
        t6(j, j2);
        R5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().c();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().c();
    }

    public final void o6(l lVar) {
        u6(lVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        this.t.removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        if (c6()) {
            return;
        }
        List data = ((RoomHourRankListAdapter) this.i).getData();
        kotlin.jvm.internal.r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankItemInfo = (RankItemInfo) data.get(i)) == null) {
            return;
        }
        if (!rankItemInfo.isRoomOpenFlag()) {
            com.kiyo.mobile.utils.h.c(this.d, rankItemInfo.getUid());
            return;
        }
        Context context = this.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        com.kiyo.mobile.room.avroom.other.o.m(context, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), null, 0, false, 56, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public RoomHourRankListAdapter X5() {
        return new RoomHourRankListAdapter();
    }
}