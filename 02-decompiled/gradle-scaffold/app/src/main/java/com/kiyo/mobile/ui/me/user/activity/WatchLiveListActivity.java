package com.kiyo.mobile.ui.me.user.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.a;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.international.utils.f;
import com.juxiao.androidx.widget.AppToolBar;
import com.juxiao.library_utils.DisplayUtils;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.me.presenter.MinePresenter;
import com.kiyo.mobile.ui.me.user.adapter.WatchLiveAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_framework.util.util.TimeUtils;
import e9.b;
import f9.a;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.internal.t;
import kotlin.v;
import m9.a;
import q7.b;
import z7.e;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/me/user/adapter/WatchLiveAdapter;Lq7/c;Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;>;Lq7/c;
@b("Lcom/kiyo/mobile/ui/me/presenter/MinePresenter;")
public final class WatchLiveListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements q7.c {
    public static final com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity$a h;

    static {
        WatchLiveListActivity$a v0 = new WatchLiveListActivity$a(0);
        WatchLiveListActivity.h = v0;
    }

    public WatchLiveListActivity() {
        super();
    }

    public static void d2(com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity p0) {
        WatchLiveListActivity.l2(p0);
    }

    public static void f2(com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity p0) {
        WatchLiveListActivity.k2(p0);
    }

    private final void h2() {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).w();
    }

    private static final void k2(com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity p0) {
        t.f(p0, "this$0");
        i v1 = p0.getDialogManager();
        String v2 = p0.getString(R.string.clear_watch_history_tips);
        String v3 = p0.getString(R.string.clear_watch_live_history);
        String v4 = p0.getString(R.string.cancel);
        g1 v6 = new g1(p0);
        v1.v(v2, v3, v4, 1, v6);
    }

    private static final void l2(com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity p0) {
        t.f(p0, "this$0");
        p0.h2();
    }

    private final void n2(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((MinePresenter) v0).V(p0, p1);
    }

    public void A1(com.tongdaxing.xchat_core.bean.couple.CoupleInfo p0, int p1) {
        b.i(this, p0, p1);
    }

    public void A2(com.tongdaxing.xchat_core.bean.user.LaborInfo p0) {
        b.q(this, p0);
    }

    public void B3(java.util.List p0) {
        b.n(this, p0);
    }

    public void C(java.util.List p0) {
        b.C(this, p0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        WatchLiveAdapter v0 = this.v2();
        return v0;
    }

    public void E3(com.tongdaxing.xchat_core.bean.user.WatchHistoryInfo p0, int p1) {
        t.f(p0, "historyInfo");
        ((WatchLiveAdapter) this.a).h(p0, p1);
    }

    public void F2() {
        b.F(this);
    }

    public void G(String p0) {
        b.E(this, p0);
    }

    public void G1(java.util.List p0) {
        b.G(this, p0);
    }

    protected void H1() {
        ((WatchLiveAdapter) this.a).setOnItemClickListener(this);
        ((WatchLiveAdapter) this.a).setOnItemChildClickListener(this);
    }

    public void N0(java.util.List p0) {
        b.k(this, p0);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MinePresenter) v0).N(v1);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MinePresenter) v0).N(v1);
    }

    public void O2(int p0) {
        b.a(this, p0);
    }

    public void P2(java.util.List p0) {
        b.m(this, p0);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.menu_history);
        t.e(v0, "getString(...)");
        return v0;
    }

    public void R(boolean p0) {
        b.z(this, p0);
    }

    public void R0(com.tongdaxing.xchat_core.bean.home.CountryInfo p0) {
        b.l(this, p0);
    }

    public void T1() {
        b.x(this);
    }

    public void T2(String p0) {
        b.b(this, p0);
    }

    public void U0() {
        b.c(this);
    }

    public void V0(long p0) {
        b.H(this, p0, p1);
    }

    public void X1(String p0) {
        b.d(this, p0);
    }

    public void c2(java.util.List p0) {
        b.w(this, p0);
    }

    public void g3(String p0) {
        b.f(this, p0);
    }

    public void h() {
        b.e(this);
    }

    public void j1(com.tongdaxing.xchat_core.bean.user.UserInfo p0, boolean p1) {
        b.I(this, p0, p1);
    }

    public void l(java.util.List p0) {
        b.t(this, p0);
    }

    protected void n1() {
        WatchLiveListActivity$b v1 = new WatchLiveListActivity$b(this);
        e$a v1 = e$a.b(v1);
        int v2 = DisplayUtils.dip2px(this, 1112014848);
        e$a v1 = v1.e(v2);
        boolean v2 = f.a(this);
        e$a v1 = v1.c((v2 ^ 1));
        e v1 = v1.a();
        this.g.addItemDecoration(v1);
    }

    protected void o1(com.juxiao.androidx.widget.AppToolBar p0) {
        t.f(p0, "toolbar");
        String v0 = this.getString(R.string.clear_watch_live_history);
        p0.setRightBtnTitle(v0);
        int v0 = a.getColor(this, R.color.color_bt_text);
        p0.setRightBtnTitleColor(v0);
        f1 v0 = new f1(this);
        p0.setOnRightTitleClickListener(v0);
    }

    public void onFilterSmsSuccess(com.tongdaxing.xchat_core.auth.SmsFilterInfo p0) {
        b.j(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((WatchLiveAdapter) this.a).getData();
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
                if (((WatchHistoryInfo) p0) != 0) {
                    this.n2(((WatchHistoryInfo) p0), p2);
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((WatchLiveAdapter) this.a).getData();
        if (p2 >= 0) {
            int v1 = p0.size();
            if (p2 < v1) {
            } else {
            }
            if (0 != 0) {
            } else {
            }
            if (0 != 0) {
                Object p0 = 0.get(p2);
                if (((WatchHistoryInfo) p0) != 0) {
                    HomeRoom p2 = ((WatchHistoryInfo) p0).getLivingRoom();
                    if (p2 != 0) {
                        t.c(p2);
                        long v3 = p2.getUid();
                        if (Double.compare(v3, 0) > 0) {
                            AvRoomDataManager v1 = AvRoomDataManager.get();
                            int v3 = p2.getType();
                            boolean v1 = v1.roomTypeValid(v3);
                            if (v1 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                long v4 = 0.getUid();
                                int v6 = 0.getType();
                                String v7 = ((WatchHistoryInfo) p0).getAvatar();
                                p.n(this, v4, 0, v6, v7, 0, 0, 48, 0);
                            }
                            if (v.a == 0) {
                                long v0 = ((WatchHistoryInfo) p0).getUid();
                                UserInfoActivity.l.a(this, v0, v1);
                            }
                        }
                    }
                }
            }
        }
    }

    public void onReloadData() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MinePresenter) v0).N(v1);
    }

    public void q0(com.tongdaxing.xchat_core.bean.user.LaborUnionInfo p0) {
        b.r(this, p0);
    }

    public void q2(java.util.List p0) {
        b.o(this, p0);
    }

    public void r3(com.tongdaxing.xchat_core.bean.user.MedalDetailInfo p0) {
        b.s(this, p0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    public void t(java.util.List p0) {
        String v0 = this.getString(R.string.empty_watch_history_list_tip);
        this.r1(p0, v0);
        boolean p0 = a.b(p0);
        if (p0 == 0) {
            List p0 = ((WatchLiveAdapter) this.a).getData();
            int p0 = p0.size();
            if (p0 > 0) {
            } else {
            } else {
            }
            this.f.setRightTitleBtnVisibility(0);
        }
    }

    public void t0(java.util.List p0) {
        b.v(this, p0);
    }

    public void v1(java.util.List p0) {
        b.p(this, p0);
    }

    protected com.kiyo.mobile.ui.me.user.adapter.WatchLiveAdapter v2() {
        WatchLiveAdapter v0 = new WatchLiveAdapter();
        return v0;
    }

    public void w0() {
        this.U1(1);
        this.f.setRightTitleBtnVisibility(8);
        List v0 = s.j();
        String v1 = this.getString(R.string.empty_watch_history_list_tip);
        this.r1(v0, v1);
    }

    public void x1() {
        b.A(this);
    }

    public void x3(boolean p0, boolean p1, boolean p2) {
        b.g(this, p0, p1, p2);
    }

    public void y(java.util.List p0) {
        b.D(this, p0);
    }

    public void y2(String p0) {
        b.y(this, p0);
    }

    // === Inner / Anonymous Class: WatchLiveListActivity$a ===
    // Source file: SourceFile
    public final class WatchLiveListActivity$a {
        private WatchLiveListActivity$a() {
            super();
        }

        public WatchLiveListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, WatchLiveListActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: WatchLiveListActivity$b ===
    // Source file: SourceFile
    public final class WatchLiveListActivity$b implements z7.d {
        final com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity a;

        WatchLiveListActivity$b(com.kiyo.mobile.ui.me.user.activity.WatchLiveListActivity p0) {
            this.a = p0;
            super();
        }

        public String a(int p0) {
            if (((WatchLiveAdapter) this.a.a) != 0) {
                List v0 = ((WatchLiveAdapter) this.a.a).getData();
                if (v0 != 0) {
                    boolean v2 = ((Collection) v0).isEmpty();
                    if ((v2 ^ 1) != 0) {
                        if (p0 >= 0) {
                            int v2 = v0.size();
                            if (p0 < v2) {
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                Object p0 = 0.get(p0);
                                if (((WatchHistoryInfo) p0) != 0) {
                                    long v2 = ((WatchHistoryInfo) p0).getRecordTime();
                                    if (Double.compare(v2, 0) > 0) {
                                    long v0 = ((WatchHistoryInfo) p0).getRecordTime();
                                    String p0 = TimeUtils.getDateTimeString(v0, 0, "yyyy-MM-dd");
                                    }
                                }
                            }
                            return p0;
                        }
                    }
                }
            }
        }

        public android.view.View b(int p0) {
            if (((WatchLiveAdapter) this.a.a) != 0) {
                List v0 = ((WatchLiveAdapter) this.a.a).getData();
                if (v0 != 0) {
                    boolean v2 = ((Collection) v0).isEmpty();
                    if ((v2 ^ 1) != 0) {
                        if (p0 >= 0) {
                            int v2 = v0.size();
                            if (p0 < v2) {
                            } else {
                            }
                            if (0 != 0) {
                            } else {
                            }
                            if (0 != 0) {
                                Object v0 = 0.get(p0);
                                if (((WatchHistoryInfo) v0) != 0) {
                                    long v5 = ((WatchHistoryInfo) v0).getRecordTime();
                                    if (Double.compare(v5, 0) > 0) {
                                    } else {
                                    }
                                    if (0 != 0) {
                                    } else {
                                    }
                                    if (0 != 0) {
                                    LayoutInflater v2 = this.a.getLayoutInflater();
                                    View v1 = v2.inflate(R.layout.watch_history_item_group, 0, 0);
                                    View v2 = v1.findViewById(R.id.tv_time);
                                    List v0 = ((WatchLiveAdapter) this.a.a).getData();
                                    Object p0 = v0.get(p0);
                                    long v3 = ((WatchHistoryInfo) p0).getRecordTime();
                                    String p0 = TimeUtils.getDateTimeString(v3, 0, "yyyy-MM-dd");
                                    ((TextView) v2).setText(p0);
                                    }
                                }
                            }
                            return v1;
                        }
                    }
                }
            }
        }

    }
}
