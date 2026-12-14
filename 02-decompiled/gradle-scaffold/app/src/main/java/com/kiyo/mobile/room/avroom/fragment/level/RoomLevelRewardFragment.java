package com.kiyo.mobile.room.avroom.fragment.level;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.room.avroom.adapter.level.RoomLevelRewardAdapter;
import com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.room.presenter.base.BaseRoomDetailPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.databinding.FragmentLayoutRoomLevelRewardBinding;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardInfo;
import com.tongdaxing.xchat_core.bean.room.level.RoomLevelRewardItemInfo;
import f8.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.jvm.internal.x;
import kotlin.reflect.j;
import lf.b;
import vh.l;

@b(BaseRoomDetailPresenter.class)
public final class RoomLevelRewardFragment extends BaseMvpFragment<com.kiyo.mobile.room.presenter.base.a, BaseRoomDetailPresenter<com.kiyo.mobile.room.presenter.base.a>> implements com.kiyo.mobile.room.presenter.base.a {
    private RoomLevelRewardInfo c;
    private long d;
    static final /* synthetic */ j[] g = {u.i(new PropertyReference1Impl(RoomLevelRewardFragment.class, "_binding", "get_binding()Lcom/tongdaxing/erban/databinding/FragmentLayoutRoomLevelRewardBinding;", 0)), u.f(new MutablePropertyReference1Impl(RoomLevelRewardFragment.class, "_rewardDelegate", "get_rewardDelegate()Lcom/kiyo/mobile/room/avroom/fragment/level/RoomLevelRewardFragmentDelegate;", 0))};
    public static final a f = new a(null);
    private final com.hi.dhl.binding.databind.b a = new com.hi.dhl.binding.databind.b(FragmentLayoutRoomLevelRewardBinding.class, this, (l) null, 4, (k) null);
    private final f b = g.a(LazyThreadSafetyMode.NONE, new vh.a() { // from class: f8.g
        public final Object invoke() {
            return RoomLevelRewardFragment.J5();
        }
    });
    private final v e = new v();

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final RoomLevelRewardFragment a(long j) {
            RoomLevelRewardFragment roomLevelRewardFragment = new RoomLevelRewardFragment();
            Bundle bundle = new Bundle();
            bundle.putLong("ROOM_LEVEL_ID", j);
            roomLevelRewardFragment.setArguments(bundle);
            return roomLevelRewardFragment;
        }

        private a() {
        }
    }

    private final RoomLevelRewardAdapter F5() {
        return (RoomLevelRewardAdapter) this.b.getValue();
    }

    private final FragmentLayoutRoomLevelRewardBinding G5() {
        return (FragmentLayoutRoomLevelRewardBinding) this.a.g(this, g[0]);
    }

    public static final void I5(RoomLevelRewardFragment roomLevelRewardFragment, View view) {
        h hVarH5 = roomLevelRewardFragment.H5();
        if (hVarH5 != null) {
            hVarH5.r2();
        }
    }

    public static final RoomLevelRewardAdapter J5() {
        return new RoomLevelRewardAdapter();
    }

    public final h H5() {
        return (h) this.e.a(this, g[1]);
    }

    public final void K5(h hVar) {
        this.e.b(this, g[1], hVar);
    }

    @Override // com.kiyo.mobile.room.presenter.base.a
    public void N(RoomLevelRewardInfo roomLevelRewardInfo) {
        Collection roomRewards;
        Collection supportRewards;
        Collection roomOwnerRewards;
        this.c = roomLevelRewardInfo;
        ArrayList arrayList = new ArrayList(0);
        if (roomLevelRewardInfo != null && (roomOwnerRewards = roomLevelRewardInfo.getRoomOwnerRewards()) != null) {
            if (roomOwnerRewards.size() <= 0) {
                roomOwnerRewards = null;
            }
            if (roomOwnerRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo.setItemType(1);
                roomLevelRewardItemInfo.setName(getString(R.string.room_level_task_reward_for_room_owner));
                arrayList.add(roomLevelRewardItemInfo);
                arrayList.addAll(roomOwnerRewards);
            }
        }
        if (roomLevelRewardInfo != null && (supportRewards = roomLevelRewardInfo.getSupportRewards()) != null) {
            if (supportRewards.size() <= 0) {
                supportRewards = null;
            }
            if (supportRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo2 = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo2.setItemType(1);
                x xVar = x.a;
                Locale locale = Locale.US;
                String string = this.mContext.getString(R.string.room_level_task_reward_for_room_contributor);
                r.g(string, "getString(...)");
                String str = String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(roomLevelRewardInfo.getNum())}, 1));
                r.g(str, "format(...)");
                roomLevelRewardItemInfo2.setName(str);
                arrayList.add(roomLevelRewardItemInfo2);
                arrayList.addAll(supportRewards);
            }
        }
        if (roomLevelRewardInfo != null && (roomRewards = roomLevelRewardInfo.getRoomRewards()) != null) {
            if (roomRewards.size() <= 0) {
                roomRewards = null;
            }
            if (roomRewards != null) {
                RoomLevelRewardItemInfo roomLevelRewardItemInfo3 = new RoomLevelRewardItemInfo();
                roomLevelRewardItemInfo3.setItemType(1);
                roomLevelRewardItemInfo3.setName(getString(R.string.room_level_task_reward_for_room));
                arrayList.add(roomLevelRewardItemInfo3);
                arrayList.addAll(roomRewards);
            }
        }
        F5().setNewData(arrayList);
        TextView textView = G5().title;
        RoomLevelRewardInfo roomLevelRewardInfo2 = this.c;
        textView.setText(getString(R.string.room_level_task_reward_tip, new Object[]{"LV" + (roomLevelRewardInfo2 != null ? Integer.valueOf(roomLevelRewardInfo2.getNextLv()) : null)}));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public int getRootLayoutId() {
        return R.layout.fragment_layout_room_level_reward;
    }

    public void initiate() {
        RecyclerView recyclerView = G5().listReward;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new NoBugGridLayoutManager(context) { // from class: com.kiyo.mobile.room.avroom.fragment.level.RoomLevelRewardFragment$initiate$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, 4, 0, false, 12, null);
                r.e(context);
            }

            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return true;
            }
        });
        recyclerView.setAdapter(F5());
        recyclerView.setHasFixedSize(true);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.d = bundle != null ? bundle.getLong("ROOM_LEVEL_ID", 0L) : 0L;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().e0(this.d);
    }

    public void onSetListener() {
        G5().btnDetail.setOnClickListener(new View.OnClickListener() { // from class: f8.f
            public final void onClick(View view) {
                RoomLevelRewardFragment.I5(this.a, view);
            }
        });
    }
}