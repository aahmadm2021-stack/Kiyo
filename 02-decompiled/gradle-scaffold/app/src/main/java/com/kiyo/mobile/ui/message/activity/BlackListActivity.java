package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpActivity;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.a;
import com.kiyo.mobile.ui.message.adapter.FriendBlackAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.erban.libcommon.widget.dialog.i;
import e9.b;
import f9.a;
import java.util.List;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/message/adapter/FriendBlackAdapter;Lcom/kiyo/mobile/presenter/message/MainMessageView;Lcom/kiyo/mobile/presenter/message/MainMessagePresenter;>;Lcom/kiyo/mobile/presenter/message/MainMessageView;
@b("Lcom/kiyo/mobile/presenter/message/MainMessagePresenter;")
public class BlackListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.presenter.message.MainMessageView {
    public BlackListActivity() {
        super();
    }

    public static void d2(com.kiyo.mobile.ui.message.activity.BlackListActivity p0, com.tongdaxing.xchat_core.bean.msg.BlackListInfo$ListBean p1) {
        p0.h2(p1);
    }

    private void h2(com.tongdaxing.xchat_core.bean.msg.BlackListInfo$ListBean p0) {
        i v0 = this.getDialogManager();
        v0.y();
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int p0 = p0.getBlacklistUid();
        String p0 = String.valueOf(p0);
        ((MainMessagePresenter) v0).removeBlacklist(p0);
    }

    public static void k2(android.content.Context p0) {
        Intent v0 = new Intent(p0, BlackListActivity.class);
        p0.startActivity(v0);
    }

    protected com.chad.library.adapter.base.BaseQuickAdapter E1() {
        FriendBlackAdapter v0 = this.f2();
        return v0;
    }

    protected void H1() {
        ((FriendBlackAdapter) this.a).setOnItemChildClickListener(this);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MainMessagePresenter) v0).getBlacklist(v1);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MainMessagePresenter) v0).getBlacklist(v1);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.setting_black_list);
        return v0;
    }

    protected com.kiyo.mobile.ui.message.adapter.FriendBlackAdapter f2() {
        FriendBlackAdapter v0 = new FriendBlackAdapter();
        return v0;
    }

    protected void o1(com.juxiao.androidx.widget.AppToolBar p0) {
        TextView p0 = p0.getTvTitle();
        TextPaint p0 = p0.getPaint();
        p0.setFakeBoldText(1);
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetBlacklistResult(java.util.List p0) {
        String v0 = this.getString(R.string.black_list_not_set);
        this.s1(p0, v0, R.mipmap.icon_black_list_empty);
    }

    public void onGetFansListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void onGetFriendsListResult(java.util.List p0) {
        a.d(this, p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((FriendBlackAdapter) this.a).getData();
        Object p0 = p0.get(p2);
        i p1 = this.getDialogManager();
        StringBuilder p2 = new StringBuilder();
        String v0 = this.getString(R.string.black_will);
        p2.append(v0);
        String v0 = ((BlackListInfo$ListBean) p0).getNick();
        p2.append(v0);
        String v0 = this.getString(R.string.black_list_remove_tip);
        p2.append(v0);
        String p2 = p2.toString();
        a v0 = new a(this, ((BlackListInfo$ListBean) p0));
        p1.x(p2, 1, v0);
    }

    public void onRemoveBlacklist() {
        this.e.setRefreshing(1);
        this.m2();
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

}