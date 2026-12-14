package com.kiyo.mobile.room.avroom.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.room.avroom.activity.AudioRoomBlackListActivity;
import com.kiyo.mobile.room.avroom.adapter.audio.AudioRoomBlackAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.IMChatRoomMember;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.presenter.RoomBlackPresenter;
import com.tongdaxing.xchat_core.room.view.IRoomBlackView;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import lf.b;
import vf.g;

@b(RoomBlackPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Host / Room Owner vs Audience, Room Moderator / Banned / Blacklisted
 * Domain Role Signals: isRoomOwner, RoomBlackPresenter
 * Key Role Branches:
 *   - L54 [Host / Master / Slave]: if (AvRoomDataManager.get().isRoomOwner()) {
 */
public final class AudioRoomBlackListActivity extends BaseMvpListActivity<AudioRoomBlackAdapter, IRoomBlackView, RoomBlackPresenter> implements IRoomBlackView {
    public static final a i = new a(null);
    private int h;

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, AudioRoomBlackListActivity.class));
        }

        private a() {
        }
    }

    private final void A2(final IMChatRoomMember iMChatRoomMember) {
        getDialogManager().z(getString(R.string.black_will) + iMChatRoomMember.getNick() + getString(R.string.black_list_remove_tip), true, new g.c() { // from class: i7.a
            public final void a() {
                AudioRoomBlackListActivity.B2(this.a, iMChatRoomMember);
            }
        });
    }

    public static final void B2(AudioRoomBlackListActivity audioRoomBlackListActivity, IMChatRoomMember iMChatRoomMember) {
        RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
        if (currentRoomInfo != null) {
            if (AvRoomDataManager.get().isRoomOwner()) { // [ROLE: Host / Master / Slave]
                audioRoomBlackListActivity.getMvpPresenter().operateRoomBlackList(String.valueOf(currentRoomInfo.getRoomId()), iMChatRoomMember.getAccount(), false, true);
            } else if (AvRoomDataManager.get().isRoomAdmin()) {
                audioRoomBlackListActivity.getMvpPresenter().operateRoomBlackList(String.valueOf(currentRoomInfo.getRoomId()), iMChatRoomMember.getAccount(), false, false);
            }
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((AudioRoomBlackAdapter) this.a).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().queryNormalListFromIm(this.h);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void k2(boolean z) {
        BaseQuickAdapter baseQuickAdapter;
        int size = 0;
        if (!z && (baseQuickAdapter = this.a) != null && !tf.a.a(((AudioRoomBlackAdapter) baseQuickAdapter).getData())) {
            size = ((AudioRoomBlackAdapter) this.a).getData().size() + 1;
        }
        this.h = size;
        getMvpPresenter().queryNormalListFromIm(this.h);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        String string = getString(R.string.black_list);
        r.g(string, "getString(...)");
        return string;
    }

    public void makeBlackListSuccess(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return;
        }
        List data = ((AudioRoomBlackAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty()) {
            data = null;
        }
        if (data != null) {
            hideStatus();
            ListIterator listIterator = data.listIterator();
            while (listIterator.hasNext()) {
                if (r.c(((IMChatRoomMember) listIterator.next()).getAccount(), str)) {
                    listIterator.remove();
                }
            }
            ((AudioRoomBlackAdapter) this.a).notifyDataSetChanged();
            if (data.isEmpty()) {
                showNoData(getString(R.string.black_list_not_set));
            }
        } else {
            showNoData(getString(R.string.black_list_not_set));
        }
        toast(getString(R.string.black_operate_success));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        IMChatRoomMember iMChatRoomMember;
        List data = ((AudioRoomBlackAdapter) this.a).getData();
        r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size()) {
            data = null;
        }
        if (data == null || (iMChatRoomMember = (IMChatRoomMember) data.get(i2)) == null) {
            return;
        }
        if (view != null && view.getId() == R.id.remove) {
            A2(iMChatRoomMember);
        } else {
            if (view == null || view.getId() != R.id.imageView) {
                return;
            }
            String account = iMChatRoomMember.getAccount();
            r.g(account, "getAccount(...)");
            h.c(this, Long.parseLong(account));
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onReloadData() {
        getMvpPresenter().queryNormalListFromIm(this.h);
    }

    public void queryNormalListResult(List list) {
        s1(list, getString(R.string.black_list_not_set), R.mipmap.icon_black_list_empty);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public AudioRoomBlackAdapter J1() {
        return new AudioRoomBlackAdapter();
    }
}