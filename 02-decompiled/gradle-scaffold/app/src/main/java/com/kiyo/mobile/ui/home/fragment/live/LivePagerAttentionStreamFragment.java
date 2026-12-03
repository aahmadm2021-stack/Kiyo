package com.kiyo.mobile.ui.home.fragment.live;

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
import com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.constant.Constants;
import e9.b;
import h9.b;
import h9.g;
import java.util.List;
import kotlin.jvm.internal.t;
import p2.m;
import x1.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/home/adpater/LivePagerAttentionAdapter;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LivePagerAttentionStreamFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerAttentionStreamFragment$a g;

    static {
        LivePagerAttentionStreamFragment$a v0 = new LivePagerAttentionStreamFragment$a(0);
        LivePagerAttentionStreamFragment.g = v0;
    }

    public LivePagerAttentionStreamFragment() {
        super();
    }

    public boolean U3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        LivePagerAttentionAdapter v0 = this.l4();
        return v0;
    }

    protected void Z3() {
        g v2 = b.c(this);
        m v4 = new m();
        b v1 = new b(v2, ((g$a) this.c), v4, 20);
        this.b.addOnScrollListener(v1);
        ((LivePagerAttentionAdapter) this.c).setOnItemChildClickListener(this);
        ((LivePagerAttentionAdapter) this.c).setOnItemClickListener(this);
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager b4() {
        t.e(this.mContext, "mContext");
        new NoBugGridLayoutManager().<init>(this.mContext, 2, 0, 0, 12, 0);
        return new NoBugGridLayoutManager();
    }

    protected void c4() {
        int v0 = DisplayUtils.dip2px(this.mContext, 1086324736);
        this.b.setPadding(v0, 0, v0, 0);
    }

    protected void f4() {
        this.onLazyLoadData();
    }

    public void g4() {
        this.onLazyLoadData();
    }

    public int getRootLayoutId() {
        return R.layout.fragment_home_attention;
    }

    protected com.kiyo.mobile.ui.home.adpater.LivePagerAttentionAdapter l4() {
        LivePagerAttentionAdapter v0 = new LivePagerAttentionAdapter();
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
        String v0 = this.getString(R.string.has_no_room);
        this.S3(p0, v0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((LivePagerAttentionAdapter) this.c).getData();
        Object p0 = p0.get(p2);
        if (((HomeRoom) p0) != 0) {
            if (p1 != 0) {
                int p1 = p1.getId();
                if (p1 == R.id.iv_close) {
                }
            }
            if (1 != 0) {
            } else {
            }
            if (0 != 0) {
                Constants.SHOW_RECOMMEND_ROOM = Boolean.FALSE;
                ((LivePagerAttentionAdapter) this.c).m(p2);
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.d4();
        if (p0 != 0) {
            return;
        }
        List p0 = ((LivePagerAttentionAdapter) this.c).getData();
        Object p0 = p0.get(p2);
        if (((HomeRoom) p0) != 0) {
            if (((HomeRoom) p0).itemType == 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                if (0.itemType == 0) {
                    t.e(this.mContext, "mContext");
                    long v1 = 0.getUid();
                    int v3 = 0.getType();
                    String v4 = 0.getAvatar();
                    p.n(this.mContext, v1, v2, v3, v4, 0, 0, 48, 0);
                } else {
                    t.e(this.mContext, "mContext");
                    long v1 = 0.getUid();
                    UserInfoActivity.l.a(this.mContext, v1, v2);
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.W3();
        ((HomePresenter) v0).getRoomAttention(v1);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    // === Inner / Anonymous Class: LivePagerAttentionStreamFragment$a ===
    // Source file: SourceFile
    public final class LivePagerAttentionStreamFragment$a {
        private LivePagerAttentionStreamFragment$a() {
            super();
        }

        public LivePagerAttentionStreamFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LivePagerAttentionStreamFragment a() {
            LivePagerAttentionStreamFragment v0 = new LivePagerAttentionStreamFragment();
            return v0;
        }

    }
}
