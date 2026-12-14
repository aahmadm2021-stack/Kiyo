package com.kiyo.mobile.ui.home.fragment.live;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.IHomeView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.kiyo.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment;
import com.kiyo.mobile.ui.me.user.widget.e;
import com.kiyo.mobile.ui.me.user.widget.j;
import com.kiyo.mobile.ui.me.user.widget.k;
import com.kiyo.mobile.ui.me.user.widget.p;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.initial.InitCoreClient;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.statistic.FirebaseStatisticManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.u;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.r;
import lf.b;

@b(HomePresenter.class)
public final class LivePagerSubRoomListFragment extends BaseMvpListFragment<LiveStreamRecyclerAdapter, IHomeView, HomePresenter> implements IHomeView, BaseQuickAdapter.OnItemClickListener, k {
    public static final a k = new a(null);
    private final f g;
    private int h;
    private com.kiyo.mobile.ui.me.user.widget.b i;
    private final f j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final LivePagerSubRoomListFragment a(int i) {
            LivePagerSubRoomListFragment livePagerSubRoomListFragment = new LivePagerSubRoomListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("TAG_ID", i);
            livePagerSubRoomListFragment.setArguments(bundle);
            return livePagerSubRoomListFragment;
        }

        private a() {
        }
    }

    public LivePagerSubRoomListFragment() {
        vh.a aVar = new vh.a() { // from class: ua.d
            public final Object invoke() {
                return LivePagerSubRoomListFragment.k6();
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = g.a(lazyThreadSafetyMode, aVar);
        this.j = g.a(lazyThreadSafetyMode, new vh.a() { // from class: ua.e
            public final Object invoke() {
                return LivePagerSubRoomListFragment.g6(this.a);
            }
        });
    }

    private final String e6() {
        int i = this.h;
        if (i == 10) {
            return "click_stream_access_room";
        }
        if (i == 13) {
            return "click_new_access_room";
        }
        if (i != 20) {
            return i != 22 ? "" : "click_party_access_room";
        }
        return "click_game_access_room";
    }

    private final void f6() throws UnsupportedOperationException {
        com.kiyo.mobile.ui.me.user.widget.b bVar;
        com.kiyo.mobile.ui.me.user.widget.b bVar2 = null;
        if (i6().size() >= 4) {
            com.kiyo.mobile.ui.me.user.widget.b bVar3 = this.i;
            if (bVar3 == null) {
                r.z("headView");
            } else {
                bVar2 = bVar3;
            }
            bVar2.o((HomeRoom) u.d0(i6(), 0), (HomeRoom) u.d0(i6(), 1), (HomeRoom) u.d0(i6(), 2), (HomeRoom) u.d0(i6(), 3));
            ArrayList arrayList = new ArrayList(i6().subList(4, i6().size()));
            com.tongdaxing.erban.libcommon.ext.b.h(h6());
            ((LiveStreamRecyclerAdapter) this.c).setNewData(arrayList);
            return;
        }
        if (!i6().isEmpty()) {
            com.kiyo.mobile.ui.me.user.widget.b bVar4 = this.i;
            if (bVar4 == null) {
                r.z("headView");
                bVar4 = null;
            }
            bVar4.o((HomeRoom) u.d0(i6(), 0), (HomeRoom) u.d0(i6(), 1), (HomeRoom) u.d0(i6(), 2), (HomeRoom) u.d0(i6(), 3));
            com.tongdaxing.erban.libcommon.ext.b.h(h6());
            ((LiveStreamRecyclerAdapter) this.c).setNewData((List) null);
            return;
        }
        com.kiyo.mobile.ui.me.user.widget.b bVar5 = this.i;
        if (bVar5 == null) {
            r.z("headView");
            bVar = null;
        } else {
            bVar = bVar5;
        }
        com.kiyo.mobile.ui.me.user.widget.b.p(bVar, null, null, null, null, 15, null);
        if (NetworkUtils.isNetworkStrictlyAvailable(this.mContext)) {
            e eVarH6 = h6();
            String string = getString(R.string.has_no_room);
            r.g(string, "getString(...)");
            eVarH6.c(string);
        } else {
            h6().b();
        }
        ((LiveStreamRecyclerAdapter) this.c).setNewData((List) null);
    }

    public static final e g6(LivePagerSubRoomListFragment livePagerSubRoomListFragment) {
        Context context = livePagerSubRoomListFragment.mContext;
        r.g(context, "mContext");
        return new e(context, null, 0, 6, null);
    }

    private final e h6() {
        return (e) this.j.getValue();
    }

    public static final ArrayList k6() {
        return new ArrayList(0);
    }

    public static final void m6(LivePagerSubRoomListFragment livePagerSubRoomListFragment, View view) {
        if (livePagerSubRoomListFragment.h6().a()) {
            livePagerSubRoomListFragment.onReloadData();
        }
    }

    public static final void n6(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public boolean J5() {
        return false;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        ((LiveStreamRecyclerAdapter) this.c).setOnItemClickListener(this);
        h6().setOnClickListener(new View.OnClickListener() { // from class: ua.f
            public final void onClick(View view) {
                LivePagerSubRoomListFragment.m6(this.a, view);
            }
        });
        com.kiyo.mobile.ui.me.user.widget.b bVar = this.i;
        if (bVar == null) {
            r.z("headView");
            bVar = null;
        }
        bVar.m(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected RecyclerView.LayoutManager Q5() {
        Context context = this.mContext;
        r.g(context, "mContext");
        return new NoBugGridLayoutManager(context, 2, 0, false, 12, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void R5() {
        int iA = com.juxiao.androidx.widget.f.a(this.mContext, 7.0f);
        this.b.setPadding(iA, 0, iA, 0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().getTagVideoRoomList(this.h, K5());
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().getTagVideoRoomList(this.h, K5());
    }

    public final List i6() {
        return (List) this.g.getValue();
    }

    public final int j6() {
        return this.h;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public LiveStreamRecyclerAdapter N5() {
        LiveStreamRecyclerAdapter liveStreamRecyclerAdapter = new LiveStreamRecyclerAdapter();
        View view = this.i;
        if (view == null) {
            r.z("headView");
            view = null;
        }
        liveStreamRecyclerAdapter.addHeaderView(view);
        com.tongdaxing.erban.libcommon.ext.b.h(h6());
        liveStreamRecyclerAdapter.addFooterView(h6());
        return liveStreamRecyclerAdapter;
    }

    public final void o6(List list) {
        com.kiyo.mobile.ui.me.user.widget.b bVar = this.i;
        if (bVar == null) {
            r.z("headView");
            bVar = null;
        }
        Lifecycle lifecycle = getLifecycle();
        r.g(lifecycle, "<get-lifecycle>(...)");
        bVar.n(list, lifecycle);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment, com.kiyo.mobile.base.fragment.BaseMvpFragment
    public void onDestroyView() {
        LiveStreamRecyclerAdapter liveStreamRecyclerAdapter = (LiveStreamRecyclerAdapter) this.c;
        View view = this.i;
        if (view == null) {
            r.z("headView");
            view = null;
        }
        liveStreamRecyclerAdapter.removeHeaderView(view);
        ((LiveStreamRecyclerAdapter) this.c).removeFooterView(h6());
        ((LiveStreamRecyclerAdapter) this.c).setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: ua.g
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                LivePagerSubRoomListFragment.n6(baseQuickAdapter, view2, i);
            }
        });
        this.c = null;
        of.b.c(this).o();
        super.onDestroyView();
    }

    @Override // com.kiyo.mobile.presenter.home.IHomeView
    public void onGetTagVideoRoomListResult(List list) throws UnsupportedOperationException {
        boolean z;
        if ((list != null ? list.size() : 0) != 0 || K5() == 1) {
            hideStatus();
            if (K5() == 1) {
                i6().clear();
                if (list != null) {
                    i6().addAll(list);
                }
                f6();
            } else if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    HomeRoom homeRoom = (HomeRoom) it.next();
                    List listI6 = i6();
                    if (listI6 != null && listI6.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it2 = listI6.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        } else {
                            if (((HomeRoom) it2.next()).getRoomId() == homeRoom.getRoomId()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (!z) {
                        arrayList.add(homeRoom);
                    }
                }
                i6().addAll(arrayList);
                ((LiveStreamRecyclerAdapter) this.c).addData(arrayList);
            }
            if (K5() == 1) {
                this.a.setRefreshing(false);
                ((LiveStreamRecyclerAdapter) this.c).disableLoadMoreIfNotFullPage(this.b);
            } else {
                ((LiveStreamRecyclerAdapter) this.c).loadMoreComplete();
            }
        } else {
            G5(list, getString(R.string.has_no_room));
        }
        CoreManager.notifyClients(InitCoreClient.class, "onRefreshedPopularRoom", new Object[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        int i = bundle != null ? bundle.getInt("TAG_ID", 0) : 0;
        this.h = i;
        if (i == 25) {
            Context context = this.mContext;
            r.g(context, "mContext");
            this.i = new p(context, null, 0, 6, null);
        } else {
            Context context2 = this.mContext;
            r.g(context2, "mContext");
            this.i = new j(context2, null, 0, 6, null);
        }
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        HomeRoom homeRoom;
        if (S5()) {
            return;
        }
        List data = ((LiveStreamRecyclerAdapter) this.c).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i)) == null) {
            return;
        }
        String strE6 = e6();
        if (strE6.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(strE6);
        }
        Context context = this.mContext;
        r.g(context, "mContext");
        o.m(context, homeRoom.getUid(), homeRoom.getType(), "", homeRoom.getGameType(), false, 32, null);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        com.kiyo.mobile.ui.me.user.widget.b bVar = this.i;
        if (bVar == null) {
            r.z("headView");
            bVar = null;
        }
        bVar.q();
        getMvpPresenter().getTagVideoRoomList(this.h, K5());
    }

    @Override // com.kiyo.mobile.ui.me.user.widget.k
    public void s2(long j, int i) {
        String strE6 = e6();
        if (strE6.length() > 0) {
            FirebaseStatisticManager.onFirebaseEvent(strE6);
        }
        Context context = this.mContext;
        r.g(context, "mContext");
        o.m(context, j, i, null, 0, false, 56, null);
    }
}