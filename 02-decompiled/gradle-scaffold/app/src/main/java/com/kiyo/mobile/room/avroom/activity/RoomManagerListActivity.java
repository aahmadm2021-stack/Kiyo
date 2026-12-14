package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.activity.RoomManagerListActivity;
import com.kiyo.mobile.room.avroom.adapter.set.RoomManagerListAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.room.presenter.RoomManagerPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomManagerView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import vf.g;

@b(RoomManagerPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: RoomManagerListActivity, RoomManagerListAdapter, RoomManagerPresenter, roomManagerListActivity
 * Key Role Branches:
 *   - L99 [Moderator / Ban]: if (((RoomManagerListAdapter) this.a).getData().isEmpty()) {
 */
public final class RoomManagerListActivity extends BaseMvpListActivity<RoomManagerListAdapter, IRoomManagerView, RoomManagerPresenter> implements IRoomManagerView {
    public static final a h = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, RoomManagerListActivity.class));
        }

        private a() {
        }
    }

    public static final void A2(RoomManagerListActivity roomManagerListActivity, int i, IMChatRoomMember iMChatRoomMember) {
        RoomManagerPresenter mvpPresenter = roomManagerListActivity.getMvpPresenter();
        String account = iMChatRoomMember.getAccount();
        r.g(account, "getAccount(...)");
        mvpPresenter.markManagerList(i, account, false);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected RecyclerView.LayoutManager O1() {
        return new LinearLayoutManager(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((RoomManagerListAdapter) this.a).setOnItemClickListener(this);
        ((RoomManagerListAdapter) this.a).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().queryManagerList();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.team_admin);
        r.g(string, "getString(...)");
        return string;
    }

    public void markManagerListSuccess(int i, String str) {
        r.h(str, "uid");
        List data = ((RoomManagerListAdapter) this.a).getData();
        r.g(data, "getData(...)");
        Iterator it = data.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (r.c(((IMChatRoomMember) it.next()).getAccount(), str)) {
                break;
            } else {
                i2++;
            }
        }
        Number numberValueOf = Integer.valueOf(i2);
        if (numberValueOf.intValue() < 0) {
            numberValueOf = null;
        }
        if (numberValueOf != null) {
            ((RoomManagerListAdapter) this.a).h(numberValueOf.intValue());
            if (((RoomManagerListAdapter) this.a).getData().isEmpty()) { // [ROLE: Moderator / Ban]
                showNoData(getString(R.string.room_manager_not_set));
            }
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final IMChatRoomMember iMChatRoomMember;
        List data = ((RoomManagerListAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        getDialogManager().z(getString(R.string.black_will) + iMChatRoomMember.getNick() + getString(R.string.remove_manager_list), true, new g.c() { // from class: i7.s
            public final void a() {
                RoomManagerListActivity.A2(this.a, i, iMChatRoomMember);
            }
        });
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        IMChatRoomMember iMChatRoomMember;
        List data = ((RoomManagerListAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i < 0 || i >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i)) == null) {
            return;
        }
        String account = iMChatRoomMember.getAccount();
        r.g(account, "getAccount(...)");
        h.c(this, Long.parseLong(account));
    }

    public void queryManagerListSuccess(List list) {
        r1(list, getString(R.string.room_manager_not_set));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected boolean w1() {
        return false;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public RoomManagerListAdapter J1() {
        return new RoomManagerListAdapter();
    }
}