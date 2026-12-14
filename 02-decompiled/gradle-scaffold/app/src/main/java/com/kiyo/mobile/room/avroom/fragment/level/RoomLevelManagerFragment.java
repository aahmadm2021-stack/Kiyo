package com.kiyo.mobile.room.avroom.fragment.level;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelManagerAdapter;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelManagerInfo;
import f8.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;

public final class RoomLevelManagerFragment extends BaseMvpListFragment<RoomLevelManagerAdapter, com.kiyo.mobile.room.presenter.base.a, BaseRoomDetailPresenter<com.kiyo.mobile.room.presenter.base.a>> implements com.kiyo.mobile.room.presenter.base.a, BaseQuickAdapter.OnItemChildClickListener {
    private final v g = new v();
    private List h;
    static final /* synthetic */ j[] j = {u.f(new MutablePropertyReference1Impl(RoomLevelManagerFragment.class, "_managerDelegate", "get_managerDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelManagerFragmentDelegate;", 0))};
    public static final a i = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelManagerFragment a(List list) {
            r.h(list, "data");
            RoomLevelManagerFragment roomLevelManagerFragment = new RoomLevelManagerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("ROOM_LEVEL_MANAGER", (ArrayList) list);
            roomLevelManagerFragment.setArguments(bundle);
            return roomLevelManagerFragment;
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

    public final void a6(int i2) {
        e eVarB6;
        List list = this.h;
        if ((list != null ? (RoomLevelManagerInfo) list.get(i2) : null) == null || (eVarB6 = b6()) == null) {
            return;
        }
        List list2 = this.h;
        r.e(list2);
        eVarB6.P2(((RoomLevelManagerInfo) list2.get(i2)).getAccount());
    }

    public final e b6() {
        return (e) this.g.a(this, j[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public RoomLevelManagerAdapter N5() {
        return new RoomLevelManagerAdapter();
    }

    public final void d6(e eVar) {
        this.g.b(this, j[0], eVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        Bundle arguments = getArguments();
        this.h = arguments != null ? arguments.getParcelableArrayList("ROOM_LEVEL_MANAGER") : null;
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_avatar) {
            a6(i2);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        G5(this.h, getString(R.string.room_manager_not_set));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void onSetListener() {
        super.onSetListener();
        ((RoomLevelManagerAdapter) this.c).setOnItemChildClickListener(this);
    }
}