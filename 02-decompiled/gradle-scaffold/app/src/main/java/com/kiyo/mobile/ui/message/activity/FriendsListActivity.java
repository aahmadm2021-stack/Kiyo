package com.kiyo.mobile.ui.message.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.base.activity.BaseMvpListActivity;
import com.kiyo.mobile.presenter.message.MainMessagePresenter;
import com.kiyo.mobile.presenter.message.MainMessageView;
import com.kiyo.mobile.room.avroom.other.o;
import com.kiyo.mobile.ui.message.adapter.FriendsListAdapter;
import com.kiyo.mobile.ui.web.activity.CommonWebViewActivity;
import com.kiyo.mobile.utils.h;
import com.netease.nim.uikit.R;
import com.tongdaxing.xchat_core.auth.IAuthCore;
import com.tongdaxing.xchat_core.bean.user.BaseVipListInfo;
import com.tongdaxing.xchat_core.bean.user.FriendListInfo;
import com.tongdaxing.xchat_core.bean.user.FriendNormalInfo;
import com.tongdaxing.xchat_core.bean.user.UserInfo;
import com.tongdaxing.xchat_core.constant.BaseUrl;
import com.tongdaxing.xchat_core.user.IUserCore;
import com.tongdaxing.xchat_framework.coremanager.CoreManager;
import com.tongdaxing.xchat_framework.util.util.NetworkUtils;
import java.util.ArrayList;
import java.util.List;

@lf.b(MainMessagePresenter.class)
public class FriendsListActivity extends BaseMvpListActivity<FriendsListAdapter, MainMessageView, MainMessagePresenter> implements MainMessageView {

    class a extends BaseVipListInfo {
        a() {
        }

        public int getItemType() {
            return 3;
        }
    }

    class b extends BaseVipListInfo {
        b() {
        }

        public int getItemType() {
            return 4;
        }
    }

    class c extends BaseVipListInfo {
        c() {
        }

        public int getItemType() {
            return 2;
        }
    }

    class d extends BaseVipListInfo {
        d() {
        }

        public int getItemType() {
            return 5;
        }
    }

    public static void A2(Context context) {
        context.startActivity(new Intent(context, FriendsListActivity.class));
    }

    private void w2() {
        CommonWebViewActivity.start(this, BaseUrl.getVipPrivilegeUrl());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected int H1() {
        return R.layout.activity_layout_friends_list;
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Q1() {
        this.a.setOnItemClickListener(this);
        this.a.setOnItemChildClickListener(this);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void Y1() {
        super.Y1();
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void e2() {
        getMvpPresenter().getFriendsList(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void h2() {
        getMvpPresenter().getFriendsList(B1());
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void l1(AppToolBar appToolBar) {
        appToolBar.getTvTitle().getPaint().setFakeBoldText(true);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected String l2() {
        return getString(R.string.my_friend);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.kiyo.mobile.presenter.message.MainMessageView
    public void onGetFriendsListResult(FriendListInfo friendListInfo) {
        hideStatus();
        List userInfos = friendListInfo.getUserInfos();
        List vipUserInfos = friendListInfo.getVipUserInfos();
        int iB1 = B1();
        this.a.l(friendListInfo.getTotalUserSize());
        if (tf.a.a(userInfos) && tf.a.a(vipUserInfos)) {
            if (iB1 != C1()) {
                if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                    this.a.loadMoreEnd();
                    return;
                } else {
                    n2(iB1 - 1);
                    this.a.loadMoreFail();
                    return;
                }
            }
            this.a.m(0);
            this.a.setNewData((List) null);
            this.e.setRefreshing(false);
            if (NetworkUtils.isNetworkStrictlyAvailable(this)) {
                showNoData(0, "");
                return;
            } else {
                showNetworkErr();
                return;
            }
        }
        if (iB1 != C1()) {
            this.a.addData(userInfos);
            this.a.loadMoreComplete();
            return;
        }
        this.e.setRefreshing(false);
        UserInfo cacheUserInfoByUid = CoreManager.getCore(IUserCore.class).getCacheUserInfoByUid(CoreManager.getCore(IAuthCore.class).getCurrentUid(), false);
        if (cacheUserInfoByUid != null && cacheUserInfoByUid.getFriendNum() != friendListInfo.getTotalUserSize()) {
            CoreManager.getCore(IUserCore.class).updateCurrentUserInfo();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a());
        if (tf.a.a(vipUserInfos)) {
            arrayList.add(new b());
            this.a.m(0);
        } else {
            arrayList.addAll(vipUserInfos);
            this.a.m(vipUserInfos.size());
        }
        arrayList.add(new c());
        if (tf.a.a(userInfos)) {
            arrayList.add(new d());
        } else {
            arrayList.addAll(userInfos);
        }
        this.a.setNewData(arrayList);
        this.a.disableLoadMoreIfNotFullPage(this.g);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (!m1() && view.getId() == R.id.btn_become_vip) {
            w2();
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (m1()) {
            return;
        }
        FriendNormalInfo friendNormalInfo = (BaseVipListInfo) this.a.getData().get(i);
        if (friendNormalInfo instanceof FriendNormalInfo) {
            FriendNormalInfo friendNormalInfo2 = friendNormalInfo;
            if (90000000 == friendNormalInfo2.getRoomUid() || friendNormalInfo2.getRoomUid() == 0) {
                h.c(this, friendNormalInfo2.getUid());
            } else {
                o.j(this, friendNormalInfo2.getRoomUid(), friendNormalInfo2.getRoomType());
            }
        }
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public /* bridge */ /* synthetic */ void showLoading(View view) {
        super/*mf.a*/.showLoading(view);
    }

    @Override // com.kiyo.mobile.base.activity.BaseMvpListActivity
    public FriendsListAdapter J1() {
        return new FriendsListAdapter();
    }
}