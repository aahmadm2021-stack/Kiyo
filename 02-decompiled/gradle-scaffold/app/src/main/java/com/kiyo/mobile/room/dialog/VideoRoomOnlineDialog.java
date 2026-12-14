package com.kiyo.mobile.room.dialog;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment;
import com.kiyo.mobile.room.avroom.adapter.video.VideoRoomOnlineUserAdapter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.room.presenter.HomePartyUserListPresenter;
import com.tongdaxing.xchat_core.room.view.IHomePartyUserListView;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

@lf.b(HomePartyUserListPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Auth / Verified / Guest Gated
 * Detected Roles: Video Live Room (Camera / Stream)
 */
public final class VideoRoomOnlineDialog extends BaseMvpStatusDialogFragment<IHomePartyUserListView, HomePartyUserListPresenter> implements SwipeRefreshLayout.j, BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.RequestLoadMoreListener, IHomePartyUserListView, BaseQuickAdapter.OnItemChildClickListener {
    private RecyclerView g;
    private SwipeRefreshLayout h;
    private final com.tongdaxing.erban.libcommon.ext.v i = new com.tongdaxing.erban.libcommon.ext.v();
    private final kotlin.f j;
    private List k;
    private int l;
    private final kotlin.f m;
    static final /* synthetic */ kotlin.reflect.j[] o = {kotlin.jvm.internal.u.f(new MutablePropertyReference1Impl(VideoRoomOnlineDialog.class, "_delegate", "get_delegate()Lcom/kiyo/mobile/room/dialog/VideoRoomOnlineDialogDelegate;", 0))};
    public static final a n = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final VideoRoomOnlineDialog a() {
            return new VideoRoomOnlineDialog();
        }

        private a() {
        }
    }

    static final class b extends Handler {
        private final WeakReference a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(VideoRoomOnlineDialog videoRoomOnlineDialog) {
            super(Looper.getMainLooper());
            kotlin.jvm.internal.r.h(videoRoomOnlineDialog, "view");
            this.a = new WeakReference(videoRoomOnlineDialog);
        }

        public void handleMessage(Message message) {
            VideoRoomOnlineDialog videoRoomOnlineDialog;
            kotlin.jvm.internal.r.h(message, "msg");
            super.handleMessage(message);
            if (message.what != 0 || (videoRoomOnlineDialog = (VideoRoomOnlineDialog) this.a.get()) == null) {
                return;
            }
            videoRoomOnlineDialog.W5();
        }
    }

    public VideoRoomOnlineDialog() {
        vh.a aVar = new vh.a() { // from class: com.kiyo.mobile.room.dialog.m0
            public final Object invoke() {
                return VideoRoomOnlineDialog.a6(this.a);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = kotlin.g.a(lazyThreadSafetyMode, aVar);
        this.m = kotlin.g.a(lazyThreadSafetyMode, new vh.a() { // from class: com.kiyo.mobile.room.dialog.n0
            public final Object invoke() {
                return VideoRoomOnlineDialog.e6(this.a);
            }
        });
    }

    private final b X5() {
        return (b) this.j.getValue();
    }

    private final VideoRoomOnlineUserAdapter Y5() {
        return (VideoRoomOnlineUserAdapter) this.m.getValue();
    }

    private final q0 Z5() {
        return (q0) this.i.a(this, o[0]);
    }

    public static final b a6(VideoRoomOnlineDialog videoRoomOnlineDialog) {
        return new b(videoRoomOnlineDialog);
    }

    public static final void b6(VideoRoomOnlineDialog videoRoomOnlineDialog, View view) {
        videoRoomOnlineDialog.dismiss();
    }

    public static final void c6(VideoRoomOnlineDialog videoRoomOnlineDialog, View view) {
        videoRoomOnlineDialog.dismiss();
    }

    public static final VideoRoomOnlineDialog d6() {
        return n.a();
    }

    public static final VideoRoomOnlineUserAdapter e6(VideoRoomOnlineDialog videoRoomOnlineDialog) {
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapter = new VideoRoomOnlineUserAdapter();
        videoRoomOnlineUserAdapter.setOnLoadMoreListener(videoRoomOnlineDialog, videoRoomOnlineDialog.g);
        videoRoomOnlineUserAdapter.setOnItemChildClickListener(videoRoomOnlineDialog);
        videoRoomOnlineUserAdapter.setOnItemClickListener(videoRoomOnlineDialog);
        videoRoomOnlineUserAdapter.setEnableLoadMore(true);
        return videoRoomOnlineUserAdapter;
    }

    private final void f6(q0 q0Var) {
        this.i.b(this, o[0], q0Var);
    }

    public void A1() {
        Y5().l();
        SwipeRefreshLayout swipeRefreshLayout = this.h;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        getMvpPresenter().getVideoRoomOnlineMembers(0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void G5(View view, Bundle bundle) {
        kotlin.jvm.internal.r.h(view, "view");
        view.findViewById(R.id.blank_close).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.o0
            public final void onClick(View view2) {
                VideoRoomOnlineDialog.b6(this.a, view2);
            }
        });
        view.findViewById(R.id.iv_close_dialog).setOnClickListener(new View.OnClickListener() { // from class: com.kiyo.mobile.room.dialog.p0
            public final void onClick(View view2) {
                VideoRoomOnlineDialog.c6(this.a, view2);
            }
        });
        SwipeRefreshLayout swipeRefreshLayoutFindViewById = view.findViewById(R.id.swipe_refresh);
        swipeRefreshLayoutFindViewById.setOnRefreshListener(this);
        swipeRefreshLayoutFindViewById.setColorSchemeResources(new int[]{R.color.black});
        this.h = swipeRefreshLayoutFindViewById;
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_list);
        DefaultItemAnimator itemAnimator = recyclerViewFindViewById.getItemAnimator();
        DefaultItemAnimator defaultItemAnimator = itemAnimator instanceof DefaultItemAnimator ? itemAnimator : null;
        if (defaultItemAnimator != null) {
            defaultItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this.d));
        recyclerViewFindViewById.setAdapter(Y5());
        recyclerViewFindViewById.setHasFixedSize(true);
        this.g = recyclerViewFindViewById;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void K5() {
        SwipeRefreshLayout swipeRefreshLayout = this.h;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        getMvpPresenter().getVideoRoomOnlineMembers(0);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int L5() {
        return R.layout.layout_dialog_video_room_online;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int M5() {
        return 80;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected boolean O5() {
        return true;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected int P5() {
        return R.style.WindowBottomAnimationStyle;
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    protected void Q5(Window window) {
        WindowManager.LayoutParams attributes;
        super.Q5(window);
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
    }

    public final void V5(q0 q0Var) {
        f6(q0Var);
    }

    public final void W5() {
        List list = this.k;
        if (list == null || list.isEmpty()) {
            if (this.l != 0) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this.d)) {
                    Y5().loadMoreEnd(true);
                    return;
                } else {
                    Y5().loadMoreFail();
                    return;
                }
            }
            SwipeRefreshLayout swipeRefreshLayout = this.h;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setRefreshing(false);
            }
            Y5().setNewData(this.k);
            Y5().disableLoadMoreIfNotFullPage(this.g);
            return;
        }
        if (this.l == 0) {
            SwipeRefreshLayout swipeRefreshLayout2 = this.h;
            if (swipeRefreshLayout2 != null) {
                swipeRefreshLayout2.setRefreshing(false);
            }
            Y5().setNewData(this.k);
            Y5().disableLoadMoreIfNotFullPage(this.g);
            return;
        }
        VideoRoomOnlineUserAdapter videoRoomOnlineUserAdapterY5 = Y5();
        List list2 = this.k;
        kotlin.jvm.internal.r.e(list2);
        videoRoomOnlineUserAdapterY5.addData(list2);
        Y5().loadMoreComplete();
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpStatusDialogFragment
    public void onDestroyView() {
        Y5().setOnItemChildClickListener((BaseQuickAdapter.OnItemChildClickListener) null);
        Y5().setOnItemClickListener((BaseQuickAdapter.OnItemClickListener) null);
        Y5().getData().clear();
        X5().removeCallbacksAndMessages((Object) null);
        super.onDestroyView();
    }

    public void onGetVideoRoomMembersListResult(List list, int i) {
        this.k = list;
        this.l = i;
        RecyclerView recyclerView = this.g;
        if (recyclerView != null ? recyclerView.isComputingLayout() : false) {
            X5().sendEmptyMessage(0);
        } else {
            W5();
        }
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view == null || view.getId() != R.id.tv_become_vip || tf.a.a(Y5().getData()) || i < 0 || i >= Y5().getData().size() || ((IMChatRoomMember) Y5().getData().get(i)) == null) {
            return;
        }
        CommonWebViewActivity.a aVar = CommonWebViewActivity.C;
        Context context = this.d;
        kotlin.jvm.internal.r.g(context, "mContext");
        aVar.b(context, BaseUrl.getVipPrivilegeUrl());
        dismiss();
    }

    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        if (tf.a.a(Y5().getData()) || i < 0 || i >= Y5().getData().size() || (iMChatRoomMember = (IMChatRoomMember) Y5().getData().get(i)) == null) {
            return;
        }
        if (iMChatRoomMember.getItemType() != 0 && iMChatRoomMember.getItemType() != 1) {
            iMChatRoomMember = null;
        }
        if (iMChatRoomMember != null) {
            q0 q0VarZ5 = Z5();
            if (q0VarZ5 != null) {
                q0VarZ5.d4(iMChatRoomMember);
            }
            dismiss();
        }
    }

    public void onLoadMoreRequested() {
        getMvpPresenter().getVideoRoomOnlineMembers(Y5().h());
    }
}