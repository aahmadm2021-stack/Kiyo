package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.WatchLiveAdapter;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.r;

@lf.b(MinePresenter.class)
public final class WatchLiveListActivity extends BaseMvpListActivity<WatchLiveAdapter, rb.b, MinePresenter> implements rb.b {
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, WatchLiveListActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements nc.d {
        b() {
        }

        @Override // nc.d
        public String a(int i) {
            List data;
            WatchHistoryInfo watchHistoryInfo;
            WatchLiveAdapter watchLiveAdapter = WatchLiveListActivity.this.a;
            if (watchLiveAdapter != null && (data = watchLiveAdapter.getData()) != null) {
                if (data.isEmpty() || i < 0 || i >= data.size()) {
                    data = null;
                }
                if (data != null && (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) != null && watchHistoryInfo.getRecordTime() > 0) {
                    return TimeUtils.getDateTimeString(watchHistoryInfo.getRecordTime(), "yyyy-MM-dd");
                }
            }
            return null;
        }

        @Override // nc.d
        public View b(int i) {
            List data;
            WatchHistoryInfo watchHistoryInfo;
            WatchLiveAdapter watchLiveAdapter = WatchLiveListActivity.this.a;
            if (watchLiveAdapter == null || (data = watchLiveAdapter.getData()) == null) {
                return null;
            }
            if (data.isEmpty() || i < 0 || i >= data.size()) {
                data = null;
            }
            if (data == null || (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) == null) {
                return null;
            }
            if (watchHistoryInfo.getRecordTime() <= 0) {
                watchHistoryInfo = null;
            }
            if (watchHistoryInfo == null) {
                return null;
            }
            WatchLiveListActivity watchLiveListActivity = WatchLiveListActivity.this;
            View viewInflate = watchLiveListActivity.getLayoutInflater().inflate(R.layout.watch_history_item_group, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_time).setText(TimeUtils.getDateTimeString(((WatchHistoryInfo) watchLiveListActivity.a.getData().get(i)).getRecordTime(), "yyyy-MM-dd"));
            return viewInflate;
        }
    }

    private final void A2() {
        getDialogManager().D();
        getMvpPresenter().z();
    }

    public static final void B2(final WatchLiveListActivity watchLiveListActivity) {
        watchLiveListActivity.getDialogManager().x(watchLiveListActivity.getString(R.string.clear_watch_history_tips), watchLiveListActivity.getString(R.string.clear_watch_live_history), watchLiveListActivity.getString(R.string.cancel), true, new vf.g.c() { // from class: com.kiyo.mobile.ui.me.user.activity.m2
            public final void a() {
                WatchLiveListActivity.J2(this.a);
            }
        });
    }

    public static final void J2(WatchLiveListActivity watchLiveListActivity) {
        watchLiveListActivity.A2();
    }

    private final void L2(WatchHistoryInfo watchHistoryInfo, int i) {
        getDialogManager().D();
        getMvpPresenter().f0(watchHistoryInfo, i);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public WatchLiveAdapter J1() {
        return new WatchLiveAdapter();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        this.a.setOnItemClickListener(this);
        this.a.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().W(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().W(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void k1() {
        this.g.addItemDecoration(nc.e.a.b(new b()).h(com.juxiao.androidx.widget.f.a(this, 50.0f)).c(!com.juxiao.androidx.international.utils.a.a(this)).f(androidx.core.content.a.getColor(this, R.color.white)).a());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void l1(AppToolBar appToolBar) {
        r.h(appToolBar, "toolbar");
        appToolBar.setRightBtnTitle(getString(R.string.clear_watch_live_history));
        appToolBar.setRightBtnTitleColor(androidx.core.content.a.getColor(this, R.color.color_bt_text));
        appToolBar.setOnRightTitleClickListener(new AppToolBar.d() { // from class: com.kiyo.mobile.ui.me.user.activity.l2
            public final void a() {
                WatchLiveListActivity.B2(this.a);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.menu_history);
        r.g(string, "getString(...)");
        return string;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        WatchHistoryInfo watchHistoryInfo;
        if (m1()) {
            return;
        }
        List data = this.a.getData();
        if (i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) == null) {
            return;
        }
        L2(watchHistoryInfo, i);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        WatchHistoryInfo watchHistoryInfo;
        if (!m1()) {
            List data = this.a.getData();
            RoomInfo roomInfo = null;
            if (i < 0 || i >= data.size()) {
                data = null;
            }
            if (data != null && (watchHistoryInfo = (WatchHistoryInfo) data.get(i)) != null) {
                RoomInfo livingRoom = watchHistoryInfo.getLivingRoom();
                if (livingRoom != null) {
                    if (livingRoom.getUid() > 0 && AvRoomDataManager.get().roomTypeValid(livingRoom.getType())) {
                        roomInfo = livingRoom;
                    }
                    if (roomInfo != null) {
                        o.m(this, roomInfo.getUid(), roomInfo.getType(), null, 0, false, 56, null);
                        return;
                    }
                }
                com.kiyo.mobile.utils.h.c(this, watchHistoryInfo.getUid());
            }
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        getMvpPresenter().W(B1());
    }

    @Override // rb.b
    public void s0() {
        n2(1);
        this.f.setRightTitleBtnVisibility(8);
        r1(u.n(), getString(R.string.empty_watch_history_list_tip));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // rb.b
    public void t(List list) {
        r1(list, getString(R.string.empty_watch_history_list_tip));
        this.f.setRightTitleBtnVisibility((tf.a.b(list) || this.a.getData().size() > 0) ? 0 : 8);
    }

    @Override // rb.b
    public void v2(WatchHistoryInfo watchHistoryInfo, int i) {
        r.h(watchHistoryInfo, "historyInfo");
        this.a.h(watchHistoryInfo, i);
    }
}