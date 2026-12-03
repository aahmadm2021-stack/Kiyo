package com.kiyo.mobile.ui.home.fragment.live;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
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
public final class LivePagerTagStreamFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerTagStreamFragment$a h;
    private int g;

    static {
        LivePagerTagStreamFragment$a v0 = new LivePagerTagStreamFragment$a(0);
        LivePagerTagStreamFragment.h = v0;
    }

    public LivePagerTagStreamFragment() {
        super();
    }

    private final String l4() {
        if (this.g != 10) {
            if (this.g != 13) {
                if (this.g != 20) {
                    if (this.g != 22) {
                    } else {
                    }
                    return "click_stream_access_room";
                }
            }
        }
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        LiveStreamByTagAdapter v0 = this.m4();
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
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.g, v2);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.g, v2);
    }

    protected com.kiyo.mobile.ui.home.adpater.LiveStreamByTagAdapter m4() {
        LiveStreamByTagAdapter v0 = new LiveStreamByTagAdapter();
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
        String v0 = this.getString(R.string.has_no_room);
        this.S3(p0, v0);
    }

    public void onGetVideoRoomContinentsResult(java.util.List p0) {
        a.e(this, p0);
    }

    public void onHomeAttentionListSuccess(java.util.List p0) {
        a.f(this, p0);
    }

    protected void onInitArguments(android.os.Bundle p0) {
        if (p0 != 0) {
            int v0 = p0.getInt("TAG_ID", 0);
        }
        this.g = v0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((LiveStreamByTagAdapter) this.c).getData();
        Object p0 = p0.get(p2);
        if (((HomeRoom) p0) != 0) {
            String p1 = this.l4();
            int p2 = p1.length();
            if (p2 > 0) {
            } else {
            }
            if (0 != 0) {
                b.c(p1);
            }
            t.e(this.mContext, "mContext");
            long v1 = ((HomeRoom) p0).getUid();
            int v3 = ((HomeRoom) p0).getType();
            String v4 = ((HomeRoom) p0).getAvatar();
            int v5 = ((HomeRoom) p0).getGameType();
            p.n(this.mContext, v1, v2, v3, v4, v5, 0, 32, 0);
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.g, v2);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: LivePagerTagStreamFragment$a ===
    // Source file: SourceFile
    public final class LivePagerTagStreamFragment$a {
        private LivePagerTagStreamFragment$a() {
            super();
        }

        public LivePagerTagStreamFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LivePagerTagStreamFragment a(int p0) {
            LivePagerTagStreamFragment v0 = new LivePagerTagStreamFragment();
            Bundle v1 = new Bundle();
            v1.putInt("TAG_ID", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
