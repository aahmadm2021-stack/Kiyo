package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.adapter.set.RoomManagerListAdapter;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomManagerPresenter;
import e9.b;
import f9.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/room/avroom/adapter/set/RoomManagerListAdapter;Lcom/tongdaxing/xchat_core/room/view/IRoomManagerView;Lcom/tongdaxing/xchat_core/room/presenter/RoomManagerPresenter;>;Lcom/tongdaxing/xchat_core/room/view/IRoomManagerView;
@b("Lcom/tongdaxing/xchat_core/room/presenter/RoomManagerPresenter;")
public final class RoomManagerListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.tongdaxing.xchat_core.room.view.IRoomManagerView {
    public static final com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity$a h;

    static {
        RoomManagerListActivity$a v0 = new RoomManagerListActivity$a(0);
        RoomManagerListActivity.h = v0;
    }

    public RoomManagerListActivity() {
        super();
    }

    public static void d2(com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity p0, int p1, com.tongdaxing.xchat_core.bean.IMChatRoomMember p2) {
        RoomManagerListActivity.h2(p0, p1, p2);
    }

    private static final void h2(com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity p0, int p1, com.tongdaxing.xchat_core.bean.IMChatRoomMember p2) {
        t.f(p0, "this$0");
        t.f(p2, "$it");
        AbstractMvpPresenter p0 = p0.getMvpPresenter();
        String p2 = p2.getAccount();
        t.e(p2, "getAccount(...)");
        ((RoomManagerPresenter) p0).markManagerList(p1, p2, 0);
    }

    public com.chad.library.adapter.base.BaseQuickAdapter E1() {
        RoomManagerListAdapter v0 = this.f2();
        return v0;
    }

    protected androidx.recyclerview.widget.RecyclerView$LayoutManager F1() {
        LinearLayoutManager v0 = new LinearLayoutManager(this);
        return v0;
    }

    protected void H1() {
        ((RoomManagerListAdapter) this.a).setOnItemClickListener(this);
        ((RoomManagerListAdapter) this.a).setOnItemChildClickListener(this);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomManagerPresenter) v0).queryManagerList();
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        ((RoomManagerPresenter) v0).queryManagerList();
    }

    protected String Q1() {
        String v0 = this.getString(R.string.team_admin);
        t.e(v0, "getString(...)");
        return v0;
    }

    protected com.kiyo.mobile.room.avroom.adapter.set.RoomManagerListAdapter f2() {
        RoomManagerListAdapter v0 = new RoomManagerListAdapter();
        return v0;
    }

    public void markManagerListSuccess(int p0, String p1) {
        t.f(p1, "uid");
        List p0 = ((RoomManagerListAdapter) this.a).getData();
        t.e(p0, "getData(...)");
        Iterator p0 = p0.iterator();
        boolean v2 = p0.hasNext();
        if (v2 != 0) {
            Object v2 = p0.next();
            String v2 = ((IMChatRoomMember) v2).getAccount();
            boolean v2 = t.a(v2, p1);
            if (v2 != 0) {
            } else {
                // loop back -> :goto_18
            }
            Integer p0 = Integer.valueOf(-1);
            int p1 = p0.intValue();
            if (p1 >= 0) {
            }
            if (1 != 0) {
            } else {
            }
            if (0 != 0) {
                int p0 = 0.intValue();
                ((RoomManagerListAdapter) this.a).h(p0);
                List p0 = ((RoomManagerListAdapter) this.a).getData();
                boolean p0 = p0.isEmpty();
                if (p0 != 0) {
                    String p0 = this.getString(R.string.room_manager_not_set);
                    this.showNoData(p0);
                }
            }
        }
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((RoomManagerListAdapter) this.a).getData();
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
                    if (((IMChatRoomMember) p0) != 0) {
                        i p1 = this.getDialogManager();
                        String v1 = this.getString(R.string.black_will);
                        String v2 = ((IMChatRoomMember) p0).getNick();
                        String v3 = this.getString(R.string.remove_manager_list);
                        StringBuilder v4 = new StringBuilder();
                        v4.append(v1);
                        v4.append(v2);
                        v4.append(v3);
                        String v1 = v4.toString();
                        q v2 = new q(this, p2, ((IMChatRoomMember) p0));
                        p1.x(v1, 1, v2);
                    }
                }
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        List p0 = ((RoomManagerListAdapter) this.a).getData();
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
                    if (((IMChatRoomMember) p0) != 0) {
                        String p0 = ((IMChatRoomMember) p0).getAccount();
                        t.e(p0, "getAccount(...)");
                        long v0 = Long.parseLong(p0);
                        UserInfoActivity.l.a(this, v0, v1);
                    }
                }
            }
        }
    }

    public void queryManagerListSuccess(java.util.List p0) {
        String v0 = this.getString(R.string.room_manager_not_set);
        this.r1(p0, v0);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

    protected boolean t1() {
        return 0;
    }

    // === Inner / Anonymous Class: RoomManagerListActivity$a ===
    // Source file: SourceFile
    public final class RoomManagerListActivity$a {
        private RoomManagerListActivity$a() {
            super();
        }

        public RoomManagerListActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, RoomManagerListActivity.class);
            p0.startActivity(v0);
        }

    }
}
