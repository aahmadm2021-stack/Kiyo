package com.kiyo.mobile.ui.home.fragment.live;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamByTagAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.CountryInfo;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import e9.b;
import h9.b;
import h9.g;
import java.util.List;
import kotlin.jvm.internal.t;
import p2.m;
import x1.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/home/adpater/LiveStreamByTagAdapter;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LivePagerNationStreamFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerNationStreamFragment$a h;
    private com.tongdaxing.xchat_core.bean.home.CountryInfo g;

    static {
        LivePagerNationStreamFragment$a v0 = new LivePagerNationStreamFragment$a(0);
        LivePagerNationStreamFragment.h = v0;
    }

    public LivePagerNationStreamFragment() {
        super();
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        LiveStreamByTagAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        g v2 = b.c(this);
        m v4 = new m();
        b v1 = new b(v2, ((g$a) this.c), v4, 20);
        this.b.addOnScrollListener(v1);
        ((LiveStreamByTagAdapter) this.c).setOnItemClickListener(this);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 2, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected void c4() {
        int v0 = DisplayUtils.dip2px(this.mContext, 1088421888);
        this.b.setPadding(v0, 0, v0, 0);
    }

    protected void f4() {
        this.g4();
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        if (this.g != 0) {
            String v2 = this.g.getCountryShort();
        } else {
        }
        if (0 == 0) {
        }
        ((HomePresenter) v0).getCountryVideoRoom(v1, "");
    }

    protected com.kiyo.mobile.ui.home.adpater.LiveStreamByTagAdapter l4() {
        LiveStreamByTagAdapter v0 = new LiveStreamByTagAdapter();
        return v0;
    }

    public final void m4(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        t.f(p0, "countryInfo");
        boolean v0 = this.isDetached();
        if (v0 == 0) {
            boolean v0 = this.isRemoving();
            if (v0 == 0) {
                boolean v0 = this.isAdded();
                if (v0 == 0) {
                } else {
                    this.g = p0;
                    Bundle v0 = new Bundle();
                    v0.putParcelable("NATION_COUNTRY", p0);
                    this.setArguments(v0);
                    this.i4(1);
                    if (this.a == 0) {
                        return;
                    }
                    this.a.setRefreshing(1);
                    this.g4();
                }
            }
        }
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        String v0 = this.getString(R.string.no_user_living);
        this.T3(p0, v0, R.mipmap.icon_live_stream_unable);
    }

    public void onGetHomeRoomTagListResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetHomeTopInfoResult(com.tongdaxing.xchat_core.bean.user.HomeTopInfo p0) {
        a.c(this, p0);
    }

    public void onGetTagVideoRoomListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            Parcelable p0 = p0.getParcelable("NATION_COUNTRY");
        } else {
        }
        this.g = 0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((LiveStreamByTagAdapter) this.c).getData();
        Object p0 = p0.get(p2);
        if (((HomeRoom) p0) != 0) {
            b.c("click_nation_access_room");
            t.e(this.mContext, "mContext");
            long v1 = ((HomeRoom) p0).getUid();
            int v3 = ((HomeRoom) p0).getType();
            String v4 = ((HomeRoom) p0).getAvatar();
            int v5 = ((HomeRoom) p0).getGameType();
            p.n(this.mContext, v1, v2, v3, v4, v5, 0, 32, 0);
        }
    }

    protected void onLazyLoadData() {
        this.g4();
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: LivePagerNationStreamFragment$a ===
    // Source file: SourceFile
    public final class LivePagerNationStreamFragment$a {
        private LivePagerNationStreamFragment$a() {
            super();
        }

        public LivePagerNationStreamFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LivePagerNationStreamFragment a(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
            t.f(p0, "countryInfo");
            LivePagerNationStreamFragment v0 = new LivePagerNationStreamFragment();
            Bundle v1 = new Bundle();
            v1.putParcelable("NATION_COUNTRY", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
