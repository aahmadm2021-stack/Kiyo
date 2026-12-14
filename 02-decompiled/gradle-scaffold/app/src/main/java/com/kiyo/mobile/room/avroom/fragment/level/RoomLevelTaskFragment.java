package com.kiyo.mobile.room.avroom.fragment.level;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelTaskAdapter;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.common.ui.recyclerview.decoration.SpacingDecoration;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelTaskBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelTaskItemInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(BaseRoomDetailPresenter.class)
public final class RoomLevelTaskFragment extends BaseMvpFragment<com.kiyo.mobile.room.presenter.base.a, BaseRoomDetailPresenter<com.kiyo.mobile.room.presenter.base.a>> implements com.kiyo.mobile.room.presenter.base.a, BaseQuickAdapter.OnItemChildClickListener {
    private final com.hi.dhl.binding.databind.b a = new com.hi.dhl.binding.databind.b(FragmentLayoutRoomLevelTaskBinding.class, this, (l) null, 4, (k) null);
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: f8.i
        public final Object invoke() {
            return RoomLevelTaskFragment.H5();
        }
    });
    private List c = new ArrayList();
    private final v d = new v();
    private long e;
    private int f;
    private int g;
    static final /* synthetic */ j[] i = {u.i(new PropertyReference1Impl(RoomLevelTaskFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelTaskBinding;", 0)), u.f(new MutablePropertyReference1Impl(RoomLevelTaskFragment.class, "_taskDelegate", "get_taskDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelTaskFragmentDelegate;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelTaskFragment a(long j) {
            RoomLevelTaskFragment roomLevelTaskFragment = new RoomLevelTaskFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_LEVEL_ID", j);
            roomLevelTaskFragment.setArguments(bundle);
            return roomLevelTaskFragment;
        }

        private a() {
        }
    }

    private final RoomLevelTaskAdapter E5() {
        return (RoomLevelTaskAdapter) this.b.getValue();
    }

    private final FragmentLayoutRoomLevelTaskBinding F5() {
        return (FragmentLayoutRoomLevelTaskBinding) this.a.g(this, i[0]);
    }

    public static final RoomLevelTaskAdapter H5() {
        return new RoomLevelTaskAdapter();
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void F0(RoomLevelTaskInfo roomLevelTaskInfo) {
        if (roomLevelTaskInfo != null) {
            this.f = roomLevelTaskInfo.getRoomLv();
            this.g = roomLevelTaskInfo.getNextLv();
            List missions = roomLevelTaskInfo.getMissions();
            r.g(missions, "getMissions(...)");
            this.c = missions;
            F5().title.setText(getString(R.string.room_level_task_upgrade_tip, new Object[]{"LV" + this.g}));
            E5().setNewData(this.c);
        }
    }

    public final f8.j G5() {
        return (f8.j) this.d.a(this, i[1]);
    }

    public final void I5(f8.j jVar) {
        this.d.b(this, i[1], jVar);
    }

    public final void J5(String str) {
        r.h(str, "rule");
        getDialogManager().u(getString(R.string.tip_tips), str, true, (vf.g.d) null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_layout_room_level_task;
    }

    public void initiate() {
        RecyclerView recyclerView = F5().taskList;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.kiyo.mobile.room.avroom.fragment.level.RoomLevelTaskFragment$initiate$1$1
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return true;
            }
        });
        recyclerView.setAdapter(E5());
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new SpacingDecoration(0, recyclerView.getResources().getDimensionPixelOffset(R.dimen.dp_12), false));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.e = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        f8.j jVarG5;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.rule) {
            String rule = ((RoomLevelTaskItemInfo) this.c.get(i2)).getRule();
            r.g(rule, "getRule(...)");
            J5(rule);
        } else {
            if (numValueOf == null || numValueOf.intValue() != R.id.btn || (jVarG5 = G5()) == null) {
                return;
            }
            jVarG5.q0(((RoomLevelTaskItemInfo) this.c.get(i2)).getAction());
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().b0(this.e);
    }

    public void onSetListener() {
        E5().setOnItemChildClickListener(this);
    }
}