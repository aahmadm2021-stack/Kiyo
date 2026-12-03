package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.p0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tongdaxing.erban.databinding.ActivityShareToFansBinding;
import com.tongdaxing.erban.libcommon.ext.c;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapper;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.w;
import kotlin.reflect.c;
import kotlin.text.k;
import p0.a;

// Source file: SourceFile
// Generic Signature: Lcom/kiyo/mobile/ui/me/user/activity/Hilt_ShareToFriendsActivity<Lcom/tongdaxing/erban/databinding/ActivityShareToFansBinding;>;Lcom/tongdaxing/xchat_core/wrapper/ItemListViewWrapperDelegate<Lcom/tongdaxing/xchat_core/share/ShareMemberInfo;>;
public final class ShareToFriendsActivity extends com.kiyo.mobile.ui.me.user.activity.Hilt_ShareToFriendsActivity implements com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate {
    public static final com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity$a f;
    private final kotlin.f d;
    private com.kiyo.mobile.ui.me.user.activity.ShareToFriendsItemListViewWrapper e;

    static {
        ShareToFriendsActivity$a v0 = new ShareToFriendsActivity$a(0);
        ShareToFriendsActivity.f = v0;
    }

    public ShareToFriendsActivity() {
        super();
        ShareToFriendsActivity$special$$inlined$viewModels$default$1 v0 = new ShareToFriendsActivity$special$$inlined$viewModels$default$1(this);
        c v2 = w.b(ShareViewModel.class);
        ShareToFriendsActivity$special$$inlined$viewModels$default$2 v3 = new ShareToFriendsActivity$special$$inlined$viewModels$default$2(this);
        ShareToFriendsActivity$special$$inlined$viewModels$default$3 v4 = new ShareToFriendsActivity$special$$inlined$viewModels$default$3(0, this);
        p0 v1 = new p0(v2, v3, v0, v4);
        this.d = v1;
    }

    public static final void C1(android.content.Context p0) {
        ShareToFriendsActivity.f.a(p0);
    }

    public static final com.kiyo.mobile.ui.me.user.activity.ShareToFriendsItemListViewWrapper o1(com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p0) {
        return p0.e;
    }

    public static final void p1(com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p0) {
        p0.u1();
    }

    public static final void q1(com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p0) {
        p0.w1();
    }

    private final com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel r1() {
        Object v0 = this.d.getValue();
        return ((ShareViewModel) v0);
    }

    private final void u1() {
        if (this.e == 0) {
            t.x("_itemListViewWrapper");
        }
        0.resetCurrentPage();
        a v0 = this.getMBinding();
        ((ActivityShareToFansBinding) v0).commonIdSwipeRefreshLayout.setRefreshing(1);
        a v0 = this.getMBinding();
        Editable v0 = ((ActivityShareToFansBinding) v0).etSearchInput.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        ShareViewModel v3 = this.r1();
        if (this.e == 0) {
            t.x("_itemListViewWrapper");
        } else {
        }
        int v1 = this.e.getCurrentPage();
        v3.getShareFriendsList(v1, v0);
    }

    private final void w1() {
        a v0 = this.getMBinding();
        boolean v0 = ((ActivityShareToFansBinding) v0).tvShare.isSelected();
        if (v0 != 0) {
            ShareViewModel v0 = this.r1();
            if (this.e == 0) {
                t.x("_itemListViewWrapper");
            }
            List v1 = 0.getData();
            v0.shareInfoToNim(v1);
        }
    }

    public Class getBindingClass() {
        return ActivityShareToFansBinding.class;
    }

    public void initiate() {
        a v0 = this.getMBinding();
        t.e(((ActivityShareToFansBinding) v0).toolbar, "toolbar");
        this.back(((ActivityShareToFansBinding) v0).toolbar);
        a v0 = this.getMBinding();
        c.f(((ActivityShareToFansBinding) v0).tvShare, 0);
        a v1 = this.getMBinding();
        View v1 = ((ActivityShareToFansBinding) v1).getRoot();
        t.e(v1, "getRoot(...)");
        ShareToFriendsItemListViewWrapper v0 = new ShareToFriendsItemListViewWrapper(this, v1);
        v0.set_itemListViewWrapperDelegate(this);
        v0.doLoadNextPageData();
        this.e = v0;
        ShareViewModel v0 = this.r1();
        LiveData v0 = v0.get_shareMemberList();
        ShareToFriendsActivity$initiate$$inlined$observer$1 v1 = new ShareToFriendsActivity$initiate$$inlined$observer$1(this);
        ActivityExtKt$c v2 = new ActivityExtKt$c(v1);
        v0.h(this, v2);
        ShareViewModel v0 = this.r1();
        LiveData v0 = v0.get_uiState();
        ShareToFriendsActivity$initiate$$inlined$observeUiState$1 v1 = new ShareToFriendsActivity$initiate$$inlined$observeUiState$1(this);
        ActivityExtKt$c v2 = new ActivityExtKt$c(v1);
        v0.h(this, v2);
        a v0 = this.getMBinding();
        if (((ActivityShareToFansBinding) v0).tvSearch != 0) {
            ShareToFriendsActivity$b v3 = new ShareToFriendsActivity$b(((ActivityShareToFansBinding) v0).tvSearch, 500, v2, this);
            ((ActivityShareToFansBinding) v0).tvSearch.setOnClickListener(v3);
        }
        a v0 = this.getMBinding();
        if (((ActivityShareToFansBinding) v0).tvShare != 0) {
            ShareToFriendsActivity$c v3 = new ShareToFriendsActivity$c(((ActivityShareToFansBinding) v0).tvShare, 500, v2, this);
            ((ActivityShareToFansBinding) v0).tvShare.setOnClickListener(v3);
        }
    }

    public void listViewControllerOnItemChildSelected(Object p0, int p1, android.view.View p2) {
        this.s1(((ShareMemberInfo) p0), p1, p2);
    }

    public void listViewControllerOnItemSelected(Object p0, int p1) {
        this.t1(((ShareMemberInfo) p0), p1);
    }

    public void refreshOrLoadMore(int p0) {
        a v0 = this.getMBinding();
        Editable v0 = ((ActivityShareToFansBinding) v0).etSearchInput.getText();
        String v0 = String.valueOf(v0);
        CharSequence v0 = k.I0(v0);
        String v0 = v0.toString();
        ShareViewModel v1 = this.r1();
        v1.getShareFriendsList(p0, v0);
    }

    public void s1(com.tongdaxing.xchat_core.share.ShareMemberInfo p0, int p1, android.view.View p2) {
        ItemListViewWrapperDelegate$DefaultImpls.listViewControllerOnItemChildSelected(this, p0, p1, p2);
    }

    public void t1(com.tongdaxing.xchat_core.share.ShareMemberInfo p0, int p1) {
        t.f(p0, "item");
        if (this.e == 0) {
            t.x("_itemListViewWrapper");
        }
        0.f(p0, p1);
        a p0 = this.getMBinding();
        if (this.e == 0) {
            t.x("_itemListViewWrapper");
        } else {
        }
        boolean p1 = this.e.e();
        c.f(((ActivityShareToFansBinding) p0).tvShare, p1);
    }

    // === Inner / Anonymous Class: ShareToFriendsActivity$a ===
    // Source file: SourceFile
    public final class ShareToFriendsActivity$a {
        private ShareToFriendsActivity$a() {
            super();
        }

        public ShareToFriendsActivity$a(kotlin.jvm.internal.o p0) {
            super();
        }

        public final void a(android.content.Context p0) {
            t.f(p0, "context");
            Intent v0 = new Intent(p0, ShareToFriendsActivity.class);
            p0.startActivity(v0);
        }

    }

    // === Inner / Anonymous Class: ShareToFriendsActivity$b ===
    // Source file: SourceFile
    public final class ShareToFriendsActivity$b implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity c;

        public ShareToFriendsActivity$b(android.view.View p0, long p1, com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            ShareToFriendsActivity.p1(this.c);
            ShareToFriendsActivity$b$a v2 = new ShareToFriendsActivity$b$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: ShareToFriendsActivity$b$a ===
    // Source file: SourceFile
    public final class ShareToFriendsActivity$b$a implements Runnable {
        final android.view.View a;

        public ShareToFriendsActivity$b$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }

    // === Inner / Anonymous Class: ShareToFriendsActivity$c ===
    // Source file: SourceFile
    public final class ShareToFriendsActivity$c implements android.view.View$OnClickListener {
        final android.view.View a;
        final long b;
        final com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity c;

        public ShareToFriendsActivity$c(android.view.View p0, long p1, com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity p2) {
            this.a = p0;
            this.b = p1;
            this.c = p3;
            super();
        }

        public final void onClick(android.view.View p0) {
            c.c(this.a);
            ShareToFriendsActivity.q1(this.c);
            ShareToFriendsActivity$c$a v2 = new ShareToFriendsActivity$c$a(this.a);
            this.a.postDelayed(v2, this.b, v1);
        }

    }

    // === Inner / Anonymous Class: ShareToFriendsActivity$c$a ===
    // Source file: SourceFile
    public final class ShareToFriendsActivity$c$a implements Runnable {
        final android.view.View a;

        public ShareToFriendsActivity$c$a(android.view.View p0) {
            this.a = p0;
            super();
        }

        public final void run() {
            c.d(this.a);
        }

    }
}
