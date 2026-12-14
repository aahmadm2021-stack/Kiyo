package com.kiyo.mobile.room.avroom.dialog.contribute;

import com.kiyo.mobile.R;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.multi.RoomContributeRankListAdapter;
import com.kiyo.mobile.room.avroom.dialog.contribute.RoomContributeListDialog;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.kiyo.mobile.utils.h;
import com.tongdaxing.xchat_core.bean.rank.RankItemInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;

@b(PkViewPresenter.class)
public final class RoomContributeListDialog extends BaseMvpListStatusDialogFragment<RoomContributeRankListAdapter, com.kiyo.mobile.room.presenter.video.b, PkViewPresenter> implements com.kiyo.mobile.room.presenter.video.b {
    public static final a r = new a(null);
    private String n = "";
    private String o = "";
    private boolean p;
    private View q;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomContributeListDialog a(String str, String str2) {
            if (str != null) {
                if (str.length() <= 0 || r.c(str, "0")) {
                    str = null;
                }
                if (str != null) {
                    Bundle bundle = new Bundle();
                    RoomContributeListDialog roomContributeListDialog = new RoomContributeListDialog();
                    bundle.putBoolean("IS_MULTI", AvRoomDataManager.get().isMultiVideoRoom());
                    bundle.putString("QUERY_UID", str2);
                    bundle.putString("ROOM_ID", str);
                    roomContributeListDialog.setArguments(bundle);
                    return roomContributeListDialog;
                }
            }
            return null;
        }

        private a() {
        }
    }

    public static final void k6(RoomContributeListDialog roomContributeListDialog, View view) {
        roomContributeListDialog.dismiss();
    }

    public static final RoomContributeListDialog l6(String str, String str2) {
        return r.a(str, str2);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void F5(Bundle bundle) {
        r.h(bundle, "arguments");
        this.p = bundle.getBoolean("IS_MULTI", false);
        String string = bundle.getString("QUERY_UID", "");
        r.g(string, "getString(...)");
        this.o = string;
        String string2 = bundle.getString("ROOM_ID", "");
        r.g(string2, "getString(...)");
        this.n = string2;
    }

    @Override // com.kiyo.mobile.room.presenter.video.b
    public void I2(List list) {
        R5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment, com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.dialog_layout_room_contribute_list;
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
    protected void Y5() {
        getMvpPresenter().b(W5(), this.p, this.n, this.o);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void a6() {
        View view = this.q;
        if (view == null) {
            r.z("blankClose");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: u7.a
            public final void onClick(View view2) {
                RoomContributeListDialog.k6(this.a, view2);
            }
        });
        ((RoomContributeRankListAdapter) this.i).setOnItemClickListener(this);
        ((RoomContributeRankListAdapter) this.i).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void b6(View view) {
        r.h(view, "view");
        super.b6(view);
        this.q = view.findViewById(R.id.blank_close);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    protected void d6() {
        getMvpPresenter().b(W5(), this.p, this.n, this.o);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void e6() {
        getMvpPresenter().b(W5(), this.p, this.n, this.o);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public RoomContributeRankListAdapter X5() {
        return new RoomContributeRankListAdapter();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListStatusDialogFragment
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankItemInfo rankItemInfo;
        List data = ((RoomContributeRankListAdapter) this.i).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (rankItemInfo = (RankItemInfo) data.get(i)) == null) {
            return;
        }
        if (!rankItemInfo.isRoomOpenFlag()) {
            h.c(this.d, rankItemInfo.getUid());
            return;
        }
        Context context = this.d;
        r.g(context, "mContext");
        o.m(context, rankItemInfo.getUid(), rankItemInfo.getLivingRoomType(), null, 0, false, 56, null);
    }
}