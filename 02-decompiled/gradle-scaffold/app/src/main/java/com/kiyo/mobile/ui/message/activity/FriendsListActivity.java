package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.R;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.a;
import com.kiyo.mobile.room.avroom.other.p;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.kiyo.mobile.ui.message.adapter.FriendsListAdapter;
import com.tongdaxing.erban.libcommon.base.AbstractMvpActivity;
import com.tongdaxing.erban.libcommon.base.AbstractMvpPresenter;
import com.tongdaxing.xchat_core.bean.room.RoomInfo;
import com.tongdaxing.xchat_core.bean.user.FriendInfo;
import e9.b;
import f9.a;
import java.util.List;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/base/activity/BaseMvpListActivity<Lcom/kiyo/mobile/ui/message/adapter/FriendsListAdapter;Lcom/kiyo/mobile/presenter/message/MainMessageView;Lcom/kiyo/mobile/presenter/message/MainMessagePresenter;>;Lcom/kiyo/mobile/presenter/message/MainMessageView;
@b("Lcom/kiyo/mobile/presenter/message/MainMessagePresenter;")
public class FriendsListActivity extends com.kiyo.mobile.base.activity.BaseMvpListActivity implements com.kiyo.mobile.presenter.message.MainMessageView {
    public FriendsListActivity() {
        super();
    }

    public static void f2(android.content.Context p0) {
        Intent v0 = new Intent(p0, FriendsListActivity.class);
        p0.startActivity(v0);
    }

    protected com.chad.library.adapter.base.BaseQuickAdapter E1() {
        FriendsListAdapter v0 = this.d2();
        return v0;
    }

    protected void H1() {
        ((FriendsListAdapter) this.a).setOnItemClickListener(this);
        ((FriendsListAdapter) this.a).setOnItemChildClickListener(this);
    }

    protected void N1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MainMessagePresenter) v0).getFriendsList(v1);
    }

    protected void O1() {
        AbstractMvpPresenter v0 = this.getMvpPresenter();
        int v1 = this.w1();
        ((MainMessagePresenter) v0).getFriendsList(v1);
    }

    protected String Q1() {
        String v0 = this.getString(R.string.my_friend);
        return v0;
    }

    protected com.kiyo.mobile.ui.message.adapter.FriendsListAdapter d2() {
        FriendsListAdapter v0 = new FriendsListAdapter();
        return v0;
    }

    protected void o1(com.juxiao.androidx.widget.AppToolBar p0) {
        TextView p0 = p0.getTvTitle();
        TextPaint p0 = p0.getPaint();
        p0.setFakeBoldText(1);
    }

    protected void onCreate(android.os.Bundle p0) {
        this.V1(0);
        this.onCreate(p0);
    }

    public void onGetAttentionListResult(java.util.List p0) {
        a.a(this, p0);
    }

    public void onGetBlacklistResult(java.util.List p0) {
        a.b(this, p0);
    }

    public void onGetFansListResult(java.util.List p0) {
        a.c(this, p0);
    }

    public void onGetFriendsListResult(java.util.List p0) {
        this.q1(p0);
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((FriendsListAdapter) this.a).getData();
        Object p0 = p0.get(p2);
        long p1 = ((FriendInfo) p0).getUid();
        if (Double.compare(90000000, p1) != 0) {
            RoomInfo p1 = ((FriendInfo) p0).getUserInRoom();
            if (p1 == 0) {
            } else {
                RoomInfo p0 = ((FriendInfo) p0).getUserInRoom();
                long p1 = p0.getUid();
                int v0 = p0.getType();
                String p0 = p0.getAvatar();
                p.k(this, p1, p2, v0, p0);
            }
        }
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p0, android.view.View p1, int p2) {
        boolean p0 = this.p1();
        if (p0 != 0) {
            return;
        }
        List p0 = ((FriendsListAdapter) this.a).getData();
        Object p0 = p0.get(p2);
        long p0 = ((FriendInfo) p0).getUid();
        UserInfoActivity.H3(this, p0, p1);
    }

    public void onRemoveBlacklist() {
        a.e(this);
    }

    public void showLoading(android.view.View p0) {
        a.c(this, p0);
    }

}