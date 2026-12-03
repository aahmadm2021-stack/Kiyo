package com.kiyo.mobile.ui.message.activity;

import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.p0;
import com.juxiao.androidx.widget.AppToolBar;
import com.kiyo.mobile.ui.me.user.activity.UserInfoActivity;
import com.tongdaxing.erban.databinding.ActivityFansListBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.bean.user.FansInfo;
import com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper;
import kotlin.f;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.c;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/message/activity/Hilt_FansListActivity<Lcom/tongdaxing/erban/databinding/ActivityFansListBinding;>;Lcom/tongdaxing/xchat_core/wrapper/ItemListViewWrapperDelegate<Lcom/tongdaxing/xchat_core/bean/user/FansInfo;>;
public final class FansListActivity extends com.kiyo.mobile.ui.message.activity.Hilt_FansListActivity implements com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate {
    private final kotlin.f d;
    private com.kiyo.mobile.ui.message.activity.FansListItemListWrapper e;

    public FansListActivity() {
        super();
        FansListActivity$special$$inlined$viewModels$default$1 v0 = new FansListActivity$special$$inlined$viewModels$default$1(this);
        c v2 = w.b(UserRelationViewModel.class);
        FansListActivity$special$$inlined$viewModels$default$2 v3 = new FansListActivity$special$$inlined$viewModels$default$2(this);
        FansListActivity$special$$inlined$viewModels$default$3 v4 = new FansListActivity$special$$inlined$viewModels$default$3(0, this);
        p0 v1 = new p0(v2, v3, v0, v4);
        this.d = v1;
    }

    public static final com.kiyo.mobile.ui.message.activity.FansListItemListWrapper o1(com.kiyo.mobile.ui.message.activity.FansListActivity p0) {
        return p0.e;
    }

    private final com.tongdaxing.xchat_core.mvi.viewmodels.UserRelationViewModel p1() {
        Object v0 = this.d.getValue();
        return ((UserRelationViewModel) v0);
    }

    public Class getBindingClass() {
        return ActivityFansListBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        TextView v1 = ((ActivityFansListBinding) v0).toolbar.getTvTitle();
        TextPaint v1 = v1.getPaint();
        v1.setFakeBoldText(1);
        t.c(((ActivityFansListBinding) v0).toolbar);
        this.back(((ActivityFansListBinding) v0).toolbar);
        a v1 = this.getMBinding();
        View v1 = ((ActivityFansListBinding) v1).getRoot();
        t.e(v1, "getRoot(...)");
        FansListItemListWrapper v0 = new FansListItemListWrapper(this, v1);
        v0.set_itemListViewWrapperDelegate(this);
        v0.doLoadNextPageData();
        this.e = v0;
        UserRelationViewModel v0 = this.p1();
        LiveData v0 = v0.get_fansList();
        FansListActivity$initiate$$inlined$observer$1 v1 = new FansListActivity$initiate$$inlined$observer$1(this);
        ActivityExtKt$e v2 = new ActivityExtKt$e(v1);
        v0.h(this, v2);
        UserRelationViewModel v0 = this.p1();
        LiveData v0 = v0.get_uiState();
        FansListActivity$initiate$$inlined$observeUiState$1 v1 = new FansListActivity$initiate$$inlined$observeUiState$1(this);
        ActivityExtKt$e v2 = new ActivityExtKt$e(v1);
        v0.h(this, v2);
        UserRelationViewModel v0 = this.p1();
        LiveData v0 = v0.get_fansListFriendState();
        FansListActivity$initiate$$inlined$observer$2 v1 = new FansListActivity$initiate$$inlined$observer$2(this);
        ActivityExtKt$e v2 = new ActivityExtKt$e(v1);
        v0.h(this, v2);
    }

    public void listViewControllerOnItemChildSelected(Object p0, int p1, android.view.View p2) {
        this.q1(((FansInfo) p0), p1, p2);
    }

    public void listViewControllerOnItemSelected(Object p0, int p1) {
        this.r1(((FansInfo) p0), p1);
    }

    public void q1(com.tongdaxing.xchat_core.bean.user.FansInfo p0, int p1, android.view.View p2) {
        t.f(p0, "item");
        boolean p1 = p0.isMyFriend();
        if (p1 != 0) {
            UserRelationViewModel p1 = this.p1();
            long v0 = p0.getUid();
            p1.cancelPraise(v0, v1);
        } else {
            UserRelationViewModel p1 = this.p1();
            long v0 = p0.getUid();
            p1.praised(v0, v1);
        }
    }

    public void r1(com.tongdaxing.xchat_core.bean.user.FansInfo p0, int p1) {
        t.f(p0, "item");
        long v0 = p0.getUid();
        UserInfoActivity.l.a(this, v0, v1);
    }

    public void refreshOrLoadMore(int p0) {
        UserRelationViewModel v0 = this.p1();
        v0.getFansList(p0);
    }

}