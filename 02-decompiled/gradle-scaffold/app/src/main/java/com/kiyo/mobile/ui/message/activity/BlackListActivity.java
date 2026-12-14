package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.MainMessageView;
import com.kiyo.mobile.ui.message.adapter.FriendBlackAdapter;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.bean.msg.BlackListInfo;
import java.util.List;
import lf.b;
import vf.g;

@b(MainMessagePresenter.class)
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 */
public class BlackListActivity extends BaseMvpListActivity<FriendBlackAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {
    public /* synthetic */ void A2(BlackListInfo.ListBean listBean) {
        getDialogManager().D();
        getMvpPresenter().removeBlacklist(String.valueOf(listBean.getBlacklistUid()));
    }

    public static void B2(Context context) {
        context.startActivity(new Intent(context, BlackListActivity.class));
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        ((FriendBlackAdapter) this.a).setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().getBlacklist(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().getBlacklist(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void l1(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        return getString(R.string.setting_black_list);
    }

    @Override // com.kiyo.mobile.presenter.message.MainMessageView
    public void onGetBlacklistResult(List list) {
        s1(list, getString(R.string.black_list_not_set), R.mipmap.icon_black_list_empty);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m1()) {
            return;
        }
        final BlackListInfo.ListBean listBean = (BlackListInfo.ListBean) ((FriendBlackAdapter) this.a).getData().get(i);
        if (view.getId() != R.id.remove) {
            if (view.getId() == R.id.imageView) {
                h.c(this, listBean.getBlacklistUid());
            }
        } else {
            getDialogManager().z(getString(R.string.black_will) + listBean.getNick() + getString(R.string.black_list_remove_tip), true, new g.c() { // from class: zb.a
                public final void a() {
                    this.a.A2(listBean);
                }
            });
        }
    }

    @Override // com.kiyo.mobile.presenter.message.MainMessageView
    public void onRemoveBlacklist() {
        this.e.setRefreshing(true);
        A1();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public FriendBlackAdapter J1() {
        return new FriendBlackAdapter();
    }
}