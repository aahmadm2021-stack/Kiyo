package com.kiyo.mobile.room.dialog;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpDialogFragment;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.ext.n;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.room.presenter.HomePartyUserListPresenter;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import e9.b;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.h;
import kotlin.reflect.j;
import m9.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/fragment/BaseMvpStatusDialogFragment<Lcom/tongdaxing/xchat_core/room/view/IHomePartyUserListView;Lcom/tongdaxing/xchat_core/room/presenter/HomePartyUserListPresenter;>;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemClickListener;Lcom/chad/library/adapter/base/BaseQuickAdapter$RequestLoadMoreListener;Lcom/tongdaxing/xchat_core/room/view/IHomePartyUserListView;Lcom/chad/library/adapter/base/BaseQuickAdapter$OnItemChildClickListener;
@b("Lcom/tongdaxing/xchat_core/room/presenter/HomePartyUserListPresenter;")
public final class VideoRoomOnlineDialog extends com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j, com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener, com.chad.library.adapter.base.BaseQuickAdapter$RequestLoadMoreListener, com.tongdaxing.xchat_core.room.view.IHomePartyUserListView, com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener {
    public static final com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog$a m;
    static final kotlin.reflect.j[] n;
    private androidx.recyclerview.widget.RecyclerView f;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout g;
    private final com.tongdaxing.erban.libcommon.ext.n h;
    private final kotlin.f i;
    private java.util.List j;
    private int k;
    private final kotlin.f l;

    static {
        MutablePropertyReference1Impl v1 = new MutablePropertyReference1Impl(VideoRoomOnlineDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/VideoRoomOnlineDialogDelegate;", 0);
        h v1 = w.e(v1);
        new j[][1][0] = v1;
        VideoRoomOnlineDialog.n = new j[][1];
        VideoRoomOnlineDialog$a v0 = new VideoRoomOnlineDialog$a(0);
        VideoRoomOnlineDialog.m = v0;
    }

    public VideoRoomOnlineDialog() {
        super();
        n v0 = new n();
        this.h = v0;
        VideoRoomOnlineDialog$handler$2 v0 = new VideoRoomOnlineDialog$handler$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.i = v0;
        VideoRoomOnlineDialog$onlineAdapter$2 v0 = new VideoRoomOnlineDialog$onlineAdapter$2(this);
        f v0 = g.a(LazyThreadSafetyMode.NONE, v0);
        this.l = v0;
    }

    public static void c4(com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog p0, android.view.View p1) {
        VideoRoomOnlineDialog.j4(p0, p1);
    }

    public static final androidx.recyclerview.widget.RecyclerView d4(com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog p0) {
        return p0.f;
    }

    private final com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog$b g4() {
        Object v0 = this.i.getValue();
        return ((VideoRoomOnlineDialog$b) v0);
    }

    private final com.kiyo.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter h4() {
        Object v0 = this.l.getValue();
        return ((VideoRoomOnlineUserAdapter) v0);
    }

    private final com.kiyo.mobile.room.dialog.r i4() {
        Object v0 = this.h.a(this, VideoRoomOnlineDialog.n[0]);
        return ((r) v0);
    }

    private static final void j4(com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog p0, android.view.View p1) {
        t.f(p0, "this$0");
        p0.dismiss();
    }

    public static final com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog k4() {
        VideoRoomOnlineDialog v0 = VideoRoomOnlineDialog.m.a();
        return v0;
    }

    private final void l4(com.kiyo.mobile.room.dialog.r p0) {
        this.h.b(this, VideoRoomOnlineDialog.n[0], p0);
    }

    protected void S3(android.view.View p0, android.os.Bundle p1) {
        t.f(p0, "view");
        View p1 = p0.findViewById(R.id.iv_close_dialog);
        q v0 = new q(this);
        ((AppCompatImageView) p1).setOnClickListener(v0);
        View p1 = p0.findViewById(R.id.swipe_refresh);
        ((SwipeRefreshLayout) p1).setOnRefreshListener(this);
        int[] v0 = new int[]{R.color.black};
        ((SwipeRefreshLayout) p1).setColorSchemeResources(v0);
        this.g = ((SwipeRefreshLayout) p1);
        View p0 = p0.findViewById(R.id.rv_list);
        RecyclerView$ItemAnimator p1 = ((RecyclerView) p0).getItemAnimator();
        if ((p1 instanceof DefaultItemAnimator) != 0) {
        } else {
        }
        if (0 == 0) {
        } else {
            0.setSupportsChangeAnimations(0);
        }
        LinearLayoutManager p1 = new LinearLayoutManager(this.d);
        ((RecyclerView) p0).setLayoutManager(p1);
        VideoRoomOnlineUserAdapter p1 = this.h4();
        ((RecyclerView) p0).setAdapter(p1);
        ((RecyclerView) p0).setHasFixedSize(1);
        this.f = ((RecyclerView) p0);
    }

    protected void V3() {
        if (this.g == 0) {
        } else {
            this.g.setRefreshing(1);
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((HomePartyUserListPresenter) v0).getVideoRoomOnlineMembers(0);
    }

    protected int W3() {
        return R.layout.layout_dialog_video_room_online;
    }

    protected int X3() {
        return 80;
    }

    protected boolean Z3() {
        return 1;
    }

    protected int a4() {
        return R.style.WindowBottomAnimationStyle;
    }

    protected void b4(android.view.Window p0) {
        if (p0 != 0) {
            WindowManager$LayoutParams v0 = p0.getAttributes();
            if (v0 == 0) {
            } else {
                v0.dimAmount = 0;
            }
            p0.setLayout(-1, -2);
        }
    }

    public final void e4(com.kiyo.mobile.room.dialog.r p0) {
        this.l4(p0);
    }

    public final void f4() {
        if (((Collection) this.j) != 0) {
            boolean v0 = ((Collection) this.j).isEmpty();
            if (v0 != 0) {
            } else {
            } else {
            }
            if (1 != 0) {
                if (this.k == 0) {
                    if (this.g == 0) {
                    } else {
                        this.g.setRefreshing(0);
                    }
                    VideoRoomOnlineUserAdapter v0 = this.h4();
                    v0.setNewData(this.j);
                    VideoRoomOnlineUserAdapter v0 = this.h4();
                    v0.disableLoadMoreIfNotFullPage(this.f);
                } else {
                    boolean v0 = NetworkUtils.isNetworkStrictlyAvailable(this.d);
                    if (v0 != 0) {
                        VideoRoomOnlineUserAdapter v0 = this.h4();
                        v0.loadMoreEnd(this.f);
                    } else {
                        VideoRoomOnlineUserAdapter v0 = this.h4();
                        v0.loadMoreFail();
                        if (this.k == 0) {
                            if (this.g == 0) {
                            } else {
                                this.g.setRefreshing(0);
                            }
                            VideoRoomOnlineUserAdapter v0 = this.h4();
                            v0.setNewData(this.j);
                            VideoRoomOnlineUserAdapter v0 = this.h4();
                            v0.disableLoadMoreIfNotFullPage(this.f);
                        } else {
                            VideoRoomOnlineUserAdapter v0 = this.h4();
                            t.c(this.j);
                            v0.addData(((Collection) this.j));
                            VideoRoomOnlineUserAdapter v0 = this.h4();
                            v0.loadMoreComplete();
                        }
                    }
                }
            }
        }
    }

    public void m2() {
        VideoRoomOnlineUserAdapter v0 = this.h4();
        v0.n();
        if (this.g == 0) {
        } else {
            this.g.setRefreshing(1);
        }
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((HomePartyUserListPresenter) v0).getVideoRoomOnlineMembers(0);
    }

    public void onDestroyView() {
        VideoRoomOnlineUserAdapter v0 = this.h4();
        v0.setOnItemChildClickListener(0);
        VideoRoomOnlineUserAdapter v0 = this.h4();
        v0.setOnItemClickListener(0);
        VideoRoomOnlineUserAdapter v0 = this.h4();
        List v0 = v0.getData();
        v0.clear();
        VideoRoomOnlineDialog$b v0 = this.g4();
        v0.removeCallbacksAndMessages(0);
        this.onDestroyView();
    }

    public void onGetVideoRoomMembersListResult(java.util.List p0, int p1) {
        this.j = p0;
        this.k = p1;
        if (this.f != 0) {
            boolean p0 = this.f.isComputingLayout();
        } else {
        }
        if (0 != 0) {
            VideoRoomOnlineDialog$b p0 = this.g4();
            p0.sendEmptyMessage(0);
        } else {
            this.f4();
        }
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        if (p1 != 0) {
            int p1 = p1.getId();
            if (p1 == R.id.tv_become_vip) {
            }
        }
        if (1 != 0) {
            VideoRoomOnlineUserAdapter p0 = this.h4();
            List p0 = p0.getData();
            boolean p0 = a.a(p0);
            if (p0 == 0) {
                if (p2 >= 0) {
                    VideoRoomOnlineUserAdapter p0 = this.h4();
                    List p0 = p0.getData();
                    int p0 = p0.size();
                    if (p2 >= p0) {
                    } else {
                        VideoRoomOnlineUserAdapter p0 = this.h4();
                        List p0 = p0.getData();
                        Object p0 = p0.get(p2);
                        if (((IMChatRoomMember) p0) != 0) {
                            t.e(this.d, "mContext");
                            CommonWebViewActivity.x.b(this.d, BaseUrl.VIP_PRIVILEGE);
                            this.dismiss();
                        }
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        VideoRoomOnlineUserAdapter p0 = this.h4();
        List p0 = p0.getData();
        boolean p0 = a.a(p0);
        if (p0 == 0) {
            if (p2 >= 0) {
                VideoRoomOnlineUserAdapter p0 = this.h4();
                List p0 = p0.getData();
                int p0 = p0.size();
                if (p2 >= p0) {
                } else {
                    VideoRoomOnlineUserAdapter p0 = this.h4();
                    List p0 = p0.getData();
                    Object p0 = p0.get(p2);
                    if (((IMChatRoomMember) p0) != 0) {
                        int p1 = ((IMChatRoomMember) p0).getItemType();
                        if (p1 != 0) {
                            int p1 = ((IMChatRoomMember) p0).getItemType();
                            if (p1 == 1) {
                            } else {
                            }
                        }
                        if (0 != 0) {
                        } else {
                        }
                        if (0 != 0) {
                            r p1 = this.i4();
                            if (p1 != 0) {
                                p1.E1(0);
                            }
                            this.dismiss();
                        }
                    }
                }
            }
        }
    }

    public void onLoadMoreRequested() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        VideoRoomOnlineUserAdapter v1 = this.h4();
        int v1 = v1.h();
        ((HomePartyUserListPresenter) v0).getVideoRoomOnlineMembers(v1);
    }

    // === Inner / Anonymous Class: VideoRoomOnlineDialog$a ===
    // Source file: SourceFile
    public final class VideoRoomOnlineDialog$a {
        private VideoRoomOnlineDialog$a() {
            super();
        }

        public VideoRoomOnlineDialog$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog a() {
            VideoRoomOnlineDialog v0 = new VideoRoomOnlineDialog();
            return v0;
        }

    }

    // === Inner / Anonymous Class: VideoRoomOnlineDialog$b ===
    // Source file: SourceFile
    final class VideoRoomOnlineDialog$b extends android.os.Handler {
        private final java.lang.ref.WeakReference a;

        public VideoRoomOnlineDialog$b(com.kiyo.mobile.room.dialog.VideoRoomOnlineDialog p0) {
            t.f(p0, "view");
            Looper v0 = Looper.getMainLooper();
            super(v0);
            WeakReference v0 = new WeakReference(p0);
            this.a = v0;
        }

        public void handleMessage(android.os.Message p0) {
            t.f(p0, "msg");
            this.handleMessage(p0);
            if (p0.what == 0) {
                Object p0 = this.a.get();
                if (((VideoRoomOnlineDialog) p0) == 0) {
                    return;
                }
                ((VideoRoomOnlineDialog) p0).f4();
            }
        }

    }
}
