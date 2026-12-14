package com.kiyo.mobile.room.avroom.fragment.pk;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kiyo.mobile.base.fragment.BaseMvpListFragment;
import com.kiyo.mobile.room.avroom.adapter.pk.PkItemInfoAdapter;
import com.kiyo.mobile.room.avroom.fragment.pk.PkPreparedStartFriendItemFragment;
import com.kiyo.mobile.room.presenter.video.PkViewPresenter;
import com.netease.nim.uikit.R;
import com.tongdaxing.erban.libcommon.ext.v;
import com.tongdaxing.xchat_core.bean.home.HomeRoom;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;
import kotlin.reflect.j;
import lf.b;
import vf.g;

@b(PkViewPresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PkPreparedStartFriendItemFragment, pkPreparedStartFriendItemFragment
 */
public final class PkPreparedStartFriendItemFragment extends BaseMvpListFragment<PkItemInfoAdapter, com.kiyo.mobile.room.presenter.video.b, PkViewPresenter> implements com.kiyo.mobile.room.presenter.video.b, BaseQuickAdapter.OnItemChildClickListener {
    private boolean g;
    private final v h = new v();
    static final /* synthetic */ j[] j = {u.f(new MutablePropertyReference1Impl(PkPreparedStartFriendItemFragment.class, "_innerDelegate", "get_innerDelegate()Lcom/kiyo/mobile/room/avroom/widget/pk/OnPreparedPkStartDelegate;", 0))};
    public static final a i = new a(null);

    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final PkPreparedStartFriendItemFragment a(boolean z) {
            PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment = new PkPreparedStartFriendItemFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("FRIEND_TYPE", z);
            pkPreparedStartFriendItemFragment.setArguments(bundle);
            return pkPreparedStartFriendItemFragment;
        }

        private a() {
        }
    }

    public static final void d6(PkPreparedStartFriendItemFragment pkPreparedStartFriendItemFragment, HomeRoom homeRoom) {
        c9.a aVarB6 = pkPreparedStartFriendItemFragment.b6();
        if (aVarB6 != null) {
            aVarB6.y4(homeRoom);
        }
    }

    @Override // com.kiyo.mobile.room.presenter.video.b
    public void L(List list) {
        F5(list);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void O5() {
        this.c.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    protected void U5() {
        getMvpPresenter().d(K5(), this.g);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public void V5() {
        getMvpPresenter().d(K5(), this.g);
    }

    public final c9.a b6() {
        return (c9.a) this.h.a(this, j[0]);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpListFragment
    public PkItemInfoAdapter N5() {
        return new PkItemInfoAdapter(0, 1, null);
    }

    public final void e6(c9.a aVar) {
        this.h.b(this, j[0], aVar);
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onInitArguments(Bundle bundle) {
        this.g = bundle != null ? bundle.getBoolean("FRIEND_TYPE", false) : false;
    }

    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        final HomeRoom homeRoom;
        if (S5()) {
            return;
        }
        List data = this.c.getData();
        r.e(data);
        if (data.isEmpty() || i2 < 0 || i2 >= data.size() || view == null || view.getId() != R.id.tv_invite_pk) {
            data = null;
        }
        if (data == null || (homeRoom = (HomeRoom) data.get(i2)) == null) {
            return;
        }
        getDialogManager().z(getString(R.string.pk_prepared_start_invite_tips, new Object[]{homeRoom.getNick()}), false, new g.c() { // from class: g8.a
            public final void a() {
                PkPreparedStartFriendItemFragment.d6(this.a, homeRoom);
            }
        });
    }

    @Override // com.kiyo.mobile.base.fragment.BaseMvpFragment
    protected void onLazyLoadData() {
        getMvpPresenter().d(K5(), this.g);
    }
}