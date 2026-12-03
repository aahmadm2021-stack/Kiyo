package com.kiyo.mobile.ui.home.fragment.live;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import e9.b;
import h9.b;
import h9.g;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import p2.m;
import x1.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/home/adpater/LiveStreamRecyclerAdapter;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LivePagerMainStreamFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerMainStreamFragment$a h;
    static final kotlin.reflect.j[] i;
    private final com.tongdaxing.erban.libcommon.ext.n g;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(LivePagerMainStreamFragment.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/ui/home/fragment/live/HomePageLiveStreamFragmentDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        LivePagerMainStreamFragment.i = new j[][1];
        LivePagerMainStreamFragment$a v0 = new LivePagerMainStreamFragment$a(0);
        LivePagerMainStreamFragment.h = v0;
    }

    public LivePagerMainStreamFragment() {
        super();
        n v0 = new n();
        this.g = v0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        LiveStreamRecyclerAdapter v0 = this.m4();
        return v0;
    }

    protected void Z3() {
        g v2 = b.c(this);
        m v4 = new m();
        b v1 = new b(v2, ((g$a) this.c), v4, 20);
        this.b.addOnScrollListener(v1);
        ((LiveStreamRecyclerAdapter) this.c).setOnItemClickListener(this);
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
        a v0 = this.l4();
        if (v0 != 0) {
            v0.B2();
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((HomePresenter) v0).getHomeVideoRoomList(v1);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((HomePresenter) v0).getHomeVideoRoomList(v1);
    }

    public final com.kiyo.mobile.ui.home.fragment.live.a l4() {
        Object v0 = this.g.a(this, LivePagerMainStreamFragment.i[0]);
        return ((a) v0);
    }

    public void m2() {
        a v0 = this.l4();
        if (v0 != 0) {
            v0.B2();
        }
        this.m2();
    }

    protected com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter m4() {
        Lifecycle v1 = this.getLifecycle();
        t.e(v1, "<get-lifecycle>(...)");
        LiveStreamRecyclerAdapter v0 = new LiveStreamRecyclerAdapter(v1);
        return v0;
    }

    public void onGetCountryVideoRoomListResult(java.util.List p0) {
        a.a(this, p0);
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

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((LiveStreamRecyclerAdapter) this.c).getData();
        t.c(p0);
        boolean p1 = ((Collection) p0).isEmpty();
        if ((p1 ^ 1) != 0) {
            if (p2 >= 0) {
                int p1 = p0.size();
                if (p2 < p1) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object p0 = 0.get(p2);
                    if (((HomeRoom) p0) != 0) {
                        if (((HomeRoom) p0).itemType == 0) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (((HomeRoom) p0) != 0) {
                            b.c("click_popular_access_room");
                            t.e(this.mContext, "mContext");
                            long v4 = ((HomeRoom) p0).getUid();
                            int v6 = ((HomeRoom) p0).getType();
                            String v7 = ((HomeRoom) p0).getAvatar();
                            int v8 = ((HomeRoom) p0).getGameType();
                            p.n(this.mContext, v4, v5, v6, v7, v8, 0, 32, 0);
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        a v0 = this.l4();
        if (v0 != 0) {
            v0.B2();
        }
        b.c("access_homepage");
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((HomePresenter) v0).getHomeVideoRoomList(v1);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        String v0 = this.getString(R.string.has_no_room);
        this.S3(p0, v0);
    }

    // === Inner / Anonymous Class: LivePagerMainStreamFragment$a ===
    // Source file: SourceFile
    public final class LivePagerMainStreamFragment$a {
        private LivePagerMainStreamFragment$a() {
            super();
        }

        public LivePagerMainStreamFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

    }
}
