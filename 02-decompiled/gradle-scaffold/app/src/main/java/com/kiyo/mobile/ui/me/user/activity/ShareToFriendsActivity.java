package com.kiyo.mobile.ui.me.user.activity;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.juxiao.androidx.widget.AppToolBar;
import com.tongdaxing.erban.databinding.ActivityShareToFansBinding;
import com.tongdaxing.xchat_core.base.BaseMvvmActivity;
import com.tongdaxing.xchat_core.ext.ActivityExtKt$c;
import com.tongdaxing.xchat_core.mvi.viewmodels.ShareViewModel;
import com.tongdaxing.xchat_core.share.ShareMemberInfo;
import com.tongdaxing.xchat_core.state.UiState;
import com.tongdaxing.xchat_core.wrapper.ItemListViewWrapperDelegate;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.u;

public final class ShareToFriendsActivity extends Hilt_ShareToFriendsActivity<ActivityShareToFansBinding> implements ItemListViewWrapperDelegate<ShareMemberInfo> {
    public static final a g = new a(null);
    private final kotlin.f e;
    private v f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        public final void a(Context context) {
            r.h(context, "context");
            context.startActivity(new Intent(context, ShareToFriendsActivity.class));
        }

        private a() {
        }
    }

    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ ShareToFriendsActivity c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public b(View view, long j, ShareToFriendsActivity shareToFriendsActivity) {
            this.a = view;
            this.b = j;
            this.c = shareToFriendsActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            this.c.w1();
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ long b;
        final /* synthetic */ ShareToFriendsActivity c;

        public static final class a implements Runnable {
            final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            public final void run() {
                com.tongdaxing.erban.libcommon.ext.b.c(this.a);
            }
        }

        public c(View view, long j, ShareToFriendsActivity shareToFriendsActivity) {
            this.a = view;
            this.b = j;
            this.c = shareToFriendsActivity;
        }

        public final void onClick(View view) {
            com.tongdaxing.erban.libcommon.ext.b.b(this.a);
            this.c.y1();
            View view2 = this.a;
            view2.postDelayed(new a(view2), this.b);
        }
    }

    public static final class d implements vh.l {
        final /* synthetic */ BaseMvvmActivity a;

        public d(BaseMvvmActivity baseMvvmActivity) {
            this.a = baseMvvmActivity;
        }

        public final void a(UiState uiState) throws NoWhenBranchMatchedException {
            switch (t.a[uiState.getStateEvent().ordinal()]) {
                case 1:
                    BaseMvvmActivity.showLoading$default(this.a, (String) null, 1, (Object) null);
                    return;
                case 2:
                    this.a.toast(uiState.getToastStr());
                    this.a.dismissDialog();
                    return;
                case 3:
                    this.a.dismissDialog();
                    this.a.toast(uiState.getToastStr());
                    this.a.finish();
                    return;
                case 4:
                    this.a.toast(uiState.getToastStr());
                    return;
                case 5:
                    this.a.dismissDialog();
                    this.a.finish();
                    return;
                case 6:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((UiState) obj);
            return kotlin.q.a;
        }
    }

    public static final class e implements vh.l {
        public e() {
        }

        public final void a(Object obj) {
            List list = (List) obj;
            v vVar = ShareToFriendsActivity.this.f;
            if (vVar == null) {
                r.z("_itemListViewWrapper");
                vVar = null;
            }
            vVar.fillInItemsByPageIndex(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return kotlin.q.a;
        }
    }

    public ShareToFriendsActivity() {
        final vh.a aVar = null;
        this.e = new androidx.lifecycle.i1(u.b(ShareViewModel.class), new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.k1 m٣٨invoke() {
                return this.getViewModelStore();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final androidx.lifecycle.j1.c m٣٧invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new vh.a() { // from class: com.kiyo.mobile.ui.me.user.activity.ShareToFriendsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t1.a invoke() {
                t1.a aVar2;
                vh.a aVar3 = aVar;
                return (aVar3 == null || (aVar2 = (t1.a) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar2;
            }
        });
    }

    public static final void B1(Context context) {
        g.a(context);
    }

    private final ShareViewModel n1() {
        return (ShareViewModel) this.e.getValue();
    }

    public final void w1() {
        v vVar = this.f;
        v vVar2 = null;
        if (vVar == null) {
            r.z("_itemListViewWrapper");
            vVar = null;
        }
        vVar.resetCurrentPage();
        getMBinding().commonIdSwipeRefreshLayout.setRefreshing(true);
        String string = kotlin.text.q.c1(String.valueOf(getMBinding().etSearchInput.getText())).toString();
        ShareViewModel shareViewModelN1 = n1();
        v vVar3 = this.f;
        if (vVar3 == null) {
            r.z("_itemListViewWrapper");
        } else {
            vVar2 = vVar3;
        }
        shareViewModelN1.getShareFriendsList(vVar2.getCurrentPage(), string);
    }

    public final void y1() {
        if (getMBinding().tvShare.isSelected()) {
            ShareViewModel shareViewModelN1 = n1();
            v vVar = this.f;
            if (vVar == null) {
                r.z("_itemListViewWrapper");
                vVar = null;
            }
            shareViewModelN1.shareInfoToNim(vVar.getData());
        }
    }

    public Class getBindingClass() {
        return ActivityShareToFansBinding.class;
    }

    public void initiate() {
        AppToolBar appToolBar = getMBinding().toolbar;
        r.g(appToolBar, "toolbar");
        back(appToolBar);
        com.tongdaxing.erban.libcommon.ext.b.e(getMBinding().tvShare, false);
        View root = getMBinding().getRoot();
        r.g(root, "getRoot(...)");
        v vVar = new v(this, root);
        vVar.set_itemListViewWrapperDelegate(this);
        vVar.doLoadNextPageData();
        this.f = vVar;
        n1().get_shareMemberList().h(this, new ActivityExtKt$c(new e()));
        n1().get_uiState().h(this, new ActivityExtKt$c(new d(this)));
        AppCompatTextView appCompatTextView = getMBinding().tvSearch;
        if (appCompatTextView != null) {
            appCompatTextView.setOnClickListener(new b(appCompatTextView, 500L, this));
        }
        AppCompatTextView appCompatTextView2 = getMBinding().tvShare;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setOnClickListener(new c(appCompatTextView2, 500L, this));
        }
    }

    public void listViewControllerOnItemChildSelected(ShareMemberInfo shareMemberInfo, int i, View view) {
        ItemListViewWrapperDelegate.DefaultImpls.listViewControllerOnItemChildSelected(this, shareMemberInfo, i, view);
    }

    public void refreshOrLoadMore(int i) {
        n1().getShareFriendsList(i, kotlin.text.q.c1(String.valueOf(getMBinding().etSearchInput.getText())).toString());
    }

    public void listViewControllerOnItemSelected(ShareMemberInfo shareMemberInfo, int i) {
        r.h(shareMemberInfo, "item");
        v vVar = this.f;
        v vVar2 = null;
        if (vVar == null) {
            r.z("_itemListViewWrapper");
            vVar = null;
        }
        vVar.notifyItemChanged(shareMemberInfo, i);
        AppCompatTextView appCompatTextView = getMBinding().tvShare;
        v vVar3 = this.f;
        if (vVar3 == null) {
            r.z("_itemListViewWrapper");
        } else {
            vVar2 = vVar3;
        }
        com.tongdaxing.erban.libcommon.ext.b.e(appCompatTextView, vVar2.e());
    }
}