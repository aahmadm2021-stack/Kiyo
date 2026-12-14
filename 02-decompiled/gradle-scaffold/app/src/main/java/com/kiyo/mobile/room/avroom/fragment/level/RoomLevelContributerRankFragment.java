package com.kiyo.mobile.room.avroom.fragment.level;

import com.kiyo.mobile.R;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelContributerRankAdapter;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelContributionItemInfo;
import f8.e;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;

@b(BaseRoomDetailPresenter.class)
public final class RoomLevelContributerRankFragment extends BaseMvpListFragment<RoomLevelContributerRankAdapter, com.kiyo.mobile.room.presenter.base.a, BaseRoomDetailPresenter<com.kiyo.mobile.room.presenter.base.a>> implements com.kiyo.mobile.room.presenter.base.a, BaseQuickAdapter.OnItemChildClickListener {
    private final v g = new v();
    private List h;
    private long i;
    private boolean j;
    static final /* synthetic */ j[] l = {u.f(new MutablePropertyReference1Impl(RoomLevelContributerRankFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelManagerFragmentDelegate;", 0))};
    public static final a k = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelContributerRankFragment a(long j, boolean z) {
            RoomLevelContributerRankFragment roomLevelContributerRankFragment = new RoomLevelContributerRankFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_LEVEL_ID", j);
            bundle.putBoolean("ROOM_LEVEL_IS_CURRENT", z);
            roomLevelContributerRankFragment.setArguments(bundle);
            return roomLevelContributerRankFragment;
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean I5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean J5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        return new LinearLayoutManager(this.mContext);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void Z3(RoomLevelContributionInfo roomLevelContributionInfo) {
        super.Z3(roomLevelContributionInfo);
        List rankVoList = roomLevelContributionInfo != null ? roomLevelContributionInfo.getRankVoList() : null;
        this.h = rankVoList;
        F5(rankVoList);
    }

    public final void a6(int i) {
        e eVarB6;
        List list = this.h;
        if ((list != null ? (RoomLevelContributionItemInfo) list.get(i) : null) == null || (eVarB6 = b6()) == null) {
            return;
        }
        List list2 = this.h;
        r.e(list2);
        eVarB6.P2(((RoomLevelContributionItemInfo) list2.get(i)).getUid());
    }

    public final e b6() {
        return (e) this.g.a(this, l[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public RoomLevelContributerRankAdapter N5() {
        return new RoomLevelContributerRankAdapter();
    }

    public final void d6(e eVar) {
        this.g.b(this, l[0], eVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.i = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
        this.j = bundle != null ? bundle.getBoolean("ROOM_LEVEL_IS_CURRENT", false) : false;
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.avatar) {
            a6(i);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().d0(this.i, this.j);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void onSetListener() {
        super.onSetListener();
        ((RoomLevelContributerRankAdapter) this.c).setOnItemChildClickListener(this);
    }
}