package com.kiyo.mobile.ui.home.fragment.live;

import a4.m;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import androidx.lifecycle.j;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import com.netease.nim.uikit.R;
import com.netease.nim.uikit.team.viewholder.TeamMemberHolder;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;

@lf.b(HomePresenter.class)
public final class LivePagerTagStreamFragment extends BaseMvpListFragment<LiveStreamByTagAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    public static final a i = new a(null);
    private int g;
    private boolean h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final LivePagerTagStreamFragment a(int i) {
            LivePagerTagStreamFragment livePagerTagStreamFragment = new LivePagerTagStreamFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TAG_ID", i);
            livePagerTagStreamFragment.setArguments(bundle);
            return livePagerTagStreamFragment;
        }

        private a() {
        }
    }

    public static final class b implements j {
        b() {
        }

        public void onStart(c0 c0Var) {
            r.h(c0Var, TeamMemberHolder.OWNER);
            super.onStart(c0Var);
            if (LivePagerTagStreamFragment.this.h) {
                return;
            }
            LivePagerTagStreamFragment.this.onLazyLoadData();
            LivePagerTagStreamFragment.this.h = true;
        }
    }

    private final String c6() {
        int i2 = this.g;
        if (i2 == 10) {
            return "click_stream_access_room";
        }
        if (i2 == 13) {
            return "click_new_access_room";
        }
        if (i2 != 20) {
            return i2 != 22 ? "" : "click_party_access_room";
        }
        return "click_game_access_room";
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        this.b.addOnScrollListener(new h3.b(of.b.c(this), this.c, new m(), 20));
        ((LiveStreamByTagAdapter) this.c).setOnItemClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = f.a(this.mContext, 7.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getTagVideoRoomList(this.g, K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getTagVideoRoomList(this.g, K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public LiveStreamByTagAdapter N5() {
        return new LiveStreamByTagAdapter();
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetTagVideoRoomListResult(List list) {
        G5(list, getString(R.string.has_no_room));
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getInt("TAG_ID", 0) : 0;
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        HomeRoom homeRoom;
        if (S5() || (homeRoom = (HomeRoom) ((LiveStreamByTagAdapter) this.c).getData().get(i2)) == null) {
            return;
        }
        String strC6 = c6();
        if (strC6.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(strC6);
        }
        Context context = this.mContext;
        r.g(context, "mContext");
        o.m(context, homeRoom.getUid(), homeRoom.getType(), "", homeRoom.getGameType(), false, 32, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().getTagVideoRoomList(this.g, K5());
    }

    public void onResume() {
        super.onResume();
        if (this.h) {
            return;
        }
        onLazyLoadData();
        this.h = true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onViewCreated(View view, Bundle bundle) {
        r.h(view, "view");
        super.onViewCreated(view, bundle);
        getViewLifecycleOwner().getLifecycle().a(new b());
    }
}