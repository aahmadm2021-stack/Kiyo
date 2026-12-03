package com.kiyo.mobile.ui.home.fragment.live;

import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpFragment;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.presenter.home.HomePresenter;
import com.kiyo.mobile.presenter.home.a;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.room.layoutmanager.NoBugGridLayoutManager;
import com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import e9.b;
import h9.b;
import h9.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.t;
import p2.m;
import x1.b;
import z4.b;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpListFragment<Lcom/kiyo/mobile/ui/home/adpater/LiveStreamRecyclerAdapter;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/kiyo/mobile/presenter/home/HomePresenter;>;Lcom/kiyo/mobile/presenter/home/IHomeView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;
@b("Lcom/kiyo/mobile/presenter/home/HomePresenter;")
public final class LivePagerSubRoomListFragment extends com.kiyo.mobile.base.fragment.BaseMvpListFragment implements com.kiyo.mobile.presenter.home.IHomeView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener {
    public static final com.kiyo.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment$a k;
    private Runnable g;
    private final kotlin.f h;
    private com.tongdaxing.xchat_core.bean.home.HomeRoom i;
    private int j;

    static {
        LivePagerSubRoomListFragment$a v0 = new LivePagerSubRoomListFragment$a(0);
        LivePagerSubRoomListFragment.k = v0;
    }

    public LivePagerSubRoomListFragment() {
        super();
        f v0 = g.a(LazyThreadSafetyMode.NONE, LivePagerSubRoomListFragment$homeRoomList$2.INSTANCE);
        this.h = v0;
    }

    private final String l4() {
        if (this.j != 10) {
            if (this.j != 13) {
                if (this.j != 20) {
                    if (this.j != 22) {
                    } else {
                    }
                    return "click_stream_access_room";
                }
            }
        }
    }

    public boolean V3() {
        return 0;
    }

    public com.chad.library.adapter.base.BaseQuickAdapter Y3() {
        LiveStreamRecyclerAdapter v0 = this.n4();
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
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.j, v2);
    }

    public void g4() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.j, v2);
    }

    public final java.util.List m4() {
        Object v0 = this.h.getValue();
        return ((List) v0);
    }

    protected com.kiyo.mobile.ui.home.adpater.LiveStreamRecyclerAdapter n4() {
        Lifecycle v1 = this.getLifecycle();
        t.e(v1, "<get-lifecycle>(...)");
        LiveStreamRecyclerAdapter v0 = new LiveStreamRecyclerAdapter(v1);
        if (this.j == 25) {
        } else {
        }
        v0.s(0);
        return v0;
    }

    public final void o4(java.util.List p0) {
        if (p0 != 0) {
            int v0 = p0.size();
            if (v0 > 0) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                HomeRoom v0 = new HomeRoom();
                v0.setMasterBanner(0);
                v0.itemType = 1;
                this.i = v0;
            }
        }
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
        ArrayList v0 = new ArrayList();
        if (p0 != 0) {
            int v2 = p0.size();
        } else {
        }
        if (0 == 0) {
            int v2 = this.W3();
            if (v2 != 1) {
                String v0 = this.getString(R.string.has_no_room);
                this.S3(p0, v0);
            } else {
                this.hideStatus();
                int v2 = this.W3();
                if (v2 == 1) {
                    List v2 = this.m4();
                    v2.clear();
                }
                if (p0 != 0) {
                    List v2 = this.m4();
                    v2.addAll(((Collection) p0));
                }
                List p0 = this.m4();
                int p0 = p0.size();
                if (p0 >= 4) {
                    List p0 = this.m4();
                    List p0 = p0.subList(0, 4);
                    v0.addAll(((Collection) p0));
                    if (this.i != 0) {
                        v0.add(this.i);
                    }
                    List p0 = this.m4();
                    List v4 = this.m4();
                    int v4 = v4.size();
                    List p0 = p0.subList(4, v4);
                    v0.addAll(((Collection) p0));
                } else {
                    List p0 = this.m4();
                    int p0 = p0.size();
                    if (p0 == 0) {
                        if (this.i != 0) {
                            v0.add(this.i);
                        }
                        boolean p0 = NetworkUtils.isNetworkStrictlyAvailable(this.mContext);
                        if (p0 != 0) {
                            HomeRoom p0 = new HomeRoom();
                            p0.itemType = 3;
                            v0.add(p0);
                        } else {
                            HomeRoom p0 = new HomeRoom();
                            p0.itemType = 5;
                            v0.add(p0);
                            List p0 = this.m4();
                            v0.addAll(((Collection) p0));
                            if (this.i != 0) {
                                v0.add(this.i);
                            }
                        }
                        ((LiveStreamRecyclerAdapter) this.c).setNewData(v0);
                        int p0 = this.W3();
                        if (p0 == 1) {
                            this.a.setRefreshing(0);
                            ((LiveStreamRecyclerAdapter) this.c).disableLoadMoreIfNotFullPage(this.b);
                        } else {
                            ((LiveStreamRecyclerAdapter) this.c).loadMoreComplete();
                        }
                        if (this.g != 0) {
                            this.g.run();
                        }
                    }
                }
            }
        }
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
        this.j = v0;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean v2 = this.d4();
        if (v2 != 0) {
            return;
        }
        List v2 = ((LiveStreamRecyclerAdapter) this.c).getData();
        t.c(v2);
        boolean v3 = ((Collection) v2).isEmpty();
        if ((v3 ^ 1) != 0) {
            if (p2 >= 0) {
                int v3 = v2.size();
                if (p2 < v3) {
                } else {
                }
                if (0 != 0) {
                } else {
                }
                if (0 != 0) {
                    Object v2 = 0.get(p2);
                    if (((HomeRoom) v2) != 0) {
                        if (((HomeRoom) v2).itemType == 0) {
                        } else {
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            String v7 = this.l4();
                            int v8 = v7.length();
                            if (v8 > 0) {
                            } else {
                            }
                            if (0 != 0) {
                                b.c(v7);
                            }
                            t.e(this.mContext, "mContext");
                            long v10 = 0.getUid();
                            int v12 = 0.getType();
                            String v13 = 0.getAvatar();
                            int v14 = 0.getGameType();
                            p.n(this.mContext, v10, v11, v12, v13, v14, 0, 32, 0);
                        }
                    }
                }
                List v2 = ((LiveStreamRecyclerAdapter) this.c).getData();
                t.c(v2);
                boolean v7 = ((Collection) v2).isEmpty();
                if ((v7 ^ 1) != 0) {
                    if (p2 >= 0) {
                        int v7 = v2.size();
                        if (p2 < v7) {
                        } else {
                        }
                        if (0 != 0) {
                        }
                        if (v2 != 0) {
                            Object v1 = v2.get(p2);
                            if (((HomeRoom) v1) != 0) {
                                if (((HomeRoom) v1).itemType != 0) {
                                if (((HomeRoom) v1).itemType != 5) {
                                } else {
                                this.onReloadData();
                                String v2 = this.l4();
                                int v6 = v2.length();
                                if (v6 <= 0) { /* -> :cond_be */ }
                                if (0 == 0) { /* -> :cond_c4 */ }
                                b.c(v2);
                                t.e(this.mContext, "mContext");
                                long v6 = 5.getUid();
                                int v8 = 5.getType();
                                String v9 = 5.getAvatar();
                                int v10 = 5.getGameType();
                                p.n(this.mContext, v6, 0, v8, v9, v10, 0, 32, 0);
                                }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    protected void onLazyLoadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v2 = this.W3();
        ((HomePresenter) v0).getTagVideoRoomList(this.j, v2);
    }

    public void onLiveVideoRoomSucceed(java.util.List p0) {
        a.g(this, p0);
    }

    public final void p4(Runnable p0) {
        this.g = p0;
    }

    // === Inner / Anonymous Class: LivePagerSubRoomListFragment$a ===
    // Source file: SourceFile
    public final class LivePagerSubRoomListFragment$a {
        private LivePagerSubRoomListFragment$a() {
            super();
        }

        public LivePagerSubRoomListFragment$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.ui.home.fragment.live.LivePagerSubRoomListFragment a(int p0) {
            LivePagerSubRoomListFragment v0 = new LivePagerSubRoomListFragment();
            Bundle v1 = new Bundle();
            v1.putInt("TAG_ID", p0);
            v0.setArguments(v1);
            return v0;
        }

    }
}
