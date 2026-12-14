package com.kiyo.mobile.ui.home.fragment.live;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.f;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;

@b(HomePresenter.class)
public final class LivePagerMainStreamFragment extends BaseMvpListFragment<LiveStreamRecyclerAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener {
    private final v g = new v();
    static final /* synthetic */ j[] i = {u.f(new MutablePropertyReference1Impl(LivePagerMainStreamFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/fragment/live/HomePageLiveStreamFragmentDelegate;", 0))};
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void A1() {
        ua.a aVarA6 = a6();
        if (aVarA6 != null) {
            aVarA6.G4();
        }
        super.A1();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((LiveStreamRecyclerAdapter) this.c).setOnItemClickListener(this);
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
        ua.a aVarA6 = a6();
        if (aVarA6 != null) {
            aVarA6.G4();
        }
        getMvpPresenter().getHomeVideoRoomList(K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getHomeVideoRoomList(K5());
    }

    public final ua.a a6() {
        return (ua.a) this.g.a(this, i[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public LiveStreamRecyclerAdapter N5() {
        return new LiveStreamRecyclerAdapter();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        RoomInfo roomInfo;
        List data = ((LiveStreamRecyclerAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (roomInfo = (HomeRoom) data.get(i2)) == null) {
            return;
        }
        RoomInfo roomInfo2 = ((HomeRoom) roomInfo).itemType == 0 ? roomInfo : null;
        if (roomInfo2 != null) {
            FirebaseStatisticManager.onFirebaseEvent("click_popular_access_room");
            Context context = this.mContext;
            r.g(context, "mContext");
            o.m(context, roomInfo2.getUid(), roomInfo2.getType(), "", roomInfo2.getGameType(), false, 32, null);
        }
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        ua.a aVarA6 = a6();
        if (aVarA6 != null) {
            aVarA6.G4();
        }
        FirebaseStatisticManager.onFirebaseEvent("access_homepage");
        getMvpPresenter().getHomeVideoRoomList(K5());
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onLiveVideoRoomSucceed(List list) {
        G5(list, getString(R.string.has_no_room));
    }
}